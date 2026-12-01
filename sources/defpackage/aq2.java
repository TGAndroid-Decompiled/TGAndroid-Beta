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
public final class aq2 extends yx0 implements jr7, z94, pg3 {
    public static final int L1 = 0;
    public final d45 A1;
    public final View B1;
    public final iq2 C1;
    public final boolean D1;
    public final u61 E1;
    public final Paint F1;
    public ArrayList G1;
    public String H1;
    public String I1;
    public lt5 J1;
    public lt5 K1;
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
    public final qs4 t1;
    public final qs4 u1;
    public final aj4 v1;
    public final tec w1;
    public final sb x1;
    public final sb y1;
    public final d45 z1;

    public aq2(e eVar, long j, ArrayList arrayList, u61 u61Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        q53 q53Var = q53.h;
        this.h1 = new qm0(1, this, q53Var, 350L, false);
        this.i1 = new qm0(2, this, q53Var, 350L, false);
        this.z1 = new d45(2);
        this.A1 = new d45(8);
        Paint paint = new Paint(1);
        this.F1 = paint;
        lt5 lt5Var = lt5.e;
        this.J1 = lt5Var;
        this.K1 = lt5Var;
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
        nr7.f(this.a).b(this, nr7.T);
        nr7.f(this.a).b(this, 2);
        int i = ctb.a7;
        paint.setColor(ctb.v0(i, this.H0));
        I(i);
        this.b = new wp2(this, context);
        vr1 vr1Var = new vr1((byte) 1, context, this);
        this.j1 = vr1Var;
        int i2 = this.s0;
        vr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.j1, uxe.e(-1, -1, 119));
        this.x1 = new sb((byte) 9, context, this);
        this.y1 = new sb((byte) 9, context, this);
        qs4 qs4Var = new qs4(context, this.H0);
        this.t1 = qs4Var;
        qs4Var.setCloseButtonVisible(true);
        qs4Var.y = true;
        qs4Var.updateColors();
        String M0 = ve6.M0(2131745556, null);
        l7 l7Var = qs4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new sp2(this, (byte) 0));
        qs4Var.setVisibility(8);
        qs4 qs4Var2 = new qs4(context, this.H0);
        this.u1 = qs4Var2;
        qs4Var2.setCloseButtonVisible(true);
        qs4Var2.y = true;
        qs4Var2.updateColors();
        String M02 = ve6.M0(2131745556, null);
        l7 l7Var2 = qs4Var2.r;
        l7Var2.setHint(M02);
        l7Var2.addTextChangedListener(new sp2(this, (byte) 1));
        qs4Var2.setVisibility(8);
        tec tecVar = new tec(context, this.a, 0, false, new op2(this, (byte) 0), new pp2(this, (byte) 0), null, this.H0);
        this.w1 = tecVar;
        tecVar.j(new tp2(this, (byte) 0));
        tecVar.setClipToPadding(false);
        tecVar.setVisibility(8);
        tecVar.x1();
        tecVar.g3.r = false;
        tecVar.setPadding(0, gl.M(52.0f) + gl.m, 0, gl.n);
        aj4 aj4Var = new aj4(eVar);
        this.v1 = aj4Var;
        aj4Var.setVisibility(8);
        aj4Var.setBackground(null);
        aj4Var.setChatPreviewDelegate(new qcf((byte) 15));
        aj4Var.setUiCallback(new red(this));
        aj4Var.b.setClipToPadding(false);
        this.B1 = new View(getContext());
        Context context2 = getContext();
        ysb ysbVar = this.H0;
        iq2 iq2Var = new iq2(context2, ysbVar, new p31((FrameLayout) this.b, ysbVar), this.a, j);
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
        qj4 qj4Var = new qj4(2131232709, 4, bh3.t(chat));
        qj4Var.f = this.l1;
        qj4Var.h = false;
        ArrayList arrayList2 = qs4Var.H;
        arrayList2.add(qj4Var);
        qs4Var.K = arrayList2.size() - 1;
        qs4Var.f();
        o0(ctb.v0(i, this.H0));
        this.r1 = new up2(this, context, (byte) 1);
        this.q1 = new vp2(this, context);
        this.s1 = new up2(this, context, (byte) 0);
        this.j1.setAdapter(new pn2(this, (byte) 1));
        qs4Var.setCloseButtonOnClickListener(new qp2(this, (byte) 0));
        qs4Var2.setCloseButtonOnClickListener(new qp2(this, (byte) 1));
        iq2Var.d();
        fg7.s1(this.a).e3(0, j, true);
        h31.a((FrameLayout) this.b, new az((byte) 7));
        ViewGroup viewGroup = this.b;
        pp2 pp2Var = new pp2(this, (byte) 1);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(viewGroup, pp2Var);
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

    public final void B0(fdc fdcVar) {
        Object obj = fdcVar.H;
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
        nr7.f(this.a).n(this, nr7.T);
        nr7.f(this.a).n(this, 2);
        super.F();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = nr7.T;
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
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), tg3Var.getDialogId(), lbb.a((tb9) tg3Var.getParent()));
        }
    }

    @Override
    public final void l0() {
        Paint paint = this.F1;
        try {
            super.l0();
            int v0 = ctb.v0(ctb.a7, this.H0);
            if (paint.getColor() != v0) {
                o0(v0);
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void o(tg3 tg3Var) {
        TLRPC.TL_forumTopic f;
        if (tg3Var.getMessage() != null && (f = fg7.s1(this.a).h4.f(-tg3Var.getDialogId(), a87.b2(this.a, tg3Var.getMessage().k, true, false))) != null) {
            rq4.n(this.p1, -tg3Var.getDialogId(), f, 0);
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
                    qs4 qs4Var = this.u1;
                    gl.u1(qs4Var.r);
                    qs4Var.r.clearFocus();
                    return;
                }
            }
            vr1Var.E(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void v(int i, float f, float f2, aa4 aa4Var) {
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
            float a = vqe.a(f);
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
            qs4 qs4Var = this.t1;
            qs4Var.setAlpha(f);
            qs4Var.setScaleX(S12);
            qs4Var.setScaleY(S12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            qs4Var.setVisibility(i7);
            vp2Var.d.setAlpha(a);
            tec tecVar = vp2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            tecVar.setVisibility(i8);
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
            aj4 aj4Var = this.v1;
            aj4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            aj4Var.setVisibility(i10);
            this.b.invalidate();
            this.x1.invalidate();
        }
        if (i == 2) {
            float a2 = vqe.a(f);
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
            qs4 qs4Var2 = this.u1;
            qs4Var2.setAlpha(f);
            qs4Var2.setScaleX(S14);
            qs4Var2.setScaleY(S14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            qs4Var2.setVisibility(i3);
            up2Var.d.setAlpha(a2);
            tec tecVar2 = up2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            tecVar2.setVisibility(i4);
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
            tec tecVar3 = this.w1;
            tecVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            tecVar3.setVisibility(i11);
            this.b.invalidate();
            this.y1.invalidate();
        }
    }

    public final boolean y0(fdc fdcVar) {
        Object obj = fdcVar.H;
        if (obj instanceof gp2) {
            gp2 gp2Var = (gp2) obj;
            long j = gp2Var.a;
            TLRPC.Chat M0 = fg7.s1(this.a).M0(Long.valueOf(-j));
            TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(j));
            e eVar = this.p1;
            if (X1 != null) {
                eVar.presentFragment(ov1.fa(X1.id));
                return true;
            } else if (!ae2.t0(M0) && !ae2.j0(M0)) {
                new bp2(getContext(), M0, new kb2(this, gp2Var, (byte) 21)).show();
                return true;
            } else {
                eVar.presentFragment(ov1.fa(-M0.id));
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
            arrayList.add(fdc.F(99, (int) (gl.q.y * 0.35f)));
            arrayList.add(fdc.F(0, gl.M(56.0f)));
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
                        arrayList.add(fdc.x(chat));
                    }
                } else {
                    arrayList.add(fdc.x(chat));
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
