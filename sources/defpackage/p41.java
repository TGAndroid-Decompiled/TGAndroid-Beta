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
public final class p41 implements ood {
    public static final u21 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public p41(defpackage.eu7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p41.<init>(eu7):void");
    }

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final ArrayList a(lu5 lu5Var) {
        Bitmap createBitmap;
        if (((b0e) this.e) == null) {
            zzb();
        }
        if (((b0e) this.e) != null) {
            Bitmap bitmap = lu5Var.a;
            n4f.h(bitmap);
            int i = lu5Var.d;
            int i2 = lu5Var.b;
            int i3 = lu5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                b0e b0eVar = (b0e) this.e;
                n4f.h(b0eVar);
                ix7 ix7Var = new ix7(createBitmap);
                Parcel R = b0eVar.R();
                int i4 = utd.a;
                R.writeStrongBinder(ix7Var);
                R.writeInt(1);
                int r = q6f.r(R, 20293);
                q6f.q(R, 2, 4);
                R.writeInt(-1);
                q6f.s(R, r);
                Parcel T = b0eVar.T(R, 1);
                zoe[] zoeVarArr = (zoe[]) T.createTypedArray(zoe.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (zoe zoeVar : zoeVarArr) {
                    arrayList.add(new kq5(zoeVar.c, zoeVar.d, zoeVar.b, zoeVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new bl7("Failed to run legacy image labeler.", e);
            }
        }
        throw new bl7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final void zzb() {
        IInterface bcdVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((b0e) this.e) == null) {
            try {
                IBinder b = zu3.c(context, zu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = mbe.b;
                if (b == null) {
                    bcdVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof wie) {
                        bcdVar = (wie) queryLocalInterface;
                    } else {
                        bcdVar = new bcd(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                b0e Z = ((e6e) bcdVar).Z(new ix7(context), (oze) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    f08.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new bl7("Failed to create legacy image labeler.", e);
            } catch (wu3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        f08.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new bl7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        b0e b0eVar = (b0e) this.e;
        if (b0eVar != null) {
            try {
                b0eVar.V(b0eVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public p41(Context context, nq5 nq5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new oze(1, -1, nq5Var.a, 1);
        c45.b.getClass();
        this.d = v45.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public p41(ea4 ea4Var, mr4 mr4Var, h0c h0cVar, arf arfVar, boolean z) {
        this.b = ea4Var;
        this.c = mr4Var;
        this.d = h0cVar;
        this.e = arfVar;
        this.a = z;
    }
}
