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
public class lhe implements cf9, w8c, kj0, q22, yl0, snc, we4, a43, f40, el2 {
    public static lhe E;
    public static final lhe a = new Object();
    public static final lhe b = new Object();
    public static final lhe c = new Object();
    public static final lhe d = new Object();
    public static final lhe e = new Object();
    public static final lhe f = new Object();
    public static final lhe h = new Object();
    public static final lhe n = new Object();
    public static final lhe r = new Object();
    public static final lhe s = new Object();
    public static final lhe w = new Object();
    public static final lhe x = new Object();
    public static final lhe y = new Object();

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
        bzd bzdVar = (bzd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        l36 l36Var = new l36(Long.MAX_VALUE, 0, false, null, null);
        fye fyeVar = bzdVar.B;
        bb4 bb4Var = null;
        if (fyeVar == null) {
            bb4VarArr = null;
        } else {
            bb4VarArr = fyeVar.b;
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
                ief iefVar = (ief) bzdVar.k();
                rvd rvdVar = new rvd(taskCompletionSource, (byte) 0);
                Parcel R = iefVar.R();
                int i2 = bsd.a;
                R.writeInt(1);
                l36Var.writeToParcel(R, 0);
                bsd.c(R, rvdVar);
                iefVar.V(R, 82);
                return;
            }
        }
        ief iefVar2 = (ief) bzdVar.k();
        Parcel R2 = iefVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                iefVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) bsd.a(obtain, Location.CREATOR));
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
    public final pnc c(Class cls, b43 b43Var) {
        b43Var.getClass();
        return new ft4(true);
    }

    @Override
    public final long e() {
        return System.currentTimeMillis();
    }

    @Override
    public final pnc f(zj2 zj2Var, b43 b43Var) {
        return utb.a(this, zj2Var, b43Var);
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

    public final java.lang.Object i(java.io.FileOutputStream r10, defpackage.wy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lhe.i(java.io.FileOutputStream, wy2):java.lang.Object");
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
