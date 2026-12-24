package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.RectF;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.view.TextureView;
import android.view.View;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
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
import org.telegram.tlgen.TLMethod_auth_acceptLoginToken;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class mnd implements vb1, af6, hy2, no8, p08, v5a, o22, mob, ud1, rd2, bk, mx3, sc5, nb4, l6a, q63, yh6, e8a {
    public static mnd c;
    public static final dz4 d = new dz4((byte) 1);
    public static final vxf e = new vxf((byte) 1);
    public final byte a;
    public final Object b;

    public mnd(byte b) {
        fzf fzfVar;
        rb7 rb7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    fzfVar = (fzf) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    fzfVar = e;
                }
                czf czfVar = new czf(vxf.b, fzfVar);
                Charset charset = gyf.a;
                this.b = czfVar;
                return;
            case 7:
                this.b = new AtomicInteger(0);
                return;
            case 25:
                this.b = new en4(iz4.l, (byte) 29);
                return;
            default:
                q79 q79Var = q79.c;
                try {
                    rb7Var = (rb7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    rb7Var = d;
                }
                rb7[] rb7VarArr = {dz4.b, rb7Var};
                ?? obj = new Object();
                obj.a = rb7VarArr;
                Charset charset2 = my5.a;
                this.b = obj;
                return;
        }
    }

    public static mnd S0(int i) {
        boolean z;
        Point point = bm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new mnd(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new mnd(i2, i3, new int[]{i3, i2});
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
            return new mnd(i2, i3, new int[0]);
        }
        return new mnd(i3, i2, new int[0]);
    }

    public static synchronized mnd l1(Context context) {
        mnd u1;
        synchronized (mnd.class) {
            u1 = u1(context.getApplicationContext());
        }
        return u1;
    }

    public static synchronized mnd u1(Context context) {
        mnd mndVar;
        synchronized (mnd.class) {
            mndVar = c;
            if (mndVar == null) {
                mndVar = new mnd(context);
                c = mndVar;
            }
        }
        return mndVar;
    }

    @Override
    public final int A() {
        return bm.M(16.0f);
    }

    @Override
    public final boolean A0(yd2 yd2Var) {
        return false;
    }

    @Override
    public final int B0() {
        return 0;
    }

    @Override
    public final TextureView D() {
        return null;
    }

    @Override
    public final String D0() {
        return null;
    }

    @Override
    public final void D1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        s11.u(yd2Var.getContext(), str);
    }

    @Override
    public final boolean E(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void F(int i, int i2, boolean z) {
        ((cx1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override
    public final boolean F1() {
        return false;
    }

    @Override
    public final boolean G0(long j) {
        return false;
    }

    @Override
    public final boolean H0(int i, View view) {
        byte b = this.a;
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean I0() {
        return false;
    }

    @Override
    public final boolean J(String str, ob1 ob1Var) {
        return false;
    }

    @Override
    public final void K(int i, int i2) {
        ((gi9) this.b).p(i, i2);
    }

    @Override
    public final void K0(int i, int i2) {
        ((gi9) this.b).n(i, i2, null);
    }

    @Override
    public final boolean K1(bn bnVar) {
        return false;
    }

    @Override
    public final void M(ii3 ii3Var) {
        ((om3) this.b).d5(ii3Var);
    }

    @Override
    public final boolean M1(int i) {
        return true;
    }

    @Override
    public final boolean N() {
        return false;
    }

    @Override
    public final kp6 N0() {
        return null;
    }

    @Override
    public final boolean P() {
        return false;
    }

    @Override
    public final void P0(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        kk0 kk0Var = (kk0) this.b;
        if (charSequence != null) {
            if (kk0Var.S()) {
                kk0Var.X(charSequence);
            }
            vk0 vk0Var = kk0Var.m0;
            hr7 hr7Var = vk0Var.q;
            if (hr7Var == null) {
                hr7Var = new hr7();
                vk0Var.q = hr7Var;
            }
            vk0.f(hr7Var, null);
        }
    }

    @Override
    public final boolean Q0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final void S() {
        ((b63) this.b).d.invalidate();
    }

    @Override
    public final int U() {
        return 0;
    }

    @Override
    public final qo8 V1() {
        return null;
    }

    @Override
    public final int W(yd2 yd2Var) {
        return 0;
    }

    @Override
    public final String X0(yd2 yd2Var) {
        return null;
    }

    @Override
    public final boolean X1(long j) {
        return false;
    }

    @Override
    public final jw1 Y() {
        return null;
    }

    @Override
    public final boolean Z0(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final void a(float f) {
        switch (this.a) {
            case 11:
                return;
            default:
                vi3 vi3Var = (vi3) this.b;
                ui3[] ui3VarArr = vi3Var.f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i != 0 || ui3VarArr[1].getVisibility() == 0) {
                    if (vi3Var.r) {
                        ui3 ui3Var = ui3VarArr[0];
                        ui3Var.setTranslationX((-f) * ui3Var.getMeasuredWidth());
                        ui3VarArr[1].setTranslationX(ui3VarArr[0].getMeasuredWidth() - (f * ui3VarArr[0].getMeasuredWidth()));
                    } else {
                        ui3 ui3Var2 = ui3VarArr[0];
                        ui3Var2.setTranslationX(ui3Var2.getMeasuredWidth() * f);
                        ui3VarArr[1].setTranslationX((f * ui3VarArr[0].getMeasuredWidth()) - ui3VarArr[0].getMeasuredWidth());
                    }
                    if (i == 0) {
                        ui3 ui3Var3 = ui3VarArr[0];
                        ui3VarArr[0] = ui3VarArr[1];
                        ui3VarArr[1] = ui3Var3;
                        ui3Var3.setVisibility(8);
                        return;
                    }
                    return;
                }
                return;
        }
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
            case 11:
                sp0 sp0Var = ((lp0) obj).d;
                sp0Var.e0 = i;
                sp0Var.K0(true);
                return;
            default:
                vi3 vi3Var = (vi3) obj;
                ui3[] ui3VarArr = vi3Var.f;
                if (ui3VarArr[0].f != i) {
                    if (i == vi3Var.e.getFirstTabId()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    vi3Var.x = z2;
                    ui3 ui3Var = ui3VarArr[1];
                    ui3Var.f = i;
                    ui3Var.setVisibility(0);
                    vi3Var.s0(true);
                    vi3Var.r = z;
                    return;
                }
                return;
        }
    }

    @Override
    public final int d(View view) {
        boolean z = ChatAttachAlertPhotoLayout.Q1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    @Override
    public final void e() {
        byte b = this.a;
    }

    @Override
    public final boolean e0() {
        return false;
    }

    @Override
    public final boolean e2(fc7 fc7Var) {
        return true;
    }

    @Override
    public final void f() {
        y83 y83Var = (y83) this.b;
        y83Var.F.f();
        IOException iOException = y83Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final CharacterStyle f0(yd2 yd2Var) {
        return null;
    }

    public final void f1() {
        ((ry0) this.b).n0 = false;
    }

    @Override
    public final void finish() {
        Point point = bm.q;
        if (point.x > point.y) {
            ((om3) this.b).finishPreviewFragment();
        }
    }

    @Override
    public final void g(fc7 fc7Var) {
        m mVar = ((o) this.b).v0[0];
        if (mVar != null) {
            mVar.b.P0(true);
        }
    }

    @Override
    public final void g0(long j, int i, fg8 fg8Var) {
        v91 v91Var = (v91) this.b;
        if (v91Var.b == null) {
            fg8Var.run();
        }
        v91Var.b.post(fg8Var);
    }

    @Override
    public final boolean h0() {
        return false;
    }

    public final void h1(nm1 nm1Var) {
        ((ry0) this.b).G0 = nm1Var;
    }

    @Override
    public final boolean h2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    public final void i1() {
        ((ry0) this.b).show();
    }

    @Override
    public final int j() {
        return ((ChatAttachAlertPhotoLayout) this.b).d.f4;
    }

    @Override
    public final boolean j2(yd2 yd2Var) {
        return false;
    }

    @Override
    public final void k() {
        a.t();
        boolean z = l21.a;
        a.q();
        s11.u(((ch1) this.b).n.getParentActivity(), l21.g);
    }

    public final void k1(int i, Object obj, z4a z4aVar) {
        hn2 hn2Var = (hn2) this.b;
        hn2Var.A(i, 3);
        z4aVar.g((p3) obj, hn2Var.a);
        hn2Var.A(i, 4);
    }

    @Override
    public final void l(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).f0.k(canvas, f, f2, f3, f4, z);
    }

    public final defpackage.lc3 m(defpackage.sl4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mnd.m(sl4):lc3");
    }

    @Override
    public final kp6 m1() {
        return null;
    }

    @Override
    public final void n(float f) {
        Point point = bm.q;
        if (point.x > point.y) {
            ((om3) this.b).movePreviewFragment(f);
        }
    }

    public final synchronized void n1() {
        vgb vgbVar = (vgb) this.b;
        ReentrantLock reentrantLock = vgbVar.a;
        reentrantLock.lock();
        vgbVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final void o0(float f, int i) {
        qa2 qa2Var = (qa2) this.b;
        qa2Var.c.setLayerType(0, null);
        if (f == 0.0f && !qa2Var.P) {
            qa2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                qa2Var.F.setFocusableInTouchMode(false);
            }
        }
        xw7.e().k(xw7.m1, 512);
    }

    public final int p(boolean z) {
        int i;
        int i2;
        String str;
        u22 u22Var = (u22) this.b;
        if (u22Var.o()) {
            i = u22Var.C3;
        } else {
            i = u22Var.B3;
        }
        if (i <= 0) {
            SharedPreferences d1 = pk7.d1();
            if (u22Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = d1.getInt(str, bm.M(200.0f));
        }
        int i3 = i + u22Var.T.e;
        if (z) {
            i3 += bm.M(200.0f);
        }
        int i4 = u22Var.h0;
        if (i4 > 0) {
            nx3 i0 = u22Var.i0();
            if (i0 != null) {
                i2 = i0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(bm.M(100.0f), Math.min(i3, ((i4 - u22Var.T.c) - u22Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final boolean p0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override
    public final void q(int i) {
        bm.g3(new pe2(this, (byte) 5));
    }

    @Override
    public final boolean q1() {
        return false;
    }

    @Override
    public final void r0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).Q.drawChild(canvas, view, j);
    }

    @Override
    public final boolean r1(fc7 fc7Var) {
        return xr1.a(fc7Var);
    }

    @Override
    public final void s(p1 p1Var) {
        xw7.f(m51.f0((m51) this.b)).d(p1Var);
    }

    @Override
    public final boolean s1(yd2 yd2Var, int i) {
        return false;
    }

    @Override
    public final boolean t0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override
    public final void u(int i, int i2) {
        ((gi9) this.b).j(i, i2);
    }

    @Override
    public final boolean u2(int i) {
        return false;
    }

    @Override
    public final boolean v(long j, int i, int i2, int i3, nob nobVar) {
        v91 v91Var = (v91) this.b;
        if (v91Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= v91Var.b.getChildCount()) {
                    break;
                }
                View childAt = v91Var.b.getChildAt(i4);
                if (childAt instanceof s91) {
                    s91 s91Var = (s91) childAt;
                    if (s91Var.n != null) {
                        for (int i5 = 0; i5 < s91Var.n.size(); i5++) {
                            ArrayList arrayList = ((t91) s91Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = s91Var.n.keyAt(i5);
                                v91Var.i0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) s91Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    nobVar.c = imageReceiver;
                                    mh0 mh0Var = v91Var.j0;
                                    if (mh0Var == null) {
                                        mh0Var = new mh0(this, (byte) 25);
                                        v91Var.j0 = mh0Var;
                                    }
                                    nobVar.e = mh0Var;
                                    nobVar.a = s91Var;
                                    nobVar.g = v91Var.fragmentView;
                                    nobVar.h = bm.M(36.0f);
                                    nobVar.i = v91Var.fragmentView.getBottom();
                                    nobVar.b = null;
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
    public final boolean v2(yd2 yd2Var, fc7 fc7Var) {
        return false;
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final void x(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        t64 t64Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) t64Var.b;
        String str2 = LaunchActivity.G1;
        de deVar = new de(3, null, launchActivity);
        deVar.j0 = false;
        deVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLMethod_auth_acceptLoginToken tLMethod_auth_acceptLoginToken = new TLMethod_auth_acceptLoginToken();
        tLMethod_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.P).sendRequest(tLMethod_auth_acceptLoginToken, new oz3(deVar, (x8) t64Var.c, (byte) 14));
    }

    @Override
    public final boolean x0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final ryb x2() {
        return null;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        ((qa2) this.b).j0(f);
    }

    @Override
    public final void y0(int i, int i2) {
        ((gi9) this.b).q(i, i2);
    }

    private final void W0() {
    }

    private final void d1() {
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void O0() {
    }

    @Override
    public final void Q() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void q2() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void w0() {
    }

    @Override
    public final void w2() {
    }

    private final void T0(float f) {
    }

    @Override
    public final void C(yd2 yd2Var) {
    }

    @Override
    public final void C0(boolean z) {
    }

    @Override
    public final void E1(yd2 yd2Var) {
    }

    @Override
    public final void F0(wp7 wp7Var) {
    }

    @Override
    public final void H(yd2 yd2Var) {
    }

    @Override
    public final void L0(yd2 yd2Var) {
    }

    @Override
    public final void M0(boolean z) {
    }

    @Override
    public final void R(fc7 fc7Var) {
    }

    @Override
    public final void S1(yd2 yd2Var) {
    }

    @Override
    public final void U0(yd2 yd2Var) {
    }

    @Override
    public final void U1(yd2 yd2Var) {
    }

    @Override
    public final void V(yd2 yd2Var) {
    }

    @Override
    public final void X(yd2 yd2Var) {
    }

    @Override
    public final void Y0(yd2 yd2Var) {
    }

    @Override
    public final void Z(fc7 fc7Var) {
    }

    @Override
    public final void a2(yd2 yd2Var) {
    }

    @Override
    public final void b1(yd2 yd2Var) {
    }

    @Override
    public final void d0(int i) {
    }

    @Override
    public final void e1(yd2 yd2Var) {
    }

    @Override
    public final void g1(yd2 yd2Var) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void i0(fc7 fc7Var) {
    }

    @Override
    public final void j0(Object obj) {
    }

    @Override
    public final void k0(String str) {
    }

    @Override
    public final void k2(ArrayList arrayList) {
    }

    @Override
    public final void n0(yd2 yd2Var) {
    }

    @Override
    public final void o(yd2 yd2Var) {
    }

    @Override
    public final void p1(yd2 yd2Var) {
    }

    @Override
    public final void r2(yd2 yd2Var) {
    }

    @Override
    public final void u0(TLRPC.User user) {
    }

    @Override
    public final void v1(cc7 cc7Var) {
    }

    @Override
    public final void y2(yd2 yd2Var) {
    }

    @Override
    public final void A1(yd2 yd2Var, int i) {
    }

    @Override
    public final void G1(yd2 yd2Var, pr0 pr0Var) {
    }

    @Override
    public final void J0(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void R0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void W1(String str, String str2) {
    }

    @Override
    public final void a0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void b0(yd2 yd2Var, n68 n68Var) {
    }

    @Override
    public final void g2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void l0(yd2 yd2Var, int i) {
    }

    @Override
    public final void q0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void t1(yd2 yd2Var, boolean z) {
    }

    @Override
    public final void z0(yd2 yd2Var, long j) {
    }

    @Override
    public final void B1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void G(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void O(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void Q1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void V0(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void o1(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void p2(yd2 yd2Var, float f, float f2) {
    }

    @Override
    public final void s0(yd2 yd2Var, int i, int i2) {
    }

    @Override
    public final void t2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(yd2 yd2Var, float f, float f2) {
    }

    public mnd(Context context) {
        String e2;
        this.a = (byte) 0;
        vgb a = vgb.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(vgb.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public mnd(hn2 hn2Var) {
        this.a = (byte) 22;
        Charset charset = my5.a;
        this.b = hn2Var;
        hn2Var.a = this;
    }

    public mnd(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        iy5[] iy5VarArr = new iy5[(iArr.length / 2) + 1];
        this.b = iy5VarArr;
        iy5 iy5Var = new iy5(i, i2);
        int i3 = 0;
        iy5VarArr[0] = iy5Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((iy5[]) this.b)[i4] = new iy5(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public mnd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public mnd(Context context, k0c k0cVar) {
        this.a = (byte) 12;
        ry0 ry0Var = new ry0(1, k0cVar, context, false);
        this.b = ry0Var;
        ry0Var.F();
    }

    @Override
    public final void B(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void c0(yd2 yd2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void r(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void v0(yd2 yd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void L(yd2 yd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void c1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void j1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void f2(yd2 yd2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void m0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void C1(fc7 fc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void E0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
