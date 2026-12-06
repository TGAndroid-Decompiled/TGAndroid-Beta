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
public final class u41 implements tod {
    public static final z21 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public u41(defpackage.lu7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u41.<init>(lu7):void");
    }

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final ArrayList a(su5 su5Var) {
        Bitmap createBitmap;
        if (((f0e) this.e) == null) {
            zzb();
        }
        if (((f0e) this.e) != null) {
            Bitmap bitmap = su5Var.a;
            r4f.h(bitmap);
            int i = su5Var.d;
            int i2 = su5Var.b;
            int i3 = su5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                f0e f0eVar = (f0e) this.e;
                r4f.h(f0eVar);
                px7 px7Var = new px7(createBitmap);
                Parcel R = f0eVar.R();
                int i4 = ztd.a;
                R.writeStrongBinder(px7Var);
                R.writeInt(1);
                int r = u6f.r(R, 20293);
                u6f.q(R, 2, 4);
                R.writeInt(-1);
                u6f.s(R, r);
                Parcel T = f0eVar.T(R, 1);
                fpe[] fpeVarArr = (fpe[]) T.createTypedArray(fpe.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (fpe fpeVar : fpeVarArr) {
                    arrayList.add(new rq5(fpeVar.c, fpeVar.d, fpeVar.b, fpeVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new hl7("Failed to run legacy image labeler.", e);
            }
        }
        throw new hl7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final void zzb() {
        IInterface hcdVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((f0e) this.e) == null) {
            try {
                IBinder b = dv3.c(context, dv3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = rbe.b;
                if (b == null) {
                    hcdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof bje) {
                        hcdVar = (bje) queryLocalInterface;
                    } else {
                        hcdVar = new hcd(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                f0e Z = ((j6e) hcdVar).Z(new px7(context), (sze) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    m08.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new hl7("Failed to create legacy image labeler.", e);
            } catch (av3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        m08.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new hl7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        f0e f0eVar = (f0e) this.e;
        if (f0eVar != null) {
            try {
                f0eVar.V(f0eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public u41(Context context, uq5 uq5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new sze(1, -1, uq5Var.a, 1);
        i45.b.getClass();
        this.d = b55.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public u41(ia4 ia4Var, or4 or4Var, o0c o0cVar, grf grfVar, boolean z) {
        this.b = ia4Var;
        this.c = or4Var;
        this.d = o0cVar;
        this.e = grfVar;
        this.a = z;
    }
}
