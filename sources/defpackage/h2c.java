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
public final class h2c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final apa J;
    public final l89 K;
    public final lyb L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public ub9 a;
    public ub9 b;
    public TextView c;
    public e2c d;
    public g2c e;
    public final ArrayList f;
    public final ArrayList h;
    public bw8 n;
    public j44 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public i2c y;

    public h2c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = gl.M(64.0f);
        this.J = new apa(this, (byte) 10);
        this.K = new l89(this, (byte) 23);
        this.L = new lyb(this, (byte) 1);
        this.arguments = rw6.j(i, "type");
    }

    public final void Z() {
        int w0;
        if (this.c != null && ((w0 = etb.w0(null, etb.Fi, false)) != this.O || this.P != etb.I.o())) {
            this.P = etb.I.o();
            this.O = w0;
            etb.F1(this.c.getBackground(), w0, false);
            etb.F1(this.c.getBackground(), wsb.b(w0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(etb.w0(null, etb.h6, false));
        }
    }

    public final void a0() {
        try {
            if (this.a != null) {
                int w0 = etb.w0(null, etb.b7, false);
                if (this.M == null || this.N != w0) {
                    this.N = w0;
                    this.M = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof pha) && (childAt.getBackground() instanceof co2)) {
                        etb.z1(childAt.getBackground(), etb.w0(null, etb.a7, false), false);
                        Drawable drawable = ((co2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.p7));
        hashSet.add(Integer.valueOf(etb.Hi));
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.G6));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.a7));
        hashSet.add(Integer.valueOf(etb.b7));
        hashSet.add(Integer.valueOf(etb.g9));
        hashSet.add(Integer.valueOf(etb.m9));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.v8));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ue6.M0(2131748721, null));
        this.actionBar.setActionBarMenuOnItemClick(new ms8(this, (byte) 21));
        r7 a = this.actionBar.x().a(0, 2131232506);
        a.N();
        a.I = new c2c(this);
        a.setContentDescription(ue6.M0(2131745551, null));
        a.setSearchFieldHint(ue6.M0(2131745551, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ub9 ub9Var = new ub9(context, null);
        this.a = ub9Var;
        ub9Var.setLayoutManager(new a86());
        ub9 ub9Var2 = this.a;
        e2c e2cVar = new e2c(this);
        this.d = e2cVar;
        ub9Var2.setAdapter(e2cVar);
        this.a.setClipToPadding(false);
        ub9 ub9Var3 = this.a;
        l89 l89Var = this.K;
        ub9Var3.setOnItemClickListener(l89Var);
        ub9 ub9Var4 = this.a;
        lyb lybVar = this.L;
        ub9Var4.setOnItemLongClickListener(lybVar);
        ub9 ub9Var5 = new ub9(context, null);
        this.b = ub9Var5;
        ub9Var5.setLayoutManager(new a86());
        ub9 ub9Var6 = this.b;
        g2c g2cVar = new g2c(this);
        this.e = g2cVar;
        ub9Var6.setAdapter(g2cVar);
        this.b.setOnItemClickListener(l89Var);
        this.b.setOnItemLongClickListener(lybVar);
        this.b.setOnScrollListener(new x5b(this, (byte) 5));
        j44 j44Var = new j44(context, null);
        this.r = j44Var;
        j44Var.setShowAtCenter(true);
        this.r.setText(ue6.M0(2131747885, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, vxe.c(-2.0f, -2));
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
        gl.e3(this.J, 500L);
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new su9(this, (byte) 14));
        View view = this.fragmentView;
        int i = etb.d6;
        cub.h(i, null, view);
        bw8 bw8Var = new bw8(context, (byte) 17);
        this.n = bw8Var;
        bw8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        cub.X(textView, etb.Ji, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(gl.o());
        this.c.setBackground(wsb.f(etb.Fi, 4.0f));
        frameLayout.addView(this.n, vxe.e(-1, 64, 80));
        cub.h(i, null, this.n);
        this.n.addView(this.c, vxe.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new nxa(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        e10 e10Var = new e10(this, (byte) 23);
        arrayList.add(new eub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.C8));
        arrayList.add(new eub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.D8));
        int i = etb.Ri;
        arrayList.add(new eub(this.a, 4, new Class[]{ag5.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, i));
        int i2 = etb.i7;
        arrayList.add(new eub(this.a, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        int i3 = etb.j7;
        arrayList.add(new eub(this.a, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i3));
        int i4 = etb.k7;
        arrayList.add(new eub(this.a, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i4));
        arrayList.add(new eub(this.b, 4, new Class[]{ag5.class}, new String[]{"textView"}, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.b, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.b, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i3));
        arrayList.add(new eub(this.b, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dub) null, i4));
        arrayList.add(new eub(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.c7));
        arrayList.add(new eub(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, etb.Fi));
        arrayList.add(new eub(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, etb.Hi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            Z();
            a0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
