package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
public final class bn5 extends q4f {
    public final d8f e;
    public ArrayList f = vsg.a(new en3(this, (byte) 19));
    public final ArrayList h = new ArrayList();
    public boolean n;
    public String r;
    public tta s;
    public zab w;

    public bn5(ju juVar, d8f d8fVar) {
        this.e = d8fVar;
    }

    @Override
    public final View createView(Context context) {
        int i;
        setHasOwnBackground(true);
        View createView = super.createView(context);
        this.fragmentView = createView;
        cke.h(aje.U6, getResourceProvider(), createView);
        this.a.z1();
        sta E = this.simpleActionBar.E();
        getResourceProvider();
        tta a = E.a(0, 2131232517);
        a.N();
        a.H0 = new co0(this);
        this.s = a;
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        this.s.setContentDescription(ki6.M0(2131745398, null));
        zab zabVar = new zab(context, null, 1, null);
        this.w = zabVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742264;
        } else {
            i = 2131742263;
        }
        zabVar.d.setText(ki6.M0(i, null));
        this.w.e.setVisibility(8);
        this.w.e(false, false);
        this.w.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.w, nqh.c(-1.0f, -1));
        this.a.setEmptyView(this.w);
        this.a.l(new eq2(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final void h0(ArrayList arrayList, o4f o4fVar) {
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
                    f21 f21Var = (f21) this.f.get(size);
                    calendar.setTimeInMillis(f21Var.b);
                    int i4 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        if (i3 != 0) {
                            arrayList.add(d3f.E(null));
                        }
                        arrayList.add(d3f.v(ki6.u(f21Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = cb.b;
                    d3f M = d3f.M(cb.class);
                    M.A = 3;
                    M.r = false;
                    M.I = f21Var;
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
                f21 f21Var2 = (f21) arrayList3.get(size2);
                calendar.setTimeInMillis(f21Var2.b);
                int i7 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    if (i6 != 0) {
                        arrayList.add(d3f.E(null));
                    }
                    arrayList.add(d3f.v(ki6.u(f21Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = cb.b;
                d3f M2 = d3f.M(cb.class);
                M2.A = 3;
                M2.r = false;
                M2.I = f21Var2;
                M2.n = str2;
                arrayList.add(M2);
            }
            if (this.n) {
                arrayList.add(d3f.p(32));
                arrayList.add(d3f.p(32));
                arrayList.add(d3f.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(d3f.E(null));
        }
    }

    @Override
    public final CharSequence i0() {
        return ki6.M0(2131742266, null);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final void j0(d3f d3fVar, View view) {
        if (d3fVar.J(cb.class)) {
            finishFragment();
            this.e.a((f21) d3fVar.I);
        }
    }

    @Override
    public final boolean k0(d3f d3fVar, View view) {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
