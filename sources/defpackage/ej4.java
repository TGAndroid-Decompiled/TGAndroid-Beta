package defpackage;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class ej4 implements sia, hmf, en5, w80, aca, zc8, i38, ka4, tx4, u2a, zof, ac2, smf, ry2, bf9, m12, j43, cz9, x4g, um0, xq5 {
    public final byte a;
    public Object b;

    public ej4(byte b) {
        this.a = b;
        switch (b) {
            case 6:
                return;
            case 25:
                this.b = new Paint(2);
                return;
            default:
                this.b = new eu4(5, 1.0f, false, (byte) 0);
                return;
        }
    }

    @Override
    public final void A0() {
        ((xb8) this.b).F1.W();
    }

    @Override
    public final boolean B0(long j) {
        return false;
    }

    @Override
    public final void B1() {
        sdb sdbVar = (sdb) this.b;
        sdbVar.h0.a.p();
        sdbVar.H0.setViewHidden(false);
    }

    @Override
    public final void C(String str, boolean z) {
        hj4 hj4Var = ((fj4) this.b).w;
        if (z) {
            sy0 j = qp8.j(hj4Var.O, false, 1, null);
            j.R = str;
            j.S = false;
            cj cjVar = new cj(this, str, (byte) 5);
            j.O = new CharSequence[]{rf6.M0(2131747349, null), rf6.M0(2131751690, null)};
            j.N = cjVar;
            hj4Var.P.showDialog(j);
            return;
        }
        SpannableStringBuilder[] spannableStringBuilderArr = hj4.w0;
        hj4Var.g(str);
    }

    @Override
    public final int C0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        hn0 hn0Var = profileActivity.X5;
        return en2.f(profileActivity.t2(), 352321535, hn0Var.a(hn0Var.d));
    }

    @Override
    public final void C1() {
        sdb sdbVar = (sdb) this.b;
        if (sdbVar.n0 != null) {
            sdbVar.x0(null, true);
        }
        sdbVar.H0.setViewHidden(true);
    }

    @Override
    public final float D0() {
        return -1.0f;
    }

    public final ej4 D1(jn5 jn5Var) {
        f36 f36Var = (f36) this.b;
        LatLng latLng = new LatLng(jn5Var.a, jn5Var.b);
        f36Var.getClass();
        double d = f36Var.b;
        double d2 = latLng.a;
        f36Var.b = Math.min(d, d2);
        f36Var.c = Math.max(f36Var.c, d2);
        boolean isNaN = Double.isNaN(f36Var.d);
        double d3 = latLng.b;
        if (isNaN) {
            f36Var.d = d3;
            f36Var.e = d3;
            return this;
        }
        double d4 = f36Var.d;
        double d5 = f36Var.e;
        if (d4 > d5 ? !(d4 <= d3 || d3 <= d5) : !(d4 <= d3 && d3 <= d5)) {
            if (((d4 - d3) + 360.0d) % 360.0d < ((d3 - d5) + 360.0d) % 360.0d) {
                f36Var.d = d3;
                return this;
            }
            f36Var.e = d3;
        }
        return this;
    }

    public final n55 E() {
        f36 f36Var = (f36) this.b;
        z6i.j("no included points", !Double.isNaN(f36Var.d));
        LatLngBounds latLngBounds = new LatLngBounds(new LatLng(f36Var.b, f36Var.d), new LatLng(f36Var.c, f36Var.e));
        ?? obj = new Object();
        obj.a = latLngBounds;
        return obj;
    }

    @Override
    public final void F() {
        wb wbVar = ((sdb) this.b).t0;
        if (wbVar != null) {
            wbVar.invalidate();
        }
    }

    @Override
    public final boolean F1(pn pnVar) {
        return false;
    }

    @Override
    public final void G0(float f, int i) {
        ((ma6) this.b).c(f);
    }

    @Override
    public final boolean G1() {
        return false;
    }

    @Override
    public final boolean H() {
        return true;
    }

    @Override
    public final float H0() {
        return -1.0f;
    }

    @Override
    public final boolean H1(hc2 hc2Var, s8d s8dVar) {
        return false;
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
        ay8 ay8Var = ((dy8) this.b).h.K0;
        if (ay8Var != null) {
            ay8Var.d();
        }
    }

    @Override
    public final void J(hc2 hc2Var, CharacterStyle characterStyle, boolean z) {
        s87 s87Var = (s87) ((xs) this.b).d;
        if (s87Var.a == 2 && s87Var.g0.d.w != characterStyle && hc2Var.getMessageObject() != null && (characterStyle instanceof URLSpan)) {
            URLSpan uRLSpan = (URLSpan) characterStyle;
            String url = uRLSpan.getURL();
            y87 y87Var = s87Var.g0;
            d87 d87Var = y87Var.d;
            d87Var.w = uRLSpan;
            d87Var.v = null;
            wu1 wu1Var = y87Var.c;
            if (wu1Var != null && url != null) {
                wu1Var.Fb(url, true);
            }
            s87Var.h(hc2Var);
        }
    }

    @Override
    public final void J0(int i, int i2) {
        qg5 qg5Var = (qg5) this.b;
        qg5Var.Y = i;
        pm.a4(qg5Var.b);
    }

    @Override
    public final boolean K() {
        return false;
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        Editable editable2;
        boolean z3;
        xb8 xb8Var = (xb8) this.b;
        e0d e0dVar = xb8Var.s1.a;
        if (e0dVar != null && !(e0dVar instanceof h0d)) {
            l5 R = xb8.R(xb8Var);
            if (editable != null) {
                editable2 = editable;
            } else {
                editable2 = null;
            }
            long j3 = xb8Var.f1;
            tq3 tq3Var = hba.M;
            new Thread(new o9a(null, arrayList, j3, R, editable2, false, null, null, null, null, z, i, i2, e0dVar, null, j, z2, j2, null)).start();
            if (j2 <= 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            xb8Var.U(z3);
        }
    }

    @Override
    public final void L() {
        sdb sdbVar = (sdb) this.b;
        if (sdbVar.G0) {
            sdbVar.G0 = false;
            return;
        }
        sdbVar.O0.b(1);
        sdbVar.s((c21) c21.a.get(0));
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
    public final void O0() {
        gr6 gr6Var = (gr6) this.b;
        if (gr6Var.y1 != null) {
            gr6Var.Y0(0, 1);
        }
    }

    @Override
    public final boolean O1(int i, View view) {
        return false;
    }

    @Override
    public final void Q(int i, float f, float f2, la4 la4Var) {
        ((ma6) this.b).c(f);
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
    public final void S1(boolean z) {
        od8 od8Var = ((pd8) this.b).a;
        if (od8Var != null) {
            ((ng8) od8Var).a(z);
        }
    }

    @Override
    public final void T0(boolean z) {
        ((pd8) this.b).c.setAspectLock(z);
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
    public final void V0() {
        er1 er1Var = (er1) this.b;
        View view = er1Var.a;
        if (view != null) {
            view.setPressed(false);
            er1Var.a.setSelected(false);
        }
        View view2 = er1Var.n;
        if (view2 != null && !er1Var.d) {
            view2.callOnClick();
            er1Var.d = true;
        }
    }

    public final void V1() {
        ((or4) this.b).d.R();
    }

    public final void W1(int i) {
        boolean z;
        sxb c;
        x49 x49Var = ((t49) this.b).e;
        if (x49Var != null && x49Var.d != i) {
            boolean z2 = true;
            byte b = i;
            b = i;
            if (x49Var.c.d && i == 2) {
                b = 1;
            }
            x49Var.d = b;
            SharedPreferences.Editor edit = x49Var.f().edit();
            if (x49Var.d == 2) {
                z = true;
            } else {
                z = false;
            }
            edit.putBoolean("qrNoPaidPermanent", z).apply();
            byte b2 = x49Var.d;
            if (b2 == 0) {
                if (x49Var.n != 0) {
                    ConnectionsManager.getInstance(x49Var.a).cancelRequest(x49Var.n, true);
                    x49Var.n = 0;
                    return;
                }
                return;
            }
            if (b2 == 2 && (c = x49Var.c()) != null) {
                x49Var.f = c;
                x49Var.b.setFreeLink(x49Var.d(c));
            }
            if (x49Var.d != 1) {
                z2 = false;
            }
            x49Var.n(false, z2);
        }
    }

    @Override
    public final boolean X() {
        return false;
    }

    @Override
    public final CharacterStyle Y(hc2 hc2Var) {
        s87 s87Var = (s87) ((xs) this.b).d;
        if (s87Var.a == 2) {
            d87 d87Var = s87Var.g0.d;
            if (!d87Var.n) {
                return d87Var.w;
            }
            return null;
        }
        return null;
    }

    @Override
    public final void Y1() {
        od8 od8Var = ((pd8) this.b).a;
        if (od8Var != null) {
            PhotoViewer photoViewer = ((ng8) od8Var).a;
            if (photoViewer.g2 == 1) {
                photoViewer.K2 = true;
                photoViewer.C2();
            }
        }
    }

    @Override
    public final boolean Z() {
        return ((xb8) this.b).A0();
    }

    @Override
    public final void a(float f) {
        xe8 xe8Var = (xe8) this.b;
        we8[] we8VarArr = xe8Var.n;
        int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
        if (i != 0 || we8VarArr[1].getVisibility() == 0) {
            if (xe8Var.w) {
                we8 we8Var = we8VarArr[0];
                we8Var.setTranslationX((-f) * we8Var.getMeasuredWidth());
                we8VarArr[1].setTranslationX(we8VarArr[0].getMeasuredWidth() - (f * we8VarArr[0].getMeasuredWidth()));
            } else {
                we8 we8Var2 = we8VarArr[0];
                we8Var2.setTranslationX(we8Var2.getMeasuredWidth() * f);
                we8VarArr[1].setTranslationX((f * we8VarArr[0].getMeasuredWidth()) - we8VarArr[0].getMeasuredWidth());
            }
            if (i == 0) {
                we8 we8Var3 = we8VarArr[0];
                we8VarArr[0] = we8VarArr[1];
                we8VarArr[1] = we8Var3;
                we8Var3.setVisibility(8);
            }
        }
    }

    @Override
    public final int a0() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        hn0 hn0Var = profileActivity.X5;
        return en2.f(profileActivity.t2(), 553648127, hn0Var.a(hn0Var.c));
    }

    @Override
    public final void b(int i, boolean z) {
        boolean z2;
        xe8 xe8Var = (xe8) this.b;
        we8[] we8VarArr = xe8Var.n;
        if (we8VarArr[0].e == i) {
            return;
        }
        if (i == xe8Var.h.getFirstTabId()) {
            z2 = true;
        } else {
            z2 = false;
        }
        xe8Var.e = z2;
        we8 we8Var = we8VarArr[1];
        we8Var.e = i;
        we8Var.setVisibility(0);
        xe8Var.v0(true);
        xe8Var.w = z;
        t7 t7Var = xe8Var.c;
        if (i == 0) {
            t7Var.setSearchFieldHint(rf6.M0(2131745290, null));
        } else {
            t7Var.setSearchFieldHint(rf6.M0(2131745293, null));
        }
    }

    @Override
    public final boolean b0() {
        return c();
    }

    @Override
    public final void b1(bpf bpfVar) {
        gr6 gr6Var = (gr6) this.b;
        gr6Var.Q0 = gr6Var.e(bpfVar, bpfVar.a, false, 7001);
    }

    @Override
    public final boolean c() {
        switch (this.a) {
            case 0:
                return !((fj4) this.b).w.s0.R();
            default:
                s87 s87Var = (s87) ((xs) this.b).d;
                if (s87Var.a == 2) {
                    d87 d87Var = s87Var.g0.d;
                    if (!d87Var.n && !d87Var.i) {
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final float c1() {
        return 0.0f;
    }

    @Override
    public final void d(kmf kmfVar) {
        xm7 xm7Var = (xm7) this.b;
        xm7Var.e.execute(new zf7(xm7Var, kmfVar, (byte) 17));
    }

    @Override
    public final boolean d2(int i) {
        return false;
    }

    @Override
    public final void dismiss() {
        ((qg5) this.b).closeOpenMenuOverlay(true);
    }

    public final void e2(kxb kxbVar, TLObject tLObject) {
        switch (this.a) {
            case 10:
                jt2 jt2Var = ((lw5) ((bn3) this.b).b).c.c2;
                if (jt2Var != null) {
                    ?? tLObject2 = new TLObject();
                    ?? tLObject3 = new TLObject();
                    tLObject3.new_invite = kxbVar;
                    tLObject3.prev_invite = kxbVar;
                    tLObject2.action = tLObject3;
                    tLObject2.date = (int) (System.currentTimeMillis() / 1000);
                    vg1 vg1Var = (vg1) jt2Var.b;
                    tLObject2.user_id = zhf.h(vg1Var.getAccountInstance().a).n;
                    if (new z77(vg1.J0(vg1Var), (snb) tLObject2, vg1Var.s0, vg1Var.r0, vg1Var.f, vg1Var.X, true).U != na2.y) {
                        vg1Var.W0();
                        vg1Var.I.f();
                        vg1Var.g1();
                        return;
                    }
                    return;
                }
                return;
            default:
                zn6 zn6Var = (zn6) this.b;
                ArrayList arrayList = zn6Var.m0;
                if (tLObject instanceof smd) {
                    kxb kxbVar2 = ((smd) tLObject).invite;
                    zn6Var.m0(kxbVar2);
                    for (int i = 0; i < arrayList.size(); i++) {
                        if (((kxb) arrayList.get(i)).link.equals(kxbVar.link)) {
                            if (kxbVar2.revoked) {
                                un6 s0 = zn6Var.s0();
                                arrayList.remove(i);
                                zn6Var.n0.add(0, kxbVar2);
                                zn6Var.u0(s0);
                                return;
                            }
                            arrayList.set(i, kxbVar2);
                            zn6Var.v0(true);
                            return;
                        }
                    }
                    return;
                }
                return;
        }
    }

    @Override
    public final int f1() {
        return 0;
    }

    public final void f2() {
        gl5[] gl5VarArr;
        gl5[] gl5VarArr2;
        hk5 hk5Var = (hk5) this.b;
        int i = hk5Var.L - 1;
        hk5Var.L = i;
        if (i > 0) {
            return;
        }
        int i2 = 0;
        for (gl5 gl5Var : hk5Var.N) {
            gl5Var.c();
            i2 += gl5Var.c0.a;
        }
        i8f[] i8fVarArr = new i8f[i2];
        int i3 = 0;
        for (gl5 gl5Var2 : hk5Var.N) {
            gl5Var2.c();
            int i4 = gl5Var2.c0.a;
            int i5 = 0;
            while (i5 < i4) {
                gl5Var2.c();
                i8fVarArr[i3] = gl5Var2.c0.a(i5);
                i5++;
                i3++;
            }
        }
        hk5Var.M = new j8f(i8fVarArr);
        hk5Var.K.p(hk5Var);
    }

    @Override
    public final void g(int i, int i2) {
        ((xm7) this.b).e.execute(new nu(this, i, i2, (byte) 12));
    }

    @Override
    public final boolean g0() {
        boolean z;
        sdb sdbVar = (sdb) this.b;
        if (sdbVar.n0 == null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            sdbVar.x0(null, true);
        }
        return z;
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
    public final float get() {
        oh8 oh8Var = (oh8) this.b;
        c21 currentBrush = oh8Var.A0.getCurrentBrush();
        int i = oh8Var.u1;
        if (currentBrush == null) {
            return jc8.e(i).i;
        }
        return jc8.e(i).f(String.valueOf(c21.a.indexOf(currentBrush)), currentBrush.c());
    }

    @Override
    public final CharSequence getContentDescription() {
        StringBuilder sb = new StringBuilder();
        z63 z63Var = (z63) this.b;
        sb.append((Object) z63Var.a.getText());
        sb.append(" ");
        sb.append((Object) z63Var.b.getText());
        return sb.toString();
    }

    @Override
    public final void h(long j, boolean z) {
        if (j == 0) {
            ((xm7) this.b).t = true;
        }
        xm7 xm7Var = (xm7) this.b;
        xm7Var.s = j;
        xm7Var.e.execute(new lp2(this, j, z, (byte) 1));
    }

    @Override
    public final int h0() {
        return 0;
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
    public final boolean i1(z77 z77Var) {
        return vp1.a(z77Var);
    }

    @Override
    public final void invalidate() {
        ((do4) this.b).p.invalidate();
    }

    @Override
    public final int j() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        hn0 hn0Var = profileActivity.X5;
        return ave.q1(profileActivity.t2(), hn0Var.a(hn0Var.e));
    }

    @Override
    public final boolean j0(hc2 hc2Var, boolean z) {
        return false;
    }

    @Override
    public final boolean j1(hc2 hc2Var, int i) {
        s87 s87Var = (s87) ((xs) this.b).d;
        if (s87Var.a == 2 && i == 1) {
            d87 d87Var = s87Var.g0.d;
            if (!d87Var.n) {
                tcd tcdVar = d87Var.v;
                if (tcdVar == null || (tcdVar instanceof jdd)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override
    public final bte j2() {
        return ((s87) ((xs) this.b).d).e;
    }

    @Override
    public final void k(float f) {
        ((xm7) this.b).e.execute(new tu(this, f, (byte) 3));
    }

    @Override
    public final void k1() {
        i84 i84Var = ((gr6) this.b).b0;
        if (i84Var != null) {
            i84Var.a();
        }
    }

    @Override
    public final void l(ArrayList arrayList) {
        ((hr5) this.b).e(arrayList, false);
    }

    @Override
    public final void l0(tcd tcdVar, z77 z77Var) {
        hj4 hj4Var = ((fj4) this.b).w;
        SpannableStringBuilder[] spannableStringBuilderArr = hj4.w0;
        px3.D0(hj4Var.P, z77Var, hj4Var.k0, tcdVar.site_name, tcdVar.description, tcdVar.url, tcdVar.embed_url, tcdVar.embed_width, tcdVar.embed_height, -1, false);
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        e0d e0dVar;
        boolean z5;
        boolean z6;
        int i4;
        String str;
        String str2;
        xb8 xb8Var = (xb8) this.b;
        if (xb8Var.n0.q0 && (e0dVar = xb8Var.s1.a) != null && !(e0dVar instanceof h0d)) {
            if (i != 8 && i != 7 && (i != 4 || xb8Var.m2.s1.getSelectedPhotos().isEmpty())) {
                l51 l51Var = xb8Var.m2;
                if (l51Var != null) {
                    l51Var.X(i);
                    return;
                }
                return;
            }
            boolean z7 = true;
            if (i != 8) {
                xb8Var.m2.V(true);
            }
            HashMap<Object, Object> selectedPhotos = xb8Var.m2.s1.getSelectedPhotos();
            ArrayList<Object> selectedPhotosOrder = xb8Var.m2.s1.getSelectedPhotosOrder();
            if (!selectedPhotos.isEmpty()) {
                int i5 = 0;
                int i6 = 0;
                while (i6 < Math.ceil(selectedPhotos.size() / 10.0f)) {
                    int i7 = i6 * 10;
                    int min = Math.min(10, selectedPhotos.size() - i7);
                    ArrayList arrayList = new ArrayList();
                    for (int i8 = i5; i8 < min; i8++) {
                        int i9 = i7 + i8;
                        if (i9 < selectedPhotosOrder.size()) {
                            ds6 ds6Var = (ds6) selectedPhotos.get(selectedPhotosOrder.get(i9));
                            ?? obj = new Object();
                            boolean z8 = ds6Var.b;
                            if (!z8 && (str2 = ds6Var.h) != null) {
                                obj.c = str2;
                            } else {
                                String str3 = ds6Var.I;
                                if (str3 != null) {
                                    obj.c = str3;
                                }
                            }
                            obj.e = ds6Var.c;
                            obj.f = ds6Var.g;
                            obj.o = z8;
                            CharSequence charSequence = ds6Var.a;
                            if (charSequence != null) {
                                str = charSequence.toString();
                            } else {
                                str = null;
                            }
                            obj.d = str;
                            obj.i = ds6Var.n;
                            obj.j = ds6Var.r;
                            obj.h = ds6Var.x;
                            obj.k = ds6Var.s;
                            obj.r = ds6Var.L;
                            obj.t = hba.h(ds6Var.a);
                            obj.u = ds6Var.M;
                            arrayList.add(obj);
                            ds6Var.e();
                        }
                    }
                    if (i6 == 0) {
                        z6 = ((gba) arrayList.get(i5)).t;
                    } else {
                        z6 = i5;
                    }
                    HashMap<Object, Object> hashMap = selectedPhotos;
                    l5 R = xb8.R(xb8Var);
                    ArrayList<Object> arrayList2 = selectedPhotosOrder;
                    boolean z9 = i5;
                    long j3 = xb8Var.f1;
                    if (i != 4 && !z4) {
                        i4 = z9 ? 1 : 0;
                    } else {
                        i4 = z9 ? 1 : 0;
                        z9 = 1;
                    }
                    hba.W(R, arrayList, j3, null, null, e0dVar, null, z9, z, null, null, z2, i2, i3, z6, null, null, 0L, false, 0L, xb8Var.F1.getSendMonoForumPeerId(), xb8Var.F1.getSendMessageSuggestionParams(), null, false);
                    i6++;
                    z7 = true;
                    selectedPhotos = hashMap;
                    selectedPhotosOrder = arrayList2;
                    i5 = i4;
                }
                boolean z10 = z7;
                int i10 = i5;
                xb8Var.F1.setFieldText("");
                if (j2 <= 0) {
                    z5 = z10;
                } else {
                    z5 = i10;
                }
                xb8Var.U(z5);
            }
        }
    }

    @Override
    public final void n(boolean r9, float r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej4.n(boolean, float):void");
    }

    @Override
    public final void o0(Canvas canvas, l4g l4gVar) {
        Paint paint = (Paint) this.b;
        paint.setAlpha(l4gVar.a);
        canvas.save();
        canvas.concat(l4gVar.c);
        canvas.drawBitmap(l4gVar.h, 0.0f, 0.0f, paint);
        canvas.restore();
    }

    @Override
    public final int o1() {
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        hn0 hn0Var = profileActivity.X5;
        return ave.q1(profileActivity.t2(), hn0Var.a(hn0Var.b));
    }

    @Override
    public final boolean onDown(MotionEvent motionEvent) {
        er1 er1Var = (er1) this.b;
        View view = er1Var.a;
        if (view != null) {
            view.setPressed(true);
            er1Var.a.setSelected(true);
            er1Var.a.drawableHotspotChanged(motionEvent.getX(), motionEvent.getY());
        }
        return true;
    }

    @Override
    public final void onFirstFrameRendered() {
        gr6 gr6Var = (gr6) this.b;
        Surface surface = gr6Var.y1;
        if (surface != null) {
            gr6Var.f1.S(surface);
            gr6Var.B1 = true;
        }
    }

    @Override
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final void onLongPress(MotionEvent motionEvent) {
        boolean z;
        er1 er1Var = (er1) this.b;
        wu1 wu1Var = er1Var.x;
        if (er1Var.a != null) {
            wu1Var.p9 = l2h.b(wu1Var, er1Var.w, wu1Var.q6, wu1Var.b(), wu1Var.Na);
            o8 o8Var = wu1Var.p9;
            if (o8Var != null) {
                er1Var.b = o8Var;
                o8Var.setOnDismissListener(new a7(er1Var, (byte) 3));
                wu1Var.E0.I0();
                wu1Var.G0.R = false;
                ImageView imageView = er1Var.w;
                wu1Var.ac(imageView);
                if (imageView != wu1Var.C1) {
                    z = true;
                } else {
                    z = false;
                }
                wu1Var.F6(false, z, 0.3f);
                wu1Var.P7(false);
                rs1 rs1Var = wu1Var.S3;
                if (rs1Var != null) {
                    rs1Var.d(true, 1);
                }
                UndoView undoView = wu1Var.R3;
                if (undoView != null) {
                    undoView.d(true, 1);
                }
                xr1 xr1Var = wu1Var.e0;
                if (xr1Var != null && xr1Var.getEditField() != null) {
                    wu1Var.e0.getEditField().setAllowDrawCursor(false);
                }
            }
        }
    }

    @Override
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        View view;
        er1 er1Var = (er1) this.b;
        if (!er1Var.e && (view = er1Var.a) != null) {
            view.callOnClick();
            er1Var.e = true;
            return true;
        }
        return false;
    }

    @Override
    public final void p0() {
        ((xm7) this.b).b();
    }

    @Override
    public final boolean q0(hc2 hc2Var, wjc wjcVar) {
        return false;
    }

    @Override
    public final void r(bca bcaVar) {
        gl5 gl5Var = (gl5) bcaVar;
        hk5 hk5Var = (hk5) this.b;
        hk5Var.K.r(hk5Var);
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
    public final void v(oy2 oy2Var) {
        kp7 kp7Var = (kp7) this.b;
        kp7Var.w1 = true;
        String str = oy2Var.c;
        kp7Var.G1.setText(str);
        kp7Var.B0(str, oy2Var);
        kp7Var.w1 = false;
        pm.i3(new pt6(this, (byte) 21), 300L);
        kp7Var.I1.requestFocus();
        jp7 jp7Var = kp7Var.I1;
        jp7Var.setSelection(jp7Var.length());
    }

    @Override
    public final void v1() {
        ((xm7) this.b).e.execute(new pt6(this, (byte) 16));
    }

    @Override
    public final boolean w0(hc2 hc2Var) {
        return false;
    }

    @Override
    public final void x(o1 o1Var) {
        ws7.f(((xb8) this.b).g2).d(o1Var);
    }

    @Override
    public final int x0() {
        return 0;
    }

    @Override
    public final void x1(float f) {
        oh8 oh8Var = (oh8) this.b;
        jc8.e(oh8Var.u1).k(String.valueOf(c21.a.indexOf(oh8Var.A0.getCurrentBrush())), f);
        kjb kjbVar = oh8Var.p1;
        kjbVar.c = f;
        oh8Var.o0(kjbVar, null);
    }

    @Override
    public final int y0() {
        return 0;
    }

    @Override
    public final boolean y1() {
        return false;
    }

    @Override
    public final void z0() {
        od8 od8Var = ((pd8) this.b).a;
        if (od8Var != null) {
            ((ng8) od8Var).a.i0.invalidate();
        }
    }

    @Override
    public final void z1() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("image/*");
            ((hr5) this.b).a.startActivityForResult(intent, 14);
        } catch (Exception e) {
            qe4.g(e, true);
        }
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
    public final void f() {
    }

    @Override
    public final void i2() {
    }

    @Override
    public final void m() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void p1() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void s0() {
    }

    @Override
    public final void y() {
    }

    @Override
    public final void z() {
    }

    private final void b2(TLObject tLObject) {
    }

    private final void h2(kxb kxbVar) {
    }

    @Override
    public final void A(hc2 hc2Var) {
    }

    @Override
    public final void D(hc2 hc2Var) {
    }

    @Override
    public final void F0(hc2 hc2Var) {
    }

    @Override
    public final void I0(Object obj) {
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
    public final void V(s8d s8dVar) {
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
    public final void d0(z77 z77Var) {
    }

    @Override
    public final void e(dpf dpfVar) {
    }

    @Override
    public final void e0(String str) {
    }

    @Override
    public final void e1(hc2 hc2Var) {
    }

    @Override
    public final void i0(hc2 hc2Var) {
    }

    @Override
    public final void k2(hc2 hc2Var) {
    }

    @Override
    public final void n1(w77 w77Var) {
    }

    @Override
    public final void q(hc2 hc2Var) {
    }

    @Override
    public final void w1(hc2 hc2Var) {
    }

    public ej4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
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
    public final void T1(hc2 hc2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override
    public final void f0(hc2 hc2Var, int i) {
    }

    @Override
    public final void k0(hc2 hc2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override
    public final void m1(hc2 hc2Var, boolean z) {
    }

    @Override
    public final void q1(hc2 hc2Var, int i) {
    }

    @Override
    public final void t(hc2 hc2Var, gfc gfcVar) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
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
    public final void I1(hc2 hc2Var, TLObject tLObject, boolean z) {
    }

    @Override
    public final void P0(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void X1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void c2(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void d1(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void m0(hc2 hc2Var, int i, int i2) {
    }

    @Override
    public final void r1(hc2 hc2Var, boolean z, boolean z2) {
    }

    @Override
    public final void w(hc2 hc2Var, float f, float f2) {
    }

    @Override
    public final void M0(hc2 hc2Var, toc tocVar, mfc mfcVar, int i) {
    }

    @Override
    public final void Q1(hc2 hc2Var, s8d s8dVar, float f, float f2) {
    }

    @Override
    public final void R0(hc2 hc2Var, s8d s8dVar, TLRPC.Document document, String str) {
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }

    @Override
    public final void r0(hc2 hc2Var, float f, float f2, boolean z) {
    }

    @Override
    public final void G(hc2 hc2Var, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void a1(hc2 hc2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override
    public final void o(hc2 hc2Var, rqc rqcVar, boolean z, float f, float f2) {
    }

    @Override
    public final void c0(hc2 hc2Var, iqb iqbVar, int i, float f, float f2, boolean z) {
    }

    @Override
    public final void u1(z77 z77Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}
