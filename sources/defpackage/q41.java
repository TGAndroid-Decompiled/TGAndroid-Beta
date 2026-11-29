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
public final class q41 implements pjd {
    public static final v21 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public q41(defpackage.bq7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q41.<init>(bq7):void");
    }

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final ArrayList a(es5 es5Var) {
        Bitmap createBitmap;
        if (((cvd) this.e) == null) {
            zzb();
        }
        if (((cvd) this.e) != null) {
            Bitmap bitmap = es5Var.a;
            hze.h(bitmap);
            int i = es5Var.d;
            int i2 = es5Var.b;
            int i3 = es5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                cvd cvdVar = (cvd) this.e;
                hze.h(cvdVar);
                gt7 gt7Var = new gt7(createBitmap);
                Parcel R = cvdVar.R();
                int i4 = vod.a;
                R.writeStrongBinder(gt7Var);
                R.writeInt(1);
                int r = m1f.r(R, 20293);
                m1f.q(R, 2, 4);
                R.writeInt(-1);
                m1f.s(R, r);
                Parcel T = cvdVar.T(R, 1);
                dke[] dkeVarArr = (dke[]) T.createTypedArray(dke.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (dke dkeVar : dkeVarArr) {
                    arrayList.add(new co5(dkeVar.c, dkeVar.d, dkeVar.b, dkeVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new oi7("Failed to run legacy image labeler.", e);
            }
        }
        throw new oi7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final void zzb() {
        IInterface e7dVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((cvd) this.e) == null) {
            try {
                IBinder b = eu3.c(context, eu3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = o6e.b;
                if (b == null) {
                    e7dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof zde) {
                        e7dVar = (zde) queryLocalInterface;
                    } else {
                        e7dVar = new e7d(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                cvd Z = ((g1e) e7dVar).Z(new gt7(context), (que) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    ew7.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new oi7("Failed to create legacy image labeler.", e);
            } catch (bu3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        ew7.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new oi7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        cvd cvdVar = (cvd) this.e;
        if (cvdVar != null) {
            try {
                cvdVar.V(cvdVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public q41(Context context, fo5 fo5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new que(1, -1, fo5Var.a, 1);
        b25.b.getClass();
        this.d = u25.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public q41(h94 h94Var, np4 np4Var, wvb wvbVar, dmf dmfVar, boolean z) {
        this.b = h94Var;
        this.c = np4Var;
        this.d = wvbVar;
        this.e = dmfVar;
        this.a = z;
    }
}
