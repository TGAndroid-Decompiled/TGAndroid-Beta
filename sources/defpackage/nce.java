package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class nce extends AsyncTask {
    public static final dk6 c = new dk6("FetchBitmapTask", null);
    public final kve a;
    public final ao2 b;

    public nce(Context context, int i, int i2, ao2 ao2Var) {
        kve kveVar;
        this.b = ao2Var;
        Context applicationContext = context.getApplicationContext();
        hjd hjdVar = new hjd(this);
        dk6 dk6Var = jkd.a;
        try {
            fld b = jkd.b(applicationContext.getApplicationContext());
            hy7 hy7Var = new hy7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                kveVar = b.d0(hy7Var, new hy7(this), hjdVar, i, i2);
            } else {
                kveVar = b.c0(new hy7(this), hjdVar, i, i2);
            }
        } catch (RemoteException | om7 e) {
            jkd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", fld.class.getSimpleName());
            kveVar = null;
        }
        this.a = kveVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        kve kveVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (kveVar = this.a) != null) {
            try {
                qje qjeVar = (qje) kveVar;
                Parcel R = qjeVar.R();
                ztd.c(R, uri);
                Parcel T = qjeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) ztd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", kve.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ao2 ao2Var = this.b;
        if (ao2Var != null) {
            nid nidVar = (nid) ao2Var.f;
            if (nidVar != null) {
                nidVar.f(bitmap);
            }
            ao2Var.e = null;
        }
    }
}
