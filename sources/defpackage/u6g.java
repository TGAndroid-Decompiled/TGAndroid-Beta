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
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.k;
import org.telegram.ui.l;
public final class u6g implements ac1, qe6, qx2, lm8, sd6, jsa, e91, nmb, hd2, zj1, z32, wd5, ok, iaf, u3a, x53, mh6, uk2 {
    public static u6g b;
    public static final yz4 c = new yz4((byte) 1);
    public static final tgi d = new tgi((byte) 1);
    public final Object a;

    public u6g(byte b2) {
        dii diiVar;
        ja7 ja7Var;
        switch (b2) {
            case 2:
                try {
                    diiVar = (dii) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    diiVar = d;
                }
                aii aiiVar = new aii(tgi.b, diiVar);
                Charset charset = ehi.a;
                this.a = aiiVar;
                return;
            case 25:
                this.a = new q19(d05.l, (byte) 4);
                return;
            case 27:
                this.a = new ConcurrentHashMap(16);
                return;
            default:
                f59 f59Var = f59.c;
                try {
                    ja7Var = (ja7) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused2) {
                    ja7Var = c;
                }
                ja7[] ja7VarArr = {yz4.b, ja7Var};
                ?? obj = new Object();
                obj.a = ja7VarArr;
                Charset charset2 = py5.a;
                this.a = obj;
                return;
        }
    }

    public static synchronized u6g q1(Context context) {
        u6g v1;
        synchronized (u6g.class) {
            v1 = v1(context.getApplicationContext());
        }
        return v1;
    }

    public static synchronized u6g v1(Context context) {
        u6g u6gVar;
        synchronized (u6g.class) {
            u6gVar = b;
            if (u6gVar == null) {
                u6gVar = new u6g(context);
                b = u6gVar;
            }
        }
        return u6gVar;
    }

    @Override
    public final float A0() {
        return h50.d(9.66f, di0.h(ru0.h0((ru0) this.a).b), 0);
    }

    @Override
    public final boolean A1(od2 od2Var, tub tubVar) {
        return false;
    }

    @Override
    public final String B0() {
        return null;
    }

