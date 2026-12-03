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
public final class o41 implements ymd {
    public static final t21 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public o41(defpackage.qs7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o41.<init>(qs7):void");
    }

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final ArrayList a(cu5 cu5Var) {
        Bitmap createBitmap;
        if (((lyd) this.e) == null) {
            zzb();
        }
        if (((lyd) this.e) != null) {
            Bitmap bitmap = cu5Var.a;
            u2f.h(bitmap);
            int i = cu5Var.d;
            int i2 = cu5Var.b;
            int i3 = cu5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                lyd lydVar = (lyd) this.e;
                u2f.h(lydVar);
                yv7 yv7Var = new yv7(createBitmap);
                Parcel R = lydVar.R();
                int i4 = esd.a;
                R.writeStrongBinder(yv7Var);
                R.writeInt(1);
                int r = v4f.r(R, 20293);
                v4f.q(R, 2, 4);
                R.writeInt(-1);
                v4f.s(R, r);
                Parcel T = lydVar.T(R, 1);
                kne[] kneVarArr = (kne[]) T.createTypedArray(kne.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (kne kneVar : kneVarArr) {
                    arrayList.add(new bq5(kneVar.c, kneVar.d, kneVar.b, kneVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new pk7("Failed to run legacy image labeler.", e);
            }
        }
        throw new pk7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final void zzb() {
        IInterface madVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((lyd) this.e) == null) {
            try {
                IBinder b = xu3.c(context, xu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = w9e.b;
                if (b == null) {
                    madVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof ghe) {
                        madVar = (ghe) queryLocalInterface;
                    } else {
                        madVar = new mad(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                lyd Z = ((o4e) madVar).Z(new yv7(context), (xxe) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    wy7.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new pk7("Failed to create legacy image labeler.", e);
            } catch (uu3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        wy7.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new pk7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        lyd lydVar = (lyd) this.e;
        if (lydVar != null) {
            try {
                lydVar.V(lydVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public o41(Context context, eq5 eq5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new xxe(1, -1, eq5Var.a, 1);
        s35.b.getClass();
        this.d = l45.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public o41(ea4 ea4Var, cr4 cr4Var, ryb rybVar, lpf lpfVar, boolean z) {
        this.b = ea4Var;
        this.c = cr4Var;
        this.d = rybVar;
        this.e = lpfVar;
        this.a = z;
    }
}
