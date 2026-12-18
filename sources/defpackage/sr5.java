package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
public final class sr5 extends msc {
    public final yvc e;
    public ArrayList f = cge.a(new gp3(this, (byte) 19));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public g3b s;
    public rkb w;

    public sr5(zt ztVar, yvc yvcVar) {
        this.e = yvcVar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        m7c.h(j6c.U6, getResourceProvider(), createView);
        this.a.y1();
        f3b C = this.simpleActionBar.C();
        getResourceProvider();
        g3b a = C.a(0, 2131232516);
        a.N();
        a.H0 = new co0(this);
        this.s = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        this.s.setContentDescription(on6.M0(2131745440, null));
        rkb rkbVar = new rkb(context, null, 1, null);
        this.w = rkbVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742337;
        } else {
            i = 2131742336;
        }
        rkbVar.d.setText(on6.M0(i, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, zdf.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.l(new gs2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override
    public final void g0(ArrayList arrayList, ksc kscVar) {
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
                    n21 n21Var = (n21) this.f.get(size);
                    calendar.setTimeInMillis(n21Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(zqc.E(null));
                        }
                        arrayList.add(zqc.v(on6.u(n21Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    zqc M = zqc.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = n21Var;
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
                n21 n21Var2 = (n21) arrayList3.get(size2);
                calendar.setTimeInMillis(n21Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(zqc.E(null));
                    }
                    arrayList.add(zqc.v(on6.u(n21Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                zqc M2 = zqc.M(eb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = n21Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(zqc.p(32));
                arrayList.add(zqc.p(32));
                arrayList.add(zqc.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(zqc.E(null));
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final CharSequence h0() {
        return on6.M0(2131742339, null);
    }

    @Override
    public final void i0(zqc zqcVar, View view) {
        if (zqcVar.J(eb.class)) {
            finishFragment();
            this.e.a((n21) zqcVar.I);
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean j0(zqc zqcVar, View view) {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
