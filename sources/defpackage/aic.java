package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tlgen.TLMethod_channels_getInactiveChannels;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class aic extends e {
    public ValueAnimator H;
    public float I;
    public RadialProgressView J;
    public int K;
    public final int L;
    public final l3b M;
    public final ng9 N;
    public final jzb O;
    public PorterDuffColorFilter P;
    public int Q;
    public int R;
    public boolean S;
    public uo9 a;
    public uo9 b;
    public TextView c;
    public xhc d;
    public zhc e;
    public final ArrayList f;
    public final ArrayList h;
    public p89 n;
    public ca4 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public bic y;

    public aic(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.L = cn.M(64.0f);
        this.M = new l3b(this, (byte) 10);
        this.N = new ng9(this, (byte) 25);
        this.O = new jzb(this, (byte) 9);
        this.arguments = dg9.i(i, "type");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.j7));
        hashSet.add(Integer.valueOf(l8c.zi));
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.F6));
        hashSet.add(Integer.valueOf(l8c.U6));
        hashSet.add(Integer.valueOf(l8c.V6));
        hashSet.add(Integer.valueOf(l8c.a9));
        hashSet.add(Integer.valueOf(l8c.g9));
        hashSet.add(Integer.valueOf(l8c.u8));
        hashSet.add(Integer.valueOf(l8c.p8));
        hashSet.add(Integer.valueOf(l8c.n8));
        hashSet.add(Integer.valueOf(l8c.m8));
    }

    @Override
    public final View createView(Context context) {
        this.K = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(xo6.M0(2131748614, null));
        this.actionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 22));
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new vhc(this);
        a.setContentDescription(xo6.M0(2131745395, null));
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        uo9 uo9Var = new uo9(context, null);
        this.a = uo9Var;
        uo9Var.setLayoutManager(new di6());
        uo9 uo9Var2 = this.a;
        xhc xhcVar = new xhc(this);
        this.d = xhcVar;
        uo9Var2.setAdapter(xhcVar);
        this.a.setClipToPadding(false);
        uo9 uo9Var3 = this.a;
        ng9 ng9Var = this.N;
        uo9Var3.setOnItemClickListener(ng9Var);
        uo9 uo9Var4 = this.a;
        jzb jzbVar = this.O;
        uo9Var4.setOnItemLongClickListener(jzbVar);
        uo9 uo9Var5 = new uo9(context, null);
        this.b = uo9Var5;
        uo9Var5.setLayoutManager(new di6());
        uo9 uo9Var6 = this.b;
        zhc zhcVar = new zhc(this);
        this.e = zhcVar;
        uo9Var6.setAdapter(zhcVar);
        this.b.setOnItemClickListener(ng9Var);
        this.b.setOnItemLongClickListener(jzbVar);
        this.b.setOnScrollListener(new ucb(this, (byte) 8));
        ca4 ca4Var = new ca4(context, null);
        this.r = ca4Var;
        ca4Var.setShowAtCenter(true);
        this.r.setText(xo6.M0(2131747733, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J = radialProgressView;
        frameLayout.addView(radialProgressView, mgf.c(-2.0f, -2));
        this.d.E();
        this.J.setVisibility(8);
        frameLayout.addView(this.a);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.addView(this.b);
        this.s.addView(this.r);
        this.s.setVisibility(8);
        frameLayout.addView(this.s);
        this.d.f();
        this.I = 0.0f;
        cn.h3(this.M, 500L);
        getConnectionsManager().sendRequest(new TLMethod_channels_getInactiveChannels(), new aka(this, (byte) 13));
        View view = this.fragmentView;
        int i = l8c.X5;
        n9c.h(i, null, view);
        p89 p89Var = new p89(context, (byte) 16);
        this.n = p89Var;
        p89Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        n9c.X(textView, l8c.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(cn.o());
        this.c.setBackground(d8c.f(l8c.xi, 4.0f));
        frameLayout.addView(this.n, mgf.e(-1, 64, 80));
        n9c.h(i, null, this.n);
        this.n.addView(this.c, mgf.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new rxa(this, (byte) 27));
        return this.fragmentView;
    }

    public final void g0() {
        int v0;
        if (this.c != null && ((v0 = l8c.v0(null, l8c.xi, false)) != this.R || this.S != l8c.I.o())) {
            this.S = l8c.I.o();
            this.R = v0;
            l8c.G1(this.c.getBackground(), v0, false);
            l8c.G1(this.c.getBackground(), d8c.b(v0), true);
        }
        RadialProgressView radialProgressView = this.J;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(l8c.v0(null, l8c.b6, false));
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 23);
        arrayList.add(new p9c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.w8));
        arrayList.add(new p9c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.x8));
        int i = l8c.Ji;
        arrayList.add(new p9c(this.a, 4, new Class[]{mp5.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, i));
        int i2 = l8c.c7;
        arrayList.add(new p9c(this.a, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        int i3 = l8c.d7;
        arrayList.add(new p9c(this.a, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i3));
        int i4 = l8c.e7;
        arrayList.add(new p9c(this.a, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i4));
        arrayList.add(new p9c(this.b, 4, new Class[]{mp5.class}, new String[]{"textView"}, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.b, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.b, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.b, 4, new Class[]{mp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (o9c) null, i4));
        arrayList.add(new p9c(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, l8c.W6));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.xi));
        arrayList.add(new p9c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, l8c.zi));
        return arrayList;
    }

    public final void h0() {
        try {
            if (this.a != null) {
                int v0 = l8c.v0(null, l8c.V6, false);
                if (this.P == null || this.Q != v0) {
                    this.Q = v0;
                    this.P = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof qva) && (childAt.getBackground() instanceof sr2)) {
                        l8c.A1(childAt.getBackground(), l8c.v0(null, l8c.U6, false), false);
                        Drawable drawable = ((sr2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.P);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g0();
            h0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
