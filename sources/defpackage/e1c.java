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
public final class e1c extends e implements nu7 {
    public whc a;
    public LinearLayout b;
    public t75 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void a0(ArrayList arrayList, rhc rhcVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        f1c b = f1c.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            rhcVar.V();
            String M0 = jh6.M0(2131743692, null);
            ggc ggcVar = new ggc(9);
            ggcVar.d = -1;
            ggcVar.m = M0;
            ggcVar.M(this.h);
            arrayList.add(ggcVar);
            rhcVar.U();
            arrayList.add(ggc.D(jh6.a0(null, null, 2131743691, b.d(this.n, true))));
        }
        rhcVar.V();
        if (!z) {
            arrayList.add(ggc.v(jh6.M0(2131743690, null)));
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
            CharSequence e = f1c.e(tL_timezone, false);
            if (z) {
                String replace = am.L3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = am.L3(this.e).toLowerCase();
                if (gp9.t(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = am.x1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = f1c.f(tL_timezone);
            ggc ggcVar2 = new ggc(10);
            ggcVar2.d = i;
            ggcVar2.m = e;
            ggcVar2.o = f;
            ggcVar2.M(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            ggcVar2.g = z2;
            arrayList.add(ggcVar2);
            z3 = false;
            i++;
        }
        rhcVar.U();
        if (z3) {
            arrayList.add(ggc.m(this.b));
        } else {
            arrayList.add(ggc.D(null));
        }
    }

    public final void b0(ggc ggcVar, View view) {
        if (ggcVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                t75 t75Var = this.c;
                if (t75Var != null) {
                    t75Var.a(str);
                }
            }
            ((ftb) view).setChecked(this.h);
            this.a.h3.O(true);
        } else if (view.isEnabled()) {
            f1c b = f1c.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = ggcVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(ggcVar.d)).id;
                    this.n = str2;
                    t75 t75Var2 = this.c;
                    if (t75Var2 != null) {
                        t75Var2.a(str2);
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
        this.simpleActionBar.setTitle(jh6.M0(2131743688, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 20));
        xta a = this.simpleActionBar.D().a(1, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 23);
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        FrameLayout frameLayout = new FrameLayout(context);
        whc whcVar = new whc(this, new p7b(this, (byte) 8), new cyb(this, (byte) 1), null);
        this.a = whcVar;
        whcVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, b1f.c(-1.0f, -1));
        this.a.setOnScrollListener(new y6b(this, (byte) 6));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(am.M(500.0f));
        lf0 lf0Var = new lf0(context);
        lf0Var.getImageReceiver().A1 = false;
        rx6.d0(this.currentAccount).f2(lf0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(lf0Var, b1f.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(jh6.M0(2131743689, null));
        hxb.X(textView, jwb.y6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, b1f.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        whc whcVar;
        rhc rhcVar;
        if (i == ru7.u3 && (whcVar = this.a) != null && (rhcVar = whcVar.h3) != null) {
            rhcVar.O(true);
        }
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = f1c.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, ru7.u3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, ru7.u3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
