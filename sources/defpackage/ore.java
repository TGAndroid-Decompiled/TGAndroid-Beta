package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class ore extends AsyncTask {
    public static final sr6 c = new sr6("FetchBitmapTask", null);
    public final laf a;
    public final rq2 b;

    public ore(Context context, int i, int i2, rq2 rq2Var) {
        laf lafVar;
        this.b = rq2Var;
        Context applicationContext = context.getApplicationContext();
        pyd pydVar = new pyd(this);
        sr6 sr6Var = ozd.a;
        try {
            j0e b = ozd.b(applicationContext.getApplicationContext());
            a78 a78Var = new a78(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                lafVar = b.d0(a78Var, new a78(this), pydVar, i, i2);
            } else {
                lafVar = b.c0(new a78(this), pydVar, i, i2);
            }
        } catch (RemoteException | uu7 e) {
            ozd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", j0e.class.getSimpleName());
            lafVar = null;
        }
        this.a = lafVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        laf lafVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (lafVar = this.a) != null) {
            try {
                rye ryeVar = (rye) lafVar;
                Parcel R = ryeVar.R();
                a9e.c(R, uri);
                Parcel T = ryeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) a9e.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", laf.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        rq2 rq2Var = this.b;
        if (rq2Var != null) {
            wxd wxdVar = (wxd) rq2Var.f;
            if (wxdVar != null) {
                wxdVar.h(bitmap);
            }
            rq2Var.e = null;
        }
    }
}
