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
public final class mvb extends e implements ap7 {
    public hcc a;
    public LinearLayout b;
    public s45 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void X(ArrayList arrayList, ccc cccVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        ovb b = ovb.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            cccVar.V();
            String M0 = sc6.M0(2131743765, null);
            tac tacVar = new tac(9);
            tacVar.d = -1;
            tacVar.m = M0;
            tacVar.L(this.h);
            arrayList.add(tacVar);
            cccVar.U();
            arrayList.add(tac.C(sc6.a0(null, null, 2131743764, b.d(this.n, true))));
        }
        cccVar.V();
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
            CharSequence e = ovb.e(tL_timezone, false);
            if (z) {
                String replace = gl.J3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = gl.J3(this.e).toLowerCase();
                if (ck9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = gl.v1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = ovb.f(tL_timezone);
            tac tacVar2 = new tac(10);
            tacVar2.d = i;
            tacVar2.m = e;
            tacVar2.o = f;
            tacVar2.L(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            tacVar2.g = z2;
            arrayList.add(tacVar2);
            z3 = false;
            i++;
        }
        cccVar.U();
        if (z3) {
            arrayList.add(tac.m(this.b));
        } else {
            arrayList.add(tac.C(null));
        }
    }

    public final void Y(tac tacVar, View view) {
        if (tacVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                s45 s45Var = this.c;
                if (s45Var != null) {
                    s45Var.a(str);
                }
            }
            ((lnb) view).setChecked(this.h);
            this.a.g3.O(true);
        } else if (view.isEnabled()) {
            ovb b = ovb.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = tacVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(tacVar.d)).id;
                    this.n = str2;
                    s45 s45Var2 = this.c;
                    if (s45Var2 != null) {
                        s45Var2.a(str2);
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
        this.simpleActionBar.setTitle(sc6.M0(2131743761, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 21));
        doa a = this.simpleActionBar.v().a(1, 2131232505);
        a.N();
        a.C0 = new q10(this, (byte) 23);
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        FrameLayout frameLayout = new FrameLayout(context);
        hcc hccVar = new hcc(this, new bbb(this, (byte) 6), new lvb(this, (byte) 0), null);
        this.a = hccVar;
        hccVar.u1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, que.c(-1.0f, -1));
        this.a.setOnScrollListener(new v6b(this, (byte) 3));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(gl.M(500.0f));
        de0 de0Var = new de0(context);
        de0Var.getImageReceiver().A1 = false;
        ot6.d0(this.currentAccount).f2(de0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(de0Var, que.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(sc6.M0(2131743762, null));
        nrb.X(textView, pqb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, que.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hcc hccVar;
        ccc cccVar;
        if (i == ep7.t3 && (hccVar = this.a) != null && (cccVar = hccVar.g3) != null) {
            cccVar.O(true);
        }
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = ovb.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, ep7.t3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ep7.t3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
