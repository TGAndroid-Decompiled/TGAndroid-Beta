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
public final class qw8 extends FrameLayout implements kp7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final c61 H;
    public boolean I;
    public final xia a;
    public final int b;
    public final wqb c;
    public boolean d;
    public vza e;
    public final wa f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public qw8(xia xiaVar, int i, wqb wqbVar) {
        super(xiaVar.getContext());
        this.n = hm.q.y;
        Context context = xiaVar.getContext();
        this.a = xiaVar;
        this.b = i;
        this.c = wqbVar;
        wa waVar = new wa(context, i, new tl8(this, (byte) 4), new lw8(this), new lw8(this), wqbVar, xiaVar);
        this.f = waVar;
        waVar.g3.r = false;
        waVar.setSelectorType(9);
        waVar.setSelectorDrawableColor(0);
        waVar.setClipToPadding(false);
        waVar.setClipChildren(false);
        addView(waVar, dve.e(-1, -1, 119));
        g();
        waVar.j(new ck1(this, xiaVar, (byte) 8));
        mw8 mw8Var = new mw8(xiaVar);
        mw8Var.m = false;
        mw8Var.C = false;
        mw8Var.o(r53.h);
        mw8Var.n(350L);
        waVar.setItemAnimator(mw8Var);
        new hw5(new nw8(this, xiaVar)).h(waVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (xiaVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, dve.e(-2, -2, 17));
            df0 df0Var = new df0(getContext());
            df0Var.setImageDrawable(new q49(2131624315, hm.L(120.0f), hm.L(120.0f)));
            this.s.addView(df0Var, dve.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(hm.o());
            asb.X(this.w, brb.G6, wqbVar);
            this.w.setText(nd6.M0(2131746364, null));
            this.s.addView(this.w, dve.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = brb.Fi;
            asb.X(textView3, i2, wqbVar);
            this.x.setText(nd6.M0(2131746365, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final qw8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    qw8 qw8Var = this.b;
                    switch (b) {
                        case 0:
                            vza vzaVar = qw8Var.e;
                            if (vzaVar != null) {
                                if (!vzaVar.e || vzaVar.g != 783) {
                                    vzaVar.g = 783;
                                    vzaVar.e = true;
                                    vzaVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            qw8Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(hm.L(10.0f), hm.L(4.0f), hm.L(10.0f), hm.L(4.0f));
            asb.R(this.x, brb.Y(brb.p1(0.1f, brb.v0(i2, wqbVar)), 4, 4), null, asb.K(0.1f, i2), wqbVar);
            s1f.a(this.x);
            this.s.addView(this.x, dve.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, dve.e(-1, -1, 119));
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
        this.y.addView(this.E, dve.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(hm.o());
        asb.X(this.F, brb.G6, wqbVar);
        this.F.setText(nd6.M0(2131750172, null));
        this.E.addView(this.F, dve.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        asb.X(this.G, brb.y6, wqbVar);
        this.G.setText(nd6.M0(2131750173, null));
        this.E.addView(this.G, dve.t(-2, -2, 1, 0, 10, 0, 0));
        c61 c61Var = new c61(wqbVar, getContext(), true);
        this.H = c61Var;
        c61Var.i(nd6.M0(2131750174, null), false, true);
        this.E.addView(this.H, dve.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final qw8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                qw8 qw8Var = this.b;
                switch (b) {
                    case 0:
                        vza vzaVar = qw8Var.e;
                        if (vzaVar != null) {
                            if (!vzaVar.e || vzaVar.g != 783) {
                                vzaVar.g = 783;
                                vzaVar.e = true;
                                vzaVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        qw8Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, dve.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        waVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(xiaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(qw8 qw8Var, boolean z) {
        qw8Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        wa waVar;
        if (this.h != z) {
            this.h = z;
            xia xiaVar = this.a;
            xiaVar.q(xiaVar.g());
            int i = 0;
            while (true) {
                waVar = this.f;
                if (i >= waVar.getChildCount()) {
                    break;
                }
                View childAt = waVar.getChildAt(i);
                if (childAt instanceof lz4) {
                    ((lz4) childAt).e(z, true);
                }
                i++;
            }
            ncc nccVar = waVar.g3;
            if (nccVar != null) {
                nccVar.T();
            }
            if (z) {
                e S = LaunchActivity.S();
                if (S instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) S;
                    profileActivity.n3(false);
                    hm.c3(new fw8(profileActivity, (byte) 0));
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
        if (i == op7.H3 && objArr[1] == this.e) {
            f(true);
            if (this.e != null && isAttachedToWindow()) {
                wa waVar = this.f;
                if (waVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < waVar.getChildCount(); i3++) {
                        if (!(waVar.getChildAt(i3) instanceof xl4)) {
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
        vza vzaVar = this.e;
        if (vzaVar != null) {
            vzaVar.p();
        }
        setReordering(false);
    }

    public final void f(boolean z) {
        ncc nccVar;
        wa waVar = this.f;
        if (waVar != null && (nccVar = waVar.g3) != null) {
            boolean canScrollVertically = waVar.canScrollVertically(-1);
            nccVar.O(z);
            if (!canScrollVertically) {
                waVar.x0(0);
            }
        }
    }

    public final void g() {
        boolean z;
        xia xiaVar = this.a;
        if (xiaVar.M == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        wa waVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) waVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -xiaVar.M;
        if (i != i2 || marginLayoutParams.bottomMargin != (-xiaVar.N)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -xiaVar.N;
            waVar.setLayoutParams(marginLayoutParams);
        }
        waVar.setPadding(hm.L(9.0f), xiaVar.M + xiaVar.L, hm.L(9.0f), hm.L(86.0f) + xiaVar.N);
    }

    public float getTabsHeight() {
        wa waVar = this.f;
        float y = waVar.getY();
        for (int i = 0; i < waVar.getChildCount(); i++) {
            View childAt = waVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof lz4) {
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
        op7.f(this.b).b(this, op7.H3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        op7.f(this.b).n(this, op7.H3);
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
            waVar.x0(0);
        }
        this.a.p();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(hm.x1(i, hm.L(150.0f), hm.L(220.0f)));
        float R1 = hm.R1(0.6f, 1.0f, l);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setAlpha(l);
            this.s.setScaleX(R1);
            this.s.setScaleY(R1);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.E.setScaleX(R1);
            this.E.setScaleY(R1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}
