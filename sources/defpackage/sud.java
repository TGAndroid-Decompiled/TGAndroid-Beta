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
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;
import org.telegram.ui.o;
public final class sud implements pc1, sj6, qz2, nt8, m58, rba, x32, gub, oe1, ve2, ck, xz3, ch5, df4, hca, y73, qm6 {
    public static sud c;
    public static final a35 d = new a35((byte) 1);
    public static final t4g e = new t4g((byte) 1);
    public final byte a;
    public final Object b;

    public sud(byte b) {
        d6g d6gVar;
        fg7 fg7Var;
        this.a = b;
        switch (b) {
            case 2:
                try {
                    d6gVar = (d6g) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    d6gVar = e;
                }
                a6g a6gVar = new a6g(t4g.b, d6gVar);
                Charset charset = e5g.a;
                this.b = a6gVar;
                return;
            case 7:
                this.b = new AtomicInteger(0);
                return;
            case 25:
                this.b = new d99(f35.l, (byte) 4);
                return;
            case 27:
                this.b = new ConcurrentHashMap(16);
                return;
            default:
                oc9 oc9Var = oc9.c;
                try {
                    fg7Var = (fg7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    fg7Var = d;
                }
                fg7[] fg7VarArr = {a35.b, fg7Var};
                ?? obj = new Object();
                obj.a = fg7VarArr;
                Charset charset2 = e36.a;
                this.b = obj;
                return;
        }
    }

    public static synchronized sud A1(Context context) {
        sud sudVar;
        synchronized (sud.class) {
            sudVar = c;
            if (sudVar == null) {
                sudVar = new sud(context);
                c = sudVar;
            }
        }
        return sudVar;
    }

    public static sud g0(int i) {
        boolean z;
        Point point = cm.q;
        int i2 = (int) (point.x * 0.5f);
        int i3 = (int) (point.y * 0.5f);
        if (i2 == i3) {
            return new sud(i2, i3, new int[0]);
        }
        if (i == 3) {
            return new sud(i2, i3, new int[]{i3, i2});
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
            return new sud(i2, i3, new int[0]);
        }
        return new sud(i3, i2, new int[0]);
    }

    public static synchronized sud o1(Context context) {
        sud A1;
        synchronized (sud.class) {
            A1 = A1(context.getApplicationContext());
        }
        return A1;
    }

    @Override
    public final boolean A(bf2 bf2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override
    public final cu6 A0() {
        byte b = this.a;
        return null;
    }

    @Override
    public final void B(int i, int i2, boolean z) {
        ((ey1) this.b).a(Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2));
    }

    @Override
    public final boolean B1(int i) {
        switch (this.a) {
            case 21:
                return true;
            default:
                if (i == ((wda) this.b).h0) {
                    return true;
                }
                return false;
        }
    }

    @Override
    public final void C(String str) {
        x8 x8Var = (x8) this.b;
        x8Var.finishFragment(false);
        p34 p34Var = x8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) p34Var.b;
        String str2 = LaunchActivity.G1;
        ee eeVar = new ee(3, null, launchActivity);
        eeVar.m0 = false;
        eeVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        TLRPC.TL_auth_acceptLoginToken tL_auth_acceptLoginToken = new TLRPC.TL_auth_acceptLoginToken();
        tL_auth_acceptLoginToken.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(tL_auth_acceptLoginToken, new i24(eeVar, (x8) p34Var.c, (byte) 13));
    }

    @Override
    public final void E0(int i, int i2) {
        ((gn9) this.b).q(i, i2);
    }

    @Override
    public final boolean F() {
        return false;
    }

    public final int G(boolean z) {
        int i;
        int i2;
        String str;
        d42 d42Var = (d42) this.b;
        if (d42Var.o()) {
            i = d42Var.F3;
        } else {
            i = d42Var.E3;
        }
        if (i <= 0) {
            SharedPreferences d1 = ep7.d1();
            if (d42Var.o()) {
                str = "kbd_height_land3";
            } else {
                str = "kbd_height";
            }
            i = d1.getInt(str, cm.M(200.0f));
        }
        int i3 = i + d42Var.W.e;
        if (z) {
            i3 += cm.M(200.0f);
        }
        int i4 = d42Var.k0;
        if (i4 > 0) {
            yz3 i0 = d42Var.i0();
            if (i0 != null) {
                i2 = i0.getMeasuredHeight();
            } else {
                i2 = 0;
            }
            return Math.max(cm.M(100.0f), Math.min(i3, ((i4 - d42Var.W.c) - d42Var.N0()) - i2));
        }
        return i3;
    }

