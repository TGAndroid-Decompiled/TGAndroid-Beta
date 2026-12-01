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
public final class py8 extends FrameLayout implements gr7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final o51 H;
    public boolean I;
    public final yka a;
    public final int b;
    public final vsb c;
    public boolean d;
    public w1b e;
    public final va f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public py8(yka ykaVar, int i, vsb vsbVar) {
        super(ykaVar.getContext());
        this.n = gl.q.y;
        Context context = ykaVar.getContext();
        this.a = ykaVar;
        this.b = i;
        this.c = vsbVar;
        va vaVar = new va(context, i, new ym8(this, (byte) 5), new ky8(this), new ky8(this), vsbVar, ykaVar);
        this.f = vaVar;
        vaVar.g3.r = false;
        vaVar.setSelectorType(9);
        vaVar.setSelectorDrawableColor(0);
        vaVar.setClipToPadding(false);
        vaVar.setClipChildren(false);
        addView(vaVar, rxe.e(-1, -1, 119));
        g();
        vaVar.j(new pj1(this, ykaVar, (byte) 8));
        ly8 ly8Var = new ly8(ykaVar);
        ly8Var.m = false;
        ly8Var.C = false;
        ly8Var.o(q53.h);
        ly8Var.n(350L);
        vaVar.setItemAnimator(ly8Var);
        new nx5(new my8(this, ykaVar)).h(vaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (ykaVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, rxe.e(-2, -2, 17));
            ne0 ne0Var = new ne0(getContext());
            ne0Var.setImageDrawable(new o69(2131624317, gl.M(120.0f), gl.M(120.0f)));
            this.s.addView(ne0Var, rxe.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(gl.o());
            xtb.X(this.w, zsb.G6, vsbVar);
            this.w.setText(ue6.M0(2131746388, null));
            this.s.addView(this.w, rxe.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = zsb.Fi;
            xtb.X(textView3, i2, vsbVar);
            this.x.setText(ue6.M0(2131746389, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final py8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    py8 py8Var = this.b;
                    switch (b) {
                        case 0:
                            w1b w1bVar = py8Var.e;
                            if (w1bVar != null) {
                                if (!w1bVar.e || w1bVar.g != 783) {
                                    w1bVar.g = 783;
                                    w1bVar.e = true;
                                    w1bVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            py8Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(gl.M(10.0f), gl.M(4.0f), gl.M(10.0f), gl.M(4.0f));
            xtb.R(this.x, zsb.Y(zsb.p1(0.1f, zsb.v0(i2, vsbVar)), 4, 4), null, xtb.K(0.1f, i2), vsbVar);
            c4f.a(this.x);
            this.s.addView(this.x, rxe.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, rxe.e(-1, -1, 119));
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
        this.y.addView(this.E, rxe.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(gl.o());
        xtb.X(this.F, zsb.G6, vsbVar);
        this.F.setText(ue6.M0(2131750196, null));
        this.E.addView(this.F, rxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        xtb.X(this.G, zsb.y6, vsbVar);
        this.G.setText(ue6.M0(2131750197, null));
        this.E.addView(this.G, rxe.t(-2, -2, 1, 0, 10, 0, 0));
        o51 o51Var = new o51(vsbVar, getContext(), true);
        this.H = o51Var;
        o51Var.i(ue6.M0(2131750198, null), false, true);
        this.E.addView(this.H, rxe.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final py8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                py8 py8Var = this.b;
                switch (b) {
                    case 0:
                        w1b w1bVar = py8Var.e;
                        if (w1bVar != null) {
                            if (!w1bVar.e || w1bVar.g != 783) {
                                w1bVar.g = 783;
                                w1bVar.e = true;
                                w1bVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        py8Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, rxe.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        vaVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(ykaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(py8 py8Var, boolean z) {
        py8Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        va vaVar;
        if (this.h != z) {
            this.h = z;
            yka ykaVar = this.a;
            ykaVar.q(ykaVar.g());
            int i = 0;
            while (true) {
                vaVar = this.f;
                if (i >= vaVar.getChildCount()) {
                    break;
                }
                View childAt = vaVar.getChildAt(i);
                if (childAt instanceof g05) {
                    ((g05) childAt).e(z, true);
                }
                i++;
            }
            lec lecVar = vaVar.g3;
            if (lecVar != null) {
                lecVar.T();
            }
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.j3(false);
                    gl.d3(new b96(profileActivity, (byte) 29));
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
        if (i == kr7.H3 && objArr[1] == this.e) {
            f(true);
            if (this.e != null && isAttachedToWindow()) {
                va vaVar = this.f;
                if (vaVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < vaVar.getChildCount(); i3++) {
                        if (!(vaVar.getChildAt(i3) instanceof rm4)) {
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
        w1b w1bVar = this.e;
        if (w1bVar != null) {
            w1bVar.p();
        }
        setReordering(false);
    }

    public final void f(boolean z) {
        lec lecVar;
        va vaVar = this.f;
        if (vaVar != null && (lecVar = vaVar.g3) != null) {
            boolean canScrollVertically = vaVar.canScrollVertically(-1);
            lecVar.O(z);
            if (!canScrollVertically) {
                vaVar.z0(0);
            }
        }
    }

    public final void g() {
        boolean z;
        yka ykaVar = this.a;
        if (ykaVar.M == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        va vaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -ykaVar.M;
        if (i != i2 || marginLayoutParams.bottomMargin != (-ykaVar.N)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -ykaVar.N;
            vaVar.setLayoutParams(marginLayoutParams);
        }
        vaVar.setPadding(gl.M(9.0f), ykaVar.M + ykaVar.L, gl.M(9.0f), gl.M(86.0f) + ykaVar.N);
    }

    public float getTabsHeight() {
        va vaVar = this.f;
        float y = vaVar.getY();
        for (int i = 0; i < vaVar.getChildCount(); i++) {
            View childAt = vaVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof g05) {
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
        kr7.f(this.b).b(this, kr7.H3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kr7.f(this.b).n(this, kr7.H3);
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
            vaVar.z0(0);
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
