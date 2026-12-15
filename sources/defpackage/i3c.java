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
public final class i3c extends e implements qv7 {
    public akc a;
    public LinearLayout b;
    public o85 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    public final void a0(ArrayList arrayList, vjc vjcVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        j3c b = j3c.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            vjcVar.V();
            String M0 = ki6.M0(2131743676, null);
            kic kicVar = new kic(9);
            kicVar.d = -1;
            kicVar.m = M0;
            kicVar.N(this.h);
            arrayList.add(kicVar);
            vjcVar.U();
            arrayList.add(kic.E(ki6.a0(null, null, 2131743675, b.d(this.n, true))));
        }
        vjcVar.V();
        if (!z) {
            arrayList.add(kic.v(ki6.M0(2131743674, null)));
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
            CharSequence e = j3c.e(tL_timezone, false);
            if (z) {
                String replace = bm.L3(tL_timezone.name).toLowerCase().replace("/", " ");
                String lowerCase = bm.L3(this.e).toLowerCase();
                if (ss9.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    e = bm.x1(e, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = j3c.f(tL_timezone);
            kic kicVar2 = new kic(10);
            kicVar2.d = i;
            kicVar2.m = e;
            kicVar2.o = f;
            kicVar2.N(TextUtils.equals(tL_timezone.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            kicVar2.g = z2;
            arrayList.add(kicVar2);
            z3 = false;
            i++;
        }
        vjcVar.U();
        if (z3) {
            arrayList.add(kic.m(this.b));
        } else {
            arrayList.add(kic.E(null));
        }
    }

    public final void b0(kic kicVar, View view) {
        if (kicVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                o85 o85Var = this.c;
                if (o85Var != null) {
                    o85Var.a(str);
                }
            }
            ((evb) view).setChecked(this.h);
            this.a.h3.O(true);
        } else if (view.isEnabled()) {
            j3c b = j3c.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = kicVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((TLRPC.TL_timezone) arrayList.get(kicVar.d)).id;
                    this.n = str2;
                    o85 o85Var2 = this.c;
                    if (o85Var2 != null) {
                        o85Var2.a(str2);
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
        this.simpleActionBar.setTitle(ki6.M0(2131743672, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 20));
        lva a = this.simpleActionBar.D().a(1, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 23);
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        FrameLayout frameLayout = new FrameLayout(context);
        akc akcVar = new akc(this, new i9b(this, (byte) 8), new h3c(this, (byte) 0), null);
        this.a = akcVar;
        akcVar.y1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, l3f.c(-1.0f, -1));
        this.a.setOnScrollListener(new r8b(this, (byte) 6));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(bm.M(500.0f));
        mf0 mf0Var = new mf0(context);
        mf0Var.getImageReceiver().A1 = false;
        sy6.d0(this.currentAccount).f2(mf0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(mf0Var, l3f.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131743673, null));
        izb.X(textView, gyb.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, l3f.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        akc akcVar;
        vjc vjcVar;
        if (i == uv7.u3 && (akcVar = this.a) != null && (vjcVar = akcVar.h3) != null) {
            vjcVar.O(true);
        }
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.a;
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        String c = j3c.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, uv7.u3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, uv7.u3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
