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
public final class u4a extends FrameLayout implements kv7 {
    public int E;
    public int F;
    public final Activity G;
    public final e H;
    public boolean I;
    public vk4 J;
    public final ok4 K;
    public String L;
    public String M;
    public o4a N;
    public final ef9 O;
    public boolean P;
    public boolean Q;
    public final tcb a;
    public final tc9 b;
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

    public u4a(int i, e eVar) {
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
        this.K = new ok4(0, 0L);
        this.H = eVar;
        this.G = eVar.getParentActivity();
        this.d = i;
        tc9 tc9Var = new tc9((byte) 1, getContext(), this);
        this.b = tc9Var;
        new w06(new z20(this, (byte) 6)).h(tc9Var);
        addView(tc9Var);
        eVar.getParentActivity();
        tc9Var.setLayoutManager(new ys((byte) 15));
        tc9Var.setAdapter(wy0Var);
        tc9Var.setOnScrollListener(new wo7(this, (byte) 18));
        ve3 ve3Var = new ve3();
        ve3Var.C = false;
        ve3Var.m = false;
        tc9Var.setItemAnimator(ve3Var);
        tc9Var.setOnItemClickListener(new p4a(this, i, (byte) 0));
        tc9Var.setOnItemLongClickListener(new qn9(this, (byte) 21));
        this.O = new ef9(tc9Var, true);
        oo4 oo4Var = new oo4(getContext(), null);
        addView(oo4Var);
        oo4Var.setUseHeaderOffset(true);
        oo4Var.setViewType(3);
        oo4Var.setVisibility(8);
        tcb tcbVar = new tcb(getContext(), oo4Var, 1, null);
        this.a = tcbVar;
        addView(tcbVar);
        tc9Var.setEmptyView(tcbVar);
        uf4.H(i).z(arrayList);
    }

    public final void a() {
        tc9 tc9Var;
        xa7 message;
        int i = this.d;
        if (!wkc.h(i).p() && (tc9Var = this.b) != null) {
            for (int i2 = 0; i2 < tc9Var.getChildCount(); i2++) {
                try {
                    View childAt = tc9Var.getChildAt(i2);
                    if ((childAt instanceof r4a) && (message = ((r4a) childAt).a.getMessage()) != null) {
                        if (uf4.H(i).l(message.T0())) {
                            c(false);
                        } else if (uf4.H(i).l(message.T0())) {
                            c(true);
                        } else {
                            continue;
                        }
                        return;
                    }
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.Q = z;
        setPadding(0, i, 0, i2);
        tc9 tc9Var = this.b;
        if (z) {
            tc9Var.x1(0, i, 0, i2);
        } else {
            tc9Var.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) tc9Var.getLayoutParams();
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
            if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= ij7.s1(this.d).n4.s2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!wkc.h(this.d).p() && !ij7.s1(this.d).N3()) {
                    int i3 = this.d;
                    if (z) {
                        d = ij7.s1(i3).n4.y3.i;
                    } else {
                        d = ij7.s1(i3).n4.z3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new whc(bm.o()), 0, spannableString.length(), 33);
                    if (!this.H.hasStoryViewer()) {
                        m41 b0 = m41.b0(this.H);
                        if (z) {
                            i = 2131743360;
                        } else {
                            i = 2131751307;
                        }
                        String M0 = fi6.M0(i, null);
                        if (z) {
                            i2 = 2131743359;
                        } else {
                            i2 = 2131751306;
                        }
                        e41 I = b0.I(2131624208, M0, bm.J2(bm.Q2(fi6.M0(i2, null), -1, 2, new ec8((byte) 10, this, z), null), spannableString, "%d"));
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
        wy0Var.m(0, ((u4a) wy0Var.d).r);
        if (!TextUtils.isEmpty(this.L)) {
            int i = this.d;
            if (!it3.q(i).H.isEmpty() || !it3.q(i).I.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                uf4.H(this.d).z(arrayList);
                uf4.H(this.d).R(arrayList2);
                String lowerCase = this.L.toLowerCase();
                boolean equals = lowerCase.equals(this.M);
                this.M = lowerCase;
                Utilities.g.a(this.N);
                qr3 qr3Var = Utilities.g;
                o4a o4aVar = new o4a(this, arrayList, lowerCase, arrayList2);
                this.N = o4aVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                qr3Var.c(o4aVar, j);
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
        uf4.H(this.d).z(this.h);
        uf4.H(this.d).R(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((xa7) this.e.get(i2)).O5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((xa7) this.f.get(i3)).O5(null, true);
        }
        this.M = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(fi6.M0(2131745448, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ov7.g5) {
            if (getVisibility() == 0) {
                it3.q(this.d).J.clear();
            }
            d(true);
        } else if (i == ov7.w3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        bh9 V;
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
            n68.a(new q4a(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(wy0Var);
            int i8 = 0;
            while (true) {
                tc9 tc9Var = this.b;
                if (i8 < tc9Var.getChildCount()) {
                    View childAt = tc9Var.getChildAt(i8);
                    int T = RecyclerView.T(childAt);
                    if (T >= 0 && (V = tc9Var.V(childAt)) != null && !V.r()) {
                        if (childAt instanceof sb5) {
                            wy0Var.t(V, T);
                        } else if (childAt instanceof r4a) {
                            foa foaVar = ((r4a) childAt).a;
                            foaVar.f(true);
                            int f1 = foaVar.getMessage().f1();
                            long B0 = xa7.B0(foaVar.getMessage().k);
                            ok4 ok4Var = this.K;
                            ok4Var.a = B0;
                            ok4Var.b = f1;
                            foaVar.b(this.J.b(ok4Var), true);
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
            xa7 xa7Var = (xa7) obj;
            if (!xa7Var.i4() && !xa7.T4(xa7Var.k)) {
                arrayList3.add(xa7Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            xa7 xa7Var2 = (xa7) obj2;
            if (!xa7Var2.i4() && !xa7.T4(xa7Var2.k)) {
                arrayList4.add(xa7Var2);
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
                } else if (uf4.H(this.d).U(((xa7) arrayList3.get(i)).T0())) {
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
        ov7.f(this.d).b(this, ov7.g5);
        ov7.f(this.d).b(this, ov7.w3);
        if (getVisibility() == 0) {
            it3.q(this.d).J.clear();
        }
        if (!this.P) {
            this.P = true;
            Utilities.g.b(new fv9(this, (byte) 12));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        ov7.f(i).n(this, ov7.g5);
        ov7.f(i).n(this, ov7.w3);
    }

    @Override
    public final void requestLayout() {
        if (this.Q) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(vk4 vk4Var) {
        this.J = vk4Var;
    }
}
