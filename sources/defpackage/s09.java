package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class s09 extends FrameLayout implements nt7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final b61 H;
    public ArrayList I;
    public boolean J;
    public final ana a;
    public final int b;
    public final hvb c;
    public boolean d;
    public f4b e;
    public final wa f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public s09(ana anaVar, int i, hvb hvbVar) {
        super(anaVar.getContext());
        this.n = pl.q.y;
        Context context = anaVar.getContext();
        this.a = anaVar;
        this.b = i;
        this.c = hvbVar;
        wa waVar = new wa(context, i, new zo8(this, (byte) 6), new l09(this), new l09(this), hvbVar, anaVar);
        this.f = waVar;
        waVar.g3.r = false;
        waVar.setSelectorType(9);
        waVar.setSelectorDrawableColor(0);
        waVar.setClipToPadding(false);
        waVar.setClipChildren(false);
        addView(waVar, j0f.e(-1, -1, 119));
        h();
        waVar.j(new ck1(this, anaVar, (byte) 8));
        o09 o09Var = new o09(anaVar);
        o09Var.m = false;
        o09Var.C = false;
        o09Var.o(j63.h);
        o09Var.n(350L);
        waVar.setItemAnimator(o09Var);
        new ty5(new p09(this, anaVar)).h(waVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (anaVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, j0f.e(-2, -2, 17));
            bf0 bf0Var = new bf0(getContext());
            bf0Var.setImageDrawable(new u89(2131624317, pl.M(120.0f), pl.M(120.0f)));
            this.s.addView(bf0Var, j0f.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(pl.o());
            jwb.X(this.w, lvb.G6, hvbVar);
            this.w.setText(ag6.M0(2131746343, null));
            this.s.addView(this.w, j0f.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = lvb.Fi;
            jwb.X(textView3, i2, hvbVar);
            this.x.setText(ag6.M0(2131746344, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final s09 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    s09 s09Var = this.b;
                    switch (b) {
                        case 0:
                            f4b f4bVar = s09Var.e;
                            if (f4bVar != null) {
                                if (!f4bVar.e || f4bVar.g != 783) {
                                    f4bVar.g = 783;
                                    f4bVar.e = true;
                                    f4bVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            s09Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(pl.M(10.0f), pl.M(4.0f), pl.M(10.0f), pl.M(4.0f));
            jwb.R(this.x, lvb.Y(lvb.p1(0.1f, lvb.v0(i2, hvbVar)), 4, 4), null, jwb.K(0.1f, i2), hvbVar);
            x6f.a(this.x);
            this.s.addView(this.x, j0f.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, j0f.e(-1, -1, 119));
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
        this.y.addView(this.E, j0f.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(pl.o());
        jwb.X(this.F, lvb.G6, hvbVar);
        this.F.setText(ag6.M0(2131750196, null));
        this.E.addView(this.F, j0f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        jwb.X(this.G, lvb.y6, hvbVar);
        this.G.setText(ag6.M0(2131750197, null));
        this.E.addView(this.G, j0f.t(-2, -2, 1, 0, 10, 0, 0));
        b61 b61Var = new b61(hvbVar, getContext(), true);
        this.H = b61Var;
        b61Var.i(ag6.M0(2131750198, null), false, true);
        this.E.addView(this.H, j0f.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final s09 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s09 s09Var = this.b;
                switch (b) {
                    case 0:
                        f4b f4bVar = s09Var.e;
                        if (f4bVar != null) {
                            if (!f4bVar.e || f4bVar.g != 783) {
                                f4bVar.g = 783;
                                f4bVar.e = true;
                                f4bVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        s09Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, j0f.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        waVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(anaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(s09 s09Var, boolean z) {
        s09Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        wa waVar;
        ArrayList arrayList;
        if (this.h != z) {
            this.h = z;
            if (z) {
                f4b f4bVar = this.e;
                if (f4bVar != null) {
                    arrayList = new ArrayList(f4bVar.l);
                } else {
                    arrayList = null;
                }
                this.I = arrayList;
            }
            ana anaVar = this.a;
            boolean h = anaVar.h();
            bqa bqaVar = anaVar.a0;
            bqaVar.setReorderSaveShown(h);
            bqaVar.L1(true);
            bqaVar.U0();
            int i = 0;
            while (true) {
                waVar = this.f;
                if (i >= waVar.getChildCount()) {
                    break;
                }
                View childAt = waVar.getChildAt(i);
                if (childAt instanceof k15) {
                    ((k15) childAt).e(z, true);
                }
                i++;
            }
            ahc ahcVar = waVar.g3;
            if (ahcVar != null) {
                ahcVar.T();
            }
        }
    }

    public final void b() {
        y09 y09Var;
        if (!this.h) {
            return;
        }
        f4b f4bVar = this.e;
        if (f4bVar != null && f4bVar.l(this.I)) {
            f4b f4bVar2 = this.e;
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = f4bVar2.l;
            f4bVar2.q = null;
            if (arrayList != null) {
                ArrayList arrayList3 = new ArrayList(arrayList2);
                ArrayList arrayList4 = new ArrayList(arrayList2.size());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList3.size()) {
                            break;
                        } else if (o4b.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
                            arrayList4.add((TL_stars.SavedStarGift) arrayList3.remove(i2));
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                arrayList4.addAll(arrayList3);
                arrayList2.clear();
                arrayList2.addAll(arrayList4);
            }
            boolean z = this.d;
            ana anaVar = this.a;
            if (z) {
                anaVar.e.o(this.e.d);
                anaVar.f(true);
            }
            e eVar = anaVar.a;
            if ((eVar instanceof ProfileActivity) && (y09Var = ((ProfileActivity) eVar).w0) != null) {
                y09Var.a();
            }
            ahc ahcVar = this.f.g3;
            if (ahcVar != null) {
                ahcVar.O(true);
            }
        }
        this.I = null;
        setReordering(false);
    }

    public final void c() {
        setReordering(true);
    }

    public final void d() {
        setReordering(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.J3 && objArr[1] == this.e) {
            g(true);
            if (this.e != null && isAttachedToWindow()) {
                wa waVar = this.f;
                if (waVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < waVar.getChildCount(); i3++) {
                        if (!(waVar.getChildAt(i3) instanceof vn4)) {
                        }
                    }
                    return;
                }
                this.e.a();
            }
        }
    }

    public final void e() {
        setReordering(true);
    }

    public final void f() {
        if (!this.h) {
            return;
        }
        f4b f4bVar = this.e;
        if (f4bVar != null) {
            ArrayList arrayList = this.I;
            f4bVar.q = null;
            if (arrayList == null || f4bVar.l(arrayList)) {
                f4bVar.q();
            }
        }
        this.I = null;
        setReordering(false);
    }

    public final void g(boolean z) {
        ahc ahcVar;
        wa waVar = this.f;
        if (waVar != null && (ahcVar = waVar.g3) != null) {
            boolean canScrollVertically = waVar.canScrollVertically(-1);
            ahcVar.O(z);
            if (!canScrollVertically) {
                waVar.z0(0);
            }
        }
    }

    public float getTabsHeight() {
        wa waVar = this.f;
        float y = waVar.getY();
        for (int i = 0; i < waVar.getChildCount(); i++) {
            View childAt = waVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof k15) {
                if (S == 0) {
                    return Math.max(0.0f, childAt.getY() + y);
                }
            } else if (S == 0) {
                return Math.max(0.0f, (childAt.getAlpha() * childAt.getHeight()) + childAt.getY() + y);
            }
        }
        return 0.0f;
    }

    public final void h() {
        boolean z;
        ana anaVar = this.a;
        if (anaVar.M == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        wa waVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) waVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -anaVar.M;
        if (i != i2 || marginLayoutParams.bottomMargin != (-anaVar.N)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -anaVar.N;
            waVar.setLayoutParams(marginLayoutParams);
        }
        waVar.setPadding(pl.M(9.0f), anaVar.M + anaVar.L, pl.M(9.0f), pl.M(86.0f) + anaVar.N);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.b).b(this, rt7.J3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.b).n(this, rt7.J3);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setVisibleHeight(this.n);
    }

    public void setHasTabs(boolean z) {
        if (this.J == z) {
            return;
        }
        this.J = z;
        wa waVar = this.f;
        boolean canScrollVertically = waVar.canScrollVertically(-1);
        waVar.g3.O(true);
        if (!canScrollVertically) {
            waVar.z0(0);
        }
        this.a.r();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(pl.z1(i, pl.M(150.0f), pl.M(220.0f)));
        float T1 = pl.T1(0.6f, 1.0f, l);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setAlpha(l);
            this.s.setScaleX(T1);
            this.s.setScaleY(T1);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.E.setScaleX(T1);
            this.E.setScaleY(T1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}
