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
public final class v4c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final jra J;
    public final ua9 K;
    public final a1c L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public ce9 a;
    public ce9 b;
    public TextView c;
    public s4c d;
    public u4c e;
    public final ArrayList f;
    public final ArrayList h;
    public gy8 n;
    public j54 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public w4c y;

    public v4c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = ul.M(64.0f);
        this.J = new jra(this, (byte) 9);
        this.K = new ua9(this, (byte) 23);
        this.L = new a1c(this, (byte) 1);
        this.arguments = ez6.j(i, "type");
    }

    public final void Z() {
        int x0;
        if (this.c != null && ((x0 = svb.x0(null, svb.Di, false)) != this.O || this.P != svb.I.o())) {
            this.P = svb.I.o();
            this.O = x0;
            svb.H1(this.c.getBackground(), x0, false);
            svb.H1(this.c.getBackground(), jvb.b(x0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(svb.x0(null, svb.h6, false));
        }
    }

    public final void a0() {
        try {
            if (this.a != null) {
                int x0 = svb.x0(null, svb.b7, false);
                if (this.M == null || this.N != x0) {
                    this.N = x0;
                    this.M = new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof xja) && (childAt.getBackground() instanceof uo2)) {
                        svb.B1(childAt.getBackground(), svb.x0(null, svb.a7, false), false);
                        Drawable drawable = ((uo2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(svb.p7));
        hashSet.add(Integer.valueOf(svb.Fi));
        hashSet.add(Integer.valueOf(svb.U7));
        hashSet.add(Integer.valueOf(svb.T7));
        hashSet.add(Integer.valueOf(svb.S7));
        hashSet.add(Integer.valueOf(svb.R7));
        hashSet.add(Integer.valueOf(svb.Q7));
        hashSet.add(Integer.valueOf(svb.P7));
        hashSet.add(Integer.valueOf(svb.O7));
        hashSet.add(Integer.valueOf(svb.J7));
        hashSet.add(Integer.valueOf(svb.y6));
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.L6));
        hashSet.add(Integer.valueOf(svb.a7));
        hashSet.add(Integer.valueOf(svb.b7));
        hashSet.add(Integer.valueOf(svb.g9));
        hashSet.add(Integer.valueOf(svb.m9));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.v8));
        hashSet.add(Integer.valueOf(svb.t8));
        hashSet.add(Integer.valueOf(svb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(fg6.M0(2131748722, null));
        this.actionBar.setActionBarMenuOnItemClick(new qu8(this, (byte) 21));
        t7 a = this.actionBar.x().a(0, 2131232510);
        a.N();
        a.I = new q4c(this);
        a.setContentDescription(fg6.M0(2131745509, null));
        a.setSearchFieldHint(fg6.M0(2131745509, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ce9 ce9Var = new ce9(context, null);
        this.a = ce9Var;
        ce9Var.setLayoutManager(new l96());
        ce9 ce9Var2 = this.a;
        s4c s4cVar = new s4c(this);
        this.d = s4cVar;
        ce9Var2.setAdapter(s4cVar);
        this.a.setClipToPadding(false);
        ce9 ce9Var3 = this.a;
        ua9 ua9Var = this.K;
        ce9Var3.setOnItemClickListener(ua9Var);
        ce9 ce9Var4 = this.a;
        a1c a1cVar = this.L;
        ce9Var4.setOnItemLongClickListener(a1cVar);
        ce9 ce9Var5 = new ce9(context, null);
        this.b = ce9Var5;
        ce9Var5.setLayoutManager(new l96());
        ce9 ce9Var6 = this.b;
        u4c u4cVar = new u4c(this);
        this.e = u4cVar;
        ce9Var6.setAdapter(u4cVar);
        this.b.setOnItemClickListener(ua9Var);
        this.b.setOnItemLongClickListener(a1cVar);
        this.b.setOnScrollListener(new y6b(this, (byte) 6));
        j54 j54Var = new j54(context, null);
        this.r = j54Var;
        j54Var.setShowAtCenter(true);
        this.r.setText(fg6.M0(2131747846, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, n0f.c(-2.0f, -2));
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
        ul.f3(this.J, 500L);
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new yt9(this, (byte) 15));
        View view = this.fragmentView;
        int i = svb.d6;
        qwb.h(i, null, view);
        gy8 gy8Var = new gy8(context, (byte) 17);
        this.n = gy8Var;
        gy8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        qwb.X(textView, svb.Hi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(ul.o());
        this.c.setBackground(jvb.f(svb.Di, 4.0f));
        frameLayout.addView(this.n, n0f.e(-1, 64, 80));
        qwb.h(i, null, this.n);
        this.n.addView(this.c, n0f.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new mya(this, (byte) 21));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        x10 x10Var = new x10(this, (byte) 23);
        arrayList.add(new swb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.C8));
        arrayList.add(new swb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.D8));
        int i = svb.Pi;
        arrayList.add(new swb(this.a, 4, new Class[]{jh5.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, i));
        int i2 = svb.i7;
        arrayList.add(new swb(this.a, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        int i3 = svb.j7;
        arrayList.add(new swb(this.a, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i3));
        int i4 = svb.k7;
        arrayList.add(new swb(this.a, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i4));
        arrayList.add(new swb(this.b, 4, new Class[]{jh5.class}, new String[]{"textView"}, (Drawable[]) null, (rwb) null, i));
        arrayList.add(new swb(this.b, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i2));
        arrayList.add(new swb(this.b, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i3));
        arrayList.add(new swb(this.b, 4, new Class[]{jh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rwb) null, i4));
        arrayList.add(new swb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rwb) null, svb.c7));
        arrayList.add(new swb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.Di));
        arrayList.add(new swb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, x10Var, svb.Fi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            Z();
            a0();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
