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
public final class qt2 extends i01 implements f38, hg4, yl3 {
    public static final int O1 = 0;
    public final wb A1;
    public final wb B1;
    public final id5 C1;
    public final id5 D1;
    public final View E1;
    public final yt2 F1;
    public final boolean G1;
    public final l91 H1;
    public final Paint I1;
    public ArrayList J1;
    public String K1;
    public String L1;
    public b36 M1;
    public b36 N1;
    public final fp0 k1;
    public final fp0 l1;
    public final gu1 m1;
    public final long n1;
    public TLRPC.Chat o1;
    public boolean p1;
    public f81 q1;
    public f81 r1;
    public final e s1;
    public final lt2 t1;
    public final kt2 u1;
    public final kt2 v1;
    public final oz4 w1;
    public final oz4 x1;
    public final xp4 y1;
    public final yuc z1;

    public qt2(e eVar, long j, ArrayList arrayList, l91 l91Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        m93 m93Var = m93.h;
        this.k1 = new fp0(1, this, m93Var, 350L, false);
        this.l1 = new fp0(2, this, m93Var, 350L, false);
        this.C1 = new id5(2);
        this.D1 = new id5(8);
        Paint paint = new Paint(1);
        this.I1 = paint;
        b36 b36Var = b36.e;
        this.M1 = b36Var;
        this.N1 = b36Var;
        cn.T(getWindow());
        this.s1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.G1 = z;
        this.J1 = arrayList;
        this.H1 = l91Var;
        Context context = eVar.getContext();
        j38.f(this.a).b(this, j38.V);
        j38.f(this.a).b(this, 2);
        int i = l8c.U6;
        paint.setColor(l8c.u0(i, this.K0));
        H(i);
        this.b = new mt2(this, context);
        gu1 gu1Var = new gu1((byte) 1, context, this);
        this.m1 = gu1Var;
        int i2 = this.v0;
        gu1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.m1, mgf.e(-1, -1, 119));
        this.A1 = new wb((byte) 9, context, this);
        this.B1 = new wb((byte) 9, context, this);
        oz4 oz4Var = new oz4(context, this.K0);
        this.w1 = oz4Var;
        oz4Var.setCloseButtonVisible(true);
        oz4Var.y = true;
        oz4Var.updateColors();
        String M0 = xo6.M0(2131745395, null);
        n7 n7Var = oz4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new jt2(this, (byte) 0));
        oz4Var.setVisibility(8);
        oz4 oz4Var2 = new oz4(context, this.K0);
        this.x1 = oz4Var2;
        oz4Var2.setCloseButtonVisible(true);
        oz4Var2.y = true;
        oz4Var2.updateColors();
        String M02 = xo6.M0(2131745395, null);
        n7 n7Var2 = oz4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new jt2(this, (byte) 1));
        oz4Var2.setVisibility(8);
        yuc yucVar = new yuc(context, this.a, 0, false, new ft2(this, (byte) 0), new gt2(this, (byte) 0), null, this.K0);
        this.z1 = yucVar;
        yucVar.l(new bt2(this, (byte) 1));
        yucVar.setClipToPadding(false);
        yucVar.setVisibility(8);
        yucVar.z1();
        yucVar.j3.r = false;
        yucVar.setPadding(0, cn.M(52.0f) + cn.m, 0, cn.n);
        xp4 xp4Var = new xp4(eVar);
        this.y1 = xp4Var;
        xp4Var.setVisibility(8);
        xp4Var.setBackground(null);
        xp4Var.setChatPreviewDelegate(new ho2((byte) 16));
        xp4Var.setUiCallback(new qb5(this));
        xp4Var.b.setClipToPadding(false);
        this.E1 = new View(getContext());
        Context context2 = getContext();
        h8c h8cVar = this.K0;
        yt2 yt2Var = new yt2(context2, h8cVar, new d61((FrameLayout) this.b, h8cVar), this.a, j);
        this.F1 = yt2Var;
        yt2Var.h = new bm2(this, eVar, (byte) 16);
        this.n1 = j;
        this.o1 = pq7.v1(this.a).N0(Long.valueOf(j));
        pq7.v1(this.a).O0(j);
        TLRPC.Chat chat = this.o1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.p1 = z2;
        nq4 nq4Var = new nq4(2131232721, 4, km3.t(chat));
        nq4Var.f = this.o1;
        nq4Var.h = false;
        ArrayList arrayList2 = oz4Var.K;
        arrayList2.add(nq4Var);
        oz4Var.N = arrayList2.size() - 1;
        oz4Var.f();
        o0(l8c.u0(i, this.K0));
        this.u1 = new kt2(this, context, (byte) 1);
        this.t1 = new lt2(this, context);
        this.v1 = new kt2(this, context, (byte) 0);
        this.m1.setAdapter(new fr2(this, (byte) 1));
        oz4Var.setCloseButtonOnClickListener(new ht2(this, (byte) 0));
        oz4Var2.setCloseButtonOnClickListener(new ht2(this, (byte) 1));
        yt2Var.d();
        pq7.v1(this.a).i3(0, j, true);
        w51.a((FrameLayout) this.b, new f10((byte) 6));
        ViewGroup viewGroup = this.b;
        gt2 gt2Var = new gt2(this, (byte) 1);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(viewGroup, gt2Var);
    }

    @Override
    public final boolean A() {
        if (!this.k1.f && !this.l1.f) {
            View currentView = this.m1.getCurrentView();
            if (currentView instanceof ot2) {
                return ((ot2) currentView).e;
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
            arrayList.add(htc.G(99, (int) (cn.q.y * 0.35f)));
            arrayList.add(htc.G(0, cn.M(56.0f)));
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
                        arrayList.add(htc.x(chat));
                    }
                } else {
                    arrayList.add(htc.x(chat));
                }
            }
        }
    }

    public final void B0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = hh2.V(chat);
        if (!hh2.T(chat)) {
            ef efVar = new ef(3, null, getContext());
            efVar.r(250L);
            pq7.v1(this.a).R(getContext(), -j2, null, new hs2(this, efVar, j, z, (byte) 1), null);
            return;
        }
        pq7.v1(this.a).c3(j2, j, false, z, new it2(this, V, (byte) 0));
    }

    public final void C0(htc htcVar) {
        Object obj = htcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.G1) {
                this.H1.a(chat);
                dismiss();
                return;
            }
            new cs2(getContext(), this.o1, -chat.id, new ww1(this, chat, (byte) 12)).show();
        }
    }

    @Override
    public final void D() {
        j38.f(this.a).n(this, j38.V);
        j38.f(this.a).n(this, 2);
        super.D();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = j38.V;
        long j = this.n1;
        lt2 lt2Var = this.t1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                lt2Var.d.j3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = pq7.A5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(j));
                this.o1 = N0;
                lt2Var.a.setTitle(km3.l(N0));
                lt2Var.h.g(this.o1, lt2Var.n);
            }
        }
    }

    @Override
    public final void k(cm3 cm3Var) {
        if (pq7.v1(this.a).R1().J(cm3Var.getDialogId())) {
            e eVar = this.s1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), cm3Var.getDialogId(), cqb.a((uo9) cm3Var.getParent()));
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
            int u0 = l8c.u0(l8c.U6, this.K0);
            if (paint.getColor() != u0) {
                o0(u0);
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void o(cm3 cm3Var) {
        TLRPC.TL_forumTopic g;
        if (cm3Var.getMessage() != null && (g = pq7.v1(this.a).m4.g(-cm3Var.getDialogId(), fi7.i2(this.a, cm3Var.getMessage().k, true, false))) != null) {
            px4.m(this.s1, -cm3Var.getDialogId(), g, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        gu1 gu1Var = this.m1;
        if (gu1Var.getCurrentPosition() > 0) {
            if (gu1Var.getCurrentPosition() == 2) {
                fp0 fp0Var = this.l1;
                if (fp0Var.f) {
                    this.v1.d.i3.g1(1, this.N1.b);
                    fp0Var.a(false, true);
                    this.s0 = true;
                    oz4 oz4Var = this.x1;
                    cn.x1(oz4Var.r);
                    oz4Var.r.clearFocus();
                    return;
                }
            }
            gu1Var.E(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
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
            float a = y9f.a(f);
            float V1 = cn.V1(0.9f, 1.0f, a);
            lt2 lt2Var = this.t1;
            lt2Var.a.setAlpha(a);
            lt2Var.a.setScaleX(V1);
            lt2Var.a.setScaleY(V1);
            a aVar = lt2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float V12 = cn.V1(0.9f, 1.0f, f);
            oz4 oz4Var = this.w1;
            oz4Var.setAlpha(f);
            oz4Var.setScaleX(V12);
            oz4Var.setScaleY(V12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            oz4Var.setVisibility(i7);
            lt2Var.d.setAlpha(a);
            yuc yucVar = lt2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            yucVar.setVisibility(i8);
            this.q1.setAlpha(a);
            this.q1.setScaleX(cn.V1(0.95f, 1.0f, a));
            this.q1.setScaleY(cn.V1(0.95f, 1.0f, a));
            f81 f81Var = this.q1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            f81Var.setVisibility(i9);
            xp4 xp4Var = this.y1;
            xp4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            xp4Var.setVisibility(i10);
            this.b.invalidate();
            this.A1.invalidate();
        }
        if (i == 2) {
            float a2 = y9f.a(f);
            float V13 = cn.V1(0.9f, 1.0f, a2);
            kt2 kt2Var = this.v1;
            kt2Var.a.setAlpha(a2);
            kt2Var.a.setScaleX(V13);
            kt2Var.a.setScaleY(V13);
            a aVar2 = kt2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float V14 = cn.V1(0.9f, 1.0f, f);
            oz4 oz4Var2 = this.x1;
            oz4Var2.setAlpha(f);
            oz4Var2.setScaleX(V14);
            oz4Var2.setScaleY(V14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            oz4Var2.setVisibility(i3);
            kt2Var.d.setAlpha(a2);
            yuc yucVar2 = kt2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            yucVar2.setVisibility(i4);
            if (!this.G1) {
                this.r1.setAlpha(a2);
                this.r1.setScaleX(cn.V1(0.95f, 1.0f, a2));
                this.r1.setScaleY(cn.V1(0.95f, 1.0f, a2));
                f81 f81Var2 = this.r1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                f81Var2.setVisibility(i5);
            }
            yuc yucVar3 = this.z1;
            yucVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            yucVar3.setVisibility(i11);
            this.b.invalidate();
            this.B1.invalidate();
        }
    }

    public final boolean z0(htc htcVar) {
        Object obj = htcVar.H;
        if (obj instanceof ws2) {
            ws2 ws2Var = (ws2) obj;
            long j = ws2Var.a;
            TLRPC.Chat N0 = pq7.v1(this.a).N0(Long.valueOf(-j));
            TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(j));
            e eVar = this.s1;
            if (a2 != null) {
                eVar.presentFragment(yx1.na(a2.id));
                return true;
            } else if (!hh2.t0(N0) && !hh2.j0(N0)) {
                new rs2(getContext(), N0, new ke2(this, ws2Var, (byte) 22)).show();
                return true;
            } else {
                eVar.presentFragment(yx1.na(-N0.id));
                return true;
            }
        }
        return false;
    }

    @Override
    public final void r() {
    }

    @Override
    public final void u(cm3 cm3Var) {
    }

    @Override
    public final void v(cm3 cm3Var) {
    }

    @Override
    public final void v0(float f, int i) {
    }

    public qt2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
