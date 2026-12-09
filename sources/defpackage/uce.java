package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class uce extends AsyncTask {
    public static final ek6 c = new ek6("FetchBitmapTask", null);
    public final sve a;
    public final ao2 b;

    public uce(Context context, int i, int i2, ao2 ao2Var) {
        sve sveVar;
        this.b = ao2Var;
        Context applicationContext = context.getApplicationContext();
        pjd pjdVar = new pjd(this);
        ek6 ek6Var = rkd.a;
        try {
            mld b = rkd.b(applicationContext.getApplicationContext());
            uy7 uy7Var = new uy7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                sveVar = b.d0(uy7Var, new uy7(this), pjdVar, i, i2);
            } else {
                sveVar = b.c0(new uy7(this), pjdVar, i, i2);
            }
        } catch (RemoteException | bn7 e) {
            rkd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", mld.class.getSimpleName());
            sveVar = null;
        }
        this.a = sveVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        sve sveVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (sveVar = this.a) != null) {
            try {
                xje xjeVar = (xje) sveVar;
                Parcel R = xjeVar.R();
                fud.c(R, uri);
                Parcel T = xjeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) fud.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", sve.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ao2 ao2Var = this.b;
        if (ao2Var != null) {
            vid vidVar = (vid) ao2Var.f;
            if (vidVar != null) {
                vidVar.f(bitmap);
            }
            ao2Var.e = null;
        }
    }
}
