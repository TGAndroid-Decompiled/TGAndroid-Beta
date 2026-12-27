package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
public final class qs5 extends yde {
    public final qhe e;
    public ArrayList f = d2g.a(new eq3(this, (byte) 19));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public u4b s;
    public hmb w;

    public qs5(xu xuVar, qhe qheVar) {
        this.e = qheVar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        qsd.h(ord.U6, getResourceProvider(), createView);
        this.a.z1();
        t4b E = this.simpleActionBar.E();
        getResourceProvider();
        u4b a = E.a(0, 2131232517);
        a.N();
        a.H0 = new yo0(this);
        this.s = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        this.s.setContentDescription(qo6.M0(2131745398, null));
        hmb hmbVar = new hmb(context, null, 1, null);
        this.w = hmbVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742264;
        } else {
            i = 2131742263;
        }
        hmbVar.d.setText(qo6.M0(i, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, tzg.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.l(new ts2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, wde wdeVar) {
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
                    h31 h31Var = (h31) this.f.get(size);
                    calendar.setTimeInMillis(h31Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(lce.E(null));
                        }
                        arrayList.add(lce.v(qo6.u(h31Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    lce M = lce.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = h31Var;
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
                h31 h31Var2 = (h31) arrayList3.get(size2);
                calendar.setTimeInMillis(h31Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(lce.E(null));
                    }
                    arrayList.add(lce.v(qo6.u(h31Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                lce M2 = lce.M(eb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = h31Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(lce.p(32));
                arrayList.add(lce.p(32));
                arrayList.add(lce.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(lce.E(null));
        }
    }

    @Override
    public final CharSequence i0() {
        return qo6.M0(2131742266, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(lce lceVar, View view) {
        if (lceVar.J(eb.class)) {
            finishFragment();
            this.e.a((h31) lceVar.I);
        }
    }

    @Override
    public final boolean k0(lce lceVar, View view) {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
