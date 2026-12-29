package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarContextView;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.l;
public class kq6 implements t18, cs, v8a, an0, cua, tm7, s97, rg9, mu1, vh8, ok, zx3, fi9, hoe, SuccessContinuation, oba, kh6 {
    public static kq6 d;
    public final byte a;
    public final Object b;
    public static final Object c = new Object();
    public static final lth e = new lth((byte) 1);

    public kq6(byte b) {
        yzh yzhVar;
        this.a = b;
        switch (b) {
            case 2:
                if (Build.VERSION.SDK_INT >= 26) {
                    this.b = new w4(this);
                    return;
                } else {
                    this.b = new w4(this);
                    return;
                }
            case 28:
                this.b = new iab(h7f.b);
                return;
            default:
                try {
                    yzhVar = (yzh) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    yzhVar = e;
                }
                yzh[] yzhVarArr = {lth.b, yzhVar};
                ?? obj = new Object();
                obj.a = yzhVarArr;
                Charset charset = buh.a;
                this.b = obj;
                return;
        }
    }

    public static Task F(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zkg.a(1, new ay4(callable, taskCompletionSource, (byte) 21));
        return taskCompletionSource.getTask();
    }

    public static kq6 w() {
        kq6 kq6Var;
        synchronized (c) {
            kq6Var = d;
            if (kq6Var == null) {
                HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                handlerThread.start();
                kq6 kq6Var2 = new kq6(handlerThread.getLooper());
                d = kq6Var2;
                kq6Var = kq6Var2;
            }
        }
        return kq6Var;
    }

    public final void A() {
        kt0 kt0Var = (kt0) this.b;
        gt0 gt0Var = kt0Var.n;
        kt0.h0(kt0Var).g();
        p8a p8aVar = kt0Var.c;
        if (p8aVar != null) {
            p8aVar.invalidate();
        }
        if (kt0Var.s == null) {
            nm.r(gt0Var);
            nm.i3(gt0Var, 300L);
        }
    }

