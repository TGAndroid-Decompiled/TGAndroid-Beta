package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class gae extends AsyncTask {
    public static final ki6 c = new ki6("FetchBitmapTask", null);
    public final ete a;
    public final sn2 b;

    public gae(Context context, int i, int i2, sn2 sn2Var) {
        ete eteVar;
        this.b = sn2Var;
        Context applicationContext = context.getApplicationContext();
        bhd bhdVar = new bhd(this);
        ki6 ki6Var = did.a;
        try {
            yid b = did.b(applicationContext.getApplicationContext());
            zv7 zv7Var = new zv7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                eteVar = b.d0(zv7Var, new zv7(this), bhdVar, i, i2);
            } else {
                eteVar = b.c0(new zv7(this), bhdVar, i, i2);
            }
        } catch (RemoteException | el7 e) {
            did.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", yid.class.getSimpleName());
            eteVar = null;
        }
        this.a = eteVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        ete eteVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (eteVar = this.a) != null) {
            try {
                jhe jheVar = (jhe) eteVar;
                Parcel R = jheVar.R();
                srd.c(R, uri);
                Parcel T = jheVar.T(R, 1);
                Bitmap bitmap = (Bitmap) srd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", ete.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        sn2 sn2Var = this.b;
        if (sn2Var != null) {
            hgd hgdVar = (hgd) sn2Var.f;
            if (hgdVar != null) {
                hgdVar.g(bitmap);
            }
            sn2Var.e = null;
        }
    }
}
