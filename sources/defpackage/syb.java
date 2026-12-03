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
public final class syb extends e implements zr7 {
    public pfc a;
    public LinearLayout b;
    public t65 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void Z(ArrayList arrayList, kfc kfcVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        uyb b = uyb.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            kfcVar.V();
            String M0 = of6.M0(2131743759, null);
            bec becVar = new bec(9);
            becVar.d = -1;
            becVar.m = M0;
            becVar.M(this.h);
            arrayList.add(becVar);
            kfcVar.U();
            arrayList.add(bec.D(of6.a0(null, null, 2131743758, b.d(this.n, true))));
        }
        kfcVar.V();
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
            CharSequence e = uyb.e(tL_timezone, false);
            if (z) {
                String replace = ol.J3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = ol.J3(this.e).toLowerCase();
                if (cn9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = ol.v1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = uyb.f(tL_timezone);
            bec becVar2 = new bec(10);
            becVar2.d = i;
            becVar2.m = e;
            becVar2.o = f;
            becVar2.M(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            becVar2.g = z2;
            arrayList.add(becVar2);
            z3 = false;
            i++;
        }
        kfcVar.U();
        if (z3) {
            arrayList.add(bec.m(this.b));
        } else {
            arrayList.add(bec.D(null));
        }
    }

    public final void a0(bec becVar, View view) {
        if (becVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                t65 t65Var = this.c;
                if (t65Var != null) {
                    t65Var.a(str);
                }
            }
            ((tqb) view).setChecked(this.h);
            this.a.g3.O(true);
        } else if (view.isEnabled()) {
            uyb b = uyb.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = becVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(becVar.d)).id;
                    this.n = str2;
                    t65 t65Var2 = this.c;
                    if (t65Var2 != null) {
                        t65Var2.a(str2);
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
        this.simpleActionBar.setTitle(of6.M0(2131743755, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new at8(this, (byte) 20));
        hra a = this.simpleActionBar.E().a(1, 2131232506);
        a.N();
        a.E0 = new o20(this, (byte) 23);
        a.setSearchFieldHint(of6.M0(2131745551, null));
        FrameLayout frameLayout = new FrameLayout(context);
        pfc pfcVar = new pfc(this, new z9b(this, (byte) 7), new woa(this, (byte) 29), null);
        this.a = pfcVar;
        pfcVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, sye.c(-1.0f, -1));
        this.a.setOnScrollListener(new p6b(this, (byte) 4));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(ol.M(500.0f));
        af0 af0Var = new af0(context);
        af0Var.getImageReceiver().A1 = false;
        gw6.d0(this.currentAccount).f2(af0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(af0Var, sye.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(of6.M0(2131743756, null));
        uub.X(textView, wtb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, sye.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pfc pfcVar;
        kfc kfcVar;
        if (i == ds7.s3 && (pfcVar = this.a) != null && (kfcVar = pfcVar.g3) != null) {
            kfcVar.O(true);
        }
    }

    @Override
    public final lc9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = uyb.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, ds7.s3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ds7.s3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
