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
public final class c7c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final xta J;
    public final dc9 K;
    public final v2c L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public ag9 a;
    public ag9 b;
    public TextView c;
    public z6c d;
    public b7c e;
    public final ArrayList f;
    public final ArrayList h;
    public e09 n;
    public z54 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public d7c y;

    public c7c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = bm.M(64.0f);
        this.J = new xta(this, (byte) 8);
        this.K = new dc9(this, (byte) 24);
        this.L = new v2c(this, (byte) 2);
        this.arguments = a37.j(i, "type");
    }

    public final void a0() {
        int v0;
        if (this.c != null && ((v0 = vxb.v0(null, vxb.xi, false)) != this.O || this.P != vxb.I.o())) {
            this.P = vxb.I.o();
            this.O = v0;
            vxb.F1(this.c.getBackground(), v0, false);
            vxb.F1(this.c.getBackground(), nxb.b(v0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(vxb.v0(null, vxb.b6, false));
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(vxb.j7));
        hashSet.add(Integer.valueOf(vxb.zi));
        hashSet.add(Integer.valueOf(vxb.O7));
        hashSet.add(Integer.valueOf(vxb.N7));
        hashSet.add(Integer.valueOf(vxb.M7));
        hashSet.add(Integer.valueOf(vxb.L7));
        hashSet.add(Integer.valueOf(vxb.K7));
        hashSet.add(Integer.valueOf(vxb.J7));
        hashSet.add(Integer.valueOf(vxb.I7));
        hashSet.add(Integer.valueOf(vxb.D7));
        hashSet.add(Integer.valueOf(vxb.s6));
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.F6));
        hashSet.add(Integer.valueOf(vxb.U6));
        hashSet.add(Integer.valueOf(vxb.V6));
        hashSet.add(Integer.valueOf(vxb.a9));
        hashSet.add(Integer.valueOf(vxb.g9));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.p8));
        hashSet.add(Integer.valueOf(vxb.n8));
        hashSet.add(Integer.valueOf(vxb.m8));
    }

    public final void b0() {
        try {
            if (this.a != null) {
                int v0 = vxb.v0(null, vxb.V6, false);
                if (this.M == null || this.N != v0) {
                    this.N = v0;
                    this.M = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof wla) && (childAt.getBackground() instanceof lp2)) {
                        vxb.z1(childAt.getBackground(), vxb.v0(null, vxb.U6, false), false);
                        Drawable drawable = ((lp2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(fi6.M0(2131748696, null));
        this.actionBar.setActionBarMenuOnItemClick(new lw8(this, (byte) 21));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new x6c(this);
        a.setContentDescription(fi6.M0(2131745476, null));
        a.setSearchFieldHint(fi6.M0(2131745476, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ag9 ag9Var = new ag9(context, null);
        this.a = ag9Var;
        ag9Var.setLayoutManager(new lb6());
        ag9 ag9Var2 = this.a;
        z6c z6cVar = new z6c(this);
        this.d = z6cVar;
        ag9Var2.setAdapter(z6cVar);
        this.a.setClipToPadding(false);
        ag9 ag9Var3 = this.a;
        dc9 dc9Var = this.K;
        ag9Var3.setOnItemClickListener(dc9Var);
        ag9 ag9Var4 = this.a;
        v2c v2cVar = this.L;
        ag9Var4.setOnItemLongClickListener(v2cVar);
        ag9 ag9Var5 = new ag9(context, null);
        this.b = ag9Var5;
        ag9Var5.setLayoutManager(new lb6());
        ag9 ag9Var6 = this.b;
        b7c b7cVar = new b7c(this);
        this.e = b7cVar;
        ag9Var6.setAdapter(b7cVar);
        this.b.setOnItemClickListener(dc9Var);
        this.b.setOnItemLongClickListener(v2cVar);
        this.b.setOnScrollListener(new k8b(this, (byte) 7));
        z54 z54Var = new z54(context, null);
        this.r = z54Var;
        z54Var.setShowAtCenter(true);
        this.r.setText(fi6.M0(2131747813, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, x2f.c(-2.0f, -2));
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
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new rv9(this, (byte) 15));
        View view = this.fragmentView;
        int i = vxb.X5;
        xyb.h(i, null, view);
        e09 e09Var = new e09(context, (byte) 17);
        this.n = e09Var;
        e09Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        xyb.X(textView, vxb.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(bm.o());
        this.c.setBackground(nxb.f(vxb.xi, 4.0f));
        frameLayout.addView(this.n, x2f.e(-1, 64, 80));
        xyb.h(i, null, this.n);
        this.n.addView(this.c, x2f.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new jra(this, (byte) 24));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 23);
        arrayList.add(new zyb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.w8));
        arrayList.add(new zyb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.x8));
        int i = vxb.Ji;
        arrayList.add(new zyb(this.a, 4, new Class[]{hj5.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, i));
        int i2 = vxb.c7;
        arrayList.add(new zyb(this.a, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        int i3 = vxb.d7;
        arrayList.add(new zyb(this.a, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i3));
        int i4 = vxb.e7;
        arrayList.add(new zyb(this.a, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i4));
        arrayList.add(new zyb(this.b, 4, new Class[]{hj5.class}, new String[]{"textView"}, (Drawable[]) null, (yyb) null, i));
        arrayList.add(new zyb(this.b, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i2));
        arrayList.add(new zyb(this.b, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i3));
        arrayList.add(new zyb(this.b, 4, new Class[]{hj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (yyb) null, i4));
        arrayList.add(new zyb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (yyb) null, vxb.W6));
        arrayList.add(new zyb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, vxb.xi));
        arrayList.add(new zyb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, vxb.zi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a0();
            b0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
