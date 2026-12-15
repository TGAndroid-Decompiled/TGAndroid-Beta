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
public final class c39 extends FrameLayout implements kv7 {
    public final LinearLayout E;
    public final TextView F;
    public final TextView G;
    public final o61 H;
    public ArrayList I;
    public boolean J;
    public final ipa a;
    public final int b;
    public final rxb c;
    public boolean d;
    public r6b e;
    public final za f;
    public boolean h;
    public int n;
    public final FrameLayout r;
    public final LinearLayout s;
    public final TextView w;
    public final TextView x;
    public final FrameLayout y;

    public c39(ipa ipaVar, int i, rxb rxbVar) {
        super(ipaVar.getContext());
        this.n = bm.q.y;
        Context context = ipaVar.getContext();
        this.a = ipaVar;
        this.b = i;
        this.c = rxbVar;
        za zaVar = new za(context, i, new cr8(this, (byte) 6), new v29(this), new v29(this), rxbVar, ipaVar);
        this.f = zaVar;
        zaVar.h3.r = false;
        zaVar.setSelectorType(9);
        zaVar.setSelectorDrawableColor(0);
        zaVar.setClipToPadding(false);
        zaVar.setClipChildren(false);
        addView(zaVar, x2f.e(-1, -1, 119));
        h();
        zaVar.k(new ok1(this, ipaVar, (byte) 8));
        y29 y29Var = new y29(ipaVar);
        y29Var.m = false;
        y29Var.C = false;
        y29Var.o(f73.h);
        y29Var.n(350L);
        zaVar.setItemAnimator(y29Var);
        new w06(new z29(this, ipaVar)).h(zaVar);
        View view = this.r;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.y;
        if (view2 != null) {
            removeView(view2);
        }
        if (ipaVar.d == this.e) {
            this.y = null;
            this.F = null;
            this.G = null;
            this.H = null;
            this.E = null;
            this.r = new FrameLayout(getContext());
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.s = linearLayout;
            linearLayout.setOrientation(1);
            this.r.addView(this.s, x2f.e(-2, -2, 17));
            mf0 mf0Var = new mf0(getContext());
            mf0Var.setImageDrawable(new ab9(2131624318, bm.M(120.0f), bm.M(120.0f)));
            this.s.addView(mf0Var, x2f.t(120, 120, 1, 0, 0, 0, 0));
            TextView textView = new TextView(getContext());
            this.w = textView;
            textView.setTextSize(1, 17.0f);
            this.w.setTypeface(bm.o());
            xyb.X(this.w, vxb.A6, rxbVar);
            this.w.setText(fi6.M0(2131746311, null));
            this.s.addView(this.w, x2f.t(-2, -2, 1, 0, 12, 0, 0));
            TextView textView2 = new TextView(getContext());
            this.x = textView2;
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.x;
            int i2 = vxb.xi;
            xyb.X(textView3, i2, rxbVar);
            this.x.setText(fi6.M0(2131746312, null));
            this.x.setOnClickListener(new View.OnClickListener(this) {
                public final c39 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view3) {
                    byte b = r2;
                    c39 c39Var = this.b;
                    switch (b) {
                        case 0:
                            r6b r6bVar = c39Var.e;
                            if (r6bVar != null) {
                                if (!r6bVar.e || r6bVar.g != 783) {
                                    r6bVar.g = 783;
                                    r6bVar.e = true;
                                    r6bVar.k(true);
                                    return;
                                }
                                return;
                            }
                            return;
                        default:
                            c39Var.a.a();
                            return;
                    }
                }
            });
            this.x.setPadding(bm.M(10.0f), bm.M(4.0f), bm.M(10.0f), bm.M(4.0f));
            xyb.R(this.x, vxb.V(vxb.p1(0.1f, vxb.u0(i2, rxbVar)), 4, 4), null, xyb.K(0.1f, i2), rxbVar);
            h9f.a(this.x);
            this.s.addView(this.x, x2f.t(-2, -2, 1, 0, 8, 0, 0));
            addView(this.r, x2f.e(-1, -1, 119));
            zaVar.setEmptyView(this.r);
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
        this.y.addView(this.E, x2f.e(-2, -2, 17));
        TextView textView4 = new TextView(getContext());
        this.F = textView4;
        textView4.setTextSize(1, 20.0f);
        this.F.setTypeface(bm.o());
        xyb.X(this.F, vxb.A6, rxbVar);
        this.F.setText(fi6.M0(2131750194, null));
        this.E.addView(this.F, x2f.t(-2, -2, 1, 0, 0, 0, 0));
        TextView textView5 = new TextView(getContext());
        this.G = textView5;
        textView5.setTextSize(1, 14.0f);
        xyb.X(this.G, vxb.s6, rxbVar);
        this.G.setText(fi6.M0(2131750195, null));
        this.E.addView(this.G, x2f.t(-2, -2, 1, 0, 10, 0, 0));
        o61 o61Var = new o61(rxbVar, getContext(), true);
        this.H = o61Var;
        o61Var.i(fi6.M0(2131750196, null), false, true);
        this.E.addView(this.H, x2f.t(200, 44, 1, 0, 19, 0, 12));
        this.H.setOnClickListener(new View.OnClickListener(this) {
            public final c39 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view3) {
                byte b = r2;
                c39 c39Var = this.b;
                switch (b) {
                    case 0:
                        r6b r6bVar = c39Var.e;
                        if (r6bVar != null) {
                            if (!r6bVar.e || r6bVar.g != 783) {
                                r6bVar.g = 783;
                                r6bVar.e = true;
                                r6bVar.k(true);
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        c39Var.a.a();
                        return;
                }
            }
        });
        addView(this.y, x2f.d(-1, -1.0f, 119, 0.0f, -12.0f, 0.0f, 0.0f));
        zaVar.setEmptyView(this.y);
        LinearLayout linearLayout3 = this.E;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(ipaVar.e.h() ? 0 : 8);
        }
    }

