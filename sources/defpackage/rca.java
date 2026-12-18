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
public final class rca extends FrameLayout implements r18 {
    public int H;
    public int I;
    public final Activity J;
    public final e K;
    public boolean L;
    public oo4 M;
    public final ho4 N;
    public String O;
    public String P;
    public kca Q;
    public final fm9 R;
    public boolean S;
    public boolean T;
    public final rkb a;
    public final mca b;
    public final kz0 c;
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

    public rca(int i, e eVar) {
        super(eVar.getParentActivity());
        kz0 kz0Var = new kz0(this, (byte) 8);
        this.c = kz0Var;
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
        this.N = new ho4(0, 0L);
        this.K = eVar;
        this.J = eVar.getParentActivity();
        this.d = i;
        mca mcaVar = new mca((byte) 0, getContext(), this);
        this.b = mcaVar;
        new e66(new j30(this, (byte) 6)).h(mcaVar);
        addView(mcaVar);
        eVar.getParentActivity();
        mcaVar.setLayoutManager(new zs((byte) 15));
        mcaVar.setAdapter(kz0Var);
        mcaVar.setOnScrollListener(new xu7(this, (byte) 18));
        pg3 pg3Var = new pg3();
        pg3Var.C = false;
        pg3Var.m = false;
        mcaVar.setItemAnimator(pg3Var);
        mcaVar.setOnItemClickListener(new lca(this, i, (byte) 0));
        mcaVar.setOnItemLongClickListener(new dp9(this, (byte) 23));
        this.R = new fm9(mcaVar, true);
        js4 js4Var = new js4(getContext(), null);
        addView(js4Var);
        js4Var.setUseHeaderOffset(true);
        js4Var.setViewType(3);
        js4Var.setVisibility(8);
        rkb rkbVar = new rkb(getContext(), js4Var, 1, null);
        this.a = rkbVar;
        addView(rkbVar);
        mcaVar.setEmptyView(rkbVar);
        kj4.H(i).z(arrayList);
    }

    public final void a() {
        mca mcaVar;
        ug7 message;
        int i = this.d;
        if (!ztc.h(i).p() && (mcaVar = this.b) != null) {
            for (int i2 = 0; i2 < mcaVar.getChildCount(); i2++) {
                try {
                    View childAt = mcaVar.getChildAt(i2);
                    if ((childAt instanceof oca) && (message = ((oca) childAt).a.getMessage()) != null) {
                        if (kj4.H(i).l(message.T0())) {
                            c(false);
                        } else if (kj4.H(i).l(message.T0())) {
                            c(true);
                        } else {
                            continue;
                        }
                        return;
                    }
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.T = z;
        setPadding(0, i, 0, i2);
        mca mcaVar = this.b;
        if (z) {
            mcaVar.x1(0, i, 0, i2);
        } else {
            mcaVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mcaVar.getLayoutParams();
        marginLayoutParams.topMargin = -i;
        marginLayoutParams.bottomMargin = -i2;
        this.T = false;
    }

    public final void c(boolean z) {
        double d;
        int i;
        int i2;
        if (this.K != null && this.b.K) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= ep7.s1(this.d).q4.t2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!ztc.h(this.d).p() && !ep7.s1(this.d).N3()) {
                    int i3 = this.d;
                    if (z) {
                        d = ep7.s1(i3).q4.z3.i;
                    } else {
                        d = ep7.s1(i3).q4.A3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new wqc(cm.o()), 0, spannableString.length(), 33);
                    if (!this.K.hasStoryViewer()) {
                        d51 b0 = d51.b0(this.K);
                        if (z) {
                            i = 2131743324;
                        } else {
                            i = 2131751307;
                        }
                        String M0 = on6.M0(i, null);
                        if (z) {
                            i2 = 2131743323;
                        } else {
                            i2 = 2131751306;
                        }
                        w41 I = b0.I(2131624221, M0, cm.J2(cm.Q2(on6.M0(i2, null), -1, 2, new lb8((byte) 10, this, z), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        kz0 kz0Var = this.c;
        kz0Var.m(0, ((rca) kz0Var.d).r);
        if (!TextUtils.isEmpty(this.O)) {
            int i = this.d;
            if (!bw3.q(i).K.isEmpty() || !bw3.q(i).L.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                kj4.H(this.d).z(arrayList);
                kj4.H(this.d).R(arrayList2);
                String lowerCase = this.O.toLowerCase();
                boolean equals = lowerCase.equals(this.P);
                this.P = lowerCase;
                Utilities.g.a(this.Q);
                iu3 iu3Var = Utilities.g;
                kca kcaVar = new kca(this, arrayList, lowerCase, arrayList2);
                this.Q = kcaVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                iu3Var.c(kcaVar, j);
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
        kj4.H(this.d).z(this.h);
        kj4.H(this.d).R(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((ug7) this.e.get(i2)).R5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((ug7) this.f.get(i3)).R5(null, true);
        }
        this.P = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(on6.M0(2131745412, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.g5) {
            if (getVisibility() == 0) {
                bw3.q(this.d).M.clear();
            }
            d(true);
        } else if (i == v18.w3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        co9 W;
        kz0 kz0Var = this.c;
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
            h18.a(new nca(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(kz0Var);
            int i8 = 0;
            while (true) {
                mca mcaVar = this.b;
                if (i8 < mcaVar.getChildCount()) {
                    View childAt = mcaVar.getChildAt(i8);
                    int U = RecyclerView.U(childAt);
                    if (U >= 0 && (W = mcaVar.W(childAt)) != null && !W.r()) {
                        if (childAt instanceof og5) {
                            kz0Var.t(W, U);
                        } else if (childAt instanceof oca) {
                            jwa jwaVar = ((oca) childAt).a;
                            jwaVar.f(true);
                            int f1 = jwaVar.getMessage().f1();
                            long B0 = ug7.B0(jwaVar.getMessage().k);
                            ho4 ho4Var = this.N;
                            ho4Var.a = B0;
                            ho4Var.b = f1;
                            jwaVar.b(this.M.b(ho4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            kz0Var.f();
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
            ug7 ug7Var = (ug7) obj;
            if (!ug7Var.l4() && !ug7.W4(ug7Var.k)) {
                arrayList3.add(ug7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            ug7 ug7Var2 = (ug7) obj2;
            if (!ug7Var2.l4() && !ug7.W4(ug7Var2.k)) {
                arrayList4.add(ug7Var2);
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
                } else if (kj4.H(this.d).U(((ug7) arrayList3.get(i)).T0())) {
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
        v18.f(this.d).b(this, v18.g5);
        v18.f(this.d).b(this, v18.w3);
        if (getVisibility() == 0) {
            bw3.q(this.d).M.clear();
        }
        if (!this.S) {
            this.S = true;
            Utilities.g.b(new w0a(this, (byte) 14));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        v18.f(i).n(this, v18.g5);
        v18.f(i).n(this, v18.w3);
    }

    @Override
    public final void requestLayout() {
        if (this.T) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(oo4 oo4Var) {
        this.M = oo4Var;
    }
}
