package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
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
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class mhd implements qb1, jc6, wx2, uk8, qx7, dsa, xj7, x67, d2a, qu1, ke8, sj1, vj, hb9, SuccessContinuation, p8a, bf6 {
    public static mhd b;
    public static final ey4 c = new ey4((byte) 1);
    public static final vrf d = new vrf((byte) 1);
    public final Object a;

    public mhd(byte b2) {
        ftf ftfVar;
        w87 w87Var;
        switch (b2) {
            case 2:
                try {
                    ftfVar = (ftf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    ftfVar = d;
                }
                ctf ctfVar = new ctf(vrf.b, ftfVar);
                Charset charset = gsf.a;
                this.a = ctfVar;
                return;
            case 7:
                this.a = new AtomicInteger(0);
                return;
            case 9:
                this.a = new CopyOnWriteArrayList();
                return;
            case 12:
                this.a = new LongSparseArray();
                return;
            case 24:
                this.a = new HashMap();
                return;
            case 29:
                this.a = new z7b(kgc.b);
                return;
            default:
                o39 o39Var = o39.c;
                try {
                    w87Var = (w87) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    w87Var = c;
                }
                w87[] w87VarArr = {ey4.b, w87Var};
                ?? obj = new Object();
                obj.a = w87VarArr;
                Charset charset2 = yv5.a;
                this.a = obj;
                return;
        }
    }

    public static synchronized mhd M(Context context) {
        mhd O;
        synchronized (mhd.class) {
            O = O(context.getApplicationContext());
        }
        return O;
    }

    public static synchronized mhd O(Context context) {
        mhd mhdVar;
        synchronized (mhd.class) {
            mhdVar = b;
            if (mhdVar == null) {
                mhdVar = new mhd(context);
                b = mhdVar;
            }
        }
        return mhdVar;
    }

    @Override
    public final void A(RectF rectF) {
        ((vvc) this.a).l(rectF);
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        o92 o92Var = (o92) this.a;
        o92Var.W(z, i, i2, 0L, false);
        kb7 kb7Var = o92Var.l0;
        if (kb7Var != null) {
            kb7Var.g();
            o92Var.l0 = null;
        }
    }

    @Override
    public final void C(String str) {
        w8 w8Var = (w8) this.a;
        w8Var.finishFragment(false);
        c64 c64Var = w8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) c64Var.b;
        String str2 = LaunchActivity.C1;
        wd wdVar = new wd(3, null, launchActivity);
        wdVar.j0 = false;
        wdVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new vy3(wdVar, (w8) c64Var.c, (byte) 13));
    }

    @Override
    public final void D(int i, int i2) {
        ((ie9) this.a).n(i, i2, null);
    }

    @Override
    public final boolean E() {
        return false;
    }

    @Override
    public final void F() {
        try {
            Intent intent = new Intent();
            intent.setType("video/*");
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.putExtra("android.intent.extra.sizeLimit", 2097152000L);
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setType("image/*");
            Intent createChooser = Intent.createChooser(intent2, null);
            createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent});
            ((gw1) this.a).startActivityForResult(createChooser, 1);
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final x7b G() {
        Object objectVolatile = wx.a.getObjectVolatile((z7b) this.a, z7b.e);
        if (objectVolatile == xod.a) {
            objectVolatile = null;
        }
        return (x7b) objectVolatile;
    }

    @Override
    public final View H() {
        return (vvc) this.a;
    }

    public final void I(long j, long j2, long j3, Object obj) {
        LongSparseArray longSparseArray = (LongSparseArray) this.a;
        LongSparseArray longSparseArray2 = (LongSparseArray) longSparseArray.get(j);
        if (longSparseArray2 == null) {
            longSparseArray2 = new LongSparseArray();
            longSparseArray.put(j, longSparseArray2);
        }
        LongSparseArray longSparseArray3 = (LongSparseArray) longSparseArray2.get(j2);
        if (longSparseArray3 == null) {
            longSparseArray3 = new LongSparseArray();
            longSparseArray2.put(j2, longSparseArray3);
        }
        longSparseArray3.get(j3);
        longSparseArray3.put(j3, obj);
    }

    public final Object J(long j, long j2, long j3) {
        LongSparseArray longSparseArray;
        LongSparseArray longSparseArray2 = (LongSparseArray) ((LongSparseArray) this.a).get(j);
        if (longSparseArray2 == null || (longSparseArray = (LongSparseArray) longSparseArray2.get(j2)) == null) {
            return null;
        }
        Object obj = longSparseArray.get(j3);
        longSparseArray.remove(j3);
        return obj;
    }

    public final void K(defpackage.x7b r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mhd.K(x7b):void");
    }

    @Override
    public final void K0(ef6 ef6Var, long j, long j2, int i) {
        w48 w48Var = (w48) ef6Var;
        m83 m83Var = (m83) this.a;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        if (i != 0) {
            q9b q9bVar = w48Var.d;
            ye6Var.d = q9bVar.c;
            ye6Var.e = q9bVar.d;
            ye6Var.f = j2;
            ye6Var.g = q9bVar.b;
        }
        m83Var.r.v(new ze6(ye6Var), w48Var.c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i);
    }

    @Override
    public final boolean L(String str, jb1 jb1Var) {
        return false;
    }

    public final synchronized void N() {
        qcb qcbVar = (qcb) this.a;
        ReentrantLock reentrantLock = qcbVar.a;
        reentrantLock.lock();
        qcbVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final boolean U(int i, View view) {
        return false;
    }

    @Override
    public final void W(Object obj) {
        fk0 fk0Var = (fk0) this.a;
        if (((Boolean) obj).booleanValue()) {
            if (fk0Var.S()) {
                fk0Var.X(fk0Var.q(2131689614));
            }
            qk0 qk0Var = fk0Var.m0;
            if (!qk0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = qk0Var.b;
                if (executor == null) {
                    executor = new dk0((byte) 1);
                }
                executor.execute(new wj0(fk0Var, (byte) 0));
            }
            qk0 qk0Var2 = fk0Var.m0;
            jo7 jo7Var = qk0Var2.s;
            if (jo7Var == null) {
                jo7Var = new jo7();
                qk0Var2.s = jo7Var;
            }
            qk0.f(jo7Var, Boolean.FALSE);
        }
    }

    @Override
    public final void b(k97 k97Var) {
        m mVar = ((o) this.a).v0[0];
        if (mVar != null) {
            mVar.b.N0(true);
        }
    }

    @Override
    public final cf6 b2(ef6 ef6Var, long j, long j2, IOException iOException, int i) {
        int size;
        int i2;
        cf6 cf6Var;
        ng6 ng6Var;
        w48 w48Var = (w48) ef6Var;
        m83 m83Var = (m83) this.a;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        rd rdVar = new rd(iOException, i, (byte) 8);
        synchronized (m83Var.u) {
            size = m83Var.B.size();
            ws5 listIterator = m83Var.B.listIterator(0);
            i2 = 0;
            while (listIterator.hasNext()) {
                Long l = (Long) m83Var.A.get(((ng6) listIterator.next()).b);
                if (l != null && l.longValue() > j) {
                    i2++;
                }
            }
        }
        we6 we6Var = new we6(false, size, i2, 1, 0);
        m83Var.n.getClass();
        xe6 t3 = lff.t3(we6Var, rdVar);
        if (t3 != null && t3.a == 1) {
            Uri uri = w48Var.b.a;
            synchronized (m83Var.u) {
                ws5 listIterator2 = m83Var.B.listIterator(0);
                while (true) {
                    if (listIterator2.hasNext()) {
                        ng6Var = (ng6) listIterator2.next();
                        if (uri.equals(ng6Var.a)) {
                            break;
                        }
                    } else {
                        ng6Var = null;
                        break;
                    }
                }
                if (ng6Var != null) {
                    m83Var.A.put(ng6Var.b, Long.valueOf(t3.b + j));
                }
            }
            if (ng6Var != null) {
                m83Var.I.postDelayed(m83Var.w, 0L);
                m83Var.r.t(ze6Var, w48Var.c, iOException, true);
                m83Var.n.getClass();
                return f27.y;
            }
        }
        m83Var.n.getClass();
        long v3 = lff.v3(rdVar);
        if (v3 == -9223372036854775807L) {
            cf6Var = f27.E;
        } else {
            cf6Var = new cf6(0, v3);
        }
        boolean a = cf6Var.a();
        m83Var.r.t(ze6Var, w48Var.c, iOException, !a);
        if (!a) {
            m83Var.n.getClass();
        }
        return cf6Var;
    }

    @Override
    public final void c(int i, boolean z) {
        ai1 ai1Var = ((yh1) this.a).f;
        ai1Var.E = i;
        ai1Var.d(true);
    }

    @Override
    public final String c0() {
        return null;
    }

    @Override
    public final void e(u67 u67Var, y67 y67Var) {
        ((le1) this.a).f.removeCallbacksAndMessages(u67Var);
    }

    @Override
    public final void e0(ef6 ef6Var, long j, long j2) {
        int size;
        long j3;
        w48 w48Var = (w48) ef6Var;
        m83 m83Var = (m83) this.a;
        ye6 ye6Var = new ye6(w48Var.a, w48Var.b, j);
        q9b q9bVar = w48Var.d;
        ye6Var.d = q9bVar.c;
        ye6Var.e = q9bVar.d;
        ye6Var.f = j2;
        ye6Var.g = q9bVar.b;
        ze6 ze6Var = new ze6(ye6Var);
        m83Var.n.getClass();
        m83Var.r.p(ze6Var, w48Var.c);
        d83 d83Var = (d83) w48Var.f;
        d83 d83Var2 = m83Var.J;
        if (d83Var2 == null) {
            size = 0;
        } else {
            size = d83Var2.l.size();
        }
        long j4 = d83Var.b(0).b;
        int i = 0;
        while (i < size && m83Var.J.b(i).b < j4) {
            i++;
        }
        if (d83Var.d) {
            if (size - i > d83Var.l.size()) {
                vnd.f("DashMediaSource", "Loaded out of sync manifest");
            } else {
                long j5 = m83Var.P;
                j3 = -9223372036854775807L;
                if (j5 != -9223372036854775807L && d83Var.h * 1000 <= j5) {
                    vnd.f("DashMediaSource", "Loaded stale dynamic manifest: " + d83Var.h + ", " + m83Var.P);
                } else {
                    m83Var.O = 0;
                }
            }
            int i2 = m83Var.O;
            m83Var.O = i2 + 1;
            if (i2 < m83Var.n.u3(w48Var.c)) {
                m83Var.I.postDelayed(m83Var.w, Math.min((m83Var.O - 1) * 1000, 5000));
                return;
            }
            m83Var.H = new IOException();
            return;
        }
        j3 = -9223372036854775807L;
        m83Var.J = d83Var;
        m83Var.K &= d83Var.d;
        m83Var.L = j - j2;
        m83Var.M = j;
        m83Var.Q += i;
        Uri uri = w48Var.b.a;
        synchronized (m83Var.u) {
            ws5 listIterator = m83Var.B.listIterator(0);
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (uri.equals(((ng6) listIterator.next()).a)) {
                    if (!d83Var.m.isEmpty()) {
                        m83Var.B = d83Var.m;
                    } else {
                        m83Var.B = ys5.u(new ng6(u4e.a(w48Var.d.c)));
                    }
                }
            }
        }
        d83 d83Var3 = m83Var.J;
        if (d83Var3.d && m83Var.N == j3) {
            j5 j5Var = d83Var3.i;
            if (j5Var != null) {
                String str = j5Var.b;
                if (!Objects.equals(str, "urn:mpeg:dash:utc:direct:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:direct:2012")) {
                    if (!Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-iso:2012")) {
                        if (!Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:http-xsdate:2012")) {
                            if (!Objects.equals(str, "urn:mpeg:dash:utc:ntp:2014") && !Objects.equals(str, "urn:mpeg:dash:utc:ntp:2012")) {
                                m83Var.y(new IOException("Unsupported UTC timing scheme"));
                                return;
                            } else {
                                m83Var.w();
                                return;
                            }
                        }
                        m83Var.A(j5Var, new grf((byte) 16));
                        return;
                    }
                    m83Var.A(j5Var, new Object());
                    return;
                }
                try {
                    m83Var.N = dkc.W(j5Var.c) - m83Var.M;
                    m83Var.z(true);
                    return;
                } catch (u48 e) {
                    m83Var.y(e);
                    return;
                }
            }
            m83Var.w();
            return;
        }
        m83Var.z(true);
    }

    @Override
    public final void f(int i, int i2) {
        ((ie9) this.a).j(i, i2);
    }

    @Override
    public final void i(boolean z) {
        p91 p91Var = (p91) this.a;
        p91Var.finishFragment();
        if (p91.h0(p91Var) != null && p91.i0(p91Var).getFragmentStack().size() >= 2) {
            e eVar = (e) p91.k0(p91Var).getFragmentStack().get(p91.j0(p91Var).getFragmentStack().size() - 2);
            if (eVar instanceof gw1) {
                ((gw1) eVar).k6(p91Var.Q, p91Var.R + 86400, z);
                return;
            }
            return;
        }
        gw1 gw1Var = p91Var.O;
        if (gw1Var != null) {
            gw1Var.k6(p91Var.Q, p91Var.R + 86400, z);
        }
    }

    @Override
    public final void j(String str) {
        ((gw1) ((eo0) this.a).c).sa(str, false);
    }

    @Override
    public final TextureView k() {
        return null;
    }

    @Override
    public final void l(int i, int i2) {
        ((ie9) this.a).p(i, i2);
    }

    @Override
    public final float l0() {
        return f10.d(9.66f, hh0.h(((d81) this.a).Q), 0);
    }

    @Override
    public final void n(u67 u67Var, y67 y67Var) {
        le1 le1Var = (le1) this.a;
        Handler handler = le1Var.f;
        ke1 ke1Var = null;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = le1Var.n;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                if (u67Var == ((ke1) arrayList.get(i)).b) {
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
            ke1Var = (ke1) arrayList.get(i2);
        }
        handler.postAtTime(new je1(this, ke1Var, y67Var, u67Var), u67Var, SystemClock.uptimeMillis() + 200);
    }

    @Override
    public final void p(View view, wb9 wb9Var, boolean z, boolean z2) {
        rf2 rf2Var = (rf2) this.a;
        rf2Var.a.wb(null, rf2Var.e, rf2Var.b, view, 0.0f, 0.0f, wb9Var, false, z, z2, false);
        ul.e3(new ge2(this, (byte) 2));
    }

    @Override
    public final int p0() {
        return ((d81) this.a).R;
    }

    public final void q(mk0 mk0Var, lk0 lk0Var) {
        Object obj = this.a;
        qt4 qt4Var = (qt4) obj;
        if (qt4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (qt4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            qt4 qt4Var2 = (qt4) obj;
            fk0 fk0Var = (fk0) qt4Var2.D("androidx.biometric.BiometricFragment");
            if (fk0Var == null) {
                fk0Var = new fk0();
                ne0 ne0Var = new ne0(qt4Var2);
                ne0Var.f(0, fk0Var, "androidx.biometric.BiometricFragment");
                ne0Var.e(true, true);
                qt4Var2.A(true);
                qt4Var2.E();
            }
            ns4 k = fk0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            fk0Var.m0.d = mk0Var;
            int a = x0e.a(mk0Var, lk0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && lk0Var == null) {
                fk0Var.m0.e = noe.a();
            } else {
                fk0Var.m0.e = lk0Var;
            }
            boolean R = fk0Var.R();
            qk0 qk0Var = fk0Var.m0;
            if (R) {
                qk0Var.i = fk0Var.q(2131689577);
            } else {
                qk0Var.i = null;
            }
            if (fk0Var.R() && new jk0(new ik0(k, (byte) 0)).a(255) != 0) {
                fk0Var.m0.l = true;
                fk0Var.T();
            } else if (fk0Var.m0.n) {
                fk0Var.l0.postDelayed(new ek0(fk0Var), 600L);
            } else {
                fk0Var.Y();
            }
        }
    }

    @Override
    public final boolean r() {
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void t(int i, int i2) {
        ((ie9) this.a).q(i, i2);
    }

    @Override
    public final Task then(Object obj) {
        mia miaVar = (mia) obj;
        fj2 fj2Var = (fj2) this.a;
        if (miaVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return Tasks.forResult(null);
        }
        z03 z03Var = (z03) fj2Var.c;
        u03 u03Var = z03.r;
        z03Var.h();
        z03Var.m.h((j23) z03Var.e.b, null);
        z03Var.q.trySetResult(null);
        return Tasks.forResult(null);
    }

    @Override
    public final void u(boolean z) {
        ((vvc) this.a).setEditPillHidden(z);
    }

    @Override
    public final void w(ef6 ef6Var, long j, long j2, boolean z) {
        ((m83) this.a).x((w48) ef6Var, j, j2);
    }

    public final LongSparseArray x(long j, long j2) {
        LongSparseArray longSparseArray = (LongSparseArray) ((LongSparseArray) this.a).get(j);
        if (longSparseArray == null) {
            return null;
        }
        return (LongSparseArray) longSparseArray.get(j2);
    }

    @Override
    public final void y(boolean z) {
        in0 in0Var = ((d81) this.a).U;
        if (in0Var != null && in0Var.f != z) {
            in0Var.a(z, true);
        }
    }

    @Override
    public final void d() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void z() {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void h(ArrayList arrayList) {
    }

    @Override
    public final void m(k97 k97Var) {
    }

    @Override
    public final void o(int i) {
    }

    @Override
    public final void w0(ym7 ym7Var) {
    }

    @Override
    public final void g(boolean z, boolean z2) {
    }

    public mhd(Context context) {
        String e;
        qcb a = qcb.a(context);
        this.a = a;
        a.b();
        String e2 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e2) || (e = a.e(qcb.f("googleSignInOptions", e2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e);
        } catch (JSONException unused) {
        }
    }

    public mhd(Object obj) {
        this.a = obj;
    }

    public mhd(LaunchActivity launchActivity, Executor executor, q1e q1eVar) {
        if (launchActivity == null) {
            eg6.i("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            qt4 t = launchActivity.t();
            qk0 qk0Var = (qk0) new sg9(launchActivity).i(qk0.class);
            this.a = t;
            qk0Var.b = executor;
            qk0Var.c = q1eVar;
        } else {
            eg6.i("Executor must not be null.");
            throw null;
        }
    }

    @Override
    public final void v(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
    }
}
