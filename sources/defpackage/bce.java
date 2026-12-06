package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class bce extends AsyncTask {
    public static final zi6 c = new zi6("FetchBitmapTask", null);
    public final zue a;
    public final vn2 b;

    public bce(Context context, int i, int i2, vn2 vn2Var) {
        zue zueVar;
        this.b = vn2Var;
        Context applicationContext = context.getApplicationContext();
        wid widVar = new wid(this);
        zi6 zi6Var = yjd.a;
        try {
            tkd b = yjd.b(applicationContext.getApplicationContext());
            px7 px7Var = new px7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                zueVar = b.d0(px7Var, new px7(this), widVar, i, i2);
            } else {
                zueVar = b.c0(new px7(this), widVar, i, i2);
            }
        } catch (RemoteException | vl7 e) {
            yjd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", tkd.class.getSimpleName());
            zueVar = null;
        }
        this.a = zueVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        zue zueVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (zueVar = this.a) != null) {
            try {
                eje ejeVar = (eje) zueVar;
                Parcel R = ejeVar.R();
                ntd.c(R, uri);
                Parcel T = ejeVar.T(R, 1);
                Bitmap bitmap = (Bitmap) ntd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", zue.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        vn2 vn2Var = this.b;
        if (vn2Var != null) {
            cid cidVar = (cid) vn2Var.f;
            if (cidVar != null) {
                cidVar.h(bitmap);
            }
            vn2Var.e = null;
        }
    }
}
