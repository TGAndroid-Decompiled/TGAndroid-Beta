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
public final class pdd implements ma1, ba6, fw2, kh8, fu7, sy9, q12, fgb, mc1, zb2, hj, e47, d94, iz9, l43, zc6, c1a {
    public static pdd c;
    public static final yv4 d = new yv4((byte) 1);
    public static final ynf e = new ynf((byte) 1);
    public final byte a;
    public final Object b;

    public pdd(byte b) {
        ipf ipfVar;
        m67 m67Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    ipfVar = (ipf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    ipfVar = e;
                }
                fpf fpfVar = new fpf(ynf.b, ipfVar);
                Charset charset = jof.a;
                this.b = fpfVar;
                return;
            case 7:
                this.b = new AtomicInteger(0);
                return;
            case 9:
                this.b = new CopyOnWriteArrayList();
                return;
            case 25:
                this.b = new d39(dw4.l, (byte) 3);
                return;
            default:
                d09 d09Var = d09.c;
                try {
                    m67Var = (m67) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    m67Var = d;
                }
                m67[] m67VarArr = {yv4.b, m67Var};
                ?? obj = new Object();
                obj.a = m67VarArr;
                Charset charset2 = st5.a;
                this.b = obj;
                return;
        }
    }

    public static synchronized pdd D1(Context context) {
        pdd pddVar;
        synchronized (pdd.class) {
            pddVar = c;
            if (pddVar == null) {
                pddVar = new pdd(context);
                c = pddVar;
            }
        }
        return pddVar;
    }

    public static synchronized pdd x1(Context context) {
        pdd D1;
        synchronized (pdd.class) {
            D1 = D1(context.getApplicationContext());
        }
        return D1;
    }

    @Override
    public final boolean A1(hm hmVar) {
        return false;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        ((a92) this.b).i0(f);
    }

    public final synchronized void B1() {
        x8b x8bVar = (x8b) this.b;
        ReentrantLock reentrantLock = x8bVar.a;
        reentrantLock.lock();
        x8bVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final boolean C(String str, fa1 fa1Var) {
        return false;
    }

    @Override
    public final boolean C1(int i) {
        return true;
    }

    @Override
    public final void D(long j, int i, c98 c98Var) {
        l81 l81Var = (l81) this.b;
        if (l81Var.b == null) {
            c98Var.run();
        }
        l81Var.b.post(c98Var);
    }

    @Override
    public final ik6 D0() {
        return null;
    }

    @Override
    public final boolean E(fc2 fc2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final boolean G0(fc2 fc2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void I(int i, int i2) {
        ((xa9) this.b).p(i, i2);
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final nh8 J1() {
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
    public final String M0(fc2 fc2Var) {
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
    public final int P(fc2 fc2Var) {
        return 0;
    }

    @Override
    public final boolean P0(fc2 fc2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final TextureView R() {
        return null;
    }

    @Override
    public final void R0(int i, int i2) {
        ((xa9) this.b).n(i, i2, null);
    }

    @Override
    public final boolean R1(a77 a77Var) {
        return true;
    }

    @Override
    public final lv1 S() {
        return null;
    }

    @Override
    public final boolean T0(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final void V(ag3 ag3Var) {
        ((gk3) this.b).b5(ag3Var);
    }

    @Override
    public final boolean V1(fc2 fc2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final void W0(int i, int i2, CharSequence charSequence, boolean z) {
        s12 s12Var = (s12) this.b;
        if (s12Var.V0() == null) {
            return;
        }
        try {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s12Var.V0().getText());
            spannableStringBuilder.replace(i, i2 + i, charSequence);
            if (z) {
                bw3.l(spannableStringBuilder, s12Var.V0().getEditText().getPaint().getFontMetricsInt(), false);
            }
            s12Var.V0().setText(spannableStringBuilder);
            s12Var.V0().setSelection(i + charSequence.length());
        } catch (Exception e2) {
            ed4.g(e2, true);
        }
    }

    @Override
    public final boolean W1(fc2 fc2Var) {
        return false;
    }

    @Override
    public final void X(float f, int i) {
        a92 a92Var = (a92) this.b;
        a92Var.c.setLayerType(0, null);
        if (f == 0.0f && !a92Var.P) {
            a92Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                a92Var.F.setFocusableInTouchMode(false);
            }
        }
        lq7.e().k(lq7.k1, 512);
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final ik6 Z0() {
        return null;
    }

    @Override
    public final void a(float f) {
        switch (this.a) {
            case 12:
                return;
            default:
                ng3 ng3Var = (ng3) this.b;
                mg3[] mg3VarArr = ng3Var.f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i != 0 || mg3VarArr[1].getVisibility() == 0) {
                    if (ng3Var.r) {
                        mg3 mg3Var = mg3VarArr[0];
                        mg3Var.setTranslationX((-f) * mg3Var.getMeasuredWidth());
                        mg3VarArr[1].setTranslationX(mg3VarArr[0].getMeasuredWidth() - (f * mg3VarArr[0].getMeasuredWidth()));
                    } else {
                        mg3 mg3Var2 = mg3VarArr[0];
                        mg3Var2.setTranslationX(mg3Var2.getMeasuredWidth() * f);
                        mg3VarArr[1].setTranslationX((f * mg3VarArr[0].getMeasuredWidth()) - mg3VarArr[0].getMeasuredWidth());
                    }
                    if (i == 0) {
                        mg3 mg3Var3 = mg3VarArr[0];
                        mg3VarArr[0] = mg3VarArr[1];
                        mg3VarArr[1] = mg3Var3;
                        mg3Var3.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final CharacterStyle a0(fc2 fc2Var) {
        return null;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final void b1(vq0 vq0Var) {
        lq7.f(h41.e0((h41) this.b)).d(vq0Var);
    }

    @Override
    public final void c(int i, boolean z) {
        boolean z2;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 12:
                lo0 lo0Var = ((eo0) obj).d;
                lo0Var.e0 = i;
                lo0Var.I0(true);
                return;
            default:
                ng3 ng3Var = (ng3) obj;
                mg3[] mg3VarArr = ng3Var.f;
                if (mg3VarArr[0].f != i) {
                    if (i == ng3Var.e.getFirstTabId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ng3Var.x = z2;
                    mg3 mg3Var = mg3VarArr[1];
                    mg3Var.f = i;
                    mg3Var.setVisibility(0);
                    ng3Var.q0(true);
                    ng3Var.r = z;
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
    public final void d1(Object obj) {
        bj0 bj0Var = (bj0) this.b;
        if (((Boolean) obj).booleanValue()) {
            if (bj0Var.S()) {
                bj0Var.X(bj0Var.q(2131689614));
            }
            mj0 mj0Var = bj0Var.m0;
            if (!mj0Var.l) {
                Log.w("BiometricFragment", "Failure not sent to client. Client is not awaiting a result.");
            } else {
                Executor executor = mj0Var.b;
                if (executor == null) {
                    executor = new zi0((byte) 1);
                }
                executor.execute(new si0(bj0Var, (byte) 0));
            }
            mj0 mj0Var2 = bj0Var.m0;
            cm7 cm7Var = mj0Var2.s;
            if (cm7Var == null) {
                cm7Var = new cm7();
                mj0Var2.s = cm7Var;
            }
            mj0.f(cm7Var, Boolean.FALSE);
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
        ((xa9) this.b).j(i, i2);
    }

    @Override
    public final void finish() {
        Point point = hl.q;
        if (point.x > point.y) {
            ((gk3) this.b).finishPreviewFragment();
        }
    }

    @Override
    public final void g() {
        u63 u63Var = (u63) this.b;
        u63Var.F.g();
        IOException iOException = u63Var.H;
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
        boolean z = g11.a;
        a.q();
        n01.u(((vf1) this.b).n.getParentActivity(), g11.g);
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
    public final boolean j1(a77 a77Var) {
        return dp1.a(a77Var);
    }

    @Override
    public final boolean j2(fc2 fc2Var, a77 a77Var) {
        return false;
    }

    @Override
    public final boolean k0(fc2 fc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean k1(fc2 fc2Var, int i) {
        return false;
    }

    @Override
    public final boolean l(long j, int i, int i2, int i3, ggb ggbVar) {
        l81 l81Var = (l81) this.b;
        if (l81Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= l81Var.b.getChildCount()) {
                    break;
                }
                View childAt = l81Var.b.getChildAt(i4);
                if (childAt instanceof i81) {
                    i81 i81Var = (i81) childAt;
                    if (i81Var.n != null) {
                        for (int i5 = 0; i5 < i81Var.n.size(); i5++) {
                            ArrayList arrayList = ((j81) i81Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = i81Var.n.keyAt(i5);
                                l81Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) i81Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    ggbVar.c = imageReceiver;
                                    tg0 tg0Var = l81Var.j0;
                                    if (tg0Var == null) {
                                        tg0Var = new tg0(this, (byte) 24);
                                        l81Var.j0 = tg0Var;
                                    }
                                    ggbVar.e = tg0Var;
                                    ggbVar.a = i81Var;
                                    ggbVar.g = l81Var.fragmentView;
                                    ggbVar.h = hl.M(36.0f);
                                    ggbVar.i = l81Var.fragmentView.getBottom();
                                    ggbVar.b = null;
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
    public final zpb l2() {
        return null;
    }

    public final void m1() {
        ((nx0) this.b).p0 = false;
    }

    @Override
    public final void n(a77 a77Var) {
        m mVar = ((o) this.b).v0[0];
        if (mVar != null) {
            mVar.b.L0(true);
        }
    }

    public final void o(ij0 ij0Var, hj0 hj0Var) {
        Object obj = this.b;
        nr4 nr4Var = (nr4) obj;
        if (nr4Var == null) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Client fragment manager was null.");
        } else if (nr4Var.P()) {
            Log.e("BiometricPromptCompat", "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            nr4 nr4Var2 = (nr4) obj;
            bj0 bj0Var = (bj0) nr4Var2.D("androidx.biometric.BiometricFragment");
            if (bj0Var == null) {
                bj0Var = new bj0();
                kd0 kd0Var = new kd0(nr4Var2);
                kd0Var.f(0, bj0Var, "androidx.biometric.BiometricFragment");
                kd0Var.e(true, true);
                nr4Var2.A(true);
                nr4Var2.E();
            }
            mq4 k = bj0Var.k();
            if (k == null) {
                Log.e("BiometricFragment", "Not launching prompt. Client activity was null.");
                return;
            }
            bj0Var.m0.d = ij0Var;
            int a = axd.a(ij0Var, hj0Var);
            if (Build.VERSION.SDK_INT < 30 && a == 15 && hj0Var == null) {
                bj0Var.m0.e = nke.a();
            } else {
                bj0Var.m0.e = hj0Var;
            }
            boolean R = bj0Var.R();
            mj0 mj0Var = bj0Var.m0;
            if (R) {
                mj0Var.i = bj0Var.q(2131689577);
            } else {
                mj0Var.i = null;
            }
            if (bj0Var.R() && new fj0(new ej0(k, (byte) 0)).a(255) != 0) {
                bj0Var.m0.l = true;
                bj0Var.T();
            } else if (bj0Var.m0.n) {
                bj0Var.l0.postDelayed(new aj0(bj0Var), 600L);
            } else {
                bj0Var.Y();
            }
        }
    }

    @Override
    public final boolean o0(fc2 fc2Var, TLRPC.Chat chat) {
        return false;
    }

    public final void o1(ml1 ml1Var) {
        ((nx0) this.b).I0 = ml1Var;
    }

    @Override
    public final void p(int i) {
        hl.d3(new fe2(this, (byte) 3));
    }

    @Override
    public final Paint.FontMetricsInt p0() {
        return ((s12) this.b).B2.getEditText().getPaint().getFontMetricsInt();
    }

    public final void p1() {
        ((nx0) this.b).show();
    }

    @Override
    public final void r(float f) {
        Point point = hl.q;
        if (point.x > point.y) {
            ((gk3) this.b).movePreviewFragment(f);
        }
    }

    @Override
    public final void s(String str) {
        u8 u8Var = (u8) this.b;
        u8Var.finishFragment(false);
        g44 g44Var = u8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) g44Var.b;
        String str2 = LaunchActivity.C1;
        id idVar = new id(3, null, launchActivity);
        idVar.j0 = false;
        idVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tL_auth_acceptLoginToken, new yw3(idVar, (u8) g44Var.c, (byte) 13));
    }

    @Override
    public final boolean s0(fc2 fc2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final void s1(int i, Object obj, wx9 wx9Var) {
        hl2 hl2Var = (hl2) this.b;
        hl2Var.A(i, 3);
        wx9Var.g((p3) obj, hl2Var.a);
        hl2Var.A(i, 4);
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void t0() {
        ((w33) this.b).d.invalidate();
    }

    @Override
    public final void u1(fc2 fc2Var, TLRPC.WebPage webPage, String str, boolean z) {
        n01.u(fc2Var.getContext(), str);
    }

    public final defpackage.ha3 w(defpackage.zi4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pdd.w(zi4):ha3");
    }

    @Override
    public final boolean w0(fc2 fc2Var) {
        return false;
    }

    @Override
    public final boolean w1() {
        return false;
    }

    @Override
    public final void x0(int i, int i2) {
        ((xa9) this.b).q(i, i2);
    }

    @Override
    public final void y(int i, int i2, boolean z) {
        ((ew1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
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
    public final void X0() {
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
    public final void A(fc2 fc2Var) {
    }

    @Override
    public final void C0(fc2 fc2Var) {
    }

    @Override
    public final void E0(TLRPC.User user) {
    }

    @Override
    public final void F0(boolean z) {
    }

    @Override
    public final void G(fc2 fc2Var) {
    }

    @Override
    public final void G1(fc2 fc2Var) {
    }

    @Override
    public final void I1(fc2 fc2Var) {
    }

    @Override
    public final void J0(fc2 fc2Var) {
    }

    @Override
    public final void L0(qk7 qk7Var) {
    }

    @Override
    public final void N0(fc2 fc2Var) {
    }

    @Override
    public final void N1(fc2 fc2Var) {
    }

    @Override
    public final void O(fc2 fc2Var) {
    }

    @Override
    public final void Q(fc2 fc2Var) {
    }

    @Override
    public final void S0(boolean z) {
    }

    @Override
    public final void T(a77 a77Var) {
    }

    @Override
    public final void U0(fc2 fc2Var) {
    }

    @Override
    public final void X1(ArrayList arrayList) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(fc2 fc2Var) {
    }

    @Override
    public final void a1(fc2 fc2Var) {
    }

    @Override
    public final void b0(a77 a77Var) {
    }

    @Override
    public final void d0(a77 a77Var) {
    }

    @Override
    public final void e1(String str) {
    }

    @Override
    public final void e2(fc2 fc2Var) {
    }

    @Override
    public final void g0(String str) {
    }

    @Override
    public final void h1(fc2 fc2Var) {
    }

    @Override
    public final void j(boolean z) {
    }

    @Override
    public final void j0(fc2 fc2Var) {
    }

    @Override
    public final void k(fc2 fc2Var) {
    }

    @Override
    public final void m2(fc2 fc2Var) {
    }

    @Override
    public final void n1(x67 x67Var) {
    }

    @Override
    public final void v0(Object obj) {
    }

    @Override
    public final void v1(fc2 fc2Var) {
    }

    @Override
    public final void A0(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void I0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void K1(String str, String str2) {
    }

    @Override
    public final void M1(fc2 fc2Var, x68 x68Var) {
    }

    @Override
    public final void U(fc2 fc2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U1(fc2 fc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void h0(fc2 fc2Var, int i) {
    }

    @Override
    public final void l0(fc2 fc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l1(fc2 fc2Var, boolean z) {
    }

    @Override
    public final void q1(fc2 fc2Var, int i) {
    }

    @Override
    public final void u0(fc2 fc2Var, long j) {
    }

    @Override
    public final void y1(fc2 fc2Var, iq0 iq0Var) {
    }

    @Override
    public final void B0(TLRPC.TL_document tL_document, String str, Object obj) {
    }

    @Override
    public final void F(fc2 fc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F1(fc2 fc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void K0(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void L(fc2 fc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void a2(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void f1(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void h2(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void n0(fc2 fc2Var, int i, int i2) {
    }

    @Override
    public final void r1(fc2 fc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void u(fc2 fc2Var, float f, float f2) {
    }

    @Override
    public final void v(TLRPC.BotInlineResult botInlineResult, boolean z, int i) {
    }

    public pdd(Context context) {
        String e2;
        this.a = (byte) 0;
        x8b a = x8b.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(x8b.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public pdd(hl2 hl2Var) {
        this.a = (byte) 22;
        Charset charset = st5.a;
        this.b = hl2Var;
        hl2Var.a = this;
    }

    public pdd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public pdd(LaunchActivity launchActivity, Executor executor, mxd mxdVar) {
        this.a = (byte) 11;
        if (launchActivity == null) {
            wd6.i("FragmentActivity must not be null.");
            throw null;
        } else if (executor != null) {
            nr4 u = launchActivity.u();
            mj0 mj0Var = (mj0) new du8(launchActivity).j(mj0.class);
            this.b = u;
            mj0Var.b = executor;
            mj0Var.c = mxdVar;
        } else {
            wd6.i("Executor must not be null.");
            throw null;
        }
    }

    public pdd(Context context, trb trbVar) {
        this.a = (byte) 13;
        nx0 nx0Var = new nx0(1, trbVar, context, false);
        this.b = nx0Var;
        nx0Var.J();
    }

    @Override
    public final void W(fc2 fc2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void m(fc2 fc2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void q0(fc2 fc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void z(fc2 fc2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void H(fc2 fc2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void V0(fc2 fc2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void c1(fc2 fc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void T1(fc2 fc2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void t1(a77 a77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void H0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
