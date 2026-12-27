package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class mgf implements id1, vk6, k03, vu8, w68, xca, n42, awb, if1, pf2, bl, a14, ai5, ul9, SuccessContinuation, nja, mn6 {
    public static mgf c;
    public static final z35 d = new z35((byte) 1);
    public static final mqh e = new mqh((byte) 1);
    public final byte a;
    public final Object b;

    public mgf(byte b) {
        wrh wrhVar;
        hh7 hh7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    wrhVar = (wrh) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    wrhVar = e;
                }
                trh trhVar = new trh(mqh.b, wrhVar);
                Charset charset = xqh.a;
                this.b = trhVar;
                return;
            case 7:
                this.b = new AtomicInteger(0);
                return;
            case 22:
                this.b = new HashMap();
                return;
            case 27:
                this.b = new tjb(xce.b);
                return;
            default:
                ce9 ce9Var = ce9.c;
                try {
                    hh7Var = (hh7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    hh7Var = d;
                }
                hh7[] hh7VarArr = {z35.b, hh7Var};
                ?? obj = new Object();
                obj.a = hh7VarArr;
                Charset charset2 = d46.a;
                this.b = obj;
                return;
        }
    }

    public static mgf X0(int i) {
        boolean z;
        Point point = an.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new mgf(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new mgf(i2, i3, new int[]{i3, i2});
        }
        boolean z2 = true;
        if (i == 1) {
            z = true;
        } else {
            z = false;
        }
        if (i2 >= i3) {
            z2 = false;
        }
        if (z == z2) {
            return new mgf(i2, i3, new int[0]);
        }
        return new mgf(i3, i2, new int[0]);
    }

    public static synchronized mgf e1(Context context) {
        mgf q1;
        synchronized (mgf.class) {
            q1 = q1(context.getApplicationContext());
        }
        return q1;
    }

    public static synchronized mgf q1(Context context) {
        mgf mgfVar;
        synchronized (mgf.class) {
            mgfVar = c;
            if (mgfVar == null) {
                mgfVar = new mgf(context);
                c = mgfVar;
            }
        }
        return mgfVar;
    }

    @Override
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override
    public final boolean C(String str, bd1 bd1Var) {
        return false;
    }

    @Override
    public final void D(int i, int i2, boolean z) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 17:
                ((yy1) obj).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
                return;
            default:
                ib2 ib2Var = (ib2) obj;
                ib2Var.W(z, i, i2, 0L, false);
                vj7 vj7Var = ib2Var.o0;
                if (vj7Var != null) {
                    vj7Var.g();
                    ib2Var.o0 = null;
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean F0() {
        return false;
    }

    @Override
    public final void G(pn6 pn6Var, long j, long j2) {
        int size;
        long j3;
        ye8 ye8Var = (ye8) pn6Var;
        fb3 fb3Var = (fb3) this.b;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        fb3Var.n.getClass();
        fb3Var.r.q(kn6Var, ye8Var.c);
        wa3 wa3Var = (wa3) ye8Var.f;
        wa3 wa3Var2 = fb3Var.J;
        if (wa3Var2 == null) {
            size = 0;
        } else {
            size = wa3Var2.l.size();
        }
        long j4 = wa3Var.b(0).b;
        int i = 0;
        while (i < size && fb3Var.J.b(i).b < j4) {
            i++;
        }
        if (wa3Var.d) {
            if (size - i > wa3Var.l.size()) {
                rmf.g("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = fb3Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && wa3Var.h * 1000 <= j5) {
                    rmf.g("DashMediaSource", "Loaded stale dynamic manifest: " + wa3Var.h + ", " + fb3Var.P);
                } else {
                    fb3Var.O = 0;
                }
            }
            int i2 = fb3Var.O;
            fb3Var.O = i2 + 1;
            if (i2 < fb3Var.n.e(ye8Var.c)) {
                fb3Var.I.postDelayed(fb3Var.w, Math.min((fb3Var.O - 1) * 1000, 5000));
                return;
            }
            fb3Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        fb3Var.J = wa3Var;
        fb3Var.K &= wa3Var.d;
        fb3Var.L = j - j2;
        fb3Var.M = j;
        fb3Var.Q += i;
        Uri uri = ye8Var.b.a;
        synchronized (fb3Var.u) {
            vv4 listIterator = fb3Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((yo6) listIterator.next()).a)) {
                    if (!wa3Var.m.isEmpty()) {
                        fb3Var.B = wa3Var.m;
                    } else {
                        fb3Var.B = t06.u(new yo6(o5g.a(ye8Var.d.c)));
                    }
                }
            }
        }
        wa3 wa3Var3 = fb3Var.J;
        if (wa3Var3.d && fb3Var.N == j3) {
            r53 r53Var = wa3Var3.i;
            if (r53Var != null) {
                String str = r53Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                fb3Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                fb3Var.w();
                                return;
                            }
                        }
                        fb3Var.A(r53Var, new Object());
                        return;
                    }
                    fb3Var.A(r53Var, new Object());
                    return;
                }
                try {
                    fb3Var.N = ghe.a0(r53Var.c) - fb3Var.M;
                    fb3Var.z(true);
                    return;
                } catch (we8 e2) {
                    fb3Var.y(e2);
                    return;
                }
            }
            fb3Var.w();
            return;
        }
        fb3Var.z(true);
    }

    @Override
    public final void G0(int i, int i2) {
        ((to9) this.b).q(i, i2);
    }

    public final int H0(boolean z) {
        int i;
        int i2;
        String str;
        t42 t42Var = (t42) this.b;
        if (t42Var.o()) {
            i = t42Var.F3;
        } else {
            i = t42Var.E3;
        }
        if (i <= 0) {
            SharedPreferences f1 = kq7.f1();
            if (t42Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = f1.getInt(str, an.M(200.0f));
        }
        int i3 = i + t42Var.W.e;
        if (z) {
            i3 += an.M(200.0f);
        }
        int i4 = t42Var.k0;
        if (i4 > 0) {
            b14 j0 = t42Var.j0();
            if (j0 != null) {
                i2 = j0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(an.M(100.0f), Math.min(i3, ((i4 - t42Var.W.c) - t42Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean K0() {
        return false;
    }

    @Override
    public final yu8 K1() {
        return null;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final boolean M1(long j) {
        return false;
    }

    @Override
    public final nn6 N0(pn6 pn6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        nn6 nn6Var;
        yo6 yo6Var;
        ye8 ye8Var = (ye8) pn6Var;
        fb3 fb3Var = (fb3) this.b;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        jlb jlbVar = ye8Var.d;
        jn6Var.d = jlbVar.c;
        jn6Var.e = jlbVar.d;
        jn6Var.f = j2;
        jn6Var.g = jlbVar.b;
        kn6 kn6Var = new kn6(jn6Var);
        re reVar = new re(iOException, i, (byte) 6);
        synchronized (fb3Var.u) {
            size = fb3Var.B.size();
            vv4 listIterator = fb3Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) fb3Var.A.get(((yo6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        hn6 hn6Var = new hn6(false, size, i2, 1, 0);
        fb3Var.n.getClass();
        in6 d2 = yhg.d(hn6Var, reVar);
        if (d2 != null && d2.a == 1) {
            Uri uri = ye8Var.b.a;
            synchronized (fb3Var.u) {
                vv4 listIterator2 = fb3Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        yo6Var = (yo6) listIterator2.next();
                        if (uri.equals(yo6Var.a)) {
                            break;
                        }
                    } else {
                        yo6Var = null;
                        break;
                    }
                }
                if (yo6Var != null) {
                    fb3Var.A.put(yo6Var.b, Long.valueOf(d2.b + j));
                }
            }
            if (yo6Var != null) {
                fb3Var.I.postDelayed(fb3Var.w, 0L);
                fb3Var.r.t(kn6Var, ye8Var.c, iOException, true);
                fb3Var.n.getClass();
                return ta7.y;
            }
        }
        fb3Var.n.getClass();
        long f = yhg.f(reVar);
        if (f == -9223372036854775807L) {
            nn6Var = ta7.H;
        } else {
            nn6Var = new nn6(0, f);
        }
        boolean a = nn6Var.a();
        fb3Var.r.t(kn6Var, ye8Var.c, iOException, !a);
        if (!a) {
            fb3Var.n.getClass();
        }
        return nn6Var;
    }

    @Override
    public final int O() {
        return 0;
    }

    @Override
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean S() {
        return false;
    }

    @Override
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override
    public final by1 T() {
        return null;
    }

    @Override
    public final void V0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        tl0 tl0Var = (tl0) this.b;
        if (charSequence != null) {
            if (tl0Var.S()) {
                tl0Var.X(charSequence);
            }
            em0 em0Var = tl0Var.p0;
            lx7 lx7Var = em0Var.q;
            if (lx7Var == null) {
                lx7Var = new lx7();
                em0Var.q = lx7Var;
            }
            em0.f(lx7Var, null);
        }
    }

    @Override
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final String Y() {
        return null;
    }

    public final void Y0() {
        ((d01) this.b).q0 = false;
    }

    @Override
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override
    public final boolean a0() {
        return false;
    }

    public final void a1(eo1 eo1Var) {
        ((d01) this.b).J0 = eo1Var;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    @Override
    public final int c(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    @Override
    public final void c0(long j, int i, pm8 pm8Var) {
        ib1 ib1Var = (ib1) this.b;
        if (ib1Var.b == null) {
            pm8Var.run();
        }
        ib1Var.b.post(pm8Var);
    }

    public final void c1() {
        ((d01) this.b).show();
    }

    @Override
    public final void d(int i, boolean z) {
        fr0 fr0Var = ((zq0) this.b).d;
        fr0Var.h0 = i;
        fr0Var.R0(true);
    }

    @Override
    public final boolean d0() {
        return false;
    }

    public final void d1(defpackage.rjb r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgf.d1(rjb):void");
    }

    @Override
    public final void e(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).i0.k(canvas, f, f2, f3, f4, z);
    }

    public final rjb h() {
        Object objectVolatile = cz.a.getObjectVolatile((tjb) this.b, tjb.e);
        if (objectVolatile == wnf.a) {
            objectVolatile = null;
        }
        return (rjb) objectVolatile;
    }

    @Override
    public final void h0(int i, int i2) {
        ((to9) this.b).p(i, i2);
    }

    @Override
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override
    public final boolean i() {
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

    @Override
    public final void j() {
        a.t();
        boolean z = a41.a;
        a.q();
        g31.u(((ri1) this.b).n.getParentActivity(), a41.g);
    }

    @Override
    public final void j0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).T.drawChild(canvas, view, j);
    }

    @Override
    public final boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override
    public final void k(vh7 vh7Var) {
        m mVar = ((o) this.b).y0[0];
        if (mVar != null) {
            mVar.b.P0(true);
        }
    }

    @Override
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(wf2 wf2Var, int i) {
        return false;
    }

    @Override
    public final int l() {
        return ((ChatAttachAlertPhotoLayout) this.b).d.i4;
    }

    @Override
    public final rpd l2() {
        return null;
    }

    @Override
    public final boolean m(long j, int i, int i2, int i3, bwb bwbVar) {
        ib1 ib1Var = (ib1) this.b;
        if (ib1Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= ib1Var.b.getChildCount()) {
                    break;
                }
                View childAt = ib1Var.b.getChildAt(i4);
                if (childAt instanceof fb1) {
                    fb1 fb1Var = (fb1) childAt;
                    if (fb1Var.n != null) {
                        for (int i5 = 0; i5 < fb1Var.n.size(); i5++) {
                            ArrayList arrayList = ((gb1) fb1Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = fb1Var.n.keyAt(i5);
                                ib1Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) fb1Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    bwbVar.c = imageReceiver;
                                    tg0 tg0Var = ib1Var.m0;
                                    if (tg0Var == null) {
                                        tg0Var = new tg0(this, (byte) 27);
                                        ib1Var.m0 = tg0Var;
                                    }
                                    bwbVar.e = tg0Var;
                                    bwbVar.a = fb1Var;
                                    bwbVar.g = ib1Var.fragmentView;
                                    bwbVar.h = an.M(36.0f);
                                    bwbVar.i = ib1Var.fragmentView.getBottom();
                                    bwbVar.b = null;
                                    return true;
                                }
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                }
                i4++;
            }
        }
        return false;
    }

    public final synchronized void n1() {
        job jobVar = (job) this.b;
        ReentrantLock reentrantLock = jobVar.a;
        reentrantLock.lock();
        jobVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final void o(View view, jm9 jm9Var, boolean z, boolean z2) {
        ai2 ai2Var = (ai2) this.b;
        ai2Var.a.Hb(null, ai2Var.e, ai2Var.b, view, 0.0f, 0.0f, jm9Var, false, z, z2, false);
        an.h3(new xc2(this, (byte) 4));
    }

    @Override
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void o1(int i, int i2) {
        ((to9) this.b).n(i, i2, null);
    }

    @Override
    public final void p(pn6 pn6Var, long j, long j2, boolean z) {
        ((fb3) this.b).x((ye8) pn6Var, j, j2);
    }

    @Override
    public final boolean p1(int i, View view) {
        return false;
    }

    @Override
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void s(o1 o1Var) {
        e38.f(a71.n0((a71) this.b)).d(o1Var);
    }

    @Override
    public final void t(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        j04 j04Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) j04Var.b;
        String str2 = LaunchActivity.I1;
        df dfVar = new df(3, null, launchActivity);
        dfVar.m0 = false;
        dfVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        ?? tLMethod = new TLMethod();
        tLMethod.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(tLMethod, new l34(dfVar, (x8) j04Var.c, (byte) 14));
    }

    @Override
    public final Task then(Object obj) {
        xta xtaVar = (xta) obj;
        sl2 sl2Var = (sl2) this.b;
        if (xtaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        n33 n33Var = (n33) sl2Var.c;
        i33 i33Var = n33.r;
        n33Var.h();
        n33Var.m.h((y43) n33Var.e.b, null);
        n33Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final int v0() {
        return 0;
    }

    @Override
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override
    public final void w0(pn6 pn6Var, long j, long j2, int i) {
        ye8 ye8Var = (ye8) pn6Var;
        fb3 fb3Var = (fb3) this.b;
        jn6 jn6Var = new jn6(ye8Var.a, ye8Var.b, j);
        if (i != 0) {
            jlb jlbVar = ye8Var.d;
            jn6Var.d = jlbVar.c;
            jn6Var.e = jlbVar.d;
            jn6Var.f = j2;
            jn6Var.g = jlbVar.b;
        }
        fb3Var.r.v(new kn6(jn6Var), ye8Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final int x() {
        return an.M(16.0f);
    }

    @Override
    public final boolean x1() {
        return false;
    }

    @Override
    public final void y(int i, int i2) {
        ((to9) this.b).j(i, i2);
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final TextureView z() {
        return null;
    }

    @Override
    public final void A1() {
    }

    @Override
    public final void N() {
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void f() {
    }

    @Override
    public final void k2() {
    }

    @Override
    public final void m0() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void q0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void x0() {
    }

    @Override
    public final void B(wf2 wf2Var) {
    }

    @Override
    public final void C0(xv7 xv7Var) {
    }

    @Override
    public final void D0(wf2 wf2Var) {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void F(wf2 wf2Var) {
    }

    @Override
    public final void H1(wf2 wf2Var) {
    }

    @Override
    public final void J1(wf2 wf2Var) {
    }

    @Override
    public final void L0(wf2 wf2Var) {
    }

    @Override
    public final void M(vh7 vh7Var) {
    }

    @Override
    public final void P(wf2 wf2Var) {
    }

    @Override
    public final void P1(wf2 wf2Var) {
    }

    @Override
    public final void Q0(wf2 wf2Var) {
    }

    @Override
    public final void R(wf2 wf2Var) {
    }

    @Override
    public final void T0(wf2 wf2Var) {
    }

    @Override
    public final void U(vh7 vh7Var) {
    }

    @Override
    public final void W0(wf2 wf2Var) {
    }

    @Override
    public final void Z(int i) {
    }

    @Override
    public final void Z0(wf2 wf2Var) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void e0(vh7 vh7Var) {
    }

    @Override
    public final void e2(wf2 wf2Var) {
    }

    @Override
    public final void f0(String str) {
    }

    @Override
    public final void g(boolean z) {
    }

    @Override
    public final void g1(wf2 wf2Var) {
    }

    @Override
    public final void i0(wf2 wf2Var) {
    }

    @Override
    public final void m1(sh7 sh7Var) {
    }

    @Override
    public final void m2(wf2 wf2Var) {
    }

    @Override
    public final void n(wf2 wf2Var) {
    }

    @Override
    public final void w1(wf2 wf2Var) {
    }

    @Override
    public final void z0(Object obj) {
    }

    @Override
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void L1(String str, String str2) {
    }

    @Override
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override
    public final void r1(wf2 wf2Var, int i) {
    }

    @Override
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void c2(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void f1(wf2 wf2Var, float f, float f2) {
    }

    @Override
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(wf2 wf2Var, float f, float f2) {
    }

    public mgf(Context context) {
        String e2;
        this.a = (byte) 0;
        job a = job.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(job.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public mgf(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        z36[] z36VarArr = new z36[(iArr.length / 2) + 1];
        this.b = z36VarArr;
        z36 z36Var = new z36(i, i2);
        int i3 = 0;
        z36VarArr[0] = z36Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((z36[]) this.b)[i4] = new z36(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public mgf(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mgf(Context context, krd krdVar) {
        this.a = (byte) 12;
        d01 d01Var = new d01(1, krdVar, context, false);
        this.b = d01Var;
        d01Var.D();
    }

    @Override
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void X(wf2 wf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void p0(wf2 wf2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void H(wf2 wf2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void s0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }

    @Override
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
