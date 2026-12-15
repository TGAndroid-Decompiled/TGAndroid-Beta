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
public final class ir2 extends vy0 implements ov7, qb4, gi3 {
    public static final int L1 = 0;
    public final j75 A1;
    public final View B1;
    public final qr2 C1;
    public final boolean D1;
    public final u71 E1;
    public final Paint F1;
    public ArrayList G1;
    public String H1;
    public String I1;
    public vw5 J1;
    public vw5 K1;
    public final on0 h1;
    public final on0 i1;
    public final rs1 j1;
    public final long k1;
    public TLRPC.Chat l1;
    public boolean m1;
    public o61 n1;
    public o61 o1;
    public final e p1;
    public final dr2 q1;
    public final cr2 r1;
    public final cr2 s1;
    public final pu4 t1;
    public final pu4 u1;
    public final zk4 v1;
    public final yjc w1;
    public final wb x1;
    public final wb y1;
    public final j75 z1;

    public ir2(e eVar, long j, ArrayList arrayList, u71 u71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        f73 f73Var = f73.h;
        this.h1 = new on0(1, this, f73Var, 350L, false);
        this.i1 = new on0(2, this, f73Var, 350L, false);
        this.z1 = new j75(2);
        this.A1 = new j75(8);
        Paint paint = new Paint(1);
        this.F1 = paint;
        vw5 vw5Var = vw5.e;
        this.J1 = vw5Var;
        this.K1 = vw5Var;
        bm.T(getWindow());
        this.p1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.D1 = z;
        this.G1 = arrayList;
        this.E1 = u71Var;
        Context context = eVar.getContext();
        sv7.f(this.a).b(this, sv7.V);
        sv7.f(this.a).b(this, 2);
        int i = eyb.U6;
        paint.setColor(eyb.u0(i, this.H0));
        I(i);
        this.b = new er2(this, context);
        rs1 rs1Var = new rs1((byte) 1, context, this);
        this.j1 = rs1Var;
        int i2 = this.s0;
        rs1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.j1, j3f.e(-1, -1, 119));
        this.x1 = new wb((byte) 9, context, this);
        this.y1 = new wb((byte) 9, context, this);
        pu4 pu4Var = new pu4(context, this.H0);
        this.t1 = pu4Var;
        pu4Var.setCloseButtonVisible(true);
        pu4Var.y = true;
        pu4Var.updateColors();
        String M0 = ii6.M0(2131745476, null);
        n7 n7Var = pu4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new ar2(this, (byte) 0));
        pu4Var.setVisibility(8);
        pu4 pu4Var2 = new pu4(context, this.H0);
        this.u1 = pu4Var2;
        pu4Var2.setCloseButtonVisible(true);
        pu4Var2.y = true;
        pu4Var2.updateColors();
        String M02 = ii6.M0(2131745476, null);
        n7 n7Var2 = pu4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new ar2(this, (byte) 1));
        pu4Var2.setVisibility(8);
        yjc yjcVar = new yjc(context, this.a, 0, false, new wq2(this, (byte) 0), new xq2(this, (byte) 0), null, this.H0);
        this.w1 = yjcVar;
        yjcVar.k(new br2(this, (byte) 0));
        yjcVar.setClipToPadding(false);
        yjcVar.setVisibility(8);
        yjcVar.y1();
        yjcVar.h3.r = false;
        yjcVar.setPadding(0, bm.M(52.0f) + bm.m, 0, bm.n);
        zk4 zk4Var = new zk4(eVar);
        this.v1 = zk4Var;
        zk4Var.setVisibility(8);
        zk4Var.setBackground(null);
        zk4Var.setChatPreviewDelegate(new aif((byte) 15));
        zk4Var.setUiCallback(new zv9(this, (byte) 25));
        zk4Var.b.setClipToPadding(false);
        this.B1 = new View(getContext());
        Context context2 = getContext();
        ayb aybVar = this.H0;
        qr2 qr2Var = new qr2(context2, aybVar, new m41((FrameLayout) this.b, aybVar), this.a, j);
        this.C1 = qr2Var;
        qr2Var.h = new vj2(this, eVar, false, (byte) 16);
        this.k1 = j;
        this.l1 = mj7.s1(this.a).M0(Long.valueOf(j));
        mj7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.l1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.m1 = z2;
        ql4 ql4Var = new ql4(2131232716, 4, si3.t(chat));
        ql4Var.f = this.l1;
        ql4Var.h = false;
        ArrayList arrayList2 = pu4Var.H;
        arrayList2.add(ql4Var);
        pu4Var.K = arrayList2.size() - 1;
        pu4Var.f();
        o0(eyb.u0(i, this.H0));
        this.r1 = new cr2(this, context, (byte) 1);
        this.q1 = new dr2(this, context);
        this.s1 = new cr2(this, context, (byte) 0);
        this.j1.setAdapter(new yo2(this, (byte) 1));
        pu4Var.setCloseButtonOnClickListener(new yq2(this, (byte) 0));
        pu4Var2.setCloseButtonOnClickListener(new yq2(this, (byte) 1));
        qr2Var.d();
        mj7.s1(this.a).e3(0, j, true);
        e41.a((FrameLayout) this.b, new zz((byte) 7));
        ViewGroup viewGroup = this.b;
        xq2 xq2Var = new xq2(this, (byte) 1);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(viewGroup, xq2Var);
    }

    @Override
    public final boolean A() {
        if (!this.h1.f && !this.i1.f) {
            View currentView = this.j1.getCurrentView();
            if (currentView instanceof gr2) {
                return ((gr2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final void A0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = bf2.V(chat);
        if (!bf2.T(chat)) {
            de deVar = new de(3, null, getContext());
            deVar.r(250L);
            mj7.s1(this.a).R(getContext(), -j2, null, new zp2(this, deVar, j, z, (byte) 1), null);
            return;
        }
        mj7.s1(this.a).Z2(j2, j, false, z, new zq2(this, V, (byte) 0));
    }

    public final void B0(iic iicVar) {
        Object obj = iicVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.D1) {
                this.E1.a(chat);
                dismiss();
                return;
            }
            new vp2(getContext(), this.l1, -chat.id, new ux1(this, chat, (byte) 11)).show();
        }
    }

    @Override
    public final void F() {
        sv7.f(this.a).n(this, sv7.V);
        sv7.f(this.a).n(this, 2);
        super.F();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = sv7.V;
        long j = this.k1;
        dr2 dr2Var = this.q1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                dr2Var.d.h3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = mj7.w5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat M0 = mj7.s1(this.a).M0(Long.valueOf(j));
                this.l1 = M0;
                dr2Var.a.setTitle(si3.l(M0));
                dr2Var.h.g(this.l1, dr2Var.n);
            }
        }
    }

    @Override
    public final void k(ki3 ki3Var) {
        if (mj7.s1(this.a).O1().J(ki3Var.getDialogId())) {
            e eVar = this.p1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ki3Var.getDialogId(), kgb.a((eg9) ki3Var.getParent()));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void l0() {
        Paint paint = this.F1;
        try {
            super.l0();
            int u0 = eyb.u0(eyb.U6, this.H0);
            if (paint.getColor() != u0) {
                o0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void o(ki3 ki3Var) {
        TLRPC.TL_forumTopic f;
        if (ki3Var.getMessage() != null && (f = mj7.s1(this.a).j4.f(-ki3Var.getDialogId(), bb7.c2(this.a, ki3Var.getMessage().k, true, false))) != null) {
            ps4.m(this.p1, -ki3Var.getDialogId(), f, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        rs1 rs1Var = this.j1;
        if (rs1Var.getCurrentPosition() > 0) {
            if (rs1Var.getCurrentPosition() == 2) {
                on0 on0Var = this.i1;
                if (on0Var.f) {
                    this.s1.d.g3.g1(1, this.K1.b);
                    on0Var.a(false, true);
                    this.p0 = true;
                    pu4 pu4Var = this.u1;
                    bm.w1(pu4Var.r);
                    pu4Var.r.clearFocus();
                    return;
                }
            }
            rs1Var.E(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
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
            float a = iwe.a(f);
            float U1 = bm.U1(0.9f, 1.0f, a);
            dr2 dr2Var = this.q1;
            dr2Var.a.setAlpha(a);
            dr2Var.a.setScaleX(U1);
            dr2Var.a.setScaleY(U1);
            a aVar = dr2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float U12 = bm.U1(0.9f, 1.0f, f);
            pu4 pu4Var = this.t1;
            pu4Var.setAlpha(f);
            pu4Var.setScaleX(U12);
            pu4Var.setScaleY(U12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            pu4Var.setVisibility(i7);
            dr2Var.d.setAlpha(a);
            yjc yjcVar = dr2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            yjcVar.setVisibility(i8);
            this.n1.setAlpha(a);
            this.n1.setScaleX(bm.U1(0.95f, 1.0f, a));
            this.n1.setScaleY(bm.U1(0.95f, 1.0f, a));
            o61 o61Var = this.n1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            o61Var.setVisibility(i9);
            zk4 zk4Var = this.v1;
            zk4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            zk4Var.setVisibility(i10);
            this.b.invalidate();
            this.x1.invalidate();
        }
        if (i == 2) {
            float a2 = iwe.a(f);
            float U13 = bm.U1(0.9f, 1.0f, a2);
            cr2 cr2Var = this.s1;
            cr2Var.a.setAlpha(a2);
            cr2Var.a.setScaleX(U13);
            cr2Var.a.setScaleY(U13);
            a aVar2 = cr2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float U14 = bm.U1(0.9f, 1.0f, f);
            pu4 pu4Var2 = this.u1;
            pu4Var2.setAlpha(f);
            pu4Var2.setScaleX(U14);
            pu4Var2.setScaleY(U14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            pu4Var2.setVisibility(i3);
            cr2Var.d.setAlpha(a2);
            yjc yjcVar2 = cr2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            yjcVar2.setVisibility(i4);
            if (!this.D1) {
                this.o1.setAlpha(a2);
                this.o1.setScaleX(bm.U1(0.95f, 1.0f, a2));
                this.o1.setScaleY(bm.U1(0.95f, 1.0f, a2));
                o61 o61Var2 = this.o1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                o61Var2.setVisibility(i5);
            }
            yjc yjcVar3 = this.w1;
            yjcVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            yjcVar3.setVisibility(i11);
            this.b.invalidate();
            this.y1.invalidate();
        }
    }

    public final boolean y0(iic iicVar) {
        Object obj = iicVar.H;
        if (obj instanceof oq2) {
            oq2 oq2Var = (oq2) obj;
            long j = oq2Var.a;
            TLRPC.Chat M0 = mj7.s1(this.a).M0(Long.valueOf(-j));
            TLRPC.User X1 = mj7.s1(this.a).X1(Long.valueOf(j));
            e eVar = this.p1;
            if (X1 != null) {
                eVar.presentFragment(gw1.da(X1.id));
                return true;
            } else if (!bf2.t0(M0) && !bf2.j0(M0)) {
                new jq2(getContext(), M0, new kc2(this, oq2Var, (byte) 20)).show();
                return true;
            } else {
                eVar.presentFragment(gw1.da(-M0.id));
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
            arrayList.add(iic.G(99, (int) (bm.q.y * 0.35f)));
            arrayList.add(iic.G(0, bm.M(56.0f)));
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
                        arrayList.add(iic.x(chat));
                    }
                } else {
                    arrayList.add(iic.x(chat));
                }
            }
        }
    }

    @Override
    public final void r() {
    }

    @Override
    public final void v(ki3 ki3Var) {
    }

    @Override
    public final void w(ki3 ki3Var) {
    }

    @Override
    public final void E(float f, int i) {
    }

    public ir2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
