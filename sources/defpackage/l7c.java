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
public final class l7c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final bua J;
    public final hc9 K;
    public final f3c L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public eg9 a;
    public eg9 b;
    public TextView c;
    public i7c d;
    public k7c e;
    public final ArrayList f;
    public final ArrayList h;
    public k09 n;
    public c64 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public m7c y;

    public l7c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = bm.M(64.0f);
        this.J = new bua(this, (byte) 9);
        this.K = new hc9(this, (byte) 24);
        this.L = new f3c(this, (byte) 2);
        this.arguments = e37.j(i, "type");
    }

    public final void a0() {
        int v0;
        if (this.c != null && ((v0 = eyb.v0(null, eyb.xi, false)) != this.O || this.P != eyb.I.o())) {
            this.P = eyb.I.o();
            this.O = v0;
            eyb.F1(this.c.getBackground(), v0, false);
            eyb.F1(this.c.getBackground(), wxb.b(v0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(eyb.v0(null, eyb.b6, false));
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(eyb.j7));
        hashSet.add(Integer.valueOf(eyb.zi));
        hashSet.add(Integer.valueOf(eyb.O7));
        hashSet.add(Integer.valueOf(eyb.N7));
        hashSet.add(Integer.valueOf(eyb.M7));
        hashSet.add(Integer.valueOf(eyb.L7));
        hashSet.add(Integer.valueOf(eyb.K7));
        hashSet.add(Integer.valueOf(eyb.J7));
        hashSet.add(Integer.valueOf(eyb.I7));
        hashSet.add(Integer.valueOf(eyb.D7));
        hashSet.add(Integer.valueOf(eyb.s6));
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.F6));
        hashSet.add(Integer.valueOf(eyb.U6));
        hashSet.add(Integer.valueOf(eyb.V6));
        hashSet.add(Integer.valueOf(eyb.a9));
        hashSet.add(Integer.valueOf(eyb.g9));
        hashSet.add(Integer.valueOf(eyb.u8));
        hashSet.add(Integer.valueOf(eyb.p8));
        hashSet.add(Integer.valueOf(eyb.n8));
        hashSet.add(Integer.valueOf(eyb.m8));
    }

    public final void b0() {
        try {
            if (this.a != null) {
                int v0 = eyb.v0(null, eyb.V6, false);
                if (this.M == null || this.N != v0) {
                    this.N = v0;
                    this.M = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof ama) && (childAt.getBackground() instanceof lp2)) {
                        eyb.z1(childAt.getBackground(), eyb.v0(null, eyb.U6, false), false);
                        Drawable drawable = ((lp2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ii6.M0(2131748696, null));
        this.actionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 21));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new g7c(this);
        a.setContentDescription(ii6.M0(2131745476, null));
        a.setSearchFieldHint(ii6.M0(2131745476, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        eg9 eg9Var = new eg9(context, null);
        this.a = eg9Var;
        eg9Var.setLayoutManager(new ob6());
        eg9 eg9Var2 = this.a;
        i7c i7cVar = new i7c(this);
        this.d = i7cVar;
        eg9Var2.setAdapter(i7cVar);
        this.a.setClipToPadding(false);
        eg9 eg9Var3 = this.a;
        hc9 hc9Var = this.K;
        eg9Var3.setOnItemClickListener(hc9Var);
        eg9 eg9Var4 = this.a;
        f3c f3cVar = this.L;
        eg9Var4.setOnItemLongClickListener(f3cVar);
        eg9 eg9Var5 = new eg9(context, null);
        this.b = eg9Var5;
        eg9Var5.setLayoutManager(new ob6());
        eg9 eg9Var6 = this.b;
        k7c k7cVar = new k7c(this);
        this.e = k7cVar;
        eg9Var6.setAdapter(k7cVar);
        this.b.setOnItemClickListener(hc9Var);
        this.b.setOnItemLongClickListener(f3cVar);
        this.b.setOnScrollListener(new o8b(this, (byte) 7));
        c64 c64Var = new c64(context, null);
        this.r = c64Var;
        c64Var.setShowAtCenter(true);
        this.r.setText(ii6.M0(2131747813, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, j3f.c(-2.0f, -2));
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
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new vv9(this, (byte) 15));
        View view = this.fragmentView;
        int i = eyb.X5;
        gzb.h(i, null, view);
        k09 k09Var = new k09(context, (byte) 17);
        this.n = k09Var;
        k09Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        gzb.X(textView, eyb.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(bm.o());
        this.c.setBackground(wxb.f(eyb.xi, 4.0f));
        frameLayout.addView(this.n, j3f.e(-1, 64, 80));
        gzb.h(i, null, this.n);
        this.n.addView(this.c, j3f.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new nra(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 23);
        arrayList.add(new izb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.w8));
        arrayList.add(new izb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.x8));
        int i = eyb.Ji;
        arrayList.add(new izb(this.a, 4, new Class[]{kj5.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, i));
        int i2 = eyb.c7;
        arrayList.add(new izb(this.a, 4, new Class[]{kj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i2));
        int i3 = eyb.d7;
        arrayList.add(new izb(this.a, 4, new Class[]{kj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i3));
        int i4 = eyb.e7;
        arrayList.add(new izb(this.a, 4, new Class[]{kj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i4));
        arrayList.add(new izb(this.b, 4, new Class[]{kj5.class}, new String[]{"textView"}, (Drawable[]) null, (hzb) null, i));
        arrayList.add(new izb(this.b, 4, new Class[]{kj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i2));
        arrayList.add(new izb(this.b, 4, new Class[]{kj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i3));
        arrayList.add(new izb(this.b, 4, new Class[]{kj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (hzb) null, i4));
        arrayList.add(new izb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (hzb) null, eyb.W6));
        arrayList.add(new izb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, eyb.xi));
        arrayList.add(new izb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, eyb.zi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a0();
            b0();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
