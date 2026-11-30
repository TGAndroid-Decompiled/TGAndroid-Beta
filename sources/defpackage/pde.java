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
public class pde implements ac9, p5c, mi0, q12, bl0, hkc, zc4, m23, i30, xj2 {
    public static pde E;
    public static final pde a = new Object();
    public static final pde b = new Object();
    public static final pde c = new Object();
    public static final pde d = new Object();
    public static final pde e = new Object();
    public static final pde f = new Object();
    public static final pde h = new Object();
    public static final pde n = new Object();
    public static final pde r = new Object();
    public static final pde s = new Object();
    public static final pde w = new Object();
    public static final pde x = new Object();
    public static final pde y = new Object();

    @Override
    public final float B0() {
        return -1.0f;
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final void O0(vq0 vq0Var) {
        vq0Var.run();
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
        j94[] j94VarArr;
        evd evdVar = (evd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        q06 q06Var = new q06(Long.MAX_VALUE, 0, false, null, null);
        lue lueVar = evdVar.B;
        j94 j94Var = null;
        if (lueVar == null) {
            j94VarArr = null;
        } else {
            j94VarArr = lueVar.b;
        }
        if (j94VarArr != null) {
            int length = j94VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                j94 j94Var2 = j94VarArr[i];
                if ("get_last_location_with_request".equals(j94Var2.a)) {
                    j94Var = j94Var2;
                    break;
                }
                i++;
            }
            if (j94Var != null && j94Var.b() >= 1) {
                naf nafVar = (naf) evdVar.k();
                vrd vrdVar = new vrd(taskCompletionSource, (byte) 0);
                Parcel R = nafVar.R();
                int i2 = fod.a;
                R.writeInt(1);
                q06Var.writeToParcel(R, 0);
                fod.c(R, vrdVar);
                nafVar.V(R, 82);
                return;
            }
        }
        naf nafVar2 = (naf) evdVar.k();
        Parcel R2 = nafVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                nafVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) fod.a(obtain, Location.CREATOR));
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

    public final void f(String str) {
        if (d(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final ekc g(Class cls, n23 n23Var) {
        n23Var.getClass();
        return new kr4(true);
    }

    public final java.lang.Object h(java.io.FileOutputStream r10, defpackage.ix2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pde.h(java.io.FileOutputStream, ix2):java.lang.Object");
    }

    public Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override
    public final ekc j(si2 si2Var, n23 n23Var) {
        return mqb.a(this, si2Var, n23Var);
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
    public final int m0() {
        return 0;
    }

    @Override
    public final float m1() {
        return 0.0f;
    }

    @Override
    public final boolean o() {
        return false;
    }

    @Override
    public final int o1() {
        return 0;
    }

    @Override
    public final void p0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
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
    public final void R() {
    }

    @Override
    public final void V() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final long c(long j) {
        return j;
    }

    @Override
    public final void e0(Object obj) {
    }

    @Override
    public final void i0(TLRPC.User user) {
    }

    @Override
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void z0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
