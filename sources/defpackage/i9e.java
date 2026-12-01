package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class i9e extends AsyncTask {
    public static final oh6 c = new oh6("FetchBitmapTask", null);
    public final gse a;
    public final dn2 b;

    public i9e(Context context, int i, int i2, dn2 dn2Var) {
        gse gseVar;
        this.b = dn2Var;
        Context applicationContext = context.getApplicationContext();
        dgd dgdVar = new dgd(this);
        oh6 oh6Var = fhd.a;
        try {
            aid b = fhd.b(applicationContext.getApplicationContext());
            jv7 jv7Var = new jv7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                gseVar = b.d0(jv7Var, new jv7(this), dgdVar, i, i2);
            } else {
                gseVar = b.c0(new jv7(this), dgdVar, i, i2);
            }
        } catch (RemoteException | lk7 e) {
            fhd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", aid.class.getSimpleName());
            gseVar = null;
        }
        this.a = gseVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        gse gseVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (gseVar = this.a) != null) {
            try {
                mge mgeVar = (mge) gseVar;
                Parcel R = mgeVar.R();
                tqd.c(R, uri);
                Parcel T = mgeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) tqd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", gse.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        dn2 dn2Var = this.b;
        if (dn2Var != null) {
            jfd jfdVar = (jfd) dn2Var.f;
            if (jfdVar != null) {
                jfdVar.c(bitmap);
            }
            dn2Var.e = null;
        }
    }
}