    public static void a(c39 c39Var, boolean z) {
        c39Var.setReordering(z);
    }

    public void setReordering(boolean z) {
        za zaVar;
        ArrayList arrayList;
        if (this.h != z) {
            this.h = z;
            if (z) {
                r6b r6bVar = this.e;
                if (r6bVar != null) {
                    arrayList = new ArrayList(r6bVar.l);
                } else {
                    arrayList = null;
                }
                this.I = arrayList;
            }
            ipa ipaVar = this.a;
            boolean h = ipaVar.h();
            nsa nsaVar = ipaVar.b0;
            nsaVar.setReorderSaveShown(h);
            nsaVar.L1(true);
            nsaVar.U0();
            int i = 0;
            while (true) {
                zaVar = this.f;
                if (i >= zaVar.getChildCount()) {
                    break;
                }
                View childAt = zaVar.getChildAt(i);
                if (childAt instanceof h35) {
                    ((h35) childAt).e(z, true);
                }
                i++;
            }
            kjc kjcVar = zaVar.h3;
            if (kjcVar != null) {
                kjcVar.T();
            }
        }
    }

    public final void b() {
        i39 i39Var;
        if (!this.h) {
            return;
        }
        r6b r6bVar = this.e;
        if (r6bVar != null && r6bVar.l(this.I)) {
            r6b r6bVar2 = this.e;
            ArrayList arrayList = this.I;
            ArrayList arrayList2 = r6bVar2.l;
            r6bVar2.q = null;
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
                        } else if (a7b.h(savedStarGift, (TL_stars.SavedStarGift) arrayList3.get(i2))) {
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
            ipa ipaVar = this.a;
            if (z) {
                ipaVar.e.o(this.e.d);
                ipaVar.f(true);
            }
            e eVar = ipaVar.a;
            if ((eVar instanceof ProfileActivity) && (i39Var = ((ProfileActivity) eVar).w0) != null) {
                i39Var.c();
            }
            kjc kjcVar = this.f.h3;
            if (kjcVar != null) {
                kjcVar.O(true);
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
        if (i == ov7.J3 && objArr[1] == this.e) {
            g(true);
            if (this.e != null && isAttachedToWindow()) {
                za zaVar = this.f;
                if (zaVar.canScrollVertically(1)) {
                    for (int i3 = 0; i3 < zaVar.getChildCount(); i3++) {
                        if (!(zaVar.getChildAt(i3) instanceof oo4)) {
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
        r6b r6bVar = this.e;
        if (r6bVar != null) {
            ArrayList arrayList = this.I;
            r6bVar.q = null;
            if (arrayList == null || r6bVar.l(arrayList)) {
                r6bVar.q();
            }
        }
        this.I = null;
        setReordering(false);
    }

    public final void g(boolean z) {
        kjc kjcVar;
        za zaVar = this.f;
        if (zaVar != null && (kjcVar = zaVar.h3) != null) {
            boolean canScrollVertically = zaVar.canScrollVertically(-1);
            kjcVar.O(z);
            if (!canScrollVertically) {
                zaVar.A0(0);
            }
        }
    }

    public float getTabsHeight() {
        za zaVar = this.f;
        float y = zaVar.getY();
        for (int i = 0; i < zaVar.getChildCount(); i++) {
            View childAt = zaVar.getChildAt(i);
            int T = RecyclerView.T(childAt);
            if (childAt instanceof h35) {
                if (T == 0) {
                    return Math.max(0.0f, childAt.getY() + y);
                }
            } else if (T == 0) {
                return Math.max(0.0f, (childAt.getAlpha() * childAt.getHeight()) + childAt.getY() + y);
            }
        }
        return 0.0f;
    }

    public final void h() {
        boolean z;
        ipa ipaVar = this.a;
        if (ipaVar.N == 0) {
            z = true;
        } else {
            z = false;
        }
        setClipChildren(z);
        za zaVar = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) zaVar.getLayoutParams();
        int i = marginLayoutParams.topMargin;
        int i2 = -ipaVar.N;
        if (i != i2 || marginLayoutParams.bottomMargin != (-ipaVar.O)) {
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.bottomMargin = -ipaVar.O;
            zaVar.setLayoutParams(marginLayoutParams);
        }
        zaVar.setPadding(bm.M(9.0f), ipaVar.N + ipaVar.M, bm.M(9.0f), bm.M(86.0f) + ipaVar.O);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ov7.f(this.b).b(this, ov7.J3);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ov7.f(this.b).n(this, ov7.J3);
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
        za zaVar = this.f;
        boolean canScrollVertically = zaVar.canScrollVertically(-1);
        zaVar.h3.O(true);
        if (!canScrollVertically) {
            zaVar.A0(0);
        }
        this.a.s();
    }

    public void setVisibleHeight(int i) {
        this.n = i;
        float l = Utilities.l(bm.A1(i, bm.M(150.0f), bm.M(220.0f)));
        float U1 = bm.U1(0.6f, 1.0f, l);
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
        LinearLayout linearLayout2 = this.E;
        if (linearLayout2 != null) {
            linearLayout2.setAlpha(l);
            this.E.setScaleX(U1);
            this.E.setScaleY(U1);
        }
        FrameLayout frameLayout2 = this.y;
        if (frameLayout2 != null) {
            frameLayout2.setTranslationY((-(getMeasuredHeight() - this.n)) / 2.0f);
        }
    }
}
