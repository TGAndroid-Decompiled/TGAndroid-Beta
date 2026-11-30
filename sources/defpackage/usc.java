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
public final class usc implements vkd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public usc(Context context, Looper looper, skb skbVar) {
        this.c = new ylc(context.getApplicationContext(), (byte) 1);
        this.d = skbVar.a(looper, null);
        this.e = skbVar.a(Looper.getMainLooper(), null);
    }

    @Override
    public final ArrayList a(ms5 ms5Var) {
        if (((zef) this.e) == null) {
            zzb();
        }
        zef zefVar = (zef) this.e;
        r0f.h(zefVar);
        if (!this.a) {
            try {
                zefVar.V(zefVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new vi7("Failed to init thin image labeler.", e);
            }
        }
        int i = ms5Var.b;
        int i2 = ms5Var.c;
        int a = j1e.a(ms5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = ms5Var.a;
        r0f.h(bitmap);
        eu7 eu7Var = new eu7(bitmap);
        try {
            Parcel R = zefVar.R();
            int i3 = bqd.a;
            R.writeStrongBinder(eu7Var);
            R.writeInt(1);
            int r = u2f.r(R, 20293);
            u2f.q(R, 1, 4);
            R.writeInt(-1);
            u2f.q(R, 2, 4);
            R.writeInt(i);
            u2f.q(R, 3, 4);
            R.writeInt(i2);
            u2f.q(R, 4, 4);
            R.writeInt(a);
            u2f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            u2f.s(R, r);
            Parcel T = zefVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(jff.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                jff jffVar = (jff) obj;
                arrayList.add(new lo5(jffVar.b, jffVar.d, jffVar.a, jffVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new vi7("Failed to run thin image labeler.", e2);
        }
    }

    public final void b(boolean z, boolean z2) {
        ukb ukbVar = (ukb) this.d;
        if (z && z2) {
            ukbVar.e(new yz3(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((ukb) this.e).a.postDelayed(new nnc(this, atomicBoolean, (byte) 13), 1000L);
        ukbVar.e(new da1(this, atomicBoolean, z, z2, (byte) 6));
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
        IInterface k8dVar;
        Context context = (Context) this.c;
        if (((zef) this.e) != null) {
            return;
        }
        try {
            IBinder b = jt3.c(context, jt3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = eff.b;
            if (b == null) {
                k8dVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof gff) {
                    k8dVar = (gff) queryLocalInterface;
                } else {
                    k8dVar = new k8d(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((bff) k8dVar).Z(new eu7(context), new off(((oo5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new vi7("Failed to create thin image labeler.", e);
        } catch (gt3 unused) {
            if (!this.b) {
                cx7.a(context);
                this.b = true;
            }
            throw new vi7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        zef zefVar = (zef) this.e;
        if (zefVar != null) {
            try {
                zefVar.V(zefVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public usc(Context context, oo5 oo5Var) {
        this.c = context;
        this.d = oo5Var;
    }
}
