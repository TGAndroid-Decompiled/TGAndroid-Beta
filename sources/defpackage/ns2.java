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
public final class ns2 extends jz0 implements r18, df4, uk3 {
    public static final int O1 = 0;
    public final wb A1;
    public final wb B1;
    public final zb5 C1;
    public final zb5 D1;
    public final View E1;
    public final vs2 F1;
    public final boolean G1;
    public final l81 H1;
    public final Paint I1;
    public ArrayList J1;
    public String K1;
    public String L1;
    public u16 M1;
    public u16 N1;
    public final fo0 k1;
    public final fo0 l1;
    public final jt1 m1;
    public final long n1;
    public TLRPC.Chat o1;
    public boolean p1;
    public f71 q1;
    public f71 r1;
    public final e s1;
    public final is2 t1;
    public final hs2 u1;
    public final hs2 v1;
    public final ky4 w1;
    public final ky4 x1;
    public final po4 y1;
    public final qsc z1;

    public ns2(e eVar, long j, ArrayList arrayList, l81 l81Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        i83 i83Var = i83.h;
        this.k1 = new fo0(1, this, i83Var, 350L, false);
        this.l1 = new fo0(2, this, i83Var, 350L, false);
        this.C1 = new zb5(2);
        this.D1 = new zb5(8);
        Paint paint = new Paint(1);
        this.I1 = paint;
        u16 u16Var = u16.e;
        this.M1 = u16Var;
        this.N1 = u16Var;
        cm.T(getWindow());
        this.s1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.G1 = z;
        this.J1 = arrayList;
        this.H1 = l81Var;
        Context context = eVar.getContext();
        v18.f(this.a).b(this, v18.V);
        v18.f(this.a).b(this, 2);
        int i = j6c.U6;
        paint.setColor(j6c.u0(i, this.K0));
        G(i);
        this.b = new js2(this, context);
        jt1 jt1Var = new jt1((byte) 1, context, this);
        this.m1 = jt1Var;
        int i2 = this.v0;
        jt1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.m1, zdf.e(-1, -1, 119));
        this.A1 = new wb((byte) 9, context, this);
        this.B1 = new wb((byte) 9, context, this);
        ky4 ky4Var = new ky4(context, this.K0);
        this.w1 = ky4Var;
        ky4Var.setCloseButtonVisible(true);
        ky4Var.y = true;
        ky4Var.updateColors();
        String M0 = on6.M0(2131745440, null);
        n7 n7Var = ky4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new fs2(this, (byte) 0));
        ky4Var.setVisibility(8);
        ky4 ky4Var2 = new ky4(context, this.K0);
        this.x1 = ky4Var2;
        ky4Var2.setCloseButtonVisible(true);
        ky4Var2.y = true;
        ky4Var2.updateColors();
        String M02 = on6.M0(2131745440, null);
        n7 n7Var2 = ky4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new fs2(this, (byte) 1));
        ky4Var2.setVisibility(8);
        qsc qscVar = new qsc(context, this.a, 0, false, new bs2(this, (byte) 0), new cs2(this, (byte) 0), null, this.K0);
        this.z1 = qscVar;
        qscVar.l(new gs2(this, (byte) 0));
        qscVar.setClipToPadding(false);
        qscVar.setVisibility(8);
        qscVar.y1();
        qscVar.k3.r = false;
        qscVar.setPadding(0, cm.M(52.0f) + cm.m, 0, cm.n);
        po4 po4Var = new po4(eVar);
        this.y1 = po4Var;
        po4Var.setVisibility(8);
        po4Var.setBackground(null);
        po4Var.setChatPreviewDelegate(new en2((byte) 16));
        po4Var.setUiCallback(new ha5(this));
        po4Var.b.setClipToPadding(false);
        this.E1 = new View(getContext());
        Context context2 = getContext();
        f6c f6cVar = this.K0;
        vs2 vs2Var = new vs2(context2, f6cVar, new d51((FrameLayout) this.b, f6cVar), this.a, j);
        this.F1 = vs2Var;
        vs2Var.h = new o97(this, eVar);
        this.n1 = j;
        this.o1 = ep7.s1(this.a).M0(Long.valueOf(j));
        ep7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.o1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p1 = z2;
        hp4 hp4Var = new hp4(2131232720, 4, gl3.t(chat));
        hp4Var.f = this.o1;
        hp4Var.h = false;
        ArrayList arrayList2 = ky4Var.K;
        arrayList2.add(hp4Var);
        ky4Var.N = arrayList2.size() - 1;
        ky4Var.f();
        n0(j6c.u0(i, this.K0));
        this.u1 = new hs2(this, context, (byte) 1);
        this.t1 = new is2(this, context);
        this.v1 = new hs2(this, context, (byte) 0);
        this.m1.setAdapter(new cq2(this, (byte) 1));
        ky4Var.setCloseButtonOnClickListener(new ds2(this, (byte) 0));
        ky4Var2.setCloseButtonOnClickListener(new ds2(this, (byte) 1));
        vs2Var.d();
        ep7.s1(this.a).e3(0, j, true);
        w41.a((FrameLayout) this.b, new f00((byte) 7));
        ViewGroup viewGroup = this.b;
        cs2 cs2Var = new cs2(this, (byte) 1);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(viewGroup, cs2Var);
    }

    public final void A0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = dg2.V(chat);
        if (!dg2.T(chat)) {
            ee eeVar = new ee(3, null, getContext());
            eeVar.r(250L);
            ep7.s1(this.a).R(getContext(), -j2, null, new er2(this, eeVar, j, z, (byte) 1), null);
            return;
        }
        ep7.s1(this.a).Z2(j2, j, false, z, new es2(this, V, (byte) 0));
    }

    public final void B0(zqc zqcVar) {
        Object obj = zqcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.G1) {
                this.H1.a(chat);
                dismiss();
                return;
            }
            new zq2(getContext(), this.o1, -chat.id, new py1(this, chat, (byte) 11)).show();
        }
    }

    @Override
    public final void C() {
        v18.f(this.a).n(this, v18.V);
        v18.f(this.a).n(this, 2);
        super.C();
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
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
            float a = l7f.a(f);
            float U1 = cm.U1(0.9f, 1.0f, a);
            is2 is2Var = this.t1;
            is2Var.a.setAlpha(a);
            is2Var.a.setScaleX(U1);
            is2Var.a.setScaleY(U1);
            a aVar = is2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float U12 = cm.U1(0.9f, 1.0f, f);
            ky4 ky4Var = this.w1;
            ky4Var.setAlpha(f);
            ky4Var.setScaleX(U12);
            ky4Var.setScaleY(U12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            ky4Var.setVisibility(i7);
            is2Var.d.setAlpha(a);
            qsc qscVar = is2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            qscVar.setVisibility(i8);
            this.q1.setAlpha(a);
            this.q1.setScaleX(cm.U1(0.95f, 1.0f, a));
            this.q1.setScaleY(cm.U1(0.95f, 1.0f, a));
            f71 f71Var = this.q1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            f71Var.setVisibility(i9);
            po4 po4Var = this.y1;
            po4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            po4Var.setVisibility(i10);
            this.b.invalidate();
            this.A1.invalidate();
        }
        if (i == 2) {
            float a2 = l7f.a(f);
            float U13 = cm.U1(0.9f, 1.0f, a2);
            hs2 hs2Var = this.v1;
            hs2Var.a.setAlpha(a2);
            hs2Var.a.setScaleX(U13);
            hs2Var.a.setScaleY(U13);
            a aVar2 = hs2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float U14 = cm.U1(0.9f, 1.0f, f);
            ky4 ky4Var2 = this.x1;
            ky4Var2.setAlpha(f);
            ky4Var2.setScaleX(U14);
            ky4Var2.setScaleY(U14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            ky4Var2.setVisibility(i3);
            hs2Var.d.setAlpha(a2);
            qsc qscVar2 = hs2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            qscVar2.setVisibility(i4);
            if (!this.G1) {
                this.r1.setAlpha(a2);
                this.r1.setScaleX(cm.U1(0.95f, 1.0f, a2));
                this.r1.setScaleY(cm.U1(0.95f, 1.0f, a2));
                f71 f71Var2 = this.r1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                f71Var2.setVisibility(i5);
            }
            qsc qscVar3 = this.z1;
            qscVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            qscVar3.setVisibility(i11);
            this.b.invalidate();
            this.B1.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = v18.V;
        long j = this.n1;
        is2 is2Var = this.t1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                is2Var.d.k3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = ep7.z5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(j));
                this.o1 = M0;
                is2Var.a.setTitle(gl3.l(M0));
                is2Var.h.g(this.o1, is2Var.n);
            }
        }
    }

    @Override
    public final void k(yk3 yk3Var) {
        if (ep7.s1(this.a).O1().J(yk3Var.getDialogId())) {
            e eVar = this.s1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), yk3Var.getDialogId(), dob.a((bn9) yk3Var.getParent()));
        }
    }

    @Override
    public final void k0() {
        Paint paint = this.I1;
        try {
            super.k0();
            int u0 = j6c.u0(j6c.U6, this.K0);
            if (paint.getColor() != u0) {
                n0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void o(yk3 yk3Var) {
        TLRPC.TL_forumTopic f;
        if (yk3Var.getMessage() != null && (f = ep7.s1(this.a).m4.f(-yk3Var.getDialogId(), ug7.e2(this.a, yk3Var.getMessage().k, true, false))) != null) {
            lw4.m(this.s1, -yk3Var.getDialogId(), f, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        jt1 jt1Var = this.m1;
        if (jt1Var.getCurrentPosition() > 0) {
            if (jt1Var.getCurrentPosition() == 2) {
                fo0 fo0Var = this.l1;
                if (fo0Var.f) {
                    this.v1.d.j3.g1(1, this.N1.b);
                    fo0Var.a(false, true);
                    this.s0 = true;
                    ky4 ky4Var = this.x1;
                    cm.w1(ky4Var.r);
                    ky4Var.r.clearFocus();
                    return;
                }
            }
            jt1Var.E(0);
            return;
        }
        super.onBackPressed();
    }

    public final boolean x0(zqc zqcVar) {
        Object obj = zqcVar.H;
        if (obj instanceof tr2) {
            tr2 tr2Var = (tr2) obj;
            long j = tr2Var.a;
            TLRPC.Chat M0 = ep7.s1(this.a).M0(Long.valueOf(-j));
            TLRPC.User X1 = ep7.s1(this.a).X1(Long.valueOf(j));
            e eVar = this.s1;
            if (X1 != null) {
                eVar.presentFragment(zw1.ka(X1.id));
                return true;
            } else if (!dg2.t0(M0) && !dg2.j0(M0)) {
                new or2(getContext(), M0, new nd2(this, tr2Var, (byte) 21)).show();
                return true;
            } else {
                eVar.presentFragment(zw1.ka(-M0.id));
                return true;
            }
        }
        return false;
    }

    public final void y0(ArrayList arrayList, boolean z) {
        String str;
        String str2;
        int i = 0;
        if (!z) {
            arrayList.add(zqc.G(99, (int) (cm.q.y * 0.35f)));
            arrayList.add(zqc.G(0, cm.M(56.0f)));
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
                        arrayList.add(zqc.x(chat));
                    }
                } else {
                    arrayList.add(zqc.x(chat));
                }
            }
        }
    }

    @Override
    public final boolean z() {
        if (!this.k1.f && !this.l1.f) {
            View currentView = this.m1.getCurrentView();
            if (currentView instanceof ls2) {
                return ((ls2) currentView).e;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(yk3 yk3Var) {
    }

    @Override
    public final void v(yk3 yk3Var) {
    }

    @Override
    public final void z0(float f, int i) {
    }

    public ns2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
