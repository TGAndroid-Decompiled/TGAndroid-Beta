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
public final class nj5 extends nec {
    public final phc e;
    public boolean n;
    public String r;
    public NumberTextView s;
    public r7 x;
    public w7b y;
    public ArrayList f = uzd.a(new dl3(this, (byte) 18));
    public final ArrayList h = new ArrayList();
    public final HashSet w = new HashSet();

    public nj5(ws wsVar, phc phcVar) {
        this.e = phcVar;
    }

    @Override
    public final void Y(ArrayList arrayList, lec lecVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int i3 = 0;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    z01 z01Var = (z01) this.f.get(size);
                    calendar.setTimeInMillis(z01Var.b);
                    int i4 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        arrayList.add(cdc.r(ue6.u(z01Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = ab.b;
                    cdc K = cdc.K(ab.class);
                    K.A = 3;
                    K.r = false;
                    K.I = z01Var;
                    K.n = str;
                    arrayList.add(K);
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size() - 1;
            int i6 = 0;
            while (size2 >= 0) {
                z01 z01Var2 = (z01) arrayList3.get(size2);
                calendar.setTimeInMillis(z01Var2.b);
                int i7 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    arrayList.add(cdc.r(ue6.u(z01Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = ab.b;
                cdc K2 = cdc.K(ab.class);
                K2.A = 3;
                K2.r = false;
                K2.I = z01Var2;
                K2.n = str2;
                arrayList.add(K2);
                size2--;
                i = 5;
                i2 = 2;
            }
            if (this.n) {
                arrayList.add(cdc.p(32));
                arrayList.add(cdc.p(32));
                arrayList.add(cdc.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(cdc.C(null));
        }
    }

    @Override
    public final CharSequence Z() {
        return ue6.M0(2131742470, null);
    }

    @Override
    public final void a0(cdc cdcVar, View view) {
        if (cdcVar.H(ab.class) && !this.actionBar.C()) {
            finishFragment();
            this.e.a((z01) cdcVar.I);
        }
    }

    @Override
    public final boolean b0(cdc cdcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i2 = zsb.d6;
        xtb.h(i2, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(zsb.w0(null, i2, false));
        this.actionBar.setBackButtonImage(2131231246);
        a aVar2 = this.actionBar;
        int i3 = zsb.G6;
        xtb.l(aVar2, 5, i3, getResourceProvider());
        xtb.l(this.actionBar, 3, zsb.z8, getResourceProvider());
        xtb.l(this.actionBar, 1, i3, getResourceProvider());
        xtb.b(this.actionBar, i3, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new ro2(this, (byte) 28));
        r6 t = this.actionBar.t(null);
        NumberTextView numberTextView = new NumberTextView(t.getContext());
        this.s = numberTextView;
        numberTextView.setTextSize(18);
        this.s.setTypeface(gl.o());
        this.s.setTextColor(getThemedColor(zsb.y8));
        this.s.setOnTouchListener(new q02((byte) 11));
        t.addView(this.s, rxe.m(1.0f, 0, -1, 65, 0, 0));
        r7 b = this.actionBar.x().b(0, 2131232505, getResourceProvider());
        b.N();
        b.I = new nm0(this);
        this.x = b;
        b.setSearchFieldHint(ue6.M0(2131745556, null));
        this.x.setContentDescription(ue6.M0(2131745556, null));
        EditTextBoldCursor searchField = this.x.getSearchField();
        xtb.X(searchField, i3, getResourceProvider());
        xtb.D(searchField, zsb.Jj, getResourceProvider());
        xtb.v(searchField, i3, getResourceProvider());
        w7b w7bVar = new w7b(context, null, 1, null);
        this.y = w7bVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742468;
        } else {
            i = 2131742467;
        }
        w7bVar.d.setText(ue6.M0(i, null));
        this.y.e.setVisibility(8);
        this.y.e(false, false);
        this.y.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.y, rxe.c(-1.0f, -1));
        this.a.setEmptyView(this.y);
        this.a.j(new tp2(this, (byte) 21));
        return this.fragmentView;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (gl.B(getThemedColor(zsb.d6)) > 0.721f) {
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
                aVar.setActionModeColor(zsb.w0(null, zsb.d6, false));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            NumberTextView numberTextView = this.s;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(zsb.y8));
            }
            r7 r7Var = this.x;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.x.getSearchField().setCursorColor(getThemedColor(zsb.G6));
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }
}
