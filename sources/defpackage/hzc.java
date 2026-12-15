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
public final class hzc implements lrd {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public hzc(Context context, Looper looper, crb crbVar) {
        this.c = new hza(context.getApplicationContext(), (byte) 6);
        this.d = crbVar.a(looper, null);
        this.e = crbVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        erb erbVar = (erb) this.d;
        if (z && z2) {
            erbVar.e(new n24(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((erb) this.e).a.postDelayed(new kwc(this, atomicBoolean, (byte) 6), 1000L);
        erbVar.e(new pb1(this, atomicBoolean, z, z2, (byte) 6));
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
    public final ArrayList d(vw5 vw5Var) {
        if (((nlf) this.e) == null) {
            zzb();
        }
        nlf nlfVar = (nlf) this.e;
        n7f.h(nlfVar);
        if (!this.a) {
            try {
                nlfVar.V(nlfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new dn7("Failed to init thin image labeler.", e);
            }
        }
        int i = vw5Var.b;
        int i2 = vw5Var.c;
        int a = u8e.a(vw5Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = vw5Var.a;
        n7f.h(bitmap);
        kz7 kz7Var = new kz7(bitmap);
        try {
            Parcel R = nlfVar.R();
            int i3 = qwd.a;
            R.writeStrongBinder(kz7Var);
            R.writeInt(1);
            int r = q9f.r(R, 20293);
            q9f.q(R, 1, 4);
            R.writeInt(-1);
            q9f.q(R, 2, 4);
            R.writeInt(i);
            q9f.q(R, 3, 4);
            R.writeInt(i2);
            q9f.q(R, 4, 4);
            R.writeInt(a);
            q9f.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            q9f.s(R, r);
            Parcel T = nlfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(xlf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                xlf xlfVar = (xlf) obj;
                arrayList.add(new us5(xlfVar.b, xlfVar.d, xlfVar.a, xlfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new dn7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface yedVar;
        Context context = (Context) this.c;
        if (((nlf) this.e) != null) {
            return;
        }
        try {
            IBinder b = wv3.c(context, wv3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = slf.b;
            if (b == null) {
                yedVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof ulf) {
                    yedVar = (ulf) queryLocalInterface;
                } else {
                    yedVar = new yed(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((plf) yedVar).Z(new kz7(context), new cmf(((xs5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new dn7("Failed to create thin image labeler.", e);
        } catch (tv3 unused) {
            if (!this.b) {
                q28.a(context);
                this.b = true;
            }
            throw new dn7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        nlf nlfVar = (nlf) this.e;
        if (nlfVar != null) {
            try {
                nlfVar.V(nlfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public hzc(Context context, xs5 xs5Var) {
        this.c = context;
        this.d = xs5Var;
    }
}
