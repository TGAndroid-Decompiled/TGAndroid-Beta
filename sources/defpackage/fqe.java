package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class fqe extends AsyncTask {
    public static final pr6 c = new pr6("FetchBitmapTask", null);
    public final c9f a;
    public final pq2 b;

    public fqe(Context context, int i, int i2, pq2 pq2Var) {
        c9f c9fVar;
        this.b = pq2Var;
        Context applicationContext = context.getApplicationContext();
        gxd gxdVar = new gxd(this);
        pr6 pr6Var = fyd.a;
        try {
            azd b = fyd.b(applicationContext.getApplicationContext());
            m68 m68Var = new m68(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                c9fVar = b.d0(m68Var, new m68(this), gxdVar, i, i2);
            } else {
                c9fVar = b.c0(new m68(this), gxdVar, i, i2);
            }
        } catch (RemoteException | gu7 e) {
            fyd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", azd.class.getSimpleName());
            c9fVar = null;
        }
        this.a = c9fVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        c9f c9fVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (c9fVar = this.a) != null) {
            try {
                ixe ixeVar = (ixe) c9fVar;
                Parcel R = ixeVar.R();
                r7e.c(R, uri);
                Parcel T = ixeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) r7e.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", c9f.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        pq2 pq2Var = this.b;
        if (pq2Var != null) {
            nwd nwdVar = (nwd) pq2Var.f;
            if (nwdVar != null) {
                nwdVar.h(bitmap);
            }
            pq2Var.e = null;
        }
    }
}
