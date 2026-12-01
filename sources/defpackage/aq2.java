package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
public final class aq2 extends yx0 implements kr7, y94, pg3 {
    public static final int L1 = 0;
    public final c45 A1;
    public final View B1;
    public final iq2 C1;
    public final boolean D1;
    public final u61 E1;
    public final Paint F1;
    public ArrayList G1;
    public String H1;
    public String I1;
    public kt5 J1;
    public kt5 K1;
    public final qm0 h1;
    public final qm0 i1;
    public final vr1 j1;
    public final long k1;
    public TLRPC.Chat l1;
    public boolean m1;
    public o51 n1;
    public o51 o1;
    public final e p1;
    public final vp2 q1;
    public final up2 r1;
    public final up2 s1;
    public final ps4 t1;
    public final ps4 u1;
    public final zi4 v1;
    public final vec w1;
    public final sb x1;
    public final sb y1;
    public final c45 z1;

    public aq2(e eVar, long j, ArrayList arrayList, u61 u61Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        q53 q53Var = q53.h;
        this.h1 = new qm0(1, this, q53Var, 350L, false);
        this.i1 = new qm0(2, this, q53Var, 350L, false);
        this.z1 = new c45(2);
        this.A1 = new c45(8);
        Paint paint = new Paint(1);
        this.F1 = paint;
        kt5 kt5Var = kt5.e;
        this.J1 = kt5Var;
        this.K1 = kt5Var;
        gl.T(getWindow());
        this.p1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.D1 = z;
        this.G1 = arrayList;
        this.E1 = u61Var;
        Context context = eVar.getContext();
        or7.f(this.a).b(this, or7.T);
        or7.f(this.a).b(this, 2);
        int i = etb.a7;
        paint.setColor(etb.v0(i, this.H0));
        I(i);
        this.b = new wp2(this, context);
        vr1 vr1Var = new vr1((byte) 1, context, this);
        this.j1 = vr1Var;
        int i2 = this.s0;
        vr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.j1, vxe.e(-1, -1, 119));
        this.x1 = new sb((byte) 9, context, this);
        this.y1 = new sb((byte) 9, context, this);
        ps4 ps4Var = new ps4(context, this.H0);
        this.t1 = ps4Var;
        ps4Var.setCloseButtonVisible(true);
        ps4Var.y = true;
        ps4Var.updateColors();
        String M0 = ue6.M0(2131745554, null);
        l7 l7Var = ps4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new sp2(this, (byte) 0));
        ps4Var.setVisibility(8);
        ps4 ps4Var2 = new ps4(context, this.H0);
        this.u1 = ps4Var2;
        ps4Var2.setCloseButtonVisible(true);
        ps4Var2.y = true;
        ps4Var2.updateColors();
        String M02 = ue6.M0(2131745554, null);
        l7 l7Var2 = ps4Var2.r;
        l7Var2.setHint(M02);
        l7Var2.addTextChangedListener(new sp2(this, (byte) 1));
        ps4Var2.setVisibility(8);
        vec vecVar = new vec(context, this.a, 0, false, new op2(this, (byte) 0), new pp2(this, (byte) 0), null, this.H0);
        this.w1 = vecVar;
        vecVar.j(new tp2(this, (byte) 0));
        vecVar.setClipToPadding(false);
        vecVar.setVisibility(8);
        vecVar.x1();
        vecVar.g3.r = false;
        vecVar.setPadding(0, gl.M(52.0f) + gl.m, 0, gl.n);
        zi4 zi4Var = new zi4(eVar);
        this.v1 = zi4Var;
        zi4Var.setVisibility(8);
        zi4Var.setBackground(null);
        zi4Var.setChatPreviewDelegate(new rcf((byte) 15));
        zi4Var.setUiCallback(new sed(this));
        zi4Var.b.setClipToPadding(false);
        this.B1 = new View(getContext());
        Context context2 = getContext();
        atb atbVar = this.H0;
        iq2 iq2Var = new iq2(context2, atbVar, new p31((FrameLayout) this.b, atbVar), this.a, j);
        this.C1 = iq2Var;
        iq2Var.h = new ni2(this, eVar, false, (byte) 17);
        this.k1 = j;
        this.l1 = fg7.s1(this.a).M0(Long.valueOf(j));
        fg7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.l1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.m1 = z2;
        qj4 qj4Var = new qj4(2131232710, 4, bh3.t(chat));
        qj4Var.f = this.l1;
        qj4Var.h = false;
        ArrayList arrayList2 = ps4Var.H;
        arrayList2.add(qj4Var);
        ps4Var.K = arrayList2.size() - 1;
        ps4Var.f();
        o0(etb.v0(i, this.H0));
        this.r1 = new up2(this, context, (byte) 1);
        this.q1 = new vp2(this, context);
        this.s1 = new up2(this, context, (byte) 0);
        this.j1.setAdapter(new pn2(this, (byte) 1));
        ps4Var.setCloseButtonOnClickListener(new qp2(this, (byte) 0));
        ps4Var2.setCloseButtonOnClickListener(new qp2(this, (byte) 1));
        iq2Var.d();
        fg7.s1(this.a).e3(0, j, true);
        h31.a((FrameLayout) this.b, new az((byte) 7));
        ViewGroup viewGroup = this.b;
        pp2 pp2Var = new pp2(this, (byte) 1);
        WeakHashMap weakHashMap = pmc.a;
        hmc.i(viewGroup, pp2Var);
    }

    @Override
    public final boolean A() {
        if (!this.h1.f && !this.i1.f) {
            View currentView = this.j1.getCurrentView();
            if (currentView instanceof yp2) {
                return ((yp2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final void A0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = ae2.V(chat);
        if (!ae2.T(chat)) {
            hd hdVar = new hd(3, null, getContext());
            hdVar.q(250L);
            fg7.s1(this.a).R(getContext(), -j2, null, new qo2(this, hdVar, j, z, (byte) 1), null);
            return;
        }
        fg7.s1(this.a).Z2(j2, j, false, z, new rp2(this, V, (byte) 0));
    }

    public final void B0(hdc hdcVar) {
        Object obj = hdcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.D1) {
                this.E1.a(chat);
                dismiss();
                return;
            }
            new mo2(getContext(), this.l1, -chat.id, new gy1(this, chat, (byte) 10)).show();
        }
    }

    @Override
    public final void F() {
        or7.f(this.a).n(this, or7.T);
        or7.f(this.a).n(this, 2);
        super.F();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = or7.T;
        long j = this.k1;
        vp2 vp2Var = this.q1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                vp2Var.d.g3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = fg7.s5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(j));
                this.l1 = M0;
                vp2Var.a.setTitle(bh3.l(M0));
                vp2Var.h.g(this.l1, vp2Var.n);
            }
        }
    }

    @Override
    public final void k(tg3 tg3Var) {
        if (fg7.s1(this.a).O1().J(tg3Var.getDialogId())) {
            e eVar = this.p1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), tg3Var.getDialogId(), mbb.a((ub9) tg3Var.getParent()));
        }
    }

    @Override
    public final void l0() {
        Paint paint = this.F1;
        try {
            super.l0();
            int v0 = etb.v0(etb.a7, this.H0);
            if (paint.getColor() != v0) {
                o0(v0);
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void o(tg3 tg3Var) {
        TLRPC.TL_forumTopic f;
        if (tg3Var.getMessage() != null && (f = fg7.s1(this.a).h4.f(-tg3Var.getDialogId(), z77.b2(this.a, tg3Var.getMessage().k, true, false))) != null) {
            qq4.n(this.p1, -tg3Var.getDialogId(), f, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        vr1 vr1Var = this.j1;
        if (vr1Var.getCurrentPosition() > 0) {
            if (vr1Var.getCurrentPosition() == 2) {
                qm0 qm0Var = this.i1;
                if (qm0Var.f) {
                    this.s1.d.f3.g1(1, this.K1.b);
                    qm0Var.a(false, true);
                    this.p0 = true;
                    ps4 ps4Var = this.u1;
                    gl.u1(ps4Var.r);
                    ps4Var.r.clearFocus();
                    return;
                }
            }
            vr1Var.E(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void v(int i, float f, float f2, z94 z94Var) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = 8;
        if (i == 1) {
            float a = wqe.a(f);
            float S1 = gl.S1(0.9f, 1.0f, a);
            vp2 vp2Var = this.q1;
            vp2Var.a.setAlpha(a);
            vp2Var.a.setScaleX(S1);
            vp2Var.a.setScaleY(S1);
            a aVar = vp2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float S12 = gl.S1(0.9f, 1.0f, f);
            ps4 ps4Var = this.t1;
            ps4Var.setAlpha(f);
            ps4Var.setScaleX(S12);
            ps4Var.setScaleY(S12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            ps4Var.setVisibility(i7);
            vp2Var.d.setAlpha(a);
            vec vecVar = vp2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            vecVar.setVisibility(i8);
            this.n1.setAlpha(a);
            this.n1.setScaleX(gl.S1(0.95f, 1.0f, a));
            this.n1.setScaleY(gl.S1(0.95f, 1.0f, a));
            o51 o51Var = this.n1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            o51Var.setVisibility(i9);
            zi4 zi4Var = this.v1;
            zi4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            zi4Var.setVisibility(i10);
            this.b.invalidate();
            this.x1.invalidate();
        }
        if (i == 2) {
            float a2 = wqe.a(f);
            float S13 = gl.S1(0.9f, 1.0f, a2);
            up2 up2Var = this.s1;
            up2Var.a.setAlpha(a2);
            up2Var.a.setScaleX(S13);
            up2Var.a.setScaleY(S13);
            a aVar2 = up2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float S14 = gl.S1(0.9f, 1.0f, f);
            ps4 ps4Var2 = this.u1;
            ps4Var2.setAlpha(f);
            ps4Var2.setScaleX(S14);
            ps4Var2.setScaleY(S14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            ps4Var2.setVisibility(i3);
            up2Var.d.setAlpha(a2);
            vec vecVar2 = up2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            vecVar2.setVisibility(i4);
            if (!this.D1) {
                this.o1.setAlpha(a2);
                this.o1.setScaleX(gl.S1(0.95f, 1.0f, a2));
                this.o1.setScaleY(gl.S1(0.95f, 1.0f, a2));
                o51 o51Var2 = this.o1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                o51Var2.setVisibility(i5);
            }
            vec vecVar3 = this.w1;
            vecVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            vecVar3.setVisibility(i11);
            this.b.invalidate();
            this.y1.invalidate();
        }
    }

    public final boolean y0(hdc hdcVar) {
        Object obj = hdcVar.H;
        if (obj instanceof gp2) {
            gp2 gp2Var = (gp2) obj;
            long j = gp2Var.a;
            TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-j));
            TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(j));
            e eVar = this.p1;
            if (X1 != null) {
                eVar.presentFragment(ov1.ga(X1.id));
                return true;
            } else if (!ae2.t0(M0) && !ae2.j0(M0)) {
                new bp2(getContext(), M0, new kb2(this, gp2Var, (byte) 21)).show();
                return true;
            } else {
                eVar.presentFragment(ov1.ga(-M0.id));
                return true;
            }
        }
        return false;
    }

    public final void z0(ArrayList arrayList, boolean z) {
        String str;
        String str2;
        int i = 0;
        if (!z) {
            arrayList.add(hdc.F(99, (int) (gl.q.y * 0.35f)));
            arrayList.add(hdc.F(0, gl.M(56.0f)));
        }
        if (this.G1 != null) {
            if (z && (str2 = this.I1) != null) {
                str = str2.toLowerCase();
            } else {
                str = null;
            }
            ArrayList arrayList2 = this.G1;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (z && !TextUtils.isEmpty(str)) {
                    String str3 = chat.title;
                    if (str3 != null && str3.toLowerCase().contains(str)) {
                        arrayList.add(hdc.x(chat));
                    }
                } else {
                    arrayList.add(hdc.x(chat));
                }
            }
        }
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(tg3 tg3Var) {
    }

    @Override
    public final void w(tg3 tg3Var) {
    }

    @Override
    public final void D(float f, int i) {
    }

    public aq2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
