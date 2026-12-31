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
public final class b0a extends FrameLayout implements ss7 {
    public int H;
    public int I;
    public final Activity J;
    public final e K;
    public boolean L;
    public gj4 M;
    public final bj4 N;
    public String O;
    public String P;
    public uz9 Q;
    public final wa9 R;
    public boolean S;
    public boolean T;
    public final r5b a;
    public final u98 b;
    public final xc c;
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

    public b0a(int i, e eVar) {
        super(eVar.getParentActivity());
        xc xcVar = new xc(this, (byte) 18);
        this.c = xcVar;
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
        this.N = new bj4(0, 0L);
        this.K = eVar;
        this.J = eVar.getParentActivity();
        this.d = i;
        u98 u98Var = new u98((byte) 3, getContext(), this);
        this.b = u98Var;
        new cy5(new o30(this, (byte) 6)).h(u98Var);
        addView(u98Var);
        eVar.getParentActivity();
        u98Var.setLayoutManager(new nt((byte) 15));
        u98Var.setAdapter(xcVar);
        u98Var.setOnScrollListener(new q87(this, (byte) 21));
        ad3 ad3Var = new ad3();
        ad3Var.C = false;
        ad3Var.m = false;
        u98Var.setItemAnimator(ad3Var);
        u98Var.setOnItemClickListener(new wz9(this, i, (byte) 0));
        u98Var.setOnItemLongClickListener(new uv9(this, (byte) 1));
        this.R = new wa9(u98Var, true);
        zm4 zm4Var = new zm4(getContext(), null);
        addView(zm4Var);
        zm4Var.setUseHeaderOffset(true);
        zm4Var.setViewType(3);
        zm4Var.setVisibility(8);
        r5b r5bVar = new r5b(getContext(), zm4Var, 1, null);
        this.a = r5bVar;
        addView(r5bVar);
        u98Var.setEmptyView(r5bVar);
        le4.I(i).A(arrayList);
    }

    public final void a() {
        u98 u98Var;
        z77 message;
        boolean z;
        boolean z2;
        int i = this.d;
        if (!zhf.h(i).p() && (u98Var = this.b) != null) {
            for (int i2 = 0; i2 < u98Var.getChildCount(); i2++) {
                try {
                    View childAt = u98Var.getChildAt(i2);
                    if ((childAt instanceof yz9) && (message = ((yz9) childAt).a.getMessage()) != null) {
                        int l = le4.I(i).l(message.W0());
                        if (l != 0) {
                            if (l == 2) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c(false, z2);
                        } else {
                            int n = le4.I(i).n(message.W0());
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
                    qe4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.T = z;
        setPadding(0, i, 0, i2);
        u98 u98Var = this.b;
        if (z) {
            u98Var.y1(0, i, 0, i2);
        } else {
            u98Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) u98Var.getLayoutParams();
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
            if (z2 || currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= gg7.w1(this.d).r4.B2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!zhf.h(this.d).p() && !gg7.w1(this.d).R3()) {
                    int i3 = this.d;
                    if (z) {
                        d = gg7.w1(i3).r4.H3.i;
                    } else {
                        d = gg7.w1(i3).r4.I3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new xef(pm.o()), 0, spannableString.length(), 33);
                    if (!this.K.hasStoryViewer()) {
                        j41 b0 = j41.b0(this.K);
                        if (z) {
                            i = 2131743215;
                        } else {
                            i = 2131751271;
                        }
                        String M0 = rf6.M0(i, null);
                        if (z) {
                            i2 = 2131743214;
                        } else {
                            i2 = 2131751270;
                        }
                        c41 I = b0.I(2131624222, M0, pm.L2(pm.S2(rf6.M0(i2, null), -1, 2, new vz9(this, (byte) 1), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        xc xcVar = this.c;
        xcVar.m(0, ((b0a) xcVar.d).r);
        if (!TextUtils.isEmpty(this.O)) {
            int i = this.d;
            if (!ls3.q(i).K.isEmpty() || !ls3.q(i).L.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                le4.I(this.d).A(arrayList);
                le4.I(this.d).S(arrayList2);
                String lowerCase = this.O.toLowerCase();
                boolean equals = lowerCase.equals(this.P);
                this.P = lowerCase;
                Utilities.g.a(this.Q);
                tq3 tq3Var = Utilities.g;
                uz9 uz9Var = new uz9(this, arrayList, lowerCase, arrayList2);
                this.Q = uz9Var;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                tq3Var.c(uz9Var, j);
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
        le4.I(this.d).A(this.h);
        le4.I(this.d).S(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((z77) this.e.get(i2)).a6(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((z77) this.f.get(i3)).a6(null, true);
        }
        this.P = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(rf6.M0(2131745337, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.k5) {
            if (getVisibility() == 0) {
                ls3.q(this.d).M.clear();
            }
            d(true);
        } else if (i == ws7.z3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        rc9 W;
        xc xcVar = this.c;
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
            f48.a(new xz9(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(xcVar);
            int i8 = 0;
            while (true) {
                u98 u98Var = this.b;
                if (i8 < u98Var.getChildCount()) {
                    View childAt = u98Var.getChildAt(i8);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && (W = u98Var.W(childAt)) != null && !W.r()) {
                        if (childAt instanceof qa5) {
                            xcVar.t(W, U);
                        } else if (childAt instanceof yz9) {
                            qia qiaVar = ((yz9) childAt).a;
                            qiaVar.f(true);
                            int j1 = qiaVar.getMessage().j1();
                            long E0 = z77.E0(qiaVar.getMessage().k);
                            bj4 bj4Var = this.N;
                            bj4Var.a = E0;
                            bj4Var.b = j1;
                            qiaVar.b(this.M.g(bj4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            xcVar.f();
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
            z77 z77Var = (z77) obj;
            if (!z77Var.u4() && !z77.f5(z77Var.k)) {
                arrayList3.add(z77Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            z77 z77Var2 = (z77) obj2;
            if (!z77Var2.u4() && !z77.f5(z77Var2.k)) {
                arrayList4.add(z77Var2);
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
                } else if (le4.I(this.d).V(((z77) arrayList3.get(i)).W0())) {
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
        ws7.f(this.d).b(this, ws7.k5);
        ws7.f(this.d).b(this, ws7.z3);
        if (getVisibility() == 0) {
            ls3.q(this.d).M.clear();
        }
        if (!this.S) {
            this.S = true;
            Utilities.g.b(new vz9(this, (byte) 0));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        ws7.f(i).n(this, ws7.k5);
        ws7.f(i).n(this, ws7.z3);
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(gj4 gj4Var) {
        this.M = gj4Var;
    }
}
