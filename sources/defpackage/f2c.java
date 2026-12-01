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
public final class f2c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final zoa J;
    public final k89 K;
    public final yxb L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public tb9 a;
    public tb9 b;
    public TextView c;
    public c2c d;
    public e2c e;
    public final ArrayList f;
    public final ArrayList h;
    public aw8 n;
    public k44 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public g2c y;

    public f2c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = gl.M(64.0f);
        this.J = new zoa(this, (byte) 10);
        this.K = new k89(this, (byte) 23);
        this.L = new yxb(this, (byte) 2);
        this.arguments = sw6.j(i, "type");
    }

    public final void Y() {
        int w0;
        if (this.c != null && ((w0 = ctb.w0(null, ctb.Fi, false)) != this.O || this.P != ctb.I.o())) {
            this.P = ctb.I.o();
            this.O = w0;
            ctb.F1(this.c.getBackground(), w0, false);
            ctb.F1(this.c.getBackground(), usb.b(w0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(ctb.w0(null, ctb.h6, false));
        }
    }

    public final void Z() {
        try {
            if (this.a != null) {
                int w0 = ctb.w0(null, ctb.b7, false);
                if (this.M == null || this.N != w0) {
                    this.N = w0;
                    this.M = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof oha) && (childAt.getBackground() instanceof co2)) {
                        ctb.z1(childAt.getBackground(), ctb.w0(null, ctb.a7, false), false);
                        Drawable drawable = ((co2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.p7));
        hashSet.add(Integer.valueOf(ctb.Hi));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.G6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.a7));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.g9));
        hashSet.add(Integer.valueOf(ctb.m9));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.v8));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ve6.M0(2131748724, null));
        this.actionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 21));
        r7 a = this.actionBar.x().a(0, 2131232505);
        a.N();
        a.I = new a2c(this);
        a.setContentDescription(ve6.M0(2131745556, null));
        a.setSearchFieldHint(ve6.M0(2131745556, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        tb9 tb9Var = new tb9(context, null);
        this.a = tb9Var;
        tb9Var.setLayoutManager(new b86());
        tb9 tb9Var2 = this.a;
        c2c c2cVar = new c2c(this);
        this.d = c2cVar;
        tb9Var2.setAdapter(c2cVar);
        this.a.setClipToPadding(false);
        tb9 tb9Var3 = this.a;
        k89 k89Var = this.K;
        tb9Var3.setOnItemClickListener(k89Var);
        tb9 tb9Var4 = this.a;
        yxb yxbVar = this.L;
        tb9Var4.setOnItemLongClickListener(yxbVar);
        tb9 tb9Var5 = new tb9(context, null);
        this.b = tb9Var5;
        tb9Var5.setLayoutManager(new b86());
        tb9 tb9Var6 = this.b;
        e2c e2cVar = new e2c(this);
        this.e = e2cVar;
        tb9Var6.setAdapter(e2cVar);
        this.b.setOnItemClickListener(k89Var);
        this.b.setOnItemLongClickListener(yxbVar);
        this.b.setOnScrollListener(new w5b(this, (byte) 5));
        k44 k44Var = new k44(context, null);
        this.r = k44Var;
        k44Var.setShowAtCenter(true);
        this.r.setText(ve6.M0(2131747890, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, uxe.c(-2.0f, -2));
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
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new ru9(this, (byte) 14));
        View view = this.fragmentView;
        int i = ctb.d6;
        aub.h(i, null, view);
        aw8 aw8Var = new aw8(context, (byte) 17);
        this.n = aw8Var;
        aw8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        aub.X(textView, ctb.Ji, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(gl.o());
        this.c.setBackground(usb.f(ctb.Fi, 4.0f));
        frameLayout.addView(this.n, uxe.e(-1, 64, 80));
        aub.h(i, null, this.n);
        this.n.addView(this.c, uxe.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new mxa(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        e10 e10Var = new e10(this, (byte) 23);
        arrayList.add(new cub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.C8));
        arrayList.add(new cub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.D8));
        int i = ctb.Ri;
        arrayList.add(new cub(this.a, 4, new Class[]{bg5.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, i));
        int i2 = ctb.i7;
        arrayList.add(new cub(this.a, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i2));
        int i3 = ctb.j7;
        arrayList.add(new cub(this.a, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i3));
        int i4 = ctb.k7;
        arrayList.add(new cub(this.a, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i4));
        arrayList.add(new cub(this.b, 4, new Class[]{bg5.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.b, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.b, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i3));
        arrayList.add(new cub(this.b, 4, new Class[]{bg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, i4));
        arrayList.add(new cub(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, ctb.c7));
        arrayList.add(new cub(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, ctb.Fi));
        arrayList.add(new cub(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, ctb.Hi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            Y();
            Z();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
