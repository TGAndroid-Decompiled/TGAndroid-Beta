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
public abstract class by4 extends FrameLayout implements ov7 {
    public static final ju6 m0 = new ju6();
    public final TextView E;
    public final Drawable F;
    public final c72 G;
    public final t7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final o61 K;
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
    public smc a0;
    public final s83 b;
    public umc b0;
    public final Paint c;
    public final ArrayList c0;
    public final cv d;
    public boolean d0;
    public final js0 e;
    public boolean e0;
    public final vx4 f;
    public ju6 f0;
    public List g0;
    public final FrameLayout h;
    public final eq h0;
    public final ny4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final eg9 n;
    public final sx4 r;
    public final xcb s;
    public final e46 w;
    public boolean x;
    public final a y;

    public by4(int i, Context context, s83 s83Var, ju6 ju6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        my4 my4Var;
        ju6 ju6Var2 = ju6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new gn(this, 0L, 350L, f73.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new eq((byte) 4);
        this.i0 = new ny4(new WeakReference(this), new lm4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = s83Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(bm.M(2.33f), 0.0f, bm.M(-0.4f), 134217728);
        cv cvVar = new cv(this, context, s83Var, (byte) 23);
        this.d = cvVar;
        cvVar.setItemSelectorColorProvider(new lm4((byte) 21));
        vx4 vx4Var = new vx4(this);
        this.f = vx4Var;
        cvVar.setAdapter(vx4Var);
        js0 js0Var = new js0(this, (byte) 3);
        this.e = js0Var;
        cvVar.setLayoutManager(js0Var);
        cvVar.setFastScrollEnabled(1);
        cvVar.setFastScrollVisible(true);
        cvVar.getFastScroll().setAlpha(0.0f);
        js0Var.O = new is1(this, (byte) 6);
        cvVar.i(new js1((byte) 6));
        cvVar.setClipToPadding(false);
        addView(cvVar, j3f.e(-1, -1, 119));
        cvVar.setOnItemClickListener(new sf9(this) {
            public final by4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                smc smcVar;
                byte b = r2;
                Bitmap bitmap = null;
                by4 by4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = by4Var.k0;
                        ArrayList arrayList3 = by4Var.c0;
                        if (i2 >= 2 && by4Var.a0 != null && (view instanceof xx4)) {
                            xx4 xx4Var = (xx4) view;
                            int i3 = i2 - 2;
                            if (by4Var.d0) {
                                if (i3 == 0) {
                                    by4Var.f(by4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (by4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    gib gibVar = (gib) arrayList3.get(i3);
                                    smc smcVar2 = by4Var.a0;
                                    if (gibVar.K) {
                                        bitmap = by4.e(xx4Var);
                                    }
                                    smcVar2.a(gibVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < by4Var.g0.size()) {
                                uu6 uu6Var = (uu6) by4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !by4Var.R) {
                                    smc smcVar3 = by4Var.a0;
                                    if (uu6Var.b && !uu6Var.d()) {
                                        bitmap = by4.e(xx4Var);
                                    }
                                    smcVar3.a(uu6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(uu6Var)) {
                                    arrayList2.remove(uu6Var);
                                } else if (arrayList2.size() + 1 > by4Var.S) {
                                    int i4 = -by4Var.O;
                                    by4Var.O = i4;
                                    bm.D3(i4, xx4Var, null);
                                    gy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(uu6Var);
                                }
                                bm.Y3(by4Var.d);
                                by4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        sx4 sx4Var = by4Var.r;
                        t7 t7Var = by4Var.H;
                        if (t7Var != null) {
                            bm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < sx4Var.c.size() && (smcVar = by4Var.a0) != null) {
                            smcVar.a(sx4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        cvVar.setOnItemLongClickListener(new hx3(this, (byte) 25));
        cvVar.setOnScrollListener(new rx4(this, (byte) 0));
        a aVar = new a(context, s83Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231246);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, j3f.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new ui2(this, (byte) 19));
        s6 x = aVar.x();
        c72 c72Var = new c72(this, context, x, s83Var, (byte) 1);
        this.G = c72Var;
        c72Var.setSubMenuOpenSide(1);
        if (bm.R1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(c72Var, 0, j3f.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        c72Var.setOnClickListener(new View.OnClickListener(this) {
            public final by4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                by4 by4Var = this.b;
                switch (b) {
                    case 0:
                        if (by4Var.J.getAlpha() >= 0.25f) {
                            by4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        by4Var.g(false);
                        return;
                    case 2:
                        by4Var.G.U(null, null);
                        return;
                    default:
                        if (by4Var.J.getAlpha() >= 0.25f) {
                            by4Var.g(false);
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
        c72Var.addView(textView, j3f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, j3f.e(-1, -1, 119));
        eg9 eg9Var = new eg9(context, s83Var);
        this.n = eg9Var;
        eg9Var.setLayoutManager(new bc5(3));
        sx4 sx4Var = new sx4(this);
        this.r = sx4Var;
        eg9Var.setAdapter(sx4Var);
        eg9Var.setOnScrollListener(new rx4(this, (byte) 1));
        eg9Var.setClipToPadding(true);
        float f3 = 10.0f;
        eg9Var.i(new js1((byte) 5));
        frameLayout.addView(eg9Var, j3f.e(-1, -1, 119));
        do2 do2Var = new do2(context, s83Var, (byte) 1);
        do2Var.setViewType(2);
        do2Var.setAlpha(0.0f);
        do2Var.setVisibility(8);
        frameLayout.addView(do2Var, j3f.e(-1, -1, 119));
        xcb xcbVar = new xcb(context, do2Var, 11, s83Var);
        this.s = xcbVar;
        xcbVar.d.setTextSize(1, 16.0f);
        gzb.X(xcbVar.d, eyb.s6, s83Var);
        xcbVar.d.setTypeface(null);
        xcbVar.d.setText(ii6.M0(2131745400, null));
        this.w = new e46(this, false, new bi3(this, (byte) 11));
        frameLayout.addView(xcbVar, j3f.e(-1, -1, 119));
        eg9Var.setEmptyView(xcbVar);
        t7 a = x.a(0, 2131232512);
        a.N();
        a.I = new ln0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ii6.M0(2131745401, null));
        eg9Var.setOnItemClickListener(new sf9(this) {
            public final by4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                smc smcVar;
                byte b = r2;
                Bitmap bitmap = null;
                by4 by4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = by4Var.k0;
                        ArrayList arrayList3 = by4Var.c0;
                        if (i2 >= 2 && by4Var.a0 != null && (view instanceof xx4)) {
                            xx4 xx4Var = (xx4) view;
                            int i3 = i2 - 2;
                            if (by4Var.d0) {
                                if (i3 == 0) {
                                    by4Var.f(by4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (by4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    gib gibVar = (gib) arrayList3.get(i3);
                                    smc smcVar2 = by4Var.a0;
                                    if (gibVar.K) {
                                        bitmap = by4.e(xx4Var);
                                    }
                                    smcVar2.a(gibVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < by4Var.g0.size()) {
                                uu6 uu6Var = (uu6) by4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !by4Var.R) {
                                    smc smcVar3 = by4Var.a0;
                                    if (uu6Var.b && !uu6Var.d()) {
                                        bitmap = by4.e(xx4Var);
                                    }
                                    smcVar3.a(uu6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(uu6Var)) {
                                    arrayList2.remove(uu6Var);
                                } else if (arrayList2.size() + 1 > by4Var.S) {
                                    int i4 = -by4Var.O;
                                    by4Var.O = i4;
                                    bm.D3(i4, xx4Var, null);
                                    gy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(uu6Var);
                                }
                                bm.Y3(by4Var.d);
                                by4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        sx4 sx4Var2 = by4Var.r;
                        t7 t7Var = by4Var.H;
                        if (t7Var != null) {
                            bm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < sx4Var2.c.size() && (smcVar = by4Var.a0) != null) {
                            smcVar.a(sx4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = mj7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                gib gibVar = (gib) obj;
                if (!gibVar.g && !gibVar.w) {
                    this.c0.add(gibVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            gzb.h(eyb.b5, s83Var, linearLayout);
            linearLayout.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(bm.n > 0 ? 0.0f : f3) + bm.n);
            addView(linearLayout, j3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(bm.M(32.0f));
            linearLayout.setVisibility(8);
            o61 o61Var = new o61(s83Var, context, true);
            o61Var.setRoundRadius(24);
            this.K = o61Var;
            o61Var.i(ii6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(o61Var, j3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                o61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final by4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        by4 by4Var = this.b;
                        switch (b) {
                            case 0:
                                if (by4Var.J.getAlpha() >= 0.25f) {
                                    by4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                by4Var.g(false);
                                return;
                            case 2:
                                by4Var.G.U(null, null);
                                return;
                            default:
                                if (by4Var.J.getAlpha() >= 0.25f) {
                                    by4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            o61 o61Var2 = new o61(s83Var, context, z3);
            o61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            ip2 ip2Var = new ip2(2131231949, 0);
            ip2Var.r = -bm.M(1.33f);
            ip2Var.s = bm.M(0.66f);
            spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ii6.M0(2131744339, null));
            o61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(o61Var2, j3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            o61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final by4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    by4 by4Var = this.b;
                    switch (b) {
                        case 0:
                            if (by4Var.J.getAlpha() >= 0.25f) {
                                by4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            by4Var.g(false);
                            return;
                        case 2:
                            by4Var.G.U(null, null);
                            return;
                        default:
                            if (by4Var.J.getAlpha() >= 0.25f) {
                                by4Var.g(false);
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
            int i3 = eyb.xi;
            ShapeDrawable H = eyb.H(M, eyb.u0(i3, s83Var));
            czb M2 = gzb.M(i3);
            imageView.setBackground(H);
            gzb.j(imageView, H, M2, null, s83Var);
            t9f.b(imageView, 0.1f, 1.5f);
            addView(imageView, j3f.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final by4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    by4 by4Var = this.b;
                    switch (b) {
                        case 0:
                            if (by4Var.J.getAlpha() >= 0.25f) {
                                by4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            by4Var.g(false);
                            return;
                        case 2:
                            by4Var.G.U(null, null);
                            return;
                        default:
                            if (by4Var.J.getAlpha() >= 0.25f) {
                                by4Var.g(false);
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
        eq eqVar = this.h0;
        if (qy4.n != null) {
            my4Var = qy4.n.d;
        } else {
            my4Var = null;
        }
        eqVar.q(my4Var, new lm4((byte) 20));
        if (ju6Var2 != null && ju6Var2 != m0) {
            ju6Var2 = this.h0.f(ju6Var2);
        }
        i();
        if (ju6Var2 != null && (ju6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = ju6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ju6Var2 = (ju6) this.j0.get(0);
                this.f0 = ju6Var2;
            } else {
                ju6Var2 = (ju6) this.h0.f;
                this.f0 = ju6Var2;
            }
        }
        this.g0 = b(ju6Var2);
        j();
        ju6 ju6Var3 = this.f0;
        if (ju6Var3 == ((ju6) this.h0.f)) {
            this.E.setText(ii6.M0(2131752197, null));
            return;
        }
        ju6 ju6Var4 = m0;
        TextView textView2 = this.E;
        if (ju6Var3 == ju6Var4) {
            textView2.setText(ii6.M0(2131744236, null));
        } else {
            textView2.setText(ju6Var3.c);
        }
    }

    public static void d(by4 by4Var, my4 my4Var) {
        eq eqVar = by4Var.h0;
        ArrayList arrayList = by4Var.k0;
        if (eqVar.q(my4Var, new lm4((byte) 18))) {
            by4Var.i();
            ju6 ju6Var = by4Var.f0;
            if (ju6Var == null) {
                ArrayList arrayList2 = by4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ju6Var = (ju6) by4Var.j0.get(0);
                    by4Var.f0 = ju6Var;
                } else {
                    ju6Var = (ju6) eqVar.f;
                    by4Var.f0 = ju6Var;
                }
            } else if (ju6Var != m0) {
                ju6Var = eqVar.f(ju6Var);
                if (ju6Var == null) {
                    ju6Var = (ju6) eqVar.f;
                }
                by4Var.f0 = ju6Var;
            }
            by4Var.g0 = by4Var.b(ju6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof uu6) && ((pd3) eqVar.a).G((uu6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            by4Var.j();
            vx4 vx4Var = by4Var.f;
            if (vx4Var != null) {
                vx4Var.f();
            }
        }
    }

    public static Bitmap e(xx4 xx4Var) {
        Bitmap bitmap;
        if (xx4Var != null && (bitmap = xx4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(ju6 ju6Var) {
        if (ju6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = ju6Var.e;
        ix4 ix4Var = ju6Var.f;
        boolean z = this.M;
        int i = 0;
        if (ix4Var != null) {
            if (!z) {
                return abstractList;
            }
            lx4[] lx4VarArr = ix4Var.e;
            lx4[] lx4VarArr2 = new lx4[lx4VarArr.length];
            int length = lx4VarArr.length;
            int i2 = 0;
            while (i < length) {
                lx4 lx4Var = lx4VarArr[i];
                if (!lx4Var.c) {
                    lx4VarArr2[i2] = lx4Var;
                    i2++;
                }
                i++;
            }
            pd3 pd3Var = (pd3) this.h0.a;
            if (i2 != lx4VarArr.length) {
                lx4VarArr = (lx4[]) Arrays.copyOf(lx4VarArr2, i2);
            }
            return new dy4(lx4VarArr, pd3Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            uu6 uu6Var = (uu6) abstractList.get(i);
            if (!z || !uu6Var.b) {
                arrayList.add(uu6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.D5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = mj7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    gib gibVar = (gib) obj;
                    if (!gibVar.g && !gibVar.w) {
                        arrayList.add(gibVar);
                    }
                }
            }
            i();
            j();
            vx4 vx4Var = this.f;
            if (vx4Var != null) {
                vx4Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= o40.d(32.0f, a.getCurrentActionBarHeight() + bm.m, 0)) {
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

    public final void f(ju6 ju6Var, boolean z) {
        this.f0 = ju6Var;
        this.g0 = b(ju6Var);
        this.k0.clear();
        j();
        ju6 ju6Var2 = this.f0;
        ju6 ju6Var3 = (ju6) this.h0.f;
        TextView textView = this.E;
        if (ju6Var2 == ju6Var3) {
            textView.setText(ii6.M0(2131752197, null));
        } else if (ju6Var2 == m0) {
            textView.setText(ii6.M0(2131744236, null));
        } else {
            textView.setText(ju6Var2.c);
        }
        this.f.f();
        js0 js0Var = this.e;
        if (z) {
            qb6 qb6Var = new qb6(getContext(), 2);
            qb6Var.a = 1;
            qb6Var.p = bm.M(16.0f) + (-a.getCurrentActionBarHeight());
            js0Var.v0(qb6Var);
            return;
        }
        js0Var.g1(1, bm.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        xx4 xx4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((uu6) arrayList.get(0), null);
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
                        uu6 uu6Var = (uu6) obj;
                        if (uu6Var.b && !uu6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < cvVar.getChildCount()) {
                                    View childAt = cvVar.getChildAt(i2);
                                    if (childAt instanceof xx4) {
                                        xx4Var = (xx4) childAt;
                                        if (xx4Var.T == uu6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    xx4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(xx4Var);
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

    public ju6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752080;
        }
        return ii6.M0(i, null);
    }

    public final int h() {
        int padding;
        cv cvVar = this.d;
        if (cvVar != null && cvVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < cvVar.getChildCount(); i2++) {
                View childAt = cvVar.getChildAt(i2);
                if (RecyclerView.T(childAt) > 0) {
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
        c72 c72Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c72Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new nx4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        ju6 ju6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), ju6Var);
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
            ju6 ju6Var2 = (ju6) this.j0.get(i);
            s83 s83Var = this.b;
            if (ju6Var2 == ju6Var) {
                wcVar = new wc(getContext(), ju6Var2.d, ii6.N0("StoryDraftsAlbum"), arrayList3.size(), s83Var);
            } else {
                List b = b(ju6Var2);
                if (!b.isEmpty()) {
                    wcVar = new wc(getContext(), ju6Var2.d, ju6Var2.c, b.size(), s83Var);
                }
            }
            c72Var.getPopupLayout().addView(wcVar);
            wcVar.setOnClickListener(new eh3(this, ju6Var2, (byte) 19));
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
            dt8.u(scaleY.translationY(M), f73.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            o61 o61Var = this.K;
            if (o61Var != null) {
                o61Var.i(ii6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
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
                alpha2.translationY(f3).setInterpolator(f73.h).setDuration(320L).setListener(new gj4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        qy4 a = qy4.a();
        ArrayList arrayList = a.c;
        ny4 ny4Var = this.i0;
        if (!arrayList.contains(ny4Var)) {
            arrayList.add(ny4Var);
        }
        my4 my4Var = a.d;
        if (my4Var != null) {
            d(this, my4Var);
        }
        sv7.f(this.a).b(this, sv7.D5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        qy4.a().c(this.i0);
        sv7.f(this.a).n(this, sv7.D5);
        xx4.f0.clear();
        xx4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = xx4.d0;
            if (i < arrayList.size()) {
                ((ur3) arrayList.get(i)).cleanupQueue();
                ((ur3) arrayList.get(i)).recycle();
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

    public void setOnSelectListener(smc smcVar) {
        this.a0 = smcVar;
    }

    public void setOnSelectMultipleListener(umc umcVar) {
        this.b0 = umcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
