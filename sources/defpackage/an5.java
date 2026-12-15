package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
public final class an5 extends xjc {
    public final cnc e;
    public ArrayList f = k5e.a(new bi3(this, (byte) 20));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public lva s;
    public zcb w;

    public an5(xt xtVar, cnc cncVar) {
        this.e = cncVar;
    }

    @Override
    public final void a0(ArrayList arrayList, vjc vjcVar) {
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
                    w11 w11Var = (w11) this.f.get(size);
                    calendar.setTimeInMillis(w11Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(kic.E(null));
                        }
                        arrayList.add(kic.v(ki6.u(w11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = eb.b;
                    kic M = kic.M(eb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = w11Var;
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
                w11 w11Var2 = (w11) arrayList3.get(size2);
                calendar.setTimeInMillis(w11Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(kic.E(null));
                    }
                    arrayList.add(kic.v(ki6.u(w11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = eb.b;
                kic M2 = kic.M(eb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = w11Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(kic.p(32));
                arrayList.add(kic.p(32));
                arrayList.add(kic.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(kic.E(null));
        }
    }

    @Override
    public final CharSequence b0() {
        return ki6.M0(2131742377, null);
    }

    @Override
    public final void c0(kic kicVar, View view) {
        if (kicVar.J(eb.class)) {
            finishFragment();
            this.e.a((w11) kicVar.I);
        }
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        izb.h(gyb.U6, getResourceProvider(), createView);
        this.a.y1();
        kva D = this.simpleActionBar.D();
        getResourceProvider();
        lva a = D.a(0, 2131232512);
        a.N();
        a.E0 = new ln0(this);
        this.s = a;
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        this.s.setContentDescription(ki6.M0(2131745476, null));
        zcb zcbVar = new zcb(context, null, 1, null);
        this.w = zcbVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742375;
        } else {
            i = 2131742374;
        }
        zcbVar.d.setText(ki6.M0(i, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, l3f.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.k(new br2(this, (byte) 22));
        return this.fragmentView;
    }

    @Override
    public final boolean d0(kic kicVar, View view) {
        return false;
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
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
