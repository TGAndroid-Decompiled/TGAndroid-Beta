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
    public final dzb L;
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
    public f54 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public b3c y;

    public a3c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = pl.M(64.0f);
        this.J = new ppa(this, (byte) 10);
        this.K = new d99(this, (byte) 23);
        this.L = new dzb(this, (byte) 1);
        this.arguments = x07.j(i, "type");
    }

    public final void Z() {
        int w0;
        if (this.c != null && ((w0 = wtb.w0(null, wtb.Fi, false)) != this.O || this.P != wtb.I.o())) {
            this.P = wtb.I.o();
            this.O = w0;
            wtb.F1(this.c.getBackground(), w0, false);
            wtb.F1(this.c.getBackground(), otb.b(w0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(wtb.w0(null, wtb.h6, false));
        }
    }

    public final void a0() {
        try {
            if (this.a != null) {
                int w0 = wtb.w0(null, wtb.b7, false);
                if (this.M == null || this.N != w0) {
                    this.N = w0;
                    this.M = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof fia) && (childAt.getBackground() instanceof qo2)) {
                        wtb.z1(childAt.getBackground(), wtb.w0(null, wtb.a7, false), false);
                        Drawable drawable = ((qo2) childAt.getBackground()).b;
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
        hashSet.add(Integer.valueOf(wtb.p7));
        hashSet.add(Integer.valueOf(wtb.Hi));
        hashSet.add(Integer.valueOf(wtb.U7));
        hashSet.add(Integer.valueOf(wtb.T7));
        hashSet.add(Integer.valueOf(wtb.S7));
        hashSet.add(Integer.valueOf(wtb.R7));
        hashSet.add(Integer.valueOf(wtb.Q7));
        hashSet.add(Integer.valueOf(wtb.P7));
        hashSet.add(Integer.valueOf(wtb.O7));
        hashSet.add(Integer.valueOf(wtb.J7));
        hashSet.add(Integer.valueOf(wtb.y6));
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.L6));
        hashSet.add(Integer.valueOf(wtb.a7));
        hashSet.add(Integer.valueOf(wtb.b7));
        hashSet.add(Integer.valueOf(wtb.g9));
        hashSet.add(Integer.valueOf(wtb.m9));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.v8));
        hashSet.add(Integer.valueOf(wtb.t8));
        hashSet.add(Integer.valueOf(wtb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(qf6.M0(2131748721, null));
        this.actionBar.setActionBarMenuOnItemClick(new bt8(this, (byte) 21));
        r7 a = this.actionBar.w().a(0, 2131232506);
        a.N();
        a.I = new v2c(this);
        a.setContentDescription(qf6.M0(2131745548, null));
        a.setSearchFieldHint(qf6.M0(2131745548, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        mc9 mc9Var = new mc9(context, null);
        this.a = mc9Var;
        mc9Var.setLayoutManager(new w86());
        mc9 mc9Var2 = this.a;
        x2c x2cVar = new x2c(this);
        this.d = x2cVar;
        mc9Var2.setAdapter(x2cVar);
        this.a.setClipToPadding(false);
        mc9 mc9Var3 = this.a;
        d99 d99Var = this.K;
        mc9Var3.setOnItemClickListener(d99Var);
        mc9 mc9Var4 = this.a;
        dzb dzbVar = this.L;
        mc9Var4.setOnItemLongClickListener(dzbVar);
        mc9 mc9Var5 = new mc9(context, null);
        this.b = mc9Var5;
        mc9Var5.setLayoutManager(new w86());
        mc9 mc9Var6 = this.b;
        z2c z2cVar = new z2c(this);
        this.e = z2cVar;
        mc9Var6.setAdapter(z2cVar);
        this.b.setOnItemClickListener(d99Var);
        this.b.setOnItemLongClickListener(dzbVar);
        this.b.setOnScrollListener(new q6b(this, (byte) 5));
        f54 f54Var = new f54(context, null);
        this.r = f54Var;
        f54Var.setShowAtCenter(true);
        this.r.setText(qf6.M0(2131747885, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, sye.c(-2.0f, -2));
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
        pl.f3(this.J, 500L);
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new iv9(this, (byte) 14));
        View view = this.fragmentView;
        int i = wtb.d6;
        uub.h(i, null, view);
        sw8 sw8Var = new sw8(context, (byte) 17);
        this.n = sw8Var;
        sw8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        uub.X(textView, wtb.Ji, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(pl.o());
        this.c.setBackground(otb.f(wtb.Fi, 4.0f));
        frameLayout.addView(this.n, sye.e(-1, 64, 80));
        uub.h(i, null, this.n);
        this.n.addView(this.c, sye.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new gya(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        s10 s10Var = new s10(this, (byte) 23);
        arrayList.add(new wub(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.C8));
        arrayList.add(new wub(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.D8));
        int i = wtb.Ri;
        arrayList.add(new wub(this.a, 4, new Class[]{wg5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i));
        int i2 = wtb.i7;
        arrayList.add(new wub(this.a, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        int i3 = wtb.j7;
        arrayList.add(new wub(this.a, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i3));
        int i4 = wtb.k7;
        arrayList.add(new wub(this.a, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i4));
        arrayList.add(new wub(this.b, 4, new Class[]{wg5.class}, new String[]{"textView"}, (Drawable[]) null, (vub) null, i));
        arrayList.add(new wub(this.b, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i2));
        arrayList.add(new wub(this.b, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i3));
        arrayList.add(new wub(this.b, 4, new Class[]{wg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (vub) null, i4));
        arrayList.add(new wub(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (vub) null, wtb.c7));
        arrayList.add(new wub(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, wtb.Fi));
        arrayList.add(new wub(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, wtb.Hi));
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
