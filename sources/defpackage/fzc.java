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
public final class fzc implements jrd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public fzc(Context context, Looper looper, arb arbVar) {
        this.c = new fza(context.getApplicationContext(), (byte) 6);
        this.d = arbVar.a(looper, null);
        this.e = arbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        crb crbVar = (crb) this.d;
        if (z && z2) {
            crbVar.e(new n24(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((crb) this.e).a.postDelayed(new iwc(this, atomicBoolean, (byte) 6), 1000L);
        crbVar.e(new pb1(this, atomicBoolean, z, z2, (byte) 6));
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
    public final ArrayList d(tw5 tw5Var) {
        if (((llf) this.e) == null) {
            zzb();
        }
        llf llfVar = (llf) this.e;
        l7f.h(llfVar);
        if (!this.a) {
            try {
                llfVar.V(llfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new bn7("Failed to init thin image labeler.", e);
            }
        }
        int i = tw5Var.b;
        int i2 = tw5Var.c;
        int a = s8e.a(tw5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = tw5Var.a;
        l7f.h(bitmap);
        iz7 iz7Var = new iz7(bitmap);
        try {
            Parcel R = llfVar.R();
            int i3 = owd.a;
            R.writeStrongBinder(iz7Var);
            R.writeInt(1);
            int r = o9f.r(R, 20293);
            o9f.q(R, 1, 4);
            R.writeInt(-1);
            o9f.q(R, 2, 4);
            R.writeInt(i);
            o9f.q(R, 3, 4);
            R.writeInt(i2);
            o9f.q(R, 4, 4);
            R.writeInt(a);
            o9f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            o9f.s(R, r);
            Parcel T = llfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(vlf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                vlf vlfVar = (vlf) obj;
                arrayList.add(new ss5(vlfVar.b, vlfVar.d, vlfVar.a, vlfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new bn7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface wedVar;
        Context context = (Context) this.c;
        if (((llf) this.e) != null) {
            return;
        }
        try {
            IBinder b = wv3.c(context, wv3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = qlf.b;
            if (b == null) {
                wedVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof slf) {
                    wedVar = (slf) queryLocalInterface;
                } else {
                    wedVar = new wed(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((nlf) wedVar).Z(new iz7(context), new amf(((vs5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new bn7("Failed to create thin image labeler.", e);
        } catch (tv3 unused) {
            if (!this.b) {
                n28.a(context);
                this.b = true;
            }
            throw new bn7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        llf llfVar = (llf) this.e;
        if (llfVar != null) {
            try {
                llfVar.V(llfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public fzc(Context context, vs5 vs5Var) {
        this.c = context;
        this.d = vs5Var;
    }
}
