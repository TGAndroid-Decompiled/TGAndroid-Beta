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
public final class tyb extends e implements as7 {
    public qfc a;
    public LinearLayout b;
    public u65 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Z(ArrayList arrayList, lfc lfcVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        vyb b = vyb.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            lfcVar.V();
            String M0 = pf6.M0(2131743759, null);
            cec cecVar = new cec(9);
            cecVar.d = -1;
            cecVar.m = M0;
            cecVar.M(this.h);
            arrayList.add(cecVar);
            lfcVar.U();
            arrayList.add(cec.D(pf6.a0(null, null, 2131743758, b.d(this.n, true))));
        }
        lfcVar.V();
        if (!z) {
            cq1.o(2131743757, null, arrayList);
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
            CharSequence e = vyb.e(tL_timezone, false);
            if (z) {
                String replace = ol.J3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = ol.J3(this.e).toLowerCase();
                if (dn9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = ol.v1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = vyb.f(tL_timezone);
            cec cecVar2 = new cec(10);
            cecVar2.d = i;
            cecVar2.m = e;
            cecVar2.o = f;
            cecVar2.M(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            cecVar2.g = z2;
            arrayList.add(cecVar2);
            z3 = false;
            i++;
        }
        lfcVar.U();
        if (z3) {
            arrayList.add(cec.m(this.b));
        } else {
            arrayList.add(cec.D(null));
        }
    }

    public final void a0(cec cecVar, View view) {
        if (cecVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                u65 u65Var = this.c;
                if (u65Var != null) {
                    u65Var.a(str);
                }
            }
            ((uqb) view).setChecked(this.h);
            this.a.g3.O(true);
        } else if (view.isEnabled()) {
            vyb b = vyb.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = cecVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(cecVar.d)).id;
                    this.n = str2;
                    u65 u65Var2 = this.c;
                    if (u65Var2 != null) {
                        u65Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.w(true);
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
        this.simpleActionBar.setTitle(pf6.M0(2131743755, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 20));
        ira a = this.simpleActionBar.E().a(1, 2131232506);
        a.N();
        a.E0 = new o20(this, (byte) 23);
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        FrameLayout frameLayout = new FrameLayout(context);
        qfc qfcVar = new qfc(this, new aab(this, (byte) 7), new xoa(this, (byte) 29), null);
        this.a = qfcVar;
        qfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, tye.c(-1.0f, -1));
        this.a.setOnScrollListener(new q6b(this, (byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(ol.M(500.0f));
        af0 af0Var = new af0(context);
        af0Var.getImageReceiver().A1 = false;
        hw6.d0(this.currentAccount).f2(af0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(af0Var, tye.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(pf6.M0(2131743756, null));
        vub.X(textView, xtb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, tye.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qfc qfcVar;
        lfc lfcVar;
        if (i == es7.s3 && (qfcVar = this.a) != null && (lfcVar = qfcVar.g3) != null) {
            lfcVar.O(true);
        }
    }

    @Override
    public final mc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = vyb.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, es7.s3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, es7.s3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
