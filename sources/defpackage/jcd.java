package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class jcd implements mb1, t96, ax2, lg8, ht7, tx9, m22, hfb, ld1, vc2, hk, w37, v94, jy9, h53, qc6, d0a {
    public static jcd c;
    public static final yv4 d = new yv4((byte) 1);
    public static final smf e = new smf((byte) 1);
    public final byte a;
    public final Object b;

    public jcd(byte b) {
        cof cofVar;
        e67 e67Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    cofVar = (cof) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    cofVar = e;
                }
                znf znfVar = new znf(smf.b, cofVar);
                Charset charset = dnf.a;
                this.b = znfVar;
                return;
            case 7:
                this.b = new AtomicInteger(0);
                return;
            case 9:
                this.b = new CopyOnWriteArrayList();
                return;
            case 25:
                this.b = new e29(dw4.l, (byte) 3);
                return;
            default:
                dz8 dz8Var = dz8.c;
                try {
                    e67Var = (e67) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    e67Var = d;
                }
                e67[] e67VarArr = {yv4.b, e67Var};
                ?? obj = new Object();
                obj.a = e67VarArr;
                Charset charset2 = kt5.a;
                this.b = obj;
                return;
        }
    }

    public static synchronized jcd D1(Context context) {
        jcd jcdVar;
        synchronized (jcd.class) {
            jcdVar = c;
            if (jcdVar == null) {
                jcdVar = new jcd(context);
                c = jcdVar;
            }
        }
        return jcdVar;
    }

    public static synchronized jcd x1(Context context) {
        jcd D1;
        synchronized (jcd.class) {
            D1 = D1(context.getApplicationContext());
        }
        return D1;
    }

    @Override
    public final boolean A1(hn hnVar) {
        return false;
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
        ((w92) this.b).j0(f);
    }

    public final synchronized void B1() {
        x7b x7bVar = (x7b) this.b;
        ReentrantLock reentrantLock = x7bVar.a;
        reentrantLock.lock();
        x7bVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final boolean C(String str, fb1 fb1Var) {
        return false;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final void D(long j, int i, g88 g88Var) {
        m91 m91Var = (m91) this.b;
        if (m91Var.b == null) {
            g88Var.run();
        }
        m91Var.b.post(g88Var);
    }

    @Override
    public final zj6 D0() {
        return null;
    }

    @Override
    public final boolean E(bd2 bd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(bd2 bd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void I(int i, int i2) {
        ((aa9) this.b).p(i, i2);
    }

    @Override
    public final boolean J() {
        return false;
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
        return false;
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
    public final boolean O0() {
        return false;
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
    public final TextureView R() {
        return null;
    }

    @Override
    public final void R0(int i, int i2) {
        ((aa9) this.b).n(i, i2, null);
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
    public final void V(xg3 xg3Var) {
        ((bl3) this.b).c5(xg3Var);
    }

    @Override
    public final boolean V0(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean V1(bd2 bd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void W0(int i, int i2, CharSequence charSequence, boolean z) {
        o22 o22Var = (o22) this.b;
        if (o22Var.V0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o22Var.V0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                uw3.l(spannableStringBuilder, o22Var.V0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            o22Var.V0().setText(spannableStringBuilder);
            o22Var.V0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final boolean W1(bd2 bd2Var) {
        return false;
    }

    @Override
    public final void X(float f, int i) {
        w92 w92Var = (w92) this.b;
        w92Var.c.setLayerType(0, null);
        if (f == 0.0f && !w92Var.P) {
            w92Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                w92Var.F.setFocusableInTouchMode(false);
            }
        }
        op7.e().k(op7.k1, 512);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final void a(float f) {
        switch (this.a) {
            case 12:
                return;
            default:
                kh3 kh3Var = (kh3) this.b;
                jh3[] jh3VarArr = kh3Var.f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i != 0 || jh3VarArr[1].getVisibility() == 0) {
                    if (kh3Var.r) {
                        jh3 jh3Var = jh3VarArr[0];
                        jh3Var.setTranslationX((-f) * jh3Var.getMeasuredWidth());
                        jh3VarArr[1].setTranslationX(jh3VarArr[0].getMeasuredWidth() - (f * jh3VarArr[0].getMeasuredWidth()));
                    } else {
                        jh3 jh3Var2 = jh3VarArr[0];
                        jh3Var2.setTranslationX(jh3Var2.getMeasuredWidth() * f);
                        jh3VarArr[1].setTranslationX((f * jh3VarArr[0].getMeasuredWidth()) - jh3VarArr[0].getMeasuredWidth());
                    }
                    if (i == 0) {
                        jh3 jh3Var3 = jh3VarArr[0];
                        jh3VarArr[0] = jh3VarArr[1];
                        jh3VarArr[1] = jh3Var3;
                        jh3Var3.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final CharacterStyle a0(bd2 bd2Var) {
        return null;
    }

    @Override
    public final zj6 a1() {
        return null;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                lp0 lp0Var = ((ep0) obj).d;
                lp0Var.e0 = i;
                lp0Var.J0(true);
                return;
            default:
                kh3 kh3Var = (kh3) obj;
                jh3[] jh3VarArr = kh3Var.f;
                if (jh3VarArr[0].f != i) {
                    if (i == kh3Var.e.getFirstTabId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    kh3Var.x = z2;
                    jh3 jh3Var = jh3VarArr[1];
                    jh3Var.f = i;
                    jh3Var.setVisibility(0);
                    kh3Var.r0(true);
                    kh3Var.r = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final void c1(vr0 vr0Var) {
        op7.f(g51.f0((g51) this.b)).d(vr0Var);
    }

    @Override
    public final void d1(Object obj) {
        bk0 bk0Var = (bk0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (bk0Var.S()) {
                bk0Var.X(bk0Var.q(2131689614));
            }
            mk0 mk0Var = bk0Var.m0;
            if (!mk0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = mk0Var.b;
                if (executor == null) {
                    executor = new zj0((byte) 1);
                }
                executor.execute(new sj0(bk0Var, (byte) 0));
            }
            mk0 mk0Var2 = bk0Var.m0;
            vl7 vl7Var = mk0Var2.s;
            if (vl7Var == null) {
                vl7Var = new vl7();
                mk0Var2.s = vl7Var;
            }
            mk0.f(vl7Var, Boolean.FALSE);
        }
    }

    @Override
    public final void e() {
        byte b = this.a;
    }

    @Override
    public final String e0() {
        return null;
    }

    @Override
    public final void f(int i, int i2) {
        ((aa9) this.b).j(i, i2);
    }

    @Override
    public final void finish() {
        Point point = hm.q;
        if (point.x > point.y) {
            ((bl3) this.b).finishPreviewFragment();
        }
    }

    @Override
    public final void g() {
        q73 q73Var = (q73) this.b;
        q73Var.F.g();
        IOException iOException = q73Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final boolean h() {
        return true;
    }

    @Override
    public final void i() {
        a.t();
        boolean z = f21.a;
        a.q();
        m11.u(((tg1) this.b).n.getParentActivity(), f21.g);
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
    public final boolean l(long j, int i, int i2, int i3, ifb ifbVar) {
        m91 m91Var = (m91) this.b;
        if (m91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= m91Var.b.getChildCount()) {
                    break;
                }
                View childAt = m91Var.b.getChildAt(i4);
                if (childAt instanceof j91) {
                    j91 j91Var = (j91) childAt;
                    if (j91Var.n != null) {
                        for (int i5 = 0; i5 < j91Var.n.size(); i5++) {
                            ArrayList arrayList = ((k91) j91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = j91Var.n.keyAt(i5);
                                m91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) j91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    ifbVar.c = imageReceiver;
                                    zg0 zg0Var = m91Var.j0;
                                    if (zg0Var == null) {
                                        zg0Var = new zg0(this, (byte) 26);
                                        m91Var.j0 = zg0Var;
                                    }
                                    ifbVar.e = zg0Var;
                                    ifbVar.a = j91Var;
                                    ifbVar.g = m91Var.fragmentView;
                                    ifbVar.h = hm.L(36.0f);
                                    ifbVar.i = m91Var.fragmentView.getBottom();
                                    ifbVar.b = null;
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

    @Override
    public final dpb l2() {
        return null;
    }

    public final void m1() {
        ((my0) this.b).p0 = false;
    }

    @Override
    public final void n(s67 s67Var) {
        m mVar = ((o) this.b).v0[0];
        if (mVar != null) {
            mVar.b.K0(true);
        }
    }

    public final void o(ik0 ik0Var, hk0 hk0Var) {
        Object obj = this.b;
        nr4 nr4Var = (nr4) obj;
        if (nr4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (nr4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            nr4 nr4Var2 = (nr4) obj;
            bk0 bk0Var = (bk0) nr4Var2.D("androidx.biometric.BiometricFragment");
            if (bk0Var == null) {
                bk0Var = new bk0();
                ke0 ke0Var = new ke0(nr4Var2);
                ke0Var.f(0, bk0Var, "androidx.biometric.BiometricFragment");
                ke0Var.e(true, true);
                nr4Var2.A(true);
                nr4Var2.E();
            }
            mq4 k = bk0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            bk0Var.m0.d = ik0Var;
            int a = xud.a(ik0Var, hk0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && hk0Var == null) {
                bk0Var.m0.e = cje.a();
            } else {
                bk0Var.m0.e = hk0Var;
            }
            boolean R = bk0Var.R();
            mk0 mk0Var = bk0Var.m0;
            if (R) {
                mk0Var.i = bk0Var.q(2131689577);
            } else {
                mk0Var.i = null;
            }
            if (bk0Var.R() && new fk0(new ek0(k, (byte) 0)).a(255) != 0) {
                bk0Var.m0.l = true;
                bk0Var.T();
            } else if (bk0Var.m0.n) {
                bk0Var.l0.postDelayed(new ak0(bk0Var), 600L);
            } else {
                bk0Var.Y();
            }
        }
    }

    @Override
    public final boolean o0(bd2 bd2Var, TLRPC.Chat chat) {
        return false;
    }

    public final void o1(km1 km1Var) {
        ((my0) this.b).I0 = km1Var;
    }

    @Override
    public final void p(int i) {
        hm.c3(new rd2(this, (byte) 5));
    }

    @Override
    public final Paint.FontMetricsInt p0() {
        return ((o22) this.b).B2.getEditText().getPaint().getFontMetricsInt();
    }

    public final void p1() {
        ((my0) this.b).show();
    }

    @Override
    public final void r(float f) {
        Point point = hm.q;
        if (point.x > point.y) {
            ((bl3) this.b).movePreviewFragment(f);
        }
    }

    @Override
    public final void s(String str) {
        u8 u8Var = (u8) this.b;
        u8Var.finishFragment(false);
        z44 z44Var = u8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) z44Var.b;
        String str2 = LaunchActivity.C1;
        ie ieVar = new ie(3, null, launchActivity);
        ieVar.j0 = false;
        ieVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new sx3(ieVar, (u8) z44Var.c, (byte) 13));
    }

    @Override
    public final boolean s0(bd2 bd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void s1(int i, Object obj, yw9 yw9Var) {
        em2 em2Var = (em2) this.b;
        em2Var.A(i, 3);
        yw9Var.g((p3) obj, em2Var.a);
        em2Var.A(i, 4);
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void t0() {
        ((s43) this.b).d.invalidate();
    }

    @Override
    public final void u1(bd2 bd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m11.u(bd2Var.getContext(), str);
    }

    public final defpackage.db3 w(defpackage.bj4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jcd.w(bj4):db3");
    }

    @Override
    public final boolean w0(bd2 bd2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final void x0(int i, int i2) {
        ((aa9) this.b).q(i, i2);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((ex1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    private final void g1() {
    }

    private final void i0() {
    }

    @Override
    public final void Q0() {
    }

    @Override
    public final void Y0() {
    }

    @Override
    public final void d() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void f0() {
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
    public final void q() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void z1() {
    }

    private final void x(float f) {
    }

    @Override
    public final void A(bd2 bd2Var) {
    }

    @Override
    public final void C0(bd2 bd2Var) {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void F0(boolean z) {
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
    public final void L0(jk7 jk7Var) {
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
    public final void S0(boolean z) {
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
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Z0(bd2 bd2Var) {
    }

    @Override
    public final void b0(s67 s67Var) {
    }

    @Override
    public final void d0(s67 s67Var) {
    }

    @Override
    public final void e1(String str) {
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
    public final void j(boolean z) {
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
    public final void v0(Object obj) {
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

    @Override
    public final void B0(TLRPC.TL_document tL_document, String str, Object obj) {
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

    @Override
    public final void v(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public jcd(Context context) {
        String e2;
        this.a = (byte) 0;
        x7b a = x7b.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(x7b.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public jcd(em2 em2Var) {
        this.a = (byte) 22;
        Charset charset = kt5.a;
        this.b = em2Var;
        em2Var.a = this;
    }

    public jcd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public jcd(LaunchActivity launchActivity, Executor executor, fwd fwdVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            no5.i("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            nr4 u = launchActivity.u();
            mk0 mk0Var = (mk0) new et8(launchActivity).j(mk0.class);
            this.b = u;
            mk0Var.b = executor;
            mk0Var.c = fwdVar;
        } else {
            no5.i("Executor must not be null.");
            throw null;
        }
    }

    public jcd(Context context, wqb wqbVar) {
        this.a = (byte) 13;
        my0 my0Var = new my0(1, wqbVar, context, false);
        this.b = my0Var;
        my0Var.J();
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
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void t1(s67 s67Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
