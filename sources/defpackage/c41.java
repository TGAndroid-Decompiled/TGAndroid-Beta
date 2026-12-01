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
public final class c41 implements vld {
    public static final h21 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public c41(defpackage.xr7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c41.<init>(xr7):void");
    }

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final ArrayList a(it5 it5Var) {
        Bitmap createBitmap;
        if (((ixd) this.e) == null) {
            zzb();
        }
        if (((ixd) this.e) != null) {
            Bitmap bitmap = it5Var.a;
            t1f.h(bitmap);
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
                ixd ixdVar = (ixd) this.e;
                t1f.h(ixdVar);
                fv7 fv7Var = new fv7(createBitmap);
                Parcel R = ixdVar.R();
                int i4 = brd.a;
                R.writeStrongBinder(fv7Var);
                R.writeInt(1);
                int r = u3f.r(R, 20293);
                u3f.q(R, 2, 4);
                R.writeInt(-1);
                u3f.s(R, r);
                Parcel T = ixdVar.T(R, 1);
                ime[] imeVarArr = (ime[]) T.createTypedArray(ime.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (ime imeVar : imeVarArr) {
                    arrayList.add(new hp5(imeVar.c, imeVar.d, imeVar.b, imeVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new vj7("Failed to run legacy image labeler.", e);
            }
        }
        throw new vj7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final void zzb() {
        IInterface k9dVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((ixd) this.e) == null) {
            try {
                IBinder b = du3.c(context, du3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = u8e.b;
                if (b == null) {
                    k9dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof ege) {
                        k9dVar = (ege) queryLocalInterface;
                    } else {
                        k9dVar = new k9d(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                ixd Z = ((l3e) k9dVar).Z(new fv7(context), (wwe) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    dy7.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new vj7("Failed to create legacy image labeler.", e);
            } catch (au3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        dy7.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new vj7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        ixd ixdVar = (ixd) this.e;
        if (ixdVar != null) {
            try {
                ixdVar.V(ixdVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public c41(Context context, kp5 kp5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new wwe(1, -1, kp5Var.a, 1);
        y25.b.getClass();
        this.d = r35.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public c41(k94 k94Var, jq4 jq4Var, uxb uxbVar, iof iofVar, boolean z) {
        this.b = k94Var;
        this.c = jq4Var;
        this.d = uxbVar;
        this.e = iofVar;
        this.a = z;
    }
}
