package defpackage;

import android.app.Activity;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
public final class rz9 extends FrameLayout implements hq7 {
    public int E;
    public int F;
    public final Activity G;
    public final e H;
    public boolean I;
    public bi4 J;
    public final th4 K;
    public String L;
    public String M;
    public lz9 N;
    public final w99 O;
    public boolean P;
    public boolean Q;
    public final u6b a;
    public final fu b;
    public final ox0 c;
    public final int d;
    public final ArrayList e;
    public final ArrayList f;
    public final ArrayList h;
    public final ArrayList n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public rz9(int i, e eVar) {
        super(eVar.getParentActivity());
        ox0 ox0Var = new ox0(this, (byte) 8);
        this.c = ox0Var;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.K = new th4(0, 0L);
        this.H = eVar;
        this.G = eVar.getParentActivity();
        this.d = i;
        fu fuVar = new fu((byte) 29, getContext(), this);
        this.b = fuVar;
        new pw5(new r10(this, (byte) 6)).h(fuVar);
        addView(fuVar);
        eVar.getParentActivity();
        fuVar.setLayoutManager(new zr((byte) 15));
        fuVar.setAdapter(ox0Var);
        fuVar.setOnScrollListener(new jc8(this, (byte) 15));
        lc3 lc3Var = new lc3();
        lc3Var.C = false;
        lc3Var.m = false;
        fuVar.setItemAnimator(lc3Var);
        fuVar.setOnItemClickListener(new mz9(this, i, (byte) 0));
        fuVar.setOnItemLongClickListener(new pi9(this, (byte) 21));
        this.O = new w99(fuVar, true);
        ul4 ul4Var = new ul4(getContext(), null);
        addView(ul4Var);
        ul4Var.setUseHeaderOffset(true);
        ul4Var.setViewType(3);
        ul4Var.setVisibility(8);
        u6b u6bVar = new u6b(getContext(), ul4Var, 1, null);
        this.a = u6bVar;
        addView(u6bVar);
        fuVar.setEmptyView(u6bVar);
        zc4.H(i).z(arrayList);
    }

