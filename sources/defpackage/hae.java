package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class hae extends AsyncTask {
    public static final ji6 c = new ji6("FetchBitmapTask", null);
    public final fte a;
    public final rn2 b;

    public hae(Context context, int i, int i2, rn2 rn2Var) {
        fte fteVar;
        this.b = rn2Var;
        Context applicationContext = context.getApplicationContext();
        chd chdVar = new chd(this);
        ji6 ji6Var = eid.a;
        try {
            zid b = eid.b(applicationContext.getApplicationContext());
            zv7 zv7Var = new zv7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                fteVar = b.d0(zv7Var, new zv7(this), chdVar, i, i2);
            } else {
                fteVar = b.c0(new zv7(this), chdVar, i, i2);
            }
        } catch (RemoteException | el7 e) {
            eid.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", zid.class.getSimpleName());
            fteVar = null;
        }
        this.a = fteVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        fte fteVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (fteVar = this.a) != null) {
            try {
                khe kheVar = (khe) fteVar;
                Parcel R = kheVar.R();
                trd.c(R, uri);
                Parcel T = kheVar.T(R, 1);
                Bitmap bitmap = (Bitmap) trd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", fte.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        rn2 rn2Var = this.b;
        if (rn2Var != null) {
            igd igdVar = (igd) rn2Var.f;
            if (igdVar != null) {
                igdVar.g(bitmap);
            }
            rn2Var.e = null;
        }
    }
}
