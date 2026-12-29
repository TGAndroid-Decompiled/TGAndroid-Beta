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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class i49 extends FrameLayout implements ax7 {
    public final LinearLayout H;
    public final TextView I;
    public final TextView J;
    public final w61 K;
    public ArrayList L;
    public boolean M;
    public final eqa a;
    public final int b;
    public final ule c;
    public boolean d;
    public y6b e;
    public final xa f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public i49(eqa eqaVar, int i, ule uleVar) {
        super(eqaVar.getContext());
        this.n = nm.q.y;
        Context context = eqaVar.getContext();
        this.a = eqaVar;
        this.b = i;
        this.c = uleVar;
        xa xaVar = new xa(context, i, new ps8(this, (byte) 6), new b49(this), new b49(this), uleVar, eqaVar);
        this.f = xaVar;
        xaVar.j3.r = false;
        xaVar.setSelectorType(9);
        xaVar.setSelectorDrawableColor(0);
        xaVar.setClipToPadding(false);
        xaVar.setClipChildren(false);
        addView(xaVar, euh.e(-1, -1, 119));
        h();
        xaVar.l(new sk1(this, eqaVar, (byte) 9));
        f49 f49Var = new f49(eqaVar);
        f49Var.m = false;
        f49Var.C = false;
        f49Var.o(i63.h);
        f49Var.n(350L);
        xaVar.setItemAnimator(f49Var);
        new n16(new bl4(this, eqaVar)).h(xaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (eqaVar.d == this.e) {
            this.y = null;
            this.I = null;
            this.J = null;
            this.K = null;
            this.H = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, euh.e(-2, -2, 17));
            cg0 cg0Var = new cg0(getContext());
            cg0Var.setImageDrawable(new ic9(2131624332, nm.M(120.0f), nm.M(120.0f)));
            this.s.addView(cg0Var, euh.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(nm.o());
            ane.X(this.w, yle.A6, uleVar);
            this.w.setText(fj6.M0(2131746200, null));
            this.s.addView(this.w, euh.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = yle.xi;
            ane.X(textView3, i2, uleVar);
            this.x.setText(fj6.M0(2131746201, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final i49 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    i49 i49Var = this.b;
                    switch (b) {
                        case 0:
                            y6b y6bVar = i49Var.e;
                            if (y6bVar != null) {
                                if (!y6bVar.e || y6bVar.g != 783) {
                                    y6bVar.g = 783;
                                    y6bVar.e = true;
                                    y6bVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            i49Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(nm.M(10.0f), nm.M(4.0f), nm.M(10.0f), nm.M(4.0f));
            ane.R(this.x, yle.W(yle.q1(0.1f, yle.u0(i2, uleVar)), 4, 4), null, ane.K(0.1f, i2), uleVar);
            u0i.a(this.x);
            this.s.addView(this.x, euh.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, euh.e(-1, -1, 119));
            xaVar.setEmptyView(this.r);
            return;
        }
        this.r = null;
        this.w = null;
        this.x = null;
        this.s = null;
        this.y = new FrameLayout(getContext());
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        this.H = linearLayout2;
        linearLayout2.setOrientation(1);
        this.y.addView(this.H, euh.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.I = textView4;
        textView4.setTextSize(1, 20.0f);
        this.I.setTypeface(nm.o());
        ane.X(this.I, yle.A6, uleVar);
        this.I.setText(fj6.M0(2131750123, null));
        this.H.addView(this.I, euh.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.J = textView5;
        textView5.setTextSize(1, 14.0f);
        ane.X(this.J, yle.s6, uleVar);
        this.J.setText(fj6.M0(2131750124, null));
        this.H.addView(this.J, euh.t(-2, -2, 1, 0, 10, 0, 0));
        w61 w61Var = new w61(uleVar, getContext(), true);
        this.K = w61Var;
        w61Var.i(fj6.M0(2131750125, null), false, true);
        this.H.addView(this.K, euh.t(200, 44, 1, 0, 19, 0, 12));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final i49 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                i49 i49Var = this.b;
                switch (b) {
                    case 0:
                        y6b y6bVar = i49Var.e;
                        if (y6bVar != null) {
                            if (!y6bVar.e || y6bVar.g != 783) {
                                y6bVar.g = 783;
                                y6bVar.e = true;
                                y6bVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        i49Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, euh.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        xaVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.H;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(eqaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(i49 i49Var, boolean z) {
        i49Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        xa xaVar;
        ArrayList arrayList;
        if (this.h != z) {
            this.h = z;
            if (z) {
                y6b y6bVar = this.e;
                if (y6bVar != null) {
                    arrayList = new ArrayList(y6bVar.l);
                } else {
                    arrayList = null;
                }
                this.L = arrayList;
            }
            eqa eqaVar = this.a;
            boolean h = eqaVar.h();
            nsa nsaVar = eqaVar.e0;
            nsaVar.setReorderSaveShown(h);
            nsaVar.M1(true);
            nsaVar.X0();
            int i = 0;
            while (true) {
                xaVar = this.f;
                if (i >= xaVar.getChildCount()) {
                    break;
                }
                View childAt = xaVar.getChildAt(i);
                if (childAt instanceof q45) {
                    ((q45) childAt).e(z, true);
                }
                i++;
            }
            f8f f8fVar = xaVar.j3;
            if (f8fVar != null) {
                f8fVar.T();
            }
        }
    }

    public final void b() {
        o49 o49Var;
        if (!this.h) {
            return;
        }
        y6b y6bVar = this.e;
        if (y6bVar != null && y6bVar.l(this.L)) {
            y6b y6bVar2 = this.e;
            ArrayList arrayList = this.L;
            ArrayList arrayList2 = y6bVar2.l;
            y6bVar2.q = null;
            if (arrayList != null) {
                ArrayList arrayList3 = new ArrayList(arrayList2);
                ArrayList arrayList4 = new ArrayList(arrayList2.size());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    voc vocVar = (voc) obj;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList3.size()) {
                            break;
                        } else if (h7b.h(vocVar, (voc) arrayList3.get(i2))) {
                            arrayList4.add((voc) arrayList3.remove(i2));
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
            eqa eqaVar = this.a;
            if (z) {
                eqaVar.e.o(this.e.d);
                eqaVar.f(true);
            }
            e eVar = eqaVar.a;
            if ((eVar instanceof ProfileActivity) && (o49Var = ((ProfileActivity) eVar).z0) != null) {
                o49Var.c();
            }
            f8f f8fVar = this.f.j3;
            if (f8fVar != null) {
                f8fVar.O(true);
            }
        }
        this.L = null;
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
        if (i == ex7.M3 && objArr[1] == this.e) {
            g(true);
            if (this.e != null && isAttachedToWindow()) {
                xa xaVar = this.f;
                if (xaVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < xaVar.getChildCount(); i3++) {
                        if (!(xaVar.getChildAt(i3) instanceof lp4)) {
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
        y6b y6bVar = this.e;
        if (y6bVar != null) {
            ArrayList arrayList = this.L;
            y6bVar.q = null;
            if (arrayList == null || y6bVar.l(arrayList)) {
                y6bVar.q();
            }
        }
        this.L = null;
        setReordering(false);
    }

    public final void g(boolean z) {
        f8f f8fVar;
        xa xaVar = this.f;
        if (xaVar != null && (f8fVar = xaVar.j3) != null) {
            boolean canScrollVertically = xaVar.canScrollVertically(-1);
            f8fVar.O(z);
            if (!canScrollVertically) {
                xaVar.B0(0);
            }
        }
    }

    public float getTabsHeight() {
        xa xaVar = this.f;
        float y = xaVar.getY();
        for (int i = 0; i < xaVar.getChildCount(); i++) {
            View childAt = xaVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (childAt instanceof q45) {
                if (U == 0) {
                    return Math.max(0.0f, childAt.getY() + y);
                }
            } else if (U == 0) {
                return Math.max(0.0f, (childAt.getAlpha() * childAt.getHeight()) + childAt.getY() + y);
            }
        }
        return 0.0f;
    }

    public final void h() {
        boolean z;
        eqa eqaVar = this.a;
        if (eqaVar.Q == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        xa xaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) xaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -eqaVar.Q;
        if (i != i2 || marginLayoutParams.bottomMargin != (-eqaVar.R)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -eqaVar.R;
            xaVar.setLayoutParams(marginLayoutParams);
        }
        xaVar.setPadding(nm.M(9.0f), eqaVar.Q + eqaVar.P, nm.M(9.0f), nm.M(86.0f) + eqaVar.R);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.b).b(this, ex7.M3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.b).n(this, ex7.M3);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        setVisibleHeight(this.n);
    }

    public void setHasTabs(boolean z) {
        if (this.M == z) {
            return;
        }
        this.M = z;
        xa xaVar = this.f;
        boolean canScrollVertically = xaVar.canScrollVertically(-1);
        xaVar.j3.O(true);
        if (!canScrollVertically) {
            xaVar.B0(0);
        }
        this.a.s();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(nm.B1(i, nm.M(150.0f), nm.M(220.0f)));
        float V1 = nm.V1(0.6f, 1.0f, l);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setAlpha(l);
            this.s.setScaleX(V1);
            this.s.setScaleY(V1);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
        LinearLayout linearLayout2 = this.H;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.H.setScaleX(V1);
            this.H.setScaleY(V1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}
