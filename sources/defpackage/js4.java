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
public final class js4 extends d01 {
    public static final int z2 = 0;
    public String R1;
    public int S1;
    public n9d T1;
    public q9d U1;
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
    public fs4 f2;
    public View g2;
    public is4 h2;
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
    public gs4 s2;
    public int t2;
    public boolean u2;
    public ubf v2;
    public int w2;
    public long x2;
    public long y2;

    public js4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        sj7 sj7Var;
        bxb O0;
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
                if (((sj7) arrayList3.get(i2)).a == i) {
                    sj7Var = (sj7) arrayList3.get(i2);
                    break;
                }
            }
        }
        sj7Var = null;
        if (sj7Var != null) {
            this.W1 = sj7Var.b;
            this.X1 = sj7Var.c;
            this.Y1 = sj7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                ukc C1 = eVar.getMessagesController().C1(((Long) this.c2.get(i3)).longValue());
                if ((C1 instanceof jlc) || (C1 instanceof hlc)) {
                    this.a2.add(C1);
                }
            }
            for (int i4 = 0; i4 < sj7Var.h.size(); i4++) {
                Long l = (Long) sj7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    ukc C12 = eVar.getMessagesController().C1(longValue);
                    if (((C12 instanceof jlc) || (C12 instanceof hlc)) && ((O0 = eVar.getMessagesController().O0(Long.valueOf(-longValue))) == null || !qe2.r0(O0))) {
                        this.a2.add(C12);
                    }
                }
            }
        }
        W0();
    }

    public static void X0(e eVar, int i, ubf ubfVar) {
        sj7 sj7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((sj7) arrayList.get(i2)).a == i) {
                    sj7Var = (sj7) arrayList.get(i2);
                    break;
                }
            }
        }
        sj7Var = null;
        qm7 qm7Var = new qm7(i, eVar, ubfVar, (byte) 28);
        if (sj7Var != null && sj7Var.e()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
            String M0 = fj6.M0(2131750713, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = fj6.M0(2131750711, null);
            alertDialog$Builder.g(fj6.M0(2131752532, null), new t72(ubfVar, (byte) 1));
            alertDialog$Builder.j(fj6.M0(2131751521, null), new uu3(qm7Var, (byte) 26));
            eVar.showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                ane.X(textView, yle.k7, null);
                return;
            }
            return;
        }
        qm7Var.run();
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        return new vc(this, (byte) 8);
    }

    @Override
    public final CharSequence F0() {
        if (this.V1) {
            return fj6.M0(2131750551, null);
        }
        if (this.T1 instanceof o9d) {
            return fj6.M0(2131750554, null);
        }
        ArrayList arrayList = this.a2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return fj6.M0(2131750553, null);
        }
        return fj6.M0(2131750552, null);
    }

    @Override
    public final void L0(uwa uwaVar) {
        float f;
        ch9 ch9Var = this.m1;
        ch9Var.setOverScrollMode(2);
        int M = nm.M(6.0f);
        int M2 = nm.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        ch9Var.setPadding(M, 0, M2, nm.M(f));
        ch9Var.setOnItemClickListener(new el4(this, (byte) 3));
    }

    public final void U0(boolean z) {
        String str;
        String G = fj6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (z && this.s2 != null) {
            str = ", " + ((Object) this.s2.b.getText());
        } else {
            str = "";
        }
        nm.k2(G.concat(str));
    }

    public final void V0(gs4 gs4Var, boolean z) {
        int i;
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i2 = 0;
        if (!z) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                long n = gj3.n((ukc) arrayList.get(i3));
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
        gs4Var.a(fj6.M0(i, null), new lh7(this, gs4Var, z, (byte) 21));
        U0(true);
        while (true) {
            ch9 ch9Var = this.m1;
            if (i2 < ch9Var.getChildCount()) {
                View childAt = ch9Var.getChildAt(i2);
                if (childAt instanceof sj5) {
                    Object tag = childAt.getTag();
                    if (tag instanceof Long) {
                        ((sj5) childAt).c(arrayList2.contains((Long) tag), true);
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
        this.Z1 = nm.L2(this.W1, "✱", "*");
        ArrayList arrayList2 = this.a2;
        if (arrayList2 != null) {
            for (int i = 0; i < arrayList2.size(); i++) {
                ukc ukcVar = (ukc) arrayList2.get(i);
                if (ukcVar != null) {
                    if (ukcVar instanceof llc) {
                        j = ukcVar.user_id;
                        z = false;
                    } else {
                        boolean z3 = ukcVar instanceof jlc;
                        e eVar = this.q1;
                        if (z3) {
                            j = -ukcVar.chat_id;
                            r0 = qe2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else if (ukcVar instanceof hlc) {
                            j = -ukcVar.channel_id;
                            r0 = qe2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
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
        i63 i63Var = i63.h;
        frameLayout.e = new sn(350L, i63Var);
        float f = 0.0f;
        frameLayout.n = 0.0f;
        frameLayout.w = 1.0f;
        frameLayout.H = 1.0f;
        frameLayout.I = true;
        frameLayout.M = yle.I.o();
        View view = new View(context);
        frameLayout.f = view;
        int i8 = yle.xi;
        view.setBackground(qle.d(0, qle.b(yle.v0(null, i8, false)), 8.0f));
        frameLayout.addView(view, euh.c(-1.0f, -1));
        ShapeDrawable Z = yle.Z(nm.M(8.0f), yle.v0(null, i8, false));
        frameLayout.h = Z;
        frameLayout.setBackground(Z);
        Paint paint = new Paint(1);
        frameLayout.a = paint;
        int i9 = yle.Bi;
        paint.setColor(yle.v0(null, i9, false));
        uo uoVar = new uo(true, true, false);
        frameLayout.b = uoVar;
        uoVar.n(0.3f, 250L, i63Var);
        uoVar.setCallback(frameLayout);
        uoVar.w(nm.M(14.0f));
        uoVar.x(nm.o());
        uoVar.u(yle.v0(null, i9, false));
        uoVar.t("", true, true);
        uoVar.b = 1;
        uo uoVar2 = new uo(false, false, true);
        frameLayout.c = uoVar2;
        uoVar2.n(0.3f, 250L, i63Var);
        uoVar2.setCallback(frameLayout);
        uoVar2.w(nm.M(12.0f));
        uoVar2.x(nm.o());
        uoVar2.u(yle.v0(null, i8, false));
        uoVar2.t("", true, true);
        uoVar2.b = 1;
        frameLayout.setWillNotDraw(false);
        this.f2 = frameLayout;
        frameLayout.setOnClickListener(new uh3(this, (byte) 21));
        this.b.addView(this.f2, euh.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        ane.h(yle.U6, null, view2);
        this.b.addView(this.g2, euh.d(-1, 1.0f / nm.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        int M = nm.M(6.0f);
        int M2 = nm.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        }
        this.m1.setPadding(M, 0, M2, nm.M(f));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.e2 = frameLayout2;
        this.b.addView(frameLayout2, euh.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        E(yle.v0(null, yle.b5, false));
        Y0(false);
        this.n1.setTitle(F0());
    }

    public final void Y0(boolean z) {
        String M0;
        float f;
        int i;
        n9d n9dVar = this.T1;
        ArrayList arrayList = this.c2;
        int size = arrayList.size();
        fs4 fs4Var = this.f2;
        if (fs4Var != null) {
            if (this.V1) {
                if (size > 0) {
                    i = 2131750587;
                } else {
                    i = 2131750588;
                }
                fs4Var.b(fj6.M0(i, null), z);
            } else {
                ArrayList arrayList2 = this.a2;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    int i2 = 0;
                    if (n9dVar instanceof o9d) {
                        this.f2.b(fj6.V(null, null, 2131750593, dc7.Q5(oz3.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        fs4 fs4Var2 = this.f2;
                        if (this.Y1) {
                            i2 = 26;
                        }
                        fs4Var2.b.p = i2;
                    } else {
                        fs4 fs4Var3 = this.f2;
                        if (size > 0) {
                            M0 = fj6.G(size, "FolderLinkButtonJoinPlural", new Object[0]);
                        } else {
                            M0 = fj6.M0(2131750589, null);
                        }
                        fs4Var3.b(M0, z);
                    }
                } else {
                    this.f2.b(fj6.M0(2131747363, null), z);
                }
            }
            fs4 fs4Var4 = this.f2;
            uo uoVar = fs4Var4.c;
            if (z) {
                uoVar.a();
                int i3 = fs4Var4.y;
                if (size != i3 && size > 0 && i3 > 0) {
                    ValueAnimator valueAnimator = fs4Var4.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        fs4Var4.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    fs4Var4.x = ofFloat;
                    ofFloat.addUpdateListener(new ds4(fs4Var4, (byte) 1));
                    fs4Var4.x.addListener(new ui4(fs4Var4, (byte) 2));
                    h50.p(2.0f, fs4Var4.x);
                    fs4Var4.x.setDuration(200L);
                    fs4Var4.x.start();
                }
            }
            fs4Var4.y = size;
            if (size != 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            fs4Var4.d = f;
            uoVar.t(String.valueOf(size), z, true);
            fs4Var4.invalidate();
            if (n9dVar instanceof o9d) {
                this.f2.setEnabled(!arrayList.isEmpty());
            }
        }
        is4 is4Var = this.h2;
        if (is4Var != null) {
            is4Var.a();
        }
    }

    public final void Z0() {
        int i;
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        gs4 gs4Var = this.s2;
        if (gs4Var == null) {
            return;
        }
        boolean z = false;
        if (this.V1) {
            gs4Var.b(fj6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            gs4Var.b(fj6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 != null && arrayList2.size() - arrayList.size() > 1) {
            if (this.c2.size() >= arrayList2.size() - arrayList.size()) {
                z = true;
            }
            gs4 gs4Var2 = this.s2;
            if (z) {
                i = 2131751380;
            } else {
                i = 2131745193;
            }
            gs4Var2.a(fj6.M0(i, null), new s9f(this, z, (byte) 20));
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
        ubf ubfVar = this.v2;
        if (ubfVar != null) {
            ubfVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int v0 = yle.v0(null, yle.b5, false);
            if (this.I0 != v0) {
                E(v0);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
