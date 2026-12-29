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
public final class qpf implements phg {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public qpf(Context context, Looper looper, irb irbVar) {
        this.c = new ul9(context.getApplicationContext(), (byte) 13);
        this.d = irbVar.a(looper, null);
        this.e = irbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        krb krbVar = (krb) this.d;
        if (z && z2) {
            krbVar.f(new g34(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((krb) this.e).g(new lkf(this, atomicBoolean, (byte) 11), 1000L);
        krbVar.f(new sb1(this, atomicBoolean, z, z2, (byte) 6));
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
    public final ArrayList e(bx5 bx5Var) {
        if (((obi) this.e) == null) {
            zzb();
        }
        obi obiVar = (obi) this.e;
        ryh.h(obiVar);
        if (!this.a) {
            try {
                obiVar.V(obiVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new eo7("Failed to init thin image labeler.", e);
            }
        }
        int i = bx5Var.b;
        int i2 = bx5Var.c;
        int a = ifh.a(bx5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = bx5Var.a;
        ryh.h(bitmap);
        u08 u08Var = new u08(bitmap);
        try {
            Parcel R = obiVar.R();
            int i3 = vmg.a;
            R.writeStrongBinder(u08Var);
            R.writeInt(1);
            int r = n0i.r(R, 20293);
            n0i.q(R, 1, 4);
            R.writeInt(-1);
            n0i.q(R, 2, 4);
            R.writeInt(i);
            n0i.q(R, 3, 4);
            R.writeInt(i2);
            n0i.q(R, 4, 4);
            R.writeInt(a);
            n0i.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            n0i.s(R, r);
            Parcel T = obiVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(ybi.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                ybi ybiVar = (ybi) obj;
                arrayList.add(new at5(ybiVar.b, ybiVar.d, ybiVar.a, ybiVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new eo7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface i5gVar;
        Context context = (Context) this.c;
        if (((obi) this.e) != null) {
            return;
        }
        try {
            IBinder b = lw3.c(context, lw3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = tbi.b;
            if (b == null) {
                i5gVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof vbi) {
                    i5gVar = (vbi) queryLocalInterface;
                } else {
                    i5gVar = new i5g(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((qbi) i5gVar).Z(new u08(context), new dci(((dt5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new eo7("Failed to create thin image labeler.", e);
        } catch (iw3 unused) {
            if (!this.b) {
                l48.a(context);
                this.b = true;
            }
            throw new eo7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        obi obiVar = (obi) this.e;
        if (obiVar != null) {
            try {
                obiVar.V(obiVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public qpf(Context context, dt5 dt5Var) {
        this.c = context;
        this.d = dt5Var;
    }
}
