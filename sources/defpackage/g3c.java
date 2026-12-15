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
public final class g3c extends e implements ov7 {
    public yjc a;
    public LinearLayout b;
    public m85 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void a0(ArrayList arrayList, tjc tjcVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        h3c b = h3c.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            tjcVar.V();
            String M0 = ii6.M0(2131743676, null);
            iic iicVar = new iic(9);
            iicVar.d = -1;
            iicVar.m = M0;
            iicVar.N(this.h);
            arrayList.add(iicVar);
            tjcVar.U();
            arrayList.add(iic.E(ii6.a0(null, null, 2131743675, b.d(this.n, true))));
        }
        tjcVar.V();
        if (!z) {
            arrayList.add(iic.v(ii6.M0(2131743674, null)));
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
            CharSequence e = h3c.e(tL_timezone, false);
            if (z) {
                String replace = bm.L3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = bm.L3(this.e).toLowerCase();
                if (qs9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = bm.x1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = h3c.f(tL_timezone);
            iic iicVar2 = new iic(10);
            iicVar2.d = i;
            iicVar2.m = e;
            iicVar2.o = f;
            iicVar2.N(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            iicVar2.g = z2;
            arrayList.add(iicVar2);
            z3 = false;
            i++;
        }
        tjcVar.U();
        if (z3) {
            arrayList.add(iic.m(this.b));
        } else {
            arrayList.add(iic.E(null));
        }
    }

    public final void b0(iic iicVar, View view) {
        if (iicVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                m85 m85Var = this.c;
                if (m85Var != null) {
                    m85Var.a(str);
                }
            }
            ((cvb) view).setChecked(this.h);
            this.a.h3.O(true);
        } else if (view.isEnabled()) {
            h3c b = h3c.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = iicVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(iicVar.d)).id;
                    this.n = str2;
                    m85 m85Var2 = this.c;
                    if (m85Var2 != null) {
                        m85Var2.a(str2);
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
        this.simpleActionBar.setTitle(ii6.M0(2131743672, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 20));
        jva a = this.simpleActionBar.D().a(1, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 23);
        a.setSearchFieldHint(ii6.M0(2131745476, null));
        FrameLayout frameLayout = new FrameLayout(context);
        yjc yjcVar = new yjc(this, new g9b(this, (byte) 8), new f3c(this, (byte) 0), null);
        this.a = yjcVar;
        yjcVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, j3f.c(-1.0f, -1));
        this.a.setOnScrollListener(new o8b(this, (byte) 6));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(bm.M(500.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.getImageReceiver().A1 = false;
        qy6.d0(this.currentAccount).f2(mf0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(mf0Var, j3f.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(ii6.M0(2131743673, null));
        gzb.X(textView, eyb.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, j3f.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yjc yjcVar;
        tjc tjcVar;
        if (i == sv7.u3 && (yjcVar = this.a) != null && (tjcVar = yjcVar.h3) != null) {
            tjcVar.O(true);
        }
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = h3c.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, sv7.u3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, sv7.u3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
