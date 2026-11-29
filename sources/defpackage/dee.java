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
public class dee implements kc9, z5c, mj0, m22, bm0, tkc, gd4, j33, i40, wk2 {
    public static dee E;
    public static final dee a = new Object();
    public static final dee b = new Object();
    public static final dee c = new Object();
    public static final dee d = new Object();
    public static final dee e = new Object();
    public static final dee f = new Object();
    public static final dee h = new Object();
    public static final dee n = new Object();
    public static final dee r = new Object();
    public static final dee s = new Object();
    public static final dee w = new Object();
    public static final dee x = new Object();
    public static final dee y = new Object();

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean O0() {
        return false;
    }

    @Override
    public final int Q1() {
        return 0;
    }

    @Override
    public final int X() {
        return 0;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        da4[] da4VarArr;
        rvd rvdVar = (rvd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        l16 l16Var = new l16(Long.MAX_VALUE, 0, false, null, null);
        xue xueVar = rvdVar.B;
        da4 da4Var = null;
        if (xueVar == null) {
            da4VarArr = null;
        } else {
            da4VarArr = xueVar.b;
        }
        if (da4VarArr != null) {
            int length = da4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                da4 da4Var2 = da4VarArr[i];
                if ("get_last_location_with_request".equals(da4Var2.a)) {
                    da4Var = da4Var2;
                    break;
                }
                i++;
            }
            if (da4Var != null && da4Var.b() >= 1) {
                zaf zafVar = (zaf) rvdVar.k();
                hsd hsdVar = new hsd(taskCompletionSource, (byte) 0);
                Parcel R = zafVar.R();
                int i2 = rod.a;
                R.writeInt(1);
                l16Var.writeToParcel(R, 0);
                rod.c(R, hsdVar);
                zafVar.V(R, 82);
                return;
            }
        }
        zaf zafVar2 = (zaf) rvdVar.k();
        Parcel R2 = zafVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                zafVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) rod.a(obtain, Location.CREATOR));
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
    public final void c1(vr0 vr0Var) {
        vr0Var.run();
    }

    public final boolean d(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    @Override
    public final long e() {
        return System.currentTimeMillis();
    }

    @Override
    public final qkc f(Class cls, k33 k33Var) {
        k33Var.getClass();
        return new pr4(true);
    }

    @Override
    public final qkc g(rj2 rj2Var, k33 k33Var) {
        return yqb.a(this, rj2Var, k33Var);
    }

    public final void h(String str) {
        if (d(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final java.lang.Object i(java.io.FileOutputStream r10, defpackage.fy2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dee.i(java.io.FileOutputStream, fy2):java.lang.Object");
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
        if (d(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void l(String str, Exception exc) {
        if (d(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final int p0() {
        return 0;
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
    public final int x0() {
        return 0;
    }

    @Override
    public final int x1() {
        return 0;
    }

    @Override
    public final void a() {
    }

    @Override
    public final void f0() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final long c(long j) {
        return j;
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
