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
public final class vdc extends e implements f38 {
    public yuc a;
    public LinearLayout b;
    public je5 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(xo6.M0(2131743560, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 21));
        c5b a = this.simpleActionBar.E().a(1, 2131232517);
        a.N();
        a.H0 = new j40(this, (byte) 23);
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        FrameLayout frameLayout = new FrameLayout(context);
        yuc yucVar = new yuc(this, new zib(this, (byte) 8), new jzb(this, (byte) 7), null);
        this.a = yucVar;
        yucVar.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, mgf.c(-1.0f, -1));
        this.a.setOnScrollListener(new ucb(this, (byte) 7));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(cn.M(500.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.getImageReceiver().C1 = false;
        x57.e0(this.currentAccount).g2(yg0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(yg0Var, mgf.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131743561, null));
        n9c.X(textView, l8c.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, mgf.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yuc yucVar;
        suc sucVar;
        if (i == j38.x3 && (yucVar = this.a) != null && (sucVar = yucVar.j3) != null) {
            sucVar.O(true);
        }
    }

    public final void g0(ArrayList arrayList, suc sucVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        wdc b = wdc.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            sucVar.V();
            String M0 = xo6.M0(2131743564, null);
            htc htcVar = new htc(9);
            htcVar.d = -1;
            htcVar.m = M0;
            htcVar.N(this.h);
            arrayList.add(htcVar);
            sucVar.U();
            arrayList.add(htc.E(xo6.a0(null, null, 2131743563, b.d(this.n, true))));
        }
        sucVar.V();
        if (!z) {
            arrayList.add(htc.v(xo6.M0(2131743562, null)));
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
            CharSequence e = wdc.e(tL_timezone, false);
            if (z) {
                String replace = cn.M3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = cn.M3(this.e).toLowerCase();
                if (dg9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = cn.y1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = wdc.f(tL_timezone);
            htc htcVar2 = new htc(10);
            htcVar2.d = i;
            htcVar2.m = e;
            htcVar2.o = f;
            htcVar2.N(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            htcVar2.g = z2;
            arrayList.add(htcVar2);
            z3 = false;
            i++;
        }
        sucVar.U();
        if (z3) {
            arrayList.add(htc.m(this.b));
        } else {
            arrayList.add(htc.E(null));
        }
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(htc htcVar, View view) {
        if (htcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                je5 je5Var = this.c;
                if (je5Var != null) {
                    je5Var.a(str);
                }
            }
            ((g5c) view).setChecked(this.h);
            this.a.j3.O(true);
        } else if (view.isEnabled()) {
            wdc b = wdc.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = htcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(htcVar.d)).id;
                    this.n = str2;
                    je5 je5Var2 = this.c;
                    if (je5Var2 != null) {
                        je5Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.y(true);
                    }
                    this.a.j3.O(true);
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
        String c = wdc.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, j38.x3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, j38.x3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
