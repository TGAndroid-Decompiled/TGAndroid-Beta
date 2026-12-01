package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ni5 extends qec {
    public boolean e;

    @Override
    public final void Y(ArrayList arrayList, oec oecVar) {
        boolean z;
        boolean z2;
        boolean z3;
        mqa mqaVar = (mqa) knd.j.a();
        lqa lqaVar = (lqa) knd.k.a();
        arrayList.add(fdc.v(ve6.M0(2131749086, null)));
        fdc y = fdc.y(11, ve6.M0(2131749085, null));
        boolean z4 = false;
        if (mqaVar == mqa.b) {
            z = true;
        } else {
            z = false;
        }
        y.M(z);
        arrayList.add(y);
        fdc y2 = fdc.y(10, ve6.M0(2131749084, null));
        if (mqaVar == mqa.a) {
            z2 = true;
        } else {
            z2 = false;
        }
        y2.M(z2);
        arrayList.add(y2);
        arrayList.add(fdc.D(ve6.M0(2131749083, null)));
        arrayList.add(fdc.v(ve6.M0(2131749079, null)));
        fdc y3 = fdc.y(20, ve6.M0(2131749078, null));
        if (lqaVar == lqa.a) {
            z3 = true;
        } else {
            z3 = false;
        }
        y3.M(z3);
        arrayList.add(y3);
        fdc y4 = fdc.y(21, ve6.M0(2131749077, null));
        if (lqaVar == lqa.b) {
            z4 = true;
        }
        y4.M(z4);
        arrayList.add(y4);
        arrayList.add(fdc.D(null));
        arrayList.add(fdc.v(ve6.M0(2131749082, null)));
        fdc i = fdc.i(30, ve6.M0(2131749081, null));
        i.M(this.e);
        arrayList.add(i);
        arrayList.add(fdc.D(ve6.M0(2131749080, null)));
    }

    @Override
    public final CharSequence Z() {
        return ve6.M0(2131749076, null);
    }

    @Override
    public final void a0(fdc fdcVar, View view) {
        mqa mqaVar;
        lqa lqaVar;
        int i = fdcVar.d;
        if (i != 10 && i != 11) {
            if (i != 20 && i != 21) {
                if (i != 30) {
                    return;
                }
                this.e = !this.e;
                this.simpleActionBar.getDoneButton().a(this.e, true);
            } else {
                if (i == 21) {
                    lqaVar = lqa.b;
                } else {
                    lqaVar = lqa.a;
                }
                knd.k.b(lqaVar);
                c0();
            }
        } else {
            if (i == 10) {
                mqaVar = mqa.a;
            } else {
                mqaVar = mqa.b;
            }
            knd.j.b(mqaVar);
            c0();
        }
        this.a.g3.O(true);
    }

    @Override
    public final boolean b0(fdc fdcVar, View view) {
        return false;
    }

    public final void c0() {
        kqa kqaVar = this.simpleActionBar;
        nqa nqaVar = kqaVar.n;
        if (nqaVar != null) {
            kqaVar.removeView(nqaVar);
            kqaVar.n = null;
            kqaVar.r();
            kqaVar.requestLayout();
        }
        this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null).a(this.e, false);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.fragmentView = super.createView(context);
        this.a.x1();
        this.a.setSectionsDrawBackground(true);
        c0();
        return this.fragmentView;
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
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
