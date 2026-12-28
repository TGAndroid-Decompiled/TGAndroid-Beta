package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class boe extends e implements uv7 {
    public t4f a;
    public LinearLayout b;
    public aa5 c;
    public boolean d;
    public String e;
    public String f;
    public boolean h;
    public String n;

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.simpleActionBar.setTitle(ki6.M0(2131743563, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 24));
        tta a = this.simpleActionBar.E().a(1, 2131232517);
        a.N();
        a.H0 = new s30(this, (byte) 24);
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        FrameLayout frameLayout = new FrameLayout(context);
        t4f t4fVar = new t4f(this, new o7b(this, (byte) 8), new uce(this, (byte) 6), null);
        this.a = t4fVar;
        t4fVar.z1();
        this.a.setSectionsDrawBackground(true);
        frameLayout.addView(this.a, nqh.c(-1.0f, -1));
        this.a.setOnScrollListener(new hsa(this, (byte) 11));
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        this.b.setMinimumHeight(nm.M(500.0f));
        cg0 cg0Var = new cg0(context);
        cg0Var.getImageReceiver().C1 = false;
        sy6.e0(this.currentAccount).g2(cg0Var, "RestrictedEmoji", "🌖", "130_130");
        this.b.addView(cg0Var, nqh.t(130, 130, 49, 0, 42, 0, 12));
        TextView textView = new TextView(context);
        textView.setText(ki6.M0(2131743564, null));
        cke.X(textView, aje.s6, this.resourceProvider);
        textView.setTextSize(1, 15.0f);
        this.b.addView(textView, nqh.t(-2, -2, 49, 0, 0, 0, 0));
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        t4f t4fVar;
        o4f o4fVar;
        if (i == yv7.x3 && (t4fVar = this.a) != null && (o4fVar = t4fVar.j3) != null) {
            o4fVar.O(true);
        }
    }

    @Override
    public final kf9 getListViewForSimpleGlass() {
        return this.a;
    }

    public final void h0(ArrayList arrayList, o4f o4fVar) {
        boolean z;
        boolean z2;
        if (this.d && !TextUtils.isEmpty(this.e)) {
            z = true;
        } else {
            z = false;
        }
        coe b = coe.b(this.currentAccount);
        ArrayList arrayList2 = b.d;
        if (!z) {
            o4fVar.V();
            String M0 = ki6.M0(2131743567, null);
            d3f d3fVar = new d3f(9);
            d3fVar.d = -1;
            d3fVar.m = M0;
            d3fVar.N(this.h);
            arrayList.add(d3fVar);
            o4fVar.U();
            arrayList.add(d3f.E(ki6.a0(null, null, 2131743566, b.e(this.n, true))));
        }
        o4fVar.V();
        if (!z) {
            arrayList.add(d3f.v(ki6.M0(2131743565, null)));
        }
        boolean z3 = true;
        int i = 0;
        while (true) {
            b.g();
            if (i >= arrayList2.size()) {
                break;
            }
            b.g();
            ksc kscVar = (ksc) arrayList2.get(i);
            CharSequence d = coe.d(kscVar, false);
            if (z) {
                String replace = nm.N3(kscVar.name).toLowerCase().replace("/", " ");
                String lowerCase = nm.N3(this.e).toLowerCase();
                if (g59.s(" ", lowerCase, replace) || replace.startsWith(lowerCase)) {
                    d = nm.y1(d, this.e, this.resourceProvider);
                } else {
                    i++;
                }
            }
            String f = coe.f(kscVar);
            d3f d3fVar2 = new d3f(10);
            d3fVar2.d = i;
            d3fVar2.m = d;
            d3fVar2.o = f;
            d3fVar2.N(TextUtils.equals(kscVar.id, this.n));
            if (this.h && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            d3fVar2.g = z2;
            arrayList.add(d3fVar2);
            z3 = false;
            i++;
        }
        o4fVar.U();
        if (z3) {
            arrayList.add(d3f.m(this.b));
        } else {
            arrayList.add(d3f.E(null));
        }
    }

    public final void i0(d3f d3fVar, View view) {
        if (d3fVar.d == -1) {
            boolean z = this.h;
            this.h = !z;
            if (!z) {
                String str = this.f;
                this.n = str;
                aa5 aa5Var = this.c;
                if (aa5Var != null) {
                    aa5Var.a(str);
                }
            }
            ((xfe) view).setChecked(this.h);
            this.a.j3.O(true);
        } else if (view.isEnabled()) {
            coe b = coe.b(this.currentAccount);
            ArrayList arrayList = b.d;
            int i = d3fVar.d;
            if (i >= 0) {
                b.g();
                if (i < arrayList.size()) {
                    b.g();
                    this.h = false;
                    String str2 = ((ksc) arrayList.get(d3fVar.d)).id;
                    this.n = str2;
                    aa5 aa5Var2 = this.c;
                    if (aa5Var2 != null) {
                        aa5Var2.a(str2);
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
        String c = coe.b(this.currentAccount).c();
        this.f = c;
        this.h = TextUtils.equals(c, this.n);
        getNotificationCenter().b(this, yv7.x3);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        getNotificationCenter().n(this, yv7.x3);
        super.onFragmentDestroy();
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
