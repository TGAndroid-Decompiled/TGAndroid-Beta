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
public final class o4c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final wqa J;
    public final la9 K;
    public final t0c L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public td9 a;
    public td9 b;
    public TextView c;
    public l4c d;
    public n4c e;
    public final ArrayList f;
    public final ArrayList h;
    public yx8 n;
    public f54 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public p4c y;

    public o4c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = pl.M(64.0f);
        this.J = new wqa(this, (byte) 10);
        this.K = new la9(this, (byte) 23);
        this.L = new t0c(this, (byte) 1);
        this.arguments = wx6.j(i, "type");
    }

    public final void Z() {
        int w0;
        if (this.c != null && ((w0 = lvb.w0(null, lvb.Fi, false)) != this.O || this.P != lvb.I.o())) {
            this.P = lvb.I.o();
            this.O = w0;
            lvb.F1(this.c.getBackground(), w0, false);
            lvb.F1(this.c.getBackground(), dvb.b(w0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(lvb.w0(null, lvb.h6, false));
        }
    }

    public final void a0() {
        try {
            if (this.a != null) {
                int w0 = lvb.w0(null, lvb.b7, false);
                if (this.M == null || this.N != w0) {
                    this.N = w0;
                    this.M = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof mja) && (childAt.getBackground() instanceof qo2)) {
                        lvb.z1(childAt.getBackground(), lvb.w0(null, lvb.a7, false), false);
                        Drawable drawable = ((qo2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(lvb.p7));
        hashSet.add(Integer.valueOf(lvb.Hi));
        hashSet.add(Integer.valueOf(lvb.U7));
        hashSet.add(Integer.valueOf(lvb.T7));
        hashSet.add(Integer.valueOf(lvb.S7));
        hashSet.add(Integer.valueOf(lvb.R7));
        hashSet.add(Integer.valueOf(lvb.Q7));
        hashSet.add(Integer.valueOf(lvb.P7));
        hashSet.add(Integer.valueOf(lvb.O7));
        hashSet.add(Integer.valueOf(lvb.J7));
        hashSet.add(Integer.valueOf(lvb.y6));
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.L6));
        hashSet.add(Integer.valueOf(lvb.a7));
        hashSet.add(Integer.valueOf(lvb.b7));
        hashSet.add(Integer.valueOf(lvb.g9));
        hashSet.add(Integer.valueOf(lvb.m9));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.v8));
        hashSet.add(Integer.valueOf(lvb.t8));
        hashSet.add(Integer.valueOf(lvb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ag6.M0(2131748721, null));
        this.actionBar.setActionBarMenuOnItemClick(new ku8(this, (byte) 21));
        s7 a = this.actionBar.w().a(0, 2131232510);
        a.N();
        a.I = new j4c(this);
        a.setContentDescription(ag6.M0(2131745508, null));
        a.setSearchFieldHint(ag6.M0(2131745508, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        td9 td9Var = new td9(context, null);
        this.a = td9Var;
        td9Var.setLayoutManager(new g96());
        td9 td9Var2 = this.a;
        l4c l4cVar = new l4c(this);
        this.d = l4cVar;
        td9Var2.setAdapter(l4cVar);
        this.a.setClipToPadding(false);
        td9 td9Var3 = this.a;
        la9 la9Var = this.K;
        td9Var3.setOnItemClickListener(la9Var);
        td9 td9Var4 = this.a;
        t0c t0cVar = this.L;
        td9Var4.setOnItemLongClickListener(t0cVar);
        td9 td9Var5 = new td9(context, null);
        this.b = td9Var5;
        td9Var5.setLayoutManager(new g96());
        td9 td9Var6 = this.b;
        n4c n4cVar = new n4c(this);
        this.e = n4cVar;
        td9Var6.setAdapter(n4cVar);
        this.b.setOnItemClickListener(la9Var);
        this.b.setOnItemLongClickListener(t0cVar);
        this.b.setOnScrollListener(new p6b(this, (byte) 6));
        f54 f54Var = new f54(context, null);
        this.r = f54Var;
        f54Var.setShowAtCenter(true);
        this.r.setText(ag6.M0(2131747845, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, j0f.c(-2.0f, -2));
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
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new lt9(this, (byte) 16));
        View view = this.fragmentView;
        int i = lvb.d6;
        jwb.h(i, null, view);
        yx8 yx8Var = new yx8(context, (byte) 17);
        this.n = yx8Var;
        yx8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        jwb.X(textView, lvb.Ji, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(pl.o());
        this.c.setBackground(dvb.f(lvb.Fi, 4.0f));
        frameLayout.addView(this.n, j0f.e(-1, 64, 80));
        jwb.h(i, null, this.n);
        this.n.addView(this.c, j0f.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new dya(this, (byte) 21));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        s10 s10Var = new s10(this, (byte) 23);
        arrayList.add(new lwb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.C8));
        arrayList.add(new lwb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.D8));
        int i = lvb.Ri;
        arrayList.add(new lwb(this.a, 4, new Class[]{dh5.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, i));
        int i2 = lvb.i7;
        arrayList.add(new lwb(this.a, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        int i3 = lvb.j7;
        arrayList.add(new lwb(this.a, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i3));
        int i4 = lvb.k7;
        arrayList.add(new lwb(this.a, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i4));
        arrayList.add(new lwb(this.b, 4, new Class[]{dh5.class}, new String[]{"textView"}, (Drawable[]) null, (kwb) null, i));
        arrayList.add(new lwb(this.b, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i2));
        arrayList.add(new lwb(this.b, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i3));
        arrayList.add(new lwb(this.b, 4, new Class[]{dh5.class}, new String[]{"checkBox"}, (Drawable[]) null, (kwb) null, i4));
        arrayList.add(new lwb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (kwb) null, lvb.c7));
        arrayList.add(new lwb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, lvb.Fi));
        arrayList.add(new lwb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s10Var, lvb.Hi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            Z();
            a0();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
