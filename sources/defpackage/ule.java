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
public class ule implements ri9, edc, wj0, v22, jm0, zrc, cg4, w43, r40, zl2 {
    public static ule E;
    public static final ule a = new Object();
    public static final ule b = new Object();
    public static final ule c = new Object();
    public static final ule d = new Object();
    public static final ule e = new Object();
    public static final ule f = new Object();
    public static final ule h = new Object();
    public static final ule n = new Object();
    public static final ule r = new Object();
    public static final ule s = new Object();
    public static final ule w = new Object();
    public static final ule x = new Object();
    public static final ule y = new Object();

    @Override
    public final void A(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final int A0() {
        return 0;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final float K0() {
        return -1.0f;
    }

    @Override
    public final int K1() {
        return 0;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final void U(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override
    public final boolean U1() {
        return false;
    }

    @Override
    public final boolean V() {
        return false;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        xb4[] xb4VarArr;
        i3e i3eVar = (i3e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        b66 b66Var = new b66(Long.MAX_VALUE, 0, false, null, null);
        n2f n2fVar = i3eVar.B;
        xb4 xb4Var = null;
        if (n2fVar == null) {
            xb4VarArr = null;
        } else {
            xb4VarArr = n2fVar.b;
        }
        if (xb4VarArr != null) {
            int length = xb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                xb4 xb4Var2 = xb4VarArr[i];
                if ("get_last_location_with_request".equals(xb4Var2.a)) {
                    xb4Var = xb4Var2;
                    break;
                }
                i++;
            }
            if (xb4Var != null && xb4Var.b() >= 1) {
                pif pifVar = (pif) i3eVar.k();
                zzd zzdVar = new zzd(taskCompletionSource, (byte) 0);
                Parcel R = pifVar.R();
                int i2 = iwd.a;
                R.writeInt(1);
                b66Var.writeToParcel(R, 0);
                iwd.c(R, zzdVar);
                pifVar.V(R, 82);
                return;
            }
        }
        pif pifVar2 = (pif) i3eVar.k();
        Parcel R2 = pifVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                pifVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) iwd.a(obtain, Location.CREATOR));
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
    public final long c() {
        return System.currentTimeMillis();
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final int d1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final wrc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        return new ku4(true);
    }

    @Override
    public final wrc f(uk2 uk2Var, x43 x43Var) {
        return j4c.a(this, uk2Var, x43Var);
    }

    public final boolean g(int i) {
        if (4 > i && !Log.isLoggable("FirebaseCrashlytics", i)) {
            return false;
        }
        return true;
    }

    @Override
    public final int g1() {
        return 0;
    }

    public final void h(String str) {
        if (g(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    @Override
    public final int h1() {
        return 0;
    }

    public final java.lang.Object i(java.io.FileOutputStream r10, defpackage.qz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ule.i(java.io.FileOutputStream, qz2):java.lang.Object");
    }

    public Signature[] j(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override
    public final int j0() {
        return 0;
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
    public final void B0() {
    }

    @Override
    public final void M0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void T0(Object obj) {
    }

    @Override
    public final long d(long j) {
        return j;
    }

    @Override
    public final void i1(TLRPC.User user) {
    }

    @Override
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
