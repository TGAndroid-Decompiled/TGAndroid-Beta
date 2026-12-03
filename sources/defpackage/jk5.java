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
public final class jk5 extends nfc {
    public final qic e;
    public boolean n;
    public String r;
    public NumberTextView s;
    public r7 x;
    public t8b y;
    public ArrayList f = x0e.a(new xl3(this, (byte) 18));
    public final ArrayList h = new ArrayList();
    public final HashSet w = new HashSet();

    public jk5(lt ltVar, qic qicVar) {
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
                    m11 m11Var = (m11) this.f.get(size);
                    calendar.setTimeInMillis(m11Var.b);
                    int i4 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        arrayList.add(cec.s(qf6.u(m11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = bb.b;
                    cec L = cec.L(bb.class);
                    L.A = 3;
                    L.r = false;
                    L.I = m11Var;
                    L.n = str;
                    arrayList.add(L);
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size() - 1;
            int i6 = 0;
            while (size2 >= 0) {
                m11 m11Var2 = (m11) arrayList3.get(size2);
                calendar.setTimeInMillis(m11Var2.b);
                int i7 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    arrayList.add(cec.s(qf6.u(m11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = bb.b;
                cec L2 = cec.L(bb.class);
                L2.A = 3;
                L2.r = false;
                L2.I = m11Var2;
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
        return qf6.M0(2131742462, null);
    }

    @Override
    public final void b0(cec cecVar, View view) {
        if (cecVar.I(bb.class) && !this.actionBar.B()) {
            finishFragment();
            this.e.a((m11) cecVar.I);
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
        int i2 = wtb.d6;
        uub.h(i2, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(wtb.w0(null, i2, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i3 = wtb.G6;
        uub.l(aVar2, 5, i3, getResourceProvider());
        uub.l(this.actionBar, 3, wtb.z8, getResourceProvider());
        uub.l(this.actionBar, 1, i3, getResourceProvider());
        uub.b(this.actionBar, i3, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new fp2(this, (byte) 28));
        r6 t = this.actionBar.t(null);
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.s = numberTextView;
        numberTextView.setTextSize(18);
        this.s.setTypeface(pl.o());
        this.s.setTextColor(getThemedColor(wtb.y8));
        this.s.setOnTouchListener(new e12((byte) 11));
        t.addView(this.s, sye.m(1.0f, 0, -1, 65, 0, 0));
        r7 b = this.actionBar.w().b(0, 2131232506, getResourceProvider());
        b.N();
        b.I = new an0(this);
        this.x = b;
        b.setSearchFieldHint(qf6.M0(2131745549, null));
        this.x.setContentDescription(qf6.M0(2131745549, null));
        EditTextBoldCursor searchField = this.x.getSearchField();
        uub.X(searchField, i3, getResourceProvider());
        uub.D(searchField, wtb.Jj, getResourceProvider());
        uub.v(searchField, i3, getResourceProvider());
        t8b t8bVar = new t8b(context, null, 1, null);
        this.y = t8bVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742460;
        } else {
            i = 2131742459;
        }
        t8bVar.d.setText(qf6.M0(i, null));
        this.y.e.setVisibility(8);
        this.y.e(false, false);
        this.y.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.y, sye.c(-1.0f, -1));
        this.a.setEmptyView(this.y);
        this.a.j(new hq2(this, (byte) 21));
        return this.fragmentView;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (pl.B(getThemedColor(wtb.d6)) > 0.721f) {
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
                aVar.setActionModeColor(wtb.w0(null, wtb.d6, false));
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        try {
            NumberTextView numberTextView = this.s;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(wtb.y8));
            }
            r7 r7Var = this.x;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.x.getSearchField().setCursorColor(getThemedColor(wtb.G6));
            }
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }
}
