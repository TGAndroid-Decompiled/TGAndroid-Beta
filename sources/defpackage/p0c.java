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
public final class p0c extends e implements ut7 {
    public mhc a;
    public LinearLayout b;
    public j75 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Z(ArrayList arrayList, hhc hhcVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        q0c b = q0c.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            hhcVar.V();
            String M0 = fg6.M0(2131743715, null);
            yfc yfcVar = new yfc(9);
            yfcVar.d = -1;
            yfcVar.m = M0;
            yfcVar.M(this.h);
            arrayList.add(yfcVar);
            hhcVar.U();
            arrayList.add(yfc.D(fg6.a0(null, null, 2131743714, b.d(this.n, true))));
        }
        hhcVar.V();
        if (!z) {
            arrayList.add(yfc.v(fg6.M0(2131743713, null)));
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
            CharSequence e = q0c.e(tL_timezone, false);
            if (z) {
                String replace = ul.K3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = ul.K3(this.e).toLowerCase();
                if (to9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = ul.w1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = q0c.f(tL_timezone);
            yfc yfcVar2 = new yfc(10);
            yfcVar2.d = i;
            yfcVar2.m = e;
            yfcVar2.o = f;
            yfcVar2.M(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            yfcVar2.g = z2;
            arrayList.add(yfcVar2);
            z3 = false;
            i++;
        }
        hhcVar.U();
        if (z3) {
            arrayList.add(yfc.m(this.b));
        } else {
            arrayList.add(yfc.D(null));
        }
    }

    public final void a0(yfc yfcVar, View view) {
        if (yfcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                j75 j75Var = this.c;
                if (j75Var != null) {
                    j75Var.a(str);
                }
            }
            ((osb) view).setChecked(this.h);
            this.a.h3.O(true);
        } else if (view.isEnabled()) {
            q0c b = q0c.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = yfcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(yfcVar.d)).id;
                    this.n = str2;
                    j75 j75Var2 = this.c;
                    if (j75Var2 != null) {
                        j75Var2.a(str2);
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
        this.simpleActionBar.setTitle(fg6.M0(2131743711, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 20));
        hta a = this.simpleActionBar.D().a(1, 2131232510);
        a.N();
        a.E0 = new u20(this, (byte) 24);
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        FrameLayout frameLayout = new FrameLayout(context);
        mhc mhcVar = new mhc(this, new x6b(this, (byte) 8), new rqa(this, (byte) 29), null);
        this.a = mhcVar;
        mhcVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, n0f.c(-1.0f, -1));
        this.a.setOnScrollListener(new y6b(this, (byte) 5));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(ul.M(500.0f));
        gf0 gf0Var = new gf0(context);
        gf0Var.getImageReceiver().A1 = false;
        yw6.d0(this.currentAccount).f2(gf0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(gf0Var, n0f.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(fg6.M0(2131743712, null));
        qwb.X(textView, svb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, n0f.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mhc mhcVar;
        hhc hhcVar;
        if (i == yt7.u3 && (mhcVar = this.a) != null && (hhcVar = mhcVar.h3) != null) {
            hhcVar.O(true);
        }
    }

    @Override
    public final ce9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = q0c.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, yt7.u3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yt7.u3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
