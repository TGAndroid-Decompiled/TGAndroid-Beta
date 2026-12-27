package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class axd extends e implements a38 {
    public cee a;
    public LinearLayout b;
    public ee5 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(qo6.M0(2131743563, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 21));
        u4b a = this.simpleActionBar.E().a(1, 2131232517);
        a.N();
        a.H0 = new h40(this, (byte) 23);
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        FrameLayout frameLayout = new FrameLayout(context);
        cee ceeVar = new cee(this, new sib(this, (byte) 8), new ryb(this, (byte) 8), null);
        this.a = ceeVar;
        ceeVar.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, tzg.c(-1.0f, -1));
        this.a.setOnScrollListener(new ncb(this, (byte) 7));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(an.M(500.0f));
        vg0 vg0Var = new vg0(context);
        vg0Var.getImageReceiver().C1 = false;
        q57.e0(this.currentAccount).g2(vg0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(vg0Var, tzg.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(qo6.M0(2131743564, null));
        qsd.X(textView, ord.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, tzg.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cee ceeVar;
        wde wdeVar;
        if (i == e38.x3 && (ceeVar = this.a) != null && (wdeVar = ceeVar.j3) != null) {
            wdeVar.O(true);
        }
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ArrayList arrayList, wde wdeVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        bxd b = bxd.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            wdeVar.V();
            String M0 = qo6.M0(2131743567, null);
            lce lceVar = new lce(9);
            lceVar.d = -1;
            lceVar.m = M0;
            lceVar.N(this.h);
            arrayList.add(lceVar);
            wdeVar.U();
            arrayList.add(lce.E(qo6.a0(null, null, 2131743566, b.e(this.n, true))));
        }
        wdeVar.V();
        if (!z) {
            arrayList.add(lce.v(qo6.M0(2131743565, null)));
        }
        boolean z3 = true;
        int i = 0;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            p9c p9cVar = (p9c) arrayList2.get(i);
            CharSequence d = bxd.d(p9cVar, false);
            if (z) {
                String replace = an.N3(p9cVar.name).toLowerCase().replace("/", " ");
                String lowerCase = an.N3(this.e).toLowerCase();
                if (de9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    d = an.y1(d, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = bxd.f(p9cVar);
            lce lceVar2 = new lce(10);
            lceVar2.d = i;
            lceVar2.m = d;
            lceVar2.o = f;
            lceVar2.N(TextUtils.equals(p9cVar.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            lceVar2.g = z2;
            arrayList.add(lceVar2);
            z3 = false;
            i++;
        }
        wdeVar.U();
        if (z3) {
            arrayList.add(lce.m(this.b));
        } else {
            arrayList.add(lce.E(null));
        }
    }

    public final void i0(lce lceVar, View view) {
        if (lceVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                ee5 ee5Var = this.c;
                if (ee5Var != null) {
                    ee5Var.a(str);
                }
            }
            ((lod) view).setChecked(this.h);
            this.a.j3.O(true);
        } else if (view.isEnabled()) {
            bxd b = bxd.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = lceVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((p9c) arrayList.get(lceVar.d)).id;
                    this.n = str2;
                    ee5 ee5Var2 = this.c;
                    if (ee5Var2 != null) {
                        ee5Var2.a(str2);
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
        String c = bxd.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, e38.x3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, e38.x3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
