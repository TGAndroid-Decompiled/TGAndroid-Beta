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
public final class dzc implements hrd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public dzc(Context context, Looper looper, wqb wqbVar) {
        this.c = new eza(context.getApplicationContext(), (byte) 6);
        this.d = wqbVar.a(looper, null);
        this.e = wqbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        yqb yqbVar = (yqb) this.d;
        if (z && z2) {
            yqbVar.e(new m24(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((yqb) this.e).a.postDelayed(new xxc(this, atomicBoolean, (byte) 5), 1000L);
        yqbVar.e(new pb1(this, atomicBoolean, z, z2, (byte) 6));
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
    public final ArrayList d(sw5 sw5Var) {
        if (((jlf) this.e) == null) {
            zzb();
        }
        jlf jlfVar = (jlf) this.e;
        j7f.h(jlfVar);
        if (!this.a) {
            try {
                jlfVar.V(jlfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new an7("Failed to init thin image labeler.", e);
            }
        }
        int i = sw5Var.b;
        int i2 = sw5Var.c;
        int a = q8e.a(sw5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = sw5Var.a;
        j7f.h(bitmap);
        hz7 hz7Var = new hz7(bitmap);
        try {
            Parcel R = jlfVar.R();
            int i3 = mwd.a;
            R.writeStrongBinder(hz7Var);
            R.writeInt(1);
            int r = m9f.r(R, 20293);
            m9f.q(R, 1, 4);
            R.writeInt(-1);
            m9f.q(R, 2, 4);
            R.writeInt(i);
            m9f.q(R, 3, 4);
            R.writeInt(i2);
            m9f.q(R, 4, 4);
            R.writeInt(a);
            m9f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            m9f.s(R, r);
            Parcel T = jlfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(tlf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                tlf tlfVar = (tlf) obj;
                arrayList.add(new rs5(tlfVar.b, tlfVar.d, tlfVar.a, tlfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new an7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface uedVar;
        Context context = (Context) this.c;
        if (((jlf) this.e) != null) {
            return;
        }
        try {
            IBinder b = vv3.c(context, vv3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = olf.b;
            if (b == null) {
                uedVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof qlf) {
                    uedVar = (qlf) queryLocalInterface;
                } else {
                    uedVar = new ued(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((llf) uedVar).Z(new hz7(context), new ylf(((us5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new an7("Failed to create thin image labeler.", e);
        } catch (sv3 unused) {
            if (!this.b) {
                m28.a(context);
                this.b = true;
            }
            throw new an7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        jlf jlfVar = (jlf) this.e;
        if (jlfVar != null) {
            try {
                jlfVar.V(jlfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public dzc(Context context, us5 us5Var) {
        this.c = context;
        this.d = us5Var;
    }
}
