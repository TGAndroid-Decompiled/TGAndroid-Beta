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
public final class r31 implements vkd {
    public static final w11 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public r31(defpackage.yq7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r31.<init>(yq7):void");
    }

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final ArrayList a(ms5 ms5Var) {
        Bitmap createBitmap;
        if (((iwd) this.e) == null) {
            zzb();
        }
        if (((iwd) this.e) != null) {
            Bitmap bitmap = ms5Var.a;
            r0f.h(bitmap);
            int i = ms5Var.d;
            int i2 = ms5Var.b;
            int i3 = ms5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                iwd iwdVar = (iwd) this.e;
                r0f.h(iwdVar);
                eu7 eu7Var = new eu7(createBitmap);
                Parcel R = iwdVar.R();
                int i4 = bqd.a;
                R.writeStrongBinder(eu7Var);
                R.writeInt(1);
                int r = u2f.r(R, 20293);
                u2f.q(R, 2, 4);
                R.writeInt(-1);
                u2f.s(R, r);
                Parcel T = iwdVar.T(R, 1);
                jle[] jleVarArr = (jle[]) T.createTypedArray(jle.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (jle jleVar : jleVarArr) {
                    arrayList.add(new lo5(jleVar.c, jleVar.d, jleVar.b, jleVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new vi7("Failed to run legacy image labeler.", e);
            }
        }
        throw new vi7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final void zzb() {
        IInterface k8dVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((iwd) this.e) == null) {
            try {
                IBinder b = jt3.c(context, jt3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = u7e.b;
                if (b == null) {
                    k8dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof ffe) {
                        k8dVar = (ffe) queryLocalInterface;
                    } else {
                        k8dVar = new k8d(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                iwd Z = ((m2e) k8dVar).Z(new eu7(context), (xve) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    cx7.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new vi7("Failed to create legacy image labeler.", e);
            } catch (gt3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        cx7.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new vi7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        iwd iwdVar = (iwd) this.e;
        if (iwdVar != null) {
            try {
                iwdVar.V(iwdVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public r31(Context context, oo5 oo5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new xve(1, -1, oo5Var.a, 1);
        a25.b.getClass();
        this.d = u25.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public r31(p84 p84Var, np4 np4Var, rwb rwbVar, jnf jnfVar, boolean z) {
        this.b = p84Var;
        this.c = np4Var;
        this.d = rwbVar;
        this.e = jnfVar;
        this.a = z;
    }
}
