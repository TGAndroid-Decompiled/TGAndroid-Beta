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
public final class gea extends FrameLayout implements f38 {
    public int H;
    public int I;
    public final Activity J;
    public final e K;
    public boolean L;
    public wp4 M;
    public final op4 N;
    public String O;
    public String P;
    public yda Q;
    public final zn9 R;
    public boolean S;
    public boolean T;
    public final omb a;
    public final bea b;
    public final j01 c;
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

    public gea(int i, e eVar) {
        super(eVar.getParentActivity());
        j01 j01Var = new j01(this, (byte) 8);
        this.c = j01Var;
        ArrayList arrayList = new ArrayList();
        this.e = arrayList;
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.n = new ArrayList();
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.N = new op4(0, 0L);
        this.K = eVar;
        this.J = eVar.getParentActivity();
        this.d = i;
        bea beaVar = new bea((byte) 0, getContext(), this);
        this.b = beaVar;
        new m76(new k40(this, (byte) 6)).h(beaVar);
        addView(beaVar);
        eVar.getParentActivity();
        beaVar.setLayoutManager(new au((byte) 15));
        beaVar.setAdapter(j01Var);
        beaVar.setOnScrollListener(new lk7(this, (byte) 19));
        th3 th3Var = new th3();
        th3Var.C = false;
        th3Var.m = false;
        beaVar.setItemAnimator(th3Var);
        beaVar.setOnItemClickListener(new aea(this, i, (byte) 0));
        beaVar.setOnItemLongClickListener(new jk9(this, (byte) 26));
        this.R = new zn9(beaVar, true);
        pt4 pt4Var = new pt4(getContext(), null);
        addView(pt4Var);
        pt4Var.setUseHeaderOffset(true);
        pt4Var.setViewType(3);
        pt4Var.setVisibility(8);
        omb ombVar = new omb(getContext(), pt4Var, 1, null);
        this.a = ombVar;
        addView(ombVar);
        beaVar.setEmptyView(ombVar);
        ok4.I(i).A(arrayList);
    }

