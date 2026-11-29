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
public final class sy9 extends FrameLayout implements kp7 {
    public int E;
    public int F;
    public final Activity G;
    public final e H;
    public boolean I;
    public ei4 J;
    public final wh4 K;
    public String L;
    public String M;
    public my9 N;
    public final x89 O;
    public boolean P;
    public boolean Q;
    public final v5b a;
    public final fv b;
    public final ny0 c;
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

    public sy9(int i, e eVar) {
        super(eVar.getParentActivity());
        ny0 ny0Var = new ny0(this, (byte) 8);
        this.c = ny0Var;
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
        this.K = new wh4(0, 0L);
        this.H = eVar;
        this.G = eVar.getParentActivity();
        this.d = i;
        fv fvVar = new fv((byte) 29, getContext(), this);
        this.b = fvVar;
        new hw5(new r20(this, (byte) 6)).h(fvVar);
        addView(fvVar);
        eVar.getParentActivity();
        fvVar.setLayoutManager(new zs((byte) 15));
        fvVar.setAdapter(ny0Var);
        fvVar.setOnScrollListener(new ur7(this, (byte) 15));
        hd3 hd3Var = new hd3();
        hd3Var.C = false;
        hd3Var.m = false;
        fvVar.setItemAnimator(hd3Var);
        fvVar.setOnItemClickListener(new ny9(this, i, (byte) 0));
        fvVar.setOnItemLongClickListener(new y89(this, (byte) 24));
        this.O = new x89(fvVar, true);
        xl4 xl4Var = new xl4(getContext(), null);
        addView(xl4Var);
        xl4Var.setUseHeaderOffset(true);
        xl4Var.setViewType(3);
        xl4Var.setVisibility(8);
        v5b v5bVar = new v5b(getContext(), xl4Var, 1, null);
        this.a = v5bVar;
        addView(v5bVar);
        fvVar.setEmptyView(v5bVar);
        ad4.G(i).y(arrayList);
    }

    public final void a() {
        fv fvVar;
        s67 message;
        int i = this.d;
        if (!aec.h(i).p() && (fvVar = this.b) != null) {
            for (int i2 = 0; i2 < fvVar.getChildCount(); i2++) {
                try {
                    View childAt = fvVar.getChildAt(i2);
                    if ((childAt instanceof py9) && (message = ((py9) childAt).a.getMessage()) != null) {
                        if (ad4.G(i).k(message.S0())) {
                            c(false);
                        } else if (ad4.G(i).k(message.S0())) {
                            c(true);
                        } else {
                            continue;
                        }
                        return;
                    }
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.Q = z;
        setPadding(0, i, 0, i2);
        fv fvVar = this.b;
        if (z) {
            fvVar.s1(0, i, 0, i2);
        } else {
            fvVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fvVar.getLayoutParams();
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
            if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= ye7.t1(this.d).m4.r2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!aec.h(this.d).p() && !ye7.t1(this.d).N3()) {
                    int i3 = this.d;
                    if (z) {
                        d = ye7.t1(i3).m4.x3.i;
                    } else {
                        d = ye7.t1(i3).m4.y3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new bbc(hm.o()), 0, spannableString.length(), 33);
                    if (!this.H.hasStoryViewer()) {
                        d41 b0 = d41.b0(this.H);
                        if (z) {
                            i = 2131743425;
                        } else {
                            i = 2131751281;
                        }
                        String M0 = nd6.M0(i, null);
                        if (z) {
                            i2 = 2131743424;
                        } else {
                            i2 = 2131751280;
                        }
                        v31 I = b0.I(2131624205, M0, hm.G2(hm.N2(nd6.M0(i2, null), -1, 2, new z58((byte) 10, this, z), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        ny0 ny0Var = this.c;
        ny0Var.l(0, ((sy9) ny0Var.d).r);
        if (!TextUtils.isEmpty(this.L)) {
            int i = this.d;
            if (!sr3.q(i).H.isEmpty() || !sr3.q(i).I.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ad4.G(this.d).y(arrayList);
                ad4.G(this.d).P(arrayList2);
                String lowerCase = this.L.toLowerCase();
                boolean equals = lowerCase.equals(this.M);
                this.M = lowerCase;
                Utilities.g.a(this.N);
                aq3 aq3Var = Utilities.g;
                my9 my9Var = new my9(this, arrayList, lowerCase, arrayList2);
                this.N = my9Var;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                aq3Var.d(my9Var, j);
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
        ad4.G(this.d).y(this.h);
        ad4.G(this.d).P(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((s67) this.e.get(i2)).J5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((s67) this.f.get(i3)).J5(null, true);
        }
        this.M = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(nd6.M0(2131745504, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.e5) {
            if (getVisibility() == 0) {
                sr3.q(this.d).J.clear();
            }
            d(true);
        } else if (i == op7.u3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        xa9 U;
        ny0 ny0Var = this.c;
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
            l08.a(new oy9(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(ny0Var);
            int i8 = 0;
            while (true) {
                fv fvVar = this.b;
                if (i8 < fvVar.getChildCount()) {
                    View childAt = fvVar.getChildAt(i8);
                    int S = RecyclerView.S(childAt);
                    if (S >= 0 && (U = fvVar.U(childAt)) != null && !U.r()) {
                        if (childAt instanceof h75) {
                            ny0Var.t(U, S);
                        } else if (childAt instanceof py9) {
                            tha thaVar = ((py9) childAt).a;
                            thaVar.f(true);
                            int e1 = thaVar.getMessage().e1();
                            long B0 = s67.B0(thaVar.getMessage().k);
                            wh4 wh4Var = this.K;
                            wh4Var.a = B0;
                            wh4Var.b = e1;
                            thaVar.b(this.J.d(wh4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            ny0Var.f();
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
            s67 s67Var = (s67) obj;
            if (!s67Var.g4() && !s67.Q4(s67Var.k)) {
                arrayList3.add(s67Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            s67 s67Var2 = (s67) obj2;
            if (!s67Var2.g4() && !s67.Q4(s67Var2.k)) {
                arrayList4.add(s67Var2);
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
                } else if (ad4.G(this.d).S(((s67) arrayList3.get(i)).S0())) {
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
        op7.f(this.d).b(this, op7.e5);
        op7.f(this.d).b(this, op7.u3);
        if (getVisibility() == 0) {
            sr3.q(this.d).J.clear();
        }
        if (!this.P) {
            this.P = true;
            Utilities.g.c(new j89(this, (byte) 28));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        op7.f(i).n(this, op7.e5);
        op7.f(i).n(this, op7.u3);
    }

    @Override
    public final void requestLayout() {
        if (this.Q) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(ei4 ei4Var) {
        this.J = ei4Var;
    }
}
