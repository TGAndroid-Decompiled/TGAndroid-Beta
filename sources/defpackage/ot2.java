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
public final class ot2 extends h01 implements r28, fg4, wl3 {
    public static final int O1 = 0;
    public final wb A1;
    public final wb B1;
    public final fd5 C1;
    public final fd5 D1;
    public final View E1;
    public final wt2 F1;
    public final boolean G1;
    public final j91 H1;
    public final Paint I1;
    public ArrayList J1;
    public String K1;
    public String L1;
    public x26 M1;
    public x26 N1;
    public final ep0 k1;
    public final ep0 l1;
    public final eu1 m1;
    public final long n1;
    public TLRPC.Chat o1;
    public boolean p1;
    public d81 q1;
    public d81 r1;
    public final e s1;
    public final jt2 t1;
    public final it2 u1;
    public final it2 v1;
    public final mz4 w1;
    public final mz4 x1;
    public final vp4 y1;
    public final ptc z1;

    public ot2(e eVar, long j, ArrayList arrayList, j91 j91Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        k93 k93Var = k93.h;
        this.k1 = new ep0(1, this, k93Var, 350L, false);
        this.l1 = new ep0(2, this, k93Var, 350L, false);
        this.C1 = new fd5(2);
        this.D1 = new fd5(8);
        Paint paint = new Paint(1);
        this.I1 = paint;
        x26 x26Var = x26.e;
        this.M1 = x26Var;
        this.N1 = x26Var;
        cn.T(getWindow());
        this.s1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.G1 = z;
        this.J1 = arrayList;
        this.H1 = j91Var;
        Context context = eVar.getContext();
        v28.f(this.a).b(this, v28.V);
        v28.f(this.a).b(this, 2);
        int i = d7c.U6;
        paint.setColor(d7c.u0(i, this.K0));
        H(i);
        this.b = new kt2(this, context);
        eu1 eu1Var = new eu1((byte) 1, context, this);
        this.m1 = eu1Var;
        int i2 = this.v0;
        eu1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.m1, eff.e(-1, -1, 119));
        this.A1 = new wb((byte) 9, context, this);
        this.B1 = new wb((byte) 9, context, this);
        mz4 mz4Var = new mz4(context, this.K0);
        this.w1 = mz4Var;
        mz4Var.setCloseButtonVisible(true);
        mz4Var.y = true;
        mz4Var.updateColors();
        String M0 = uo6.M0(2131745398, null);
        n7 n7Var = mz4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new ht2(this, (byte) 0));
        mz4Var.setVisibility(8);
        mz4 mz4Var2 = new mz4(context, this.K0);
        this.x1 = mz4Var2;
        mz4Var2.setCloseButtonVisible(true);
        mz4Var2.y = true;
        mz4Var2.updateColors();
        String M02 = uo6.M0(2131745398, null);
        n7 n7Var2 = mz4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new ht2(this, (byte) 1));
        mz4Var2.setVisibility(8);
        ptc ptcVar = new ptc(context, this.a, 0, false, new dt2(this, (byte) 0), new et2(this, (byte) 0), null, this.K0);
        this.z1 = ptcVar;
        ptcVar.l(new zs2(this, (byte) 1));
        ptcVar.setClipToPadding(false);
        ptcVar.setVisibility(8);
        ptcVar.z1();
        ptcVar.j3.r = false;
        ptcVar.setPadding(0, cn.M(52.0f) + cn.m, 0, cn.n);
        vp4 vp4Var = new vp4(eVar);
        this.y1 = vp4Var;
        vp4Var.setVisibility(8);
        vp4Var.setBackground(null);
        vp4Var.setChatPreviewDelegate(new fo2((byte) 16));
        vp4Var.setUiCallback(new ob5(this));
        vp4Var.b.setClipToPadding(false);
        this.E1 = new View(getContext());
        Context context2 = getContext();
        z6c z6cVar = this.K0;
        wt2 wt2Var = new wt2(context2, z6cVar, new b61((FrameLayout) this.b, z6cVar), this.a, j);
        this.F1 = wt2Var;
        wt2Var.h = new zl2(this, eVar, (byte) 16);
        this.n1 = j;
        this.o1 = cq7.w1(this.a).O0(Long.valueOf(j));
        cq7.w1(this.a).P0(j);
        TLRPC.Chat chat = this.o1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p1 = z2;
        lq4 lq4Var = new lq4(2131232721, 4, im3.t(chat));
        lq4Var.f = this.o1;
        lq4Var.h = false;
        ArrayList arrayList2 = mz4Var.K;
        arrayList2.add(lq4Var);
        mz4Var.N = arrayList2.size() - 1;
        mz4Var.f();
        o0(d7c.u0(i, this.K0));
        this.u1 = new it2(this, context, (byte) 1);
        this.t1 = new jt2(this, context);
        this.v1 = new it2(this, context, (byte) 0);
        this.m1.setAdapter(new dr2(this, (byte) 1));
        mz4Var.setCloseButtonOnClickListener(new ft2(this, (byte) 0));
        mz4Var2.setCloseButtonOnClickListener(new ft2(this, (byte) 1));
        wt2Var.d();
        cq7.w1(this.a).j3(0, j, true);
        u51.a((FrameLayout) this.b, new f10((byte) 6));
        ViewGroup viewGroup = this.b;
        et2 et2Var = new et2(this, (byte) 1);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(viewGroup, et2Var);
    }

    @Override
    public final boolean A() {
        if (!this.k1.f && !this.l1.f) {
            View currentView = this.m1.getCurrentView();
            if (currentView instanceof mt2) {
                return ((mt2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final void A0(ArrayList arrayList, boolean z) {
        String str;
        String str2;
        int i = 0;
        if (!z) {
            arrayList.add(yrc.G(99, (int) (cn.q.y * 0.35f)));
            arrayList.add(yrc.G(0, cn.M(56.0f)));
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
                        arrayList.add(yrc.x(chat));
                    }
                } else {
                    arrayList.add(yrc.x(chat));
                }
            }
        }
    }

    public final void B0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = fh2.V(chat);
        if (!fh2.T(chat)) {
            ef efVar = new ef(3, null, getContext());
            efVar.r(250L);
            cq7.w1(this.a).R(getContext(), -j2, null, new fs2(this, efVar, j, z, (byte) 1), null);
            return;
        }
        cq7.w1(this.a).d3(j2, j, false, z, new gt2(this, V, (byte) 0));
    }

    public final void C0(yrc yrcVar) {
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.G1) {
                this.H1.a(chat);
                dismiss();
                return;
            }
            new as2(getContext(), this.o1, -chat.id, new uw1(this, chat, (byte) 12)).show();
        }
    }

    @Override
    public final void D() {
        v28.f(this.a).n(this, v28.V);
        v28.f(this.a).n(this, 2);
        super.D();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v28.V;
        long j = this.n1;
        jt2 jt2Var = this.t1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                jt2Var.d.j3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = cq7.A5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(j));
                this.o1 = O0;
                jt2Var.a.setTitle(im3.l(O0));
                jt2Var.h.g(this.o1, jt2Var.n);
            }
        }
    }

    @Override
    public final void k(am3 am3Var) {
        if (cq7.w1(this.a).S1().J(am3Var.getDialogId())) {
            e eVar = this.s1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), am3Var.getDialogId(), cpb.a((un9) am3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void l0() {
        Paint paint = this.I1;
        try {
            super.l0();
            int u0 = d7c.u0(d7c.U6, this.K0);
            if (paint.getColor() != u0) {
                o0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void o(am3 am3Var) {
        TLRPC.TL_forumTopic g;
        if (am3Var.getMessage() != null && (g = cq7.w1(this.a).m4.g(-am3Var.getDialogId(), qh7.i2(this.a, am3Var.getMessage().k, true, false))) != null) {
            nx4.m(this.s1, -am3Var.getDialogId(), g, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        eu1 eu1Var = this.m1;
        if (eu1Var.getCurrentPosition() > 0) {
            if (eu1Var.getCurrentPosition() == 2) {
                ep0 ep0Var = this.l1;
                if (ep0Var.f) {
                    this.v1.d.i3.g1(1, this.N1.b);
                    ep0Var.a(false, true);
                    this.s0 = true;
                    mz4 mz4Var = this.x1;
                    cn.x1(mz4Var.r);
                    mz4Var.r.clearFocus();
                    return;
                }
            }
            eu1Var.E(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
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
            float a = e9f.a(f);
            float V1 = cn.V1(0.9f, 1.0f, a);
            jt2 jt2Var = this.t1;
            jt2Var.a.setAlpha(a);
            jt2Var.a.setScaleX(V1);
            jt2Var.a.setScaleY(V1);
            a aVar = jt2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float V12 = cn.V1(0.9f, 1.0f, f);
            mz4 mz4Var = this.w1;
            mz4Var.setAlpha(f);
            mz4Var.setScaleX(V12);
            mz4Var.setScaleY(V12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            mz4Var.setVisibility(i7);
            jt2Var.d.setAlpha(a);
            ptc ptcVar = jt2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            ptcVar.setVisibility(i8);
            this.q1.setAlpha(a);
            this.q1.setScaleX(cn.V1(0.95f, 1.0f, a));
            this.q1.setScaleY(cn.V1(0.95f, 1.0f, a));
            d81 d81Var = this.q1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            d81Var.setVisibility(i9);
            vp4 vp4Var = this.y1;
            vp4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            vp4Var.setVisibility(i10);
            this.b.invalidate();
            this.A1.invalidate();
        }
        if (i == 2) {
            float a2 = e9f.a(f);
            float V13 = cn.V1(0.9f, 1.0f, a2);
            it2 it2Var = this.v1;
            it2Var.a.setAlpha(a2);
            it2Var.a.setScaleX(V13);
            it2Var.a.setScaleY(V13);
            a aVar2 = it2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float V14 = cn.V1(0.9f, 1.0f, f);
            mz4 mz4Var2 = this.x1;
            mz4Var2.setAlpha(f);
            mz4Var2.setScaleX(V14);
            mz4Var2.setScaleY(V14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            mz4Var2.setVisibility(i3);
            it2Var.d.setAlpha(a2);
            ptc ptcVar2 = it2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            ptcVar2.setVisibility(i4);
            if (!this.G1) {
                this.r1.setAlpha(a2);
                this.r1.setScaleX(cn.V1(0.95f, 1.0f, a2));
                this.r1.setScaleY(cn.V1(0.95f, 1.0f, a2));
                d81 d81Var2 = this.r1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                d81Var2.setVisibility(i5);
            }
            ptc ptcVar3 = this.z1;
            ptcVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            ptcVar3.setVisibility(i11);
            this.b.invalidate();
            this.B1.invalidate();
        }
    }

    public final boolean z0(yrc yrcVar) {
        Object obj = yrcVar.H;
        if (obj instanceof us2) {
            us2 us2Var = (us2) obj;
            long j = us2Var.a;
            TLRPC.Chat O0 = cq7.w1(this.a).O0(Long.valueOf(-j));
            TLRPC.User b2 = cq7.w1(this.a).b2(Long.valueOf(j));
            e eVar = this.s1;
            if (b2 != null) {
                eVar.presentFragment(wx1.oa(b2.id));
                return true;
            } else if (!fh2.t0(O0) && !fh2.j0(O0)) {
                new ps2(getContext(), O0, new je2(this, us2Var, (byte) 22)).show();
                return true;
            } else {
                eVar.presentFragment(wx1.oa(-O0.id));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(am3 am3Var) {
    }

    @Override
    public final void v(am3 am3Var) {
    }

    @Override
    public final void u0(float f, int i) {
    }

    public ot2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
