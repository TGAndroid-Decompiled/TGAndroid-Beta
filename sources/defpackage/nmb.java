package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
import android.os.PowerManager;
import android.os.RemoteException;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.DesugarCollections;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class nmb implements vc2, st7, shb, v94, kc9, hhd, r44, OnCompleteListener, drd, zcd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public nmb(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
            case 11:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            default:
                this.b = new n08();
                this.c = new r2d();
                return;
        }
    }

    private final void c(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nmb.c(java.lang.Object, java.lang.Object):void");
    }

    @Override
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        d6d d6dVar = (d6d) this.c;
        d6dVar.c.a(f);
        d6dVar.d.a(f);
        d6dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void C(oye oyeVar) {
        if (oyeVar == null) {
            return;
        }
        try {
            kwe t = twe.t();
            t.c((lte) this.b);
            t.b();
            twe.s((twe) t.b, oyeVar);
            ((n41) this.c).p((twe) t.a());
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void D(fpe fpeVar, lte lteVar) {
        if (fpeVar == null) {
            return;
        }
        try {
            kwe t = twe.t();
            t.c(lteVar);
            t.b();
            twe.n((twe) t.b, fpeVar);
            ((n41) this.c).p((twe) t.a());
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    public final void I(fqe fqeVar, lte lteVar) {
        try {
            kwe t = twe.t();
            t.c(lteVar);
            t.b();
            twe.o((twe) t.b, fqeVar);
            ((n41) this.c).p((twe) t.a());
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void J(byte[] r19, int r20, int r21, defpackage.rhb r22, defpackage.tu2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nmb.J(byte[], int, int, rhb, tu2):void");
    }

    @Override
    public final og8 J1() {
        return null;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L1(long j) {
        return ((tmb) this.c).s;
    }

    @Override
    public final boolean M() {
        return false;
    }

    @Override
    public final String M0(bd2 bd2Var) {
        return null;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final int P(bd2 bd2Var) {
        return 0;
    }

    @Override
    public final boolean P0(bd2 bd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final t5d R(View view, t5d t5dVar) {
        hlc hlcVar = (hlc) this.c;
        t5d i = lkc.i(view, t5dVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = hlcVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            t5d b = lkc.b(hlcVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override
    public final boolean R1(s67 s67Var) {
        return true;
    }

    @Override
    public final iw1 S() {
        return null;
    }

    @Override
    public final int V() {
        return 1;
    }

    @Override
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override
    public final void X(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nmb.X(float, int):void");
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final r44 a(Class cls, et7 et7Var) {
        ((HashMap) this.b).put(cls, et7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 8:
                zad zadVar = new zad((tb4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                qad qadVar = (qad) ((nbd) obj).k();
                Parcel c = qadVar.c();
                ead.c(c, zadVar);
                ead.b(c, (fp) this.c);
                qadVar.d(c, 1);
                return;
            case 12:
                c(obj, obj2);
                return;
            default:
                and andVar = (and) this.b;
                String str = (String) this.c;
                kpf kpfVar = (kpf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (andVar.G == 2) {
                    z = true;
                }
                hze.j("Not connected to device", z);
                zed zedVar = (zed) kpfVar.k();
                Parcel R = zedVar.R();
                R.writeString(str);
                zedVar.W(R, 5);
                synchronized (andVar.t) {
                    if (andVar.q != null) {
                        taskCompletionSource.setException(gud.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        andVar.q = taskCompletionSource;
                        return;
                    }
                }
        }
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final void b0(String str, long j, int i, tgd tgdVar, long j2, long j3) {
        ((ahd) this.c).g = null;
        hhd hhdVar = (hhd) this.b;
        if (hhdVar != null) {
            hhdVar.b0(str, j, i, tgdVar, j2, j3);
        }
    }

    @Override
    public final boolean c0() {
        return false;
    }

    public final View e(int i, int i2, int i3, int i4) {
        int i5;
        vjc vjcVar = (vjc) this.c;
        wjc wjcVar = (wjc) this.b;
        int A = wjcVar.A();
        int I = wjcVar.I();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View Q = wjcVar.Q(i);
            int r = wjcVar.r(Q);
            int U = wjcVar.U(Q);
            vjcVar.b = A;
            vjcVar.c = I;
            vjcVar.d = r;
            vjcVar.e = U;
            if (i3 != 0) {
                vjcVar.a = i3;
                if (vjcVar.a()) {
                    return Q;
                }
            }
            if (i4 != 0) {
                vjcVar.a = i4;
                if (vjcVar.a()) {
                    view = Q;
                }
            }
            i += i5;
        }
        return view;
    }

    public final boolean f(View view) {
        vjc vjcVar = (vjc) this.c;
        wjc wjcVar = (wjc) this.b;
        int A = wjcVar.A();
        int I = wjcVar.I();
        int r = wjcVar.r(view);
        int U = wjcVar.U(view);
        vjcVar.b = A;
        vjcVar.c = I;
        vjcVar.d = r;
        vjcVar.e = U;
        vjcVar.a = 24579;
        return vjcVar.a();
    }

    @Override
    public final void g(Bitmap bitmap) {
        ufb ufbVar = (ufb) this.b;
        ufbVar.c = bitmap;
        cdf cdfVar = (cdf) this.c;
        cdfVar.l = ufbVar;
        cdfVar.b();
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final boolean i1() {
        return false;
    }

    @Override
    public final boolean i2(int i) {
        return false;
    }

    public final synchronized void j(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    rid.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    rid.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                    return;
                }
                PowerManager.WakeLock newWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.c = newWakeLock;
                newWakeLock.setReferenceCounted(false);
            }
        }
        PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) this.c;
        if (wakeLock == null) {
            return;
        }
        if (z && z2) {
            z3 = true;
        }
        if (z3) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    @Override
    public final boolean j1(s67 s67Var) {
        return bq1.a(s67Var);
    }

    @Override
    public final boolean j2(bd2 bd2Var, s67 s67Var) {
        return false;
    }

    @Override
    public final boolean k0(bd2 bd2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(bd2 bd2Var, int i) {
        return false;
    }

    @Override
    public final ihb l(int i, int i2, byte[] bArr) {
        return mk9.c(this, bArr, i2);
    }

    @Override
    public final dpb l2() {
        return null;
    }

    public final int n(Context context, w15 w15Var) {
        hze.h(context);
        hze.h(w15Var);
        int i = 0;
        if (!w15Var.v()) {
            return 0;
        }
        int i2 = w15Var.i();
        int o = o(i2);
        if (o != -1) {
            return o;
        }
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            int i3 = 0;
            while (true) {
                if (i3 < sparseIntArray.size()) {
                    int keyAt = sparseIntArray.keyAt(i3);
                    if (keyAt > i2 && sparseIntArray.get(keyAt) == 0) {
                        break;
                    }
                    i3++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                i = ((b25) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    public final int o(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        me1 me1Var;
        boolean z3;
        String str;
        qkd qkdVar = (qkd) this.b;
        me1 me1Var2 = (me1) this.c;
        iy6 iy6Var = qkdVar.b;
        hg6 hg6Var = qkd.i;
        if (task.isSuccessful()) {
            Bundle bundle = (Bundle) task.getResult();
            if (bundle != null && bundle.containsKey("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED")) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (true != z3) {
                str = "not existed";
            } else {
                str = "existed";
            }
            hg6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(hg6Var.a, hg6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(me1Var2.y)));
                if (!z && me1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (iy6Var == null && (me1Var = qkdVar.c) != null) {
                    boolean z4 = me1Var.w;
                    boolean z5 = me1Var.s;
                    jy6 jy6Var = new jy6();
                    if (Build.VERSION.SDK_INT >= 30) {
                        jy6Var.b = z2;
                        jy6Var.d = z4;
                        jy6Var.c = z5;
                    }
                    iy6.i(new ky6(jy6Var));
                    Log.i(hg6Var.a, hg6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(qkdVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        yld yldVar = qkdVar.e;
                        hze.h(yldVar);
                        xjd xjdVar = new xjd(yldVar);
                        iy6.b();
                        iy6.c().f = xjdVar;
                        idf.a(k9f.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(hg6Var.a, hg6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(me1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (iy6Var == null) {
        }
    }

    public final void p(Status status, boolean z) {
        HashMap hashMap;
        HashMap hashMap2;
        Map map = (Map) this.b;
        synchronized (map) {
            hashMap = new HashMap(map);
        }
        Map map2 = (Map) this.c;
        synchronized (map2) {
            hashMap2 = new HashMap(map2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).e(status);
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((TaskCompletionSource) entry2.getKey()).trySetException(new bp(status));
            }
        }
    }

    public final void r(fpe fpeVar) {
        try {
            D(fpeVar, (lte) this.b);
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void s(fpe fpeVar, int i, long j) {
        try {
            ate ateVar = (ate) ((lte) this.b).g();
            ateVar.b();
            lte.p((lte) ateVar.b, i);
            lte lteVar = (lte) ateVar.a();
            this.b = lteVar;
            if (j != 0) {
                ate ateVar2 = (ate) lteVar.g();
                ateVar2.b();
                lte.r((lte) ateVar2.b, j);
                lteVar = (lte) ateVar2.a();
            }
            D(fpeVar, lteVar);
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final String t(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((tmb) this.c).s && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    @Override
    public final void t0(String str, long j, long j2, long j3) {
        hhd hhdVar = (hhd) this.b;
        if (hhdVar != null) {
            hhdVar.t0(str, j, j2, j3);
        }
    }

    @Override
    public final Object then(Task task) {
        ms9 ms9Var = (ms9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return ms9Var.d(bundle).onSuccessTask(up3.d, ged.a);
        }
        return task;
    }

    @Override
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    public final void v(fpe fpeVar, long j, boolean z) {
        try {
            toe toeVar = (toe) fpeVar.g();
            fve fveVar = (fve) fpeVar.o().g();
            fveVar.b();
            fwe.n((fwe) fveVar.b, z);
            toeVar.b();
            fpe.r((fpe) toeVar.b, (fwe) fveVar.a());
            fpe fpeVar2 = (fpe) toeVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            lte lteVar = (lte) this.b;
            if (i != 0) {
                ate ateVar = (ate) lteVar.g();
                ateVar.b();
                lte.r((lte) ateVar.b, j);
                lteVar = (lte) ateVar.a();
            }
            D(fpeVar2, lteVar);
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void w(fpe fpeVar, int i, long j, boolean z) {
        try {
            ate ateVar = (ate) ((lte) this.b).g();
            ateVar.b();
            lte.p((lte) ateVar.b, i);
            this.b = (lte) ateVar.a();
            toe toeVar = (toe) fpeVar.g();
            fve fveVar = (fve) fpeVar.o().g();
            fveVar.b();
            fwe.n((fwe) fveVar.b, z);
            toeVar.b();
            fpe.r((fpe) toeVar.b, (fwe) fveVar.a());
            fpe fpeVar2 = (fpe) toeVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            lte lteVar = (lte) this.b;
            if (i2 != 0) {
                ate ateVar2 = (ate) lteVar.g();
                ateVar2.b();
                lte.r((lte) ateVar2.b, j);
                lteVar = (lte) ateVar2.a();
            }
            D(fpeVar2, lteVar);
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    public final void x(vre vreVar) {
        try {
            kwe t = twe.t();
            t.c((lte) this.b);
            t.b();
            twe.p((twe) t.b, vreVar);
            ((n41) this.c).p((twe) t.a());
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void y(zxe zxeVar) {
        try {
            kwe t = twe.t();
            t.c((lte) this.b);
            t.b();
            twe.r((twe) t.b, zxeVar);
            ((n41) this.c).p((twe) t.a());
        } catch (Throwable th) {
            xod.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean y0(long j) {
        return ((tmb) this.c).w;
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void i() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void z1() {
    }

    @Override
    public final void A(bd2 bd2Var) {
    }

    @Override
    public final void C0(bd2 bd2Var) {
    }

    @Override
    public final void G(bd2 bd2Var) {
    }

    @Override
    public final void G1(bd2 bd2Var) {
    }

    @Override
    public final void I1(bd2 bd2Var) {
    }

    @Override
    public final void J0(bd2 bd2Var) {
    }

    @Override
    public final void N0(bd2 bd2Var) {
    }

    @Override
    public final void N1(bd2 bd2Var) {
    }

    @Override
    public final void O(bd2 bd2Var) {
    }

    @Override
    public final void Q(bd2 bd2Var) {
    }

    @Override
    public final void T(s67 s67Var) {
    }

    @Override
    public final void T0(bd2 bd2Var) {
    }

    @Override
    public final void X0(bd2 bd2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(bd2 bd2Var) {
    }

    @Override
    public final void d0(s67 s67Var) {
    }

    @Override
    public final void e2(bd2 bd2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(bd2 bd2Var) {
    }

    @Override
    public final void j0(bd2 bd2Var) {
    }

    @Override
    public final void k(bd2 bd2Var) {
    }

    @Override
    public final void m2(bd2 bd2Var) {
    }

    @Override
    public final void n1(p67 p67Var) {
    }

    @Override
    public final void v1(bd2 bd2Var) {
    }

    @Override
    public final void A0(bd2 bd2Var, boolean z) {
    }

    @Override
    public final void I0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(bd2 bd2Var, z58 z58Var) {
    }

    @Override
    public final void U(bd2 bd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(bd2 bd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(bd2 bd2Var, int i) {
    }

    @Override
    public final void l0(bd2 bd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(bd2 bd2Var, boolean z) {
    }

    @Override
    public final void q1(bd2 bd2Var, int i) {
    }

    @Override
    public final void u0(bd2 bd2Var, long j) {
    }

    @Override
    public final void y1(bd2 bd2Var, ir0 ir0Var) {
    }

    public nmb(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public nmb(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public nmb(Context context, lte lteVar) {
        this.a = (byte) 15;
        n41 n41Var = new n41((byte) 12);
        try {
            i8c.b(context);
            n41Var.c = i8c.a().c(q61.e).a("PLAY_BILLING_LIBRARY", new s44("proto"), new Object());
        } catch (Throwable unused) {
            n41Var.b = true;
        }
        this.c = n41Var;
        this.b = lteVar;
    }

    @Override
    public final void F(bd2 bd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(bd2 bd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(bd2 bd2Var, float f, float f2) {
    }

    @Override
    public final void L(bd2 bd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(bd2 bd2Var, float f, float f2) {
    }

    @Override
    public final void f1(bd2 bd2Var, float f, float f2) {
    }

    @Override
    public final void h2(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(bd2 bd2Var, int i, int i2) {
    }

    @Override
    public final void r1(bd2 bd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(bd2 bd2Var, float f, float f2) {
    }

    public nmb(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new ivd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public nmb(dvd dvdVar) {
        this.a = (byte) 20;
        this.c = new Object();
        this.b = dvdVar;
        iaf.O3();
    }

    public nmb(b25 b25Var) {
        this.a = (byte) 7;
        this.b = new SparseIntArray();
        hze.h(b25Var);
        this.c = b25Var;
    }

    public nmb(byte b, boolean z) {
        this.a = b;
    }

    public nmb(wjc wjcVar) {
        this.a = (byte) 1;
        this.b = wjcVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public nmb(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.c = new AtomicLong(-1L);
                this.b = new z15(context, tb4.o, new knb("mlkit:vision"), y15.c);
                return;
            default:
                this.b = context;
                return;
        }
    }

    public nmb(hlc hlcVar) {
        this.a = (byte) 2;
        this.c = hlcVar;
        this.b = new Rect();
    }

    @Override
    public final void W(bd2 bd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(bd2 bd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(bd2 bd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(bd2 bd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(bd2 bd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(bd2 bd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(bd2 bd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void T1(bd2 bd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
