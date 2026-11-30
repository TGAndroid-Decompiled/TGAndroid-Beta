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
public final class hp2 extends nx0 implements hq7, d94, wf3 {
    public static final int P1 = 0;
    public final odc A1;
    public final tb B1;
    public final tb C1;
    public final f35 D1;
    public final f35 E1;
    public final View F1;
    public final pp2 G1;
    public final boolean H1;
    public final j61 I1;
    public final Paint J1;
    public ArrayList K1;
    public String L1;
    public String M1;
    public os5 N1;
    public os5 O1;
    public final fm0 l1;
    public final fm0 m1;
    public final kr1 n1;
    public final long o1;
    public TLRPC.Chat p1;
    public boolean q1;
    public d51 r1;
    public d51 s1;
    public final e t1;
    public final bp2 u1;
    public final ap2 v1;
    public final ap2 w1;
    public final tr4 x1;
    public final tr4 y1;
    public final ci4 z1;

    public hp2(e eVar, long j, ArrayList arrayList, j61 j61Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        v43 v43Var = v43.h;
        this.l1 = new fm0(1, this, v43Var, 350L, false);
        this.m1 = new fm0(2, this, v43Var, 350L, false);
        this.D1 = new f35(2);
        this.E1 = new f35(8);
        Paint paint = new Paint(1);
        this.J1 = paint;
        os5 os5Var = os5.e;
        this.N1 = os5Var;
        this.O1 = os5Var;
        hl.T(getWindow());
        this.t1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.H1 = z;
        this.K1 = arrayList;
        this.I1 = j61Var;
        Context context = eVar.getContext();
        lq7.f(this.a).b(this, lq7.T);
        lq7.f(this.a).b(this, 2);
        int i = xrb.a7;
        paint.setColor(xrb.v0(i, this.J0));
        L(i);
        this.b = new cp2(this, context);
        kr1 kr1Var = new kr1((byte) 1, context, this);
        this.n1 = kr1Var;
        int i2 = this.u0;
        kr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.n1, rwe.e(-1, -1, 119));
        this.B1 = new tb((byte) 9, context, this);
        this.C1 = new tb((byte) 9, context, this);
        tr4 tr4Var = new tr4(context, this.J0);
        this.x1 = tr4Var;
        tr4Var.setCloseButtonVisible(true);
        tr4Var.y = true;
        tr4Var.updateColors();
        String M0 = xd6.M0(2131745556, null);
        l7 l7Var = tr4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new zo2(this, (byte) 0));
        tr4Var.setVisibility(8);
        tr4 tr4Var2 = new tr4(context, this.J0);
        this.y1 = tr4Var2;
        tr4Var2.setCloseButtonVisible(true);
        tr4Var2.y = true;
        tr4Var2.updateColors();
        String M02 = xd6.M0(2131745556, null);
        l7 l7Var2 = tr4Var2.r;
        l7Var2.setHint(M02);
        l7Var2.addTextChangedListener(new zo2(this, (byte) 1));
        tr4Var2.setVisibility(8);
        odc odcVar = new odc(context, this.a, 0, false, new vo2(this, (byte) 0), new wo2(this, (byte) 0), null, this.J0);
        this.A1 = odcVar;
        odcVar.j(new y(this, (byte) 29));
        odcVar.setClipToPadding(false);
        odcVar.setVisibility(8);
        odcVar.u1();
        odcVar.g3.r = false;
        odcVar.setPadding(0, hl.M(52.0f) + hl.m, 0, hl.n);
        ci4 ci4Var = new ci4(eVar);
        this.z1 = ci4Var;
        ci4Var.setVisibility(8);
        ci4Var.setBackground(null);
        ci4Var.setChatPreviewDelegate(new obf((byte) 15));
        ci4Var.setUiCallback(new o15(this));
        ci4Var.b.setClipToPadding(false);
        this.F1 = new View(getContext());
        Context context2 = getContext();
        trb trbVar = this.J0;
        pp2 pp2Var = new pp2(context2, trbVar, new e31((FrameLayout) this.b, trbVar), this.a, j);
        this.G1 = pp2Var;
        pp2Var.h = new vz6(this, eVar, (byte) 15);
        this.o1 = j;
        this.p1 = ef7.s1(this.a).M0(Long.valueOf(j));
        ef7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.p1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.q1 = z2;
        ti4 ti4Var = new ti4(2131232709, 4, ig3.t(chat));
        ti4Var.f = this.p1;
        ti4Var.h = false;
        ArrayList arrayList2 = tr4Var.H;
        arrayList2.add(ti4Var);
        tr4Var.K = arrayList2.size() - 1;
        tr4Var.f();
        t0(xrb.v0(i, this.J0));
        this.v1 = new ap2(this, context, (byte) 1);
        this.u1 = new bp2(this, context);
        this.w1 = new ap2(this, context, (byte) 0);
        this.n1.setAdapter(new wm2(this, (byte) 1));
        tr4Var.setCloseButtonOnClickListener(new xo2(this, (byte) 0));
        tr4Var2.setCloseButtonOnClickListener(new xo2(this, (byte) 1));
        pp2Var.d();
        ef7.s1(this.a).e3(0, j, true);
        w21.a((FrameLayout) this.b, new oy((byte) 6));
        ViewGroup viewGroup = this.b;
        wo2 wo2Var = new wo2(this, (byte) 1);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(viewGroup, wo2Var);
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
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
            float a = ope.a(f);
            float S1 = hl.S1(0.9f, 1.0f, a);
            bp2 bp2Var = this.u1;
            bp2Var.a.setAlpha(a);
            bp2Var.a.setScaleX(S1);
            bp2Var.a.setScaleY(S1);
            a aVar = bp2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float S12 = hl.S1(0.9f, 1.0f, f);
            tr4 tr4Var = this.x1;
            tr4Var.setAlpha(f);
            tr4Var.setScaleX(S12);
            tr4Var.setScaleY(S12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            tr4Var.setVisibility(i7);
            bp2Var.d.setAlpha(a);
            odc odcVar = bp2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            odcVar.setVisibility(i8);
            this.r1.setAlpha(a);
            this.r1.setScaleX(hl.S1(0.95f, 1.0f, a));
            this.r1.setScaleY(hl.S1(0.95f, 1.0f, a));
            d51 d51Var = this.r1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            d51Var.setVisibility(i9);
            ci4 ci4Var = this.z1;
            ci4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            ci4Var.setVisibility(i10);
            this.b.invalidate();
            this.B1.invalidate();
        }
        if (i == 2) {
            float a2 = ope.a(f);
            float S13 = hl.S1(0.9f, 1.0f, a2);
            ap2 ap2Var = this.w1;
            ap2Var.a.setAlpha(a2);
            ap2Var.a.setScaleX(S13);
            ap2Var.a.setScaleY(S13);
            a aVar2 = ap2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float S14 = hl.S1(0.9f, 1.0f, f);
            tr4 tr4Var2 = this.y1;
            tr4Var2.setAlpha(f);
            tr4Var2.setScaleX(S14);
            tr4Var2.setScaleY(S14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            tr4Var2.setVisibility(i3);
            ap2Var.d.setAlpha(a2);
            odc odcVar2 = ap2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            odcVar2.setVisibility(i4);
            if (!this.H1) {
                this.s1.setAlpha(a2);
                this.s1.setScaleX(hl.S1(0.95f, 1.0f, a2));
                this.s1.setScaleY(hl.S1(0.95f, 1.0f, a2));
                d51 d51Var2 = this.s1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                d51Var2.setVisibility(i5);
            }
            odc odcVar3 = this.A1;
            odcVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            odcVar3.setVisibility(i11);
            this.b.invalidate();
            this.C1.invalidate();
        }
    }

    @Override
    public final boolean D() {
        if (!this.l1.f && !this.m1.f) {
            View currentView = this.n1.getCurrentView();
            if (currentView instanceof fp2) {
                return ((fp2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final boolean E0(acc accVar) {
        Object obj = accVar.H;
        if (obj instanceof no2) {
            no2 no2Var = (no2) obj;
            long j = no2Var.a;
            TLRPC.Chat M0 = ef7.s1(this.a).M0(Long.valueOf(-j));
            TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(j));
            e eVar = this.t1;
            if (X1 != null) {
                eVar.presentFragment(cv1.fa(X1.id));
                return true;
            } else if (!gd2.t0(M0) && !gd2.j0(M0)) {
                new io2(getContext(), M0, new ma2(this, no2Var, (byte) 22)).show();
                return true;
            } else {
                eVar.presentFragment(cv1.fa(-M0.id));
                return true;
            }
        }
        return false;
    }

    public final void F0(ArrayList arrayList, boolean z) {
        String str;
        String str2;
        int i = 0;
        if (!z) {
            arrayList.add(acc.E(99, (int) (hl.q.y * 0.35f)));
            arrayList.add(acc.E(0, hl.M(56.0f)));
        }
        if (this.K1 != null) {
            if (z && (str2 = this.M1) != null) {
                str = str2.toLowerCase();
            } else {
                str = null;
            }
            ArrayList arrayList2 = this.K1;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (z && !TextUtils.isEmpty(str)) {
                    String str3 = chat.title;
                    if (str3 != null && str3.toLowerCase().contains(str)) {
                        arrayList.add(acc.w(chat));
                    }
                } else {
                    arrayList.add(acc.w(chat));
                }
            }
        }
    }

    public final void G0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = gd2.V(chat);
        if (!gd2.T(chat)) {
            id idVar = new id(3, null, getContext());
            idVar.q(250L);
            ef7.s1(this.a).R(getContext(), -j2, null, new yn2(this, idVar, j, z, (byte) 1), null);
            return;
        }
        ef7.s1(this.a).Z2(j2, j, false, z, new yo2(this, V, (byte) 0));
    }

    @Override
    public final void H() {
        lq7.f(this.a).n(this, lq7.T);
        lq7.f(this.a).n(this, 2);
        super.H();
    }

    public final void H0(acc accVar) {
        Object obj = accVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.H1) {
                this.I1.a(chat);
                dismiss();
                return;
            }
            new un2(getContext(), this.p1, -chat.id, new ux1(this, chat, (byte) 10)).show();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = lq7.T;
        long j = this.o1;
        bp2 bp2Var = this.u1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                bp2Var.d.g3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = ef7.s5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat M0 = ef7.s1(this.a).M0(Long.valueOf(j));
                this.p1 = M0;
                bp2Var.a.setTitle(ig3.l(M0));
                bp2Var.h.g(this.p1, bp2Var.n);
            }
        }
    }

    @Override
    public final void k(ag3 ag3Var) {
        if (ef7.s1(this.a).O1().J(ag3Var.getDialogId())) {
            e eVar = this.t1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ag3Var.getDialogId(), hab.a((ra9) ag3Var.getParent()));
        }
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void o(ag3 ag3Var) {
        TLRPC.TL_forumTopic f;
        if (ag3Var.getMessage() != null && (f = ef7.s1(this.a).h4.f(-ag3Var.getDialogId(), a77.b2(this.a, ag3Var.getMessage().k, true, false))) != null) {
            up4.n(this.t1, -ag3Var.getDialogId(), f, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        kr1 kr1Var = this.n1;
        if (kr1Var.getCurrentPosition() > 0) {
            if (kr1Var.getCurrentPosition() == 2) {
                fm0 fm0Var = this.m1;
                if (fm0Var.f) {
                    this.w1.d.f3.g1(1, this.O1.b);
                    fm0Var.a(false, true);
                    this.r0 = true;
                    tr4 tr4Var = this.y1;
                    hl.u1(tr4Var.r);
                    tr4Var.r.clearFocus();
                    return;
                }
            }
            kr1Var.F(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void q0() {
        Paint paint = this.J1;
        try {
            super.q0();
            int v0 = xrb.v0(xrb.a7, this.J0);
            if (paint.getColor() != v0) {
                t0(v0);
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(ag3 ag3Var) {
    }

    @Override
    public final void v(ag3 ag3Var) {
    }

    @Override
    public final void X(float f, int i) {
    }

    public hp2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
