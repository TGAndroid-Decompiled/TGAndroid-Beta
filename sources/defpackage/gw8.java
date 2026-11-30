package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class gw8 extends FrameLayout implements ap7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final d51 H;
    public boolean I;
    public final pia a;
    public final int b;
    public final kqb c;
    public boolean d;
    public nza e;
    public final va f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public gw8(pia piaVar, int i, kqb kqbVar) {
        super(piaVar.getContext());
        this.n = gl.q.y;
        Context context = piaVar.getContext();
        this.a = piaVar;
        this.b = i;
        this.c = kqbVar;
        va vaVar = new va(context, i, new jl8(this, (byte) 4), new bw8(this), new bw8(this), kqbVar, piaVar);
        this.f = vaVar;
        vaVar.g3.r = false;
        vaVar.setSelectorType(9);
        vaVar.setSelectorDrawableColor(0);
        vaVar.setClipToPadding(false);
        vaVar.setClipChildren(false);
        addView(vaVar, que.e(-1, -1, 119));
        g();
        vaVar.j(new dj1(this, piaVar, (byte) 8));
        cw8 cw8Var = new cw8(piaVar);
        cw8Var.m = false;
        cw8Var.C = false;
        cw8Var.o(t43.h);
        cw8Var.n(350L);
        vaVar.setItemAnimator(cw8Var);
        new mv5(new dw8(this, piaVar)).h(vaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (piaVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, que.e(-2, -2, 17));
            de0 de0Var = new de0(getContext());
            de0Var.setImageDrawable(new j49(2131624317, gl.M(120.0f), gl.M(120.0f)));
            this.s.addView(de0Var, que.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(gl.o());
            nrb.X(this.w, pqb.G6, kqbVar);
            this.w.setText(sc6.M0(2131746388, null));
            this.s.addView(this.w, que.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = pqb.Fi;
            nrb.X(textView3, i2, kqbVar);
            this.x.setText(sc6.M0(2131746389, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final gw8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    gw8 gw8Var = this.b;
                    switch (b) {
                        case 0:
                            nza nzaVar = gw8Var.e;
                            if (nzaVar != null) {
                                if (!nzaVar.e || nzaVar.g != 783) {
                                    nzaVar.g = 783;
                                    nzaVar.e = true;
                                    nzaVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            gw8Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(gl.M(10.0f), gl.M(4.0f), gl.M(10.0f), gl.M(4.0f));
            nrb.R(this.x, pqb.Y(pqb.p1(0.1f, pqb.v0(i2, kqbVar)), 4, 4), null, nrb.K(0.1f, i2), kqbVar);
            g1f.a(this.x);
            this.s.addView(this.x, que.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, que.e(-1, -1, 119));
            vaVar.setEmptyView(this.r);
            return;
        }
        this.r = null;
        this.w = null;
        this.x = null;
        this.s = null;
        this.y = new FrameLayout(getContext());
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.y.addView(this.E, que.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(gl.o());
        nrb.X(this.F, pqb.G6, kqbVar);
        this.F.setText(sc6.M0(2131750196, null));
        this.E.addView(this.F, que.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        nrb.X(this.G, pqb.y6, kqbVar);
        this.G.setText(sc6.M0(2131750197, null));
        this.E.addView(this.G, que.t(-2, -2, 1, 0, 10, 0, 0));
        d51 d51Var = new d51(kqbVar, getContext(), true);
        this.H = d51Var;
        d51Var.i(sc6.M0(2131750198, null), false, true);
        this.E.addView(this.H, que.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final gw8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                gw8 gw8Var = this.b;
                switch (b) {
                    case 0:
                        nza nzaVar = gw8Var.e;
                        if (nzaVar != null) {
                            if (!nzaVar.e || nzaVar.g != 783) {
                                nzaVar.g = 783;
                                nzaVar.e = true;
                                nzaVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        gw8Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, que.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        vaVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(piaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(gw8 gw8Var, boolean z) {
        gw8Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        va vaVar;
        if (this.h != z) {
            this.h = z;
            pia piaVar = this.a;
            piaVar.q(piaVar.g());
            int i = 0;
            while (true) {
                vaVar = this.f;
                if (i >= vaVar.getChildCount()) {
                    break;
                }
                View childAt = vaVar.getChildAt(i);
                if (childAt instanceof py4) {
                    ((py4) childAt).e(z, true);
                }
                i++;
            }
            ccc cccVar = vaVar.g3;
            if (cccVar != null) {
                cccVar.T();
            }
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    gl.d3(new b76(profileActivity, (byte) 29));
                }
            }
        }
    }

    public final void b() {
        setReordering(true);
    }

    public final void c() {
        setReordering(true);
    }

    public final void d() {
        setReordering(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.I3 && objArr[1] == this.e) {
            f(true);
            if (this.e != null && isAttachedToWindow()) {
                va vaVar = this.f;
                if (vaVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < vaVar.getChildCount(); i3++) {
                        if (!(vaVar.getChildAt(i3) instanceof pl4)) {
                        }
                    }
                    return;
                }
                this.e.a();
            }
        }
    }

    public final void e() {
        if (!this.h) {
            return;
        }
        nza nzaVar = this.e;
        if (nzaVar != null) {
            nzaVar.p();
        }
        setReordering(false);
    }

    public final void f(boolean z) {
        ccc cccVar;
        va vaVar = this.f;
        if (vaVar != null && (cccVar = vaVar.g3) != null) {
            boolean canScrollVertically = vaVar.canScrollVertically(-1);
            cccVar.O(z);
            if (!canScrollVertically) {
                vaVar.y0(0);
            }
        }
    }

    public final void g() {
        boolean z;
        pia piaVar = this.a;
        if (piaVar.M == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        va vaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -piaVar.M;
        if (i != i2 || marginLayoutParams.bottomMargin != (-piaVar.N)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -piaVar.N;
            vaVar.setLayoutParams(marginLayoutParams);
        }
        vaVar.setPadding(gl.M(9.0f), piaVar.M + piaVar.L, gl.M(9.0f), gl.M(86.0f) + piaVar.N);
    }

    public float getTabsHeight() {
        va vaVar = this.f;
        float y = vaVar.getY();
        for (int i = 0; i < vaVar.getChildCount(); i++) {
            View childAt = vaVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof py4) {
                if (S == 0) {
                    return Math.max(0.0f, childAt.getY() + y);
                }
            } else if (S == 0) {
                return Math.max(0.0f, (childAt.getAlpha() * childAt.getHeight()) + childAt.getY() + y);
            }
        }
        return 0.0f;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.b).b(this, ep7.I3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.b).n(this, ep7.I3);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setVisibleHeight(this.n);
    }

    public void setHasTabs(boolean z) {
        if (this.I == z) {
            return;
        }
        this.I = z;
        va vaVar = this.f;
        boolean canScrollVertically = vaVar.canScrollVertically(-1);
        vaVar.g3.O(true);
        if (!canScrollVertically) {
            vaVar.y0(0);
        }
        this.a.p();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(gl.y1(i, gl.M(150.0f), gl.M(220.0f)));
        float S1 = gl.S1(0.6f, 1.0f, l);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setAlpha(l);
            this.s.setScaleX(S1);
            this.s.setScaleY(S1);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.E.setScaleX(S1);
            this.E.setScaleY(S1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}
