package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
public final class utc implements vld {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public utc(Context context, Looper looper, ulb ulbVar) {
        this.c = new mob(context.getApplicationContext(), (byte) 3);
        this.d = ulbVar.a(looper, null);
        this.e = ulbVar.a(Looper.getMainLooper(), null);
    }

    @Override
    public final ArrayList a(it5 it5Var) {
        if (((yff) this.e) == null) {
            zzb();
        }
        yff yffVar = (yff) this.e;
        t1f.h(yffVar);
        if (!this.a) {
            try {
                yffVar.V(yffVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new vj7("Failed to init thin image labeler.", e);
            }
        }
        int i = it5Var.b;
        int i2 = it5Var.c;
        int a = m2e.a(it5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = it5Var.a;
        t1f.h(bitmap);
        fv7 fv7Var = new fv7(bitmap);
        try {
            Parcel R = yffVar.R();
            int i3 = brd.a;
            R.writeStrongBinder(fv7Var);
            R.writeInt(1);
            int r = u3f.r(R, 20293);
            u3f.q(R, 1, 4);
            R.writeInt(-1);
            u3f.q(R, 2, 4);
            R.writeInt(i);
            u3f.q(R, 3, 4);
            R.writeInt(i2);
            u3f.q(R, 4, 4);
            R.writeInt(a);
            u3f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            u3f.s(R, r);
            Parcel T = yffVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(igf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                igf igfVar = (igf) obj;
                arrayList.add(new hp5(igfVar.b, igfVar.d, igfVar.a, igfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new vj7("Failed to run thin image labeler.", e2);
        }
    }

    public final void b(boolean z, boolean z2) {
        wlb wlbVar = (wlb) this.d;
        if (z && z2) {
            wlbVar.e(new u04(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((wlb) this.e).a.postDelayed(new ooc(this, atomicBoolean, (byte) 13), 1000L);
        wlbVar.e(new pa1(this, atomicBoolean, z, z2, (byte) 6));
    }

    public final void c(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                b(true, z);
            }
        }
    }

    @Override
    public final void zzb() {
        IInterface k9dVar;
        Context context = (Context) this.c;
        if (((yff) this.e) != null) {
            return;
        }
        try {
            IBinder b = du3.c(context, du3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = dgf.b;
            if (b == null) {
                k9dVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof fgf) {
                    k9dVar = (fgf) queryLocalInterface;
                } else {
                    k9dVar = new k9d(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((agf) k9dVar).Z(new fv7(context), new ngf(((kp5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new vj7("Failed to create thin image labeler.", e);
        } catch (au3 unused) {
            if (!this.b) {
                dy7.a(context);
                this.b = true;
            }
            throw new vj7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        yff yffVar = (yff) this.e;
        if (yffVar != null) {
            try {
                yffVar.V(yffVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public utc(Context context, kp5 kp5Var) {
        this.c = context;
        this.d = kp5Var;
    }
}
