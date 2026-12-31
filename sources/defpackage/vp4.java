package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
public final class vp4 extends sz0 {
    public static final int z2 = 0;
    public String R1;
    public int S1;
    public phd T1;
    public thd U1;
    public final boolean V1;
    public String W1;
    public ArrayList X1;
    public boolean Y1;
    public CharSequence Z1;
    public ArrayList a2;
    public ArrayList b2;
    public ArrayList c2;
    public ArrayList d2;
    public FrameLayout e2;
    public rp4 f2;
    public View g2;
    public up4 h2;
    public int i2;
    public int j2;
    public int k2;
    public int l2;
    public int m2;
    public int n2;
    public int o2;
    public int p2;
    public int q2;
    public int r2;
    public sp4 s2;
    public int t2;
    public boolean u2;
    public yjf v2;
    public int w2;
    public long x2;
    public long y2;

    public vp4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        mf7 mf7Var;
        iqb O0;
        this.S1 = -1;
        this.W1 = "";
        this.X1 = new ArrayList();
        this.Z1 = "";
        this.b2 = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.c2 = arrayList2;
        this.t2 = -1;
        this.w2 = -5;
        this.S1 = i;
        this.V1 = true;
        this.a2 = new ArrayList();
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        ArrayList arrayList3 = eVar.getMessagesController().L0;
        if (arrayList3 != null) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                if (((mf7) arrayList3.get(i2)).a == i) {
                    mf7Var = (mf7) arrayList3.get(i2);
                    break;
                }
            }
        }
        mf7Var = null;
        if (mf7Var != null) {
            this.W1 = mf7Var.b;
            this.X1 = mf7Var.c;
            this.Y1 = mf7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                bnc C1 = eVar.getMessagesController().C1(((Long) this.c2.get(i3)).longValue());
                if ((C1 instanceof unc) || (C1 instanceof snc)) {
                    this.a2.add(C1);
                }
            }
            for (int i4 = 0; i4 < mf7Var.h.size(); i4++) {
                Long l = (Long) mf7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    bnc C12 = eVar.getMessagesController().C1(longValue);
                    if (((C12 instanceof unc) || (C12 instanceof snc)) && ((O0 = eVar.getMessagesController().O0(Long.valueOf(-longValue))) == null || !gd2.r0(O0))) {
                        this.a2.add(C12);
                    }
                }
            }
        }
        W0();
    }

    public static void X0(e eVar, int i, yjf yjfVar) {
        mf7 mf7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((mf7) arrayList.get(i2)).a == i) {
                    mf7Var = (mf7) arrayList.get(i2);
                    break;
                }
            }
        }
        mf7Var = null;
        rg7 rg7Var = new rg7(i, eVar, yjfVar, (byte) 28);
        if (mf7Var != null && mf7Var.e()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
            String M0 = rf6.M0(2131750713, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            bfVar.X = rf6.M0(2131750711, null);
            alertDialog$Builder.g(rf6.M0(2131752532, null), new o62(yjfVar, (byte) 1));
            alertDialog$Builder.j(rf6.M0(2131751521, null), new et3(rg7Var, (byte) 26));
            eVar.showDialog(bfVar);
            TextView textView = (TextView) bfVar.d(-1);
            if (textView != null) {
                bwe.X(textView, ave.k7, null);
                return;
            }
            return;
        }
        rg7Var.run();
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        return new xc(this, (byte) 10);
    }

    @Override
    public final CharSequence E0() {
        if (this.V1) {
            return rf6.M0(2131750551, null);
        }
        if (this.T1 instanceof qhd) {
            return rf6.M0(2131750554, null);
        }
        ArrayList arrayList = this.a2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return rf6.M0(2131750553, null);
        }
        return rf6.M0(2131750552, null);
    }

    @Override
    public final void L0(cqa cqaVar) {
        float f;
        rb9 rb9Var = this.m1;
        rb9Var.setOverScrollMode(2);
        int M = pm.M(6.0f);
        int M2 = pm.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        rb9Var.setPadding(M, 0, M2, pm.M(f));
        rb9Var.setOnItemClickListener(new si4(this, (byte) 3));
    }

    public final void U0(boolean z) {
        String str;
        String G = rf6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (z && this.s2 != null) {
            str = ", " + ((Object) this.s2.b.getText());
        } else {
            str = "";
        }
        pm.k2(G.concat(str));
    }

    public final void V0(sp4 sp4Var, boolean z) {
        int i;
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i2 = 0;
        if (!z) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                long n = nth.n((bnc) arrayList.get(i3));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        Y0(true);
        if (z) {
            i = 2131745193;
        } else {
            i = 2131751380;
        }
        sp4Var.a(rf6.M0(i, null), new kd7(this, sp4Var, z, (byte) 21));
        U0(true);
        while (true) {
            rb9 rb9Var = this.m1;
            if (i2 < rb9Var.getChildCount()) {
                View childAt = rb9Var.getChildAt(i2);
                if (childAt instanceof tg5) {
                    Object tag = childAt.getTag();
                    if (tag instanceof Long) {
                        ((tg5) childAt).c(arrayList2.contains((Long) tag), true);
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    public final void W0() {
        boolean z;
        long j;
        boolean r0;
        ArrayList arrayList = this.d2;
        this.Z1 = pm.L2(this.W1, "✱", "*");
        ArrayList arrayList2 = this.a2;
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                bnc bncVar = (bnc) arrayList2.get(i);
                if (bncVar != null) {
                    if (bncVar instanceof wnc) {
                        j = bncVar.user_id;
                        z = false;
                    } else {
                        boolean z3 = bncVar instanceof unc;
                        e eVar = this.q1;
                        if (z3) {
                            j = -bncVar.chat_id;
                            r0 = gd2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else if (bncVar instanceof snc) {
                            j = -bncVar.channel_id;
                            r0 = gd2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else {
                            z = false;
                            j = 0;
                        }
                        z = !r0;
                    }
                    if (j != 0 && !this.V1) {
                        if (z) {
                            this.b2.add(Long.valueOf(j));
                        }
                        this.c2.add(Long.valueOf(j));
                    }
                }
            }
        }
        this.i2 = 1;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int i2 = this.i2;
            int i3 = i2 + 1;
            this.j2 = i2;
            int i4 = i2 + 2;
            this.i2 = i4;
            this.k2 = i3;
            this.l2 = i4;
            int size = arrayList2.size() + i4;
            this.i2 = size;
            this.m2 = size;
        } else {
            this.j2 = -1;
            this.k2 = -1;
            this.l2 = -1;
            this.m2 = -1;
        }
        int i5 = this.i2;
        this.i2 = i5 + 1;
        this.n2 = i5;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i6 = this.i2;
            int i7 = i6 + 1;
            this.i2 = i7;
            this.o2 = i6;
            this.p2 = i7;
            int size2 = arrayList.size() + i7;
            this.q2 = size2;
            this.i2 = size2 + 1;
            this.r2 = size2;
        } else {
            this.o2 = -1;
            this.p2 = -1;
            this.q2 = -1;
            this.r2 = -1;
        }
        Context context = getContext();
        ?? frameLayout = new FrameLayout(context);
        t43 t43Var = t43.h;
        frameLayout.e = new un(350L, t43Var);
        float f = 0.0f;
        frameLayout.n = 0.0f;
        frameLayout.w = 1.0f;
        frameLayout.H = 1.0f;
        frameLayout.I = true;
        frameLayout.M = ave.I.o();
        View view = new View(context);
        frameLayout.f = view;
        int i8 = ave.xi;
        view.setBackground(sue.d(0, sue.b(ave.v0(null, i8, false)), 8.0f));
        frameLayout.addView(view, g2i.c(-1.0f, -1));
        ShapeDrawable Z = ave.Z(pm.M(8.0f), ave.v0(null, i8, false));
        frameLayout.h = Z;
        frameLayout.setBackground(Z);
        Paint paint = new Paint(1);
        frameLayout.a = paint;
        int i9 = ave.Bi;
        paint.setColor(ave.v0(null, i9, false));
        wo woVar = new wo(true, true, false);
        frameLayout.b = woVar;
        woVar.n(0.3f, 250L, t43Var);
        woVar.setCallback(frameLayout);
        woVar.w(pm.M(14.0f));
        woVar.x(pm.o());
        woVar.u(ave.v0(null, i9, false));
        woVar.t("", true, true);
        woVar.b = 1;
        wo woVar2 = new wo(false, false, true);
        frameLayout.c = woVar2;
        woVar2.n(0.3f, 250L, t43Var);
        woVar2.setCallback(frameLayout);
        woVar2.w(pm.M(12.0f));
        woVar2.x(pm.o());
        woVar2.u(ave.v0(null, i8, false));
        woVar2.t("", true, true);
        woVar2.b = 1;
        frameLayout.setWillNotDraw(false);
        this.f2 = frameLayout;
        frameLayout.setOnClickListener(new dg3(this, (byte) 21));
        this.b.addView(this.f2, g2i.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        bwe.h(ave.U6, null, view2);
        this.b.addView(this.g2, g2i.d(-1, 1.0f / pm.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        int M = pm.M(6.0f);
        int M2 = pm.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        }
        this.m1.setPadding(M, 0, M2, pm.M(f));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.e2 = frameLayout2;
        this.b.addView(frameLayout2, g2i.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        E(ave.v0(null, ave.b5, false));
        Y0(false);
        this.n1.setTitle(E0());
    }

    public final void Y0(boolean z) {
        String M0;
        float f;
        int i;
        phd phdVar = this.T1;
        ArrayList arrayList = this.c2;
        int size = arrayList.size();
        rp4 rp4Var = this.f2;
        if (rp4Var != null) {
            if (this.V1) {
                if (size > 0) {
                    i = 2131750587;
                } else {
                    i = 2131750588;
                }
                rp4Var.b(rf6.M0(i, null), z);
            } else {
                ArrayList arrayList2 = this.a2;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    int i2 = 0;
                    if (phdVar instanceof qhd) {
                        this.f2.b(rf6.V(null, null, 2131750593, z77.Q5(wx3.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        rp4 rp4Var2 = this.f2;
                        if (this.Y1) {
                            i2 = 26;
                        }
                        rp4Var2.b.p = i2;
                    } else {
                        rp4 rp4Var3 = this.f2;
                        if (size > 0) {
                            M0 = rf6.G(size, "FolderLinkButtonJoinPlural", new Object[0]);
                        } else {
                            M0 = rf6.M0(2131750589, null);
                        }
                        rp4Var3.b(M0, z);
                    }
                } else {
                    this.f2.b(rf6.M0(2131747363, null), z);
                }
            }
            rp4 rp4Var4 = this.f2;
            wo woVar = rp4Var4.c;
            if (z) {
                woVar.a();
                int i3 = rp4Var4.y;
                if (size != i3 && size > 0 && i3 > 0) {
                    ValueAnimator valueAnimator = rp4Var4.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        rp4Var4.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    rp4Var4.x = ofFloat;
                    ofFloat.addUpdateListener(new pp4(rp4Var4, (byte) 1));
                    rp4Var4.x.addListener(new qg4(rp4Var4, (byte) 2));
                    c50.p(2.0f, rp4Var4.x);
                    rp4Var4.x.setDuration(200L);
                    rp4Var4.x.start();
                }
            }
            rp4Var4.y = size;
            if (size != 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            rp4Var4.d = f;
            woVar.t(String.valueOf(size), z, true);
            rp4Var4.invalidate();
            if (phdVar instanceof qhd) {
                this.f2.setEnabled(!arrayList.isEmpty());
            }
        }
        up4 up4Var = this.h2;
        if (up4Var != null) {
            up4Var.a();
        }
    }

    public final void Z0() {
        int i;
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        sp4 sp4Var = this.s2;
        if (sp4Var == null) {
            return;
        }
        boolean z = false;
        if (this.V1) {
            sp4Var.b(rf6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            sp4Var.b(rf6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 != null && arrayList2.size() - arrayList.size() > 1) {
            if (this.c2.size() >= arrayList2.size() - arrayList.size()) {
                z = true;
            }
            sp4 sp4Var2 = this.s2;
            if (z) {
                i = 2131751380;
            } else {
                i = 2131745193;
            }
            sp4Var2.a(rf6.M0(i, null), new yhf(this, z, (byte) 20));
            return;
        }
        this.s2.a("", null);
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        if (this.t2 >= 0) {
            this.q1.getConnectionsManager().cancelRequest(this.t2, true);
        }
        yjf yjfVar = this.v2;
        if (yjfVar != null) {
            yjfVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = ave.v0(null, ave.b5, false);
            if (this.I0 != v0) {
                E(v0);
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
