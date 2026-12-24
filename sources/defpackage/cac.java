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
public final class cac extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final uva J;
    public final fe9 K;
    public final ztb L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public bi9 a;
    public bi9 b;
    public TextView c;
    public z9c d;
    public bac e;
    public final ArrayList f;
    public final ArrayList h;
    public y19 n;
    public a64 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public dac y;

    public cac(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = bm.M(64.0f);
        this.J = new uva(this, (byte) 10);
        this.K = new fe9(this, (byte) 24);
        this.L = new ztb(this, (byte) 7);
        this.arguments = j47.j(i, "type");
    }

    public final void Z() {
        int v0;
        if (this.c != null && ((v0 = p0c.v0(null, p0c.xi, false)) != this.O || this.P != p0c.I.o())) {
            this.P = p0c.I.o();
            this.O = v0;
            p0c.F1(this.c.getBackground(), v0, false);
            p0c.F1(this.c.getBackground(), g0c.b(v0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(p0c.v0(null, p0c.b6, false));
        }
    }

    public final void a0() {
        try {
            if (this.a != null) {
                int v0 = p0c.v0(null, p0c.V6, false);
                if (this.M == null || this.N != v0) {
                    this.N = v0;
                    this.M = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof aoa) && (childAt.getBackground() instanceof jp2)) {
                        p0c.z1(childAt.getBackground(), p0c.v0(null, p0c.U6, false), false);
                        Drawable drawable = ((jp2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.j7));
        hashSet.add(Integer.valueOf(p0c.zi));
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.F6));
        hashSet.add(Integer.valueOf(p0c.U6));
        hashSet.add(Integer.valueOf(p0c.V6));
        hashSet.add(Integer.valueOf(p0c.a9));
        hashSet.add(Integer.valueOf(p0c.g9));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.p8));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.m8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231248);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(wi6.M0(2131748647, null));
        this.actionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 22));
        t7 a = this.actionBar.w().a(0, 2131232516);
        a.N();
        a.I = new x9c(this);
        a.setContentDescription(wi6.M0(2131745426, null));
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        bi9 bi9Var = new bi9(context, null);
        this.a = bi9Var;
        bi9Var.setLayoutManager(new cc6());
        bi9 bi9Var2 = this.a;
        z9c z9cVar = new z9c(this);
        this.d = z9cVar;
        bi9Var2.setAdapter(z9cVar);
        this.a.setClipToPadding(false);
        bi9 bi9Var3 = this.a;
        fe9 fe9Var = this.K;
        bi9Var3.setOnItemClickListener(fe9Var);
        bi9 bi9Var4 = this.a;
        ztb ztbVar = this.L;
        bi9Var4.setOnItemLongClickListener(ztbVar);
        bi9 bi9Var5 = new bi9(context, null);
        this.b = bi9Var5;
        bi9Var5.setLayoutManager(new cc6());
        bi9 bi9Var6 = this.b;
        bac bacVar = new bac(this);
        this.e = bacVar;
        bi9Var6.setAdapter(bacVar);
        this.b.setOnItemClickListener(fe9Var);
        this.b.setOnItemLongClickListener(ztbVar);
        this.b.setOnScrollListener(new kab(this, (byte) 7));
        a64 a64Var = new a64(context, null);
        this.r = a64Var;
        a64Var.setShowAtCenter(true);
        this.r.setText(wi6.M0(2131747764, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, o6f.c(-2.0f, -2));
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
        bm.h3(this.J, 500L);
        getConnectionsManager().sendRequest(new TLMethod_channels_getInactiveChannels(), new mca(this, (byte) 13));
        View view = this.fragmentView;
        int i = p0c.X5;
        r1c.h(i, null, view);
        y19 y19Var = new y19(context, (byte) 16);
        this.n = y19Var;
        y19Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        r1c.X(textView, p0c.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(bm.o());
        this.c.setBackground(g0c.f(p0c.xi, 4.0f));
        frameLayout.addView(this.n, o6f.e(-1, 64, 80));
        r1c.h(i, null, this.n);
        this.n.addView(this.c, o6f.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new wsa(this, (byte) 26));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 23);
        arrayList.add(new t1c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.w8));
        arrayList.add(new t1c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.x8));
        int i = p0c.Ji;
        arrayList.add(new t1c(this.a, 4, new Class[]{xj5.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, i));
        int i2 = p0c.c7;
        arrayList.add(new t1c(this.a, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        int i3 = p0c.d7;
        arrayList.add(new t1c(this.a, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i3));
        int i4 = p0c.e7;
        arrayList.add(new t1c(this.a, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i4));
        arrayList.add(new t1c(this.b, 4, new Class[]{xj5.class}, new String[]{"textView"}, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.b, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.b, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.b, 4, new Class[]{xj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (s1c) null, i4));
        arrayList.add(new t1c(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, p0c.W6));
        arrayList.add(new t1c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.xi));
        arrayList.add(new t1c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, p0c.zi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            Z();
            a0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
