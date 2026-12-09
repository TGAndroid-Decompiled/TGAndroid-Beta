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
public final class kxc implements mpd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public kxc(Context context, Looper looper, ipb ipbVar) {
        this.c = new yxa(context.getApplicationContext(), (byte) 6);
        this.d = ipbVar.a(looper, null);
        this.e = ipbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        kpb kpbVar = (kpb) this.d;
        if (z && z2) {
            kpbVar.e(new z14(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((kpb) this.e).a.postDelayed(new gwc(this, atomicBoolean, (byte) 5), 1000L);
        kpbVar.e(new mb1(this, atomicBoolean, z, z2, (byte) 6));
    }

    public final void b(boolean z) {
        if (this.b != z) {
            this.b = z;
            if (this.a) {
                a(true, z);
            }
        }
    }

    @Override
    public final ArrayList d(wv5 wv5Var) {
        if (((pjf) this.e) == null) {
            zzb();
        }
        pjf pjfVar = (pjf) this.e;
        o5f.h(pjfVar);
        if (!this.a) {
            try {
                pjfVar.V(pjfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new nm7("Failed to init thin image labeler.", e);
            }
        }
        int i = wv5Var.b;
        int i2 = wv5Var.c;
        int a = d6e.a(wv5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = wv5Var.a;
        o5f.h(bitmap);
        uy7 uy7Var = new uy7(bitmap);
        try {
            Parcel R = pjfVar.R();
            int i3 = rud.a;
            R.writeStrongBinder(uy7Var);
            R.writeInt(1);
            int r = r7f.r(R, 20293);
            r7f.q(R, 1, 4);
            R.writeInt(-1);
            r7f.q(R, 2, 4);
            R.writeInt(i);
            r7f.q(R, 3, 4);
            R.writeInt(i2);
            r7f.q(R, 4, 4);
            R.writeInt(a);
            r7f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            r7f.s(R, r);
            Parcel T = pjfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(zjf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                zjf zjfVar = (zjf) obj;
                arrayList.add(new vr5(zjfVar.b, zjfVar.d, zjfVar.a, zjfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new nm7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface addVar;
        Context context = (Context) this.c;
        if (((pjf) this.e) != null) {
            return;
        }
        try {
            IBinder b = hv3.c(context, hv3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = ujf.b;
            if (b == null) {
                addVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof wjf) {
                    addVar = (wjf) queryLocalInterface;
                } else {
                    addVar = new add(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((rjf) addVar).Z(new uy7(context), new ekf(((yr5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new nm7("Failed to create thin image labeler.", e);
        } catch (ev3 unused) {
            if (!this.b) {
                r18.a(context);
                this.b = true;
            }
            throw new nm7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        pjf pjfVar = (pjf) this.e;
        if (pjfVar != null) {
            try {
                pjfVar.V(pjfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public kxc(Context context, yr5 yr5Var) {
        this.c = context;
        this.d = yr5Var;
    }
}
