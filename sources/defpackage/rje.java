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
public class rje implements mh9, ebc, wj0, v22, jm0, ypc, mf4, j43, q40, nl2 {
    public static rje E;
    public static final rje a = new Object();
    public static final rje b = new Object();
    public static final rje c = new Object();
    public static final rje d = new Object();
    public static final rje e = new Object();
    public static final rje f = new Object();
    public static final rje h = new Object();
    public static final rje n = new Object();
    public static final rje r = new Object();
    public static final rje s = new Object();
    public static final rje w = new Object();
    public static final rje x = new Object();
    public static final rje y = new Object();

    @Override
    public final int A1(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final boolean E0() {
        return false;
    }

    @Override
    public final int F0() {
        return 0;
    }

    @Override
    public final int F1() {
        return 0;
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final float J0() {
        return -1.0f;
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        hb4[] hb4VarArr;
        g1e g1eVar = (g1e) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        d56 d56Var = new d56(Long.MAX_VALUE, 0, false, null, null);
        k0f k0fVar = g1eVar.B;
        hb4 hb4Var = null;
        if (k0fVar == null) {
            hb4VarArr = null;
        } else {
            hb4VarArr = k0fVar.b;
        }
        if (hb4VarArr != null) {
            int length = hb4VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                hb4 hb4Var2 = hb4VarArr[i];
                if ("get_last_location_with_request".equals(hb4Var2.a)) {
                    hb4Var = hb4Var2;
                    break;
                }
                i++;
            }
            if (hb4Var != null && hb4Var.b() >= 1) {
                ngf ngfVar = (ngf) g1eVar.k();
                xxd xxdVar = new xxd(taskCompletionSource, (byte) 0);
                Parcel R = ngfVar.R();
                int i2 = hud.a;
                R.writeInt(1);
                d56Var.writeToParcel(R, 0);
                hud.c(R, xxdVar);
                ngfVar.V(R, 82);
                return;
            }
        }
        ngf ngfVar2 = (ngf) g1eVar.k();
        Parcel R2 = ngfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                ngfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) hud.a(obtain, Location.CREATOR));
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
    public final int b2() {
        return 0;
    }

    @Override
    public final long d() {
        return System.currentTimeMillis();
    }

    @Override
    public final vpc e(Class cls, k43 k43Var) {
        k43Var.getClass();
        return new vt4(true);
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

    public final java.lang.Object h(java.io.FileOutputStream r10, defpackage.dz2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rje.h(java.io.FileOutputStream, dz2):java.lang.Object");
    }

    @Override
    public final vpc i(ik2 ik2Var, k43 k43Var) {
        return gwb.a(this, ik2Var, k43Var);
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
    public final void m(p1 p1Var) {
        p1Var.run();
    }

    @Override
    public final float r1() {
        return 0.0f;
    }

    @Override
    public final int s1() {
        return 0;
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean w() {
        return false;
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
    public final void a() {
    }

    @Override
    public final void a0() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final long c(long j) {
        return j;
    }

    @Override
    public final void o0(Object obj) {
    }

    @Override
    public final void z0(TLRPC.User user) {
    }

    @Override
    public final void y0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void D0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
