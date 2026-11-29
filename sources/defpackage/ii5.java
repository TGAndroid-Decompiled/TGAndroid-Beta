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
public final class ii5 extends pcc {
    public final rfc e;
    public boolean n;
    public String r;
    public NumberTextView s;
    public r7 x;
    public v5b y;
    public ArrayList f = dxd.a(new gl3(this, (byte) 18));
    public final ArrayList h = new ArrayList();
    public final HashSet w = new HashSet();

    public ii5(yt ytVar, rfc rfcVar) {
        this.e = rfcVar;
    }

    @Override
    public final void Z(ArrayList arrayList, ncc nccVar) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
        int i = 5;
        int i2 = 2;
        if (TextUtils.isEmpty(this.r)) {
            ArrayList arrayList2 = this.f;
            if (arrayList2 != null) {
                int i3 = 0;
                for (int size = arrayList2.size() - 1; size >= 0; size--) {
                    n11 n11Var = (n11) this.f.get(size);
                    calendar.setTimeInMillis(n11Var.b);
                    int i4 = calendar.get(5) + (calendar.get(2) * 100) + (calendar.get(1) * 10000);
                    if (i3 != i4) {
                        arrayList.add(ebc.r(nd6.u(n11Var.b / 1000, false)));
                        i3 = i4;
                    }
                    String str = this.r;
                    int i5 = bb.b;
                    ebc K = ebc.K(bb.class);
                    K.A = 3;
                    K.r = false;
                    K.I = n11Var;
                    K.n = str;
                    arrayList.add(K);
                }
            }
        } else {
            ArrayList arrayList3 = this.h;
            int size2 = arrayList3.size() - 1;
            int i6 = 0;
            while (size2 >= 0) {
                n11 n11Var2 = (n11) arrayList3.get(size2);
                calendar.setTimeInMillis(n11Var2.b);
                int i7 = calendar.get(i) + (calendar.get(i2) * 100) + (calendar.get(1) * 10000);
                if (i6 != i7) {
                    arrayList.add(ebc.r(nd6.u(n11Var2.b / 1000, false)));
                    i6 = i7;
                }
                String str2 = this.r;
                int i8 = bb.b;
                ebc K2 = ebc.K(bb.class);
                K2.A = 3;
                K2.r = false;
                K2.I = n11Var2;
                K2.n = str2;
                arrayList.add(K2);
                size2--;
                i = 5;
                i2 = 2;
            }
            if (this.n) {
                arrayList.add(ebc.p(32));
                arrayList.add(ebc.p(32));
                arrayList.add(ebc.p(32));
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.add(ebc.C(null));
        }
    }

    @Override
    public final CharSequence a0() {
        return nd6.M0(2131742519, null);
    }

    @Override
    public final void b0(ebc ebcVar, View view) {
        if (ebcVar.H(bb.class) && !this.actionBar.z()) {
            finishFragment();
            this.e.a((n11) ebcVar.I);
        }
    }

    @Override
    public final boolean c0(ebc ebcVar, View view) {
        return false;
    }

    @Override
    public final View createView(Context context) {
        int i;
        this.fragmentView = super.createView(context);
        a aVar = this.actionBar;
        int i2 = brb.d6;
        asb.h(i2, getResourceProvider(), aVar);
        this.actionBar.setActionModeColor(brb.w0(null, i2, false));
        this.actionBar.setBackButtonImage(2131231244);
        a aVar2 = this.actionBar;
        int i3 = brb.G6;
        asb.l(aVar2, 5, i3, getResourceProvider());
        asb.l(this.actionBar, 3, brb.z8, getResourceProvider());
        asb.l(this.actionBar, 1, i3, getResourceProvider());
        asb.b(this.actionBar, i3, getResourceProvider(), true);
        this.actionBar.setCastShadows(true);
        this.actionBar.setActionBarMenuOnItemClick(new qh2(this, (byte) 29));
        r6 r = this.actionBar.r(null);
        NumberTextView numberTextView = new NumberTextView(r.getContext());
        this.s = numberTextView;
        numberTextView.setTextSize(18);
        this.s.setTypeface(hm.o());
        this.s.setTextColor(getThemedColor(brb.y8));
        this.s.setOnTouchListener(new a12((byte) 11));
        r.addView(this.s, dve.m(1.0f, 0, -1, 65, 0, 0));
        r7 b = this.actionBar.u().b(0, 2131232503, getResourceProvider());
        b.N();
        b.I = new cn0(this);
        this.x = b;
        b.setSearchFieldHint(nd6.M0(2131745532, null));
        this.x.setContentDescription(nd6.M0(2131745532, null));
        EditTextBoldCursor searchField = this.x.getSearchField();
        asb.X(searchField, i3, getResourceProvider());
        asb.D(searchField, brb.Jj, getResourceProvider());
        asb.v(searchField, i3, getResourceProvider());
        v5b v5bVar = new v5b(context, null, 1, null);
        this.y = v5bVar;
        if (TextUtils.isEmpty(this.r)) {
            i = 2131742517;
        } else {
            i = 2131742516;
        }
        v5bVar.d.setText(nd6.M0(i, null));
        this.y.e.setVisibility(8);
        this.y.e(false, false);
        this.y.setAnimateLayoutChange(true);
        ((FrameLayout) this.fragmentView).addView(this.y, dve.c(-1.0f, -1));
        this.a.setEmptyView(this.y);
        this.a.j(new wp2(this, (byte) 21));
        return this.fragmentView;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (hm.B(getThemedColor(brb.d6)) > 0.721f) {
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
                aVar.setActionModeColor(brb.w0(null, brb.d6, false));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            NumberTextView numberTextView = this.s;
            if (numberTextView != null) {
                numberTextView.setTextColor(getThemedColor(brb.y8));
            }
            r7 r7Var = this.x;
            if (r7Var != null && r7Var.getSearchField() != null) {
                this.x.getSearchField().setCursorColor(getThemedColor(brb.G6));
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }
}
