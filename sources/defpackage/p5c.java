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
public final class p5c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final fsa J;
    public final lb9 K;
    public final j1c L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public hf9 a;
    public hf9 b;
    public TextView c;
    public m5c d;
    public o5c e;
    public final ArrayList f;
    public final ArrayList h;
    public mz8 n;
    public n54 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public q5c y;

    public p5c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = bm.M(64.0f);
        this.J = new fsa(this, (byte) 9);
        this.K = new lb9(this, (byte) 24);
        this.L = new j1c(this, (byte) 2);
        this.arguments = j07.j(i, "type");
    }

    public final void Z() {
        int x0;
        if (this.c != null && ((x0 = nwb.x0(null, nwb.Di, false)) != this.O || this.P != nwb.I.o())) {
            this.P = nwb.I.o();
            this.O = x0;
            nwb.H1(this.c.getBackground(), x0, false);
            nwb.H1(this.c.getBackground(), ewb.b(x0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(nwb.x0(null, nwb.h6, false));
        }
    }

    public final void a0() {
        try {
            if (this.a != null) {
                int x0 = nwb.x0(null, nwb.b7, false);
                if (this.M == null || this.N != x0) {
                    this.N = x0;
                    this.M = new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof ska) && (childAt.getBackground() instanceof zo2)) {
                        nwb.B1(childAt.getBackground(), nwb.x0(null, nwb.a7, false), false);
                        Drawable drawable = ((zo2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.p7));
        hashSet.add(Integer.valueOf(nwb.Fi));
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.a7));
        hashSet.add(Integer.valueOf(nwb.b7));
        hashSet.add(Integer.valueOf(nwb.g9));
        hashSet.add(Integer.valueOf(nwb.m9));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.v8));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(kh6.M0(2131748713, null));
        this.actionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 21));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new k5c(this);
        a.setContentDescription(kh6.M0(2131745500, null));
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        hf9 hf9Var = new hf9(context, null);
        this.a = hf9Var;
        hf9Var.setLayoutManager(new ra6());
        hf9 hf9Var2 = this.a;
        m5c m5cVar = new m5c(this);
        this.d = m5cVar;
        hf9Var2.setAdapter(m5cVar);
        this.a.setClipToPadding(false);
        hf9 hf9Var3 = this.a;
        lb9 lb9Var = this.K;
        hf9Var3.setOnItemClickListener(lb9Var);
        hf9 hf9Var4 = this.a;
        j1c j1cVar = this.L;
        hf9Var4.setOnItemLongClickListener(j1cVar);
        hf9 hf9Var5 = new hf9(context, null);
        this.b = hf9Var5;
        hf9Var5.setLayoutManager(new ra6());
        hf9 hf9Var6 = this.b;
        o5c o5cVar = new o5c(this);
        this.e = o5cVar;
        hf9Var6.setAdapter(o5cVar);
        this.b.setOnItemClickListener(lb9Var);
        this.b.setOnItemLongClickListener(j1cVar);
        this.b.setOnScrollListener(new c7b(this, (byte) 7));
        n54 n54Var = new n54(context, null);
        this.r = n54Var;
        n54Var.setShowAtCenter(true);
        this.r.setText(kh6.M0(2131747837, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, k1f.c(-2.0f, -2));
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
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new uu9(this, (byte) 15));
        View view = this.fragmentView;
        int i = nwb.d6;
        lxb.h(i, null, view);
        mz8 mz8Var = new mz8(context, (byte) 17);
        this.n = mz8Var;
        mz8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        lxb.X(textView, nwb.Hi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(bm.o());
        this.c.setBackground(ewb.f(nwb.Di, 4.0f));
        frameLayout.addView(this.n, k1f.e(-1, 64, 80));
        lxb.h(i, null, this.n);
        this.n.addView(this.c, k1f.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new lra(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        c20 c20Var = new c20(this, (byte) 23);
        arrayList.add(new nxb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.C8));
        arrayList.add(new nxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.D8));
        int i = nwb.Pi;
        arrayList.add(new nxb(this.a, 4, new Class[]{ni5.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, i));
        int i2 = nwb.i7;
        arrayList.add(new nxb(this.a, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        int i3 = nwb.j7;
        arrayList.add(new nxb(this.a, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i3));
        int i4 = nwb.k7;
        arrayList.add(new nxb(this.a, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i4));
        arrayList.add(new nxb(this.b, 4, new Class[]{ni5.class}, new String[]{"textView"}, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.b, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.b, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.b, 4, new Class[]{ni5.class}, new String[]{"checkBox"}, (Drawable[]) null, (mxb) null, i4));
        arrayList.add(new nxb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.c7));
        arrayList.add(new nxb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.Di));
        arrayList.add(new nxb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, c20Var, nwb.Fi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            Z();
            a0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
