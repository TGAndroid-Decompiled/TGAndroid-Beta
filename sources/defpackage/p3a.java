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
public final class p3a extends FrameLayout implements nu7 {
    public int E;
    public int F;
    public final Activity G;
    public final e H;
    public boolean I;
    public jk4 J;
    public final ck4 K;
    public String L;
    public String M;
    public i3a N;
    public final ce9 O;
    public boolean P;
    public boolean Q;
    public final gbb a;
    public final k3a b;
    public final wy0 c;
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

    public p3a(int i, e eVar) {
        super(eVar.getParentActivity());
        wy0 wy0Var = new wy0(this, (byte) 8);
        this.c = wy0Var;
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
        this.K = new ck4(0, 0L);
        this.H = eVar;
        this.G = eVar.getParentActivity();
        this.d = i;
        k3a k3aVar = new k3a((byte) 0, getContext(), this);
        this.b = k3aVar;
        new a06(new z20(this, (byte) 6)).h(k3aVar);
        addView(k3aVar);
        eVar.getParentActivity();
        k3aVar.setLayoutManager(new xs((byte) 15));
        k3aVar.setAdapter(wy0Var);
        k3aVar.setOnScrollListener(new ao7(this, (byte) 18));
        he3 he3Var = new he3();
        he3Var.C = false;
        he3Var.m = false;
        k3aVar.setItemAnimator(he3Var);
        k3aVar.setOnItemClickListener(new j3a(this, i, (byte) 0));
        k3aVar.setOnItemLongClickListener(new hj9(this, (byte) 22));
        this.O = new ce9(k3aVar, true);
        ao4 ao4Var = new ao4(getContext(), null);
        addView(ao4Var);
        ao4Var.setUseHeaderOffset(true);
        ao4Var.setViewType(3);
        ao4Var.setVisibility(8);
        gbb gbbVar = new gbb(getContext(), ao4Var, 1, null);
        this.a = gbbVar;
        addView(gbbVar);
        k3aVar.setEmptyView(gbbVar);
        gf4.H(i).z(arrayList);
    }

    public final void a() {
        k3a k3aVar;
        ca7 message;
        int i = this.d;
        if (!djc.h(i).p() && (k3aVar = this.b) != null) {
            for (int i2 = 0; i2 < k3aVar.getChildCount(); i2++) {
                try {
                    View childAt = k3aVar.getChildAt(i2);
                    if ((childAt instanceof m3a) && (message = ((m3a) childAt).a.getMessage()) != null) {
                        if (gf4.H(i).l(message.T0())) {
                            c(false);
                        } else if (gf4.H(i).l(message.T0())) {
                            c(true);
                        } else {
                            continue;
                        }
                        return;
                    }
                } catch (Exception e) {
                    lf4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.Q = z;
        setPadding(0, i, 0, i2);
        k3a k3aVar = this.b;
        if (z) {
            k3aVar.x1(0, i, 0, i2);
        } else {
            k3aVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) k3aVar.getLayoutParams();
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
            if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= li7.s1(this.d).n4.t2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!djc.h(this.d).p() && !li7.s1(this.d).N3()) {
                    int i3 = this.d;
                    if (z) {
                        d = li7.s1(i3).n4.z3.i;
                    } else {
                        d = li7.s1(i3).n4.A3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new dgc(am.o()), 0, spannableString.length(), 33);
                    if (!this.H.hasStoryViewer()) {
                        m41 b0 = m41.b0(this.H);
                        if (z) {
                            i = 2131743376;
                        } else {
                            i = 2131751307;
                        }
                        String M0 = jh6.M0(i, null);
                        if (z) {
                            i2 = 2131743375;
                        } else {
                            i2 = 2131751306;
                        }
                        e41 I = b0.I(2131624208, M0, am.J2(am.Q2(jh6.M0(i2, null), -1, 2, new cb8((byte) 10, this, z), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        wy0 wy0Var = this.c;
        wy0Var.m(0, ((p3a) wy0Var.d).r);
        if (!TextUtils.isEmpty(this.L)) {
            int i = this.d;
            if (!us3.q(i).H.isEmpty() || !us3.q(i).I.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                gf4.H(this.d).z(arrayList);
                gf4.H(this.d).R(arrayList2);
                String lowerCase = this.L.toLowerCase();
                boolean equals = lowerCase.equals(this.M);
                this.M = lowerCase;
                Utilities.g.a(this.N);
                cr3 cr3Var = Utilities.g;
                i3a i3aVar = new i3a(this, arrayList, lowerCase, arrayList2);
                this.N = i3aVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                cr3Var.c(i3aVar, j);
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
        gf4.H(this.d).z(this.h);
        gf4.H(this.d).R(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((ca7) this.e.get(i2)).M5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((ca7) this.f.get(i3)).M5(null, true);
        }
        this.M = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(jh6.M0(2131745464, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.g5) {
            if (getVisibility() == 0) {
                us3.q(this.d).J.clear();
            }
            d(true);
        } else if (i == ru7.w3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        zf9 U;
        wy0 wy0Var = this.c;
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
            m58.a(new l3a(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(wy0Var);
            int i8 = 0;
            while (true) {
                k3a k3aVar = this.b;
                if (i8 < k3aVar.getChildCount()) {
                    View childAt = k3aVar.getChildAt(i8);
                    int S = RecyclerView.S(childAt);
                    if (S >= 0 && (U = k3aVar.U(childAt)) != null && !U.r()) {
                        if (childAt instanceof ab5) {
                            wy0Var.t(U, S);
                        } else if (childAt instanceof m3a) {
                            wma wmaVar = ((m3a) childAt).a;
                            wmaVar.f(true);
                            int f1 = wmaVar.getMessage().f1();
                            long B0 = ca7.B0(wmaVar.getMessage().k);
                            ck4 ck4Var = this.K;
                            ck4Var.a = B0;
                            ck4Var.b = f1;
                            wmaVar.b(this.J.e(ck4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            wy0Var.f();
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
            ca7 ca7Var = (ca7) obj;
            if (!ca7Var.h4() && !ca7.R4(ca7Var.k)) {
                arrayList3.add(ca7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            ca7 ca7Var2 = (ca7) obj2;
            if (!ca7Var2.h4() && !ca7.R4(ca7Var2.k)) {
                arrayList4.add(ca7Var2);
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
                } else if (gf4.H(this.d).U(((ca7) arrayList3.get(i)).T0())) {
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
        ru7.f(this.d).b(this, ru7.g5);
        ru7.f(this.d).b(this, ru7.w3);
        if (getVisibility() == 0) {
            us3.q(this.d).J.clear();
        }
        if (!this.P) {
            this.P = true;
            Utilities.g.b(new mw9(this, (byte) 9));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        ru7.f(i).n(this, ru7.g5);
        ru7.f(i).n(this, ru7.w3);
    }

    @Override
    public final void requestLayout() {
        if (this.Q) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(jk4 jk4Var) {
        this.J = jk4Var;
    }
}
