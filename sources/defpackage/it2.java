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
public final class it2 extends d01 implements a38, ag4, rl3 {
    public static final int O1 = 0;
    public final wb A1;
    public final wb B1;
    public final cd5 C1;
    public final cd5 D1;
    public final View E1;
    public final qt2 F1;
    public final boolean G1;
    public final f91 H1;
    public final Paint I1;
    public ArrayList J1;
    public String K1;
    public String L1;
    public t26 M1;
    public t26 N1;
    public final bp0 k1;
    public final bp0 l1;
    public final zt1 m1;
    public final long n1;
    public TLRPC.Chat o1;
    public boolean p1;
    public z71 q1;
    public z71 r1;
    public final e s1;
    public final dt2 t1;
    public final ct2 u1;
    public final ct2 v1;
    public final iz4 w1;
    public final iz4 x1;
    public final op4 y1;
    public final cee z1;

    public it2(e eVar, long j, ArrayList arrayList, f91 f91Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        d93 d93Var = d93.h;
        this.k1 = new bp0(1, this, d93Var, 350L, false);
        this.l1 = new bp0(2, this, d93Var, 350L, false);
        this.C1 = new cd5(2);
        this.D1 = new cd5(8);
        Paint paint = new Paint(1);
        this.I1 = paint;
        t26 t26Var = t26.e;
        this.M1 = t26Var;
        this.N1 = t26Var;
        an.T(getWindow());
        this.s1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.G1 = z;
        this.J1 = arrayList;
        this.H1 = f91Var;
        Context context = eVar.getContext();
        e38.f(this.a).b(this, e38.V);
        e38.f(this.a).b(this, 2);
        int i = ord.U6;
        paint.setColor(ord.u0(i, this.K0));
        G(i);
        this.b = new et2(this, context);
        zt1 zt1Var = new zt1((byte) 1, context, this);
        this.m1 = zt1Var;
        int i2 = this.v0;
        zt1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.m1, tzg.e(-1, -1, 119));
        this.A1 = new wb((byte) 9, context, this);
        this.B1 = new wb((byte) 9, context, this);
        iz4 iz4Var = new iz4(context, this.K0);
        this.w1 = iz4Var;
        iz4Var.setCloseButtonVisible(true);
        iz4Var.y = true;
        iz4Var.updateColors();
        String M0 = qo6.M0(2131745398, null);
        n7 n7Var = iz4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new bt2(this, (byte) 0));
        iz4Var.setVisibility(8);
        iz4 iz4Var2 = new iz4(context, this.K0);
        this.x1 = iz4Var2;
        iz4Var2.setCloseButtonVisible(true);
        iz4Var2.y = true;
        iz4Var2.updateColors();
        String M02 = qo6.M0(2131745398, null);
        n7 n7Var2 = iz4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new bt2(this, (byte) 1));
        iz4Var2.setVisibility(8);
        cee ceeVar = new cee(context, this.a, 0, false, new xs2(this, (byte) 0), new ys2(this, (byte) 0), null, this.K0);
        this.z1 = ceeVar;
        ceeVar.l(new ts2(this, (byte) 1));
        ceeVar.setClipToPadding(false);
        ceeVar.setVisibility(8);
        ceeVar.z1();
        ceeVar.j3.r = false;
        ceeVar.setPadding(0, an.M(52.0f) + an.m, 0, an.n);
        op4 op4Var = new op4(eVar);
        this.y1 = op4Var;
        op4Var.setVisibility(8);
        op4Var.setBackground(null);
        op4Var.setChatPreviewDelegate(new zn2((byte) 16));
        op4Var.setUiCallback(new xv6(this));
        op4Var.b.setClipToPadding(false);
        this.E1 = new View(getContext());
        Context context2 = getContext();
        krd krdVar = this.K0;
        qt2 qt2Var = new qt2(context2, krdVar, new x51((FrameLayout) this.b, krdVar), this.a, j);
        this.F1 = qt2Var;
        qt2Var.h = new sl2(this, eVar, (byte) 16);
        this.n1 = j;
        this.o1 = kq7.w1(this.a).O0(Long.valueOf(j));
        kq7.w1(this.a).P0(j);
        TLRPC.Chat chat = this.o1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p1 = z2;
        eq4 eq4Var = new eq4(2131232721, 4, dm3.t(chat));
        eq4Var.f = this.o1;
        eq4Var.h = false;
        ArrayList arrayList2 = iz4Var.K;
        arrayList2.add(eq4Var);
        iz4Var.N = arrayList2.size() - 1;
        iz4Var.f();
        p0(ord.u0(i, this.K0));
        this.u1 = new ct2(this, context, (byte) 1);
        this.t1 = new dt2(this, context);
        this.v1 = new ct2(this, context, (byte) 0);
        this.m1.setAdapter(new xq2(this, (byte) 1));
        iz4Var.setCloseButtonOnClickListener(new zs2(this, (byte) 0));
        iz4Var2.setCloseButtonOnClickListener(new zs2(this, (byte) 1));
        qt2Var.d();
        kq7.w1(this.a).j3(0, j, true);
        q51.a((FrameLayout) this.b, new d10((byte) 6));
        ViewGroup viewGroup = this.b;
        ys2 ys2Var = new ys2(this, (byte) 1);
        WeakHashMap weakHashMap = sne.a;
        kne.i(viewGroup, ys2Var);
    }

    public final void A0(ArrayList arrayList, boolean z) {
        String str;
        String str2;
        int i = 0;
        if (!z) {
            arrayList.add(lce.G(99, (int) (an.q.y * 0.35f)));
            arrayList.add(lce.G(0, an.M(56.0f)));
        }
        if (this.J1 != null) {
            if (z && (str2 = this.L1) != null) {
                str = str2.toLowerCase();
            } else {
                str = null;
            }
            ArrayList arrayList2 = this.J1;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                if (z && !TextUtils.isEmpty(str)) {
                    String str3 = chat.title;
                    if (str3 != null && str3.toLowerCase().contains(str)) {
                        arrayList.add(lce.x(chat));
                    }
                } else {
                    arrayList.add(lce.x(chat));
                }
            }
        }
    }

    public final void B0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = yg2.V(chat);
        if (!yg2.T(chat)) {
            df dfVar = new df(3, null, getContext());
            dfVar.r(250L);
            kq7.w1(this.a).R(getContext(), -j2, null, new zr2(this, dfVar, j, z, (byte) 1), null);
            return;
        }
        kq7.w1(this.a).d3(j2, j, false, z, new at2(this, V, (byte) 0));
    }

    @Override
    public final void C() {
        e38.f(this.a).n(this, e38.V);
        e38.f(this.a).n(this, 2);
        super.C();
    }

    public final void C0(lce lceVar) {
        Object obj = lceVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.G1) {
                this.H1.a(chat);
                dismiss();
                return;
            }
            new ur2(getContext(), this.o1, -chat.id, new pw1(this, chat, (byte) 12)).show();
        }
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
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
            float a = ttg.a(f);
            float V1 = an.V1(0.9f, 1.0f, a);
            dt2 dt2Var = this.t1;
            dt2Var.a.setAlpha(a);
            dt2Var.a.setScaleX(V1);
            dt2Var.a.setScaleY(V1);
            a aVar = dt2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float V12 = an.V1(0.9f, 1.0f, f);
            iz4 iz4Var = this.w1;
            iz4Var.setAlpha(f);
            iz4Var.setScaleX(V12);
            iz4Var.setScaleY(V12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            iz4Var.setVisibility(i7);
            dt2Var.d.setAlpha(a);
            cee ceeVar = dt2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            ceeVar.setVisibility(i8);
            this.q1.setAlpha(a);
            this.q1.setScaleX(an.V1(0.95f, 1.0f, a));
            this.q1.setScaleY(an.V1(0.95f, 1.0f, a));
            z71 z71Var = this.q1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            z71Var.setVisibility(i9);
            op4 op4Var = this.y1;
            op4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            op4Var.setVisibility(i10);
            this.b.invalidate();
            this.A1.invalidate();
        }
        if (i == 2) {
            float a2 = ttg.a(f);
            float V13 = an.V1(0.9f, 1.0f, a2);
            ct2 ct2Var = this.v1;
            ct2Var.a.setAlpha(a2);
            ct2Var.a.setScaleX(V13);
            ct2Var.a.setScaleY(V13);
            a aVar2 = ct2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float V14 = an.V1(0.9f, 1.0f, f);
            iz4 iz4Var2 = this.x1;
            iz4Var2.setAlpha(f);
            iz4Var2.setScaleX(V14);
            iz4Var2.setScaleY(V14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            iz4Var2.setVisibility(i3);
            ct2Var.d.setAlpha(a2);
            cee ceeVar2 = ct2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            ceeVar2.setVisibility(i4);
            if (!this.G1) {
                this.r1.setAlpha(a2);
                this.r1.setScaleX(an.V1(0.95f, 1.0f, a2));
                this.r1.setScaleY(an.V1(0.95f, 1.0f, a2));
                z71 z71Var2 = this.r1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                z71Var2.setVisibility(i5);
            }
            cee ceeVar3 = this.z1;
            ceeVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            ceeVar3.setVisibility(i11);
            this.b.invalidate();
            this.B1.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = e38.V;
        long j = this.n1;
        dt2 dt2Var = this.t1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                dt2Var.d.j3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = kq7.A5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(j));
                this.o1 = O0;
                dt2Var.a.setTitle(dm3.l(O0));
                dt2Var.h.g(this.o1, dt2Var.n);
            }
        }
    }

    @Override
    public final void k(vl3 vl3Var) {
        if (kq7.w1(this.a).S1().J(vl3Var.getDialogId())) {
            e eVar = this.s1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), vl3Var.getDialogId(), vpb.a((oo9) vl3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void m0() {
        Paint paint = this.I1;
        try {
            super.m0();
            int u0 = ord.u0(ord.U6, this.K0);
            if (paint.getColor() != u0) {
                p0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void o(vl3 vl3Var) {
        TLRPC.TL_forumTopic g;
        if (vl3Var.getMessage() != null && (g = kq7.w1(this.a).m4.g(-vl3Var.getDialogId(), vh7.i2(this.a, vl3Var.getMessage().k, true, false))) != null) {
            jx4.m(this.s1, -vl3Var.getDialogId(), g, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        zt1 zt1Var = this.m1;
        if (zt1Var.getCurrentPosition() > 0) {
            if (zt1Var.getCurrentPosition() == 2) {
                bp0 bp0Var = this.l1;
                if (bp0Var.f) {
                    this.v1.d.i3.g1(1, this.N1.b);
                    bp0Var.a(false, true);
                    this.s0 = true;
                    iz4 iz4Var = this.x1;
                    an.x1(iz4Var.r);
                    iz4Var.r.clearFocus();
                    return;
                }
            }
            zt1Var.E(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final boolean z() {
        if (!this.k1.f && !this.l1.f) {
            View currentView = this.m1.getCurrentView();
            if (currentView instanceof gt2) {
                return ((gt2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final boolean z0(lce lceVar) {
        Object obj = lceVar.H;
        if (obj instanceof os2) {
            os2 os2Var = (os2) obj;
            long j = os2Var.a;
            TLRPC.Chat O0 = kq7.w1(this.a).O0(Long.valueOf(-j));
            TLRPC.User b2 = kq7.w1(this.a).b2(Long.valueOf(j));
            e eVar = this.s1;
            if (b2 != null) {
                eVar.presentFragment(rx1.ra(b2.id));
                return true;
            } else if (!yg2.t0(O0) && !yg2.j0(O0)) {
                new js2(getContext(), O0, new ce2(this, os2Var, (byte) 22)).show();
                return true;
            } else {
                eVar.presentFragment(rx1.ra(-O0.id));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(vl3 vl3Var) {
    }

    @Override
    public final void v(vl3 vl3Var) {
    }

    @Override
    public final void e0(float f, int i) {
    }

    public it2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
