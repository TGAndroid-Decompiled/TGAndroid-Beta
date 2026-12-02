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
public final class l1a extends FrameLayout implements as7 {
    public int E;
    public int F;
    public final Activity G;
    public final e H;
    public boolean I;
    public tj4 J;
    public final mj4 K;
    public String L;
    public String M;
    public e1a N;
    public final qb9 O;
    public boolean P;
    public boolean Q;
    public final t8b a;
    public final ru b;
    public final ly0 c;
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

    public l1a(int i, e eVar) {
        super(eVar.getParentActivity());
        ly0 ly0Var = new ly0(this, (byte) 8);
        this.c = ly0Var;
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
        this.K = new mj4(0, 0L);
        this.H = eVar;
        this.G = eVar.getParentActivity();
        this.d = i;
        ru ruVar = new ru((byte) 29, getContext(), this);
        this.b = ruVar;
        new iy5(new p20(this, (byte) 6)).h(ruVar);
        addView(ruVar);
        eVar.getParentActivity();
        ruVar.setLayoutManager(new ls((byte) 15));
        ruVar.setAdapter(ly0Var);
        ruVar.setOnScrollListener(new mu7(this, (byte) 16));
        yd3 yd3Var = new yd3();
        yd3Var.C = false;
        yd3Var.m = false;
        ruVar.setItemAnimator(yd3Var);
        ruVar.setOnItemClickListener(new g1a(this, i, (byte) 0));
        ruVar.setOnItemLongClickListener(new jk9(this, (byte) 21));
        this.O = new qb9(ruVar, true);
        ln4 ln4Var = new ln4(getContext(), null);
        addView(ln4Var);
        ln4Var.setUseHeaderOffset(true);
        ln4Var.setViewType(3);
        ln4Var.setVisibility(8);
        t8b t8bVar = new t8b(getContext(), ln4Var, 1, null);
        this.a = t8bVar;
        addView(t8bVar);
        ruVar.setEmptyView(t8bVar);
        qe4.H(i).z(arrayList);
    }

    public final void a() {
        ru ruVar;
        t87 message;
        int i = this.d;
        if (!ygc.h(i).p() && (ruVar = this.b) != null) {
            for (int i2 = 0; i2 < ruVar.getChildCount(); i2++) {
                try {
                    View childAt = ruVar.getChildAt(i2);
                    if ((childAt instanceof i1a) && (message = ((i1a) childAt).a.getMessage()) != null) {
                        if (qe4.H(i).l(message.S0())) {
                            c(false);
                        } else if (qe4.H(i).l(message.S0())) {
                            c(true);
                        } else {
                            continue;
                        }
                        return;
                    }
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.Q = z;
        setPadding(0, i, 0, i2);
        ru ruVar = this.b;
        if (z) {
            ruVar.x1(0, i, 0, i2);
        } else {
            ruVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ruVar.getLayoutParams();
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
            if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= zg7.s1(this.d).l4.s2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!ygc.h(this.d).p() && !zg7.s1(this.d).L3()) {
                    int i3 = this.d;
                    if (z) {
                        d = zg7.s1(i3).l4.y3.i;
                    } else {
                        d = zg7.s1(i3).l4.z3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new zdc(ol.o()), 0, spannableString.length(), 33);
                    if (!this.H.hasStoryViewer()) {
                        b41 b0 = b41.b0(this.H);
                        if (z) {
                            i = 2131743443;
                        } else {
                            i = 2131751305;
                        }
                        String M0 = pf6.M0(i, null);
                        if (z) {
                            i2 = 2131743442;
                        } else {
                            i2 = 2131751304;
                        }
                        t31 I = b0.I(2131624207, M0, ol.H2(ol.O2(pf6.M0(i2, null), -1, 2, new r88((byte) 10, this, z), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        ly0 ly0Var = this.c;
        ly0Var.m(0, ((l1a) ly0Var.d).r);
        if (!TextUtils.isEmpty(this.L)) {
            int i = this.d;
            if (!ms3.q(i).H.isEmpty() || !ms3.q(i).I.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                qe4.H(this.d).z(arrayList);
                qe4.H(this.d).R(arrayList2);
                String lowerCase = this.L.toLowerCase();
                boolean equals = lowerCase.equals(this.M);
                this.M = lowerCase;
                Utilities.g.a(this.N);
                uq3 uq3Var = Utilities.g;
                e1a e1aVar = new e1a(this, arrayList, lowerCase, arrayList2);
                this.N = e1aVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                uq3Var.d(e1aVar, j);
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
        qe4.H(this.d).z(this.h);
        qe4.H(this.d).R(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((t87) this.e.get(i2)).K5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((t87) this.f.get(i3)).K5(null, true);
        }
        this.M = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(pf6.M0(2131745523, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.e5) {
            if (getVisibility() == 0) {
                ms3.q(this.d).J.clear();
            }
            d(true);
        } else if (i == es7.u3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        pd9 U;
        ly0 ly0Var = this.c;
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
            b38.a(new h1a(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(ly0Var);
            int i8 = 0;
            while (true) {
                ru ruVar = this.b;
                if (i8 < ruVar.getChildCount()) {
                    View childAt = ruVar.getChildAt(i8);
                    int S = RecyclerView.S(childAt);
                    if (S >= 0 && (U = ruVar.U(childAt)) != null && !U.r()) {
                        if (childAt instanceof h95) {
                            ly0Var.t(U, S);
                        } else if (childAt instanceof i1a) {
                            oka okaVar = ((i1a) childAt).a;
                            okaVar.f(true);
                            int e1 = okaVar.getMessage().e1();
                            long B0 = t87.B0(okaVar.getMessage().k);
                            mj4 mj4Var = this.K;
                            mj4Var.a = B0;
                            mj4Var.b = e1;
                            okaVar.b(this.J.f(mj4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            ly0Var.f();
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
            t87 t87Var = (t87) obj;
            if (!t87Var.g4() && !t87.Q4(t87Var.k)) {
                arrayList3.add(t87Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            t87 t87Var2 = (t87) obj2;
            if (!t87Var2.g4() && !t87.Q4(t87Var2.k)) {
                arrayList4.add(t87Var2);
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
                } else if (qe4.H(this.d).U(((t87) arrayList3.get(i)).S0())) {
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
        es7.f(this.d).b(this, es7.e5);
        es7.f(this.d).b(this, es7.u3);
        if (getVisibility() == 0) {
            ms3.q(this.d).J.clear();
        }
        if (!this.P) {
            this.P = true;
            Utilities.g.c(new f1a(this, (byte) 0));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        es7.f(i).n(this, es7.e5);
        es7.f(i).n(this, es7.u3);
    }

    @Override
    public final void requestLayout() {
        if (this.Q) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(tj4 tj4Var) {
        this.J = tj4Var;
    }
}
