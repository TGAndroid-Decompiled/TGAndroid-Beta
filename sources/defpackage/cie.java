package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class cie extends AsyncTask {
    public static final ql6 c = new ql6("FetchBitmapTask", null);
    public final z0f a;
    public final ko2 b;

    public cie(Context context, int i, int i2, ko2 ko2Var) {
        z0f z0fVar;
        this.b = ko2Var;
        Context applicationContext = context.getApplicationContext();
        wod wodVar = new wod(this);
        ql6 ql6Var = ypd.a;
        try {
            tqd b = ypd.b(applicationContext.getApplicationContext());
            o08 o08Var = new o08(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                z0fVar = b.d0(o08Var, new o08(this), wodVar, i, i2);
            } else {
                z0fVar = b.c0(new o08(this), wodVar, i, i2);
            }
        } catch (RemoteException | to7 e) {
            ypd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", tqd.class.getSimpleName());
            z0fVar = null;
        }
        this.a = z0fVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        z0f z0fVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (z0fVar = this.a) != null) {
            try {
                fpe fpeVar = (fpe) z0fVar;
                Parcel R = fpeVar.R();
                ozd.c(R, uri);
                Parcel T = fpeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) ozd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", z0f.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        ko2 ko2Var = this.b;
        if (ko2Var != null) {
            cod codVar = (cod) ko2Var.f;
            if (codVar != null) {
                codVar.r(bitmap);
            }
            ko2Var.e = null;
        }
    }
}
