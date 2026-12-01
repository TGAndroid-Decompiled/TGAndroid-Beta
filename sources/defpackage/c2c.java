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
public final class c2c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final woa J;
    public final h89 K;
    public final vxb L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public qb9 a;
    public qb9 b;
    public TextView c;
    public z1c d;
    public b2c e;
    public final ArrayList f;
    public final ArrayList h;
    public xv8 n;
    public j44 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public d2c y;

    public c2c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = gl.M(64.0f);
        this.J = new woa(this, (byte) 10);
        this.K = new h89(this, (byte) 23);
        this.L = new vxb(this, (byte) 2);
        this.arguments = rw6.j(i, "type");
    }

    public final void Y() {
        int w0;
        if (this.c != null && ((w0 = zsb.w0(null, zsb.Fi, false)) != this.O || this.P != zsb.I.o())) {
            this.P = zsb.I.o();
            this.O = w0;
            zsb.F1(this.c.getBackground(), w0, false);
            zsb.F1(this.c.getBackground(), rsb.b(w0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(zsb.w0(null, zsb.h6, false));
        }
    }

    public final void Z() {
        try {
            if (this.a != null) {
                int w0 = zsb.w0(null, zsb.b7, false);
                if (this.M == null || this.N != w0) {
                    this.N = w0;
                    this.M = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof lha) && (childAt.getBackground() instanceof co2)) {
                        zsb.z1(childAt.getBackground(), zsb.w0(null, zsb.a7, false), false);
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
        hashSet.add(Integer.valueOf(zsb.p7));
        hashSet.add(Integer.valueOf(zsb.Hi));
        hashSet.add(Integer.valueOf(zsb.U7));
        hashSet.add(Integer.valueOf(zsb.T7));
        hashSet.add(Integer.valueOf(zsb.S7));
        hashSet.add(Integer.valueOf(zsb.R7));
        hashSet.add(Integer.valueOf(zsb.Q7));
        hashSet.add(Integer.valueOf(zsb.P7));
        hashSet.add(Integer.valueOf(zsb.O7));
        hashSet.add(Integer.valueOf(zsb.J7));
        hashSet.add(Integer.valueOf(zsb.y6));
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.L6));
        hashSet.add(Integer.valueOf(zsb.a7));
        hashSet.add(Integer.valueOf(zsb.b7));
        hashSet.add(Integer.valueOf(zsb.g9));
        hashSet.add(Integer.valueOf(zsb.m9));
        hashSet.add(Integer.valueOf(zsb.A8));
        hashSet.add(Integer.valueOf(zsb.v8));
        hashSet.add(Integer.valueOf(zsb.t8));
        hashSet.add(Integer.valueOf(zsb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ue6.M0(2131748724, null));
        this.actionBar.setActionBarMenuOnItemClick(new is8(this, (byte) 21));
        r7 a = this.actionBar.x().a(0, 2131232505);
        a.N();
        a.I = new x1c(this);
        a.setContentDescription(ue6.M0(2131745556, null));
        a.setSearchFieldHint(ue6.M0(2131745556, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        qb9 qb9Var = new qb9(context, null);
        this.a = qb9Var;
        qb9Var.setLayoutManager(new a86());
        qb9 qb9Var2 = this.a;
        z1c z1cVar = new z1c(this);
        this.d = z1cVar;
        qb9Var2.setAdapter(z1cVar);
        this.a.setClipToPadding(false);
        qb9 qb9Var3 = this.a;
        h89 h89Var = this.K;
        qb9Var3.setOnItemClickListener(h89Var);
        qb9 qb9Var4 = this.a;
        vxb vxbVar = this.L;
        qb9Var4.setOnItemLongClickListener(vxbVar);
        qb9 qb9Var5 = new qb9(context, null);
        this.b = qb9Var5;
        qb9Var5.setLayoutManager(new a86());
        qb9 qb9Var6 = this.b;
        b2c b2cVar = new b2c(this);
        this.e = b2cVar;
        qb9Var6.setAdapter(b2cVar);
        this.b.setOnItemClickListener(h89Var);
        this.b.setOnItemLongClickListener(vxbVar);
        this.b.setOnScrollListener(new t5b(this, (byte) 5));
        j44 j44Var = new j44(context, null);
        this.r = j44Var;
        j44Var.setShowAtCenter(true);
        this.r.setText(ue6.M0(2131747890, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, rxe.c(-2.0f, -2));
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
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new ou9(this, (byte) 14));
        View view = this.fragmentView;
        int i = zsb.d6;
        xtb.h(i, null, view);
        xv8 xv8Var = new xv8(context, (byte) 17);
        this.n = xv8Var;
        xv8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        xtb.X(textView, zsb.Ji, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(gl.o());
        this.c.setBackground(rsb.f(zsb.Fi, 4.0f));
        frameLayout.addView(this.n, rxe.e(-1, 64, 80));
        xtb.h(i, null, this.n);
        this.n.addView(this.c, rxe.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new jxa(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        e10 e10Var = new e10(this, (byte) 23);
        arrayList.add(new ztb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.C8));
        arrayList.add(new ztb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.D8));
        int i = zsb.Ri;
        arrayList.add(new ztb(this.a, 4, new Class[]{ag5.class}, new String[]{"textView"}, (Drawable[]) null, (ytb) null, i));
        int i2 = zsb.i7;
        arrayList.add(new ztb(this.a, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i2));
        int i3 = zsb.j7;
        arrayList.add(new ztb(this.a, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i3));
        int i4 = zsb.k7;
        arrayList.add(new ztb(this.a, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i4));
        arrayList.add(new ztb(this.b, 4, new Class[]{ag5.class}, new String[]{"textView"}, (Drawable[]) null, (ytb) null, i));
        arrayList.add(new ztb(this.b, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i2));
        arrayList.add(new ztb(this.b, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i3));
        arrayList.add(new ztb(this.b, 4, new Class[]{ag5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ytb) null, i4));
        arrayList.add(new ztb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ytb) null, zsb.c7));
        arrayList.add(new ztb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, zsb.Fi));
        arrayList.add(new ztb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, e10Var, zsb.Hi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            Y();
            Z();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
