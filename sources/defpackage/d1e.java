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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class d1e extends e {
    public ValueAnimator H;
    public float I;
    public RadialProgressView J;
    public int K;
    public final int L;
    public final d3b M;
    public final ig9 N;
    public final ryb O;
    public PorterDuffColorFilter P;
    public int Q;
    public int R;
    public boolean S;
    public oo9 a;
    public oo9 b;
    public TextView c;
    public a1e d;
    public c1e e;
    public final ArrayList f;
    public final ArrayList h;
    public k79 n;
    public w94 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public e1e y;

    public d1e(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.L = an.M(64.0f);
        this.M = new d3b(this, (byte) 10);
        this.N = new ig9(this, (byte) 25);
        this.O = new ryb(this, (byte) 10);
        this.arguments = de9.i(i, "type");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.j7));
        hashSet.add(Integer.valueOf(ord.zi));
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.s6));
        hashSet.add(Integer.valueOf(ord.A6));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.U6));
        hashSet.add(Integer.valueOf(ord.V6));
        hashSet.add(Integer.valueOf(ord.a9));
        hashSet.add(Integer.valueOf(ord.g9));
        hashSet.add(Integer.valueOf(ord.u8));
        hashSet.add(Integer.valueOf(ord.p8));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.m8));
    }

    @Override
    public final View createView(Context context) {
        this.K = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(qo6.M0(2131748617, null));
        this.actionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 22));
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new y0e(this);
        a.setContentDescription(qo6.M0(2131745398, null));
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        oo9 oo9Var = new oo9(context, null);
        this.a = oo9Var;
        oo9Var.setLayoutManager(new xh6());
        oo9 oo9Var2 = this.a;
        a1e a1eVar = new a1e(this);
        this.d = a1eVar;
        oo9Var2.setAdapter(a1eVar);
        this.a.setClipToPadding(false);
        oo9 oo9Var3 = this.a;
        ig9 ig9Var = this.N;
        oo9Var3.setOnItemClickListener(ig9Var);
        oo9 oo9Var4 = this.a;
        ryb rybVar = this.O;
        oo9Var4.setOnItemLongClickListener(rybVar);
        oo9 oo9Var5 = new oo9(context, null);
        this.b = oo9Var5;
        oo9Var5.setLayoutManager(new xh6());
        oo9 oo9Var6 = this.b;
        c1e c1eVar = new c1e(this);
        this.e = c1eVar;
        oo9Var6.setAdapter(c1eVar);
        this.b.setOnItemClickListener(ig9Var);
        this.b.setOnItemLongClickListener(rybVar);
        this.b.setOnScrollListener(new ncb(this, (byte) 8));
        w94 w94Var = new w94(context, null);
        this.r = w94Var;
        w94Var.setShowAtCenter(true);
        this.r.setText(qo6.M0(2131747736, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J = radialProgressView;
        frameLayout.addView(radialProgressView, tzg.c(-2.0f, -2));
        this.d.E();
        this.J.setVisibility(8);
        frameLayout.addView(this.a);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.addView(this.b);
        this.s.addView(this.r);
        this.s.setVisibility(8);
        frameLayout.addView(this.s);
        this.d.f();
        this.I = 0.0f;
        an.i3(this.M, 500L);
        getConnectionsManager().sendRequest(new asc((byte) 12), new sja(this, (byte) 13));
        View view = this.fragmentView;
        int i = ord.X5;
        qsd.h(i, null, view);
        k79 k79Var = new k79(context, (byte) 17);
        this.n = k79Var;
        k79Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        qsd.X(textView, ord.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(an.o());
        this.c.setBackground(grd.f(ord.xi, 4.0f));
        frameLayout.addView(this.n, tzg.e(-1, 64, 80));
        qsd.h(i, null, this.n);
        this.n.addView(this.c, tzg.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new nta(this, (byte) 28));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        k30 k30Var = new k30(this, (byte) 23);
        arrayList.add(new ssd(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.w8));
        arrayList.add(new ssd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.x8));
        int i = ord.Ji;
        arrayList.add(new ssd(this.a, 4, new Class[]{dp5.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, i));
        int i2 = ord.c7;
        arrayList.add(new ssd(this.a, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        int i3 = ord.d7;
        arrayList.add(new ssd(this.a, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i3));
        int i4 = ord.e7;
        arrayList.add(new ssd(this.a, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i4));
        arrayList.add(new ssd(this.b, 4, new Class[]{dp5.class}, new String[]{"textView"}, (Drawable[]) null, (rsd) null, i));
        arrayList.add(new ssd(this.b, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i2));
        arrayList.add(new ssd(this.b, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i3));
        arrayList.add(new ssd(this.b, 4, new Class[]{dp5.class}, new String[]{"checkBox"}, (Drawable[]) null, (rsd) null, i4));
        arrayList.add(new ssd(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.W6));
        arrayList.add(new ssd(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.xi));
        arrayList.add(new ssd(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.zi));
        return arrayList;
    }

    public final void h0() {
        int v0;
        if (this.c != null && ((v0 = ord.v0(null, ord.xi, false)) != this.R || this.S != ord.I.o())) {
            this.S = ord.I.o();
            this.R = v0;
            ord.G1(this.c.getBackground(), v0, false);
            ord.G1(this.c.getBackground(), grd.b(v0), true);
        }
        RadialProgressView radialProgressView = this.J;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(ord.v0(null, ord.b6, false));
        }
    }

    public final void i0() {
        try {
            if (this.a != null) {
                int v0 = ord.v0(null, ord.V6, false);
                if (this.P == null || this.Q != v0) {
                    this.Q = v0;
                    this.P = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof iva) && (childAt.getBackground() instanceof kr2)) {
                        ord.A1(childAt.getBackground(), ord.v0(null, ord.U6, false), false);
                        Drawable drawable = ((kr2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.P);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
            i0();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }
}
