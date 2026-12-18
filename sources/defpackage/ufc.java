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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class ufc extends e {
    public ValueAnimator H;
    public float I;
    public RadialProgressView J;
    public int K;
    public final int L;
    public final x1b M;
    public final fj9 N;
    public final t6c O;
    public PorterDuffColorFilter P;
    public int Q;
    public int R;
    public boolean S;
    public bn9 a;
    public bn9 b;
    public TextView c;
    public rfc d;
    public tfc e;
    public final ArrayList f;
    public final ArrayList h;
    public d79 n;
    public v84 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public vfc y;

    public ufc(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.L = cm.M(64.0f);
        this.M = new x1b(this, (byte) 9);
        this.N = new fj9(this, (byte) 24);
        this.O = new t6c(this, (byte) 4);
        this.arguments = le9.j(i, "type");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.j7));
        hashSet.add(Integer.valueOf(j6c.zi));
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.F6));
        hashSet.add(Integer.valueOf(j6c.U6));
        hashSet.add(Integer.valueOf(j6c.V6));
        hashSet.add(Integer.valueOf(j6c.a9));
        hashSet.add(Integer.valueOf(j6c.g9));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.p8));
        hashSet.add(Integer.valueOf(j6c.n8));
        hashSet.add(Integer.valueOf(j6c.m8));
    }

    @Override
    public final View createView(Context context) {
        this.K = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(on6.M0(2131748660, null));
        this.actionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 22));
        t7 a = this.actionBar.w().a(0, 2131232516);
        a.N();
        a.L = new pfc(this);
        a.setContentDescription(on6.M0(2131745440, null));
        a.setSearchFieldHint(on6.M0(2131745440, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bn9 bn9Var = new bn9(context, null);
        this.a = bn9Var;
        bn9Var.setLayoutManager(new ug6());
        bn9 bn9Var2 = this.a;
        rfc rfcVar = new rfc(this);
        this.d = rfcVar;
        bn9Var2.setAdapter(rfcVar);
        this.a.setClipToPadding(false);
        bn9 bn9Var3 = this.a;
        fj9 fj9Var = this.N;
        bn9Var3.setOnItemClickListener(fj9Var);
        bn9 bn9Var4 = this.a;
        t6c t6cVar = this.O;
        bn9Var4.setOnItemLongClickListener(t6cVar);
        bn9 bn9Var5 = new bn9(context, null);
        this.b = bn9Var5;
        bn9Var5.setLayoutManager(new ug6());
        bn9 bn9Var6 = this.b;
        tfc tfcVar = new tfc(this);
        this.e = tfcVar;
        bn9Var6.setAdapter(tfcVar);
        this.b.setOnItemClickListener(fj9Var);
        this.b.setOnItemLongClickListener(t6cVar);
        this.b.setOnScrollListener(new kgb(this, (byte) 7));
        v84 v84Var = new v84(context, null);
        this.r = v84Var;
        v84Var.setShowAtCenter(true);
        this.r.setText(on6.M0(2131747777, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J = radialProgressView;
        frameLayout.addView(radialProgressView, zdf.c(-2.0f, -2));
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
        cm.g3(this.M, 500L);
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new u2a(this, (byte) 15));
        View view = this.fragmentView;
        int i = j6c.X5;
        m7c.h(i, null, view);
        d79 d79Var = new d79(context, (byte) 16);
        this.n = d79Var;
        d79Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        m7c.X(textView, j6c.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(cm.o());
        this.c.setBackground(b6c.f(j6c.xi, 4.0f));
        frameLayout.addView(this.n, zdf.e(-1, 64, 80));
        m7c.h(i, null, this.n);
        this.n.addView(this.c, zdf.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new wya(this, (byte) 25));
        return this.fragmentView;
    }

    public final void g0() {
        int v0;
        if (this.c != null && ((v0 = j6c.v0(null, j6c.xi, false)) != this.R || this.S != j6c.I.o())) {
            this.S = j6c.I.o();
            this.R = v0;
            j6c.F1(this.c.getBackground(), v0, false);
            j6c.F1(this.c.getBackground(), b6c.b(v0), true);
        }
        RadialProgressView radialProgressView = this.J;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(j6c.v0(null, j6c.b6, false));
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        l20 l20Var = new l20(this, (byte) 23);
        arrayList.add(new o7c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.w8));
        arrayList.add(new o7c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.x8));
        int i = j6c.Ji;
        arrayList.add(new o7c(this.a, 4, new Class[]{fo5.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, i));
        int i2 = j6c.c7;
        arrayList.add(new o7c(this.a, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        int i3 = j6c.d7;
        arrayList.add(new o7c(this.a, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i3));
        int i4 = j6c.e7;
        arrayList.add(new o7c(this.a, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i4));
        arrayList.add(new o7c(this.b, 4, new Class[]{fo5.class}, new String[]{"textView"}, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.b, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.b, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.b, 4, new Class[]{fo5.class}, new String[]{"checkBox"}, (Drawable[]) null, (n7c) null, i4));
        arrayList.add(new o7c(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, j6c.W6));
        arrayList.add(new o7c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.xi));
        arrayList.add(new o7c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, l20Var, j6c.zi));
        return arrayList;
    }

    public final void h0() {
        try {
            if (this.a != null) {
                int v0 = j6c.v0(null, j6c.V6, false);
                if (this.P == null || this.Q != v0) {
                    this.Q = v0;
                    this.P = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof aua) && (childAt.getBackground() instanceof pq2)) {
                        j6c.z1(childAt.getBackground(), j6c.v0(null, j6c.U6, false), false);
                        Drawable drawable = ((pq2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.P);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g0();
            h0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
