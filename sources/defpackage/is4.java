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
public final class is4 extends d01 {
    public static final int z2 = 0;
    public String R1;
    public int S1;
    public t6d T1;
    public w6d U1;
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
    public es4 f2;
    public View g2;
    public hs4 h2;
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
    public fs4 s2;
    public int t2;
    public boolean u2;
    public d8f v2;
    public int w2;
    public long x2;
    public long y2;

    public is4(e eVar, int i, ArrayList arrayList) {
        super(eVar, false);
        ni7 ni7Var;
        tub O0;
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
                if (((ni7) arrayList3.get(i2)).a == i) {
                    ni7Var = (ni7) arrayList3.get(i2);
                    break;
                }
            }
        }
        ni7Var = null;
        if (ni7Var != null) {
            this.W1 = ni7Var.b;
            this.X1 = ni7Var.c;
            this.Y1 = ni7Var.n;
            for (int i3 = 0; i3 < this.c2.size(); i3++) {
                cic C1 = eVar.getMessagesController().C1(((Long) this.c2.get(i3)).longValue());
                if ((C1 instanceof ric) || (C1 instanceof pic)) {
                    this.a2.add(C1);
                }
            }
            for (int i4 = 0; i4 < ni7Var.h.size(); i4++) {
                Long l = (Long) ni7Var.h.get(i4);
                long longValue = l.longValue();
                if (!this.c2.contains(l)) {
                    cic C12 = eVar.getMessagesController().C1(longValue);
                    if (((C12 instanceof ric) || (C12 instanceof pic)) && ((O0 = eVar.getMessagesController().O0(Long.valueOf(-longValue))) == null || !pe2.r0(O0))) {
                        this.a2.add(C12);
                    }
                }
            }
        }
        W0();
    }

    public static void X0(e eVar, int i, d8f d8fVar) {
        ni7 ni7Var;
        ArrayList arrayList = eVar.getMessagesController().L0;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (((ni7) arrayList.get(i2)).a == i) {
                    ni7Var = (ni7) arrayList.get(i2);
                    break;
                }
            }
        }
        ni7Var = null;
        ll7 ll7Var = new ll7(i, eVar, d8fVar, (byte) 28);
        if (ni7Var != null && ni7Var.e()) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(eVar.getContext());
            String M0 = ki6.M0(2131750713, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131750711, null);
            alertDialog$Builder.g(ki6.M0(2131752532, null), new s72(d8fVar, (byte) 1));
            alertDialog$Builder.j(ki6.M0(2131751521, null), new tu3(ll7Var, (byte) 26));
            eVar.showDialog(zeVar);
            TextView textView = (TextView) zeVar.d(-1);
            if (textView != null) {
                cke.X(textView, aje.k7, null);
                return;
            }
            return;
        }
        ll7Var.run();
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        return new vc(this, (byte) 8);
    }

    @Override
    public final CharSequence F0() {
        if (this.V1) {
            return ki6.M0(2131750551, null);
        }
        if (this.T1 instanceof u6d) {
            return ki6.M0(2131750554, null);
        }
        ArrayList arrayList = this.a2;
        if (arrayList != null && !arrayList.isEmpty()) {
            return ki6.M0(2131750553, null);
        }
        return ki6.M0(2131750552, null);
    }

    @Override
    public final void L0(zua zuaVar) {
        float f;
        kf9 kf9Var = this.m1;
        kf9Var.setOverScrollMode(2);
        int M = nm.M(6.0f);
        int M2 = nm.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        } else {
            f = 0.0f;
        }
        kf9Var.setPadding(M, 0, M2, nm.M(f));
        kf9Var.setOnItemClickListener(new dl4(this, (byte) 3));
    }

    public final void U0(boolean z) {
        String str;
        String G = ki6.G(this.c2.size(), "FilterInviteHeaderChats", new Object[0]);
        if (z && this.s2 != null) {
            str = ", " + ((Object) this.s2.b.getText());
        } else {
            str = "";
        }
        nm.k2(G.concat(str));
    }

    public final void V0(fs4 fs4Var, boolean z) {
        int i;
        ArrayList arrayList = this.a2;
        ArrayList arrayList2 = this.c2;
        arrayList2.clear();
        arrayList2.addAll(this.b2);
        int i2 = 0;
        if (!z) {
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                long n = fj3.n((cic) arrayList.get(i3));
                if (!arrayList2.contains(Long.valueOf(n))) {
                    arrayList2.add(Long.valueOf(n));
                }
            }
        }
        Y0(true);
        if (z) {
            i = 2131745226;
        } else {
            i = 2131751380;
        }
        fs4Var.a(ki6.M0(i, null), new eg7(this, fs4Var, z, (byte) 21));
        U0(true);
        while (true) {
            kf9 kf9Var = this.m1;
            if (i2 < kf9Var.getChildCount()) {
                View childAt = kf9Var.getChildAt(i2);
                if (childAt instanceof qj5) {
                    Object tag = childAt.getTag();
                    if (tag instanceof Long) {
                        ((qj5) childAt).c(arrayList2.contains((Long) tag), true);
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
                cic cicVar = (cic) arrayList2.get(i);
                if (cicVar != null) {
                    if (cicVar instanceof tic) {
                        j = cicVar.user_id;
                        z = false;
                    } else {
                        boolean z3 = cicVar instanceof ric;
                        e eVar = this.q1;
                        if (z3) {
                            j = -cicVar.chat_id;
                            r0 = pe2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
                        } else if (cicVar instanceof pic) {
                            j = -cicVar.channel_id;
                            r0 = pe2.r0(eVar.getMessagesController().O0(Long.valueOf(-j)));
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
        h63 h63Var = h63.h;
        frameLayout.e = new sn(350L, h63Var);
        float f = 0.0f;
        frameLayout.n = 0.0f;
        frameLayout.w = 1.0f;
        frameLayout.H = 1.0f;
        frameLayout.I = true;
        frameLayout.M = aje.I.o();
        View view = new View(context);
        frameLayout.f = view;
        int i8 = aje.xi;
        view.setBackground(sie.d(0, sie.b(aje.v0(null, i8, false)), 8.0f));
        frameLayout.addView(view, nqh.c(-1.0f, -1));
        ShapeDrawable Z = aje.Z(nm.M(8.0f), aje.v0(null, i8, false));
        frameLayout.h = Z;
        frameLayout.setBackground(Z);
        Paint paint = new Paint(1);
        frameLayout.a = paint;
        int i9 = aje.Bi;
        paint.setColor(aje.v0(null, i9, false));
        uo uoVar = new uo(true, true, false);
        frameLayout.b = uoVar;
        uoVar.n(0.3f, 250L, h63Var);
        uoVar.setCallback(frameLayout);
        uoVar.w(nm.M(14.0f));
        uoVar.x(nm.o());
        uoVar.u(aje.v0(null, i9, false));
        uoVar.t("", true, true);
        uoVar.b = 1;
        uo uoVar2 = new uo(false, false, true);
        frameLayout.c = uoVar2;
        uoVar2.n(0.3f, 250L, h63Var);
        uoVar2.setCallback(frameLayout);
        uoVar2.w(nm.M(12.0f));
        uoVar2.x(nm.o());
        uoVar2.u(aje.v0(null, i8, false));
        uoVar2.t("", true, true);
        uoVar2.b = 1;
        frameLayout.setWillNotDraw(false);
        this.f2 = frameLayout;
        frameLayout.setOnClickListener(new th3(this, (byte) 21));
        this.b.addView(this.f2, nqh.d(-1, 48.0f, 87, 16.0f, 10.0f, 16.0f, 10.0f));
        View view2 = new View(getContext());
        this.g2 = view2;
        cke.h(aje.U6, null, view2);
        this.b.addView(this.g2, nqh.d(-1, 1.0f / nm.p, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        int M = nm.M(6.0f);
        int M2 = nm.M(6.0f);
        if (this.f2 != null) {
            f = 68.0f;
        }
        this.m1.setPadding(M, 0, M2, nm.M(f));
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.e2 = frameLayout2;
        this.b.addView(frameLayout2, nqh.d(-1, 100.0f, 87, 6.0f, 0.0f, 6.0f, 68.0f));
        E(aje.v0(null, aje.b5, false));
        Y0(false);
        this.n1.setTitle(F0());
    }

    public final void Y0(boolean z) {
        String M0;
        float f;
        int i;
        t6d t6dVar = this.T1;
        ArrayList arrayList = this.c2;
        int size = arrayList.size();
        es4 es4Var = this.f2;
        if (es4Var != null) {
            if (this.V1) {
                if (size > 0) {
                    i = 2131750587;
                } else {
                    i = 2131750588;
                }
                es4Var.b(ki6.M0(i, null), z);
            } else {
                ArrayList arrayList2 = this.a2;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    int i2 = 0;
                    if (t6dVar instanceof u6d) {
                        this.f2.b(ki6.V(null, null, 2131750593, xa7.P5(nz3.m(this.W1, this.f2.b.a.getFontMetricsInt(), false, null, 0), this.X1, this.f2.b.a.getFontMetricsInt(), false)), z);
                        es4 es4Var2 = this.f2;
                        if (this.Y1) {
                            i2 = 26;
                        }
                        es4Var2.b.p = i2;
                    } else {
                        es4 es4Var3 = this.f2;
                        if (size > 0) {
                            M0 = ki6.G(size, "FolderLinkButtonJoinPlural", new Object[0]);
                        } else {
                            M0 = ki6.M0(2131750589, null);
                        }
                        es4Var3.b(M0, z);
                    }
                } else {
                    this.f2.b(ki6.M0(2131747396, null), z);
                }
            }
            es4 es4Var4 = this.f2;
            uo uoVar = es4Var4.c;
            if (z) {
                uoVar.a();
                int i3 = es4Var4.y;
                if (size != i3 && size > 0 && i3 > 0) {
                    ValueAnimator valueAnimator = es4Var4.x;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        es4Var4.x = null;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    es4Var4.x = ofFloat;
                    ofFloat.addUpdateListener(new cs4(es4Var4, (byte) 1));
                    es4Var4.x.addListener(new ti4(es4Var4, (byte) 2));
                    h50.p(2.0f, es4Var4.x);
                    es4Var4.x.setDuration(200L);
                    es4Var4.x.start();
                }
            }
            es4Var4.y = size;
            if (size != 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            es4Var4.d = f;
            uoVar.t(String.valueOf(size), z, true);
            es4Var4.invalidate();
            if (t6dVar instanceof u6d) {
                this.f2.setEnabled(!arrayList.isEmpty());
            }
        }
        hs4 hs4Var = this.h2;
        if (hs4Var != null) {
            hs4Var.a();
        }
    }

    public final void Z0() {
        int i;
        ArrayList arrayList = this.b2;
        ArrayList arrayList2 = this.a2;
        fs4 fs4Var = this.s2;
        if (fs4Var == null) {
            return;
        }
        boolean z = false;
        if (this.V1) {
            fs4Var.b(ki6.G(arrayList2.size(), "FolderLinkHeaderChatsQuit", new Object[0]), false);
        } else {
            fs4Var.b(ki6.G(arrayList2.size(), "FolderLinkHeaderChatsJoin", new Object[0]), false);
        }
        if (arrayList2 != null && arrayList2.size() - arrayList.size() > 1) {
            if (this.c2.size() >= arrayList2.size() - arrayList.size()) {
                z = true;
            }
            fs4 fs4Var2 = this.s2;
            if (z) {
                i = 2131751380;
            } else {
                i = 2131745226;
            }
            fs4Var2.a(ki6.M0(i, null), new a6f(this, z, (byte) 20));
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
        d8f d8fVar = this.v2;
        if (d8fVar != null) {
            d8fVar.a(Boolean.valueOf(this.u2));
            this.v2 = null;
        }
    }

    @Override
    public final void m0() {
        super.m0();
        try {
            int v0 = aje.v0(null, aje.b5, false);
            if (this.I0 != v0) {
                E(v0);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
