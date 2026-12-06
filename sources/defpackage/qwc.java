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
public final class qwc implements tod {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public qwc(Context context, Looper looper, mob mobVar) {
        this.c = new cxa(context.getApplicationContext(), (byte) 6);
        this.d = mobVar.a(looper, null);
        this.e = mobVar.a(Looper.getMainLooper(), null);
    }

    @Override
    public final ArrayList a(su5 su5Var) {
        if (((wif) this.e) == null) {
            zzb();
        }
        wif wifVar = (wif) this.e;
        r4f.h(wifVar);
        if (!this.a) {
            try {
                wifVar.V(wifVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new hl7("Failed to init thin image labeler.", e);
            }
        }
        int i = su5Var.b;
        int i2 = su5Var.c;
        int a = k5e.a(su5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = su5Var.a;
        r4f.h(bitmap);
        px7 px7Var = new px7(bitmap);
        try {
            Parcel R = wifVar.R();
            int i3 = ztd.a;
            R.writeStrongBinder(px7Var);
            R.writeInt(1);
            int r = u6f.r(R, 20293);
            u6f.q(R, 1, 4);
            R.writeInt(-1);
            u6f.q(R, 2, 4);
            R.writeInt(i);
            u6f.q(R, 3, 4);
            R.writeInt(i2);
            u6f.q(R, 4, 4);
            R.writeInt(a);
            u6f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            u6f.s(R, r);
            Parcel T = wifVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(gjf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                gjf gjfVar = (gjf) obj;
                arrayList.add(new rq5(gjfVar.b, gjfVar.d, gjfVar.a, gjfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new hl7("Failed to run thin image labeler.", e2);
        }
    }

    public final void b(boolean z, boolean z2) {
        oob oobVar = (oob) this.d;
        if (z && z2) {
            oobVar.e(new u14(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((oob) this.e).a.postDelayed(new bnc(this, atomicBoolean, (byte) 25), 1000L);
        oobVar.e(new hb1(this, atomicBoolean, z, z2, (byte) 6));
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
        IInterface hcdVar;
        Context context = (Context) this.c;
        if (((wif) this.e) != null) {
            return;
        }
        try {
            IBinder b = dv3.c(context, dv3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = bjf.b;
            if (b == null) {
                hcdVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof djf) {
                    hcdVar = (djf) queryLocalInterface;
                } else {
                    hcdVar = new hcd(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((yif) hcdVar).Z(new px7(context), new ljf(((uq5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new hl7("Failed to create thin image labeler.", e);
        } catch (av3 unused) {
            if (!this.b) {
                m08.a(context);
                this.b = true;
            }
            throw new hl7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        wif wifVar = (wif) this.e;
        if (wifVar != null) {
            try {
                wifVar.V(wifVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public qwc(Context context, uq5 uq5Var) {
        this.c = context;
        this.d = uq5Var;
    }
}
