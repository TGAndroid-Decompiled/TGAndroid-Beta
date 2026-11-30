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
public final class krc implements djd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public krc(Context context, Looper looper, ljb ljbVar) {
        this.c = new qkc(context.getApplicationContext(), (byte) 1);
        this.d = ljbVar.a(looper, null);
        this.e = ljbVar.a(Looper.getMainLooper(), null);
    }

    @Override
    public final ArrayList a(ir5 ir5Var) {
        if (((hdf) this.e) == null) {
            zzb();
        }
        hdf hdfVar = (hdf) this.e;
        vye.h(hdfVar);
        if (!this.a) {
            try {
                hdfVar.V(hdfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new sh7("Failed to init thin image labeler.", e);
            }
        }
        int i = ir5Var.b;
        int i2 = ir5Var.c;
        int a = izd.a(ir5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = ir5Var.a;
        vye.h(bitmap);
        ws7 ws7Var = new ws7(bitmap);
        try {
            Parcel R = hdfVar.R();
            int i3 = jod.a;
            R.writeStrongBinder(ws7Var);
            R.writeInt(1);
            int r = a1f.r(R, 20293);
            a1f.q(R, 1, 4);
            R.writeInt(-1);
            a1f.q(R, 2, 4);
            R.writeInt(i);
            a1f.q(R, 3, 4);
            R.writeInt(i2);
            a1f.q(R, 4, 4);
            R.writeInt(a);
            a1f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            a1f.s(R, r);
            Parcel T = hdfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(rdf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                rdf rdfVar = (rdf) obj;
                arrayList.add(new hn5(rdfVar.b, rdfVar.d, rdfVar.a, rdfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new sh7("Failed to run thin image labeler.", e2);
        }
    }

    public final void b(boolean z, boolean z2) {
        njb njbVar = (njb) this.d;
        if (z && z2) {
            njbVar.e(new vz3(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((njb) this.e).a.postDelayed(new fmc(this, atomicBoolean, (byte) 12), 1000L);
        njbVar.e(new da1(this, atomicBoolean, z, z2, (byte) 6));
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
        IInterface s6dVar;
        Context context = (Context) this.c;
        if (((hdf) this.e) != null) {
            return;
        }
        try {
            IBinder b = ft3.c(context, ft3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = mdf.b;
            if (b == null) {
                s6dVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof odf) {
                    s6dVar = (odf) queryLocalInterface;
                } else {
                    s6dVar = new s6d(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((jdf) s6dVar).Z(new ws7(context), new wdf(((kn5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new sh7("Failed to create thin image labeler.", e);
        } catch (ct3 unused) {
            if (!this.b) {
                vv7.a(context);
                this.b = true;
            }
            throw new sh7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        hdf hdfVar = (hdf) this.e;
        if (hdfVar != null) {
            try {
                hdfVar.V(hdfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public krc(Context context, kn5 kn5Var) {
        this.c = context;
        this.d = kn5Var;
    }
}
