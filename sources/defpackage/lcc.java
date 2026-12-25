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
public final class lcc extends e implements r28 {
    public ptc a;
    public LinearLayout b;
    public fe5 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(uo6.M0(2131743563, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 20));
        c4b a = this.simpleActionBar.F().a(1, 2131232517);
        a.N();
        a.H0 = new j40(this, (byte) 23);
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        FrameLayout frameLayout = new FrameLayout(context);
        ptc ptcVar = new ptc(this, new aib(this, (byte) 8), new p0c(this, (byte) 6), null);
        this.a = ptcVar;
        ptcVar.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, eff.c(-1.0f, -1));
        this.a.setOnScrollListener(new wbb(this, (byte) 7));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(cn.M(500.0f));
        yg0 yg0Var = new yg0(context);
        yg0Var.getImageReceiver().C1 = false;
        i57.e0(this.currentAccount).g2(yg0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(yg0Var, eff.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131743564, null));
        f8c.X(textView, d7c.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, eff.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ptc ptcVar;
        jtc jtcVar;
        if (i == v28.x3 && (ptcVar = this.a) != null && (jtcVar = ptcVar.j3) != null) {
            jtcVar.O(true);
        }
    }

    public final void g0(ArrayList arrayList, jtc jtcVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        mcc b = mcc.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            jtcVar.V();
            String M0 = uo6.M0(2131743567, null);
            yrc yrcVar = new yrc(9);
            yrcVar.d = -1;
            yrcVar.m = M0;
            yrcVar.N(this.h);
            arrayList.add(yrcVar);
            jtcVar.U();
            arrayList.add(yrc.E(uo6.a0(null, null, 2131743566, b.d(this.n, true))));
        }
        jtcVar.V();
        if (!z) {
            arrayList.add(yrc.v(uo6.M0(2131743565, null)));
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
            CharSequence e = mcc.e(tL_timezone, false);
            if (z) {
                String replace = cn.M3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = cn.M3(this.e).toLowerCase();
                if (hd9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = cn.y1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = mcc.f(tL_timezone);
            yrc yrcVar2 = new yrc(10);
            yrcVar2.d = i;
            yrcVar2.m = e;
            yrcVar2.o = f;
            yrcVar2.N(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            yrcVar2.g = z2;
            arrayList.add(yrcVar2);
            z3 = false;
            i++;
        }
        jtcVar.U();
        if (z3) {
            arrayList.add(yrc.m(this.b));
        } else {
            arrayList.add(yrc.E(null));
        }
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(yrc yrcVar, View view) {
        if (yrcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                fe5 fe5Var = this.c;
                if (fe5Var != null) {
                    fe5Var.a(str);
                }
            }
            ((a4c) view).setChecked(this.h);
            this.a.j3.O(true);
        } else if (view.isEnabled()) {
            mcc b = mcc.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = yrcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(yrcVar.d)).id;
                    this.n = str2;
                    fe5 fe5Var2 = this.c;
                    if (fe5Var2 != null) {
                        fe5Var2.a(str2);
                    }
                    if (this.d) {
                        this.simpleActionBar.z(true);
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
        String c = mcc.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, v28.x3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, v28.x3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