    @Override
    public final boolean B(int i) {
        if (((ChatAttachAlertPhotoLayout) this.b).V.d(i) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        ((ex1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    public boolean D(int i, int i2, Bundle bundle) {
        return false;
    }

    @Override
    public final int D0() {
        return 0;
    }

    @Override
    public final void E(nh6 nh6Var, long j, long j2) {
        int size;
        long j3;
        w88 w88Var = (w88) nh6Var;
        j83 j83Var = (j83) this.b;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        j83Var.n.getClass();
        j83Var.r.q(ih6Var, w88Var.c);
        a83 a83Var = (a83) w88Var.f;
        a83 a83Var2 = j83Var.J;
        if (a83Var2 == null) {
            size = 0;
        } else {
            size = a83Var2.l.size();
        }
        long j4 = a83Var.b(0).b;
        int i = 0;
        while (i < size && j83Var.J.b(i).b < j4) {
            i++;
        }
        if (a83Var.d) {
            if (size - i > a83Var.l.size()) {
                tgg.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = j83Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && a83Var.h * 1000 <= j5) {
                    tgg.g("DashMediaSource", "Loaded stale dynamic manifest: " + a83Var.h + ", " + j83Var.P);
                } else {
                    j83Var.O = 0;
                }
            }
            int i2 = j83Var.O;
            j83Var.O = i2 + 1;
            if (i2 < j83Var.n.f(w88Var.c)) {
                j83Var.I.postDelayed(j83Var.w, Math.min((j83Var.O - 1) * 1000, 5000));
                return;
            }
            j83Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        j83Var.J = a83Var;
        j83Var.K &= a83Var.d;
        j83Var.L = j - j2;
        j83Var.M = j;
        j83Var.Q += i;
        Uri uri = w88Var.b.a;
        synchronized (j83Var.u) {
            yr4 listIterator = j83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((nj6) listIterator.next()).a)) {
                    if (!a83Var.m.isEmpty()) {
                        j83Var.B = a83Var.m;
                    } else {
                        j83Var.B = fv5.u(new nj6(o5h.a(w88Var.d.c)));
                    }
                }
            }
        }
        a83 a83Var3 = j83Var.J;
        if (a83Var3.d && j83Var.N == j3) {
            i5 i5Var = a83Var3.i;
            if (i5Var != null) {
                String str = i5Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                j83Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                j83Var.w();
                                return;
                            }
                        }
                        j83Var.A(i5Var, new d5i((byte) 17));
                        return;
                    }
                    j83Var.A(i5Var, new Object());
                    return;
                }
                try {
                    j83Var.N = lbf.a0(i5Var.c) - j83Var.M;
                    j83Var.z(true);
                    return;
                } catch (u88 e2) {
                    j83Var.y(e2);
                    return;
                }
            }
            j83Var.w();
            return;
        }
        j83Var.z(true);
    }

    @Override
    public final float E0() {
        int h;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                h = di0.h(((t81) obj).T);
                break;
            default:
                h = di0.h(((zk1) obj).X0);
                break;
        }
        return h50.d(9.66f, h, 0);
    }

    public final void G(defpackage.gab r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq6.G(gab):void");
    }

    @Override
    public final int I0() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                return ((t81) obj).U;
            default:
                zk1 zk1Var = (zk1) obj;
                return zk1Var.Y0 + zk1Var.Z0;
        }
    }

    @Override
    public final boolean K0(int i) {
        bw6 N = ((ChatAttachAlertPhotoLayout) this.b).V.N(i);
        if (N != null && ChatAttachAlertPhotoLayout.V1.containsKey(Integer.valueOf(N.C))) {
            return true;
        }
        return false;
    }

    @Override
    public final int N1() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return yle.q1(qd0Var.f0, nn0Var.a(nn0Var.b));
    }

    @Override
    public final int O0() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return so2.f(qd0Var.f0, 352321535, nn0Var.a(nn0Var.d));
    }

    @Override
    public final float Q0() {
        return -1.0f;
    }

    @Override
    public final void R(nh6 nh6Var, long j, long j2, int i) {
        w88 w88Var = (w88) nh6Var;
        j83 j83Var = (j83) this.b;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        if (i != 0) {
            vbb vbbVar = w88Var.d;
            hh6Var.d = vbbVar.c;
            hh6Var.e = vbbVar.d;
            hh6Var.f = j2;
            hh6Var.g = vbbVar.b;
        }
        j83Var.r.v(new ih6(hh6Var), w88Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final float R0() {
        return -1.0f;
    }

    @Override
    public final boolean a() {
        return ((ig2) this.b).F1;
    }

    @Override
    public final void c(p97 p97Var, t97 t97Var) {
        ((we1) this.b).f.removeCallbacksAndMessages(p97Var);
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        dc7 messageObject;
        kh1 kh1Var = (kh1) this.b;
        HashSet hashSet = kh1Var.u0;
        if ((view instanceof pm1) && (messageObject = ((pm1) view).getMessageObject()) != null) {
            long j = messageObject.J0;
            if (j != -1) {
                if (hashSet.contains(Long.valueOf(j))) {
                    hashSet.remove(Long.valueOf(messageObject.J0));
                } else {
                    hashSet.add(Long.valueOf(messageObject.J0));
                }
                kh1Var.i1(true);
                kh1Var.W0();
                kh1Var.I.f();
                return;
            }
        }
        kh1Var.U0(view, f, f2);
    }

    @Override
    public final int f0() {
        ky kyVar = (ky) this.b;
        return kyVar.c - kyVar.b;
    }

    public v4 g(int i) {
        return null;
    }

    @Override
    public final CharSequence getContentDescription() {
        ky kyVar = (ky) this.b;
        byte b = kyVar.b;
        return String.valueOf(Math.round((kyVar.a.getProgress() * (kyVar.c - b)) + b));
    }

    public v4 h(int i) {
        return null;
    }

    @Override
    public final void i(nh6 nh6Var, long j, long j2, boolean z) {
        ((j83) this.b).x((w88) nh6Var, j, j2);
    }

    public final gab j() {
        Object objectVolatile = ny.a.getObjectVolatile((iab) this.b, iab.e);
        if (objectVolatile == yhg.a) {
            objectVolatile = null;
        }
        return (gab) objectVolatile;
    }

    @Override
    public final void k(p97 p97Var, t97 t97Var) {
        we1 we1Var = (we1) this.b;
        Handler handler = we1Var.f;
        ve1 ve1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = we1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (p97Var == ((ve1) arrayList.get(i)).b) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ve1Var = (ve1) arrayList.get(i2);
        }
        handler.postAtTime(new ue1(this, ve1Var, t97Var, p97Var), p97Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final int k0() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return so2.f(qd0Var.f0, 553648127, nn0Var.a(nn0Var.c));
    }

    @Override
    public final int l() {
        qd0 qd0Var = (qd0) this.b;
        nn0 nn0Var = qd0Var.e0;
        return yle.q1(qd0Var.f0, nn0Var.a(nn0Var.e));
    }

    @Override
    public final void m0(View view, boolean z) {
        if (z == ((ChatAttachAlertPhotoLayout) this.b).c0 && (view instanceof ei8)) {
            ei8 ei8Var = (ei8) view;
            ei8Var.y.h(ei8Var);
        }
    }

    @Override
    public final void n(boolean z) {
        ea1 ea1Var = (ea1) this.b;
        ea1Var.finishFragment();
        if (ea1.p0(ea1Var) != null && ea1.q0(ea1Var).getFragmentStack().size() >= 2) {
            e eVar = (e) ea1.s0(ea1Var).getFragmentStack().get(ea1.r0(ea1Var).getFragmentStack().size() - 2);
            if (eVar instanceof yv1) {
                ((yv1) eVar).q6(ea1Var.T, ea1Var.U + 86400, z);
                return;
            }
            return;
        }
        yv1 yv1Var = ea1Var.R;
        if (yv1Var != null) {
            yv1Var.q6(ea1Var.T, ea1Var.U + 86400, z);
        }
    }

    @Override
    public final void o(boolean z, float f) {
        byte b;
        ky kyVar = (ky) this.b;
        int round = Math.round(((kyVar.c - b) * f) + kyVar.b);
        if (round != apa.V0) {
            apa.V0 = round;
            SharedPreferences.Editor edit = mk7.g1().edit();
            edit.putInt("iv_font_size", apa.V0);
            edit.commit();
            kyVar.f.y0[0].getAdapter().H.clear();
            l lVar = kyVar.f;
            for (int i = 0; i < 2; i++) {
                lVar.y0[i].c.f();
                my myVar = lVar.y0[i].c;
                ArrayList arrayList = myVar.d;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TL_iv.PageBlock pageBlock = (TL_iv.PageBlock) arrayList.get(i2);
                    if (pageBlock != null) {
                        pageBlock.cachedWidth = 0;
                        pageBlock.cachedHeight = 0;
                    }
                }
                Utilities.e.a(myVar.P);
                Utilities.e.c(myVar.P, 100L);
            }
            kyVar.invalidate();
        }
    }

    @Override
    public final lh6 o0(nh6 nh6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        lh6 lh6Var;
        nj6 nj6Var;
        w88 w88Var = (w88) nh6Var;
        j83 j83Var = (j83) this.b;
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        ih6 ih6Var = new ih6(hh6Var);
        ne neVar = new ne(iOException, i, (byte) 7);
        synchronized (j83Var.u) {
            size = j83Var.B.size();
            yr4 listIterator = j83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) j83Var.A.get(((nj6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        fh6 fh6Var = new fh6(false, size, i2, 1, 0);
        j83Var.n.getClass();
        gh6 e2 = d8i.e(fh6Var, neVar);
        if (e2 != null && e2.a == 1) {
            Uri uri = w88Var.b.a;
            synchronized (j83Var.u) {
                yr4 listIterator2 = j83Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        nj6Var = (nj6) listIterator2.next();
                        if (uri.equals(nj6Var.a)) {
                            break;
                        }
                    } else {
                        nj6Var = null;
                        break;
                    }
                }
                if (nj6Var != null) {
                    j83Var.A.put(nj6Var.b, Long.valueOf(e2.b + j));
                }
            }
            if (nj6Var != null) {
                j83Var.I.postDelayed(j83Var.w, 0L);
                j83Var.r.t(ih6Var, w88Var.c, iOException, true);
                j83Var.n.getClass();
                return d57.y;
            }
        }
        j83Var.n.getClass();
        long g = d8i.g(neVar);
        if (g == -9223372036854775807L) {
            lh6Var = d57.H;
        } else {
            lh6Var = new lh6(0, g);
        }
        boolean a = lh6Var.a();
        j83Var.r.t(ih6Var, w88Var.c, iOException, !a);
        if (!a) {
            j83Var.n.getClass();
        }
        return lh6Var;
    }

    @Override
    public final boolean p() {
        return true;
    }

    public final int q(boolean z) {
        int i;
        int i2;
        String str;
        w22 w22Var = (w22) this.b;
        if (w22Var.o()) {
            i = w22Var.F3;
        } else {
            i = w22Var.E3;
        }
        if (i <= 0) {
            SharedPreferences f1 = mk7.f1();
            if (w22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = f1.getInt(str, nm.M(200.0f));
        }
        int i3 = i + w22Var.W.e;
        if (z) {
            i3 += nm.M(200.0f);
        }
        int i4 = w22Var.k0;
        if (i4 > 0) {
            ay3 j0 = w22Var.j0();
            if (j0 != null) {
                i2 = j0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(nm.M(100.0f), Math.min(i3, ((i4 - w22Var.W.c) - w22Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final void s(boolean z) {
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
        chatAttachAlertPhotoLayout.d0 = z ? (byte) 1 : (byte) 0;
        chatAttachAlertPhotoLayout.T.j1(true);
    }

    @Override
    public final void t(boolean z) {
        m4d m4dVar;
        ig2 ig2Var = (ig2) this.b;
        yv1 yv1Var = ig2Var.t1;
        ig2Var.F1 = !ig2Var.F1;
        if (ig2Var.E1 != null) {
            ig2Var.H1 = true;
            yv1Var.B7 = true;
            if (ig2Var.F0()) {
                m4dVar = null;
            } else {
                m4dVar = ig2Var.q1.g;
            }
            m4d m4dVar2 = m4dVar;
            y24 y24Var = ig2Var.E1.a;
            boolean z2 = y24Var.a;
            wv1 wv1Var = ig2Var.q1;
            if (z2) {
                wv1Var.s(null, m4dVar2, z, Boolean.valueOf(ig2Var.F1), false);
            } else {
                wv1Var.s(y24Var, m4dVar2, z, Boolean.valueOf(ig2Var.F1), false);
            }
            yv1Var.B7 = false;
        }
    }

    @Override
    public final void t0() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((yv1) this.b).startActivityForResult(createChooser, 1);
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final Task then(Object obj) {
        ila ilaVar = (ila) obj;
        c57 c57Var = (c57) this.b;
        if (ilaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        u03 u03Var = (u03) c57Var.c;
        p03 p03Var = u03.r;
        u03Var.h();
        u03Var.m.h((e23) u03Var.e.b, null);
        u03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final void u(String str) {
        ((yv1) ((ap0) this.b).c).Da(str, false);
    }

    @Override
    public final float u1() {
        return 0.0f;
    }

    @Override
    public final int v1() {
        return 0;
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        boolean z;
        b4g b4gVar2;
        int b;
        int c2;
        boolean z2;
        int color;
        int d2 = b4gVar.d();
        nq nqVar = (nq) this.b;
        Context context = nqVar.e;
        int d3 = b4gVar.d();
        ActionBarContextView actionBarContextView = nqVar.H;
        int i = 8;
        if (actionBarContextView != null && (actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nqVar.H.getLayoutParams();
            boolean z3 = true;
            if (nqVar.H.isShown()) {
                if (nqVar.p0 == null) {
                    nqVar.p0 = new Rect();
                    nqVar.q0 = new Rect();
                }
                Rect rect = nqVar.p0;
                Rect rect2 = nqVar.q0;
                rect.set(b4gVar.b(), b4gVar.d(), b4gVar.c(), b4gVar.a());
                ViewGroup viewGroup = nqVar.N;
                Method method = akf.a;
                if (method != null) {
                    try {
                        method.invoke(viewGroup, rect, rect2);
                    } catch (Exception e2) {
                        Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                    }
                }
                int i2 = rect.top;
                int i3 = rect.left;
                int i4 = rect.right;
                ViewGroup viewGroup2 = nqVar.N;
                WeakHashMap weakHashMap = cif.a;
                b4g a = vhf.a(viewGroup2);
                if (a == null) {
                    c2 = 0;
                    b = 0;
                } else {
                    b = a.b();
                    c2 = a.c();
                }
                if (marginLayoutParams.topMargin == i2 && marginLayoutParams.leftMargin == i3 && marginLayoutParams.rightMargin == i4) {
                    z2 = false;
                } else {
                    marginLayoutParams.topMargin = i2;
                    marginLayoutParams.leftMargin = i3;
                    marginLayoutParams.rightMargin = i4;
                    z2 = true;
                }
                if (i2 > 0 && nqVar.P == null) {
                    View view2 = new View(context);
                    nqVar.P = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = b;
                    layoutParams.rightMargin = c2;
                    nqVar.N.addView(nqVar.P, -1, layoutParams);
                } else {
                    View view3 = nqVar.P;
                    if (view3 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
                        int i5 = marginLayoutParams2.height;
                        int i6 = marginLayoutParams.topMargin;
                        if (i5 != i6 || marginLayoutParams2.leftMargin != b || marginLayoutParams2.rightMargin != c2) {
                            marginLayoutParams2.height = i6;
                            marginLayoutParams2.leftMargin = b;
                            marginLayoutParams2.rightMargin = c2;
                            nqVar.P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                }
                View view4 = nqVar.P;
                if (view4 == null) {
                    z3 = false;
                }
                if (z3 && view4.getVisibility() != 0) {
                    View view5 = nqVar.P;
                    if ((view5.getWindowSystemUiVisibility() & 8192) != 0) {
                        color = context.getColor(2131099654);
                    } else {
                        color = context.getColor(2131099653);
                    }
                    view5.setBackgroundColor(color);
                }
                if (!nqVar.U && z3) {
                    d3 = 0;
                }
                z = z3;
                z3 = z2;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                nqVar.H.setLayoutParams(marginLayoutParams);
            }
        } else {
            z = false;
        }
        View view6 = nqVar.P;
        if (view6 != null) {
            if (z) {
                i = 0;
            }
            view6.setVisibility(i);
        }
        if (d2 != d3) {
            b4gVar2 = b4gVar.f(b4gVar.b(), d3, b4gVar.c(), b4gVar.a());
        } else {
            b4gVar2 = b4gVar;
        }
        return cif.i(view, b4gVar2);
    }

    @Override
    public final void x(boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 11:
                fo0 fo0Var = ((t81) obj).X;
                if (fo0Var != null && fo0Var.f != z) {
                    fo0Var.a(z, true);
                    return;
                }
                return;
            default:
                Runnable runnable = ((zk1) obj).V0;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final void y() {
    }

    public void b(int i) {
    }

    public void d(int i) {
    }

    @Override
    public final void m(ArrayList arrayList) {
    }

    @Override
    public final void v(int i) {
    }

    @Override
    public final void f(boolean z, boolean z2) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    public kq6(pr5 pr5Var) {
        this.a = (byte) 8;
        ryh.h(pr5Var);
        this.b = pr5Var;
    }

    public kq6(Looper looper) {
        this.a = (byte) 0;
        Handler handler = new Handler(looper);
        Looper.getMainLooper();
        this.b = handler;
    }

    public kq6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
