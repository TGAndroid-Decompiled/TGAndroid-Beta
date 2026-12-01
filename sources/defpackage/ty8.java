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
public final class ty8 extends FrameLayout implements kr7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final o51 H;
    public boolean I;
    public final cla a;
    public final int b;
    public final atb c;
    public boolean d;
    public a2b e;
    public final va f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public ty8(cla claVar, int i, atb atbVar) {
        super(claVar.getContext());
        this.n = gl.q.y;
        Context context = claVar.getContext();
        this.a = claVar;
        this.b = i;
        this.c = atbVar;
        va vaVar = new va(context, i, new cn8(this, (byte) 5), new oy8(this), new oy8(this), atbVar, claVar);
        this.f = vaVar;
        vaVar.g3.r = false;
        vaVar.setSelectorType(9);
        vaVar.setSelectorDrawableColor(0);
        vaVar.setClipToPadding(false);
        vaVar.setClipChildren(false);
        addView(vaVar, vxe.e(-1, -1, 119));
        g();
        vaVar.j(new pj1(this, claVar, (byte) 8));
        py8 py8Var = new py8(claVar);
        py8Var.m = false;
        py8Var.C = false;
        py8Var.o(q53.h);
        py8Var.n(350L);
        vaVar.setItemAnimator(py8Var);
        new nx5(new qy8(this, claVar)).h(vaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (claVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, vxe.e(-2, -2, 17));
            ne0 ne0Var = new ne0(getContext());
            ne0Var.setImageDrawable(new t69(2131624317, gl.M(120.0f), gl.M(120.0f)));
            this.s.addView(ne0Var, vxe.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(gl.o());
            cub.X(this.w, etb.G6, atbVar);
            this.w.setText(ue6.M0(2131746386, null));
            this.s.addView(this.w, vxe.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = etb.Fi;
            cub.X(textView3, i2, atbVar);
            this.x.setText(ue6.M0(2131746387, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final ty8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    ty8 ty8Var = this.b;
                    switch (b) {
                        case 0:
                            a2b a2bVar = ty8Var.e;
                            if (a2bVar != null) {
                                if (!a2bVar.e || a2bVar.g != 783) {
                                    a2bVar.g = 783;
                                    a2bVar.e = true;
                                    a2bVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            ty8Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(gl.M(10.0f), gl.M(4.0f), gl.M(10.0f), gl.M(4.0f));
            cub.R(this.x, etb.Y(etb.p1(0.1f, etb.v0(i2, atbVar)), 4, 4), null, cub.K(0.1f, i2), atbVar);
            g4f.a(this.x);
            this.s.addView(this.x, vxe.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, vxe.e(-1, -1, 119));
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
        this.y.addView(this.E, vxe.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(gl.o());
        cub.X(this.F, etb.G6, atbVar);
        this.F.setText(ue6.M0(2131750196, null));
        this.E.addView(this.F, vxe.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        cub.X(this.G, etb.y6, atbVar);
        this.G.setText(ue6.M0(2131750197, null));
        this.E.addView(this.G, vxe.t(-2, -2, 1, 0, 10, 0, 0));
        o51 o51Var = new o51(atbVar, getContext(), true);
        this.H = o51Var;
        o51Var.i(ue6.M0(2131750198, null), false, true);
        this.E.addView(this.H, vxe.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final ty8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                ty8 ty8Var = this.b;
                switch (b) {
                    case 0:
                        a2b a2bVar = ty8Var.e;
                        if (a2bVar != null) {
                            if (!a2bVar.e || a2bVar.g != 783) {
                                a2bVar.g = 783;
                                a2bVar.e = true;
                                a2bVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        ty8Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, vxe.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        vaVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(claVar.e.h() ? 0 : 8);
        }
    }

    public static void a(ty8 ty8Var, boolean z) {
        ty8Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        va vaVar;
        if (this.h != z) {
            this.h = z;
            cla claVar = this.a;
            claVar.q(claVar.g());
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
            qec qecVar = vaVar.g3;
            if (qecVar != null) {
                qecVar.T();
            }
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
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
        if (i == or7.H3 && objArr[1] == this.e) {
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
        a2b a2bVar = this.e;
        if (a2bVar != null) {
            a2bVar.p();
        }
        setReordering(false);
    }

    public final void f(boolean z) {
        qec qecVar;
        va vaVar = this.f;
        if (vaVar != null && (qecVar = vaVar.g3) != null) {
            boolean canScrollVertically = vaVar.canScrollVertically(-1);
            qecVar.O(z);
            if (!canScrollVertically) {
                vaVar.z0(0);
            }
        }
    }

    public final void g() {
        boolean z;
        cla claVar = this.a;
        if (claVar.M == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        va vaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) vaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -claVar.M;
        if (i != i2 || marginLayoutParams.bottomMargin != (-claVar.N)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -claVar.N;
            vaVar.setLayoutParams(marginLayoutParams);
        }
        vaVar.setPadding(gl.M(9.0f), claVar.M + claVar.L, gl.M(9.0f), gl.M(86.0f) + claVar.N);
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
        or7.f(this.b).b(this, or7.H3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.b).n(this, or7.H3);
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
