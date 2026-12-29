package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.util.Base64;
import android.util.SparseArray;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.EditText;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class oag implements bc1, ue6, sx2, do8, wd6, cua, f91, vob, id2, ak1, a42, yd5, ok, eef, p5a, y53, qh6, vk2 {
    public static oag b;
    public static final zz4 c = new zz4((byte) 1);
    public static final nki d = new nki((byte) 1);
    public final Object a;

    public oag(byte b2) {
        xli xliVar;
        pb7 pb7Var;
        switch (b2) {
            case 2:
                try {
                    xliVar = (xli) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    xliVar = d;
                }
                uli uliVar = new uli(nki.b, xliVar);
                Charset charset = yki.a;
                this.a = uliVar;
                return;
            case 25:
                this.a = new h39(e05.l, (byte) 4);
                return;
            case 27:
                this.a = new ConcurrentHashMap(16);
                return;
            default:
                x69 x69Var = x69.c;
                try {
                    pb7Var = (pb7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    pb7Var = c;
                }
                pb7[] pb7VarArr = {zz4.b, pb7Var};
                ?? obj = new Object();
                obj.a = pb7VarArr;
                Charset charset2 = qy5.a;
                this.a = obj;
                return;
        }
    }

    public static synchronized oag u1(Context context) {
        oag w1;
        synchronized (oag.class) {
            w1 = w1(context.getApplicationContext());
        }
        return w1;
    }

    public static synchronized oag w1(Context context) {
        oag oagVar;
        synchronized (oag.class) {
            oagVar = b;
            if (oagVar == null) {
                oagVar = new oag(context);
                b = oagVar;
            }
        }
        return oagVar;
    }

    @Override
    public final void A0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.a).T.drawChild(canvas, view, j);
    }

    @Override
    public final boolean A1(pd2 pd2Var, bxb bxbVar) {
        return false;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        i92 i92Var = (i92) this.a;
        i92Var.X(z, i, i2, 0L, false);
        be7 be7Var = i92Var.o0;
        if (be7Var != null) {
            be7Var.g();
            i92Var.o0 = null;
        }
    }

    @Override
    public final boolean C0(long j) {
        return false;
    }

    @Override
    public final void D(String str) {
        v8 v8Var = (v8) this.a;
        v8Var.finishFragment(false);
        jx3 jx3Var = v8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) jx3Var.b;
        String str2 = LaunchActivity.I1;
        ze zeVar = new ze(3, null, launchActivity);
        zeVar.m0 = false;
        zeVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        ?? tLMethod = new TLMethod();
        tLMethod.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(tLMethod, new j04(zeVar, (v8) jx3Var.c, (byte) 14));
    }

    @Override
    public final void D0(boolean z) {
        ((vof) this.a).setEditPillHidden(z);
    }

    @Override
    public final float E0() {
        return h50.d(9.66f, di0.h(ru0.h0((ru0) this.a).b), 0);
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final boolean F0(float f, float f2) {
        return ((tm3) this.a).i0.isInPreviewMode();
    }

    @Override
    public final long G(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        return 0L;
    }

    @Override
    public final void I(float f, float f2) {
        lr5 lr5Var;
        lr5Var = ((e) ((tm3) this.a).i0).parentLayout;
        ((ActionBarLayout) lr5Var).p();
    }

    @Override
    public final int I0() {
        return ru0.i0((ru0) this.a).d;
    }

    @Override
    public final boolean I1() {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final boolean J0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final void K0() {
        ((ke0) this.a).a.invalidate();
    }

    @Override
    public final boolean K1(nn nnVar) {
        return false;
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final void L0(RectF rectF) {
        ((vof) this.a).l(rectF);
    }

    @Override
    public final TextureView M() {
        return null;
    }

    @Override
    public final void M0() {
        t81 t81Var = (t81) this.a;
        x81 x81Var = t81Var.h0;
        if (x81Var != null && x81Var.j.size() > 0) {
            t81Var.h0.d();
            e81 e81Var = t81Var.Q;
            if (e81Var != null) {
                e81Var.f(false);
                t81Var.Q.e();
            }
        }
    }

    @Override
    public final boolean M1(pd2 pd2Var, k2d k2dVar) {
        return false;
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final void O0(int i, int i2) {
        ((gh9) this.a).n(i, i2, null);
    }

    @Override
    public final int P(pd2 pd2Var) {
        return 0;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final void R0(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        yv1 yv1Var = (yv1) ((w22) this.a).n1;
        if (yv1Var.y5()) {
            mha b2 = mha.b(tL_userContact_old2, yv1Var.q6, yv1Var.K5, yv1Var.q4, null, null, z, i, 0);
            b2.K = yv1Var.h7();
            b2.Q = 0L;
            b2.L = false;
            b2.S = j;
            b2.T = yv1Var.t7();
            b2.V = yv1Var.D5;
            yv1Var.getSendMessagesHelper().q0(b2);
            yv1Var.K4();
        }
    }

    @Override
    public final go8 R1() {
        return null;
    }

    @Override
    public final boolean T(String str, ub1 ub1Var) {
        return false;
    }

    @Override
    public final boolean T1(long j) {
        return false;
    }

    @Override
    public final boolean U() {
        return true;
    }

    @Override
    public final boolean U0(pd2 pd2Var, gvc gvcVar) {
        return false;
    }

    @Override
    public final List V(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final String W0(pd2 pd2Var) {
        return null;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final sp6 X0() {
        return null;
    }

    @Override
    public final boolean X1(dc7 dc7Var) {
        return true;
    }

    @Override
    public final CharacterStyle Y(pd2 pd2Var) {
        return null;
    }

    @Override
    public final void Z(int i, int i2) {
        ((gh9) this.a).p(i, i2);
    }

    @Override
    public final View Z0() {
        return (vof) this.a;
    }

    @Override
    public final boolean Z1(pd2 pd2Var) {
        return false;
    }

    @Override
    public final void a(m81 m81Var, w81 w81Var, boolean z) {
        HashSet hashSet;
        int i;
        t81 t81Var = (t81) this.a;
        if (m81Var != null) {
            if (t81Var.h0.j.size() <= 0 && !z) {
                if (t81Var.K > 0 && t81Var.getParentActivity() != null) {
                    m81Var.getClass();
                    x81 x81Var = new x81(true);
                    SparseArray sparseArray = m81Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = x81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((n81) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((n81) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = x81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((n81) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = x81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((n81) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = x81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((n81) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = x81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((w81) arrayList.get(i2));
                        if (((w81) arrayList.get(i2)).d == 0) {
                            x81Var.r += ((w81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            x81Var.s += ((w81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((w81) arrayList2.get(i3));
                        x81Var.t += ((w81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((w81) arrayList3.get(i4));
                        x81Var.u += ((w81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((w81) arrayList4.get(i5));
                        x81Var.v += ((w81) arrayList4.get(i5)).c;
                    }
                    x81Var.m = true;
                    x81Var.n = true;
                    x81Var.o = true;
                    x81Var.p = true;
                    x81Var.q = true;
                    Collections.sort(arrayList, new ua((byte) 14));
                    Collections.sort(arrayList2, new ua((byte) 14));
                    Collections.sort(arrayList3, new ua((byte) 14));
                    Collections.sort(arrayList4, new ua((byte) 14));
                    Collections.sort(x81Var.h, new ua((byte) 14));
                    oi3 oi3Var = new oi3(t81Var, m81Var, x81Var, new c57(t81Var, m81Var, false, (byte) 11));
                    t81Var.d0 = oi3Var;
                    t81Var.showDialog(oi3Var);
                    return;
                }
                return;
            }
            x81 x81Var2 = t81Var.h0;
            HashSet hashSet2 = x81Var2.j;
            HashSet hashSet3 = x81Var2.l;
            long j = m81Var.a;
            SparseArray sparseArray2 = m81Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((n81) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        w81 w81Var2 = (w81) obj5;
                        if (hashSet2.add(w81Var2)) {
                            x81Var2.k += w81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((n81) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        w81 w81Var3 = (w81) obj6;
                        if (hashSet2.remove(w81Var3)) {
                            x81Var2.k -= w81Var3.c;
                        }
                    }
                }
            }
            x81Var2.c();
            t81Var.Q.e();
            t81Var.F0();
        } else if (w81Var != null) {
            t81Var.h0.i(w81Var);
            t81Var.Q.e();
            t81Var.F0();
        }
    }

    @Override
    public final boolean a0() {
        return false;
    }

    @Override
    public final boolean a1(pd2 pd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void clear() {
        ((t81) this.a).q0();
    }

    @Override
    public final int d(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.a).b1(view);
    }

    @Override
    public final void e() {
        j83 j83Var = (j83) this.a;
        j83Var.F.e();
        IOException iOException = j83Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final void f(int i, int i2) {
        ((gh9) this.a).j(i, i2);
    }

    @Override
    public final int g(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final boolean g2(int i) {
        return false;
    }

    @Override
    public final long getLongPressDuration() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override
    public final void h(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
        ((ChatAttachAlertPhotoLayout) this.a).i0.k(canvas, f, f2, f3, f4, z);
    }

    @Override
    public final boolean h0(pd2 pd2Var, boolean z) {
        return false;
    }

    public final defpackage.ac3 h1(defpackage.tm4 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oag.h1(tm4):ac3");
    }

    @Override
    public final boolean h2(pd2 pd2Var, dc7 dc7Var) {
        return false;
    }

    @Override
    public final void i(dc7 dc7Var) {
        k kVar = ((l) this.a).y0[0];
        if (kVar != null) {
            kVar.b.P0(true);
        }
    }

    @Override
    public final void invalidate() {
        ((pd2) ((gd2) this.a).b).invalidate();
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final int k0() {
        return nm.M(16.0f);
    }

    @Override
    public final zje k2() {
        return null;
    }

    @Override
    public final int l() {
        return ((ChatAttachAlertPhotoLayout) this.a).d.i4;
    }

    public final void l1(int i, Object obj, e4a e4aVar) {
        sm2 sm2Var = (sm2) this.a;
        sm2Var.A(i, 3);
        e4aVar.g((p3) obj, sm2Var.a);
        sm2Var.A(i, 4);
    }

    @Override
    public final void m0() {
        ((j53) this.a).d.invalidate();
    }

    @Override
    public final boolean m1(pd2 pd2Var, gvc gvcVar, boolean z) {
        return false;
    }

    @Override
    public final void n() {
        a.t();
        boolean z = z21.a;
        a.q();
        f21.u(((ih1) this.a).n.getParentActivity(), z21.g);
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final int o0() {
        return 1;
    }

    @Override
    public final boolean o1(dc7 dc7Var) {
        return oq1.a(dc7Var);
    }

    @Override
    public final void p0(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((yv1) ((w22) this.a).n1).Mb(arrayList, str, z, i, j, z2);
    }

    @Override
    public final boolean p1(pd2 pd2Var, int i) {
        return false;
    }

    @Override
    public final void q(int i) {
        nm.h3(new wa2(this, (byte) 7));
    }

    @Override
    public final String q0() {
        return null;
    }

    @Override
    public final boolean q1(int i) {
        return true;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final sp6 t0() {
        return null;
    }

    @Override
    public final boolean v0(pd2 pd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    public final synchronized void v1() {
        teb tebVar = (teb) this.a;
        ReentrantLock reentrantLock = tebVar.a;
        reentrantLock.lock();
        tebVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final String w(long j) {
        return null;
    }

    @Override
    public final void x(boolean z) {
        fo0 fo0Var = ((ru0) this.a).s;
        if (fo0Var != null) {
            fo0Var.a(z, true);
        }
    }

    @Override
    public final boolean x0(pd2 pd2Var) {
        return false;
    }

    @Override
    public final boolean y(float f) {
        return false;
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final void z0(int i, int i2) {
        ((gh9) this.a).q(i, i2);
    }

    @Override
    public final void z1(pd2 pd2Var, d5d d5dVar, String str, boolean z) {
        f21.u(pd2Var.getContext(), str);
    }

    @Override
    public final void B() {
    }

    @Override
    public final void J1() {
    }

    @Override
    public final void b() {
    }

    @Override
    public final void b1() {
    }

    @Override
    public final void d2() {
    }

    @Override
    public final void dismiss() {
    }

    @Override
    public final void i0() {
    }

    @Override
    public final void i1() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void A(pd2 pd2Var) {
    }

    @Override
    public final void B0(boolean z) {
    }

    @Override
    public final void D1(pd2 pd2Var) {
    }

    @Override
    public final void F(pd2 pd2Var) {
    }

    @Override
    public final void H0(pd2 pd2Var) {
    }

    @Override
    public final void H1(ArrayList arrayList) {
    }

    @Override
    public final void N0(yp7 yp7Var) {
    }

    @Override
    public final void O(pd2 pd2Var) {
    }

    @Override
    public final void P1(pd2 pd2Var) {
    }

    @Override
    public final void Q(pd2 pd2Var) {
    }

    @Override
    public final void Q0(boolean z) {
    }

    @Override
    public final void Q1(pd2 pd2Var) {
    }

    @Override
    public final void S(dc7 dc7Var) {
    }

    @Override
    public final void S0(pd2 pd2Var) {
    }

    @Override
    public final void V1(pd2 pd2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void Y0(pd2 pd2Var) {
    }

    @Override
    public final void c0(dc7 dc7Var) {
    }

    @Override
    public final void c1(pd2 pd2Var) {
    }

    @Override
    public final void d0(String str) {
    }

    @Override
    public final void e1(pd2 pd2Var) {
    }

    @Override
    public final void e2(pd2 pd2Var) {
    }

    @Override
    public final void f0(dc7 dc7Var) {
    }

    @Override
    public final void f1(pd2 pd2Var) {
    }

    @Override
    public final void g0(pd2 pd2Var) {
    }

    @Override
    public final void k1(pd2 pd2Var) {
    }

    @Override
    public final void l2(pd2 pd2Var) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void p(pd2 pd2Var) {
    }

    @Override
    public final void t1(zb7 zb7Var) {
    }

    @Override
    public final void G0(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void G1(pd2 pd2Var, es0 es0Var) {
    }

    @Override
    public final void P0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void S1(String str, String str2) {
    }

    @Override
    public final void Y1(pd2 pd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void e0(pd2 pd2Var, int i) {
    }

    @Override
    public final void j0(pd2 pd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void s1(pd2 pd2Var, boolean z) {
    }

    @Override
    public final void u(pd2 pd2Var, whc whcVar) {
    }

    @Override
    public final void u0(pd2 pd2Var, f18 f18Var) {
    }

    @Override
    public final void w0(pd2 pd2Var, long j) {
    }

    @Override
    public final void x1(pd2 pd2Var, int i) {
    }

    @Override
    public final void E(pd2 pd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(pd2 pd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void O1(pd2 pd2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void b2(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void f2(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(pd2 pd2Var, float f, float f2) {
    }

    @Override
    public final void k(View view, float f, float f2) {
    }

    @Override
    public final void l0(pd2 pd2Var, int i, int i2) {
    }

    @Override
    public final void r1(View view, float f, float f2) {
    }

    @Override
    public final void v(View view, float f, float f2) {
    }

    @Override
    public final void y1(pd2 pd2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(pd2 pd2Var, float f, float f2) {
    }

    public oag(pr5 pr5Var) {
        ryh.h(pr5Var);
        this.a = pr5Var;
    }

    public oag(Context context) {
        String e;
        teb a = teb.a(context);
        this.a = a;
        a.b();
        String e2 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e2) || (e = a.e(teb.f("googleSignInOptions", e2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e);
        } catch (JSONException unused) {
        }
    }

    public oag(sm2 sm2Var) {
        Charset charset = qy5.a;
        this.a = sm2Var;
        sm2Var.a = this;
    }

    public oag(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    public oag(Object obj) {
        this.a = obj;
    }

    public oag(EditText editText) {
        this.a = new ey3(editText);
    }

    @Override
    public final void V0(pd2 pd2Var, k2d k2dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(pd2 pd2Var, k2d k2dVar, float f, float f2) {
    }

    @Override
    public final void r(pd2 pd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void r0(pd2 pd2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void H(pd2 pd2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void d1(pd2 pd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void g1(pd2 pd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void b0(pd2 pd2Var, bxb bxbVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void B1(dc7 dc7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
