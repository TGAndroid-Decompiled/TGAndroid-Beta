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
public final class uuc implements zmd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public uuc(Context context, Looper looper, rmb rmbVar) {
        this.c = new jpb(context.getApplicationContext(), (byte) 3);
        this.d = rmbVar.a(looper, null);
        this.e = rmbVar.a(Looper.getMainLooper(), null);
    }

    @Override
    public final ArrayList a(du5 du5Var) {
        if (((chf) this.e) == null) {
            zzb();
        }
        chf chfVar = (chf) this.e;
        v2f.h(chfVar);
        if (!this.a) {
            try {
                chfVar.V(chfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new qk7("Failed to init thin image labeler.", e);
            }
        }
        int i = du5Var.b;
        int i2 = du5Var.c;
        int a = q3e.a(du5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = du5Var.a;
        v2f.h(bitmap);
        zv7 zv7Var = new zv7(bitmap);
        try {
            Parcel R = chfVar.R();
            int i3 = fsd.a;
            R.writeStrongBinder(zv7Var);
            R.writeInt(1);
            int r = w4f.r(R, 20293);
            w4f.q(R, 1, 4);
            R.writeInt(-1);
            w4f.q(R, 2, 4);
            R.writeInt(i);
            w4f.q(R, 3, 4);
            R.writeInt(i2);
            w4f.q(R, 4, 4);
            R.writeInt(a);
            w4f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            w4f.s(R, r);
            Parcel T = chfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(mhf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                mhf mhfVar = (mhf) obj;
                arrayList.add(new cq5(mhfVar.b, mhfVar.d, mhfVar.a, mhfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new qk7("Failed to run thin image labeler.", e2);
        }
    }

    public final void b(boolean z, boolean z2) {
        tmb tmbVar = (tmb) this.d;
        if (z && z2) {
            tmbVar.e(new p14(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((tmb) this.e).a.postDelayed(new jmc(this, atomicBoolean, (byte) 14), 1000L);
        tmbVar.e(new bb1(this, atomicBoolean, z, z2, (byte) 6));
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
        IInterface nadVar;
        Context context = (Context) this.c;
        if (((chf) this.e) != null) {
            return;
        }
        try {
            IBinder b = xu3.c(context, xu3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = hhf.b;
            if (b == null) {
                nadVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof jhf) {
                    nadVar = (jhf) queryLocalInterface;
                } else {
                    nadVar = new nad(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((ehf) nadVar).Z(new zv7(context), new rhf(((fq5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new qk7("Failed to create thin image labeler.", e);
        } catch (uu3 unused) {
            if (!this.b) {
                xy7.a(context);
                this.b = true;
            }
            throw new qk7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        chf chfVar = (chf) this.e;
        if (chfVar != null) {
            try {
                chfVar.V(chfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public uuc(Context context, fq5 fq5Var) {
        this.c = context;
        this.d = fq5Var;
    }
}
