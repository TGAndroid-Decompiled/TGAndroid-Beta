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
public final class cz8 extends FrameLayout implements ss7 {
    public final LinearLayout H;
    public final TextView I;
    public final TextView J;
    public final k61 K;
    public ArrayList L;
    public boolean M;
    public final sja a;
    public final int b;
    public final wue c;
    public boolean d;
    public c0b e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public cz8(sja sjaVar, int i, wue wueVar) {
        super(sjaVar.getContext());
        this.n = pm.q.y;
        Context context = sjaVar.getContext();
        this.a = sjaVar;
        this.b = i;
        this.c = wueVar;
        za zaVar = new za(context, i, new un8(this, (byte) 6), new vy8(this), new vy8(this), wueVar, sjaVar);
        this.f = zaVar;
        zaVar.j3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, g2i.e(-1, -1, 119));
        h();
        zaVar.l(new ak1(this, sjaVar, (byte) 9));
        zy8 zy8Var = new zy8(sjaVar);
        zy8Var.m = false;
        zy8Var.C = false;
        zy8Var.o(t43.h);
        zy8Var.n(350L);
        zaVar.setItemAnimator(zy8Var);
        new cy5(new pi4(this, sjaVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (sjaVar.d == this.e) {
            this.y = null;
            this.I = null;
            this.J = null;
            this.K = null;
            this.H = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, g2i.e(-2, -2, 17));
            wf0 wf0Var = new wf0(getContext());
            wf0Var.setImageDrawable(new a79(2131624332, pm.M(120.0f), pm.M(120.0f)));
            this.s.addView(wf0Var, g2i.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(pm.o());
            bwe.X(this.w, ave.A6, wueVar);
            this.w.setText(rf6.M0(2131746200, null));
            this.s.addView(this.w, g2i.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = ave.xi;
            bwe.X(textView3, i2, wueVar);
            this.x.setText(rf6.M0(2131746201, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final cz8 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    cz8 cz8Var = this.b;
                    switch (b) {
                        case 0:
                            c0b c0bVar = cz8Var.e;
                            if (c0bVar != null) {
                                if (!c0bVar.e || c0bVar.g != 783) {
                                    c0bVar.g = 783;
                                    c0bVar.e = true;
                                    c0bVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            cz8Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(pm.M(10.0f), pm.M(4.0f), pm.M(10.0f), pm.M(4.0f));
            bwe.R(this.x, ave.W(ave.q1(0.1f, ave.u0(i2, wueVar)), 4, 4), null, bwe.K(0.1f, i2), wueVar);
            u8i.a(this.x);
            this.s.addView(this.x, g2i.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, g2i.e(-1, -1, 119));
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
        this.y.addView(this.H, g2i.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.I = textView4;
        textView4.setTextSize(1, 20.0f);
        this.I.setTypeface(pm.o());
        bwe.X(this.I, ave.A6, wueVar);
        this.I.setText(rf6.M0(2131750123, null));
        this.H.addView(this.I, g2i.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.J = textView5;
        textView5.setTextSize(1, 14.0f);
        bwe.X(this.J, ave.s6, wueVar);
        this.J.setText(rf6.M0(2131750124, null));
        this.H.addView(this.J, g2i.t(-2, -2, 1, 0, 10, 0, 0));
        k61 k61Var = new k61(wueVar, getContext(), true);
        this.K = k61Var;
        k61Var.i(rf6.M0(2131750125, null), false, true);
        this.H.addView(this.K, g2i.t(200, 44, 1, 0, 19, 0, 12));
        this.K.setOnClickListener(new View.OnClickListener(this) {
            public final cz8 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                cz8 cz8Var = this.b;
                switch (b) {
                    case 0:
                        c0b c0bVar = cz8Var.e;
                        if (c0bVar != null) {
                            if (!c0bVar.e || c0bVar.g != 783) {
                                c0bVar.g = 783;
                                c0bVar.e = true;
                                c0bVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        cz8Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, g2i.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        zaVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.H;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(sjaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(cz8 cz8Var, boolean z) {
        cz8Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        za zaVar;
        ArrayList arrayList;
        if (this.h != z) {
            this.h = z;
            if (z) {
                c0b c0bVar = this.e;
                if (c0bVar != null) {
                    arrayList = new ArrayList(c0bVar.l);
                } else {
                    arrayList = null;
                }
                this.L = arrayList;
            }
            sja sjaVar = this.a;
            boolean h = sjaVar.h();
            tla tlaVar = sjaVar.e0;
            tlaVar.setReorderSaveShown(h);
            tlaVar.M1(true);
            tlaVar.X0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof x15) {
                    ((x15) childAt).e(z, true);
                }
                i++;
            }
            kgf kgfVar = zaVar.j3;
            if (kgfVar != null) {
                kgfVar.T();
            }
        }
    }

    public final void b() {
        iz8 iz8Var;
        if (!this.h) {
            return;
        }
        c0b c0bVar = this.e;
        if (c0bVar != null && c0bVar.l(this.L)) {
            c0b c0bVar2 = this.e;
            ArrayList arrayList = this.L;
            ArrayList arrayList2 = c0bVar2.l;
            c0bVar2.q = null;
            if (arrayList != null) {
                ArrayList arrayList3 = new ArrayList(arrayList2);
                ArrayList arrayList4 = new ArrayList(arrayList2.size());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    etc etcVar = (etc) obj;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList3.size()) {
                            break;
                        } else if (l0b.h(etcVar, (etc) arrayList3.get(i2))) {
                            arrayList4.add((etc) arrayList3.remove(i2));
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
            sja sjaVar = this.a;
            if (z) {
                sjaVar.e.o(this.e.d);
                sjaVar.f(true);
            }
            e eVar = sjaVar.a;
            if ((eVar instanceof ProfileActivity) && (iz8Var = ((ProfileActivity) eVar).z0) != null) {
                iz8Var.c();
            }
            kgf kgfVar = this.f.j3;
            if (kgfVar != null) {
                kgfVar.O(true);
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
        if (i == ws7.M3 && objArr[1] == this.e) {
            g(true);
            if (this.e != null && isAttachedToWindow()) {
                za zaVar = this.f;
                if (zaVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                        if (!(zaVar.getChildAt(i3) instanceof zm4)) {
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
        c0b c0bVar = this.e;
        if (c0bVar != null) {
            ArrayList arrayList = this.L;
            c0bVar.q = null;
            if (arrayList == null || c0bVar.l(arrayList)) {
                c0bVar.q();
            }
        }
        this.L = null;
        setReordering(false);
    }

    public final void g(boolean z) {
        kgf kgfVar;
        za zaVar = this.f;
        if (zaVar != null && (kgfVar = zaVar.j3) != null) {
            boolean canScrollVertically = zaVar.canScrollVertically(-1);
            kgfVar.O(z);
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
            if (childAt instanceof x15) {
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
        sja sjaVar = this.a;
        if (sjaVar.Q == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -sjaVar.Q;
        if (i != i2 || marginLayoutParams.bottomMargin != (-sjaVar.R)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -sjaVar.R;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(pm.M(9.0f), sjaVar.Q + sjaVar.P, pm.M(9.0f), pm.M(86.0f) + sjaVar.R);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.b).b(this, ws7.M3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.b).n(this, ws7.M3);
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
        zaVar.j3.O(true);
        if (!canScrollVertically) {
            zaVar.B0(0);
        }
        this.a.s();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(pm.B1(i, pm.M(150.0f), pm.M(220.0f)));
        float V1 = pm.V1(0.6f, 1.0f, l);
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
