package defpackage;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.location.Location;
import android.os.Parcel;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public class mge implements le9, b8c, xi0, d22, ml0, tmc, be4, h33, s30, rk2 {
    public static mge E;
    public static final mge a = new Object();
    public static final mge b = new Object();
    public static final mge c = new Object();
    public static final mge d = new Object();
    public static final mge e = new Object();
    public static final mge f = new Object();
    public static final mge h = new Object();
    public static final mge n = new Object();
    public static final mge r = new Object();
    public static final mge s = new Object();
    public static final mge w = new Object();
    public static final mge x = new Object();
    public static final mge y = new Object();

    @Override
    public final boolean B0() {
        return false;
    }

    @Override
    public final int K1() {
        return 0;
    }

    @Override
    public final int V() {
        return 0;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        ha4[] ha4VarArr;
        ayd aydVar = (ayd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        r26 r26Var = new r26(Long.MAX_VALUE, 0, false, null, null);
        gxe gxeVar = aydVar.B;
        ha4 ha4Var = null;
        if (gxeVar == null) {
            ha4VarArr = null;
        } else {
            ha4VarArr = gxeVar.b;
        }
        if (ha4VarArr != null) {
            int length = ha4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ha4 ha4Var2 = ha4VarArr[i];
                if ("get_last_location_with_request".equals(ha4Var2.a)) {
                    ha4Var = ha4Var2;
                    break;
                }
                i++;
            }
            if (ha4Var != null && ha4Var.b() >= 1) {
                hdf hdfVar = (hdf) aydVar.k();
                rud rudVar = new rud(taskCompletionSource, (byte) 0);
                Parcel R = hdfVar.R();
                int i2 = ard.a;
                R.writeInt(1);
                r26Var.writeToParcel(R, 0);
                ard.c(R, rudVar);
                hdfVar.V(R, 82);
                return;
            }
        }
        hdf hdfVar2 = (hdf) aydVar.k();
        Parcel R2 = hdfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                hdfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) ard.a(obtain, Location.CREATOR));
            } catch (RuntimeException e2) {
                obtain.recycle();
                throw e2;
            }
        } catch (Throwable th) {
            R2.recycle();
            throw th;
        }
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final String b() {
        return null;
    }

    @Override
    public final qmc c(Class cls, i33 i33Var) {
        i33Var.getClass();
        return new ms4(true);
    }

    @Override
    public final long e() {
        return System.currentTimeMillis();
    }

    public final boolean f(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    public final void g(String str) {
        if (f(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final int g0() {
        return 0;
    }

    @Override
    public final float g1() {
        return 0.0f;
    }

    public final java.lang.Object h(java.io.FileOutputStream r10, defpackage.dy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mge.h(java.io.FileOutputStream, dy2):java.lang.Object");
    }

    @Override
    public final int h1() {
        return 0;
    }

    public Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override
    public final qmc j(mj2 mj2Var, i33 i33Var) {
        return nsb.a(this, mj2Var, i33Var);
    }

    @Override
    public final void j0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    public final void k(String str) {
        if (f(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void l(String str, Exception exc) {
        if (f(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override
    public final void p(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final int p1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final int u0() {
        return 0;
    }

    @Override
    public final float w0() {
        return -1.0f;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final float y0() {
        return -1.0f;
    }

    @Override
    public final void L() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void b0() {
    }

    @Override
    public final long d(long j) {
        return j;
    }

    @Override
    public final void f0(Object obj) {
    }

    @Override
    public final void q0(TLRPC.User user) {
    }

    @Override
    public final void n0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
