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
public final class b19 extends FrameLayout implements ut7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final g61 H;
    public ArrayList I;
    public boolean J;
    public final mna a;
    public final int b;
    public final nvb c;
    public boolean d;
    public o4b e;
    public final ya f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public b19(mna mnaVar, int i, nvb nvbVar) {
        super(mnaVar.getContext());
        this.n = ul.q.y;
        Context context = mnaVar.getContext();
        this.a = mnaVar;
        this.b = i;
        this.c = nvbVar;
        ya yaVar = new ya(context, i, new hp8(this, (byte) 6), new u09(this), new u09(this), nvbVar, mnaVar);
        this.f = yaVar;
        yaVar.h3.r = false;
        yaVar.setSelectorType(9);
        yaVar.setSelectorDrawableColor(0);
        yaVar.setClipToPadding(false);
        yaVar.setClipChildren(false);
        addView(yaVar, n0f.e(-1, -1, 119));
        h();
        yaVar.j(new ik1(this, mnaVar, (byte) 8));
        x09 x09Var = new x09(mnaVar);
        x09Var.m = false;
        x09Var.C = false;
        x09Var.o(n63.h);
        x09Var.n(350L);
        yaVar.setItemAnimator(x09Var);
        new yy5(new y09(this, mnaVar)).h(yaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (mnaVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, n0f.e(-2, -2, 17));
            gf0 gf0Var = new gf0(getContext());
            gf0Var.setImageDrawable(new d99(2131624318, ul.M(120.0f), ul.M(120.0f)));
            this.s.addView(gf0Var, n0f.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(ul.o());
            qwb.X(this.w, svb.G6, nvbVar);
            this.w.setText(fg6.M0(2131746344, null));
            this.s.addView(this.w, n0f.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = svb.Di;
            qwb.X(textView3, i2, nvbVar);
            this.x.setText(fg6.M0(2131746345, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final b19 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    b19 b19Var = this.b;
                    switch (b) {
                        case 0:
                            o4b o4bVar = b19Var.e;
                            if (o4bVar != null) {
                                if (!o4bVar.e || o4bVar.g != 783) {
                                    o4bVar.g = 783;
                                    o4bVar.e = true;
                                    o4bVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            b19Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(ul.M(10.0f), ul.M(4.0f), ul.M(10.0f), ul.M(4.0f));
            qwb.R(this.x, svb.Y(svb.r1(0.1f, svb.w0(i2, nvbVar)), 4, 4), null, qwb.K(0.1f, i2), nvbVar);
            b7f.a(this.x);
            this.s.addView(this.x, n0f.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, n0f.e(-1, -1, 119));
            yaVar.setEmptyView(this.r);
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
        this.y.addView(this.E, n0f.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(ul.o());
        qwb.X(this.F, svb.G6, nvbVar);
        this.F.setText(fg6.M0(2131750197, null));
        this.E.addView(this.F, n0f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        qwb.X(this.G, svb.y6, nvbVar);
        this.G.setText(fg6.M0(2131750198, null));
        this.E.addView(this.G, n0f.t(-2, -2, 1, 0, 10, 0, 0));
        g61 g61Var = new g61(nvbVar, getContext(), true);
        this.H = g61Var;
        g61Var.i(fg6.M0(2131750199, null), false, true);
        this.E.addView(this.H, n0f.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final b19 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                b19 b19Var = this.b;
                switch (b) {
                    case 0:
                        o4b o4bVar = b19Var.e;
                        if (o4bVar != null) {
                            if (!o4bVar.e || o4bVar.g != 783) {
                                o4bVar.g = 783;
                                o4bVar.e = true;
                                o4bVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        b19Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, n0f.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        yaVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(mnaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(b19 b19Var, boolean z) {
        b19Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        ya yaVar;
        ArrayList arrayList;
        if (this.h != z) {
            this.h = z;
            if (z) {
                o4b o4bVar = this.e;
                if (o4bVar != null) {
                    arrayList = new ArrayList(o4bVar.l);
                } else {
                    arrayList = null;
                }
                this.I = arrayList;
            }
            mna mnaVar = this.a;
            boolean h = mnaVar.h();
            oqa oqaVar = mnaVar.b0;
            oqaVar.setReorderSaveShown(h);
            oqaVar.L1(true);
            oqaVar.U0();
            int i = 0;
            while (true) {
                yaVar = this.f;
                if (i >= yaVar.getChildCount()) {
                    break;
                }
                View childAt = yaVar.getChildAt(i);
                if (childAt instanceof q15) {
                    ((q15) childAt).e(z, true);
                }
                i++;
            }
            hhc hhcVar = yaVar.h3;
            if (hhcVar != null) {
                hhcVar.T();
            }
        }
    }

    public final void b() {
        h19 h19Var;
        if (!this.h) {
            return;
        }
        o4b o4bVar = this.e;
        if (o4bVar != null && o4bVar.l(this.I)) {
            o4b o4bVar2 = this.e;
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = o4bVar2.l;
            o4bVar2.q = null;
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
                        } else if (x4b.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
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
            mna mnaVar = this.a;
            if (z) {
                mnaVar.e.o(this.e.d);
                mnaVar.f(true);
            }
            e eVar = mnaVar.a;
            if ((eVar instanceof ProfileActivity) && (h19Var = ((ProfileActivity) eVar).w0) != null) {
                h19Var.c();
            }
            hhc hhcVar = this.f.h3;
            if (hhcVar != null) {
                hhcVar.O(true);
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
        if (i == yt7.J3 && objArr[1] == this.e) {
            g(true);
            if (this.e != null && isAttachedToWindow()) {
                ya yaVar = this.f;
                if (yaVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < yaVar.getChildCount(); i3++) {
                        if (!(yaVar.getChildAt(i3) instanceof wn4)) {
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
        o4b o4bVar = this.e;
        if (o4bVar != null) {
            ArrayList arrayList = this.I;
            o4bVar.q = null;
            if (arrayList == null || o4bVar.l(arrayList)) {
                o4bVar.q();
            }
        }
        this.I = null;
        setReordering(false);
    }

    public final void g(boolean z) {
        hhc hhcVar;
        ya yaVar = this.f;
        if (yaVar != null && (hhcVar = yaVar.h3) != null) {
            boolean canScrollVertically = yaVar.canScrollVertically(-1);
            hhcVar.O(z);
            if (!canScrollVertically) {
                yaVar.z0(0);
            }
        }
    }

    public float getTabsHeight() {
        ya yaVar = this.f;
        float y = yaVar.getY();
        for (int i = 0; i < yaVar.getChildCount(); i++) {
            View childAt = yaVar.getChildAt(i);
            int S = RecyclerView.S(childAt);
            if (childAt instanceof q15) {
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
        mna mnaVar = this.a;
        if (mnaVar.N == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        ya yaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) yaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -mnaVar.N;
        if (i != i2 || marginLayoutParams.bottomMargin != (-mnaVar.O)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -mnaVar.O;
            yaVar.setLayoutParams(marginLayoutParams);
        }
        yaVar.setPadding(ul.M(9.0f), mnaVar.N + mnaVar.M, ul.M(9.0f), ul.M(86.0f) + mnaVar.O);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yt7.f(this.b).b(this, yt7.J3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.b).n(this, yt7.J3);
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
        ya yaVar = this.f;
        boolean canScrollVertically = yaVar.canScrollVertically(-1);
        yaVar.h3.O(true);
        if (!canScrollVertically) {
            yaVar.z0(0);
        }
        this.a.s();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(ul.z1(i, ul.M(150.0f), ul.M(220.0f)));
        float T1 = ul.T1(0.6f, 1.0f, l);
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
