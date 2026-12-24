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
public class gpe implements pk9, xfc, vj0, o22, im0, kvc, ag4, s43, r40, zl2 {
    public static gpe E;
    public static final gpe a = new Object();
    public static final gpe b = new Object();
    public static final gpe c = new Object();
    public static final gpe d = new Object();
    public static final gpe e = new Object();
    public static final gpe f = new Object();
    public static final gpe h = new Object();
    public static final gpe n = new Object();
    public static final gpe r = new Object();
    public static final gpe s = new Object();
    public static final gpe w = new Object();
    public static final gpe x = new Object();
    public static final gpe y = new Object();

    @Override
    public final int H0() {
        return 0;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final int P0() {
        return 0;
    }

    @Override
    public final int P1() {
        return 0;
    }

    @Override
    public final void S(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override
    public final float S0() {
        return -1.0f;
    }

    @Override
    public final float T0() {
        return -1.0f;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        vb4[] vb4VarArr;
        v6e v6eVar = (v6e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        q66 q66Var = new q66(Long.MAX_VALUE, 0, false, null, null);
        a6f a6fVar = v6eVar.B;
        vb4 vb4Var = null;
        if (a6fVar == null) {
            vb4VarArr = null;
        } else {
            vb4VarArr = a6fVar.b;
        }
        if (vb4VarArr != null) {
            int length = vb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                vb4 vb4Var2 = vb4VarArr[i];
                if ("get_last_location_with_request".equals(vb4Var2.a)) {
                    vb4Var = vb4Var2;
                    break;
                }
                i++;
            }
            if (vb4Var != null && vb4Var.b() >= 1) {
                cmf cmfVar = (cmf) v6eVar.k();
                n3e n3eVar = new n3e(taskCompletionSource, (byte) 0);
                Parcel R = cmfVar.R();
                int i2 = wzd.a;
                R.writeInt(1);
                q66Var.writeToParcel(R, 0);
                wzd.c(R, n3eVar);
                cmfVar.V(R, 82);
                return;
            }
        }
        cmf cmfVar2 = (cmf) v6eVar.k();
        Parcel R2 = cmfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                cmfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) wzd.a(obtain, Location.CREATOR));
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

    public final boolean e(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    @Override
    public final hvc f(Class cls, t43 t43Var) {
        t43Var.getClass();
        return new ku4(true);
    }

    @Override
    public final hvc g(uk2 uk2Var, t43 t43Var) {
        return m0c.a(this, uk2Var, t43Var);
    }

    public final void h(String str) {
        if (e(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final java.lang.Object i(java.io.FileOutputStream r10, defpackage.nz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gpe.i(java.io.FileOutputStream, nz2):java.lang.Object");
    }

    @Override
    public final int i1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final int j() {
        return 0;
    }

    public Signature[] k(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public final void l(String str) {
        if (e(2)) {
            Log.v("FirebaseCrashlytics", str, null);
        }
    }

    public final void m(String str, Exception exc) {
        if (e(5)) {
            Log.w("FirebaseCrashlytics", str, exc);
        }
    }

    @Override
    public final int r0() {
        return 0;
    }

    @Override
    public final void s(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final float x1() {
        return 0.0f;
    }

    @Override
    public final int y1() {
        return 0;
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final long c(long j) {
        return j;
    }

    @Override
    public final void j0(Object obj) {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
