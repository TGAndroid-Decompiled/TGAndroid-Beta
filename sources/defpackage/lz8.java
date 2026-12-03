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
public final class lz8 extends FrameLayout implements as7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final b61 H;
    public ArrayList I;
    public boolean J;
    public final sla a;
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

    public lz8(sla slaVar, int i, stb stbVar) {
        super(slaVar.getContext());
        this.n = pl.q.y;
        Context context = slaVar.getContext();
        this.a = slaVar;
        this.b = i;
        this.c = stbVar;
        wa waVar = new wa(context, i, new rn8(this, (byte) 5), new ez8(this), new ez8(this), stbVar, slaVar);
        this.f = waVar;
        waVar.g3.r = false;
        waVar.setSelectorType(9);
        waVar.setSelectorDrawableColor(0);
        waVar.setClipToPadding(false);
        waVar.setClipChildren(false);
        addView(waVar, sye.e(-1, -1, 119));
        h();
        waVar.j(new dk1(this, slaVar, (byte) 8));
        hz8 hz8Var = new hz8(slaVar);
        hz8Var.m = false;
        hz8Var.C = false;
        hz8Var.o(k63.h);
        hz8Var.n(350L);
        waVar.setItemAnimator(hz8Var);
        new jy5(new iz8(this, slaVar)).h(waVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (slaVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, sye.e(-2, -2, 17));
            bf0 bf0Var = new bf0(getContext());
            bf0Var.setImageDrawable(new l79(2131624317, pl.M(120.0f), pl.M(120.0f)));
            this.s.addView(bf0Var, sye.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(pl.o());
            uub.X(this.w, wtb.G6, stbVar);
            this.w.setText(qf6.M0(2131746383, null));
            this.s.addView(this.w, sye.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = wtb.Fi;
            uub.X(textView3, i2, stbVar);
            this.x.setText(qf6.M0(2131746384, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final lz8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    lz8 lz8Var = this.b;
                    switch (b) {
                        case 0:
                            t2b t2bVar = lz8Var.e;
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
                            lz8Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(pl.M(10.0f), pl.M(4.0f), pl.M(10.0f), pl.M(4.0f));
            uub.R(this.x, wtb.Y(wtb.p1(0.1f, wtb.v0(i2, stbVar)), 4, 4), null, uub.K(0.1f, i2), stbVar);
            d5f.a(this.x);
            this.s.addView(this.x, sye.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, sye.e(-1, -1, 119));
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
        this.y.addView(this.E, sye.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(pl.o());
        uub.X(this.F, wtb.G6, stbVar);
        this.F.setText(qf6.M0(2131750196, null));
        this.E.addView(this.F, sye.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        uub.X(this.G, wtb.y6, stbVar);
        this.G.setText(qf6.M0(2131750197, null));
        this.E.addView(this.G, sye.t(-2, -2, 1, 0, 10, 0, 0));
        b61 b61Var = new b61(stbVar, getContext(), true);
        this.H = b61Var;
        b61Var.i(qf6.M0(2131750198, null), false, true);
        this.E.addView(this.H, sye.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final lz8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                lz8 lz8Var = this.b;
                switch (b) {
                    case 0:
                        t2b t2bVar = lz8Var.e;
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
                        lz8Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, sye.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        waVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(slaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(lz8 lz8Var, boolean z) {
        lz8Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        wa waVar;
        ArrayList arrayList;
        if (this.h != z) {
            this.h = z;
            if (z) {
                t2b t2bVar = this.e;
                if (t2bVar != null) {
                    arrayList = new ArrayList(t2bVar.l);
                } else {
                    arrayList = null;
                }
                this.I = arrayList;
            }
            sla slaVar = this.a;
            boolean h = slaVar.h();
            uoa uoaVar = slaVar.a0;
            uoaVar.setReorderSaveShown(h);
            uoaVar.L1(true);
            uoaVar.U0();
            int i = 0;
            while (true) {
                waVar = this.f;
                if (i >= waVar.getChildCount()) {
                    break;
                }
                View childAt = waVar.getChildAt(i);
                if (childAt instanceof c15) {
                    ((c15) childAt).e(z, true);
                }
                i++;
            }
            lfc lfcVar = waVar.g3;
            if (lfcVar != null) {
                lfcVar.T();
            }
        }
    }

    public final void b() {
        rz8 rz8Var;
        if (!this.h) {
            return;
        }
        t2b t2bVar = this.e;
        if (t2bVar != null && t2bVar.l(this.I)) {
            t2b t2bVar2 = this.e;
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = t2bVar2.l;
            t2bVar2.q = null;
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
                        } else if (c3b.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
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
            sla slaVar = this.a;
            if (z) {
                slaVar.e.o(this.e.d);
                slaVar.f(true);
            }
            e eVar = slaVar.a;
            if ((eVar instanceof ProfileActivity) && (rz8Var = ((ProfileActivity) eVar).w0) != null) {
                rz8Var.a();
            }
            lfc lfcVar = this.f.g3;
            if (lfcVar != null) {
                lfcVar.O(true);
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
        if (i == es7.H3 && objArr[1] == this.e) {
            g(true);
            if (this.e != null && isAttachedToWindow()) {
                wa waVar = this.f;
                if (waVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < waVar.getChildCount(); i3++) {
                        if (!(waVar.getChildAt(i3) instanceof mn4)) {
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
        t2b t2bVar = this.e;
        if (t2bVar != null) {
            ArrayList arrayList = this.I;
            t2bVar.q = null;
            if (arrayList == null || t2bVar.l(arrayList)) {
                t2bVar.q();
            }
        }
        this.I = null;
        setReordering(false);
    }

    public final void g(boolean z) {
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

    public float getTabsHeight() {
        wa waVar = this.f;
        float y = waVar.getY();
        for (int i = 0; i < waVar.getChildCount(); i++) {
            View childAt = waVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof c15) {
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
        sla slaVar = this.a;
        if (slaVar.M == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        wa waVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) waVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -slaVar.M;
        if (i != i2 || marginLayoutParams.bottomMargin != (-slaVar.N)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -slaVar.N;
            waVar.setLayoutParams(marginLayoutParams);
        }
        waVar.setPadding(pl.M(9.0f), slaVar.M + slaVar.L, pl.M(9.0f), pl.M(86.0f) + slaVar.N);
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
