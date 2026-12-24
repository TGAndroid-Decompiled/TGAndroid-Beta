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
public final class o2d implements tud {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public o2d(Context context, Looper looper, itb itbVar) {
        this.c = new awb(context.getApplicationContext(), (byte) 3);
        this.d = itbVar.a(looper, null);
        this.e = itbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        ktb ktbVar = (ktb) this.d;
        if (z && z2) {
            ktbVar.e(new m24(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((ktb) this.e).a.postDelayed(new dtc(this, atomicBoolean, (byte) 22), 1000L);
        ktbVar.e(new mb1(this, atomicBoolean, z, z2, (byte) 6));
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
    public final ArrayList d(fx5 fx5Var) {
        if (((vof) this.e) == null) {
            zzb();
        }
        vof vofVar = (vof) this.e;
        raf.h(vofVar);
        if (!this.a) {
            try {
                vofVar.V(vofVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new fo7("Failed to init thin image labeler.", e);
            }
        }
        int i = fx5Var.b;
        int i2 = fx5Var.c;
        int a = gbe.a(fx5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = fx5Var.a;
        raf.h(bitmap);
        o08 o08Var = new o08(bitmap);
        try {
            Parcel R = vofVar.R();
            int i3 = a0e.a;
            R.writeStrongBinder(o08Var);
            R.writeInt(1);
            int r = ucf.r(R, 20293);
            ucf.q(R, 1, 4);
            R.writeInt(-1);
            ucf.q(R, 2, 4);
            R.writeInt(i);
            ucf.q(R, 3, 4);
            R.writeInt(i2);
            ucf.q(R, 4, 4);
            R.writeInt(a);
            ucf.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            ucf.s(R, r);
            Parcel T = vofVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(fpf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                fpf fpfVar = (fpf) obj;
                arrayList.add(new ft5(fpfVar.b, fpfVar.d, fpfVar.a, fpfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new fo7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface iidVar;
        Context context = (Context) this.c;
        if (((vof) this.e) != null) {
            return;
        }
        try {
            IBinder b = xv3.c(context, xv3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = apf.b;
            if (b == null) {
                iidVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof cpf) {
                    iidVar = (cpf) queryLocalInterface;
                } else {
                    iidVar = new iid(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((xof) iidVar).Z(new o08(context), new kpf(((it5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new fo7("Failed to create thin image labeler.", e);
        } catch (uv3 unused) {
            if (!this.b) {
                c48.a(context);
                this.b = true;
            }
            throw new fo7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        vof vofVar = (vof) this.e;
        if (vofVar != null) {
            try {
                vofVar.V(vofVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public o2d(Context context, it5 it5Var) {
        this.c = context;
        this.d = it5Var;
    }
}
