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
public final class qob implements sc2, vv7, vjb, y94, me9, rjd, u44, OnCompleteListener, otd, jfd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public qob(byte b) {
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
                this.b = new n28();
                this.c = new d5d();
                return;
        }
    }

    private final void e(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qob.e(java.lang.Object, java.lang.Object):void");
    }

    @Override
    public final boolean A0(long j) {
        return ((wob) this.c).w;
    }

    @Override
    public final void B(byte[] r19, int r20, int r21, defpackage.ujb r22, defpackage.ru2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qob.B(byte[], int, int, ujb, ru2):void");
    }

    public final void C(j0f j0fVar) {
        try {
            vye t = dze.t();
            t.c((vve) this.b);
            t.b();
            dze.r((dze) t.b, j0fVar);
            ((z31) this.c).o((dze) t.a());
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void D(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qob.D(float, int):void");
    }

    @Override
    public final boolean D1(gm gmVar) {
        return false;
    }

    @Override
    public final boolean E(yc2 yc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final void I(y0f y0fVar) {
        if (y0fVar == null) {
            return;
        }
        try {
            vye t = dze.t();
            t.c((vve) this.b);
            t.b();
            dze.s((dze) t.b, y0fVar);
            ((z31) this.c).o((dze) t.a());
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(ore oreVar, vve vveVar) {
        if (oreVar == null) {
            return;
        }
        try {
            vye t = dze.t();
            t.c(vveVar);
            t.b();
            dze.n((dze) t.b, oreVar);
            ((z31) this.c).o((dze) t.a());
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean J0(yc2 yc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final int L() {
        return 1;
    }

    @Override
    public final si8 M1() {
        return null;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O1(long j) {
        return ((wob) this.c).s;
    }

    @Override
    public final String P0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final int Q(yc2 yc2Var) {
        return 0;
    }

    @Override
    public final xv1 S() {
        return null;
    }

    @Override
    public final boolean S0(yc2 yc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean U1(z77 z77Var) {
        return true;
    }

    public final void V(ose oseVar, vve vveVar) {
        try {
            vye t = dze.t();
            t.c(vveVar);
            t.b();
            dze.o((dze) t.b, oseVar);
            ((z31) this.c).o((dze) t.a());
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean Y1(yc2 yc2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final boolean Z1(yc2 yc2Var) {
        return false;
    }

    @Override
    public final u44 a(Class cls, hv7 hv7Var) {
        ((HashMap) this.b).put(cls, hv7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override
    public final CharacterStyle a0(yc2 yc2Var) {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 8:
                jdd jddVar = new jdd((nc4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                add addVar = (add) ((xdd) obj).k();
                Parcel c = addVar.c();
                ocd.c(c, jddVar);
                ocd.b(c, (eo) this.c);
                addVar.d(c, 1);
                return;
            case 12:
                e(obj, obj2);
                return;
            default:
                lpd lpdVar = (lpd) this.b;
                String str = (String) this.c;
                trf trfVar = (trf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (lpdVar.G == 2) {
                    z = true;
                }
                x1f.j("Not connected to device", z);
                jhd jhdVar = (jhd) trfVar.k();
                Parcel R = jhdVar.R();
                R.writeString(str);
                jhdVar.W(R, 5);
                synchronized (lpdVar.t) {
                    if (lpdVar.q != null) {
                        taskCompletionSource.setException(rwd.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        lpdVar.q = taskCompletionSource;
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
    public final void c(Bitmap bitmap) {
        xhb xhbVar = (xhb) this.b;
        xhbVar.c = bitmap;
        lff lffVar = (lff) this.c;
        lffVar.l = xhbVar;
        lffVar.b();
    }

    @Override
    public final void c0(String str, long j, int i, djd djdVar, long j2, long j3) {
        ((kjd) this.c).g = null;
        rjd rjdVar = (rjd) this.b;
        if (rjdVar != null) {
            rjdVar.c0(str, j, i, djdVar, j2, j3);
        }
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final View f(int i, int i2, int i3, int i4) {
        int i5;
        f22 f22Var = (f22) this.c;
        bmc bmcVar = (bmc) this.b;
        int D = bmcVar.D();
        int N = bmcVar.N();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View X = bmcVar.X(i);
            int t = bmcVar.t(X);
            int a0 = bmcVar.a0(X);
            f22Var.b = D;
            f22Var.c = N;
            f22Var.d = t;
            f22Var.e = a0;
            if (i3 != 0) {
                f22Var.a = i3;
                if (f22Var.a()) {
                    return X;
                }
            }
            if (i4 != 0) {
                f22Var.a = i4;
                if (f22Var.a()) {
                    view = X;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override
    public final boolean g() {
        return true;
    }

    public final boolean i(View view) {
        f22 f22Var = (f22) this.c;
        bmc bmcVar = (bmc) this.b;
        int D = bmcVar.D();
        int N = bmcVar.N();
        int t = bmcVar.t(view);
        int a0 = bmcVar.a0(view);
        f22Var.b = D;
        f22Var.c = N;
        f22Var.d = t;
        f22Var.e = a0;
        f22Var.a = 24579;
        return f22Var.a();
    }

    public final synchronized void j(boolean z, boolean z2) {
        boolean z3 = false;
        if (z) {
            if (((PowerManager.WakeLock) this.c) == null) {
                if (((Context) this.b).checkSelfPermission("android.permission.WAKE_LOCK") != 0) {
                    bld.f("WakeLockManager", "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
                    return;
                }
                PowerManager powerManager = (PowerManager) ((Context) this.b).getSystemService("power");
                if (powerManager == null) {
                    bld.f("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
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

    public final int k(Context context, s25 s25Var) {
        x1f.h(context);
        x1f.h(s25Var);
        int i = 0;
        if (!s25Var.v()) {
            return 0;
        }
        int i2 = s25Var.i();
        int n = n(i2);
        if (n != -1) {
            return n;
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
                i = ((y25) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    @Override
    public final boolean l0(yc2 yc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean l1() {
        return false;
    }

    @Override
    public final boolean m1(z77 z77Var) {
        return pp1.a(z77Var);
    }

    @Override
    public final boolean m2(int i) {
        return false;
    }

    public final int n(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override
    public final boolean n1(yc2 yc2Var, int i) {
        return false;
    }

    @Override
    public final boolean n2(yc2 yc2Var, z77 z77Var) {
        return false;
    }

    public final void o(Status status, boolean z) {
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
                ((TaskCompletionSource) entry2.getKey()).trySetException(new zn(status));
            }
        }
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        zd1 zd1Var;
        boolean z3;
        String str;
        bnd bndVar = (bnd) this.b;
        zd1 zd1Var2 = (zd1) this.c;
        oz6 oz6Var = bndVar.b;
        oh6 oh6Var = bnd.i;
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
            oh6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(oh6Var.a, oh6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(zd1Var2.y)));
                if (!z && zd1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (oz6Var == null && (zd1Var = bndVar.c) != null) {
                    boolean z4 = zd1Var.w;
                    boolean z5 = zd1Var.s;
                    pz6 pz6Var = new pz6();
                    if (Build.VERSION.SDK_INT >= 30) {
                        pz6Var.b = z2;
                        pz6Var.d = z4;
                        pz6Var.c = z5;
                    }
                    oz6.i(new qz6(pz6Var));
                    Log.i(oh6Var.a, oh6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(bndVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        jod jodVar = bndVar.e;
                        x1f.h(jodVar);
                        hmd hmdVar = new hmd(jodVar);
                        oz6.b();
                        oz6.c().f = hmdVar;
                        rff.a(tbf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(oh6Var.a, oh6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(zd1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (oz6Var == null) {
        }
    }

    public final void p(ore oreVar) {
        try {
            J(oreVar, (vve) this.b);
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean p0(yc2 yc2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final hrb p2() {
        return null;
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        lnc lncVar = (lnc) this.c;
        f8d i = pmc.i(view, f8dVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = lncVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            f8d b = pmc.b(lncVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final void r(ore oreVar, int i, long j) {
        try {
            kve kveVar = (kve) ((vve) this.b).g();
            kveVar.b();
            vve.p((vve) kveVar.b, i);
            vve vveVar = (vve) kveVar.a();
            this.b = vveVar;
            if (j != 0) {
                kve kveVar2 = (kve) vveVar.g();
                kveVar2.b();
                vve.r((vve) kveVar2.b, j);
                vveVar = (vve) kveVar2.a();
            }
            J(oreVar, vveVar);
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final ljb s(int i, int i2, byte[] bArr) {
        return nm9.c(this, bArr, i2);
    }

    @Override
    public final String t(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((wob) this.c).s && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    @Override
    public final boolean t0(yc2 yc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final Object then(Task task) {
        ou9 ou9Var = (ou9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return ou9Var.d(bundle).onSuccessTask(tp3.d, qgd.a);
        }
        return task;
    }

    @Override
    public final void u0(String str, long j, long j2, long j3) {
        rjd rjdVar = (rjd) this.b;
        if (rjdVar != null) {
            rjdVar.u0(str, j, j2, j3);
        }
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        p8d p8dVar = (p8d) this.c;
        p8dVar.c.a(f);
        p8dVar.d.a(f);
        p8dVar.b.a(f);
        ((Runnable) this.b).run();
    }

    public final void w(ore oreVar, long j, boolean z) {
        try {
            cre creVar = (cre) oreVar.g();
            pxe pxeVar = (pxe) oreVar.o().g();
            pxeVar.b();
            pye.n((pye) pxeVar.b, z);
            creVar.b();
            ore.r((ore) creVar.b, (pye) pxeVar.a());
            ore oreVar2 = (ore) creVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            vve vveVar = (vve) this.b;
            if (i != 0) {
                kve kveVar = (kve) vveVar.g();
                kveVar.b();
                vve.r((vve) kveVar.b, j);
                vveVar = (vve) kveVar.a();
            }
            J(oreVar2, vveVar);
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void x(ore oreVar, int i, long j, boolean z) {
        try {
            kve kveVar = (kve) ((vve) this.b).g();
            kveVar.b();
            vve.p((vve) kveVar.b, i);
            this.b = (vve) kveVar.a();
            cre creVar = (cre) oreVar.g();
            pxe pxeVar = (pxe) oreVar.o().g();
            pxeVar.b();
            pye.n((pye) pxeVar.b, z);
            creVar.b();
            ore.r((ore) creVar.b, (pye) pxeVar.a());
            ore oreVar2 = (ore) creVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            vve vveVar = (vve) this.b;
            if (i2 != 0) {
                kve kveVar2 = (kve) vveVar.g();
                kveVar2.b();
                vve.r((vve) kveVar2.b, j);
                vveVar = (vve) kveVar2.a();
            }
            J(oreVar2, vveVar);
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean x0(yc2 yc2Var) {
        return false;
    }

    @Override
    public final void x1(yc2 yc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        y01.u(yc2Var.getContext(), str);
    }

    public final void y(fue fueVar) {
        try {
            vye t = dze.t();
            t.c((vve) this.b);
            t.b();
            dze.p((dze) t.b, fueVar);
            ((z31) this.c).o((dze) t.a());
        } catch (Throwable th) {
            hrd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void C1() {
    }

    @Override
    public final void T0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void h() {
    }

    @Override
    public final void o2() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void A(yc2 yc2Var) {
    }

    @Override
    public final void F0(yc2 yc2Var) {
    }

    @Override
    public final void G(yc2 yc2Var) {
    }

    @Override
    public final void J1(yc2 yc2Var) {
    }

    @Override
    public final void L1(yc2 yc2Var) {
    }

    @Override
    public final void M0(yc2 yc2Var) {
    }

    @Override
    public final void P(yc2 yc2Var) {
    }

    @Override
    public final void Q0(yc2 yc2Var) {
    }

    @Override
    public final void Q1(yc2 yc2Var) {
    }

    @Override
    public final void R(yc2 yc2Var) {
    }

    @Override
    public final void T(z77 z77Var) {
    }

    @Override
    public final void U0(yc2 yc2Var) {
    }

    @Override
    public final void X0(yc2 yc2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(yc2 yc2Var) {
    }

    @Override
    public final void e0(z77 z77Var) {
    }

    @Override
    public final void h0(String str) {
    }

    @Override
    public final void i2(yc2 yc2Var) {
    }

    @Override
    public final void k0(yc2 yc2Var) {
    }

    @Override
    public final void k1(yc2 yc2Var) {
    }

    @Override
    public final void l(yc2 yc2Var) {
    }

    @Override
    public final void q1(w77 w77Var) {
    }

    @Override
    public final void q2(yc2 yc2Var) {
    }

    @Override
    public final void y1(yc2 yc2Var) {
    }

    @Override
    public final void B1(yc2 yc2Var, tq0 tq0Var) {
    }

    @Override
    public final void D0(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void L0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void N1(String str, String str2) {
    }

    @Override
    public final void P1(yc2 yc2Var, b88 b88Var) {
    }

    @Override
    public final void U(yc2 yc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void X1(yc2 yc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void i0(yc2 yc2Var, int i) {
    }

    @Override
    public final void m0(yc2 yc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(yc2 yc2Var, boolean z) {
    }

    @Override
    public final void t1(yc2 yc2Var, int i) {
    }

    @Override
    public final void v0(yc2 yc2Var, long j) {
    }

    public qob(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public qob(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public qob(Context context, vve vveVar) {
        this.a = (byte) 15;
        z31 z31Var = new z31((byte) 12);
        try {
            nac.b(context);
            z31Var.c = nac.a().c(c61.e).a("PLAY_BILLING_LIBRARY", new v44("proto"), new Object());
        } catch (Throwable unused) {
            z31Var.b = true;
        }
        this.c = z31Var;
        this.b = vveVar;
    }

    @Override
    public final void F(yc2 yc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void I1(yc2 yc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void M(yc2 yc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N0(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void d2(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void i1(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void l2(yc2 yc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void o0(yc2 yc2Var, int i, int i2) {
    }

    @Override
    public final void u(yc2 yc2Var, float f, float f2) {
    }

    @Override
    public final void u1(yc2 yc2Var, boolean z, boolean z2) {
    }

    public qob(IBinder iBinder) {
        this.a = (byte) 22;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new sxd(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public qob(nxd nxdVar) {
        this.a = (byte) 20;
        this.c = new Object();
        this.b = nxdVar;
        rcf.O3();
    }

    public qob(y25 y25Var) {
        this.a = (byte) 7;
        this.b = new SparseIntArray();
        x1f.h(y25Var);
        this.c = y25Var;
    }

    public qob(byte b, boolean z) {
        this.a = b;
    }

    public qob(bmc bmcVar) {
        this.a = (byte) 1;
        this.b = bmcVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public qob(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 23:
                this.c = new AtomicLong(-1L);
                this.b = new w25(context, nc4.o, new opb("mlkit:vision"), v25.c);
                return;
            default:
                this.b = context;
                return;
        }
    }

    public qob(lnc lncVar) {
        this.a = (byte) 2;
        this.c = lncVar;
        this.b = new Rect();
    }

    @Override
    public final void W(yc2 yc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(yc2 yc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(yc2 yc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(yc2 yc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(yc2 yc2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void V0(yc2 yc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(yc2 yc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void W1(yc2 yc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void w1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
