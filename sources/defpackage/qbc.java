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
public final class qbc extends e implements r18 {
    public qsc a;
    public LinearLayout b;
    public cd5 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.simpleActionBar.setTitle(on6.M0(2131743636, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 21));
        g3b a = this.simpleActionBar.C().a(1, 2131232516);
        a.N();
        a.H0 = new i30(this, (byte) 23);
        a.setSearchFieldHint(on6.M0(2131745440, null));
        FrameLayout frameLayout = new FrameLayout(context);
        qsc qscVar = new qsc(this, new bhb(this, (byte) 8), new t6c(this, (byte) 2), null);
        this.a = qscVar;
        qscVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, zdf.c(-1.0f, -1));
        this.a.setOnScrollListener(new kgb(this, (byte) 6));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(cm.M(500.0f));
        xf0 xf0Var = new xf0(context);
        xf0Var.getImageReceiver().C1 = false;
        l47.d0(this.currentAccount).f2(xf0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(xf0Var, zdf.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131743637, null));
        m7c.X(textView, j6c.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, zdf.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qsc qscVar;
        ksc kscVar;
        if (i == v18.u3 && (qscVar = this.a) != null && (kscVar = qscVar.k3) != null) {
            kscVar.O(true);
        }
    }

    public final void g0(ArrayList arrayList, ksc kscVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        rbc b = rbc.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            kscVar.V();
            String M0 = on6.M0(2131743640, null);
            zqc zqcVar = new zqc(9);
            zqcVar.d = -1;
            zqcVar.m = M0;
            zqcVar.N(this.h);
            arrayList.add(zqcVar);
            kscVar.U();
            arrayList.add(zqc.E(on6.a0(null, null, 2131743639, b.d(this.n, true))));
        }
        kscVar.V();
        if (!z) {
            arrayList.add(zqc.v(on6.M0(2131743638, null)));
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
            CharSequence e = rbc.e(tL_timezone, false);
            if (z) {
                String replace = cm.L3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = cm.L3(this.e).toLowerCase();
                if (le9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = cm.x1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = rbc.f(tL_timezone);
            zqc zqcVar2 = new zqc(10);
            zqcVar2.d = i;
            zqcVar2.m = e;
            zqcVar2.o = f;
            zqcVar2.N(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            zqcVar2.g = z2;
            arrayList.add(zqcVar2);
            z3 = false;
            i++;
        }
        kscVar.U();
        if (z3) {
            arrayList.add(zqc.m(this.b));
        } else {
            arrayList.add(zqc.E(null));
        }
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(zqc zqcVar, View view) {
        if (zqcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                cd5 cd5Var = this.c;
                if (cd5Var != null) {
                    cd5Var.a(str);
                }
            }
            ((f3c) view).setChecked(this.h);
            this.a.k3.O(true);
        } else if (view.isEnabled()) {
            rbc b = rbc.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = zqcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(zqcVar.d)).id;
                    this.n = str2;
                    cd5 cd5Var2 = this.c;
                    if (cd5Var2 != null) {
                        cd5Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.w(true);
                    }
                    this.a.k3.O(true);
                }
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = rbc.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, v18.u3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v18.u3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
