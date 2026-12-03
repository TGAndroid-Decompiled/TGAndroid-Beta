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
public final class tuc implements ymd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public tuc(Context context, Looper looper, qmb qmbVar) {
        this.c = new ipb(context.getApplicationContext(), (byte) 3);
        this.d = qmbVar.a(looper, null);
        this.e = qmbVar.a(Looper.getMainLooper(), null);
    }

    @Override
    public final ArrayList a(cu5 cu5Var) {
        if (((bhf) this.e) == null) {
            zzb();
        }
        bhf bhfVar = (bhf) this.e;
        u2f.h(bhfVar);
        if (!this.a) {
            try {
                bhfVar.V(bhfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new pk7("Failed to init thin image labeler.", e);
            }
        }
        int i = cu5Var.b;
        int i2 = cu5Var.c;
        int a = p3e.a(cu5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = cu5Var.a;
        u2f.h(bitmap);
        yv7 yv7Var = new yv7(bitmap);
        try {
            Parcel R = bhfVar.R();
            int i3 = esd.a;
            R.writeStrongBinder(yv7Var);
            R.writeInt(1);
            int r = v4f.r(R, 20293);
            v4f.q(R, 1, 4);
            R.writeInt(-1);
            v4f.q(R, 2, 4);
            R.writeInt(i);
            v4f.q(R, 3, 4);
            R.writeInt(i2);
            v4f.q(R, 4, 4);
            R.writeInt(a);
            v4f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            v4f.s(R, r);
            Parcel T = bhfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(lhf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                lhf lhfVar = (lhf) obj;
                arrayList.add(new bq5(lhfVar.b, lhfVar.d, lhfVar.a, lhfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new pk7("Failed to run thin image labeler.", e2);
        }
    }

    public final void b(boolean z, boolean z2) {
        smb smbVar = (smb) this.d;
        if (z && z2) {
            smbVar.e(new p14(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((smb) this.e).a.postDelayed(new imc(this, atomicBoolean, (byte) 14), 1000L);
        smbVar.e(new bb1(this, atomicBoolean, z, z2, (byte) 6));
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
        IInterface madVar;
        Context context = (Context) this.c;
        if (((bhf) this.e) != null) {
            return;
        }
        try {
            IBinder b = xu3.c(context, xu3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = ghf.b;
            if (b == null) {
                madVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof ihf) {
                    madVar = (ihf) queryLocalInterface;
                } else {
                    madVar = new mad(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((dhf) madVar).Z(new yv7(context), new qhf(((eq5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new pk7("Failed to create thin image labeler.", e);
        } catch (uu3 unused) {
            if (!this.b) {
                wy7.a(context);
                this.b = true;
            }
            throw new pk7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        bhf bhfVar = (bhf) this.e;
        if (bhfVar != null) {
            try {
                bhfVar.V(bhfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public tuc(Context context, eq5 eq5Var) {
        this.c = context;
        this.d = eq5Var;
    }
}
