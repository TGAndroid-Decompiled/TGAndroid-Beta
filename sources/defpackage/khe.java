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
public class khe implements cf9, w8c, lj0, r22, zl0, snc, we4, b43, g40, fl2 {
    public static khe E;
    public static final khe a = new Object();
    public static final khe b = new Object();
    public static final khe c = new Object();
    public static final khe d = new Object();
    public static final khe e = new Object();
    public static final khe f = new Object();
    public static final khe h = new Object();
    public static final khe n = new Object();
    public static final khe r = new Object();
    public static final khe s = new Object();
    public static final khe w = new Object();
    public static final khe x = new Object();
    public static final khe y = new Object();

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final int Q1() {
        return 0;
    }

    @Override
    public final int V() {
        return 0;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        bb4[] bb4VarArr;
        azd azdVar = (azd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        m36 m36Var = new m36(Long.MAX_VALUE, 0, false, null, null);
        eye eyeVar = azdVar.B;
        bb4 bb4Var = null;
        if (eyeVar == null) {
            bb4VarArr = null;
        } else {
            bb4VarArr = eyeVar.b;
        }
        if (bb4VarArr != null) {
            int length = bb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                bb4 bb4Var2 = bb4VarArr[i];
                if ("get_last_location_with_request".equals(bb4Var2.a)) {
                    bb4Var = bb4Var2;
                    break;
                }
                i++;
            }
            if (bb4Var != null && bb4Var.b() >= 1) {
                hef hefVar = (hef) azdVar.k();
                qvd qvdVar = new qvd(taskCompletionSource, (byte) 0);
                Parcel R = hefVar.R();
                int i2 = asd.a;
                R.writeInt(1);
                m36Var.writeToParcel(R, 0);
                asd.c(R, qvdVar);
                hefVar.V(R, 82);
                return;
            }
        }
        hef hefVar2 = (hef) azdVar.k();
        Parcel R2 = hefVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                hefVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) asd.a(obtain, Location.CREATOR));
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
    public final pnc c(Class cls, c43 c43Var) {
        c43Var.getClass();
        return new gt4(true);
    }

    @Override
    public final long e() {
        return System.currentTimeMillis();
    }

    @Override
    public final pnc f(ak2 ak2Var, c43 c43Var) {
        return zzb.a(this, ak2Var, c43Var);
    }

    public final boolean g(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    public final void h(String str) {
        if (g(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final java.lang.Object i(java.io.FileOutputStream r10, defpackage.xy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.khe.i(java.io.FileOutputStream, xy2):java.lang.Object");
    }

    @Override
    public final void i0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public final void k(String str) {
        if (g(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void l(String str, Exception exc) {
        if (g(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override
    public final int m0() {
        return 0;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final int p1() {
        return 0;
    }

    @Override
    public final int s1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final float x0() {
        return -1.0f;
    }

    @Override
    public final int x1() {
        return 0;
    }

    @Override
    public final boolean z0() {
        return false;
    }

    @Override
    public final void R() {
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
    public final void e0(Object obj) {
    }

    @Override
    public final void p0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
