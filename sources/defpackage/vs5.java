package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
public final class vs5 extends ltc {
    public final cxc e;
    public ArrayList f = ohe.a(new jq3(this, (byte) 19));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public c4b s;
    public plb w;

    public vs5(zu zuVar, cxc cxcVar) {
        this.e = cxcVar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        f8c.h(d7c.U6, getResourceProvider(), createView);
        this.a.z1();
        b4b F = this.simpleActionBar.F();
        getResourceProvider();
        c4b a = F.a(0, 2131232517);
        a.N();
        a.H0 = new bp0(this);
        this.s = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        this.s.setContentDescription(uo6.M0(2131745398, null));
        plb plbVar = new plb(context, null, 1, null);
        this.w = plbVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742264;
        } else {
            i = 2131742263;
        }
        plbVar.d.setText(uo6.M0(i, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, eff.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.l(new zs2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, jtc jtcVar) {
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
                    l31 l31Var = (l31) this.f.get(size);
                    calendar.setTimeInMillis(l31Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(yrc.E(null));
                        }
                        arrayList.add(yrc.v(uo6.u(l31Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    yrc M = yrc.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = l31Var;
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
                l31 l31Var2 = (l31) arrayList3.get(size2);
                calendar.setTimeInMillis(l31Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(yrc.E(null));
                    }
                    arrayList.add(yrc.v(uo6.u(l31Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                yrc M2 = yrc.M(eb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = l31Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(yrc.p(32));
                arrayList.add(yrc.p(32));
                arrayList.add(yrc.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(yrc.E(null));
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return uo6.M0(2131742266, null);
    }

    @Override
    public final void i0(yrc yrcVar, View view) {
        if (yrcVar.J(eb.class)) {
            finishFragment();
            this.e.a((l31) yrcVar.I);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(yrc yrcVar, View view) {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
