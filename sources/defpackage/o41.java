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
public final class o41 implements zmd {
    public static final t21 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public o41(defpackage.rs7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o41.<init>(rs7):void");
    }

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final ArrayList a(du5 du5Var) {
        Bitmap createBitmap;
        if (((myd) this.e) == null) {
            zzb();
        }
        if (((myd) this.e) != null) {
            Bitmap bitmap = du5Var.a;
            v2f.h(bitmap);
            int i = du5Var.d;
            int i2 = du5Var.b;
            int i3 = du5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                myd mydVar = (myd) this.e;
                v2f.h(mydVar);
                zv7 zv7Var = new zv7(createBitmap);
                Parcel R = mydVar.R();
                int i4 = fsd.a;
                R.writeStrongBinder(zv7Var);
                R.writeInt(1);
                int r = w4f.r(R, 20293);
                w4f.q(R, 2, 4);
                R.writeInt(-1);
                w4f.s(R, r);
                Parcel T = mydVar.T(R, 1);
                lne[] lneVarArr = (lne[]) T.createTypedArray(lne.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (lne lneVar : lneVarArr) {
                    arrayList.add(new cq5(lneVar.c, lneVar.d, lneVar.b, lneVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new qk7("Failed to run legacy image labeler.", e);
            }
        }
        throw new qk7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final void zzb() {
        IInterface nadVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((myd) this.e) == null) {
            try {
                IBinder b = xu3.c(context, xu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = x9e.b;
                if (b == null) {
                    nadVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof hhe) {
                        nadVar = (hhe) queryLocalInterface;
                    } else {
                        nadVar = new nad(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                myd Z = ((p4e) nadVar).Z(new zv7(context), (yxe) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    xy7.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new qk7("Failed to create legacy image labeler.", e);
            } catch (uu3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        xy7.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new qk7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        myd mydVar = (myd) this.e;
        if (mydVar != null) {
            try {
                mydVar.V(mydVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public o41(Context context, fq5 fq5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new yxe(1, -1, fq5Var.a, 1);
        t35.b.getClass();
        this.d = m45.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public o41(fa4 fa4Var, dr4 dr4Var, syb sybVar, mpf mpfVar, boolean z) {
        this.b = fa4Var;
        this.c = dr4Var;
        this.d = sybVar;
        this.e = mpfVar;
        this.a = z;
    }
}
