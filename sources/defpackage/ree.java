package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Parcel;
import android.os.RemoteException;
public final class ree extends AsyncTask {
    public static final cl6 c = new cl6("FetchBitmapTask", null);
    public final pxe a;
    public final mo2 b;

    public ree(Context context, int i, int i2, mo2 mo2Var) {
        pxe pxeVar;
        this.b = mo2Var;
        Context applicationContext = context.getApplicationContext();
        mld mldVar = new mld(this);
        cl6 cl6Var = omd.a;
        try {
            jnd b = omd.b(applicationContext.getApplicationContext());
            iz7 iz7Var = new iz7(applicationContext.getApplicationContext());
            Parcel T = b.T(b.R(), 8);
            int readInt = T.readInt();
            T.recycle();
            if (readInt >= 233700000) {
                pxeVar = b.d0(iz7Var, new iz7(this), mldVar, i, i2);
            } else {
                pxeVar = b.c0(new iz7(this), mldVar, i, i2);
            }
        } catch (RemoteException | pn7 e) {
            omd.a.a(e, "Unable to call %s on %s.", "newFetchBitmapTaskImpl", jnd.class.getSimpleName());
            pxeVar = null;
        }
        this.a = pxeVar;
    }

    @Override
    public final Object doInBackground(Object[] objArr) {
        Uri uri;
        pxe pxeVar;
        Uri[] uriArr = (Uri[]) objArr;
        if (uriArr.length == 1 && (uri = uriArr[0]) != null && (pxeVar = this.a) != null) {
            try {
                vle vleVar = (vle) pxeVar;
                Parcel R = vleVar.R();
                cwd.c(R, uri);
                Parcel T = vleVar.T(R, 1);
                Bitmap bitmap = (Bitmap) cwd.a(T, Bitmap.CREATOR);
                T.recycle();
                return bitmap;
            } catch (RemoteException e) {
                c.a(e, "Unable to call %s on %s.", "doFetch", pxe.class.getSimpleName());
            }
        }
        return null;
    }

    @Override
    public final void onPostExecute(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        mo2 mo2Var = this.b;
        if (mo2Var != null) {
            skd skdVar = (skd) mo2Var.f;
            if (skdVar != null) {
                skdVar.f(bitmap);
            }
            mo2Var.e = null;
        }
    }
}
