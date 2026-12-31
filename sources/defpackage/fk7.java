package defpackage;

import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.style.CharacterStyle;
import java.io.ByteArrayOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
public final class fk7 implements tx2, ar2, ddh, q9f, z40, g31, h1a, v19, m12, oz8, tl1, ac2 {
    public final byte a;
    public static final fk7 b = new fk7((byte) 1);
    public static final fk7 c = new fk7((byte) 2);
    public static final fk7 d = new fk7((byte) 3);
    public static final fk7 e = new fk7((byte) 4);
    public static final fk7 f = new fk7((byte) 5);
    public static final fk7 h = new fk7((byte) 6);
    public static final fk7 n = new fk7((byte) 7);
    public static final fk7 r = new fk7((byte) 8);
    public static final fk7 s = new fk7((byte) 9);
    public static final fk7 w = new fk7((byte) 10);
    public static final fk7 x = new fk7((byte) 11);
    public static final fk7 y = new fk7((byte) 12);
    public static final fk7 H = new fk7((byte) 13);

    public fk7(byte b2) {
        this.a = b2;
    }

    public static byte[] T(vr5 vr5Var, long j) {
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(vr5Var.size());
        Iterator<E> it = vr5Var.iterator();
        while (it.hasNext()) {
            v43 v43Var = (v43) it.next();
            Bundle a = v43Var.a();
            Bitmap bitmap = v43Var.d;
            if (bitmap != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                a7i.q(bitmap.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
                a.putByteArray(v43.x, byteArrayOutputStream.toByteArray());
            }
            arrayList.add(a);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j);
        Parcel obtain = Parcel.obtain();
        obtain.writeBundle(bundle);
        byte[] marshall = obtain.marshall();
        obtain.recycle();
        return marshall;
    }

    public static ib6 a0(wd9 wd9Var) {
        mp4 listIterator = wd9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((ww6) listIterator.next()).b == null) {
                return hyh.b(new UnsupportedOperationException());
            }
        }
        return hyh.c(wd9Var);
    }

    public static void c1(String str) {
        if (str != null && str.length() != 0) {
            if (!str.startsWith("sk_")) {
                return;
            }
            throw new mgb("Invalid Publishable Key: You are using a secret key to create a token, instead of the publishable one. For more info, see https://stripe.com/docs/stripe.js", null);
        }
        throw new mgb("Invalid Publishable Key: You must use a valid publishable key to create a token.  For more info, see https://stripe.com/docs/stripe.js.", null);
    }

    @Override
    public final void A0() {
        byte b2 = this.a;
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final boolean G1() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override
    public final e I() {
        return null;
    }

    @Override
    public final void I0(Object obj) {
        byte b2 = this.a;
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final mj8 L1() {
        return null;
    }

    @Override
    public final int M() {
        return 0;
    }

    @Override
    public final boolean N1(long j) {
        return false;
    }

    @Override
    public final int O(hc2 hc2Var) {
        return 0;
    }

    @Override
    public final boolean Q0(hc2 hc2Var, p1d p1dVar) {
        return false;
    }

    @Override
    public final fv1 R() {
        return null;
    }

    @Override
    public final boolean R1(z77 z77Var) {
        return true;
    }

    @Override
    public final String S0(hc2 hc2Var) {
        return null;
    }

    @Override
    public final boolean T0(wl1 wl1Var, float f2, float f3) {
        return false;
    }

    @Override
    public final boolean U(hc2 hc2Var, toc tocVar) {
        return false;
    }

    @Override
    public final boolean U1(hc2 hc2Var) {
        return false;
    }

    @Override
    public final void V(s8d s8dVar) {
        byte b2 = this.a;
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        return null;
    }

    @Override
    public final boolean Z() {
        byte b2 = this.a;
        return false;
    }

    @Override
    public final long a() {
        return 0L;
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final long b() {
        return 0L;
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
    public final boolean d2(int i) {
        return false;
    }

    public final java.lang.Object f(defpackage.al4 r8, defpackage.ix2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fk7.f(al4, ix2):java.lang.Object");
    }

    @Override
    public final boolean g1(hc2 hc2Var, p1d p1dVar, boolean z) {
        return false;
    }

    @Override
    public final boolean g2(hc2 hc2Var, z77 z77Var) {
        return false;
    }

    @Override
    public final Object mo4get() {
        return ekf.a;
    }

    @Override
    public final void h(h31 h31Var, r21 r21Var, ct0 ct0Var, e52 e52Var) {
        h31Var.setInOutOffset(h31Var.getMeasuredHeight());
        e52Var.accept(Float.valueOf(h31Var.getTranslationY()));
        ata ataVar = new ata((Object) h31Var, h31.IN_OUT_OFFSET_Y, 0.0f);
        ataVar.m.a(0.8f);
        ataVar.m.b(400.0f);
        ataVar.a(new f31(h31Var, ct0Var, (byte) 0));
        ataVar.b(new e31(e52Var, h31Var, (byte) 1));
        ataVar.h();
        r21Var.run();
    }

    @Override
    public final boolean h1() {
        return false;
    }

    @Override
    public final boolean i() {
        byte b2 = this.a;
        return true;
    }

    @Override
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        return false;
    }

    @Override
    public final bte j2() {
        return null;
    }

    @Override
    public final void l0(h31 h31Var, r21 r21Var, s21 s21Var, lx lxVar) {
        ata ataVar = new ata(h31Var, h31.IN_OUT_OFFSET_Y, h31Var.getHeight());
        ataVar.m.a(0.8f);
        ataVar.m.b(400.0f);
        ataVar.a(new nx0(s21Var, (byte) 2));
        ataVar.b(new e31(lxVar, h31Var, (byte) 0));
        ataVar.h();
        r21Var.run();
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override
    public final void n0() {
        byte b2 = this.a;
    }

    @Override
    public final Object p0(hm2 hm2Var) {
        return new vug((x6h) hm2Var.b(x6h.class), (w64) hm2Var.b(w64.class));
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override
    public final void s1(hc2 hc2Var, tcd tcdVar, String str, boolean z) {
        j4h.u(hc2Var.getContext(), str);
    }

    @Override
    public final boolean t1(hc2 hc2Var, iqb iqbVar) {
        return false;
    }

    @Override
    public final String u(long j) {
        return null;
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final void x(o1 o1Var) {
        byte b2 = this.a;
        o1Var.run();
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final Object zza() {
        throw new IllegalStateException();
    }

    private final void G0() {
    }

    private final void H0() {
    }

    private final void t0() {
    }

    private final void y0() {
    }

    @Override
    public final void E1() {
    }

    @Override
    public final void W0() {
    }

    @Override
    public final void Z1() {
    }

    @Override
    public final void finish() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void z() {
    }

    private final void C0(Object obj) {
    }

    private final void D0(Object obj) {
    }

    private final void E(s8d s8dVar) {
    }

    private final void L(s8d s8dVar) {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void C(hh3 hh3Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void J0(wl1 wl1Var) {
    }

    @Override
    public final void J1(hc2 hc2Var) {
    }

    @Override
    public final void K1(hc2 hc2Var) {
    }

    @Override
    public final void N(hc2 hc2Var) {
    }

    @Override
    public final void N0(hc2 hc2Var) {
    }

    @Override
    public final void P(hc2 hc2Var) {
    }

    @Override
    public final void P1(hc2 hc2Var) {
    }

    @Override
    public final void S(z77 z77Var) {
    }

    @Override
    public final void U0(hc2 hc2Var) {
    }

    @Override
    public final void W(int i) {
    }

    @Override
    public final void X0(hc2 hc2Var) {
    }

    @Override
    public final void Y0(hc2 hc2Var) {
    }

    @Override
    public final void Z0(hc2 hc2Var) {
    }

    @Override
    public final void a2(hc2 hc2Var) {
    }

    @Override
    public final void d(String str) {
    }

    @Override
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void g0(long j) {
    }

    @Override
    public final void h0(kxb kxbVar) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k(wl1 wl1Var) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void o0(wl1 wl1Var) {
    }

    @Override
    public final void p(wl1 wl1Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void v(float f2) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    @Override
    public final void z0(wl1 wl1Var) {
    }

    @Override
    public final void A1(hc2 hc2Var, wr0 wr0Var) {
    }

    @Override
    public final void E0(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void L0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void M1(String str, String str2) {
    }

    @Override
    public final void Q(wl1 wl1Var, int i) {
    }

    @Override
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void e(String str, Throwable th) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void l(wl1 wl1Var, String str) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override
    public final void r(int i, Serializable serializable) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void u0(hc2 hc2Var, xw7 xw7Var) {
    }

    @Override
    public final void v0(hc2 hc2Var, long j) {
    }

    @Override
    public final void B(hc2 hc2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override
    public final void F(ha2 ha2Var, TLRPC.Document document, dbd dbdVar) {
    }

    @Override
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override
    public final void O0(wl1 wl1Var, TLRPC.TL_premiumGiftOption tL_premiumGiftOption, String str) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void n(wl1 wl1Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f2, float f3) {
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f2, float f3) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f2, float f3, boolean z) {
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f2, float f3, boolean z) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    @Override
    public final void y(wl1 wl1Var, rqc rqcVar, boolean z, float f2, float f3) {
    }

    private final void g(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void j(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f2, float f3, boolean z) {
    }

    private final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void b1(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
