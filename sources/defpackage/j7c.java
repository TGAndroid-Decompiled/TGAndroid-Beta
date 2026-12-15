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
public final class j7c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final aua J;
    public final gc9 K;
    public final d3c L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public dg9 a;
    public dg9 b;
    public TextView c;
    public g7c d;
    public i7c e;
    public final ArrayList f;
    public final ArrayList h;
    public j09 n;
    public b64 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public k7c y;

    public j7c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = bm.M(64.0f);
        this.J = new aua(this, (byte) 9);
        this.K = new gc9(this, (byte) 24);
        this.L = new d3c(this, (byte) 2);
        this.arguments = d37.j(i, "type");
    }

    public final void a0() {
        int v0;
        if (this.c != null && ((v0 = cyb.v0(null, cyb.xi, false)) != this.O || this.P != cyb.I.o())) {
            this.P = cyb.I.o();
            this.O = v0;
            cyb.F1(this.c.getBackground(), v0, false);
            cyb.F1(this.c.getBackground(), uxb.b(v0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(cyb.v0(null, cyb.b6, false));
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.j7));
        hashSet.add(Integer.valueOf(cyb.zi));
        hashSet.add(Integer.valueOf(cyb.O7));
        hashSet.add(Integer.valueOf(cyb.N7));
        hashSet.add(Integer.valueOf(cyb.M7));
        hashSet.add(Integer.valueOf(cyb.L7));
        hashSet.add(Integer.valueOf(cyb.K7));
        hashSet.add(Integer.valueOf(cyb.J7));
        hashSet.add(Integer.valueOf(cyb.I7));
        hashSet.add(Integer.valueOf(cyb.D7));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.F6));
        hashSet.add(Integer.valueOf(cyb.U6));
        hashSet.add(Integer.valueOf(cyb.V6));
        hashSet.add(Integer.valueOf(cyb.a9));
        hashSet.add(Integer.valueOf(cyb.g9));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.m8));
    }

    public final void b0() {
        try {
            if (this.a != null) {
                int v0 = cyb.v0(null, cyb.V6, false);
                if (this.M == null || this.N != v0) {
                    this.N = v0;
                    this.M = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof zla) && (childAt.getBackground() instanceof lp2)) {
                        cyb.z1(childAt.getBackground(), cyb.v0(null, cyb.U6, false), false);
                        Drawable drawable = ((lp2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(hi6.M0(2131748696, null));
        this.actionBar.setActionBarMenuOnItemClick(new ow8(this, (byte) 21));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new e7c(this);
        a.setContentDescription(hi6.M0(2131745476, null));
        a.setSearchFieldHint(hi6.M0(2131745476, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        dg9 dg9Var = new dg9(context, null);
        this.a = dg9Var;
        dg9Var.setLayoutManager(new nb6());
        dg9 dg9Var2 = this.a;
        g7c g7cVar = new g7c(this);
        this.d = g7cVar;
        dg9Var2.setAdapter(g7cVar);
        this.a.setClipToPadding(false);
        dg9 dg9Var3 = this.a;
        gc9 gc9Var = this.K;
        dg9Var3.setOnItemClickListener(gc9Var);
        dg9 dg9Var4 = this.a;
        d3c d3cVar = this.L;
        dg9Var4.setOnItemLongClickListener(d3cVar);
        dg9 dg9Var5 = new dg9(context, null);
        this.b = dg9Var5;
        dg9Var5.setLayoutManager(new nb6());
        dg9 dg9Var6 = this.b;
        i7c i7cVar = new i7c(this);
        this.e = i7cVar;
        dg9Var6.setAdapter(i7cVar);
        this.b.setOnItemClickListener(gc9Var);
        this.b.setOnItemLongClickListener(d3cVar);
        this.b.setOnScrollListener(new n8b(this, (byte) 7));
        b64 b64Var = new b64(context, null);
        this.r = b64Var;
        b64Var.setShowAtCenter(true);
        this.r.setText(hi6.M0(2131747813, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, h3f.c(-2.0f, -2));
        this.d.E();
        this.G.setVisibility(8);
        frameLayout.addView(this.a);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.addView(this.b);
        this.s.addView(this.r);
        this.s.setVisibility(8);
        frameLayout.addView(this.s);
        this.d.f();
        this.F = 0.0f;
        bm.g3(this.J, 500L);
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new uv9(this, (byte) 15));
        View view = this.fragmentView;
        int i = cyb.X5;
        ezb.h(i, null, view);
        j09 j09Var = new j09(context, (byte) 17);
        this.n = j09Var;
        j09Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        ezb.X(textView, cyb.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(bm.o());
        this.c.setBackground(uxb.f(cyb.xi, 4.0f));
        frameLayout.addView(this.n, h3f.e(-1, 64, 80));
        ezb.h(i, null, this.n);
        this.n.addView(this.c, h3f.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new mra(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 23);
        arrayList.add(new gzb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.w8));
        arrayList.add(new gzb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.x8));
        int i = cyb.Ji;
        arrayList.add(new gzb(this.a, 4, new Class[]{jj5.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, i));
        int i2 = cyb.c7;
        arrayList.add(new gzb(this.a, 4, new Class[]{jj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i2));
        int i3 = cyb.d7;
        arrayList.add(new gzb(this.a, 4, new Class[]{jj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i3));
        int i4 = cyb.e7;
        arrayList.add(new gzb(this.a, 4, new Class[]{jj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i4));
        arrayList.add(new gzb(this.b, 4, new Class[]{jj5.class}, new String[]{"textView"}, (Drawable[]) null, (fzb) null, i));
        arrayList.add(new gzb(this.b, 4, new Class[]{jj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i2));
        arrayList.add(new gzb(this.b, 4, new Class[]{jj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i3));
        arrayList.add(new gzb(this.b, 4, new Class[]{jj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (fzb) null, i4));
        arrayList.add(new gzb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (fzb) null, cyb.W6));
        arrayList.add(new gzb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.xi));
        arrayList.add(new gzb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, cyb.zi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a0();
            b0();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