    @Override
    public final boolean H0(bf2 bf2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override
    public final qt8 H1() {
        return null;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final boolean J0() {
        return false;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void K0(int i, int i2) {
        ((gn9) this.b).n(i, i2, null);
    }

    @Override
    public final boolean K1(long j) {
        return false;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        ((ub2) this.b).q0(f);
    }

    @Override
    public final boolean M(String str, ic1 ic1Var) {
        return false;
    }

    @Override
    public final TextureView N() {
        return null;
    }

    @Override
    public final void O(int i, int i2) {
        ((gn9) this.b).p(i, i2);
    }

    @Override
    public final String O0() {
        return null;
    }

    @Override
    public final boolean O1(ug7 ug7Var) {
        return true;
    }

    @Override
    public final int P() {
        return 0;
    }

    @Override
    public final String P0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final int R(bf2 bf2Var) {
        return 0;
    }

    @Override
    public final boolean R0(bf2 bf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean R1(bf2 bf2Var, TLRPC.User user) {
        return false;
    }

    @Override
    public final jx1 T() {
        return null;
    }

    @Override
    public final boolean U1(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean V0(int i, View view) {
        return false;
    }

    @Override
    public final void V1(ArrayList arrayList) {
        boolean z;
        switch (this.a) {
            case 21:
                return;
            default:
                wda wdaVar = (wda) this.b;
                for (int i = 0; i < arrayList.size(); i++) {
                    wdaVar.N.add(((gca) arrayList.get(i)).a);
                }
                ko3 ko3Var = wdaVar.Y;
                if (ko3Var != null) {
                    if (wdaVar.H0 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ko3Var.d(z, false);
                }
                wdaVar.f();
                return;
        }
    }

    @Override
    public final boolean Z() {
        return false;
    }

    @Override
    public final CharacterStyle a0(bf2 bf2Var) {
        return null;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final void b0(long j, int i, hl8 hl8Var) {
        pa1 pa1Var = (pa1) this.b;
        if (pa1Var.b == null) {
            hl8Var.run();
        }
        pa1Var.b.post(hl8Var);
    }

    @Override
    public final void b1(Object obj) {
        CharSequence charSequence = (CharSequence) obj;
        wk0 wk0Var = (wk0) this.b;
        if (charSequence != null) {
            if (wk0Var.S()) {
                wk0Var.X(charSequence);
            }
            hl0 hl0Var = wk0Var.p0;
            ew7 ew7Var = hl0Var.q;
            if (ew7Var == null) {
                ew7Var = new ew7();
                hl0Var.q = ew7Var;
            }
            hl0.f(ew7Var, null);
        }
    }

    @Override
    public final boolean b2(int i) {
        return false;
    }

    @Override
    public final int c(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.b).b1(view);
    }

    @Override
    public final boolean c0() {
        return false;
    }

    @Override
    public final cu6 c1() {
        byte b = this.a;
        return null;
    }

    @Override
    public final boolean c2(bf2 bf2Var, ug7 ug7Var) {
        return false;
    }

    @Override
    public final void d(int i, boolean z) {
        kq0 kq0Var = ((dq0) this.b).d;
        kq0Var.h0 = i;
        kq0Var.R0(true);
    }

    public final void d1() {
        ((jz0) this.b).q0 = false;
    }

    public final void e1(mn1 mn1Var) {
        ((jz0) this.b).J0 = mn1Var;
    }

    @Override
    public final l4c e2() {
        return null;
    }

    @Override
    public final void f(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.b).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override
    public final void g() {
        ja3 ja3Var = (ja3) this.b;
        ja3Var.F.g();
        IOException iOException = ja3Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        return true;
    }

    @Override
    public final boolean i1(ug7 ug7Var) {
        return fr1.a(ug7Var);
    }

    @Override
    public final int j() {
        return ((ChatAttachAlertPhotoLayout) this.b).d.i4;
    }

    @Override
    public final boolean j0(bf2 bf2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(bf2 bf2Var, int i) {
        return false;
    }

    @Override
    public final void k() {
        a.t();
        boolean z = g31.a;
        a.q();
        l21.u(((zh1) this.b).n.getParentActivity(), g31.g);
    }

    @Override
    public final void l(ug7 ug7Var) {
        m mVar = ((o) this.b).y0[0];
        if (mVar != null) {
            mVar.b.O0(true);
        }
    }

    @Override
    public final boolean m0(bf2 bf2Var, TLRPC.Chat chat) {
        return false;
    }

    public final void m1() {
        ((jz0) this.b).show();
    }

    @Override
    public final int n() {
        return cm.M(16.0f);
    }

    public final void n1(int i, Object obj, vaa vaaVar) {
        mo2 mo2Var = (mo2) this.b;
        mo2Var.A(i, 3);
        vaaVar.g((p3) obj, mo2Var.a);
        mo2Var.A(i, 4);
    }

    @Override
    public final void o(int i) {
        boolean z;
        switch (this.a) {
            case 21:
                cm.f3(new og2(this, (byte) 4));
                return;
            default:
                wda wdaVar = (wda) this.b;
                wdaVar.H0--;
                wdaVar.i0 = i;
                if (wdaVar.j0 != i) {
                    wdaVar.s.clear();
                }
                if (wdaVar.k0 != i) {
                    wdaVar.M.clear();
                }
                wdaVar.R = true;
                ko3 ko3Var = wdaVar.Y;
                if (ko3Var != null) {
                    if (wdaVar.H0 > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ko3Var.d(z, true);
                }
                wdaVar.f();
                ko3 ko3Var2 = wdaVar.Y;
                if (ko3Var2 != null) {
                    ko3Var2.c();
                    return;
                }
                return;
        }
    }

    @Override
    public final void q(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.b).T.drawChild(canvas, view, j);
    }

    @Override
    public final boolean q0(bf2 bf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override
    public final void r0() {
        ((j73) this.b).d.invalidate();
    }

    @Override
    public final boolean s(long j, int i, int i2, int i3, hub hubVar) {
        pa1 pa1Var = (pa1) this.b;
        if (pa1Var.b != null) {
            int i4 = 0;
            while (true) {
                if (i4 >= pa1Var.b.getChildCount()) {
                    break;
                }
                View childAt = pa1Var.b.getChildAt(i4);
                if (childAt instanceof ma1) {
                    ma1 ma1Var = (ma1) childAt;
                    if (ma1Var.n != null) {
                        for (int i5 = 0; i5 < ma1Var.n.size(); i5++) {
                            ArrayList arrayList = ((na1) ma1Var.n.valueAt(i5)).b;
                            if (arrayList != null && arrayList.contains(Integer.valueOf(i2))) {
                                int keyAt = ma1Var.n.keyAt(i5);
                                pa1Var.l0 = keyAt;
                                ImageReceiver imageReceiver = (ImageReceiver) ma1Var.r.get(keyAt);
                                if (imageReceiver != null) {
                                    hubVar.c = imageReceiver;
                                    xh0 xh0Var = pa1Var.m0;
                                    if (xh0Var == null) {
                                        xh0Var = new xh0(this, (byte) 25);
                                        pa1Var.m0 = xh0Var;
                                    }
                                    hubVar.e = xh0Var;
                                    hubVar.a = ma1Var;
                                    hubVar.g = pa1Var.fragmentView;
                                    hubVar.h = cm.M(36.0f);
                                    hubVar.i = pa1Var.fragmentView.getBottom();
                                    hubVar.b = null;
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
    public final void s1(bf2 bf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        l21.u(bf2Var.getContext(), str);
    }

    @Override
    public final String t(long j) {
        return null;
    }

    @Override
    public final void u(o1 o1Var) {
        v18.f(g61.m0((g61) this.b)).d(o1Var);
    }

    @Override
    public final boolean u0(bf2 bf2Var) {
        return false;
    }

    @Override
    public final boolean u1() {
        return false;
    }

    @Override
    public final int v0() {
        return 0;
    }

    public final defpackage.ae3 w(defpackage.pp4 r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sud.w(pp4):ae3");
    }

    public final synchronized void w1() {
        tmb tmbVar = (tmb) this.b;
        ReentrantLock reentrantLock = tmbVar.a;
        reentrantLock.lock();
        tmbVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final void x(int i, int i2) {
        ((gn9) this.b).j(i, i2);
    }

    @Override
    public final boolean y0(long j) {
        return false;
    }

    @Override
    public final void z0(float f, int i) {
        ub2 ub2Var = (ub2) this.b;
        ub2Var.c.setLayerType(0, null);
        if (f == 0.0f && !ub2Var.S) {
            ub2Var.c.setVisibility(4);
            if (Build.MODEL.toLowerCase().startsWith("zte") && Build.VERSION.SDK_INT <= 28) {
                ub2Var.I.setFocusableInTouchMode(false);
            }
        }
        v18.e().k(v18.m1, 512);
    }

    @Override
    public final boolean z1(cn cnVar) {
        return false;
    }

    @Override
    public final void S0() {
    }

    @Override
    public final void X0() {
    }

    @Override
    public final void X1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void e() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void p0() {
    }

    @Override
    public final void r() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void y1() {
    }

    private final void Z0(ArrayList arrayList) {
    }

    @Override
    public final void C0(TLRPC.User user) {
    }

    @Override
    public final void D0(bf2 bf2Var) {
    }

    @Override
    public final void E(bf2 bf2Var) {
    }

    @Override
    public final void E1(bf2 bf2Var) {
    }

    @Override
    public final void F0(boolean z) {
    }

    @Override
    public final void G1(bf2 bf2Var) {
    }

    @Override
    public final void L0(bf2 bf2Var) {
    }

    @Override
    public final void M1(bf2 bf2Var) {
    }

    @Override
    public final void N0(boolean z) {
    }

    @Override
    public final void Q(bf2 bf2Var) {
    }

    @Override
    public final void Q0(bf2 bf2Var) {
    }

    @Override
    public final void S(bf2 bf2Var) {
    }

    @Override
    public final void T0(bf2 bf2Var) {
    }

    @Override
    public final void U(ug7 ug7Var) {
    }

    @Override
    public final void W0(bf2 bf2Var) {
    }

    @Override
    public final void Y(int i) {
    }

    @Override
    public final void Y0(bf2 bf2Var) {
    }

    @Override
    public final void Y1(bf2 bf2Var) {
    }

    @Override
    public final void a(float f) {
    }

    @Override
    public final void d0(ug7 ug7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void f2(bf2 bf2Var) {
    }

    @Override
    public final void g1(bf2 bf2Var) {
    }

    @Override
    public final void h(boolean z) {
    }

    @Override
    public final void h0(bf2 bf2Var) {
    }

    @Override
    public final void i0(ug7 ug7Var) {
    }

    @Override
    public final void l1(rg7 rg7Var) {
    }

    @Override
    public final void m(bf2 bf2Var) {
    }

    @Override
    public final void t1(bf2 bf2Var) {
    }

    @Override
    public final void w0(Object obj) {
    }

    @Override
    public final void x1(pu7 pu7Var) {
    }

    @Override
    public final void z(bf2 bf2Var) {
    }

    @Override
    public final void B0(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void I0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void J1(String str, String str2) {
    }

    @Override
    public final void Q1(bf2 bf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void V(bf2 bf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override
    public final void W(bf2 bf2Var, lb8 lb8Var) {
    }

    @Override
    public final void f0(bf2 bf2Var, int i) {
    }

    @Override
    public final void k0(bf2 bf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void k1(bf2 bf2Var, boolean z) {
    }

    @Override
    public final void p1(bf2 bf2Var, int i) {
    }

    @Override
    public final void t0(bf2 bf2Var, long j) {
    }

    @Override
    public final void v1(bf2 bf2Var, hs0 hs0Var) {
    }

    @Override
    public final void D(bf2 bf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void D1(bf2 bf2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(bf2 bf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void M0(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void W1(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void a2(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void f1(bf2 bf2Var, float f, float f2) {
    }

    @Override
    public final void l0(bf2 bf2Var, int i, int i2) {
    }

    @Override
    public final void q1(bf2 bf2Var, boolean z, boolean z2) {
    }

    @Override
    public final void v(bf2 bf2Var, float f, float f2) {
    }

    public sud(Context context) {
        String e2;
        this.a = (byte) 0;
        tmb a = tmb.a(context);
        this.b = a;
        a.b();
        String e3 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e3) || (e2 = a.e(tmb.f("googleSignInOptions", e3))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e2);
        } catch (JSONException unused) {
        }
    }

    public sud(mo2 mo2Var) {
        this.a = (byte) 22;
        Charset charset = e36.a;
        this.b = mo2Var;
        mo2Var.a = this;
    }

    public sud(int i, int i2, int[] iArr) {
        this.a = (byte) 9;
        a36[] a36VarArr = new a36[(iArr.length / 2) + 1];
        this.b = a36VarArr;
        a36 a36Var = new a36(i, i2);
        int i3 = 0;
        a36VarArr[0] = a36Var;
        while (i3 < iArr.length / 2) {
            int i4 = i3 + 1;
            int i5 = i3 << 1;
            ((a36[]) this.b)[i4] = new a36(iArr[i5], iArr[i5 + 1]);
            i3 = i4;
        }
    }

    public sud(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public sud(TextView textView) {
        this.a = (byte) 29;
        this.b = new v44(textView);
    }

    @Override
    public final void X(bf2 bf2Var, TLRPC.User user, float f, float f2) {
    }

    @Override
    public final void o0(bf2 bf2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void p(bf2 bf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void y(bf2 bf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    public sud(Context context, f6c f6cVar) {
        this.a = (byte) 12;
        jz0 jz0Var = new jz0(1, f6cVar, context, false);
        this.b = jz0Var;
        jz0Var.D();
    }

    @Override
    public final void H(bf2 bf2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void U0(bf2 bf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void a1(bf2 bf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void P1(bf2 bf2Var, TLRPC.Chat chat, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void G0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    @Override
    public final void r1(ug7 ug7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }

    @Override
    public final void x0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
