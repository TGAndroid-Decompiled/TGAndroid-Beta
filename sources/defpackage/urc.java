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
public final class urc implements pjd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public urc(Context context, Looper looper, vjb vjbVar) {
        this.c = new nmb(context.getApplicationContext(), (byte) 3);
        this.d = vjbVar.a(looper, null);
        this.e = vjbVar.a(Looper.getMainLooper(), null);
    }

    @Override
    public final ArrayList a(es5 es5Var) {
        if (((tdf) this.e) == null) {
            zzb();
        }
        tdf tdfVar = (tdf) this.e;
        hze.h(tdfVar);
        if (!this.a) {
            try {
                tdfVar.V(tdfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new oi7("Failed to init thin image labeler.", e);
            }
        }
        int i = es5Var.b;
        int i2 = es5Var.c;
        int a = a0e.a(es5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = es5Var.a;
        hze.h(bitmap);
        gt7 gt7Var = new gt7(bitmap);
        try {
            Parcel R = tdfVar.R();
            int i3 = vod.a;
            R.writeStrongBinder(gt7Var);
            R.writeInt(1);
            int r = m1f.r(R, 20293);
            m1f.q(R, 1, 4);
            R.writeInt(-1);
            m1f.q(R, 2, 4);
            R.writeInt(i);
            m1f.q(R, 3, 4);
            R.writeInt(i2);
            m1f.q(R, 4, 4);
            R.writeInt(a);
            m1f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            m1f.s(R, r);
            Parcel T = tdfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(def.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                def defVar = (def) obj;
                arrayList.add(new co5(defVar.b, defVar.d, defVar.a, defVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new oi7("Failed to run thin image labeler.", e2);
        }
    }

    public final void b(boolean z, boolean z2) {
        xjb xjbVar = (xjb) this.d;
        if (z && z2) {
            xjbVar.e(new r04(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((xjb) this.e).a.postDelayed(new xmc(this, atomicBoolean, (byte) 10), 1000L);
        xjbVar.e(new db1(this, atomicBoolean, z, z2, (byte) 5));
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
        IInterface e7dVar;
        Context context = (Context) this.c;
        if (((tdf) this.e) != null) {
            return;
        }
        try {
            IBinder b = eu3.c(context, eu3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = ydf.b;
            if (b == null) {
                e7dVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof aef) {
                    e7dVar = (aef) queryLocalInterface;
                } else {
                    e7dVar = new e7d(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((vdf) e7dVar).Z(new gt7(context), new ief(((fo5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new oi7("Failed to create thin image labeler.", e);
        } catch (bu3 unused) {
            if (!this.b) {
                ew7.a(context);
                this.b = true;
            }
            throw new oi7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        tdf tdfVar = (tdf) this.e;
        if (tdfVar != null) {
            try {
                tdfVar.V(tdfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public urc(Context context, fo5 fo5Var) {
        this.c = context;
        this.d = fo5Var;
    }
}
