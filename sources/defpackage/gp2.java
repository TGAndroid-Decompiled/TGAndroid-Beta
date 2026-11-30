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
public final class gp2 extends nx0 implements ap7, b94, tf3 {
    public static final int P1 = 0;
    public final hcc A1;
    public final sb B1;
    public final sb C1;
    public final k25 D1;
    public final k25 E1;
    public final View F1;
    public final op2 G1;
    public final boolean H1;
    public final j61 I1;
    public final Paint J1;
    public ArrayList K1;
    public String L1;
    public String M1;
    public lr5 N1;
    public lr5 O1;
    public final fm0 l1;
    public final fm0 m1;
    public final kr1 n1;
    public final long o1;
    public TLRPC.Chat p1;
    public boolean q1;
    public d51 r1;
    public d51 s1;
    public final e t1;
    public final ap2 u1;
    public final zo2 v1;
    public final zo2 w1;
    public final or4 x1;
    public final or4 y1;
    public final vh4 z1;

    public gp2(e eVar, long j, ArrayList arrayList, j61 j61Var) {
        super(eVar.getResourceProvider(), eVar.getContext(), true, true);
        boolean z;
        boolean z2;
        t43 t43Var = t43.h;
        this.l1 = new fm0(1, this, t43Var, 350L, false);
        this.m1 = new fm0(2, this, t43Var, 350L, false);
        this.D1 = new k25(2);
        this.E1 = new k25(8);
        Paint paint = new Paint(1);
        this.J1 = paint;
        lr5 lr5Var = lr5.e;
        this.N1 = lr5Var;
        this.O1 = lr5Var;
        gl.T(getWindow());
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
        ep7.f(this.a).b(this, ep7.T);
        ep7.f(this.a).b(this, 2);
        int i = pqb.a7;
        paint.setColor(pqb.v0(i, this.J0));
        L(i);
        this.b = new bp2(this, context);
        kr1 kr1Var = new kr1((byte) 1, context, this);
        this.n1 = kr1Var;
        int i2 = this.u0;
        kr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(this.n1, que.e(-1, -1, 119));
        this.B1 = new sb((byte) 9, context, this);
        this.C1 = new sb((byte) 9, context, this);
        or4 or4Var = new or4(context, this.J0);
        this.x1 = or4Var;
        or4Var.setCloseButtonVisible(true);
        or4Var.y = true;
        or4Var.updateColors();
        String M0 = sc6.M0(2131745556, null);
        l7 l7Var = or4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new yo2(this, (byte) 0));
        or4Var.setVisibility(8);
        or4 or4Var2 = new or4(context, this.J0);
        this.y1 = or4Var2;
        or4Var2.setCloseButtonVisible(true);
        or4Var2.y = true;
        or4Var2.updateColors();
        String M02 = sc6.M0(2131745556, null);
        l7 l7Var2 = or4Var2.r;
        l7Var2.setHint(M02);
        l7Var2.addTextChangedListener(new yo2(this, (byte) 1));
        or4Var2.setVisibility(8);
        hcc hccVar = new hcc(context, this.a, 0, false, new uo2(this, (byte) 0), new vo2(this, (byte) 0), null, this.J0);
        this.A1 = hccVar;
        hccVar.j(new y(this, (byte) 29));
        hccVar.setClipToPadding(false);
        hccVar.setVisibility(8);
        hccVar.u1();
        hccVar.g3.r = false;
        hccVar.setPadding(0, gl.M(52.0f) + gl.m, 0, gl.n);
        vh4 vh4Var = new vh4(eVar);
        this.z1 = vh4Var;
        vh4Var.setVisibility(8);
        vh4Var.setBackground(null);
        vh4Var.setChatPreviewDelegate(new w9f((byte) 15));
        vh4Var.setUiCallback(new t05(this));
        vh4Var.b.setClipToPadding(false);
        this.F1 = new View(getContext());
        Context context2 = getContext();
        kqb kqbVar = this.J0;
        op2 op2Var = new op2(context2, kqbVar, new e31((FrameLayout) this.b, kqbVar), this.a, j);
        this.G1 = op2Var;
        op2Var.h = new uy6(this, eVar, (byte) 15);
        this.o1 = j;
        this.p1 = ce7.s1(this.a).M0(Long.valueOf(j));
        ce7.s1(this.a).N0(j);
        TLRPC.Chat chat = this.p1;
        if (chat != null && chat.collapsed_in_dialogs) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.q1 = z2;
        mi4 mi4Var = new mi4(2131232709, 4, fg3.t(chat));
        mi4Var.f = this.p1;
        mi4Var.h = false;
        ArrayList arrayList2 = or4Var.H;
        arrayList2.add(mi4Var);
        or4Var.K = arrayList2.size() - 1;
        or4Var.f();
        s0(pqb.v0(i, this.J0));
        this.v1 = new zo2(this, context, (byte) 1);
        this.u1 = new ap2(this, context);
        this.w1 = new zo2(this, context, (byte) 0);
        this.n1.setAdapter(new vm2(this, (byte) 1));
        or4Var.setCloseButtonOnClickListener(new wo2(this, (byte) 0));
        or4Var2.setCloseButtonOnClickListener(new wo2(this, (byte) 1));
        op2Var.d();
        ce7.s1(this.a).e3(0, j, true);
        w21.a((FrameLayout) this.b, new oy((byte) 6));
        ViewGroup viewGroup = this.b;
        vo2 vo2Var = new vo2(this, (byte) 1);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(viewGroup, vo2Var);
    }

    @Override
    public final boolean D() {
        if (!this.l1.f && !this.m1.f) {
            View currentView = this.n1.getCurrentView();
            if (currentView instanceof ep2) {
                return ((ep2) currentView).e;
            }
            return true;
        }
        return false;
    }

    public final boolean E0(tac tacVar) {
        Object obj = tacVar.H;
        if (obj instanceof mo2) {
            mo2 mo2Var = (mo2) obj;
            long j = mo2Var.a;
            TLRPC.Chat M0 = ce7.s1(this.a).M0(Long.valueOf(-j));
            TLRPC.User X1 = ce7.s1(this.a).X1(Long.valueOf(j));
            e eVar = this.t1;
            if (X1 != null) {
                eVar.presentFragment(cv1.ga(X1.id));
                return true;
            } else if (!fd2.t0(M0) && !fd2.j0(M0)) {
                new ho2(getContext(), M0, new la2(this, mo2Var, (byte) 22)).show();
                return true;
            } else {
                eVar.presentFragment(cv1.ga(-M0.id));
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
            arrayList.add(tac.E(99, (int) (gl.q.y * 0.35f)));
            arrayList.add(tac.E(0, gl.M(56.0f)));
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
                        arrayList.add(tac.w(chat));
                    }
                } else {
                    arrayList.add(tac.w(chat));
                }
            }
        }
    }

    public final void G0(TLRPC.Chat chat, long j, boolean z) {
        long j2 = -chat.id;
        boolean V = fd2.V(chat);
        if (!fd2.T(chat)) {
            hd hdVar = new hd(3, null, getContext());
            hdVar.q(250L);
            ce7.s1(this.a).R(getContext(), -j2, null, new xn2(this, hdVar, j, z, (byte) 1), null);
            return;
        }
        ce7.s1(this.a).Z2(j2, j, false, z, new xo2(this, V, (byte) 0));
    }

    @Override
    public final void H() {
        ep7.f(this.a).n(this, ep7.T);
        ep7.f(this.a).n(this, 2);
        super.H();
    }

    public final void H0(tac tacVar) {
        Object obj = tacVar.H;
        if (obj instanceof TLRPC.Chat) {
            TLRPC.Chat chat = (TLRPC.Chat) obj;
            if (this.H1) {
                this.I1.a(chat);
                dismiss();
                return;
            }
            new tn2(getContext(), this.p1, -chat.id, new ux1(this, chat, (byte) 10)).show();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        int i3 = ep7.T;
        long j = this.o1;
        ap2 ap2Var = this.u1;
        if (i == i3) {
            if (((TLRPC.ChatFull) objArr[0]).id == j) {
                ap2Var.d.g3.O(true);
            }
        } else if (i == 2) {
            Integer num = (Integer) objArr[0];
            int intValue = num.intValue();
            int i4 = ce7.s5;
            if ((intValue & 8192) != 0 || (num.intValue() & 2) != 0 || (num.intValue() & 8) != 0 || (num.intValue() & 16) != 0) {
                TLRPC.Chat M0 = ce7.s1(this.a).M0(Long.valueOf(j));
                this.p1 = M0;
                ap2Var.a.setTitle(fg3.l(M0));
                ap2Var.h.g(this.p1, ap2Var.n);
            }
        }
    }

    @Override
    public final void k(xf3 xf3Var) {
        if (ce7.s1(this.a).O1().J(xf3Var.getDialogId())) {
            e eVar = this.t1;
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), xf3Var.getDialogId(), a9b.a((l99) xf3Var.getParent()));
        }
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void o(xf3 xf3Var) {
        TLRPC.TL_forumTopic f;
        if (xf3Var.getMessage() != null && (f = ce7.s1(this.a).h4.f(-xf3Var.getDialogId(), y57.b2(this.a, xf3Var.getMessage().k, true, false))) != null) {
            pp4.n(this.t1, -xf3Var.getDialogId(), f, 0);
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
                    or4 or4Var = this.y1;
                    gl.u1(or4Var.r);
                    or4Var.r.clearFocus();
                    return;
                }
            }
            kr1Var.F(0);
            return;
        }
        super.onBackPressed();
    }

    @Override
    public final void p0() {
        Paint paint = this.J1;
        try {
            super.p0();
            int v0 = pqb.v0(pqb.a7, this.J0);
            if (paint.getColor() != v0) {
                s0(v0);
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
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
            float a = nne.a(f);
            float S1 = gl.S1(0.9f, 1.0f, a);
            ap2 ap2Var = this.u1;
            ap2Var.a.setAlpha(a);
            ap2Var.a.setScaleX(S1);
            ap2Var.a.setScaleY(S1);
            a aVar = ap2Var.a;
            int i12 = (a > 0.0f ? 1 : (a == 0.0f ? 0 : -1));
            if (i12 > 0) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            aVar.setVisibility(i6);
            float S12 = gl.S1(0.9f, 1.0f, f);
            or4 or4Var = this.x1;
            or4Var.setAlpha(f);
            or4Var.setScaleX(S12);
            or4Var.setScaleY(S12);
            int i13 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i13 > 0) {
                i7 = 0;
            } else {
                i7 = 8;
            }
            or4Var.setVisibility(i7);
            ap2Var.d.setAlpha(a);
            hcc hccVar = ap2Var.d;
            if (i12 > 0) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            hccVar.setVisibility(i8);
            this.r1.setAlpha(a);
            this.r1.setScaleX(gl.S1(0.95f, 1.0f, a));
            this.r1.setScaleY(gl.S1(0.95f, 1.0f, a));
            d51 d51Var = this.r1;
            if (i12 > 0) {
                i9 = 0;
            } else {
                i9 = 8;
            }
            d51Var.setVisibility(i9);
            vh4 vh4Var = this.z1;
            vh4Var.setAlpha(f);
            if (i13 > 0) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            vh4Var.setVisibility(i10);
            this.b.invalidate();
            this.B1.invalidate();
        }
        if (i == 2) {
            float a2 = nne.a(f);
            float S13 = gl.S1(0.9f, 1.0f, a2);
            zo2 zo2Var = this.w1;
            zo2Var.a.setAlpha(a2);
            zo2Var.a.setScaleX(S13);
            zo2Var.a.setScaleY(S13);
            a aVar2 = zo2Var.a;
            int i14 = (a2 > 0.0f ? 1 : (a2 == 0.0f ? 0 : -1));
            if (i14 > 0) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            aVar2.setVisibility(i2);
            float S14 = gl.S1(0.9f, 1.0f, f);
            or4 or4Var2 = this.y1;
            or4Var2.setAlpha(f);
            or4Var2.setScaleX(S14);
            or4Var2.setScaleY(S14);
            int i15 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
            if (i15 > 0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            or4Var2.setVisibility(i3);
            zo2Var.d.setAlpha(a2);
            hcc hccVar2 = zo2Var.d;
            if (i14 > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            hccVar2.setVisibility(i4);
            if (!this.H1) {
                this.s1.setAlpha(a2);
                this.s1.setScaleX(gl.S1(0.95f, 1.0f, a2));
                this.s1.setScaleY(gl.S1(0.95f, 1.0f, a2));
                d51 d51Var2 = this.s1;
                if (i14 > 0) {
                    i5 = 0;
                } else {
                    i5 = 8;
                }
                d51Var2.setVisibility(i5);
            }
            hcc hccVar3 = this.A1;
            hccVar3.setAlpha(f);
            if (i15 > 0) {
                i11 = 0;
            }
            hccVar3.setVisibility(i11);
            this.b.invalidate();
            this.C1.invalidate();
        }
    }

    @Override
    public final void r() {
    }

    @Override
    public final void v(xf3 xf3Var) {
    }

    @Override
    public final void w(xf3 xf3Var) {
    }

    @Override
    public final void v0(float f, int i) {
    }

    public gp2(e eVar, long j) {
        this(eVar, j, null, null);
    }
}
