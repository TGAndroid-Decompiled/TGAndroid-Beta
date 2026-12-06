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
public final class sq2 extends qy0 implements ut7, wa4, oh3 {
    public static final int L1 = 0;
    public final m55 A1;
    public final View B1;
    public final ar2 C1;
    public final boolean D1;
    public final m71 E1;
    public final Paint F1;
    public ArrayList G1;
    public String H1;
    public String I1;
    public uu5 J1;
    public uu5 K1;
    public final in0 h1;
    public final in0 i1;
    public final os1 j1;
    public final long k1;
    public TLRPC.Chat l1;
    public boolean m1;
    public g61 n1;
    public g61 o1;
    public final e p1;
    public final nq2 q1;
    public final mq2 r1;
    public final mq2 s1;
    public final wt4 t1;
    public final wt4 u1;
    public final gk4 v1;
    public final mhc w1;
    public final vb x1;
    public final vb y1;
    public final m55 z1;

    public sq2(e eVar, long j, ArrayList arrayList, m71 m71Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        n63 n63Var = n63.h;
        this.h1 = new in0(1, this, n63Var, 350L, false);
        this.i1 = new in0(2, this, n63Var, 350L, false);
        this.z1 = new m55(2);
        this.A1 = new m55(8);
        Paint paint = new Paint(1);
        this.F1 = paint;
        uu5 uu5Var = uu5.e;
        this.J1 = uu5Var;
        this.K1 = uu5Var;
        ul.T(getWindow());
        this.p1 = eVar;
        if (arrayList != null) {
            z = true;
        } else {
            z = false;
        }
        this.D1 = z;
        this.G1 = arrayList;
        this.E1 = m71Var;
        Context context = eVar.getContext();
        yt7.f(this.a).b(this, yt7.V);
        yt7.f(this.a).b(this, 2);
        int i = svb.a7;
        paint.setColor(svb.w0(i, this.H0));
        H(i);
        this.b = new oq2(this, context);
        os1 os1Var = new os1((byte) 1, context, this);
        this.j1 = os1Var;
        int i2 = this.s0;
        os1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.j1, n0f.e(-1, -1, 119));
        this.x1 = new vb((byte) 9, context, this);
        this.y1 = new vb((byte) 9, context, this);
        wt4 wt4Var = new wt4(context, this.H0);
        this.t1 = wt4Var;
        wt4Var.setCloseButtonVisible(true);
        wt4Var.y = true;
        wt4Var.updateColors();
        String M0 = fg6.M0(2131745509, null);
        n7 n7Var = wt4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new kq2(this, (byte) 0));
        wt4Var.setVisibility(8);
        wt4 wt4Var2 = new wt4(context, this.H0);
        this.u1 = wt4Var2;
        wt4Var2.setCloseButtonVisible(true);
        wt4Var2.y = true;
        wt4Var2.updateColors();
        String M02 = fg6.M0(2131745509, null);
        n7 n7Var2 = wt4Var2.r;
        n7Var2.setHint(M02);
        n7Var2.addTextChangedListener(new kq2(this, (byte) 1));
        wt4Var2.setVisibility(8);
        mhc mhcVar = new mhc(context, this.a, 0, false, new gq2(this, (byte) 0), new hq2(this, (byte) 0), null, this.H0);
        this.w1 = mhcVar;
        mhcVar.j(new lq2(this, (byte) 0));
        mhcVar.setClipToPadding(false);
        mhcVar.setVisibility(8);
        mhcVar.y1();
        mhcVar.h3.r = false;
        mhcVar.setPadding(0, ul.M(52.0f) + ul.m, 0, ul.n);
        gk4 gk4Var = new gk4(eVar);
        this.v1 = gk4Var;
        gk4Var.setVisibility(8);
        gk4Var.setBackground(null);
        gk4Var.setChatPreviewDelegate(new lff((byte) 15));
        gk4Var.setUiCallback(new in6(this));
        gk4Var.b.setClipToPadding(false);
        this.B1 = new View(getContext());
        Context context2 = getContext();
        nvb nvbVar = this.H0;
        ar2 ar2Var = new ar2(context2, nvbVar, new h41((FrameLayout) this.b, nvbVar), this.a, j);
        this.C1 = ar2Var;
        ar2Var.h = new fj2(this, eVar, false, (byte) 16);
        this.k1 = j;
        this.l1 = qh7.s1(this.a).M0(Long.valueOf(j));
        qh7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.l1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.m1 = z2;
        xk4 xk4Var = new xk4(2131232714, 4, ai3.t(chat));
        xk4Var.f = this.l1;
        xk4Var.h = false;
        ArrayList arrayList2 = wt4Var.H;
        arrayList2.add(xk4Var);
        wt4Var.K = arrayList2.size() - 1;
        wt4Var.f();
        o0(svb.w0(i, this.H0));
        this.r1 = new mq2(this, context, (byte) 1);
        this.q1 = new nq2(this, context);
        this.s1 = new mq2(this, context, (byte) 0);
        this.j1.setAdapter(new ho2(this, (byte) 1));
        wt4Var.setCloseButtonOnClickListener(new iq2(this, (byte) 0));
        wt4Var2.setCloseButtonOnClickListener(new iq2(this, (byte) 1));
        ar2Var.d();
        qh7.s1(this.a).e3(0, j, true);
        z31.a((FrameLayout) this.b, new tz((byte) 7));
        ViewGroup viewGroup = this.b;
        hq2 hq2Var = new hq2(this, (byte) 1);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(viewGroup, hq2Var);
    }

    @Override
    public final boolean A() {
        if (!this.h1.f && !this.i1.f) {
            View currentView = this.j1.getCurrentView();
            if (currentView instanceof qq2) {
                return ((qq2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final void A0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = se2.V(chat);
        if (!se2.T(chat)) {
            wd wdVar = new wd(3, null, getContext());
            wdVar.t(250L);
            qh7.s1(this.a).R(getContext(), -j2, null, new ip2(this, wdVar, j, z, (byte) 1), null);
            return;
        }
        qh7.s1(this.a).Z2(j2, j, false, z, new jq2(this, V, (byte) 0));
    }

    public final void B0(yfc yfcVar) {
        Object obj = yfcVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.D1) {
                this.E1.a(chat);
                dismiss();
                return;
            }
            new ep2(getContext(), this.l1, -chat.id, new yy1(this, chat, (byte) 10)).show();
        }
    }

    @Override
    public final void E() {
        yt7.f(this.a).n(this, yt7.V);
        yt7.f(this.a).n(this, 2);
        super.E();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = yt7.V;
        long j = this.k1;
        nq2 nq2Var = this.q1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                nq2Var.d.h3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = qh7.w5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(j));
                this.l1 = M0;
                nq2Var.a.setTitle(ai3.l(M0));
                nq2Var.h.g(this.l1, nq2Var.n);
            }
        }
    }

    @Override
    public final void k(sh3 sh3Var) {
        if (qh7.s1(this.a).O1().J(sh3Var.getDialogId())) {
            e eVar = this.p1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), sh3Var.getDialogId(), deb.a((ce9) sh3Var.getParent()));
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
            int w0 = svb.w0(svb.a7, this.H0);
            if (paint.getColor() != w0) {
                o0(w0);
                paint.setColor(w0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void o(sh3 sh3Var) {
        TLRPC.TL_forumTopic f;
        if (sh3Var.getMessage() != null && (f = qh7.s1(this.a).j4.f(-sh3Var.getDialogId(), k97.c2(this.a, sh3Var.getMessage().k, true, false))) != null) {
            vr4.n(this.p1, -sh3Var.getDialogId(), f, 0);
        }
    }

    @Override
    public final void onBackPressed() {
        os1 os1Var = this.j1;
        if (os1Var.getCurrentPosition() > 0) {
            if (os1Var.getCurrentPosition() == 2) {
                in0 in0Var = this.i1;
                if (in0Var.f) {
                    this.s1.d.g3.g1(1, this.K1.b);
                    in0Var.a(false, true);
                    this.p0 = true;
                    wt4 wt4Var = this.u1;
                    ul.v1(wt4Var.r);
                    wt4Var.r.clearFocus();
                    return;
                }
            }
            os1Var.E(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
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
            float a = pte.a(f);
            float T1 = ul.T1(0.9f, 1.0f, a);
            nq2 nq2Var = this.q1;
            nq2Var.a.setAlpha(a);
            nq2Var.a.setScaleX(T1);
            nq2Var.a.setScaleY(T1);
            a aVar = nq2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float T12 = ul.T1(0.9f, 1.0f, f);
            wt4 wt4Var = this.t1;
            wt4Var.setAlpha(f);
            wt4Var.setScaleX(T12);
            wt4Var.setScaleY(T12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            wt4Var.setVisibility(i7);
            nq2Var.d.setAlpha(a);
            mhc mhcVar = nq2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            mhcVar.setVisibility(i8);
            this.n1.setAlpha(a);
            this.n1.setScaleX(ul.T1(0.95f, 1.0f, a));
            this.n1.setScaleY(ul.T1(0.95f, 1.0f, a));
            g61 g61Var = this.n1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            g61Var.setVisibility(i9);
            gk4 gk4Var = this.v1;
            gk4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            gk4Var.setVisibility(i10);
            this.b.invalidate();
            this.x1.invalidate();
        }
        if (i == 2) {
            float a2 = pte.a(f);
            float T13 = ul.T1(0.9f, 1.0f, a2);
            mq2 mq2Var = this.s1;
            mq2Var.a.setAlpha(a2);
            mq2Var.a.setScaleX(T13);
            mq2Var.a.setScaleY(T13);
            a aVar2 = mq2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float T14 = ul.T1(0.9f, 1.0f, f);
            wt4 wt4Var2 = this.u1;
            wt4Var2.setAlpha(f);
            wt4Var2.setScaleX(T14);
            wt4Var2.setScaleY(T14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            wt4Var2.setVisibility(i3);
            mq2Var.d.setAlpha(a2);
            mhc mhcVar2 = mq2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            mhcVar2.setVisibility(i4);
            if (!this.D1) {
                this.o1.setAlpha(a2);
                this.o1.setScaleX(ul.T1(0.95f, 1.0f, a2));
                this.o1.setScaleY(ul.T1(0.95f, 1.0f, a2));
                g61 g61Var2 = this.o1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                g61Var2.setVisibility(i5);
            }
            mhc mhcVar3 = this.w1;
            mhcVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            mhcVar3.setVisibility(i11);
            this.b.invalidate();
            this.y1.invalidate();
        }
    }

    public final boolean y0(yfc yfcVar) {
        Object obj = yfcVar.H;
        if (obj instanceof yp2) {
            yp2 yp2Var = (yp2) obj;
            long j = yp2Var.a;
            TLRPC.Chat M0 = qh7.s1(this.a).M0(Long.valueOf(-j));
            TLRPC.User X1 = qh7.s1(this.a).X1(Long.valueOf(j));
            e eVar = this.p1;
            if (X1 != null) {
                eVar.presentFragment(gw1.ga(X1.id));
                return true;
            } else if (!se2.t0(M0) && !se2.j0(M0)) {
                new tp2(getContext(), M0, new cc2(this, yp2Var, (byte) 21)).show();
                return true;
            } else {
                eVar.presentFragment(gw1.ga(-M0.id));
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
            arrayList.add(yfc.F(99, (int) (ul.q.y * 0.35f)));
            arrayList.add(yfc.F(0, ul.M(56.0f)));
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
                        arrayList.add(yfc.x(chat));
                    }
                } else {
                    arrayList.add(yfc.x(chat));
                }
            }
        }
    }

    @Override
    public final void s() {
    }

    @Override
    public final void v(sh3 sh3Var) {
    }

    @Override
    public final void w(sh3 sh3Var) {
    }

    @Override
    public final void J(float f, int i) {
    }

    public sq2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
