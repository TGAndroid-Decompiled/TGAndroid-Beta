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
public final class jve implements nnf {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public jve(Context context, Looper looper, y0c y0cVar) {
        this.c = new x5b(context.getApplicationContext(), (byte) 7);
        this.d = y0cVar.a(looper, null);
        this.e = y0cVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        a1c a1cVar = (a1c) this.d;
        if (z && z2) {
            a1cVar.f(new j64(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((a1c) this.e).g(new lse(this, atomicBoolean, (byte) 7), 1000L);
        a1cVar.f(new zc1(this, atomicBoolean, z, z2, (byte) 6));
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
    public final ArrayList e(p26 p26Var) {
        if (((nhh) this.e) == null) {
            zzb();
        }
        nhh nhhVar = (nhh) this.e;
        g4h.h(nhhVar);
        if (!this.a) {
            try {
                nhhVar.V(nhhVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new cu7("Failed to init thin image labeler.", e);
            }
        }
        int i = p26Var.b;
        int i2 = p26Var.c;
        int a = mbg.a(p26Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = p26Var.a;
        g4h.h(bitmap);
        v68 v68Var = new v68(bitmap);
        try {
            Parcel R = nhhVar.R();
            int i3 = tsf.a;
            R.writeStrongBinder(v68Var);
            R.writeInt(1);
            int r = g6h.r(R, 20293);
            g6h.q(R, 1, 4);
            R.writeInt(-1);
            g6h.q(R, 2, 4);
            R.writeInt(i);
            g6h.q(R, 3, 4);
            R.writeInt(i2);
            g6h.q(R, 4, 4);
            R.writeInt(a);
            g6h.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            g6h.s(R, r);
            Parcel T = nhhVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(xhh.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                xhh xhhVar = (xhh) obj;
                arrayList.add(new ny5(xhhVar.b, xhhVar.d, xhhVar.a, xhhVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new cu7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface ebfVar;
        Context context = (Context) this.c;
        if (((nhh) this.e) != null) {
            return;
        }
        try {
            IBinder b = lz3.c(context, lz3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = shh.b;
            if (b == null) {
                ebfVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof uhh) {
                    ebfVar = (uhh) queryLocalInterface;
                } else {
                    ebfVar = new ebf(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((phh) ebfVar).Z(new v68(context), new bih(((qy5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new cu7("Failed to create thin image labeler.", e);
        } catch (iz3 unused) {
            if (!this.b) {
                la8.a(context);
                this.b = true;
            }
            throw new cu7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        nhh nhhVar = (nhh) this.e;
        if (nhhVar != null) {
            try {
                nhhVar.V(nhhVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public jve(Context context, qy5 qy5Var) {
        this.c = context;
        this.d = qy5Var;
    }
}
