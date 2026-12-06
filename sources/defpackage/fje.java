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
public class fje implements rg9, qac, qj0, v22, dm0, opc, jf4, f43, l40, jl2 {
    public static fje E;
    public static final fje a = new Object();
    public static final fje b = new Object();
    public static final fje c = new Object();
    public static final fje d = new Object();
    public static final fje e = new Object();
    public static final fje f = new Object();
    public static final fje h = new Object();
    public static final fje n = new Object();
    public static final fje r = new Object();
    public static final fje s = new Object();
    public static final fje w = new Object();
    public static final fje x = new Object();
    public static final fje y = new Object();

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final int D1() {
        return 0;
    }

    @Override
    public final float E0() {
        return -1.0f;
    }

    @Override
    public final float G0() {
        return -1.0f;
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final int a2() {
        return 0;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        eb4[] eb4VarArr;
        u0e u0eVar = (u0e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        a46 a46Var = new a46(Long.MAX_VALUE, 0, false, null, null);
        zze zzeVar = u0eVar.B;
        eb4 eb4Var = null;
        if (zzeVar == null) {
            eb4VarArr = null;
        } else {
            eb4VarArr = zzeVar.b;
        }
        if (eb4VarArr != null) {
            int length = eb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                eb4 eb4Var2 = eb4VarArr[i];
                if ("get_last_location_with_request".equals(eb4Var2.a)) {
                    eb4Var = eb4Var2;
                    break;
                }
                i++;
            }
            if (eb4Var != null && eb4Var.b() >= 1) {
                cgf cgfVar = (cgf) u0eVar.k();
                lxd lxdVar = new lxd(taskCompletionSource, (byte) 0);
                Parcel R = cgfVar.R();
                int i2 = vtd.a;
                R.writeInt(1);
                a46Var.writeToParcel(R, 0);
                vtd.c(R, lxdVar);
                cgfVar.V(R, 82);
                return;
            }
        }
        cgf cgfVar2 = (cgf) u0eVar.k();
        Parcel R2 = cgfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                cgfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) vtd.a(obtain, Location.CREATOR));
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
    public final long d() {
        return System.currentTimeMillis();
    }

    @Override
    public final lpc e(Class cls, g43 g43Var) {
        g43Var.getClass();
        return new st4(true);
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

    public final java.lang.Object h(java.io.FileOutputStream r10, defpackage.bz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fje.h(java.io.FileOutputStream, bz2):java.lang.Object");
    }

    @Override
    public final lpc i(ek2 ek2Var, g43 g43Var) {
        return pvb.a(this, ek2Var, g43Var);
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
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
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final float q1() {
        return 0.0f;
    }

    @Override
    public final int r1() {
        return 0;
    }

    @Override
    public final int s0() {
        return 0;
    }

    @Override
    public final void w0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final int z1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void e0() {
    }

    @Override
    public final long c(long j) {
        return j;
    }

    @Override
    public final void h0(Object obj) {
    }

    @Override
    public final void y0(TLRPC.User user) {
    }

    @Override
    public final void o0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void C0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
