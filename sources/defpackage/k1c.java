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
public final class k1c extends e implements zu7 {
    public gic a;
    public LinearLayout b;
    public u75 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Z(ArrayList arrayList, bic bicVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        l1c b = l1c.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            bicVar.V();
            String M0 = kh6.M0(2131743706, null);
            sgc sgcVar = new sgc(9);
            sgcVar.d = -1;
            sgcVar.m = M0;
            sgcVar.M(this.h);
            arrayList.add(sgcVar);
            bicVar.U();
            arrayList.add(sgc.D(kh6.a0(null, null, 2131743705, b.d(this.n, true))));
        }
        bicVar.V();
        if (!z) {
            arrayList.add(sgc.v(kh6.M0(2131743704, null)));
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
            CharSequence e = l1c.e(tL_timezone, false);
            if (z) {
                String replace = bm.L3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = bm.L3(this.e).toLowerCase();
                if (op9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = bm.x1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = l1c.f(tL_timezone);
            sgc sgcVar2 = new sgc(10);
            sgcVar2.d = i;
            sgcVar2.m = e;
            sgcVar2.o = f;
            sgcVar2.M(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            sgcVar2.g = z2;
            arrayList.add(sgcVar2);
            z3 = false;
            i++;
        }
        bicVar.U();
        if (z3) {
            arrayList.add(sgc.m(this.b));
        } else {
            arrayList.add(sgc.D(null));
        }
    }

    public final void a0(sgc sgcVar, View view) {
        if (sgcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                u75 u75Var = this.c;
                if (u75Var != null) {
                    u75Var.a(str);
                }
            }
            ((ktb) view).setChecked(this.h);
            this.a.h3.O(true);
        } else if (view.isEnabled()) {
            l1c b = l1c.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = sgcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(sgcVar.d)).id;
                    this.n = str2;
                    u75 u75Var2 = this.c;
                    if (u75Var2 != null) {
                        u75Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.x(true);
                    }
                    this.a.h3.O(true);
                }
            }
        }
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.simpleActionBar.setTitle(kh6.M0(2131743702, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 20));
        eua a = this.simpleActionBar.E().a(1, 2131232512);
        a.N();
        a.E0 = new z20(this, (byte) 23);
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        FrameLayout frameLayout = new FrameLayout(context);
        gic gicVar = new gic(this, new u7b(this, (byte) 8), new j1c(this, (byte) 0), null);
        this.a = gicVar;
        gicVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, k1f.c(-1.0f, -1));
        this.a.setOnScrollListener(new c7b(this, (byte) 6));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(bm.M(500.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.getImageReceiver().A1 = false;
        dy6.d0(this.currentAccount).f2(lf0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(lf0Var, k1f.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131743703, null));
        lxb.X(textView, nwb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, k1f.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gic gicVar;
        bic bicVar;
        if (i == dv7.u3 && (gicVar = this.a) != null && (bicVar = gicVar.h3) != null) {
            bicVar.O(true);
        }
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = l1c.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, dv7.u3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, dv7.u3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
