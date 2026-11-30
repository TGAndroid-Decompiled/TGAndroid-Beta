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
public class jfe implements hd9, w6c, mi0, q12, bl0, plc, fd4, n23, i30, yj2 {
    public static jfe E;
    public static final jfe a = new Object();
    public static final jfe b = new Object();
    public static final jfe c = new Object();
    public static final jfe d = new Object();
    public static final jfe e = new Object();
    public static final jfe f = new Object();
    public static final jfe h = new Object();
    public static final jfe n = new Object();
    public static final jfe r = new Object();
    public static final jfe s = new Object();
    public static final jfe w = new Object();
    public static final jfe x = new Object();
    public static final jfe y = new Object();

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
        l94[] l94VarArr;
        xwd xwdVar = (xwd) obj;
        TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
        t16 t16Var = new t16(Long.MAX_VALUE, 0, false, null, null);
        ewe eweVar = xwdVar.B;
        l94 l94Var = null;
        if (eweVar == null) {
            l94VarArr = null;
        } else {
            l94VarArr = eweVar.b;
        }
        if (l94VarArr != null) {
            int length = l94VarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                l94 l94Var2 = l94VarArr[i];
                if ("get_last_location_with_request".equals(l94Var2.a)) {
                    l94Var = l94Var2;
                    break;
                }
                i++;
            }
            if (l94Var != null && l94Var.b() >= 1) {
                fcf fcfVar = (fcf) xwdVar.k();
                ntd ntdVar = new ntd(taskCompletionSource, (byte) 0);
                Parcel R = fcfVar.R();
                int i2 = xpd.a;
                R.writeInt(1);
                t16Var.writeToParcel(R, 0);
                xpd.c(R, ntdVar);
                fcfVar.V(R, 82);
                return;
            }
        }
        fcf fcfVar2 = (fcf) xwdVar.k();
        Parcel R2 = fcfVar2.R();
        Parcel obtain = Parcel.obtain();
        try {
            try {
                fcfVar2.b.transact(7, R2, obtain, 0);
                obtain.readException();
                R2.recycle();
                obtain.recycle();
                taskCompletionSource.setResult((Location) xpd.a(obtain, Location.CREATOR));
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
    public final void b1(vq0 vq0Var) {
        vq0Var.run();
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
    public final mlc f(Class cls, o23 o23Var) {
        o23Var.getClass();
        return new pr4(true);
    }

    public final void g(String str) {
        if (d(3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    public final java.lang.Object h(java.io.FileOutputStream r10, defpackage.kx2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jfe.h(java.io.FileOutputStream, kx2):java.lang.Object");
    }

    public Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    @Override
    public final mlc j(ti2 ti2Var, o23 o23Var) {
        return irb.a(this, ti2Var, o23Var);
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
    public final void t0(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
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
