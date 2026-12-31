package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class kch extends AsyncTask {
    public static final ii6 c = new ii6("FetchBitmapTask", null);
    public final gvh a;
    public final hm2 b;

    public kch(Context context, int i, int i2, hm2 hm2Var) {
        gvh gvhVar;
        this.b = hm2Var;
        Context applicationContext = context.getApplicationContext();
        mjg mjgVar = new mjg(this);
        ii6 ii6Var = lkg.a;
        try {
            glg b = lkg.b(applicationContext.getApplicationContext());
            nw7 nw7Var = new nw7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                gvhVar = b.d0(nw7Var, new nw7(this), mjgVar, i, i2);
            } else {
                gvhVar = b.c0(new nw7(this), mjgVar, i, i2);
            }
        } catch (RemoteException | mk7 e) {
            lkg.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", glg.class.getSimpleName());
            gvhVar = null;
        }
        this.a = gvhVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        gvh gvhVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (gvhVar = this.a) != null) {
            try {
                njh njhVar = (njh) gvhVar;
                Parcel R = njhVar.R();
                ytg.c(R, uri);
                Parcel T = njhVar.T(R, 1);
                Bitmap bitmap = (Bitmap) ytg.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", gvh.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        hm2 hm2Var = this.b;
        if (hm2Var != null) {
            tig tigVar = (tig) hm2Var.f;
            if (tigVar != null) {
                tigVar.a(bitmap);
            }
            hm2Var.e = null;
        }
    }
}
