package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class fee extends AsyncTask {
    public static final zk6 c = new zk6("FetchBitmapTask", null);
    public final dxe a;
    public final mo2 b;

    public fee(Context context, int i, int i2, mo2 mo2Var) {
        dxe dxeVar;
        this.b = mo2Var;
        Context applicationContext = context.getApplicationContext();
        bld bldVar = new bld(this);
        zk6 zk6Var = dmd.a;
        try {
            ymd b = dmd.b(applicationContext.getApplicationContext());
            ez7 ez7Var = new ez7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                dxeVar = b.d0(ez7Var, new ez7(this), bldVar, i, i2);
            } else {
                dxeVar = b.c0(new ez7(this), bldVar, i, i2);
            }
        } catch (RemoteException | ln7 e) {
            dmd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", ymd.class.getSimpleName());
            dxeVar = null;
        }
        this.a = dxeVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        dxe dxeVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (dxeVar = this.a) != null) {
            try {
                jle jleVar = (jle) dxeVar;
                Parcel R = jleVar.R();
                qvd.c(R, uri);
                Parcel T = jleVar.T(R, 1);
                Bitmap bitmap = (Bitmap) qvd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", dxe.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        mo2 mo2Var = this.b;
        if (mo2Var != null) {
            hkd hkdVar = (hkd) mo2Var.f;
            if (hkdVar != null) {
                hkdVar.c(bitmap);
            }
            mo2Var.e = null;
        }
    }
}
