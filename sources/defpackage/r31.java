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
public final class r31 implements djd {
    public static final w11 f = new Object();
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;

    public r31(defpackage.rp7 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r31.<init>(rp7):void");
    }

    public static void b(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override
    public final ArrayList a(ir5 ir5Var) {
        Bitmap createBitmap;
        if (((qud) this.e) == null) {
            zzb();
        }
        if (((qud) this.e) != null) {
            Bitmap bitmap = ir5Var.a;
            vye.h(bitmap);
            int i = ir5Var.d;
            int i2 = ir5Var.b;
            int i3 = ir5Var.c;
            if (i == 0) {
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3);
            } else {
                Matrix matrix = new Matrix();
                matrix.postRotate(i);
                createBitmap = Bitmap.createBitmap(bitmap, 0, 0, i2, i3, matrix, true);
            }
            try {
                qud qudVar = (qud) this.e;
                vye.h(qudVar);
                ws7 ws7Var = new ws7(createBitmap);
                Parcel R = qudVar.R();
                int i4 = jod.a;
                R.writeStrongBinder(ws7Var);
                R.writeInt(1);
                int r = a1f.r(R, 20293);
                a1f.q(R, 2, 4);
                R.writeInt(-1);
                a1f.s(R, r);
                Parcel T = qudVar.T(R, 1);
                qje[] qjeVarArr = (qje[]) T.createTypedArray(qje.CREATOR);
                T.recycle();
                ArrayList arrayList = new ArrayList();
                for (qje qjeVar : qjeVarArr) {
                    arrayList.add(new hn5(qjeVar.c, qjeVar.d, qjeVar.b, qjeVar.a));
                }
                return arrayList;
            } catch (RemoteException e) {
                throw new sh7("Failed to run legacy image labeler.", e);
            }
        }
        throw new sh7("Waiting for the image labeling module to be downloaded. Please wait.", 14);
    }

    @Override
    public final void zzb() {
        IInterface s6dVar;
        String str = (String) this.d;
        Context context = (Context) this.b;
        Log.d("LegacyLabelDelegate", "Try to load legacy label module.");
        if (((qud) this.e) == null) {
            try {
                IBinder b = ft3.c(context, ft3.b, str).b("com.google.android.gms.vision.label.ChimeraNativeImageLabelerCreator");
                int i = b6e.b;
                if (b == null) {
                    s6dVar = null;
                } else {
                    IInterface queryLocalInterface = b.queryLocalInterface("com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator");
                    if (queryLocalInterface instanceof lde) {
                        s6dVar = (lde) queryLocalInterface;
                    } else {
                        s6dVar = new s6d(b, "com.google.android.gms.vision.label.internal.client.INativeImageLabelerCreator", (byte) 7);
                    }
                }
                qud Z = ((t0e) s6dVar).Z(new ws7(context), (eue) this.c);
                this.e = Z;
                if (Z == null && !this.a) {
                    Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                    vv7.a(context);
                    this.a = true;
                }
            } catch (RemoteException e) {
                throw new sh7("Failed to create legacy image labeler.", e);
            } catch (ct3 e2) {
                if (!str.equals("com.google.android.gms.vision.dynamite")) {
                    if (!this.a) {
                        Log.d("LegacyLabelDelegate", "Request ICA optional module download.");
                        vv7.a(context);
                        this.a = true;
                        return;
                    }
                    return;
                }
                throw new sh7("Failed to load deprecated vision dynamite module.", e2);
            }
        }
    }

    @Override
    public final void zzc() {
        qud qudVar = (qud) this.e;
        if (qudVar != null) {
            try {
                qudVar.V(qudVar.R(), 2);
            } catch (RemoteException e) {
                Log.e("LegacyLabelDelegate", "Failed to release legacy image labeler.", e);
            }
            this.e = null;
        }
    }

    public r31(Context context, kn5 kn5Var) {
        this.b = context;
        Locale.getDefault().getLanguage().equals(Locale.ENGLISH.getLanguage());
        this.c = new eue(1, -1, kn5Var.a, 1);
        g15.b.getClass();
        this.d = z15.a(context) >= 200400000 ? "com.google.android.gms.vision.ica" : "com.google.android.gms.vision.dynamite";
    }

    public r31(n84 n84Var, ip4 ip4Var, kvb kvbVar, rlf rlfVar, boolean z) {
        this.b = n84Var;
        this.c = ip4Var;
        this.d = kvbVar;
        this.e = rlfVar;
        this.a = z;
    }
}
