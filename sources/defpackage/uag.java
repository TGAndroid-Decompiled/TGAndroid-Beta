package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class uag extends AsyncTask {
    public static final lr6 c = new lr6("FetchBitmapTask", null);
    public final rtg a;
    public final jq2 b;

    public uag(Context context, int i, int i2, jq2 jq2Var) {
        rtg rtgVar;
        this.b = jq2Var;
        Context applicationContext = context.getApplicationContext();
        whf whfVar = new whf(this);
        lr6 lr6Var = vif.a;
        try {
            qjf b = vif.b(applicationContext.getApplicationContext());
            v68 v68Var = new v68(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                rtgVar = b.d0(v68Var, new v68(this), whfVar, i, i2);
            } else {
                rtgVar = b.c0(new v68(this), whfVar, i, i2);
            }
        } catch (RemoteException | qu7 e) {
            vif.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", qjf.class.getSimpleName());
            rtgVar = null;
        }
        this.a = rtgVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        rtg rtgVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (rtgVar = this.a) != null) {
            try {
                xhg xhgVar = (xhg) rtgVar;
                Parcel R = xhgVar.R();
                hsf.c(R, uri);
                Parcel T = xhgVar.T(R, 1);
                Bitmap bitmap = (Bitmap) hsf.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", rtg.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        jq2 jq2Var = this.b;
        if (jq2Var != null) {
            dhf dhfVar = (dhf) jq2Var.f;
            if (dhfVar != null) {
                dhfVar.h(bitmap);
            }
            jq2Var.e = null;
        }
    }
}
