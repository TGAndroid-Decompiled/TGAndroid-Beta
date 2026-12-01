package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class h9e extends AsyncTask {
    public static final ph6 c = new ph6("FetchBitmapTask", null);
    public final fse a;
    public final dn2 b;

    public h9e(Context context, int i, int i2, dn2 dn2Var) {
        fse fseVar;
        this.b = dn2Var;
        Context applicationContext = context.getApplicationContext();
        cgd cgdVar = new cgd(this);
        ph6 ph6Var = ehd.a;
        try {
            zhd b = ehd.b(applicationContext.getApplicationContext());
            iv7 iv7Var = new iv7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                fseVar = b.d0(iv7Var, new iv7(this), cgdVar, i, i2);
            } else {
                fseVar = b.c0(new iv7(this), cgdVar, i, i2);
            }
        } catch (RemoteException | lk7 e) {
            ehd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", zhd.class.getSimpleName());
            fseVar = null;
        }
        this.a = fseVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        fse fseVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (fseVar = this.a) != null) {
            try {
                lge lgeVar = (lge) fseVar;
                Parcel R = lgeVar.R();
                sqd.c(R, uri);
                Parcel T = lgeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) sqd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", fse.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        dn2 dn2Var = this.b;
        if (dn2Var != null) {
            ifd ifdVar = (ifd) dn2Var.f;
            if (ifdVar != null) {
                ifdVar.c(bitmap);
            }
            dn2Var.e = null;
        }
    }
}
