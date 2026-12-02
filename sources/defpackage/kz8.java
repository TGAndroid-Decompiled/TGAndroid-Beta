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
public final class kz8 extends FrameLayout implements as7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final a61 H;
    public boolean I;
    public final rla a;
    public final int b;
    public final stb c;
    public boolean d;
    public t2b e;
    public final wa f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public kz8(rla rlaVar, int i, stb stbVar) {
        super(rlaVar.getContext());
        this.n = ol.q.y;
        Context context = rlaVar.getContext();
        this.a = rlaVar;
        this.b = i;
        this.c = stbVar;
        wa waVar = new wa(context, i, new rn8(this, (byte) 5), new fz8(this), new fz8(this), stbVar, rlaVar);
        this.f = waVar;
        waVar.g3.r = false;
        waVar.setSelectorType(9);
        waVar.setSelectorDrawableColor(0);
        waVar.setClipToPadding(false);
        waVar.setClipChildren(false);
        addView(waVar, tye.e(-1, -1, 119));
        g();
        waVar.j(new ck1(this, rlaVar, (byte) 8));
        gz8 gz8Var = new gz8(rlaVar);
        gz8Var.m = false;
        gz8Var.C = false;
        gz8Var.o(j63.h);
        gz8Var.n(350L);
        waVar.setItemAnimator(gz8Var);
        new iy5(new hz8(this, rlaVar)).h(waVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (rlaVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, tye.e(-2, -2, 17));
            af0 af0Var = new af0(getContext());
            af0Var.setImageDrawable(new l79(2131624317, ol.M(120.0f), ol.M(120.0f)));
            this.s.addView(af0Var, tye.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(ol.o());
            vub.X(this.w, xtb.G6, stbVar);
            this.w.setText(pf6.M0(2131746383, null));
            this.s.addView(this.w, tye.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = xtb.Fi;
            vub.X(textView3, i2, stbVar);
            this.x.setText(pf6.M0(2131746384, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final kz8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    kz8 kz8Var = this.b;
                    switch (b) {
                        case 0:
                            t2b t2bVar = kz8Var.e;
                            if (t2bVar != null) {
                                if (!t2bVar.e || t2bVar.g != 783) {
                                    t2bVar.g = 783;
                                    t2bVar.e = true;
                                    t2bVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            kz8Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(ol.M(10.0f), ol.M(4.0f), ol.M(10.0f), ol.M(4.0f));
            vub.R(this.x, xtb.Y(xtb.p1(0.1f, xtb.v0(i2, stbVar)), 4, 4), null, vub.K(0.1f, i2), stbVar);
            e5f.a(this.x);
            this.s.addView(this.x, tye.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, tye.e(-1, -1, 119));
            waVar.setEmptyView(this.r);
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
        this.y.addView(this.E, tye.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(ol.o());
        vub.X(this.F, xtb.G6, stbVar);
        this.F.setText(pf6.M0(2131750196, null));
        this.E.addView(this.F, tye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        vub.X(this.G, xtb.y6, stbVar);
        this.G.setText(pf6.M0(2131750197, null));
        this.E.addView(this.G, tye.t(-2, -2, 1, 0, 10, 0, 0));
        a61 a61Var = new a61(stbVar, getContext(), true);
        this.H = a61Var;
        a61Var.i(pf6.M0(2131750198, null), false, true);
        this.E.addView(this.H, tye.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final kz8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kz8 kz8Var = this.b;
                switch (b) {
                    case 0:
                        t2b t2bVar = kz8Var.e;
                        if (t2bVar != null) {
                            if (!t2bVar.e || t2bVar.g != 783) {
                                t2bVar.g = 783;
                                t2bVar.e = true;
                                t2bVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        kz8Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, tye.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        waVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(rlaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(kz8 kz8Var, boolean z) {
        kz8Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        wa waVar;
        if (this.h != z) {
            this.h = z;
            rla rlaVar = this.a;
            rlaVar.q(rlaVar.g());
            int i = 0;
            while (true) {
                waVar = this.f;
                if (i >= waVar.getChildCount()) {
                    break;
                }
                View childAt = waVar.getChildAt(i);
                if (childAt instanceof b15) {
                    ((b15) childAt).e(z, true);
                }
                i++;
            }
            lfc lfcVar = waVar.g3;
            if (lfcVar != null) {
                lfcVar.T();
            }
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.k3(false);
                    ol.d3(new w96(profileActivity, (byte) 29));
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
        if (i == es7.H3 && objArr[1] == this.e) {
            f(true);
            if (this.e != null && isAttachedToWindow()) {
                wa waVar = this.f;
                if (waVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < waVar.getChildCount(); i3++) {
                        if (!(waVar.getChildAt(i3) instanceof ln4)) {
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
        t2b t2bVar = this.e;
        if (t2bVar != null) {
            t2bVar.p();
        }
        setReordering(false);
    }

    public final void f(boolean z) {
        lfc lfcVar;
        wa waVar = this.f;
        if (waVar != null && (lfcVar = waVar.g3) != null) {
            boolean canScrollVertically = waVar.canScrollVertically(-1);
            lfcVar.O(z);
            if (!canScrollVertically) {
                waVar.z0(0);
            }
        }
    }

    public final void g() {
        boolean z;
        rla rlaVar = this.a;
        if (rlaVar.M == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        wa waVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) waVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -rlaVar.M;
        if (i != i2 || marginLayoutParams.bottomMargin != (-rlaVar.N)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -rlaVar.N;
            waVar.setLayoutParams(marginLayoutParams);
        }
        waVar.setPadding(ol.M(9.0f), rlaVar.M + rlaVar.L, ol.M(9.0f), ol.M(86.0f) + rlaVar.N);
    }

    public float getTabsHeight() {
        wa waVar = this.f;
        float y = waVar.getY();
        for (int i = 0; i < waVar.getChildCount(); i++) {
            View childAt = waVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof b15) {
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
        es7.f(this.b).b(this, es7.H3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.b).n(this, es7.H3);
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
        wa waVar = this.f;
        boolean canScrollVertically = waVar.canScrollVertically(-1);
        waVar.g3.O(true);
        if (!canScrollVertically) {
            waVar.z0(0);
        }
        this.a.p();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(ol.y1(i, ol.M(150.0f), ol.M(220.0f)));
        float S1 = ol.S1(0.6f, 1.0f, l);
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
