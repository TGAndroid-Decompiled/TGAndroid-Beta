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
public final class ccd implements g4e {
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public ccd(Context context, Looper looper, f1c f1cVar) {
        this.c = new e6b(context.getApplicationContext(), (byte) 7);
        this.d = f1cVar.a(looper, null);
        this.e = f1cVar.a(Looper.getMainLooper(), null);
    }

    public final void a(boolean z, boolean z2) {
        h1c h1cVar = (h1c) this.d;
        if (z && z2) {
            h1cVar.f(new p64(this, z, z2, (byte) 5));
            return;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        ((h1c) this.e).g(new a9d(this, atomicBoolean, (byte) 8), 1000L);
        h1cVar.f(new fd1(this, atomicBoolean, z, z2, (byte) 6));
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
    public final ArrayList e(x26 x26Var) {
        if (((hyf) this.e) == null) {
            zzb();
        }
        hyf hyfVar = (hyf) this.e;
        zkf.h(hyfVar);
        if (!this.a) {
            try {
                hyfVar.V(hyfVar.R(), 1);
                this.a = true;
            } catch (RemoteException e) {
                throw new gu7("Failed to init thin image labeler.", e);
            }
        }
        int i = x26Var.b;
        int i2 = x26Var.c;
        int a = ane.a(x26Var.d);
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Bitmap bitmap = x26Var.a;
        zkf.h(bitmap);
        a78 a78Var = new a78(bitmap);
        try {
            Parcel R = hyfVar.R();
            int i3 = m9e.a;
            R.writeStrongBinder(a78Var);
            R.writeInt(1);
            int r = umf.r(R, 20293);
            umf.q(R, 1, 4);
            R.writeInt(-1);
            umf.q(R, 2, 4);
            R.writeInt(i);
            umf.q(R, 3, 4);
            R.writeInt(i2);
            umf.q(R, 4, 4);
            R.writeInt(a);
            umf.q(R, 5, 8);
            R.writeLong(elapsedRealtime);
            umf.s(R, r);
            Parcel T = hyfVar.T(R, 3);
            ArrayList createTypedArrayList = T.createTypedArrayList(qyf.CREATOR);
            T.recycle();
            ArrayList arrayList = new ArrayList();
            int size = createTypedArrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = createTypedArrayList.get(i4);
                i4++;
                qyf qyfVar = (qyf) obj;
                arrayList.add(new wy5(qyfVar.b, qyfVar.d, qyfVar.a, qyfVar.c));
            }
            return arrayList;
        } catch (RemoteException e2) {
            throw new gu7("Failed to run thin image labeler.", e2);
        }
    }

    @Override
    public final void zzb() {
        IInterface yrdVar;
        Context context = (Context) this.c;
        if (((hyf) this.e) != null) {
            return;
        }
        try {
            IBinder b = rz3.c(context, rz3.b, "com.google.android.gms.vision.ica").b("com.google.android.gms.vision.label.mlkit.ImageLabelerCreator");
            int i = lyf.b;
            if (b == null) {
                yrdVar = null;
            } else {
                IInterface queryLocalInterface = b.queryLocalInterface("com.google.mlkit.vision.label.aidls.IImageLabelerCreator");
                if (queryLocalInterface instanceof nyf) {
                    yrdVar = (nyf) queryLocalInterface;
                } else {
                    yrdVar = new yrd(b, "com.google.mlkit.vision.label.aidls.IImageLabelerCreator", (byte) 7);
                }
            }
            this.e = ((jyf) yrdVar).Z(new a78(context), new vyf(((zy5) this.d).a, -1));
        } catch (RemoteException e) {
            throw new gu7("Failed to create thin image labeler.", e);
        } catch (oz3 unused) {
            if (!this.b) {
                pa8.a(context);
                this.b = true;
            }
            throw new gu7("Waiting for the label optional module to be downloaded. Please wait.", 14);
        }
    }

    @Override
    public final void zzc() {
        hyf hyfVar = (hyf) this.e;
        if (hyfVar != null) {
            try {
                hyfVar.V(hyfVar.R(), 2);
            } catch (RemoteException unused) {
                Log.e("DecoupledImageLabeler", "Failed to release thin image labeler.");
            }
            this.e = null;
            this.a = false;
        }
    }

    public ccd(Context context, zy5 zy5Var) {
        this.c = context;
        this.d = zy5Var;
    }
}
