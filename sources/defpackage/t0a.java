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
public final class t0a extends FrameLayout implements jr7 {
    public int E;
    public int F;
    public final Activity G;
    public final e H;
    public boolean I;
    public zi4 J;
    public final si4 K;
    public String L;
    public String M;
    public n0a N;
    public final xa9 O;
    public boolean P;
    public boolean Q;
    public final z7b a;
    public final eu b;
    public final zx0 c;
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

    public t0a(int i, e eVar) {
        super(eVar.getParentActivity());
        zx0 zx0Var = new zx0(this, (byte) 8);
        this.c = zx0Var;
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
        this.K = new si4(0, 0L);
        this.H = eVar;
        this.G = eVar.getParentActivity();
        this.d = i;
        eu euVar = new eu((byte) 29, getContext(), this);
        this.b = euVar;
        new ox5(new c20(this, (byte) 6)).h(euVar);
        addView(euVar);
        eVar.getParentActivity();
        euVar.setLayoutManager(new yr((byte) 15));
        euVar.setAdapter(zx0Var);
        euVar.setOnScrollListener(new vt7(this, (byte) 16));
        fd3 fd3Var = new fd3();
        fd3Var.C = false;
        fd3Var.m = false;
        euVar.setItemAnimator(fd3Var);
        euVar.setOnItemClickListener(new o0a(this, i, (byte) 0));
        euVar.setOnItemLongClickListener(new fg9(this, (byte) 22));
        this.O = new xa9(euVar, true);
        sm4 sm4Var = new sm4(getContext(), null);
        addView(sm4Var);
        sm4Var.setUseHeaderOffset(true);
        sm4Var.setViewType(3);
        sm4Var.setVisibility(8);
        z7b z7bVar = new z7b(getContext(), sm4Var, 1, null);
        this.a = z7bVar;
        addView(z7bVar);
        euVar.setEmptyView(z7bVar);
        vd4.H(i).z(arrayList);
    }

    public final void a() {
        eu euVar;
        a87 message;
        int i = this.d;
        if (!bgc.h(i).p() && (euVar = this.b) != null) {
            for (int i2 = 0; i2 < euVar.getChildCount(); i2++) {
                try {
                    View childAt = euVar.getChildAt(i2);
                    if ((childAt instanceof q0a) && (message = ((q0a) childAt).a.getMessage()) != null) {
                        if (vd4.H(i).l(message.S0())) {
                            c(false);
                        } else if (vd4.H(i).l(message.S0())) {
                            c(true);
                        } else {
                            continue;
                        }
                        return;
                    }
                } catch (Exception e) {
                    ae4.g(e, true);
                }
            }
        }
    }

