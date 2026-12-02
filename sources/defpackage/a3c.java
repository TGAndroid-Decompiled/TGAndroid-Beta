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
public final class a3c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final ppa J;
    public final d99 K;
    public final ezb L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public mc9 a;
    public mc9 b;
    public TextView c;
    public x2c d;
    public z2c e;
    public final ArrayList f;
    public final ArrayList h;
    public sw8 n;
    public e54 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public b3c y;

    public a3c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = ol.M(64.0f);
        this.J = new ppa(this, (byte) 10);
        this.K = new d99(this, (byte) 23);
        this.L = new ezb(this, (byte) 1);
        this.arguments = ny6.j(i, "type");
    }

    public final void Z() {
        int w0;
        if (this.c != null && ((w0 = xtb.w0(null, xtb.Fi, false)) != this.O || this.P != xtb.I.o())) {
            this.P = xtb.I.o();
            this.O = w0;
            xtb.F1(this.c.getBackground(), w0, false);
            xtb.F1(this.c.getBackground(), otb.b(w0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(xtb.w0(null, xtb.h6, false));
        }
    }

    public final void a0() {
        try {
            if (this.a != null) {
                int w0 = xtb.w0(null, xtb.b7, false);
                if (this.M == null || this.N != w0) {
                    this.N = w0;
                    this.M = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof fia) && (childAt.getBackground() instanceof po2)) {
                        xtb.z1(childAt.getBackground(), xtb.w0(null, xtb.a7, false), false);
                        Drawable drawable = ((po2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xtb.p7));
        hashSet.add(Integer.valueOf(xtb.Hi));
        hashSet.add(Integer.valueOf(xtb.U7));
        hashSet.add(Integer.valueOf(xtb.T7));
        hashSet.add(Integer.valueOf(xtb.S7));
        hashSet.add(Integer.valueOf(xtb.R7));
        hashSet.add(Integer.valueOf(xtb.Q7));
        hashSet.add(Integer.valueOf(xtb.P7));
        hashSet.add(Integer.valueOf(xtb.O7));
        hashSet.add(Integer.valueOf(xtb.J7));
        hashSet.add(Integer.valueOf(xtb.y6));
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.L6));
        hashSet.add(Integer.valueOf(xtb.a7));
        hashSet.add(Integer.valueOf(xtb.b7));
        hashSet.add(Integer.valueOf(xtb.g9));
        hashSet.add(Integer.valueOf(xtb.m9));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.v8));
        hashSet.add(Integer.valueOf(xtb.t8));
        hashSet.add(Integer.valueOf(xtb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(pf6.M0(2131748721, null));
        this.actionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 21));
        r7 a = this.actionBar.w().a(0, 2131232506);
        a.N();
        a.I = new v2c(this);
        a.setContentDescription(pf6.M0(2131745551, null));
        a.setSearchFieldHint(pf6.M0(2131745551, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.a = mc9Var;
        mc9Var.setLayoutManager(new v86());
        mc9 mc9Var2 = this.a;
        x2c x2cVar = new x2c(this);
        this.d = x2cVar;
        mc9Var2.setAdapter(x2cVar);
        this.a.setClipToPadding(false);
        mc9 mc9Var3 = this.a;
        d99 d99Var = this.K;
        mc9Var3.setOnItemClickListener(d99Var);
        mc9 mc9Var4 = this.a;
        ezb ezbVar = this.L;
        mc9Var4.setOnItemLongClickListener(ezbVar);
        mc9 mc9Var5 = new mc9(context, null);
        this.b = mc9Var5;
        mc9Var5.setLayoutManager(new v86());
        mc9 mc9Var6 = this.b;
        z2c z2cVar = new z2c(this);
        this.e = z2cVar;
        mc9Var6.setAdapter(z2cVar);
        this.b.setOnItemClickListener(d99Var);
        this.b.setOnItemLongClickListener(ezbVar);
        this.b.setOnScrollListener(new q6b(this, (byte) 5));
        e54 e54Var = new e54(context, null);
        this.r = e54Var;
        e54Var.setShowAtCenter(true);
        this.r.setText(pf6.M0(2131747885, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, tye.c(-2.0f, -2));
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
        ol.e3(this.J, 500L);
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new iv9(this, (byte) 14));
        View view = this.fragmentView;
        int i = xtb.d6;
        vub.h(i, null, view);
        sw8 sw8Var = new sw8(context, (byte) 17);
        this.n = sw8Var;
        sw8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        vub.X(textView, xtb.Ji, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(ol.o());
        this.c.setBackground(otb.f(xtb.Fi, 4.0f));
        frameLayout.addView(this.n, tye.e(-1, 64, 80));
        vub.h(i, null, this.n);
        this.n.addView(this.c, tye.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new gya(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        r10 r10Var = new r10(this, (byte) 23);
        arrayList.add(new xub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.C8));
        arrayList.add(new xub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.D8));
        int i = xtb.Ri;
        arrayList.add(new xub(this.a, 4, new Class[]{vg5.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, i));
        int i2 = xtb.i7;
        arrayList.add(new xub(this.a, 4, new Class[]{vg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i2));
        int i3 = xtb.j7;
        arrayList.add(new xub(this.a, 4, new Class[]{vg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i3));
        int i4 = xtb.k7;
        arrayList.add(new xub(this.a, 4, new Class[]{vg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i4));
        arrayList.add(new xub(this.b, 4, new Class[]{vg5.class}, new String[]{"textView"}, (Drawable[]) null, (wub) null, i));
        arrayList.add(new xub(this.b, 4, new Class[]{vg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i2));
        arrayList.add(new xub(this.b, 4, new Class[]{vg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i3));
        arrayList.add(new xub(this.b, 4, new Class[]{vg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (wub) null, i4));
        arrayList.add(new xub(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (wub) null, xtb.c7));
        arrayList.add(new xub(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, xtb.Fi));
        arrayList.add(new xub(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, r10Var, xtb.Hi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            Z();
            a0();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
