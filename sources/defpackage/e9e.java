package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class e9e extends AsyncTask {
    public static final oh6 c = new oh6("FetchBitmapTask", null);
    public final cse a;
    public final dn2 b;

    public e9e(Context context, int i, int i2, dn2 dn2Var) {
        cse cseVar;
        this.b = dn2Var;
        Context applicationContext = context.getApplicationContext();
        zfd zfdVar = new zfd(this);
        oh6 oh6Var = bhd.a;
        try {
            whd b = bhd.b(applicationContext.getApplicationContext());
            fv7 fv7Var = new fv7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                cseVar = b.d0(fv7Var, new fv7(this), zfdVar, i, i2);
            } else {
                cseVar = b.c0(new fv7(this), zfdVar, i, i2);
            }
        } catch (RemoteException | kk7 e) {
            bhd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", whd.class.getSimpleName());
            cseVar = null;
        }
        this.a = cseVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        cse cseVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (cseVar = this.a) != null) {
            try {
                ige igeVar = (ige) cseVar;
                Parcel R = igeVar.R();
                pqd.c(R, uri);
                Parcel T = igeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) pqd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", cse.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        dn2 dn2Var = this.b;
        if (dn2Var != null) {
            ffd ffdVar = (ffd) dn2Var.f;
            if (ffdVar != null) {
                ffdVar.c(bitmap);
            }
            dn2Var.e = null;
        }
    }
}
