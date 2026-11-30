package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.TimeZone;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.NumberTextView;
public final class mh5 extends ecc {
    public final gfc e;
    public boolean n;
    public String r;
    public NumberTextView s;
    public r7 x;
    public o5b y;
    public ArrayList f = mwd.a(new ik3(this, (byte) 18));
    public final ArrayList h = new ArrayList();
    public final HashSet w = new HashSet();

    public mh5(xs xsVar, gfc gfcVar) {
        this.e = gfcVar;
    }

    @Override
    public final void X(ArrayList arrayList, ccc cccVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int i3 = 0;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    o01 o01Var = (o01) this.f.get(size);
                    calendar.setTimeInMillis(o01Var.b);
                    int i4 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        arrayList.add(tac.r(sc6.u(o01Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = ab.b;
                    tac K = tac.K(ab.class);
                    K.A = 3;
                    K.r = false;
                    K.I = o01Var;
                    K.n = str;
                    arrayList.add(K);
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size() - 1;
            int i6 = 0;
            while (size2 >= 0) {
                o01 o01Var2 = (o01) arrayList3.get(size2);
                calendar.setTimeInMillis(o01Var2.b);
                int i7 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    arrayList.add(tac.r(sc6.u(o01Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = ab.b;
                tac K2 = tac.K(ab.class);
                K2.A = 3;
                K2.r = false;
                K2.I = o01Var2;
                K2.n = str2;
                arrayList.add(K2);
                size2--;
                i = 5;
                i2 = 2;
            }
            if (this.n) {
                arrayList.add(tac.p(32));
                arrayList.add(tac.p(32));
                arrayList.add(tac.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(tac.C(null));
        }
    }

    @Override
    public final CharSequence Y() {
        return sc6.M0(2131742543, null);
    }

    @Override
    public final void Z(tac tacVar, View view) {
        if (tacVar.H(ab.class) && !this.actionBar.z()) {
            finishFragment();
            this.e.a((o01) tacVar.I);
        }
    }

    @Override
    public final boolean a0(tac tacVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i2 = pqb.d6;
        nrb.h(i2, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(pqb.w0(null, i2, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i3 = pqb.G6;
        nrb.l(aVar2, 5, i3, getResourceProvider());
        nrb.l(this.actionBar, 3, pqb.z8, getResourceProvider());
        nrb.l(this.actionBar, 1, i3, getResourceProvider());
        nrb.b(this.actionBar, i3, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new tg2(this, (byte) 29));
        r6 q = this.actionBar.q(null);
        NumberTextView numberTextView = new NumberTextView(q.getContext());
        this.s = numberTextView;
        numberTextView.setTextSize(18);
        this.s.setTypeface(gl.o());
        this.s.setTextColor(getThemedColor(pqb.y8));
        this.s.setOnTouchListener(new e02((byte) 11));
        q.addView(this.s, que.m(1.0f, 0, -1, 65, 0, 0));
        r7 b = this.actionBar.u().b(0, 2131232505, getResourceProvider());
        b.N();
        b.I = new cm0(this);
        this.x = b;
        b.setSearchFieldHint(sc6.M0(2131745556, null));
        this.x.setContentDescription(sc6.M0(2131745556, null));
        EditTextBoldCursor searchField = this.x.getSearchField();
        nrb.X(searchField, i3, getResourceProvider());
        nrb.D(searchField, pqb.Jj, getResourceProvider());
        nrb.v(searchField, i3, getResourceProvider());
        o5b o5bVar = new o5b(context, null, 1, null);
        this.y = o5bVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742541;
        } else {
            i = 2131742540;
        }
        o5bVar.d.setText(sc6.M0(i, null));
        this.y.e.setVisibility(8);
        this.y.e(false, false);
        this.y.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.y, que.c(-1.0f, -1));
        this.a.setEmptyView(this.y);
        this.a.j(new cp2(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gl.B(getThemedColor(pqb.d6)) > 0.721f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a aVar = this.actionBar;
            if (aVar != null) {
                aVar.setActionModeColor(pqb.w0(null, pqb.d6, false));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        try {
            NumberTextView numberTextView = this.s;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(pqb.y8));
            }
            r7 r7Var = this.x;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.x.getSearchField().setCursorColor(getThemedColor(pqb.G6));
            }
        } catch (Exception e2) {
            yc4.g(e2, true);
        }
    }
}