    @Override
    public final void C(int i, int i2, boolean z) {
        h92 h92Var = (h92) this.a;
        h92Var.W(z, i, i2, 0L, false);
        vc7 vc7Var = h92Var.o0;
        if (vc7Var != null) {
            vc7Var.g();
            h92Var.o0 = null;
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
        ix3 ix3Var = v8Var.y;
        LaunchActivity launchActivity = (LaunchActivity) ix3Var.b;
        String str2 = LaunchActivity.I1;
        ze zeVar = new ze(3, null, launchActivity);
        zeVar.m0 = false;
        zeVar.show();
        byte[] decode = Base64.decode(str.substring(17), 8);
        ?? tLMethod = new TLMethod();
        tLMethod.token = decode;
        ConnectionsManager.getInstance(launchActivity.S).sendRequest(tLMethod, new i04(zeVar, (v8) ix3Var.c, (byte) 14));
    }

    @Override
    public final void D0(boolean z) {
        ((blf) this.a).setEditPillHidden(z);
    }

    @Override
    public final boolean E0(float f, float f2) {
        return ((sm3) this.a).i0.isInPreviewMode();
    }

    @Override
    public final boolean E1() {
        return false;
    }

    @Override
    public final int F0() {
        return ru0.i0((ru0) this.a).d;
    }

    @Override
    public final long G(int i) {
        boolean z;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        return 0L;
    }

    @Override
    public final boolean H1() {
        return false;
    }

    @Override
    public final void I(float f, float f2) {
        ((ActionBarLayout) zm3.q1(((sm3) this.a).i0)).p();
    }

    @Override
    public final boolean I0(View view, float f, float f2) {
        return false;
    }

    @Override
    public final boolean J() {
        return false;
    }

    @Override
    public final void J0() {
        ((ke0) this.a).a.invalidate();
    }

    @Override
    public final boolean J1(nn nnVar) {
        return false;
    }

    @Override
    public final void K0(RectF rectF) {
        ((blf) this.a).l(rectF);
    }

    @Override
    public final boolean L() {
        return false;
    }

    @Override
    public final xo6 L0() {
        return null;
    }

    @Override
    public final boolean L1(od2 od2Var, qzc qzcVar) {
        return false;
    }

    @Override
    public final TextureView M() {
        return null;
    }

    @Override
    public final void M0() {
        s81 s81Var = (s81) this.a;
        w81 w81Var = s81Var.h0;
        if (w81Var != null && w81Var.j.size() > 0) {
            s81Var.h0.d();
            d81 d81Var = s81Var.Q;
            if (d81Var != null) {
                d81Var.f(false);
                s81Var.Q.e();
            }
        }
    }

    @Override
    public final int N() {
        return 0;
    }

    @Override
    public final void O0(int i, int i2) {
        ((of9) this.a).n(i, i2, null);
    }

    @Override
    public final int P(od2 od2Var) {
        return 0;
    }

    @Override
    public final om8 Q1() {
        return null;
    }

    @Override
    public final hw1 R() {
        return null;
    }

    @Override
    public final void R0(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        yv1 yv1Var = (yv1) ((v22) this.a).n1;
        if (yv1Var.y5()) {
            tfa b2 = tfa.b(tL_userContact_old2, yv1Var.q6, yv1Var.K5, yv1Var.q4, null, null, z, i, 0);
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
    public final List S(long j) {
        if (j >= 0) {
            return (List) this.a;
        }
        return Collections.EMPTY_LIST;
    }

    @Override
    public final boolean S1(long j) {
        return false;
    }

    @Override
    public final boolean U(String str, tb1 tb1Var) {
        return false;
    }

    @Override
    public final boolean U0(od2 od2Var, nsc nscVar) {
        return false;
    }

    @Override
    public final boolean V() {
        return true;
    }

    @Override
    public final void W(int i, int i2) {
        ((of9) this.a).p(i, i2);
    }

    @Override
    public final String W0(od2 od2Var) {
        return null;
    }

    @Override
    public final View X0() {
        return (blf) this.a;
    }

    @Override
    public final boolean X1(xa7 xa7Var) {
        return true;
    }

    @Override
    public final boolean Y() {
        return false;
    }

    @Override
    public final CharacterStyle Z(od2 od2Var) {
        return null;
    }

    public final defpackage.zb3 Z0(defpackage.sm4 r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6g.Z0(sm4):zb3");
    }

    @Override
    public final boolean Z1(od2 od2Var) {
        return false;
    }

    @Override
    public final void a(l81 l81Var, v81 v81Var, boolean z) {
        HashSet hashSet;
        int i;
        s81 s81Var = (s81) this.a;
        if (l81Var != null) {
            if (s81Var.h0.j.size() <= 0 && !z) {
                if (s81Var.K > 0 && s81Var.getParentActivity() != null) {
                    l81Var.getClass();
                    w81 w81Var = new w81(true);
                    SparseArray sparseArray = l81Var.d;
                    Object obj = sparseArray.get(0);
                    ArrayList arrayList = w81Var.d;
                    if (obj != null) {
                        arrayList.addAll(((m81) sparseArray.get(0)).b);
                    }
                    if (sparseArray.get(1) != null) {
                        arrayList.addAll(((m81) sparseArray.get(1)).b);
                    }
                    Object obj2 = sparseArray.get(2);
                    ArrayList arrayList2 = w81Var.e;
                    if (obj2 != null) {
                        arrayList2.addAll(((m81) sparseArray.get(2)).b);
                    }
                    Object obj3 = sparseArray.get(3);
                    ArrayList arrayList3 = w81Var.f;
                    if (obj3 != null) {
                        arrayList3.addAll(((m81) sparseArray.get(3)).b);
                    }
                    Object obj4 = sparseArray.get(4);
                    ArrayList arrayList4 = w81Var.g;
                    if (obj4 != null) {
                        arrayList4.addAll(((m81) sparseArray.get(4)).b);
                    }
                    int i2 = 0;
                    while (true) {
                        int size = arrayList.size();
                        hashSet = w81Var.j;
                        if (i2 >= size) {
                            break;
                        }
                        hashSet.add((v81) arrayList.get(i2));
                        if (((v81) arrayList.get(i2)).d == 0) {
                            w81Var.r += ((v81) arrayList.get(i2)).c;
                            i = i2;
                        } else {
                            i = i2;
                            w81Var.s += ((v81) arrayList.get(i)).c;
                        }
                        i2 = i + 1;
                    }
                    for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                        hashSet.add((v81) arrayList2.get(i3));
                        w81Var.t += ((v81) arrayList2.get(i3)).c;
                    }
                    for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                        hashSet.add((v81) arrayList3.get(i4));
                        w81Var.u += ((v81) arrayList3.get(i4)).c;
                    }
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        hashSet.add((v81) arrayList4.get(i5));
                        w81Var.v += ((v81) arrayList4.get(i5)).c;
                    }
                    w81Var.m = true;
                    w81Var.n = true;
                    w81Var.o = true;
                    w81Var.p = true;
                    w81Var.q = true;
                    Collections.sort(arrayList, new ua((byte) 14));
                    Collections.sort(arrayList2, new ua((byte) 14));
                    Collections.sort(arrayList3, new ua((byte) 14));
                    Collections.sort(arrayList4, new ua((byte) 14));
                    Collections.sort(w81Var.h, new ua((byte) 14));
                    ni3 ni3Var = new ni3(s81Var, l81Var, w81Var, new v37(s81Var, l81Var, false, (byte) 11));
                    s81Var.d0 = ni3Var;
                    s81Var.showDialog(ni3Var);
                    return;
                }
                return;
            }
            w81 w81Var2 = s81Var.h0;
            HashSet hashSet2 = w81Var2.j;
            HashSet hashSet3 = w81Var2.l;
            long j = l81Var.a;
            SparseArray sparseArray2 = l81Var.d;
            if (!hashSet3.contains(Long.valueOf(j))) {
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    ArrayList arrayList5 = ((m81) sparseArray2.valueAt(i6)).b;
                    int size2 = arrayList5.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        Object obj5 = arrayList5.get(i7);
                        i7++;
                        v81 v81Var2 = (v81) obj5;
                        if (hashSet2.add(v81Var2)) {
                            w81Var2.k += v81Var2.c;
                        }
                    }
                }
            } else {
                for (int i8 = 0; i8 < sparseArray2.size(); i8++) {
                    ArrayList arrayList6 = ((m81) sparseArray2.valueAt(i8)).b;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj6 = arrayList6.get(i9);
                        i9++;
                        v81 v81Var3 = (v81) obj6;
                        if (hashSet2.remove(v81Var3)) {
                            w81Var2.k -= v81Var3.c;
                        }
                    }
                }
            }
            w81Var2.c();
            s81Var.Q.e();
            s81Var.F0();
        } else if (v81Var != null) {
            s81Var.h0.i(v81Var);
            s81Var.Q.e();
            s81Var.F0();
        }
    }

    @Override
    public final boolean a1(od2 od2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override
    public final boolean b0() {
        return false;
    }

    @Override
    public final boolean c() {
        return false;
    }

    @Override
    public final void clear() {
        ((s81) this.a).q0();
    }

    @Override
    public final int d(View view) {
        boolean z = ChatAttachAlertPhotoLayout.T1;
        return ((ChatAttachAlertPhotoLayout) this.a).b1(view);
    }

    @Override
    public final void e() {
        i83 i83Var = (i83) this.a;
        i83Var.F.e();
        IOException iOException = i83Var.H;
        if (iOException == null) {
            return;
        }
        throw iOException;
    }

    @Override
    public final void f(int i, int i2) {
        ((of9) this.a).j(i, i2);
    }

    @Override
    public final int g(long j) {
        if (j < 0) {
            return 0;
        }
        return -1;
    }

    @Override
    public final int g0() {
        return nm.M(16.0f);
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
    public final boolean h2(od2 od2Var, xa7 xa7Var) {
        return false;
    }

    @Override
    public final void i(xa7 xa7Var) {
        k kVar = ((l) this.a).y0[0];
        if (kVar != null) {
            kVar.b.P0(true);
        }
    }

    @Override
    public final boolean i0(od2 od2Var, boolean z) {
        return false;
    }

    public final void i1(int i, Object obj, j2a j2aVar) {
        rm2 rm2Var = (rm2) this.a;
        rm2Var.A(i, 3);
        j2aVar.g((p3) obj, rm2Var.a);
        rm2Var.A(i, 4);
    }

    @Override
    public final void invalidate() {
        ((od2) ((fd2) this.a).b).invalidate();
    }

    @Override
    public final boolean j() {
        return true;
    }

    @Override
    public final dhe k2() {
        return null;
    }

    @Override
    public final int l() {
        return ((ChatAttachAlertPhotoLayout) this.a).d.i4;
    }

    @Override
    public final void l0() {
        ((i53) this.a).d.invalidate();
    }

    @Override
    public final boolean l1(int i) {
        return true;
    }

    @Override
    public final boolean m1(od2 od2Var, nsc nscVar, boolean z) {
        return false;
    }

    @Override
    public final void n() {
        a.t();
        boolean z = y21.a;
        a.q();
        e21.u(((hh1) this.a).n.getParentActivity(), y21.g);
    }

    @Override
    public final int n0() {
        return 1;
    }

    @Override
    public final boolean n1() {
        return false;
    }

    @Override
    public final boolean o1(xa7 xa7Var) {
        return mq1.a(xa7Var);
    }

    @Override
    public final void p0(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
        ((yv1) ((v22) this.a).n1).Mb(arrayList, str, z, i, j, z2);
    }

    @Override
    public final boolean p1(od2 od2Var, int i) {
        return false;
    }

    @Override
    public final void q(int i) {
        nm.h3(new va2(this, (byte) 7));
    }

    @Override
    public final void q0(int i, int i2) {
        ((of9) this.a).q(i, i2);
    }

    @Override
    public final xo6 r0() {
        return null;
    }

    @Override
    public final boolean s() {
        return false;
    }

    @Override
    public final void u0(Canvas canvas, View view, long j) {
        ((ChatAttachAlertPhotoLayout) this.a).T.drawChild(canvas, view, j);
    }

    public final synchronized void u1() {
        adb adbVar = (adb) this.a;
        ReentrantLock reentrantLock = adbVar.a;
        reentrantLock.lock();
        adbVar.b.edit().clear().apply();
        reentrantLock.unlock();
    }

    @Override
    public final boolean v0(od2 od2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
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
    public final boolean x0(od2 od2Var) {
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
    public final void z1(od2 od2Var, j2d j2dVar, String str, boolean z) {
        e21.u(od2Var.getContext(), str);
    }

    @Override
    public final void B() {
    }

    @Override
    public final void I1() {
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
    public final void h1() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void j0() {
    }

    @Override
    public final void o0() {
    }

    @Override
    public final void onDismiss() {
    }

    @Override
    public final void t() {
    }

    @Override
    public final void t0() {
    }

    @Override
    public final void A(od2 od2Var) {
    }

    @Override
    public final void D1(od2 od2Var) {
    }

    @Override
    public final void F(od2 od2Var) {
    }

    @Override
    public final void F1(ArrayList arrayList) {
    }

    @Override
    public final void H0(od2 od2Var) {
    }

    @Override
    public final void N0(to7 to7Var) {
    }

    @Override
    public final void O(od2 od2Var) {
    }

    @Override
    public final void O1(od2 od2Var) {
    }

    @Override
    public final void P1(od2 od2Var) {
    }

    @Override
    public final void Q(od2 od2Var) {
    }

    @Override
    public final void Q0(boolean z) {
    }

    @Override
    public final void S0(od2 od2Var) {
    }

    @Override
    public final void T(xa7 xa7Var) {
    }

    @Override
    public final void V1(od2 od2Var) {
    }

    @Override
    public final void X(int i) {
    }

    @Override
    public final void Y0(od2 od2Var) {
    }

    @Override
    public final void a0(xa7 xa7Var) {
    }

    @Override
    public final void c1(od2 od2Var) {
    }

    @Override
    public final void d0(xa7 xa7Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(od2 od2Var) {
    }

    @Override
    public final void e2(od2 od2Var) {
    }

    @Override
    public final void f1(od2 od2Var) {
    }

    @Override
    public final void h0(od2 od2Var) {
    }

    @Override
    public final void k1(od2 od2Var) {
    }

    @Override
    public final void l2(od2 od2Var) {
    }

    @Override
    public final void o(boolean z) {
    }

    @Override
    public final void p(od2 od2Var) {
    }

    @Override
    public final void t1(ta7 ta7Var) {
    }

    @Override
    public final void z0(boolean z) {
    }

    @Override
    public final void G0(od2 od2Var, boolean z) {
    }

    @Override
    public final void G1(od2 od2Var, es0 es0Var) {
    }

    @Override
    public final void P0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void R1(String str, String str2) {
    }

    @Override
    public final void U1(od2 od2Var, dc8 dc8Var) {
    }

    @Override
    public final void Y1(od2 od2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(od2 od2Var, int i) {
    }

    @Override
    public final void k0(od2 od2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m(float f, float f2) {
    }

    @Override
    public final void s1(od2 od2Var, boolean z) {
    }

    @Override
    public final void u(od2 od2Var, efc efcVar) {
    }

    @Override
    public final void w0(od2 od2Var, long j) {
    }

    @Override
    public final void x1(od2 od2Var, int i) {
    }

    @Override
    public final void E(od2 od2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void K(od2 od2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void N1(od2 od2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void T0(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void b2(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void f2(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void j1(od2 od2Var, float f, float f2) {
    }

    @Override
    public final void k(View view, float f, float f2) {
    }

    @Override
    public final void m0(od2 od2Var, int i, int i2) {
    }

    @Override
    public final void r1(View view, float f, float f2) {
    }

    @Override
    public final void v(View view, float f, float f2) {
    }

    @Override
    public final void y1(od2 od2Var, boolean z, boolean z2) {
    }

    @Override
    public final void z(od2 od2Var, float f, float f2) {
    }

    public u6g(nr5 nr5Var) {
        dvh.h(nr5Var);
        this.a = nr5Var;
    }

    public u6g(Context context) {
        String e;
        adb a = adb.a(context);
        this.a = a;
        a.b();
        String e2 = a.e("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(e2) || (e = a.e(adb.f("googleSignInOptions", e2))) == null) {
            return;
        }
        try {
            GoogleSignInOptions.b(e);
        } catch (JSONException unused) {
        }
    }

    public u6g(rm2 rm2Var) {
        Charset charset = py5.a;
        this.a = rm2Var;
        rm2Var.a = this;
    }

    public u6g(boolean z) {
        this.a = new AtomicBoolean(z);
    }

    public u6g(Object obj) {
        this.a = obj;
    }

    public u6g(EditText editText) {
        this.a = new dy3(editText);
    }

    @Override
    public final void V0(od2 od2Var, qzc qzcVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void W1(od2 od2Var, qzc qzcVar, float f, float f2) {
    }

    @Override
    public final void r(od2 od2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override
    public final void s0(od2 od2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void H(od2 od2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void d1(od2 od2Var, TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
    }

    @Override
    public final void g1(od2 od2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void c0(od2 od2Var, tub tubVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void B1(xa7 xa7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
