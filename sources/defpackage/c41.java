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
public final class c41 implements yld {
    public static final h21 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public c41(defpackage.as7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c41.<init>(as7):void");
    }

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final ArrayList a(jt5 jt5Var) {
        Bitmap createBitmap;
        if (((lxd) this.e) == null) {
            zzb();
        }
        if (((lxd) this.e) != null) {
            Bitmap bitmap = jt5Var.a;
            w1f.h(bitmap);
            int i = jt5Var.d;
            int i2 = jt5Var.b;
            int i3 = jt5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                lxd lxdVar = (lxd) this.e;
                w1f.h(lxdVar);
                iv7 iv7Var = new iv7(createBitmap);
                Parcel R = lxdVar.R();
                int i4 = erd.a;
                R.writeStrongBinder(iv7Var);
                R.writeInt(1);
                int r = x3f.r(R, 20293);
                x3f.q(R, 2, 4);
                R.writeInt(-1);
                x3f.s(R, r);
                Parcel T = lxdVar.T(R, 1);
                lme[] lmeVarArr = (lme[]) T.createTypedArray(lme.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (lme lmeVar : lmeVarArr) {
                    arrayList.add(new ip5(lmeVar.c, lmeVar.d, lmeVar.b, lmeVar.a));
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
        IInterface n9dVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((lxd) this.e) == null) {
            try {
                IBinder b = eu3.c(context, eu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = x8e.b;
                if (b == null) {
                    n9dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof hge) {
                        n9dVar = (hge) queryLocalInterface;
                    } else {
                        n9dVar = new n9d(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                lxd Z = ((o3e) n9dVar).Z(new iv7(context), (zwe) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    gy7.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new wj7("Failed to create legacy image labeler.", e);
            } catch (bu3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        gy7.a(context);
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
        lxd lxdVar = (lxd) this.e;
        if (lxdVar != null) {
            try {
                lxdVar.V(lxdVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public c41(Context context, lp5 lp5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new zwe(1, -1, lp5Var.a, 1);
        z25.b.getClass();
        this.d = s35.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public c41(l94 l94Var, kq4 kq4Var, xxb xxbVar, lof lofVar, boolean z) {
        this.b = l94Var;
        this.c = kq4Var;
        this.d = xxbVar;
        this.e = lofVar;
        this.a = z;
    }
}
