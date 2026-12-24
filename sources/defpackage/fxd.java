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
import android.widget.TextView;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import j$.util.concurrent.ConcurrentHashMap;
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
public final class fxd implements od1, bl6, s03, zu8, b78, fda, u42, hwb, of1, xf2, cl, f14, ji5, hg4, vda, c93, zn6 {
    public static fxd c;
    public static final e45 d = new e45((byte) 1);
    public static final f7g e = new f7g((byte) 1);
    public final byte a;
    public final Object b;

    public fxd(byte b) {
        p8g p8gVar;
        rh7 rh7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    p8gVar = (p8g) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    p8gVar = e;
                }
                m8g m8gVar = new m8g(f7g.b, p8gVar);
                Charset charset = q7g.a;
                this.b = m8gVar;
                return;
            case 7:
                this.b = new AtomicInteger(0);
                return;
            case 25:
                this.b = new r39(j45.l, (byte) 6);
                return;
            case 27:
                this.b = new ConcurrentHashMap(16);
                return;
            default:
                ge9 ge9Var = ge9.c;
                try {
                    rh7Var = (rh7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    rh7Var = d;
                }
                rh7[] rh7VarArr = {e45.b, rh7Var};
                ?? obj = new Object();
                obj.a = rh7VarArr;
                Charset charset2 = l46.a;
                this.b = obj;
                return;
        }
    }

    public static synchronized fxd A1(Context context) {
        fxd D1;
        synchronized (fxd.class) {
            D1 = D1(context.getApplicationContext());
        }
        return D1;
    }

    public static synchronized fxd D1(Context context) {
        fxd fxdVar;
        synchronized (fxd.class) {
            fxdVar = c;
            if (fxdVar == null) {
                fxdVar = new fxd(context);
                c = fxdVar;
            }
        }
        return fxdVar;
    }

    public static fxd b1(int i) {
        boolean z;
        Point point = cn.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new fxd(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new fxd(i2, i3, new int[]{i3, i2});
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
            return new fxd(i2, i3, new int[0]);
        }
        return new fxd(i3, i2, new int[0]);
    }

    @Override
    public final boolean A(eg2 eg2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ((fz1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final synchronized void B1() {
        qob qobVar = (qob) this.b;
        ReentrantLock reentrantLock = qobVar.a;
        reentrantLock.lock();
        qobVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final void C(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        x44 x44Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) x44Var.b;
        String str2 = LaunchActivity.J1;
        ef efVar = new ef(3, null, launchActivity);
        efVar.m0 = false;
        efVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLMethod_auth_acceptLoginToken tLMethod_auth_acceptLoginToken = new TLMethod_auth_acceptLoginToken();
        tLMethod_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(tLMethod_auth_acceptLoginToken, new q34(efVar, (x8) x44Var.c, (byte) 14));
    }

    @Override
    public final void D0(int i, int i2) {
        ((zo9) this.b).q(i, i2);
    }

    @Override
    public final void E0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).T.drawChild(canvas, view, j);
    }

    @Override
    public final boolean G() {
        return false;
    }

    @Override
    public final boolean G0(eg2 eg2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final mv6 H0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final cv8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final TextureView J() {
        return null;
    }

    @Override
    public final boolean J1(long j) {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final boolean L(String str, hd1 hd1Var) {
        return false;
    }

    @Override
    public final void M(int i, int i2) {
        ((zo9) this.b).p(i, i2);
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final boolean N0() {
        return false;
    }

    @Override
    public final String O0(eg2 eg2Var) {
        return null;
    }

    @Override
    public final int P(eg2 eg2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(eg2 eg2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean Q1(fi7 fi7Var) {
        return true;
    }

    @Override
    public final iy1 R() {
        return null;
    }

    @Override
    public final boolean T1(eg2 eg2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final boolean V1(eg2 eg2Var) {
        return false;
    }

    @Override
    public final void W0(int i, int i2) {
        ((zo9) this.b).n(i, i2, null);
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(eg2 eg2Var) {
        return null;
    }

    @Override
    public final boolean Y0(int i, View view) {
        return false;
    }

    @Override
    public final void a0(long j, int i, tm8 tm8Var) {
        ob1 ob1Var = (ob1) this.b;
        if (ob1Var.b == null) {
            tm8Var.run();
        }
        ob1Var.b.post(tm8Var);
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final int c(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    @Override
    public final void d(int i, boolean z) {
        kr0 kr0Var = ((dr0) this.b).d;
        kr0Var.h0 = i;
        kr0Var.R0(true);
    }

    @Override
    public final boolean e1() {
        return false;
    }

    @Override
    public final boolean e2(int i) {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final int f0() {
        return cn.M(16.0f);
    }

    @Override
    public final boolean f1(fi7 fi7Var) {
        return ds1.a(fi7Var);
    }

    @Override
    public final boolean f2(eg2 eg2Var, fi7 fi7Var) {
        return false;
    }

    @Override
    public final void g() {
        nb3 nb3Var = (nb3) this.b;
        nb3Var.F.g();
        IOException iOException = nb3Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final boolean g1(eg2 eg2Var, int i) {
        return false;
    }

    @Override
    public final n6c h2() {
        return null;
    }

    @Override
    public final int i() {
        return ((ChatAttachAlertPhotoLayout) this.b).d.i4;
    }

    @Override
    public final boolean i0(eg2 eg2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean i1(int i) {
        switch (this.a) {
            case 21:
                return true;
            default:
                if (i == ((lfa) this.b).h0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void j() {
        a.t();
        boolean z = g41.a;
        a.q();
        m31.u(((xi1) this.b).n.getParentActivity(), g41.g);
    }

    @Override
    public final void k1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        wl0 wl0Var = (wl0) this.b;
        if (charSequence != null) {
            if (wl0Var.S()) {
                wl0Var.X(charSequence);
            }
            hm0 hm0Var = wl0Var.p0;
            px7 px7Var = hm0Var.q;
            if (px7Var == null) {
                px7Var = new px7();
                hm0Var.q = px7Var;
            }
            hm0.f(px7Var, null);
        }
    }

    @Override
    public final void l(int i) {
        boolean z;
        switch (this.a) {
            case 21:
                cn.g3(new mg2(this, (byte) 6));
                return;
            default:
                lfa lfaVar = (lfa) this.b;
                lfaVar.H0--;
                lfaVar.i0 = i;
                if (lfaVar.j0 != i) {
                    lfaVar.s.clear();
                }
                if (lfaVar.k0 != i) {
                    lfaVar.M.clear();
                }
                lfaVar.R = true;
                pp3 pp3Var = lfaVar.Y;
                if (pp3Var != null) {
                    if (lfaVar.H0 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pp3Var.d(z, true);
                }
                lfaVar.f();
                pp3 pp3Var2 = lfaVar.Y;
                if (pp3Var2 != null) {
                    pp3Var2.c();
                    return;
                }
                return;
        }
    }

    @Override
    public final void l1(ArrayList arrayList) {
        boolean z;
        switch (this.a) {
            case 21:
                return;
            default:
                lfa lfaVar = (lfa) this.b;
                for (int i = 0; i < arrayList.size(); i++) {
                    lfaVar.N.add(((uda) arrayList.get(i)).a);
                }
                pp3 pp3Var = lfaVar.Y;
                if (pp3Var != null) {
                    if (lfaVar.H0 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    pp3Var.d(z, false);
                }
                lfaVar.f();
                return;
        }
    }

    @Override
    public final void m(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override
    public final boolean m0(eg2 eg2Var, TLRPC.Chat chat) {
        return false;
    }

    public final defpackage.ef3 n(defpackage.vq4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fxd.n(vq4):ef3");
    }

    public final void n1() {
        ((i01) this.b).q0 = false;
    }

    public final int p(boolean z) {
        int i;
        int i2;
        String str;
        a52 a52Var = (a52) this.b;
        if (a52Var.o()) {
            i = a52Var.F3;
        } else {
            i = a52Var.E3;
        }
        if (i <= 0) {
            SharedPreferences e1 = pq7.e1();
            if (a52Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = e1.getInt(str, cn.M(200.0f));
        }
        int i3 = i + a52Var.W.e;
        if (z) {
            i3 += cn.M(200.0f);
        }
        int i4 = a52Var.k0;
        if (i4 > 0) {
            g14 i0 = a52Var.i0();
            if (i0 != null) {
                i2 = i0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(cn.M(100.0f), Math.min(i3, ((i4 - a52Var.W.c) - a52Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final boolean p0(eg2 eg2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void q0() {
        ((n83) this.b).d.invalidate();
    }

    @Override
    public final boolean r(long j, int i, int i2, int i3, iwb iwbVar) {
        ob1 ob1Var = (ob1) this.b;
        if (ob1Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= ob1Var.b.getChildCount()) {
                    break;
                }
                View childAt = ob1Var.b.getChildAt(i4);
                if (childAt instanceof lb1) {
                    lb1 lb1Var = (lb1) childAt;
                    if (lb1Var.n != null) {
                        for (int i5 = 0; i5 < lb1Var.n.size(); i5++) {
                            ArrayList arrayList = ((mb1) lb1Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = lb1Var.n.keyAt(i5);
                                ob1Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) lb1Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    iwbVar.c = imageReceiver;
                                    wg0 wg0Var = ob1Var.m0;
                                    if (wg0Var == null) {
                                        wg0Var = new wg0(this, (byte) 27);
                                        ob1Var.m0 = wg0Var;
                                    }
                                    iwbVar.e = wg0Var;
                                    iwbVar.a = lb1Var;
                                    iwbVar.g = ob1Var.fragmentView;
                                    iwbVar.h = cn.M(36.0f);
                                    iwbVar.i = ob1Var.fragmentView.getBottom();
                                    iwbVar.b = null;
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
    public final void r1(eg2 eg2Var, TLRPC.WebPage webPage, String str, boolean z) {
        m31.u(eg2Var.getContext(), str);
    }

    @Override
    public final String s(long j) {
        return null;
    }

    @Override
    public final boolean s0(eg2 eg2Var) {
        return false;
    }

    @Override
    public final void t(fi7 fi7Var) {
        m mVar = ((o) this.b).y0[0];
        if (mVar != null) {
            mVar.b.P0(true);
        }
    }

    @Override
    public final int t0() {
        return 0;
    }

    @Override
    public final boolean t1() {
        return false;
    }

    @Override
    public final void u(o1 o1Var) {
        j38.f(g71.m0((g71) this.b)).d(o1Var);
    }

    @Override
    public final mv6 u0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void v0(float f, int i) {
        vc2 vc2Var = (vc2) this.b;
        vc2Var.c.setLayerType(0, null);
        if (f == 0.0f && !vc2Var.S) {
            vc2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                vc2Var.I.setFocusableInTouchMode(false);
            }
        }
        j38.e().k(j38.m1, 512);
    }

    public final void v1(ko1 ko1Var) {
        ((i01) this.b).J0 = ko1Var;
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        ((vc2) this.b).q0(f);
    }

    @Override
    public final String w0() {
        return null;
    }

    public final void w1() {
        ((i01) this.b).show();
    }

    @Override
    public final void x(int i, int i2) {
        ((zo9) this.b).j(i, i2);
    }

    @Override
    public final boolean x0(long j) {
        return false;
    }

    @Override
    public final boolean y1(co coVar) {
        return false;
    }

    public final void z1(int i, Object obj, jca jcaVar) {
        op2 op2Var = (op2) this.b;
        op2Var.A(i, 3);
        jcaVar.g((p3) obj, op2Var.a);
        op2Var.A(i, 4);
    }

    @Override
    public final void R0() {
    }

    @Override
    public final void a1() {
    }

    @Override
    public final void a2() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void g2() {
    }

    @Override
    public final void h0() {
    }

    @Override
    public final void k0() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void q() {
    }

    @Override
    public final void x1() {
    }

    private final void m1(ArrayList arrayList) {
    }

    @Override
    public final void B0(TLRPC.User user) {
    }

    @Override
    public final void C0(eg2 eg2Var) {
    }

    @Override
    public final void E(eg2 eg2Var) {
    }

    @Override
    public final void E1(eg2 eg2Var) {
    }

    @Override
    public final void F0(boolean z) {
    }

    @Override
    public final void G1(eg2 eg2Var) {
    }

    @Override
    public final void K0(bw7 bw7Var) {
    }

    @Override
    public final void L0(eg2 eg2Var) {
    }

    @Override
    public final void M1(eg2 eg2Var) {
    }

    @Override
    public final void O(eg2 eg2Var) {
    }

    @Override
    public final void P0(eg2 eg2Var) {
    }

    @Override
    public final void Q(eg2 eg2Var) {
    }

    @Override
    public final void S(fi7 fi7Var) {
    }

    @Override
    public final void S0(eg2 eg2Var) {
    }

    @Override
    public final void U0(boolean z) {
    }

    @Override
    public final void V0(eg2 eg2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(eg2 eg2Var) {
    }

    @Override
    public final void Z(fi7 fi7Var) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void b2(eg2 eg2Var) {
    }

    @Override
    public final void c0(fi7 fi7Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void d1(eg2 eg2Var) {
    }

    @Override
    public final void g0(eg2 eg2Var) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void i2(eg2 eg2Var) {
    }

    @Override
    public final void j1(ci7 ci7Var) {
    }

    @Override
    public final void k(eg2 eg2Var) {
    }

    @Override
    public final void s1(eg2 eg2Var) {
    }

    @Override
    public final void y0(Object obj) {
    }

    @Override
    public final void z(eg2 eg2Var) {
    }

    @Override
    public final void A0(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void I0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void I1(String str, String str2) {
    }

    @Override
    public final void S1(eg2 eg2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void T(eg2 eg2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void U(eg2 eg2Var, ad8 ad8Var) {
    }

    @Override
    public final void e0(eg2 eg2Var, int i) {
    }

    @Override
    public final void h1(eg2 eg2Var, boolean z) {
    }

    @Override
    public final void j0(eg2 eg2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void o1(eg2 eg2Var, int i) {
    }

    @Override
    public final void r0(eg2 eg2Var, long j) {
    }

    @Override
    public final void u1(eg2 eg2Var, ht0 ht0Var) {
    }

    @Override
    public final void C1(eg2 eg2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void D(eg2 eg2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void H(eg2 eg2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void Z1(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void c1(eg2 eg2Var, float f, float f2) {
    }

    @Override
    public final void d2(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void l0(eg2 eg2Var, int i, int i2) {
    }

    @Override
    public final void p1(eg2 eg2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(eg2 eg2Var, float f, float f2) {
    }

    public fxd(Context context) {
        String e2;
        this.a = (byte) 0;
        qob a = qob.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(qob.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public fxd(op2 op2Var) {
        this.a = (byte) 22;
        Charset charset = l46.a;
        this.b = op2Var;
        op2Var.a = this;
    }

    public fxd(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        h46[] h46VarArr = new h46[(iArr.length / 2) + 1];
        this.b = h46VarArr;
        h46 h46Var = new h46(i, i2);
        int i3 = 0;
        h46VarArr[0] = h46Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((h46[]) this.b)[i4] = new h46(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public fxd(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fxd(TextView textView) {
        this.a = (byte) 29;
        this.b = new c64(textView);
    }

    public fxd(Context context, h8c h8cVar) {
        this.a = (byte) 12;
        i01 i01Var = new i01(1, h8cVar, context, false);
        this.b = i01Var;
        i01Var.E();
    }

    @Override
    public final void V(eg2 eg2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void n0(eg2 eg2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void o(eg2 eg2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(eg2 eg2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override
    public final void F(eg2 eg2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void T0(eg2 eg2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void Z0(eg2 eg2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void R1(eg2 eg2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void z0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void q1(fi7 fi7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}
