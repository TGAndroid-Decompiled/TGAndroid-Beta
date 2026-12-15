package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.media.MediaExtractor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Messenger;
import android.os.Parcel;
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
import java.io.Closeable;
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
public final class bza implements jhb, sd2, sz7, mob, nb4, oi9, pod, k64, OnCompleteListener, lyd, hkd, Continuation {
    public final byte a;
    public Object b;
    public Object c;

    public bza(byte b) {
        this.a = b;
        switch (b) {
            case 10:
                this.b = DesugarCollections.synchronizedMap(new WeakHashMap());
                this.c = DesugarCollections.synchronizedMap(new WeakHashMap());
                return;
            case 15:
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            default:
                this.b = new p68();
                this.c = new dad();
                return;
        }
    }

    private final void d(java.lang.Object r50, java.lang.Object r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bza.d(java.lang.Object, java.lang.Object):void");
    }

    public final void A(lwe lweVar, int i, long j) {
        try {
            g0f g0fVar = (g0f) ((r0f) this.b).g();
            g0fVar.b();
            r0f.p((r0f) g0fVar.b, i);
            r0f r0fVar = (r0f) g0fVar.a();
            this.b = r0fVar;
            if (j != 0) {
                g0f g0fVar2 = (g0f) r0fVar.g();
                g0fVar2.b();
                r0f.r((r0f) g0fVar2.b, j);
                r0fVar = (r0f) g0fVar2.a();
            }
            O(lweVar, r0fVar);
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean A1(xa7 xa7Var) {
        return ds1.a(xa7Var);
    }

    @Override
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final zvb B2() {
        return null;
    }

    public final void C(lwe lweVar, long j, boolean z) {
        try {
            zve zveVar = (zve) lweVar.g();
            l2f l2fVar = (l2f) lweVar.o().g();
            l2fVar.b();
            l3f.n((l3f) l2fVar.b, z);
            zveVar.b();
            lwe.r((lwe) zveVar.b, (l3f) l2fVar.a());
            lwe lweVar2 = (lwe) zveVar.a();
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            r0f r0fVar = (r0f) this.b;
            if (i != 0) {
                g0f g0fVar = (g0f) r0fVar.g();
                g0fVar.b();
                r0f.r((r0f) g0fVar.b, j);
                r0fVar = (r0f) g0fVar.a();
            }
            O(lweVar2, r0fVar);
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final void F(float r4, int r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bza.F(float, int):void");
    }

    @Override
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    public final void H(lwe lweVar, int i, long j, boolean z) {
        try {
            g0f g0fVar = (g0f) ((r0f) this.b).g();
            g0fVar.b();
            r0f.p((r0f) g0fVar.b, i);
            this.b = (r0f) g0fVar.a();
            zve zveVar = (zve) lweVar.g();
            l2f l2fVar = (l2f) lweVar.o().g();
            l2fVar.b();
            l3f.n((l3f) l2fVar.b, z);
            zveVar.b();
            lwe.r((lwe) zveVar.b, (l3f) l2fVar.a());
            lwe lweVar2 = (lwe) zveVar.a();
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            r0f r0fVar = (r0f) this.b;
            if (i2 != 0) {
                g0f g0fVar2 = (g0f) r0fVar.g();
                g0fVar2.b();
                r0f.r((r0f) g0fVar2.b, j);
                r0fVar = (r0f) g0fVar2.a();
            }
            O(lweVar2, r0fVar);
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    public final void I(bze bzeVar) {
        try {
            r3f t = z3f.t();
            t.c((r0f) this.b);
            t.b();
            z3f.p((z3f) t.b, bzeVar);
            ((w41) this.c).r((z3f) t.a());
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final int I0() {
        return 0;
    }

    @Override
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    public final void L(f5f f5fVar) {
        try {
            r3f t = z3f.t();
            t.c((r0f) this.b);
            t.b();
            z3f.r((z3f) t.b, f5fVar);
            ((w41) this.c).r((z3f) t.a());
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(u5f u5fVar) {
        if (u5fVar == null) {
            return;
        }
        try {
            r3f t = z3f.t();
            t.c((r0f) this.b);
            t.b();
            z3f.s((z3f) t.b, u5fVar);
            ((w41) this.c).r((z3f) t.a());
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean M1() {
        return false;
    }

    @Override
    public final boolean N0(long j) {
        return ((mtb) this.c).s;
    }

    public final void O(lwe lweVar, r0f r0fVar) {
        if (lweVar == null) {
            return;
        }
        try {
            r3f t = z3f.t();
            t.c(r0fVar);
            t.b();
            z3f.n((z3f) t.b, lweVar);
            ((w41) this.c).r((z3f) t.a());
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final boolean R() {
        return false;
    }

    public final void S(lxe lxeVar, r0f r0fVar) {
        try {
            r3f t = z3f.t();
            t.c(r0fVar);
            t.b();
            z3f.o((z3f) t.b, lxeVar);
            ((w41) this.c).r((z3f) t.a());
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override
    public final int W() {
        return 0;
    }

    @Override
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final um8 Y1() {
        return null;
    }

    @Override
    public final k64 a(Class cls, cz7 cz7Var) {
        ((HashMap) this.b).put(cls, cz7Var);
        ((HashMap) this.c).remove(cls);
        return this;
    }

    @Override
    public final qw1 a0() {
        return null;
    }

    @Override
    public final void accept(Object obj, Object obj2) {
        boolean z = false;
        switch (this.a) {
            case 12:
                gid gidVar = new gid((ne4) this.b, (TaskCompletionSource) obj2, (byte) 0);
                xhd xhdVar = (xhd) ((wid) obj).k();
                Parcel c = xhdVar.c();
                lhd.c(c, gidVar);
                lhd.b(c, (fp) this.c);
                xhdVar.d(c, 1);
                return;
            case 16:
                d(obj, obj2);
                return;
            default:
                iud iudVar = (iud) this.b;
                String str = (String) this.c;
                rwf rwfVar = (rwf) obj;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                if (iudVar.G == 2) {
                    z = true;
                }
                z6f.j("Not connected to device", z);
                hmd hmdVar = (hmd) rwfVar.k();
                Parcel R = hmdVar.R();
                R.writeString(str);
                hmdVar.W(R, 5);
                synchronized (iudVar.t) {
                    if (iudVar.q != null) {
                        taskCompletionSource.setException(p1e.a(new Status(2001, null, null, null)));
                        return;
                    } else {
                        iudVar.q = taskCompletionSource;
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
    public final boolean b2(long j) {
        return ((mtb) this.c).r;
    }

    @Override
    public final void c(Bitmap bitmap) {
        jgc jgcVar = (jgc) this.b;
        jgcVar.c = bitmap;
        ikf ikfVar = (ikf) this.c;
        ikfVar.l = jgcVar;
        ikfVar.b();
    }

    public final View e(int i, int i2, int i3, int i4) {
        int i5;
        x22 x22Var = (x22) this.c;
        vqc vqcVar = (vqc) this.b;
        int h0 = vqcVar.h0();
        int O0 = vqcVar.O0();
        if (i2 > i) {
            i5 = 1;
        } else {
            i5 = -1;
        }
        View view = null;
        while (i != i2) {
            View C1 = vqcVar.C1(i);
            int L = vqcVar.L(C1);
            int U1 = vqcVar.U1(C1);
            x22Var.b = h0;
            x22Var.c = O0;
            x22Var.d = L;
            x22Var.e = U1;
            if (i3 != 0) {
                x22Var.a = i3;
                if (x22Var.a()) {
                    return C1;
                }
            }
            if (i4 != 0) {
                x22Var.a = i4;
                if (x22Var.a()) {
                    view = C1;
                }
            }
            i += i5;
        }
        return view;
    }

    @Override
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override
    public final String f() {
        return "tg|" + ((Uri) this.b).getQueryParameter("id") + "|" + ((Long) this.c);
    }

    @Override
    public final boolean f0() {
        return false;
    }

    @Override
    public final boolean f2(xa7 xa7Var) {
        return true;
    }

    @Override
    public final void g(String str, long j, int i, bod bodVar, long j2, long j3) {
        ((iod) this.c).g = null;
        pod podVar = (pod) this.b;
        if (podVar != null) {
            podVar.g(str, j, i, bodVar, j2, j3);
        }
    }

    @Override
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final void h(String str, long j, long j2, long j3) {
        pod podVar = (pod) this.b;
        if (podVar != null) {
            podVar.h(str, j, j2, j3);
        }
    }

    @Override
    public final cob i(int i, int i2, byte[] bArr) {
        return ms9.c(this, bArr, i2);
    }

    public final String j(String str) {
        Resources resources = (Resources) this.b;
        int identifier = resources.getIdentifier(str, "string", (String) this.c);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @Override
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    public final boolean k() {
        z0d z0dVar = (z0d) this.c;
        if (z0dVar.R0 <= 0.0f && !z0dVar.v0()) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean k0() {
        return false;
    }

    @Override
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final void l(byte[] r19, int r20, int r21, defpackage.lob r22, defpackage.ew2 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bza.l(byte[], int, int, lob, ew2):void");
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final Closeable n(MediaExtractor mediaExtractor) {
        khb khbVar = new khb(((Long) this.c).longValue(), (Uri) this.b);
        mediaExtractor.setDataSource(khbVar);
        return khbVar;
    }

    public final boolean o(View view) {
        x22 x22Var = (x22) this.c;
        vqc vqcVar = (vqc) this.b;
        int h0 = vqcVar.h0();
        int O0 = vqcVar.O0();
        int L = vqcVar.L(view);
        int U1 = vqcVar.U1(view);
        x22Var.b = h0;
        x22Var.c = O0;
        x22Var.d = L;
        x22Var.e = U1;
        x22Var.a = 24579;
        return x22Var.a();
    }

    @Override
    public final void onComplete(Task task) {
        boolean z;
        boolean z2;
        ze1 ze1Var;
        boolean z3;
        String str;
        yrd yrdVar = (yrd) this.b;
        ze1 ze1Var2 = (ze1) this.c;
        l27 l27Var = yrdVar.b;
        zk6 zk6Var = yrd.i;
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
            zk6Var.b("The module-to-client output switcher flag %s", str);
            if (z3) {
                z = bundle.getBoolean("com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED");
                Log.i(zk6Var.a, zk6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
                if (!z && ze1Var2.y) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (l27Var == null && (ze1Var = yrdVar.c) != null) {
                    boolean z4 = ze1Var.w;
                    boolean z5 = ze1Var.s;
                    m27 m27Var = new m27();
                    if (Build.VERSION.SDK_INT >= 30) {
                        m27Var.b = z2;
                        m27Var.d = z4;
                        m27Var.c = z5;
                    }
                    l27.i(new n27(m27Var));
                    Log.i(zk6Var.a, zk6Var.d("media transfer = %b, session transfer = %b, transfer to local = %b, in-app output switcher = %b", Boolean.valueOf(yrdVar.f), Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z5)));
                    if (z4) {
                        gtd gtdVar = yrdVar.e;
                        z6f.h(gtdVar);
                        frd frdVar = new frd(gtdVar);
                        l27.b();
                        l27.c().f = frdVar;
                        okf.a(qgf.CAST_TRANSFER_TO_LOCAL_ENABLED);
                        return;
                    }
                    return;
                }
            }
        }
        z = true;
        Log.i(zk6Var.a, zk6Var.d("Set up output switcher flags: %b (from module), %b (from CastOptions)", Boolean.valueOf(z), Boolean.valueOf(ze1Var2.y)));
        if (!z) {
        }
        z2 = false;
        if (l27Var == null) {
        }
    }

    @Override
    public final int p() {
        return 1;
    }

    @Override
    public final edd r1(View view, edd eddVar) {
        fsc fscVar = (fsc) this.c;
        edd i = jrc.i(view, eddVar);
        if (i.a.n()) {
            return i;
        }
        Rect rect = (Rect) this.b;
        rect.left = i.b();
        rect.top = i.d();
        rect.right = i.c();
        rect.bottom = i.a();
        int childCount = fscVar.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            edd b = jrc.b(fscVar.getChildAt(i2), i);
            rect.left = Math.min(b.b(), rect.left);
            rect.top = Math.min(b.d(), rect.top);
            rect.right = Math.min(b.c(), rect.right);
            rect.bottom = Math.min(b.a(), rect.bottom);
        }
        return i.f(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final int s(Context context, w55 w55Var) {
        z6f.h(context);
        z6f.h(w55Var);
        int i = 0;
        if (!w55Var.v()) {
            return 0;
        }
        int i2 = w55Var.i();
        int v = v(i2);
        if (v != -1) {
            return v;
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
                i = ((c65) this.c).c(context, i2);
            }
            sparseIntArray.put(i2, i);
        }
        return i;
    }

    @Override
    public final Object then(Task task) {
        py9 py9Var = (py9) this.b;
        Bundle bundle = (Bundle) this.c;
        if (!task.isSuccessful()) {
            return task;
        }
        Bundle bundle2 = (Bundle) task.getResult();
        if (bundle2 != null && bundle2.containsKey("google.messenger")) {
            return py9Var.d(bundle).onSuccessTask(kr3.d, old.a);
        }
        return task;
    }

    @Override
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    public final int v(int i) {
        int i2;
        SparseIntArray sparseIntArray = (SparseIntArray) this.b;
        synchronized (sparseIntArray) {
            i2 = sparseIntArray.get(i, -1);
        }
        return i2;
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        mdd mddVar = (mdd) this.c;
        mddVar.c.a(f);
        mddVar.d.a(f);
        mddVar.b.a(f);
        ((Runnable) this.b).run();
    }

    @Override
    public final boolean w2(int i) {
        return false;
    }

    @Override
    public final String x(long j) {
        String trim = ((EditTextBoldCursor) this.b).getText().toString().trim();
        if (trim.length() > 16) {
            trim = trim.substring(0, 16);
        }
        if (!((mtb) this.c).r && TextUtils.isEmpty(trim)) {
            return null;
        }
        return trim;
    }

    public final void y(Status status, boolean z) {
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

    @Override
    public final boolean y2(yd2 yd2Var, xa7 xa7Var) {
        return false;
    }

    public final void z(lwe lweVar) {
        try {
            O(lweVar, (r0f) this.b);
        } catch (Throwable th) {
            ewd.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final boolean z1() {
        return false;
    }

    @Override
    public final void D0() {
    }

    @Override
    public final void Q1() {
    }

    @Override
    public final void k1() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void reset() {
    }

    @Override
    public final void s2() {
    }

    @Override
    public final void u() {
    }

    @Override
    public final void z2() {
    }

    @Override
    public final void E(yd2 yd2Var) {
    }

    @Override
    public final void E1(ua7 ua7Var) {
    }

    @Override
    public final void E2(yd2 yd2Var) {
    }

    @Override
    public final void K(yd2 yd2Var) {
    }

    @Override
    public final void L1(yd2 yd2Var) {
    }

    @Override
    public final void R0(yd2 yd2Var) {
    }

    @Override
    public final void W1(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void X1(yd2 yd2Var) {
    }

    @Override
    public final void Z(yd2 yd2Var) {
    }

    @Override
    public final void a1(yd2 yd2Var) {
    }

    @Override
    public final void b0(xa7 xa7Var) {
    }

    @Override
    public final void d2(yd2 yd2Var) {
    }

    @Override
    public final void e0(int i) {
    }

    @Override
    public final void f1(yd2 yd2Var) {
    }

    @Override
    public final void l0(xa7 xa7Var) {
    }

    @Override
    public final void n0(String str) {
    }

    @Override
    public final void n1(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r(yd2 yd2Var) {
    }

    @Override
    public final void s1(yd2 yd2Var) {
    }

    @Override
    public final void t0(yd2 yd2Var) {
    }

    @Override
    public final void t2(yd2 yd2Var) {
    }

    @Override
    public final void y1(yd2 yd2Var) {
    }

    @Override
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void a2(String str, String str2) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void c2(yd2 yd2Var, ec8 ec8Var) {
    }

    @Override
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    public bza(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void B(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void b1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void q2(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    public bza(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public bza(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 27:
                this.c = new AtomicLong(-1L);
                this.b = new a65(context, ne4.o, new gub("mlkit:vision"), z55.c);
                return;
            default:
                z6f.h(context);
                Resources resources = context.getResources();
                this.b = resources;
                this.c = resources.getResourcePackageName(2131689567);
                return;
        }
    }

    public bza(Context context, r0f r0fVar) {
        this.a = (byte) 19;
        w41 w41Var = new w41((byte) 12);
        try {
            ifc.b(context);
            w41Var.c = ifc.a().c(c71.e).a("PLAY_BILLING_LIBRARY", new l64("proto"), new Object());
        } catch (Throwable unused) {
            w41Var.b = true;
        }
        this.c = w41Var;
        this.b = r0fVar;
    }

    public bza(IBinder iBinder) {
        this.a = (byte) 26;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new p2e(iBinder);
            this.b = null;
        } else {
            Log.w("MessengerIpcClient", "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor)));
            throw new RemoteException();
        }
    }

    public bza(pxd pxdVar) {
        this.a = (byte) 24;
        this.c = new Object();
        this.b = pxdVar;
        ohf.M3();
    }

    public bza(c65 c65Var) {
        this.a = (byte) 11;
        this.b = new SparseIntArray();
        z6f.h(c65Var);
        this.c = c65Var;
    }

    public bza(byte b, boolean z) {
        this.a = b;
    }

    public bza(int i) {
        this.a = (byte) 0;
        Bitmap createBitmap = Bitmap.createBitmap(i, i, Bitmap.Config.ALPHA_8);
        this.b = createBitmap;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        this.c = new BitmapShader(createBitmap, tileMode, tileMode);
    }

    public bza(vqc vqcVar) {
        this.a = (byte) 4;
        this.b = vqcVar;
        ?? obj = new Object();
        obj.a = 0;
        this.c = obj;
    }

    public bza(fsc fscVar) {
        this.a = (byte) 5;
        this.c = fscVar;
        this.b = new Rect();
    }

    @Override
    public final void C0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void d0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void N(yd2 yd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void I1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
