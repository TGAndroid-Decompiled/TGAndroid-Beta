package defpackage;

import android.app.Notification;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.Locale;
public final class c41 implements zld {
    public static final h21 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public c41(defpackage.bs7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c41.<init>(bs7):void");
    }

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final ArrayList a(it5 it5Var) {
        Bitmap createBitmap;
        if (((mxd) this.e) == null) {
            zzb();
        }
        if (((mxd) this.e) != null) {
            Bitmap bitmap = it5Var.a;
            x1f.h(bitmap);
            int i = it5Var.d;
            int i2 = it5Var.b;
            int i3 = it5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                mxd mxdVar = (mxd) this.e;
                x1f.h(mxdVar);
                jv7 jv7Var = new jv7(createBitmap);
                Parcel R = mxdVar.R();
                int i4 = frd.a;
                R.writeStrongBinder(jv7Var);
                R.writeInt(1);
                int r = y3f.r(R, 20293);
                y3f.q(R, 2, 4);
                R.writeInt(-1);
                y3f.s(R, r);
                Parcel T = mxdVar.T(R, 1);
                mme[] mmeVarArr = (mme[]) T.createTypedArray(mme.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (mme mmeVar : mmeVarArr) {
                    arrayList.add(new hp5(mmeVar.c, mmeVar.d, mmeVar.b, mmeVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new wj7("Failed to run legacy image labeler.", e);
            }
        }
        throw new wj7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final void zzb() {
        IInterface o9dVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((mxd) this.e) == null) {
            try {
                IBinder b = du3.c(context, du3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = y8e.b;
                if (b == null) {
                    o9dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof ige) {
                        o9dVar = (ige) queryLocalInterface;
                    } else {
                        o9dVar = new o9d(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                mxd Z = ((p3e) o9dVar).Z(new jv7(context), (axe) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    hy7.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new wj7("Failed to create legacy image labeler.", e);
            } catch (au3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        hy7.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new wj7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        mxd mxdVar = (mxd) this.e;
        if (mxdVar != null) {
            try {
                mxdVar.V(mxdVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public c41(Context context, kp5 kp5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new axe(1, -1, kp5Var.a, 1);
        y25.b.getClass();
        this.d = r35.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public c41(k94 k94Var, jq4 jq4Var, zxb zxbVar, mof mofVar, boolean z) {
        this.b = k94Var;
        this.c = jq4Var;
        this.d = zxbVar;
        this.e = mofVar;
        this.a = z;
    }
}
