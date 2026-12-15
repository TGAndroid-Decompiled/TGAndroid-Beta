package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class tee extends AsyncTask {
    public static final el6 c = new el6("FetchBitmapTask", null);
    public final rxe a;
    public final mo2 b;

    public tee(Context context, int i, int i2, mo2 mo2Var) {
        rxe rxeVar;
        this.b = mo2Var;
        Context applicationContext = context.getApplicationContext();
        old oldVar = new old(this);
        el6 el6Var = qmd.a;
        try {
            lnd b = qmd.b(applicationContext.getApplicationContext());
            kz7 kz7Var = new kz7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                rxeVar = b.d0(kz7Var, new kz7(this), oldVar, i, i2);
            } else {
                rxeVar = b.c0(new kz7(this), oldVar, i, i2);
            }
        } catch (RemoteException | rn7 e) {
            qmd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", lnd.class.getSimpleName());
            rxeVar = null;
        }
        this.a = rxeVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        rxe rxeVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (rxeVar = this.a) != null) {
            try {
                xle xleVar = (xle) rxeVar;
                Parcel R = xleVar.R();
                ewd.c(R, uri);
                Parcel T = xleVar.T(R, 1);
                Bitmap bitmap = (Bitmap) ewd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", rxe.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        mo2 mo2Var = this.b;
        if (mo2Var != null) {
            ukd ukdVar = (ukd) mo2Var.f;
            if (ukdVar != null) {
                ukdVar.f(bitmap);
            }
            mo2Var.e = null;
        }
    }
}
