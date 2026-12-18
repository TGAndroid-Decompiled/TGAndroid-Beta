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
public final class aa9 extends FrameLayout implements r18 {
    public final LinearLayout H;
    public final TextView I;
    public final TextView J;
    public final f71 K;
    public ArrayList L;
    public boolean M;
    public final mxa a;
    public final int b;
    public final f6c c;
    public boolean d;
    public reb e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public aa9(mxa mxaVar, int i, f6c f6cVar) {
        super(mxaVar.getContext());
        this.n = cm.q.y;
        Context context = mxaVar.getContext();
        this.a = mxaVar;
        this.b = i;
        this.c = f6cVar;
        za zaVar = new za(context, i, new zx8(this, (byte) 6), new t99(this), new t99(this), f6cVar, mxaVar);
        this.f = zaVar;
        zaVar.k3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, zdf.e(-1, -1, 119));
        h();
        zaVar.l(new kl1(this, mxaVar, (byte) 8));
        w99 w99Var = new w99(mxaVar);
        w99Var.m = false;
        w99Var.C = false;
        w99Var.o(i83.h);
        w99Var.n(350L);
        zaVar.setItemAnimator(w99Var);
        new e66(new x99(this, mxaVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (mxaVar.d == this.e) {
            this.y = null;
            this.I = null;
            this.J = null;
            this.K = null;
            this.H = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, zdf.e(-2, -2, 17));
            xf0 xf0Var = new xf0(getContext());
            xf0Var.setImageDrawable(new bi9(2131624331, cm.M(120.0f), cm.M(120.0f)));
            this.s.addView(xf0Var, zdf.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(cm.o());
            m7c.X(this.w, j6c.A6, f6cVar);
            this.w.setText(on6.M0(2131746275, null));
            this.s.addView(this.w, zdf.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = j6c.xi;
            m7c.X(textView3, i2, f6cVar);
            this.x.setText(on6.M0(2131746276, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final aa9 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    aa9 aa9Var = this.b;
                    switch (b) {
                        case 0:
                            reb rebVar = aa9Var.e;
                            if (rebVar != null) {
                                if (!rebVar.e || rebVar.g != 783) {
                                    rebVar.g = 783;
                                    rebVar.e = true;
                                    rebVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            aa9Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(cm.M(10.0f), cm.M(4.0f), cm.M(10.0f), cm.M(4.0f));
            m7c.R(this.x, j6c.V(j6c.p1(0.1f, j6c.u0(i2, f6cVar)), 4, 4), null, m7c.K(0.1f, i2), f6cVar);
            nkf.a(this.x);
            this.s.addView(this.x, zdf.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, zdf.e(-1, -1, 119));
            zaVar.setEmptyView(this.r);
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
        this.y.addView(this.H, zdf.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.I = textView4;
        textView4.setTextSize(1, 20.0f);
        this.I.setTypeface(cm.o());
        m7c.X(this.I, j6c.A6, f6cVar);
        this.I.setText(on6.M0(2131750170, null));
        this.H.addView(this.I, zdf.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.J = textView5;
        textView5.setTextSize(1, 14.0f);
        m7c.X(this.J, j6c.s6, f6cVar);
        this.J.setText(on6.M0(2131750171, null));
        this.H.addView(this.J, zdf.t(-2, -2, 1, 0, 10, 0, 0));
        f71 f71Var = new f71(f6cVar, getContext(), true);
        this.K = f71Var;
        f71Var.i(on6.M0(2131750172, null), false, true);
        this.H.addView(this.K, zdf.t(200, 44, 1, 0, 19, 0, 12));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final aa9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                aa9 aa9Var = this.b;
                switch (b) {
                    case 0:
                        reb rebVar = aa9Var.e;
                        if (rebVar != null) {
                            if (!rebVar.e || rebVar.g != 783) {
                                rebVar.g = 783;
                                rebVar.e = true;
                                rebVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        aa9Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, zdf.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        zaVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.H;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(mxaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(aa9 aa9Var, boolean z) {
        aa9Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        za zaVar;
        ArrayList arrayList;
        if (this.h != z) {
            this.h = z;
            if (z) {
                reb rebVar = this.e;
                if (rebVar != null) {
                    arrayList = new ArrayList(rebVar.l);
                } else {
                    arrayList = null;
                }
                this.L = arrayList;
            }
            mxa mxaVar = this.a;
            boolean h = mxaVar.h();
            m0b m0bVar = mxaVar.e0;
            m0bVar.setReorderSaveShown(h);
            m0bVar.K1(true);
            m0bVar.V0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof o75) {
                    ((o75) childAt).e(z, true);
                }
                i++;
            }
            ksc kscVar = zaVar.k3;
            if (kscVar != null) {
                kscVar.T();
            }
        }
    }

    public final void b() {
        ga9 ga9Var;
        if (!this.h) {
            return;
        }
        reb rebVar = this.e;
        if (rebVar != null && rebVar.l(this.L)) {
            reb rebVar2 = this.e;
            ArrayList arrayList = this.L;
            ArrayList arrayList2 = rebVar2.l;
            rebVar2.q = null;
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
                        } else if (afb.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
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
            mxa mxaVar = this.a;
            if (z) {
                mxaVar.e.o(this.e.d);
                mxaVar.f(true);
            }
            e eVar = mxaVar.a;
            if ((eVar instanceof ProfileActivity) && (ga9Var = ((ProfileActivity) eVar).z0) != null) {
                ga9Var.c();
            }
            ksc kscVar = this.f.k3;
            if (kscVar != null) {
                kscVar.O(true);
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
        if (i == v18.J3 && objArr[1] == this.e) {
            g(true);
            if (this.e != null && isAttachedToWindow()) {
                za zaVar = this.f;
                if (zaVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                        if (!(zaVar.getChildAt(i3) instanceof js4)) {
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
        reb rebVar = this.e;
        if (rebVar != null) {
            ArrayList arrayList = this.L;
            rebVar.q = null;
            if (arrayList == null || rebVar.l(arrayList)) {
                rebVar.q();
            }
        }
        this.L = null;
        setReordering(false);
    }

    public final void g(boolean z) {
        ksc kscVar;
        za zaVar = this.f;
        if (zaVar != null && (kscVar = zaVar.k3) != null) {
            boolean canScrollVertically = zaVar.canScrollVertically(-1);
            kscVar.O(z);
            if (!canScrollVertically) {
                zaVar.B0(0);
            }
        }
    }

    public float getTabsHeight() {
        za zaVar = this.f;
        float y = zaVar.getY();
        for (int i = 0; i < zaVar.getChildCount(); i++) {
            View childAt = zaVar.getChildAt(i);
            int U = RecyclerView.U(childAt);
            if (childAt instanceof o75) {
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
        mxa mxaVar = this.a;
        if (mxaVar.Q == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -mxaVar.Q;
        if (i != i2 || marginLayoutParams.bottomMargin != (-mxaVar.R)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -mxaVar.R;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(cm.M(9.0f), mxaVar.Q + mxaVar.P, cm.M(9.0f), cm.M(86.0f) + mxaVar.R);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v18.f(this.b).b(this, v18.J3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v18.f(this.b).n(this, v18.J3);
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
        za zaVar = this.f;
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        zaVar.k3.O(true);
        if (!canScrollVertically) {
            zaVar.B0(0);
        }
        this.a.s();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(cm.A1(i, cm.M(150.0f), cm.M(220.0f)));
        float U1 = cm.U1(0.6f, 1.0f, l);
        LinearLayout linearLayout = this.s;
        if (linearLayout != null) {
            linearLayout.setAlpha(l);
            this.s.setScaleX(U1);
            this.s.setScaleY(U1);
        }
        FrameLayout frameLayout = this.r;
        if (frameLayout != null) {
            frameLayout.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
        LinearLayout linearLayout2 = this.H;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.H.setScaleX(U1);
            this.H.setScaleY(U1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}
