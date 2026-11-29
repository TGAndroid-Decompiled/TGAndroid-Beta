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
public final class b0c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final mpa J;
    public final u59 K;
    public final lrb L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public u99 a;
    public u99 b;
    public TextView c;
    public yzb d;
    public a0c e;
    public final ArrayList f;
    public final ArrayList h;
    public xt8 n;
    public g44 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public c0c y;

    public b0c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = hm.L(64.0f);
        this.J = new mpa(this, (byte) 8);
        this.K = new u59(this, (byte) 24);
        this.L = new lrb(this, (byte) 4);
        this.arguments = ow6.j(i, "type");
    }

    public final void Z() {
        int w0;
        if (this.c != null && ((w0 = brb.w0(null, brb.Fi, false)) != this.O || this.P != brb.I.o())) {
            this.P = brb.I.o();
            this.O = w0;
            brb.F1(this.c.getBackground(), w0, false);
            brb.F1(this.c.getBackground(), sqb.b(w0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(brb.w0(null, brb.h6, false));
        }
    }

    public final void a0() {
        try {
            if (this.a != null) {
                int w0 = brb.w0(null, brb.b7, false);
                if (this.M == null || this.N != w0) {
                    this.N = w0;
                    this.M = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof kfa) && (childAt.getBackground() instanceof go2)) {
                        brb.z1(childAt.getBackground(), brb.w0(null, brb.a7, false), false);
                        Drawable drawable = ((go2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.p7));
        hashSet.add(Integer.valueOf(brb.Hi));
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.a7));
        hashSet.add(Integer.valueOf(brb.b7));
        hashSet.add(Integer.valueOf(brb.g9));
        hashSet.add(Integer.valueOf(brb.m9));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.v8));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231244);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(nd6.M0(2131748700, null));
        this.actionBar.setActionBarMenuOnItemClick(new eq8(this, (byte) 22));
        r7 a = this.actionBar.u().a(0, 2131232503);
        a.N();
        a.I = new wzb(this);
        a.setContentDescription(nd6.M0(2131745532, null));
        a.setSearchFieldHint(nd6.M0(2131745532, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        u99 u99Var = new u99(context, null);
        this.a = u99Var;
        u99Var.setLayoutManager(new v66());
        u99 u99Var2 = this.a;
        yzb yzbVar = new yzb(this);
        this.d = yzbVar;
        u99Var2.setAdapter(yzbVar);
        this.a.setClipToPadding(false);
        u99 u99Var3 = this.a;
        u59 u59Var = this.K;
        u99Var3.setOnItemClickListener(u59Var);
        u99 u99Var4 = this.a;
        lrb lrbVar = this.L;
        u99Var4.setOnItemLongClickListener(lrbVar);
        u99 u99Var5 = new u99(context, null);
        this.b = u99Var5;
        u99Var5.setLayoutManager(new v66());
        u99 u99Var6 = this.b;
        a0c a0cVar = new a0c(this);
        this.e = a0cVar;
        u99Var6.setAdapter(a0cVar);
        this.b.setOnItemClickListener(u59Var);
        this.b.setOnItemLongClickListener(lrbVar);
        this.b.setOnScrollListener(new c7b(this, (byte) 4));
        g44 g44Var = new g44(context, null);
        this.r = g44Var;
        g44Var.setShowAtCenter(true);
        this.r.setText(nd6.M0(2131747866, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, dve.c(-2.0f, -2));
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
        hm.d3(this.J, 500L);
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new qs9(this, (byte) 14));
        View view = this.fragmentView;
        int i = brb.d6;
        asb.h(i, null, view);
        xt8 xt8Var = new xt8(context, (byte) 17);
        this.n = xt8Var;
        xt8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        asb.X(textView, brb.Ji, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(hm.o());
        this.c.setBackground(sqb.f(brb.Fi, 4.0f));
        frameLayout.addView(this.n, dve.e(-1, 64, 80));
        asb.h(i, null, this.n);
        this.n.addView(this.c, dve.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new ama(this, (byte) 23));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        t10 t10Var = new t10(this, (byte) 23);
        arrayList.add(new csb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.C8));
        arrayList.add(new csb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.D8));
        int i = brb.Ri;
        arrayList.add(new csb(this.a, 4, new Class[]{ue5.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, i));
        int i2 = brb.i7;
        arrayList.add(new csb(this.a, 4, new Class[]{ue5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        int i3 = brb.j7;
        arrayList.add(new csb(this.a, 4, new Class[]{ue5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i3));
        int i4 = brb.k7;
        arrayList.add(new csb(this.a, 4, new Class[]{ue5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i4));
        arrayList.add(new csb(this.b, 4, new Class[]{ue5.class}, new String[]{"textView"}, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.b, 4, new Class[]{ue5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.b, 4, new Class[]{ue5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.b, 4, new Class[]{ue5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bsb) null, i4));
        arrayList.add(new csb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.c7));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.Fi));
        arrayList.add(new csb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t10Var, brb.Hi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            Z();
            a0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