    public final void b(int i, int i2, boolean z) {
        setClipToPadding(false);
        this.Q = z;
        setPadding(0, i, 0, i2);
        eu euVar = this.b;
        if (z) {
            euVar.w1(0, i, 0, i2);
        } else {
            euVar.setPadding(0, i, 0, i2);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) euVar.getLayoutParams();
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
            if (currentTimeMillis - ConnectionsManager.lastPremiumFloodWaitShown >= fg7.s1(this.d).l4.s2.f() * 1000) {
                ConnectionsManager.lastPremiumFloodWaitShown = currentTimeMillis;
                if (!bgc.h(this.d).p() && !fg7.s1(this.d).M3()) {
                    int i3 = this.d;
                    if (z) {
                        d = fg7.s1(i3).l4.y3.i;
                    } else {
                        d = fg7.s1(i3).l4.z3.i;
                    }
                    SpannableString spannableString = new SpannableString(Double.toString(Math.round(((float) d) * 10.0f) / 10.0d).replaceAll("\\.0$", ""));
                    spannableString.setSpan(new cdc(gl.o()), 0, spannableString.length(), 33);
                    if (!this.H.hasStoryViewer()) {
                        p31 b0 = p31.b0(this.H);
                        if (z) {
                            i = 2131743449;
                        } else {
                            i = 2131751305;
                        }
                        String M0 = ve6.M0(i, null);
                        if (z) {
                            i2 = 2131743448;
                        } else {
                            i2 = 2131751304;
                        }
                        h31 I = b0.I(2131624207, M0, gl.H2(gl.O2(ve6.M0(i2, null), -1, 2, new a88((byte) 10, this, z), null), spannableString, "%d"));
                        I.j = 8000;
                        I.k(false);
                    }
                }
            }
        }
    }

    public final void d(boolean z) {
        long j;
        zx0 zx0Var = this.c;
        zx0Var.l(0, ((t0a) zx0Var.d).r);
        if (!TextUtils.isEmpty(this.L)) {
            int i = this.d;
            if (!tr3.q(i).H.isEmpty() || !tr3.q(i).I.isEmpty()) {
                this.a.setStickerType(1);
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                vd4.H(this.d).z(arrayList);
                vd4.H(this.d).R(arrayList2);
                String lowerCase = this.L.toLowerCase();
                boolean equals = lowerCase.equals(this.M);
                this.M = lowerCase;
                Utilities.g.a(this.N);
                aq3 aq3Var = Utilities.g;
                n0a n0aVar = new n0a(this, arrayList, lowerCase, arrayList2);
                this.N = n0aVar;
                if (equals) {
                    j = 0;
                } else {
                    j = 300;
                }
                aq3Var.d(n0aVar, j);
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
        vd4.H(this.d).z(this.h);
        vd4.H(this.d).R(this.n);
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            ((a87) this.e.get(i2)).J5(null, true);
        }
        for (int i3 = 0; i3 < this.f.size(); i3++) {
            ((a87) this.f.get(i3)).J5(null, true);
        }
        this.M = null;
        e(this.h, this.n, z);
        if (this.r == 0) {
            this.a.e(false, false);
            this.a.d.setText(ve6.M0(2131745528, null));
            this.a.e.setVisibility(8);
        }
        this.a.setStickerType(9);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.e5) {
            if (getVisibility() == 0) {
                tr3.q(this.d).J.clear();
            }
            d(true);
        } else if (i == nr7.u3) {
            a();
        }
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2, boolean z) {
        yc9 U;
        zx0 zx0Var = this.c;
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
            k28.a(new p0a(this, i7, i, i4, i2, i3, arrayList3, i5, i6, arrayList4), true).c(zx0Var);
            int i8 = 0;
            while (true) {
                eu euVar = this.b;
                if (i8 < euVar.getChildCount()) {
                    View childAt = euVar.getChildAt(i8);
                    int S = RecyclerView.S(childAt);
                    if (S >= 0 && (U = euVar.U(childAt)) != null && !U.r()) {
                        if (childAt instanceof n85) {
                            zx0Var.t(U, S);
                        } else if (childAt instanceof q0a) {
                            xja xjaVar = ((q0a) childAt).a;
                            xjaVar.f(true);
                            int e1 = xjaVar.getMessage().e1();
                            long B0 = a87.B0(xjaVar.getMessage().k);
                            si4 si4Var = this.K;
                            si4Var.a = B0;
                            si4Var.b = e1;
                            xjaVar.b(this.J.f(si4Var), true);
                        }
                    }
                    i8++;
                } else {
                    return;
                }
            }
        } else {
            f(arrayList, arrayList2);
            zx0Var.f();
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
            a87 a87Var = (a87) obj;
            if (!a87Var.g4() && !a87.Q4(a87Var.k)) {
                arrayList3.add(a87Var);
            }
        }
        ArrayList arrayList4 = this.f;
        arrayList4.clear();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            a87 a87Var2 = (a87) obj2;
            if (!a87Var2.g4() && !a87.Q4(a87Var2.k)) {
                arrayList4.add(a87Var2);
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
                } else if (vd4.H(this.d).U(((a87) arrayList3.get(i)).S0())) {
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
        nr7.f(this.d).b(this, nr7.e5);
        nr7.f(this.d).b(this, nr7.u3);
        if (getVisibility() == 0) {
            tr3.q(this.d).J.clear();
        }
        if (!this.P) {
            this.P = true;
            Utilities.g.c(new ba9(this, (byte) 29));
        }
        d(false);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = this.d;
        nr7.f(i).n(this, nr7.e5);
        nr7.f(i).n(this, nr7.u3);
    }

    @Override
    public final void requestLayout() {
        if (this.Q) {
            return;
        }
        super.requestLayout();
    }

    public void setUiCallback(zi4 zi4Var) {
        this.J = zi4Var;
    }
}
