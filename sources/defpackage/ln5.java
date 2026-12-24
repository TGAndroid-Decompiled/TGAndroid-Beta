package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
public final class ln5 extends lmc {
    public final cqc e;
    public ArrayList f = g8e.a(new zh3(this, (byte) 20));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public kxa s;
    public teb w;

    public ln5(xt xtVar, cqc cqcVar) {
        this.e = cqcVar;
    }

    @Override
    public final void Z(ArrayList arrayList, jmc jmcVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int size = arrayList2.size() - 1;
                int i3 = 0;
                while (size >= 0) {
                    t11 t11Var = (t11) this.f.get(size);
                    calendar.setTimeInMillis(t11Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(ykc.E(null));
                        }
                        arrayList.add(ykc.v(wi6.u(t11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    ykc M = ykc.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = t11Var;
                    M.n = str;
                    arrayList.add(M);
                    size--;
                    i = 5;
                    i2 = 2;
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int i6 = 0;
            for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
                t11 t11Var2 = (t11) arrayList3.get(size2);
                calendar.setTimeInMillis(t11Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(ykc.E(null));
                    }
                    arrayList.add(ykc.v(wi6.u(t11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                ykc M2 = ykc.M(eb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = t11Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(ykc.p(32));
                arrayList.add(ykc.p(32));
                arrayList.add(ykc.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(ykc.E(null));
        }
    }

    @Override
    public final CharSequence a0() {
        return wi6.M0(2131742294, null);
    }

    @Override
    public final void b0(ykc ykcVar, View view) {
        if (ykcVar.J(eb.class)) {
            finishFragment();
            this.e.a((t11) ykcVar.I);
        }
    }

    @Override
    public final boolean c0(ykc ykcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        r1c.h(p0c.U6, getResourceProvider(), createView);
        this.a.z1();
        jxa D = this.simpleActionBar.D();
        getResourceProvider();
        kxa a = D.a(0, 2131232516);
        a.N();
        a.E0 = new jn0(this);
        this.s = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        this.s.setContentDescription(wi6.M0(2131745426, null));
        teb tebVar = new teb(context, null, 1, null);
        this.w = tebVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742292;
        } else {
            i = 2131742291;
        }
        tebVar.d.setText(wi6.M0(i, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, o6f.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.l(new zq2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
