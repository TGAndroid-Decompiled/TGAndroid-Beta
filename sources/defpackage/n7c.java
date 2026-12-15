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
public final class n7c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final dua J;
    public final jc9 K;
    public final h3c L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public gg9 a;
    public gg9 b;
    public TextView c;
    public k7c d;
    public m7c e;
    public final ArrayList f;
    public final ArrayList h;
    public m09 n;
    public c64 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public o7c y;

    public n7c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = bm.M(64.0f);
        this.J = new dua(this, (byte) 9);
        this.K = new jc9(this, (byte) 24);
        this.L = new h3c(this, (byte) 2);
        this.arguments = g37.j(i, "type");
    }

    public final void a0() {
        int v0;
        if (this.c != null && ((v0 = gyb.v0(null, gyb.xi, false)) != this.O || this.P != gyb.I.o())) {
            this.P = gyb.I.o();
            this.O = v0;
            gyb.F1(this.c.getBackground(), v0, false);
            gyb.F1(this.c.getBackground(), yxb.b(v0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(gyb.v0(null, gyb.b6, false));
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.j7));
        hashSet.add(Integer.valueOf(gyb.zi));
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.s6));
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.F6));
        hashSet.add(Integer.valueOf(gyb.U6));
        hashSet.add(Integer.valueOf(gyb.V6));
        hashSet.add(Integer.valueOf(gyb.a9));
        hashSet.add(Integer.valueOf(gyb.g9));
        hashSet.add(Integer.valueOf(gyb.u8));
        hashSet.add(Integer.valueOf(gyb.p8));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.m8));
    }

    public final void b0() {
        try {
            if (this.a != null) {
                int v0 = gyb.v0(null, gyb.V6, false);
                if (this.M == null || this.N != v0) {
                    this.N = v0;
                    this.M = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof cma) && (childAt.getBackground() instanceof lp2)) {
                        gyb.z1(childAt.getBackground(), gyb.v0(null, gyb.U6, false), false);
                        Drawable drawable = ((lp2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ki6.M0(2131748696, null));
        this.actionBar.setActionBarMenuOnItemClick(new rw8(this, (byte) 21));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new i7c(this);
        a.setContentDescription(ki6.M0(2131745476, null));
        a.setSearchFieldHint(ki6.M0(2131745476, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        gg9 gg9Var = new gg9(context, null);
        this.a = gg9Var;
        gg9Var.setLayoutManager(new qb6());
        gg9 gg9Var2 = this.a;
        k7c k7cVar = new k7c(this);
        this.d = k7cVar;
        gg9Var2.setAdapter(k7cVar);
        this.a.setClipToPadding(false);
        gg9 gg9Var3 = this.a;
        jc9 jc9Var = this.K;
        gg9Var3.setOnItemClickListener(jc9Var);
        gg9 gg9Var4 = this.a;
        h3c h3cVar = this.L;
        gg9Var4.setOnItemLongClickListener(h3cVar);
        gg9 gg9Var5 = new gg9(context, null);
        this.b = gg9Var5;
        gg9Var5.setLayoutManager(new qb6());
        gg9 gg9Var6 = this.b;
        m7c m7cVar = new m7c(this);
        this.e = m7cVar;
        gg9Var6.setAdapter(m7cVar);
        this.b.setOnItemClickListener(jc9Var);
        this.b.setOnItemLongClickListener(h3cVar);
        this.b.setOnScrollListener(new r8b(this, (byte) 7));
        c64 c64Var = new c64(context, null);
        this.r = c64Var;
        c64Var.setShowAtCenter(true);
        this.r.setText(ki6.M0(2131747813, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, l3f.c(-2.0f, -2));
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
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new xv9(this, (byte) 15));
        View view = this.fragmentView;
        int i = gyb.X5;
        izb.h(i, null, view);
        m09 m09Var = new m09(context, (byte) 17);
        this.n = m09Var;
        m09Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        izb.X(textView, gyb.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(bm.o());
        this.c.setBackground(yxb.f(gyb.xi, 4.0f));
        frameLayout.addView(this.n, l3f.e(-1, 64, 80));
        izb.h(i, null, this.n);
        this.n.addView(this.c, l3f.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new pra(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 23);
        arrayList.add(new kzb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.w8));
        arrayList.add(new kzb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.x8));
        int i = gyb.Ji;
        arrayList.add(new kzb(this.a, 4, new Class[]{mj5.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, i));
        int i2 = gyb.c7;
        arrayList.add(new kzb(this.a, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i2));
        int i3 = gyb.d7;
        arrayList.add(new kzb(this.a, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i3));
        int i4 = gyb.e7;
        arrayList.add(new kzb(this.a, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i4));
        arrayList.add(new kzb(this.b, 4, new Class[]{mj5.class}, new String[]{"textView"}, (Drawable[]) null, (jzb) null, i));
        arrayList.add(new kzb(this.b, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i2));
        arrayList.add(new kzb(this.b, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i3));
        arrayList.add(new kzb(this.b, 4, new Class[]{mj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (jzb) null, i4));
        arrayList.add(new kzb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (jzb) null, gyb.W6));
        arrayList.add(new kzb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, gyb.xi));
        arrayList.add(new kzb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, gyb.zi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a0();
            b0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
