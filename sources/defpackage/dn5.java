package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
public final class dn5 extends i8f {
    public final ubf e;
    public ArrayList f = kwg.a(new fn3(this, (byte) 19));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public nva s;
    public scb w;

    public dn5(ju juVar, ubf ubfVar) {
        this.e = ubfVar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        ane.h(yle.U6, getResourceProvider(), createView);
        this.a.z1();
        mva E = this.simpleActionBar.E();
        getResourceProvider();
        nva a = E.a(0, 2131232517);
        a.O();
        a.H0 = new co0(this);
        this.s = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        this.s.setContentDescription(fj6.M0(2131745365, null));
        scb scbVar = new scb(context, null, 1, null);
        this.w = scbVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742229;
        } else {
            i = 2131742228;
        }
        scbVar.d.setText(fj6.M0(i, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, euh.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.l(new fq2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, f8f f8fVar) {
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
                    g21 g21Var = (g21) this.f.get(size);
                    calendar.setTimeInMillis(g21Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(v6f.E(null));
                        }
                        arrayList.add(v6f.v(fj6.u(g21Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = cb.b;
                    v6f M = v6f.M(cb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = g21Var;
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
                g21 g21Var2 = (g21) arrayList3.get(size2);
                calendar.setTimeInMillis(g21Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(v6f.E(null));
                    }
                    arrayList.add(v6f.v(fj6.u(g21Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = cb.b;
                v6f M2 = v6f.M(cb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = g21Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(v6f.p(32));
                arrayList.add(v6f.p(32));
                arrayList.add(v6f.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(v6f.E(null));
        }
    }

    @Override
    public final CharSequence i0() {
        return fj6.M0(2131742231, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(v6f v6fVar, View view) {
        if (v6fVar.J(cb.class)) {
            finishFragment();
            this.e.a((g21) v6fVar.I);
        }
    }

    @Override
    public final boolean k0(v6f v6fVar, View view) {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