    public final void a() {
        fu fuVar;
        a77 message;
        int i = this.d;
        if (!wec.h(i).p() && (fuVar = this.b) != null) {
            for (int i2 = 0; i2 < fuVar.getChildCount(); i2++) {
                try {
                    View childAt = fuVar.getChildAt(i2);
                    if ((childAt instanceof oz9) && (message = ((oz9) childAt).a.getMessage()) != null) {
                        if (zc4.H(i).l(message.S0())) {
                            c(false);
                        } else if (zc4.H(i).l(message.S0())) {
                            c(true);
                        } else {
                            continue;
                        }
                        return;
                    }
                } catch (Exception e) {
                    ed4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.Q = z;
        setPadding(0, i, 0, i2);
        fu fuVar = this.b;
        if (z) {
            fuVar.t1(0, i, 0, i2);
        } else {
            fuVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fuVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.Q = false;
    }

    public final void c(boolean z) {
        double d;
        int i;
        int i2;
        if (this.H != null && this.b.H) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= ef7.s1(this.d).l4.s2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!wec.h(this.d).p() && !ef7.s1(this.d).M3()) {
                    int i3 = this.d;
                    if (z) {
                        d = ef7.s1(i3).l4.y3.i;
                    } else {
                        d = ef7.s1(i3).l4.z3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new xbc(hl.o()), 0, spannableString.length(), 33);
                    if (!this.H.hasStoryViewer()) {
                        e31 b0 = e31.b0(this.H);
                        if (z) {
                            i = 2131743449;
                        } else {
                            i = 2131751305;
                        }
                        String M0 = xd6.M0(i, null);
                        if (z) {
                            i2 = 2131743448;
                        } else {
                            i2 = 2131751304;
                        }
                        w21 I = b0.I(2131624207, M0, hl.H2(hl.O2(xd6.M0(i2, null), -1, 2, new x68((byte) 10, this, z), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        ox0 ox0Var = this.c;
        ox0Var.l(0, ((rz9) ox0Var.d).r);
        if (!TextUtils.isEmpty(this.L)) {
            int i = this.d;
            if (!yq3.q(i).H.isEmpty() || !yq3.q(i).I.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                zc4.H(this.d).z(arrayList);
                zc4.H(this.d).Q(arrayList2);
                String lowerCase = this.L.toLowerCase();
                boolean equals = lowerCase.equals(this.M);
                this.M = lowerCase;
                Utilities.g.a(this.N);
                gp3 gp3Var = Utilities.g;
                lz9 lz9Var = new lz9(this, arrayList, lowerCase, arrayList2);
                this.N = lz9Var;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                gp3Var.d(lz9Var, j);
                this.n.clear();
                this.h.clear();
                if (!equals) {
                    this.a.e(true, true);
                    e(this.h, this.n, z);
                    return;
                }
                return;
            }
        }
        if (this.r == 0) {
            this.O.b(0);
        }
        if (this.P) {
            this.h.clear();
            this.n.clear();
        }
        zc4.H(this.d).z(this.h);
        zc4.H(this.d).Q(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((a77) this.e.get(i2)).J5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((a77) this.f.get(i3)).J5(null, true);
        }
        this.M = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(xd6.M0(2131745528, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.e5) {
            if (getVisibility() == 0) {
                yq3.q(this.d).J.clear();
            }
            d(true);
        } else if (i == lq7.u3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        ub9 U;
        ox0 ox0Var = this.c;
        if (z) {
            int i = this.s;
            int i2 = this.w;
            int i3 = this.x;
            int i4 = this.y;
            int i5 = this.E;
            int i6 = this.F;
            int i7 = this.r;
            ArrayList arrayList3 = new ArrayList(this.e);
            ArrayList arrayList4 = new ArrayList(this.f);
            f(arrayList, arrayList2);
            g18.a(new nz9(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(ox0Var);
            int i8 = 0;
            while (true) {
                fu fuVar = this.b;
                if (i8 < fuVar.getChildCount()) {
                    View childAt = fuVar.getChildAt(i8);
                    int S = RecyclerView.S(childAt);
                    if (S >= 0 && (U = fuVar.U(childAt)) != null && !U.r()) {
                        if (childAt instanceof p75) {
                            ox0Var.t(U, S);
                        } else if (childAt instanceof oz9) {
                            sia siaVar = ((oz9) childAt).a;
                            siaVar.f(true);
                            int e1 = siaVar.getMessage().e1();
                            long B0 = a77.B0(siaVar.getMessage().k);
                            th4 th4Var = this.K;
                            th4Var.a = B0;
                            th4Var.b = e1;
                            siaVar.b(this.J.d(th4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            ox0Var.f();
        }
    }

    public final void f(ArrayList arrayList, ArrayList arrayList2) {
        ArrayList arrayList3 = this.e;
        arrayList3.clear();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            a77 a77Var = (a77) obj;
            if (!a77Var.g4() && !a77.Q4(a77Var.k)) {
                arrayList3.add(a77Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            a77 a77Var2 = (a77) obj2;
            if (!a77Var2.g4() && !a77.Q4(a77Var2.k)) {
                arrayList4.add(a77Var2);
            }
        }
        this.r = 0;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.E = -1;
        this.F = -1;
        this.I = false;
        if (!arrayList3.isEmpty()) {
            int i4 = this.r;
            int i5 = i4 + 1;
            this.r = i5;
            this.s = i4;
            this.w = i5;
            int size3 = arrayList3.size() + i5;
            this.r = size3;
            this.x = size3;
            while (true) {
                if (i >= arrayList3.size()) {
                    break;
                } else if (zc4.H(this.d).T(((a77) arrayList3.get(i)).S0())) {
                    this.I = true;
                    break;
                } else {
                    i++;
                }
            }
        }
        if (!arrayList4.isEmpty()) {
            int i6 = this.r;
            int i7 = i6 + 1;
            this.r = i7;
            this.y = i6;
            this.E = i7;
            int size4 = arrayList4.size() + i7;
            this.r = size4;
            this.F = size4;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.d).b(this, lq7.e5);
        lq7.f(this.d).b(this, lq7.u3);
        if (getVisibility() == 0) {
            yq3.q(this.d).J.clear();
        }
        if (!this.P) {
            this.P = true;
            Utilities.g.c(new j99(this, (byte) 27));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        lq7.f(i).n(this, lq7.e5);
        lq7.f(i).n(this, lq7.u3);
    }

    @Override
    public final void requestLayout() {
        if (this.Q) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(bi4 bi4Var) {
        this.J = bi4Var;
    }
}