    public final void a() {
        bea beaVar;
        fi7 message;
        boolean z;
        boolean z2;
        int i = this.d;
        if (!hwc.h(i).p() && (beaVar = this.b) != null) {
            for (int i2 = 0; i2 < beaVar.getChildCount(); i2++) {
                try {
                    View childAt = beaVar.getChildAt(i2);
                    if ((childAt instanceof dea) && (message = ((dea) childAt).a.getMessage()) != null) {
                        int l = ok4.I(i).l(message.W0());
                        if (l != 0) {
                            if (l == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c(false, z2);
                        } else {
                            int n = ok4.I(i).n(message.W0());
                            if (n != 0) {
                                if (n == 2) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c(true, z);
                            } else {
                                continue;
                            }
                        }
                        return;
                    }
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.T = z;
        setPadding(0, i, 0, i2);
        bea beaVar = this.b;
        if (z) {
            beaVar.y1(0, i, 0, i2);
        } else {
            beaVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) beaVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.T = false;
    }

    public final void c(boolean z, boolean z2) {
        double d;
        int i;
        int i2;
        if (this.K != null && this.b.K) {
            long currentTimeMillis = System.currentTimeMillis();
            if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= pq7.v1(this.d).r4.y2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!hwc.h(this.d).p() && !pq7.v1(this.d).R3()) {
                    int i3 = this.d;
                    if (z) {
                        d = pq7.v1(i3).r4.E3.i;
                    } else {
                        d = pq7.v1(i3).r4.F3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new etc(cn.o()), 0, spannableString.length(), 33);
                    if (!this.K.hasStoryViewer()) {
                        d61 b0 = d61.b0(this.K);
                        if (z) {
                            i = 2131743248;
                        } else {
                            i = 2131751271;
                        }
                        String M0 = xo6.M0(i, null);
                        if (z) {
                            i2 = 2131743247;
                        } else {
                            i2 = 2131751270;
                        }
                        w51 I = b0.I(2131624222, M0, cn.K2(cn.R2(xo6.M0(i2, null), -1, 2, new zda(this, (byte) 1), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        j01 j01Var = this.c;
        j01Var.m(0, ((gea) j01Var.d).r);
        if (!TextUtils.isEmpty(this.O)) {
            int i = this.d;
            if (!ix3.q(i).K.isEmpty() || !ix3.q(i).L.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ok4.I(this.d).A(arrayList);
                ok4.I(this.d).S(arrayList2);
                String lowerCase = this.O.toLowerCase();
                boolean equals = lowerCase.equals(this.P);
                this.P = lowerCase;
                Utilities.g.a(this.Q);
                pv3 pv3Var = Utilities.g;
                yda ydaVar = new yda(this, arrayList, lowerCase, arrayList2);
                this.Q = ydaVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                pv3Var.c(ydaVar, j);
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
            this.R.b(0);
        }
        if (this.S) {
            this.h.clear();
            this.n.clear();
        }
        ok4.I(this.d).A(this.h);
        ok4.I(this.d).S(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((fi7) this.e.get(i2)).Y5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((fi7) this.f.get(i3)).Y5(null, true);
        }
        this.P = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(xo6.M0(2131745367, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.k5) {
            if (getVisibility() == 0) {
                ix3.q(this.d).M.clear();
            }
            d(true);
        } else if (i == j38.z3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        vp9 W;
        j01 j01Var = this.c;
        if (z) {
            int i = this.s;
            int i2 = this.w;
            int i3 = this.x;
            int i4 = this.y;
            int i5 = this.H;
            int i6 = this.I;
            int i7 = this.r;
            ArrayList arrayList3 = new ArrayList(this.e);
            ArrayList arrayList4 = new ArrayList(this.f);
            f(arrayList, arrayList2);
            v28.a(new cea(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(j01Var);
            int i8 = 0;
            while (true) {
                bea beaVar = this.b;
                if (i8 < beaVar.getChildCount()) {
                    View childAt = beaVar.getChildAt(i8);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && (W = beaVar.W(childAt)) != null && !W.r()) {
                        if (childAt instanceof vh5) {
                            j01Var.t(W, U);
                        } else if (childAt instanceof dea) {
                            aya ayaVar = ((dea) childAt).a;
                            ayaVar.f(true);
                            int i1 = ayaVar.getMessage().i1();
                            long E0 = fi7.E0(ayaVar.getMessage().k);
                            op4 op4Var = this.N;
                            op4Var.a = E0;
                            op4Var.b = i1;
                            ayaVar.b(this.M.b(op4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            j01Var.f();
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
            fi7 fi7Var = (fi7) obj;
            if (!fi7Var.s4() && !fi7.d5(fi7Var.k)) {
                arrayList3.add(fi7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            fi7 fi7Var2 = (fi7) obj2;
            if (!fi7Var2.s4() && !fi7.d5(fi7Var2.k)) {
                arrayList4.add(fi7Var2);
            }
        }
        this.r = 0;
        this.s = -1;
        this.w = -1;
        this.x = -1;
        this.y = -1;
        this.H = -1;
        this.I = -1;
        this.L = false;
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
                } else if (ok4.I(this.d).V(((fi7) arrayList3.get(i)).W0())) {
                    this.L = true;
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
            this.H = i7;
            int size4 = arrayList4.size() + i7;
            this.r = size4;
            this.I = size4;
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.d).b(this, j38.k5);
        j38.f(this.d).b(this, j38.z3);
        if (getVisibility() == 0) {
            ix3.q(this.d).M.clear();
        }
        if (!this.S) {
            this.S = true;
            Utilities.g.b(new zda(this, (byte) 0));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        j38.f(i).n(this, j38.k5);
        j38.f(i).n(this, j38.z3);
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(wp4 wp4Var) {
        this.M = wp4Var;
    }
}
