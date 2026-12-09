package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.a;
public abstract class mx4 extends FrameLayout implements zu7 {
    public static final xt6 m0 = new xt6();
    public final TextView E;
    public final Drawable F;
    public final g72 G;
    public final t7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final l61 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final gn T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public zkc a0;
    public final g83 b;
    public blc b0;
    public final Paint c;
    public final ArrayList c0;
    public final cv d;
    public boolean d0;
    public final is0 e;
    public boolean e0;
    public final gx4 f;
    public xt6 f0;
    public List g0;
    public final FrameLayout h;
    public final dq h0;
    public final yx4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final hf9 n;
    public final ex4 r;
    public final kbb s;
    public final h36 w;
    public boolean x;
    public final a y;

    public mx4(int i, Context context, g83 g83Var, xt6 xt6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        xx4 xx4Var;
        xt6 xt6Var2 = xt6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new gn(this, 0L, 350L, t63.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new dq((byte) 4);
        this.i0 = new yx4(new WeakReference(this), new ul4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = g83Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(bm.M(2.33f), 0.0f, bm.M(-0.4f), 134217728);
        cv cvVar = new cv(this, context, g83Var, (byte) 22);
        this.d = cvVar;
        cvVar.setItemSelectorColorProvider(new ul4((byte) 21));
        gx4 gx4Var = new gx4(this);
        this.f = gx4Var;
        cvVar.setAdapter(gx4Var);
        is0 is0Var = new is0(this, (byte) 3);
        this.e = is0Var;
        cvVar.setLayoutManager(is0Var);
        cvVar.setFastScrollEnabled(1);
        cvVar.setFastScrollVisible(true);
        cvVar.getFastScroll().setAlpha(0.0f);
        is0Var.O = new ls1(this, (byte) 6);
        cvVar.i(new ms1((byte) 6));
        cvVar.setClipToPadding(false);
        addView(cvVar, k1f.e(-1, -1, 119));
        cvVar.setOnItemClickListener(new ve9(this) {
            public final mx4 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                zkc zkcVar;
                byte b = r2;
                Bitmap bitmap = null;
                mx4 mx4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = mx4Var.k0;
                        ArrayList arrayList3 = mx4Var.c0;
                        if (i2 >= 2 && mx4Var.a0 != null && (view instanceof ix4)) {
                            ix4 ix4Var = (ix4) view;
                            int i3 = i2 - 2;
                            if (mx4Var.d0) {
                                if (i3 == 0) {
                                    mx4Var.f(mx4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (mx4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    pgb pgbVar = (pgb) arrayList3.get(i3);
                                    zkc zkcVar2 = mx4Var.a0;
                                    if (pgbVar.K) {
                                        bitmap = mx4.e(ix4Var);
                                    }
                                    zkcVar2.a(pgbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < mx4Var.g0.size()) {
                                hu6 hu6Var = (hu6) mx4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !mx4Var.R) {
                                    zkc zkcVar3 = mx4Var.a0;
                                    if (hu6Var.b && !hu6Var.d()) {
                                        bitmap = mx4.e(ix4Var);
                                    }
                                    zkcVar3.a(hu6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(hu6Var)) {
                                    arrayList2.remove(hu6Var);
                                } else if (arrayList2.size() + 1 > mx4Var.S) {
                                    int i4 = -mx4Var.O;
                                    mx4Var.O = i4;
                                    bm.D3(i4, ix4Var, null);
                                    gy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(hu6Var);
                                }
                                bm.Y3(mx4Var.d);
                                mx4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        ex4 ex4Var = mx4Var.r;
                        t7 t7Var = mx4Var.H;
                        if (t7Var != null) {
                            bm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < ex4Var.c.size() && (zkcVar = mx4Var.a0) != null) {
                            zkcVar.a(ex4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        cvVar.setOnItemLongClickListener(new nw3(this, (byte) 26));
        cvVar.setOnScrollListener(new dx4(this, (byte) 0));
        a aVar = new a(context, g83Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231246);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, k1f.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new op2(this, (byte) 18));
        s6 x = aVar.x();
        g72 g72Var = new g72(this, context, x, g83Var, (byte) 1);
        this.G = g72Var;
        g72Var.setSubMenuOpenSide(1);
        if (bm.R1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(g72Var, 0, k1f.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        g72Var.setOnClickListener(new View.OnClickListener(this) {
            public final mx4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                mx4 mx4Var = this.b;
                switch (b) {
                    case 0:
                        if (mx4Var.J.getAlpha() >= 0.25f) {
                            mx4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        mx4Var.g(false);
                        return;
                    case 2:
                        mx4Var.G.U(null, null);
                        return;
                    default:
                        if (mx4Var.J.getAlpha() >= 0.25f) {
                            mx4Var.g(false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.E = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        textView.setTypeface(bm.o());
        Drawable mutate = context.getResources().getDrawable(2131231259).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(bm.M(4.0f));
        textView.setPadding(0, bm.m, bm.M(10.0f), 0);
        g72Var.addView(textView, k1f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, k1f.e(-1, -1, 119));
        hf9 hf9Var = new hf9(context, g83Var);
        this.n = hf9Var;
        hf9Var.setLayoutManager(new gb5(3));
        ex4 ex4Var = new ex4(this);
        this.r = ex4Var;
        hf9Var.setAdapter(ex4Var);
        hf9Var.setOnScrollListener(new dx4(this, (byte) 1));
        hf9Var.setClipToPadding(true);
        float f3 = 10.0f;
        hf9Var.i(new ms1((byte) 5));
        frameLayout.addView(hf9Var, k1f.e(-1, -1, 119));
        rn2 rn2Var = new rn2(context, g83Var, (byte) 1);
        rn2Var.setViewType(2);
        rn2Var.setAlpha(0.0f);
        rn2Var.setVisibility(8);
        frameLayout.addView(rn2Var, k1f.e(-1, -1, 119));
        kbb kbbVar = new kbb(context, rn2Var, 11, g83Var);
        this.s = kbbVar;
        kbbVar.d.setTextSize(1, 16.0f);
        lxb.X(kbbVar.d, nwb.y6, g83Var);
        kbbVar.d.setTypeface(null);
        kbbVar.d.setText(kh6.M0(2131745424, null));
        this.w = new h36(this, false, new gm3(this, (byte) 10));
        frameLayout.addView(kbbVar, k1f.e(-1, -1, 119));
        hf9Var.setEmptyView(kbbVar);
        t7 a = x.a(0, 2131232512);
        a.N();
        a.I = new kn0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(kh6.M0(2131745425, null));
        hf9Var.setOnItemClickListener(new ve9(this) {
            public final mx4 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                zkc zkcVar;
                byte b = r2;
                Bitmap bitmap = null;
                mx4 mx4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = mx4Var.k0;
                        ArrayList arrayList3 = mx4Var.c0;
                        if (i2 >= 2 && mx4Var.a0 != null && (view instanceof ix4)) {
                            ix4 ix4Var = (ix4) view;
                            int i3 = i2 - 2;
                            if (mx4Var.d0) {
                                if (i3 == 0) {
                                    mx4Var.f(mx4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (mx4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    pgb pgbVar = (pgb) arrayList3.get(i3);
                                    zkc zkcVar2 = mx4Var.a0;
                                    if (pgbVar.K) {
                                        bitmap = mx4.e(ix4Var);
                                    }
                                    zkcVar2.a(pgbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < mx4Var.g0.size()) {
                                hu6 hu6Var = (hu6) mx4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !mx4Var.R) {
                                    zkc zkcVar3 = mx4Var.a0;
                                    if (hu6Var.b && !hu6Var.d()) {
                                        bitmap = mx4.e(ix4Var);
                                    }
                                    zkcVar3.a(hu6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(hu6Var)) {
                                    arrayList2.remove(hu6Var);
                                } else if (arrayList2.size() + 1 > mx4Var.S) {
                                    int i4 = -mx4Var.O;
                                    mx4Var.O = i4;
                                    bm.D3(i4, ix4Var, null);
                                    gy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(hu6Var);
                                }
                                bm.Y3(mx4Var.d);
                                mx4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        ex4 ex4Var2 = mx4Var.r;
                        t7 t7Var = mx4Var.H;
                        if (t7Var != null) {
                            bm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < ex4Var2.c.size() && (zkcVar = mx4Var.a0) != null) {
                            zkcVar.a(ex4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = xi7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                pgb pgbVar = (pgb) obj;
                if (!pgbVar.g && !pgbVar.w) {
                    this.c0.add(pgbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            lxb.h(nwb.h5, g83Var, linearLayout);
            linearLayout.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(bm.n > 0 ? 0.0f : f3) + bm.n);
            addView(linearLayout, k1f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(bm.M(32.0f));
            linearLayout.setVisibility(8);
            l61 l61Var = new l61(g83Var, context, true);
            l61Var.setRoundRadius(24);
            this.K = l61Var;
            l61Var.i(kh6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(l61Var, k1f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                l61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final mx4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        mx4 mx4Var = this.b;
                        switch (b) {
                            case 0:
                                if (mx4Var.J.getAlpha() >= 0.25f) {
                                    mx4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                mx4Var.g(false);
                                return;
                            case 2:
                                mx4Var.G.U(null, null);
                                return;
                            default:
                                if (mx4Var.J.getAlpha() >= 0.25f) {
                                    mx4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            l61 l61Var2 = new l61(g83Var, context, z3);
            l61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            wo2 wo2Var = new wo2(2131231949, 0);
            wo2Var.r = -bm.M(1.33f);
            wo2Var.s = bm.M(0.66f);
            spannableStringBuilder.setSpan(wo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) kh6.M0(2131744369, null));
            l61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(l61Var2, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            l61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final mx4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    mx4 mx4Var = this.b;
                    switch (b) {
                        case 0:
                            if (mx4Var.J.getAlpha() >= 0.25f) {
                                mx4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            mx4Var.g(false);
                            return;
                        case 2:
                            mx4Var.G.U(null, null);
                            return;
                        default:
                            if (mx4Var.J.getAlpha() >= 0.25f) {
                                mx4Var.g(false);
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            this.J = null;
            this.K = null;
            ImageView imageView = new ImageView(context);
            this.I = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231201);
            int M = bm.M(56.0f);
            int i3 = nwb.Di;
            ShapeDrawable K = nwb.K(M, nwb.w0(i3, g83Var));
            hxb M2 = lxb.M(i3);
            imageView.setBackground(K);
            lxb.j(imageView, K, M2, null, g83Var);
            w7f.b(imageView, 0.1f, 1.5f);
            addView(imageView, k1f.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final mx4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    mx4 mx4Var = this.b;
                    switch (b) {
                        case 0:
                            if (mx4Var.J.getAlpha() >= 0.25f) {
                                mx4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            mx4Var.g(false);
                            return;
                        case 2:
                            mx4Var.G.U(null, null);
                            return;
                        default:
                            if (mx4Var.J.getAlpha() >= 0.25f) {
                                mx4Var.g(false);
                                return;
                            }
                            return;
                    }
                }
            });
            imageView.setAlpha(0.0f);
            imageView.setScaleX(0.7f);
            imageView.setScaleY(0.7f);
        }
        dq dqVar = this.h0;
        if (by4.n != null) {
            xx4Var = by4.n.d;
        } else {
            xx4Var = null;
        }
        dqVar.q(xx4Var, new ul4((byte) 20));
        if (xt6Var2 != null && xt6Var2 != m0) {
            xt6Var2 = this.h0.f(xt6Var2);
        }
        i();
        if (xt6Var2 != null && (xt6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = xt6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                xt6Var2 = (xt6) this.j0.get(0);
                this.f0 = xt6Var2;
            } else {
                xt6Var2 = (xt6) this.h0.f;
                this.f0 = xt6Var2;
            }
        }
        this.g0 = b(xt6Var2);
        j();
        xt6 xt6Var3 = this.f0;
        if (xt6Var3 == ((xt6) this.h0.f)) {
            this.E.setText(kh6.M0(2131752196, null));
            return;
        }
        xt6 xt6Var4 = m0;
        TextView textView2 = this.E;
        if (xt6Var3 == xt6Var4) {
            textView2.setText(kh6.M0(2131744266, null));
        } else {
            textView2.setText(xt6Var3.c);
        }
    }

    public static void d(mx4 mx4Var, xx4 xx4Var) {
        dq dqVar = mx4Var.h0;
        ArrayList arrayList = mx4Var.k0;
        if (dqVar.q(xx4Var, new ul4((byte) 18))) {
            mx4Var.i();
            xt6 xt6Var = mx4Var.f0;
            if (xt6Var == null) {
                ArrayList arrayList2 = mx4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    xt6Var = (xt6) mx4Var.j0.get(0);
                    mx4Var.f0 = xt6Var;
                } else {
                    xt6Var = (xt6) dqVar.f;
                    mx4Var.f0 = xt6Var;
                }
            } else if (xt6Var != m0) {
                xt6Var = dqVar.f(xt6Var);
                if (xt6Var == null) {
                    xt6Var = (xt6) dqVar.f;
                }
                mx4Var.f0 = xt6Var;
            }
            mx4Var.g0 = mx4Var.b(xt6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof hu6) && ((tm4) dqVar.a).W((hu6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            mx4Var.j();
            gx4 gx4Var = mx4Var.f;
            if (gx4Var != null) {
                gx4Var.f();
            }
        }
    }

    public static Bitmap e(ix4 ix4Var) {
        Bitmap bitmap;
        if (ix4Var != null && (bitmap = ix4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(xt6 xt6Var) {
        if (xt6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = xt6Var.e;
        uw4 uw4Var = xt6Var.f;
        boolean z = this.M;
        int i = 0;
        if (uw4Var != null) {
            if (!z) {
                return abstractList;
            }
            xw4[] xw4VarArr = uw4Var.e;
            xw4[] xw4VarArr2 = new xw4[xw4VarArr.length];
            int length = xw4VarArr.length;
            int i2 = 0;
            while (i < length) {
                xw4 xw4Var = xw4VarArr[i];
                if (!xw4Var.c) {
                    xw4VarArr2[i2] = xw4Var;
                    i2++;
                }
                i++;
            }
            tm4 tm4Var = (tm4) this.h0.a;
            if (i2 != xw4VarArr.length) {
                xw4VarArr = (xw4[]) Arrays.copyOf(xw4VarArr2, i2);
            }
            return new ox4(xw4VarArr, tm4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            hu6 hu6Var = (hu6) abstractList.get(i);
            if (!z || !hu6Var.b) {
                arrayList.add(hu6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.D5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = xi7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    pgb pgbVar = (pgb) obj;
                    if (!pgbVar.g && !pgbVar.w) {
                        arrayList.add(pgbVar);
                    }
                }
            }
            i();
            j();
            gx4 gx4Var = this.f;
            if (gx4Var != null) {
                gx4Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= k10.d(32.0f, a.getCurrentActionBarHeight() + bm.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float d = this.T.d(z);
        float U1 = bm.U1(h, 0.0f, d);
        if (z != this.x) {
            this.x = z;
            c(z);
            ViewPropertyAnimator animate = this.d.getFastScroll().animate();
            if (this.x) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            animate.alpha(f).start();
        }
        a aVar = this.y;
        if (aVar != null) {
            aVar.setAlpha(d);
            if (d <= 0.0f) {
                i = 8;
            }
            if (aVar.getVisibility() != i) {
                aVar.setVisibility(i);
            }
        }
        b6 b6Var = this.l0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - d);
        }
        RectF rectF = bm.P;
        rectF.set(0.0f, U1, getWidth(), bm.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, U1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(xt6 xt6Var, boolean z) {
        this.f0 = xt6Var;
        this.g0 = b(xt6Var);
        this.k0.clear();
        j();
        xt6 xt6Var2 = this.f0;
        xt6 xt6Var3 = (xt6) this.h0.f;
        TextView textView = this.E;
        if (xt6Var2 == xt6Var3) {
            textView.setText(kh6.M0(2131752196, null));
        } else if (xt6Var2 == m0) {
            textView.setText(kh6.M0(2131744266, null));
        } else {
            textView.setText(xt6Var2.c);
        }
        this.f.f();
        is0 is0Var = this.e;
        if (z) {
            ta6 ta6Var = new ta6(getContext(), 2);
            ta6Var.a = 1;
            ta6Var.p = bm.M(16.0f) + (-a.getCurrentActionBarHeight());
            is0Var.v0(ta6Var);
            return;
        }
        is0Var.g1(1, bm.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        ix4 ix4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((hu6) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    cv cvVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        hu6 hu6Var = (hu6) obj;
                        if (hu6Var.b && !hu6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < cvVar.getChildCount()) {
                                    View childAt = cvVar.getChildAt(i2);
                                    if (childAt instanceof ix4) {
                                        ix4Var = (ix4) childAt;
                                        if (ix4Var.T == hu6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    ix4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(ix4Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        bm.Y3(cvVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (bm.q.y * 0.35f);
    }

    public xt6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752079;
        }
        return kh6.M0(i, null);
    }

    public final int h() {
        int padding;
        cv cvVar = this.d;
        if (cvVar != null && cvVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < cvVar.getChildCount(); i2++) {
                View childAt = cvVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (cvVar == null) {
            return padding;
        }
        return bm.X1(cvVar.getAlpha(), 0, padding);
    }

    public final void i() {
        wc wcVar;
        g72 g72Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = g72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new zw4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        xt6 xt6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), xt6Var);
        }
        boolean isEmpty2 = this.j0.isEmpty();
        TextView textView = this.E;
        if (isEmpty2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.F, (Drawable) null);
        int size = this.j0.size();
        for (int i = 0; i < size; i++) {
            xt6 xt6Var2 = (xt6) this.j0.get(i);
            g83 g83Var = this.b;
            if (xt6Var2 == xt6Var) {
                wcVar = new wc(getContext(), xt6Var2.d, kh6.N0("StoryDraftsAlbum"), arrayList3.size(), g83Var);
            } else {
                List b = b(xt6Var2);
                if (!b.isEmpty()) {
                    wcVar = new wc(getContext(), xt6Var2.d, xt6Var2.c, b.size(), g83Var);
                }
            }
            g72Var.getPopupLayout().addView(wcVar);
            wcVar.setOnClickListener(new tg3(this, xt6Var2, (byte) 19));
        }
    }

    public final void j() {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2 = this.j0;
        boolean z2 = true;
        if (arrayList2 != null && !arrayList2.isEmpty() && this.j0.get(0) == this.f0 && this.c0.size() > 2) {
            z = true;
        } else {
            z = false;
        }
        this.d0 = z;
        if (z || (this.f0 != m0 && ((arrayList = this.j0) == null || arrayList.isEmpty() || this.j0.get(0) != this.f0))) {
            z2 = false;
        }
        this.e0 = z2;
    }

    public final void k() {
        float f;
        float f2;
        int M;
        ArrayList arrayList = this.k0;
        boolean isEmpty = arrayList.isEmpty();
        boolean z = !isEmpty;
        float f3 = 0.0f;
        float f4 = 1.0f;
        ImageView imageView = this.I;
        if (imageView != null) {
            ViewPropertyAnimator animate = imageView.animate();
            if (!isEmpty) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f);
            float f5 = 0.7f;
            if (!isEmpty) {
                f2 = 1.0f;
            } else {
                f2 = 0.7f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f2);
            if (!isEmpty) {
                f5 = 1.0f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f5);
            if (!isEmpty) {
                M = -bm.n;
            } else {
                M = bm.M(8.0f);
            }
            js8.t(scaleY.translationY(M), t63.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            l61 l61Var = this.K;
            if (l61Var != null) {
                l61Var.i(kh6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = bm.M(10.0f);
            int M3 = bm.M(10.0f);
            int M4 = bm.M(10.0f);
            if (bm.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, bm.M(f6) + bm.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = bm.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(t63.h).setDuration(320L).setListener(new si4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        by4 a = by4.a();
        ArrayList arrayList = a.c;
        yx4 yx4Var = this.i0;
        if (!arrayList.contains(yx4Var)) {
            arrayList.add(yx4Var);
        }
        xx4 xx4Var = a.d;
        if (xx4Var != null) {
            d(this, xx4Var);
        }
        dv7.f(this.a).b(this, dv7.D5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        by4.a().c(this.i0);
        dv7.f(this.a).n(this, dv7.D5);
        ix4.f0.clear();
        ix4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = ix4.d0;
            if (i < arrayList.size()) {
                ((er3) arrayList.get(i)).cleanupQueue();
                ((er3) arrayList.get(i)).recycle();
                i++;
            } else {
                arrayList.clear();
                return;
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int M;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + bm.m;
        cv cvVar = this.d;
        cvVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = bm.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + bm.m;
        int M3 = bm.M(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (bm.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = bm.M(i3 + 114);
        }
        cvVar.setPadding(M2, currentActionBarHeight2, M3, M + bm.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-bm.n);
        }
        if (linearLayout != null) {
            int M4 = bm.M(10.0f);
            int M5 = bm.M(10.0f);
            int M6 = bm.M(10.0f);
            if (bm.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, bm.M(f2) + bm.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + bm.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = bm.n;
        int i4 = bm.m;
        int M7 = bm.M(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i4, M7, 0);
        if (!bm.R1()) {
            Point point = bm.q;
            if (point.x > point.y) {
                f = 18.0f;
                textView.setTextSize(f);
                super.onMeasure(i, i2);
            }
        }
        f = 20.0f;
        textView.setTextSize(f);
        super.onMeasure(i, i2);
    }

    public void setMaxCount(int i) {
        this.S = i;
    }

    public void setMultipleOnClick(boolean z) {
        if (this.R != z) {
            this.R = z;
            bm.Y3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(zkc zkcVar) {
        this.a0 = zkcVar;
    }

    public void setOnSelectMultipleListener(blc blcVar) {
        this.b0 = blcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
