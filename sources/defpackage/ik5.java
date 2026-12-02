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
public final class ik5 extends nfc {
    public final qic e;
    public boolean n;
    public String r;
    public NumberTextView s;
    public r7 x;
    public t8b y;
    public ArrayList f = y0e.a(new wl3(this, (byte) 18));
    public final ArrayList h = new ArrayList();
    public final HashSet w = new HashSet();

    public ik5(kt ktVar, qic qicVar) {
        this.e = qicVar;
    }

    @Override
    public final void Z(ArrayList arrayList, lfc lfcVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int i3 = 0;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    l11 l11Var = (l11) this.f.get(size);
                    calendar.setTimeInMillis(l11Var.b);
                    int i4 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        arrayList.add(cec.s(pf6.u(l11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = bb.b;
                    cec L = cec.L(bb.class);
                    L.A = 3;
                    L.r = false;
                    L.I = l11Var;
                    L.n = str;
                    arrayList.add(L);
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size() - 1;
            int i6 = 0;
            while (size2 >= 0) {
                l11 l11Var2 = (l11) arrayList3.get(size2);
                calendar.setTimeInMillis(l11Var2.b);
                int i7 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    arrayList.add(cec.s(pf6.u(l11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = bb.b;
                cec L2 = cec.L(bb.class);
                L2.A = 3;
                L2.r = false;
                L2.I = l11Var2;
                L2.n = str2;
                arrayList.add(L2);
                size2--;
                i = 5;
                i2 = 2;
            }
            if (this.n) {
                arrayList.add(cec.p(32));
                arrayList.add(cec.p(32));
                arrayList.add(cec.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(cec.D(null));
        }
    }

    @Override
    public final CharSequence a0() {
        return pf6.M0(2131742464, null);
    }

    @Override
    public final void b0(cec cecVar, View view) {
        if (cecVar.I(bb.class) && !this.actionBar.B()) {
            finishFragment();
            this.e.a((l11) cecVar.I);
        }
    }

    @Override
    public final boolean c0(cec cecVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i2 = xtb.d6;
        vub.h(i2, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(xtb.w0(null, i2, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i3 = xtb.G6;
        vub.l(aVar2, 5, i3, getResourceProvider());
        vub.l(this.actionBar, 3, xtb.z8, getResourceProvider());
        vub.l(this.actionBar, 1, i3, getResourceProvider());
        vub.b(this.actionBar, i3, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new ep2(this, (byte) 28));
        r6 t = this.actionBar.t(null);
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.s = numberTextView;
        numberTextView.setTextSize(18);
        this.s.setTypeface(ol.o());
        this.s.setTextColor(getThemedColor(xtb.y8));
        this.s.setOnTouchListener(new d12((byte) 11));
        t.addView(this.s, tye.m(1.0f, 0, -1, 65, 0, 0));
        r7 b = this.actionBar.w().b(0, 2131232506, getResourceProvider());
        b.N();
        b.I = new zm0(this);
        this.x = b;
        b.setSearchFieldHint(pf6.M0(2131745551, null));
        this.x.setContentDescription(pf6.M0(2131745551, null));
        EditTextBoldCursor searchField = this.x.getSearchField();
        vub.X(searchField, i3, getResourceProvider());
        vub.D(searchField, xtb.Jj, getResourceProvider());
        vub.v(searchField, i3, getResourceProvider());
        t8b t8bVar = new t8b(context, null, 1, null);
        this.y = t8bVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742462;
        } else {
            i = 2131742461;
        }
        t8bVar.d.setText(pf6.M0(i, null));
        this.y.e.setVisibility(8);
        this.y.e(false, false);
        this.y.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.y, tye.c(-1.0f, -1));
        this.a.setEmptyView(this.y);
        this.a.j(new gq2(this, (byte) 21));
        return this.fragmentView;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (ol.B(getThemedColor(xtb.d6)) > 0.721f) {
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
                aVar.setActionModeColor(xtb.w0(null, xtb.d6, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            NumberTextView numberTextView = this.s;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(xtb.y8));
            }
            r7 r7Var = this.x;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.x.getSearchField().setCursorColor(getThemedColor(xtb.G6));
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }
}
