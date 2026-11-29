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
public final class dq2 extends my0 implements kp7, v94, tg3 {
    public static final int P1 = 0;
    public final scc A1;
    public final tb B1;
    public final tb C1;
    public final f35 D1;
    public final f35 E1;
    public final View F1;
    public final lq2 G1;
    public final boolean H1;
    public final i71 I1;
    public final Paint J1;
    public ArrayList K1;
    public String L1;
    public String M1;
    public gs5 N1;
    public gs5 O1;
    public final fn0 l1;
    public final fn0 m1;
    public final is1 n1;
    public final long o1;
    public TLRPC.Chat p1;
    public boolean q1;
    public c61 r1;
    public c61 s1;
    public final e t1;
    public final yp2 u1;
    public final xp2 v1;
    public final xp2 w1;
    public final tr4 x1;
    public final tr4 y1;
    public final fi4 z1;

    public dq2(e eVar, long j, ArrayList arrayList, i71 i71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        r53 r53Var = r53.h;
        this.l1 = new fn0(1, this, r53Var, 350L, false);
        this.m1 = new fn0(2, this, r53Var, 350L, false);
        this.D1 = new f35(2);
        this.E1 = new f35(8);
        Paint paint = new Paint(1);
        this.J1 = paint;
        gs5 gs5Var = gs5.e;
        this.N1 = gs5Var;
        this.O1 = gs5Var;
        hm.S(getWindow());
        this.t1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.H1 = z;
        this.K1 = arrayList;
        this.I1 = i71Var;
        Context context = eVar.getContext();
        op7.f(this.a).b(this, op7.T);
        op7.f(this.a).b(this, 2);
        int i = brb.a7;
        paint.setColor(brb.v0(i, this.J0));
        L(i);
        this.b = new zp2(this, context);
        is1 is1Var = new is1((byte) 1, context, this);
        this.n1 = is1Var;
        int i2 = this.u0;
        is1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.n1, dve.e(-1, -1, 119));
        this.B1 = new tb((byte) 9, context, this);
        this.C1 = new tb((byte) 9, context, this);
        tr4 tr4Var = new tr4(context, this.J0);
        this.x1 = tr4Var;
        tr4Var.setCloseButtonVisible(true);
        tr4Var.y = true;
        tr4Var.updateColors();
        String M0 = nd6.M0(2131745532, null);
        l7 l7Var = tr4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new vp2(this, (byte) 0));
        tr4Var.setVisibility(8);
        tr4 tr4Var2 = new tr4(context, this.J0);
        this.y1 = tr4Var2;
        tr4Var2.setCloseButtonVisible(true);
        tr4Var2.y = true;
        tr4Var2.updateColors();
        String M02 = nd6.M0(2131745532, null);
        l7 l7Var2 = tr4Var2.r;
        l7Var2.setHint(M02);
        l7Var2.addTextChangedListener(new vp2(this, (byte) 1));
        tr4Var2.setVisibility(8);
        scc sccVar = new scc(context, this.a, 0, false, new rp2(this, (byte) 0), new sp2(this, (byte) 0), null, this.J0);
        this.A1 = sccVar;
        sccVar.j(new wp2(this, (byte) 0));
        sccVar.setClipToPadding(false);
        sccVar.setVisibility(8);
        sccVar.t1();
        sccVar.g3.r = false;
        sccVar.setPadding(0, hm.L(52.0f) + hm.m, 0, hm.n);
        fi4 fi4Var = new fi4(eVar);
        this.z1 = fi4Var;
        fi4Var.setVisibility(8);
        fi4Var.setBackground(null);
        fi4Var.setChatPreviewDelegate(new iaf((byte) 15));
        fi4Var.setUiCallback(new p15(this));
        fi4Var.b.setClipToPadding(false);
        this.F1 = new View(getContext());
        Context context2 = getContext();
        wqb wqbVar = this.J0;
        lq2 lq2Var = new lq2(context2, wqbVar, new d41((FrameLayout) this.b, wqbVar), this.a, j);
        this.G1 = lq2Var;
        lq2Var.h = new si2(this, eVar, false, (byte) 17);
        this.o1 = j;
        this.p1 = ye7.t1(this.a).N0(Long.valueOf(j));
        ye7.t1(this.a).O0(j);
        TLRPC.Chat chat = this.p1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.q1 = z2;
        vi4 vi4Var = new vi4(2131232707, 4, fh3.t(chat));
        vi4Var.f = this.p1;
        vi4Var.h = false;
        ArrayList arrayList2 = tr4Var.H;
        arrayList2.add(vi4Var);
        tr4Var.K = arrayList2.size() - 1;
        tr4Var.f();
        t0(brb.v0(i, this.J0));
        this.v1 = new xp2(this, context, (byte) 1);
        this.u1 = new yp2(this, context);
        this.w1 = new xp2(this, context, (byte) 0);
        this.n1.setAdapter(new tn2(this, (byte) 1));
        tr4Var.setCloseButtonOnClickListener(new tp2(this, (byte) 0));
        tr4Var2.setCloseButtonOnClickListener(new tp2(this, (byte) 1));
        lq2Var.d();
        ye7.t1(this.a).f3(0, j, true);
        v31.a((FrameLayout) this.b, new oz((byte) 6));
        ViewGroup viewGroup = this.b;
        sp2 sp2Var = new sp2(this, (byte) 1);
        WeakHashMap weakHashMap = lkc.a;
        dkc.i(viewGroup, sp2Var);
    }

    @Override
    public final void B(int i, float f, float f2, w94 w94Var) {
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
            float a = eoe.a(f);
            float R1 = hm.R1(0.9f, 1.0f, a);
            yp2 yp2Var = this.u1;
            yp2Var.a.setAlpha(a);
            yp2Var.a.setScaleX(R1);
            yp2Var.a.setScaleY(R1);
            a aVar = yp2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float R12 = hm.R1(0.9f, 1.0f, f);
            tr4 tr4Var = this.x1;
            tr4Var.setAlpha(f);
            tr4Var.setScaleX(R12);
            tr4Var.setScaleY(R12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            tr4Var.setVisibility(i7);
            yp2Var.d.setAlpha(a);
            scc sccVar = yp2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            sccVar.setVisibility(i8);
            this.r1.setAlpha(a);
            this.r1.setScaleX(hm.R1(0.95f, 1.0f, a));
            this.r1.setScaleY(hm.R1(0.95f, 1.0f, a));
            c61 c61Var = this.r1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            c61Var.setVisibility(i9);
            fi4 fi4Var = this.z1;
            fi4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            fi4Var.setVisibility(i10);
            this.b.invalidate();
            this.B1.invalidate();
        }
        if (i == 2) {
            float a2 = eoe.a(f);
            float R13 = hm.R1(0.9f, 1.0f, a2);
            xp2 xp2Var = this.w1;
            xp2Var.a.setAlpha(a2);
            xp2Var.a.setScaleX(R13);
            xp2Var.a.setScaleY(R13);
            a aVar2 = xp2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float R14 = hm.R1(0.9f, 1.0f, f);
            tr4 tr4Var2 = this.y1;
            tr4Var2.setAlpha(f);
            tr4Var2.setScaleX(R14);
            tr4Var2.setScaleY(R14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            tr4Var2.setVisibility(i3);
            xp2Var.d.setAlpha(a2);
            scc sccVar2 = xp2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            sccVar2.setVisibility(i4);
            if (!this.H1) {
                this.s1.setAlpha(a2);
                this.s1.setScaleX(hm.R1(0.95f, 1.0f, a2));
                this.s1.setScaleY(hm.R1(0.95f, 1.0f, a2));
                c61 c61Var2 = this.s1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                c61Var2.setVisibility(i5);
            }
            scc sccVar3 = this.A1;
            sccVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            sccVar3.setVisibility(i11);
            this.b.invalidate();
            this.C1.invalidate();
        }
    }

    @Override
    public final boolean D() {
        if (!this.l1.f && !this.m1.f) {
            View currentView = this.n1.getCurrentView();
            if (currentView instanceof bq2) {
                return ((bq2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final boolean E0(ebc ebcVar) {
        Object obj = ebcVar.H;
        if (obj instanceof jp2) {
            jp2 jp2Var = (jp2) obj;
            long j = jp2Var.a;
            TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(-j));
            TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(j));
            e eVar = this.t1;
            if (Y1 != null) {
                eVar.presentFragment(zv1.ha(Y1.id));
                return true;
            } else if (!de2.t0(N0) && !de2.j0(N0)) {
                new ep2(getContext(), N0, new hb2(this, jp2Var, (byte) 23)).show();
                return true;
            } else {
                eVar.presentFragment(zv1.ha(-N0.id));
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
            arrayList.add(ebc.E(99, (int) (hm.q.y * 0.35f)));
            arrayList.add(ebc.E(0, hm.L(56.0f)));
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
                        arrayList.add(ebc.w(chat));
                    }
                } else {
                    arrayList.add(ebc.w(chat));
                }
            }
        }
    }

    public final void G0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = de2.V(chat);
        if (!de2.T(chat)) {
            ie ieVar = new ie(3, null, getContext());
            ieVar.q(250L);
            ye7.t1(this.a).R(getContext(), -j2, null, new uo2(this, ieVar, j, z, (byte) 1), null);
            return;
        }
        ye7.t1(this.a).a3(j2, j, false, z, new up2(this, V, (byte) 0));
    }

    @Override
    public final void H() {
        op7.f(this.a).n(this, op7.T);
        op7.f(this.a).n(this, 2);
        super.H();
    }

    public final void H0(ebc ebcVar) {
        Object obj = ebcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.H1) {
                this.I1.a(chat);
                dismiss();
                return;
            }
            new qo2(getContext(), this.p1, -chat.id, new ox1(this, chat, (byte) 11)).show();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = op7.T;
        long j = this.o1;
        yp2 yp2Var = this.u1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                yp2Var.d.g3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = ye7.t5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat N0 = ye7.t1(this.a).N0(Long.valueOf(j));
                this.p1 = N0;
                yp2Var.a.setTitle(fh3.l(N0));
                yp2Var.h.g(this.p1, yp2Var.n);
            }
        }
    }

    @Override
    public final void k(xg3 xg3Var) {
        if (ye7.t1(this.a).P1().J(xg3Var.getDialogId())) {
            e eVar = this.t1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), xg3Var.getDialogId(), i9b.a((u99) xg3Var.getParent()));
        }
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void o(xg3 xg3Var) {
        TLRPC.TL_forumTopic f;
        if (xg3Var.getMessage() != null && (f = ye7.t1(this.a).h4.f(-xg3Var.getDialogId(), s67.b2(this.a, xg3Var.getMessage().k, true, false))) != null) {
            up4.n(this.t1, -xg3Var.getDialogId(), f, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        is1 is1Var = this.n1;
        if (is1Var.getCurrentPosition() > 0) {
            if (is1Var.getCurrentPosition() == 2) {
                fn0 fn0Var = this.m1;
                if (fn0Var.f) {
                    this.w1.d.f3.g1(1, this.O1.b);
                    fn0Var.a(false, true);
                    this.r0 = true;
                    tr4 tr4Var = this.y1;
                    hm.t1(tr4Var.r);
                    tr4Var.r.clearFocus();
                    return;
                }
            }
            is1Var.F(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void q0() {
        Paint paint = this.J1;
        try {
            super.q0();
            int v0 = brb.v0(brb.a7, this.J0);
            if (paint.getColor() != v0) {
                t0(v0);
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(xg3 xg3Var) {
    }

    @Override
    public final void v(xg3 xg3Var) {
    }

    @Override
    public final void X(float f, int i) {
    }

    public dq2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
