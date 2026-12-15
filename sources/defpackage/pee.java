package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class pee extends AsyncTask {
    public static final bl6 c = new bl6("FetchBitmapTask", null);
    public final nxe a;
    public final mo2 b;

    public pee(Context context, int i, int i2, mo2 mo2Var) {
        nxe nxeVar;
        this.b = mo2Var;
        Context applicationContext = context.getApplicationContext();
        kld kldVar = new kld(this);
        bl6 bl6Var = mmd.a;
        try {
            hnd b = mmd.b(applicationContext.getApplicationContext());
            hz7 hz7Var = new hz7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                nxeVar = b.d0(hz7Var, new hz7(this), kldVar, i, i2);
            } else {
                nxeVar = b.c0(new hz7(this), kldVar, i, i2);
            }
        } catch (RemoteException | on7 e) {
            mmd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", hnd.class.getSimpleName());
            nxeVar = null;
        }
        this.a = nxeVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        nxe nxeVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (nxeVar = this.a) != null) {
            try {
                tle tleVar = (tle) nxeVar;
                Parcel R = tleVar.R();
                awd.c(R, uri);
                Parcel T = tleVar.T(R, 1);
                Bitmap bitmap = (Bitmap) awd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", nxe.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        mo2 mo2Var = this.b;
        if (mo2Var != null) {
            qkd qkdVar = (qkd) mo2Var.f;
            if (qkdVar != null) {
                qkdVar.f(bitmap);
            }
            mo2Var.e = null;
        }
    }
}
