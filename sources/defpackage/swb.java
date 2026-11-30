package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class swb extends e implements hq7 {
    public odc a;
    public LinearLayout b;
    public c55 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Y(ArrayList arrayList, jdc jdcVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        uwb b = uwb.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            jdcVar.V();
            String M0 = xd6.M0(2131743765, null);
            acc accVar = new acc(9);
            accVar.d = -1;
            accVar.m = M0;
            accVar.L(this.h);
            arrayList.add(accVar);
            jdcVar.U();
            arrayList.add(acc.C(xd6.a0(null, null, 2131743764, b.d(this.n, true))));
        }
        jdcVar.V();
        if (!z) {
            dp1.o(2131743763, null, arrayList);
        }
        boolean z3 = true;
        int i = 0;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            TLRPC.TL_timezone tL_timezone = (TLRPC.TL_timezone) arrayList2.get(i);
            CharSequence e = uwb.e(tL_timezone, false);
            if (z) {
                String replace = hl.J3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = hl.J3(this.e).toLowerCase();
                if (jl9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = hl.v1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = uwb.f(tL_timezone);
            acc accVar2 = new acc(10);
            accVar2.d = i;
            accVar2.m = e;
            accVar2.o = f;
            accVar2.L(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            accVar2.g = z2;
            arrayList.add(accVar2);
            z3 = false;
            i++;
        }
        jdcVar.U();
        if (z3) {
            arrayList.add(acc.m(this.b));
        } else {
            arrayList.add(acc.C(null));
        }
    }

    public final void Z(acc accVar, View view) {
        if (accVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                c55 c55Var = this.c;
                if (c55Var != null) {
                    c55Var.a(str);
                }
            }
            ((tob) view).setChecked(this.h);
            this.a.g3.O(true);
        } else if (view.isEnabled()) {
            uwb b = uwb.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = accVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(accVar.d)).id;
                    this.n = str2;
                    c55 c55Var2 = this.c;
                    if (c55Var2 != null) {
                        c55Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.o(true);
                    }
                    this.a.g3.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(xd6.M0(2131743761, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new fr8(this, (byte) 21));
        kpa a = this.simpleActionBar.u().a(1, 2131232505);
        a.N();
        a.C0 = new q10(this, (byte) 23);
        a.setSearchFieldHint(xd6.M0(2131745556, null));
        FrameLayout frameLayout = new FrameLayout(context);
        odc odcVar = new odc(this, new b8b(this, (byte) 7), new bna(this, (byte) 29), null);
        this.a = odcVar;
        odcVar.u1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, rwe.c(-1.0f, -1));
        this.a.setOnScrollListener(new c8b(this, (byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(hl.M(500.0f));
        de0 de0Var = new de0(context);
        de0Var.getImageReceiver().A1 = false;
        qu6.d0(this.currentAccount).f2(de0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(de0Var, rwe.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(xd6.M0(2131743762, null));
        vsb.X(textView, xrb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, rwe.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        odc odcVar;
        jdc jdcVar;
        if (i == lq7.s3 && (odcVar = this.a) != null && (jdcVar = odcVar.g3) != null) {
            jdcVar.O(true);
        }
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = uwb.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, lq7.s3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, lq7.s3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
