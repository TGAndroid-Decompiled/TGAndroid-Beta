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
public abstract class nw4 extends FrameLayout implements ss7 {
    public static final ur6 p0 = new ur6();
    public final TextView H;
    public final Drawable I;
    public final s52 J;
    public final t7 K;
    public final ImageView L;
    public final LinearLayout M;
    public final k61 N;
    public boolean O;
    public final boolean P;
    public final boolean Q;
    public int R;
    public final float S;
    public final boolean T;
    public boolean U;
    public int V;
    public final un W;
    public final int a;
    public boolean a0;
    public final j63 b;
    public boolean b0;
    public final Paint c;
    public Runnable c0;
    public final pv d;
    public rjf d0;
    public final o22 e;
    public tjf e0;
    public final hw4 f;
    public final ArrayList f0;
    public boolean g0;
    public final FrameLayout h;
    public boolean h0;
    public ur6 i0;
    public List j0;
    public final sq k0;
    public final zw4 l0;
    public ArrayList m0;
    public final rb9 n;
    public final ArrayList n0;
    public c6 o0;
    public final fw4 r;
    public final r5b s;
    public final d16 w;
    public boolean x;
    public final a y;

    public nw4(int i, Context context, j63 j63Var, ur6 ur6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        yw4 yw4Var;
        ur6 ur6Var2 = ur6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.R = -2;
        this.W = new un(this, 0L, 350L, t43.h);
        this.b0 = true;
        ArrayList arrayList = new ArrayList();
        this.f0 = arrayList;
        this.k0 = new sq((byte) 6);
        this.l0 = new zw4(new WeakReference(this), new tk4((byte) 22));
        this.n0 = new ArrayList();
        this.S = f;
        this.a = i;
        this.b = j63Var;
        this.P = z;
        this.Q = z2;
        this.T = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(pm.M(2.33f), 0.0f, pm.M(-0.4f), 134217728);
        pv pvVar = new pv(this, context, j63Var, (byte) 22);
        this.d = pvVar;
        pvVar.setItemSelectorColorProvider(new tk4((byte) 24));
        hw4 hw4Var = new hw4(this);
        this.f = hw4Var;
        pvVar.setAdapter(hw4Var);
        o22 o22Var = new o22(this);
        this.e = o22Var;
        pvVar.setLayoutManager(o22Var);
        pvVar.setFastScrollEnabled(1);
        pvVar.setFastScrollVisible(true);
        pvVar.getFastScroll().setAlpha(0.0f);
        o22Var.O = new rv(this, (byte) 10);
        pvVar.i(new di3((byte) 5));
        pvVar.setClipToPadding(false);
        addView(pvVar, g2i.e(-1, -1, 119));
        pvVar.setOnItemClickListener(new fb9(this) {
            public final nw4 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i2, View view) {
                rjf rjfVar;
                byte b = r2;
                Bitmap bitmap = null;
                nw4 nw4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = nw4Var.n0;
                        ArrayList arrayList3 = nw4Var.f0;
                        if (i2 >= 2 && nw4Var.d0 != null && (view instanceof jw4)) {
                            jw4 jw4Var = (jw4) view;
                            int i3 = i2 - 2;
                            if (nw4Var.g0) {
                                if (i3 == 0) {
                                    nw4Var.f(nw4.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (nw4Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    bbb bbbVar = (bbb) arrayList3.get(i3);
                                    rjf rjfVar2 = nw4Var.d0;
                                    if (bbbVar.K) {
                                        bitmap = nw4.e(jw4Var);
                                    }
                                    rjfVar2.a(bbbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < nw4Var.j0.size()) {
                                ds6 ds6Var = (ds6) nw4Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !nw4Var.U) {
                                    rjf rjfVar3 = nw4Var.d0;
                                    if (ds6Var.b && !ds6Var.d()) {
                                        bitmap = nw4.e(jw4Var);
                                    }
                                    rjfVar3.a(ds6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(ds6Var)) {
                                    arrayList2.remove(ds6Var);
                                } else if (arrayList2.size() + 1 > nw4Var.V) {
                                    int i4 = -nw4Var.R;
                                    nw4Var.R = i4;
                                    pm.F3(i4, jw4Var, null);
                                    dy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(ds6Var);
                                }
                                pm.a4(nw4Var.d);
                                nw4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        fw4 fw4Var = nw4Var.r;
                        t7 t7Var = nw4Var.K;
                        if (t7Var != null) {
                            pm.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < fw4Var.c.size() && (rjfVar = nw4Var.d0) != null) {
                            rjfVar.a(fw4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        pvVar.setOnItemLongClickListener(new et3(this, (byte) 28));
        pvVar.setOnScrollListener(new ew4(this, (byte) 0));
        a aVar = new a(context, j63Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231249);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, g2i.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new tg2(this, (byte) 19));
        t6 y = aVar.y();
        s52 s52Var = new s52(this, context, y, j63Var, (byte) 1);
        this.J = s52Var;
        s52Var.setSubMenuOpenSide(1);
        if (pm.S1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(s52Var, 0, g2i.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        s52Var.setOnClickListener(new View.OnClickListener(this) {
            public final nw4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                nw4 nw4Var = this.b;
                switch (b) {
                    case 0:
                        if (nw4Var.M.getAlpha() >= 0.25f) {
                            nw4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        nw4Var.g(false);
                        return;
                    case 2:
                        nw4Var.J.V(null, null);
                        return;
                    default:
                        if (nw4Var.M.getAlpha() >= 0.25f) {
                            nw4Var.g(false);
                            return;
                        }
                        return;
                }
            }
        });
        TextView textView = new TextView(context);
        this.H = textView;
        textView.setImportantForAccessibility(2);
        textView.setGravity(3);
        textView.setSingleLine(true);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(-1);
        textView.setTypeface(pm.o());
        Drawable mutate = context.getResources().getDrawable(2131231262).mutate();
        this.I = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(pm.M(4.0f));
        textView.setPadding(0, pm.m, pm.M(10.0f), 0);
        s52Var.addView(textView, g2i.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, g2i.e(-1, -1, 119));
        rb9 rb9Var = new rb9(context, j63Var);
        this.n = rb9Var;
        rb9Var.setLayoutManager(new va5(3));
        fw4 fw4Var = new fw4(this);
        this.r = fw4Var;
        rb9Var.setAdapter(fw4Var);
        rb9Var.setOnScrollListener(new ew4(this, (byte) 1));
        rb9Var.setClipToPadding(true);
        float f3 = 10.0f;
        rb9Var.i(new di3((byte) 4));
        frameLayout.addView(rb9Var, g2i.e(-1, -1, 119));
        yl2 yl2Var = new yl2(context, j63Var, (byte) 1);
        yl2Var.setViewType(2);
        yl2Var.setAlpha(0.0f);
        yl2Var.setVisibility(8);
        frameLayout.addView(yl2Var, g2i.e(-1, -1, 119));
        r5b r5bVar = new r5b(context, yl2Var, 11, j63Var);
        this.s = r5bVar;
        r5bVar.d.setTextSize(1, 16.0f);
        bwe.X(r5bVar.d, ave.s6, j63Var);
        r5bVar.d.setTypeface(null);
        r5bVar.d.setText(rf6.M0(2131745289, null));
        this.w = new d16(this, false, new ol3(this, (byte) 10));
        frameLayout.addView(r5bVar, g2i.e(-1, -1, 119));
        rb9Var.setEmptyView(r5bVar);
        t7 a = y.a(0, 2131232517);
        a.O();
        a.L = new wn0(this);
        this.K = a;
        a.setVisibility(8);
        a.setSearchFieldHint(rf6.M0(2131745290, null));
        rb9Var.setOnItemClickListener(new fb9(this) {
            public final nw4 b;

            {
                this.b = this;
            }

            @Override
            public final void f(int i2, View view) {
                rjf rjfVar;
                byte b = r2;
                Bitmap bitmap = null;
                nw4 nw4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = nw4Var.n0;
                        ArrayList arrayList3 = nw4Var.f0;
                        if (i2 >= 2 && nw4Var.d0 != null && (view instanceof jw4)) {
                            jw4 jw4Var = (jw4) view;
                            int i3 = i2 - 2;
                            if (nw4Var.g0) {
                                if (i3 == 0) {
                                    nw4Var.f(nw4.p0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (nw4Var.h0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    bbb bbbVar = (bbb) arrayList3.get(i3);
                                    rjf rjfVar2 = nw4Var.d0;
                                    if (bbbVar.K) {
                                        bitmap = nw4.e(jw4Var);
                                    }
                                    rjfVar2.a(bbbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < nw4Var.j0.size()) {
                                ds6 ds6Var = (ds6) nw4Var.j0.get(i3);
                                if (arrayList2.isEmpty() && !nw4Var.U) {
                                    rjf rjfVar3 = nw4Var.d0;
                                    if (ds6Var.b && !ds6Var.d()) {
                                        bitmap = nw4.e(jw4Var);
                                    }
                                    rjfVar3.a(ds6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(ds6Var)) {
                                    arrayList2.remove(ds6Var);
                                } else if (arrayList2.size() + 1 > nw4Var.V) {
                                    int i4 = -nw4Var.R;
                                    nw4Var.R = i4;
                                    pm.F3(i4, jw4Var, null);
                                    dy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(ds6Var);
                                }
                                pm.a4(nw4Var.d);
                                nw4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        fw4 fw4Var2 = nw4Var.r;
                        t7 t7Var = nw4Var.K;
                        if (t7Var != null) {
                            pm.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < fw4Var2.c.size() && (rjfVar = nw4Var.d0) != null) {
                            rjfVar.a(fw4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = gg7.w1(i).S1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                bbb bbbVar = (bbb) obj;
                if (!bbbVar.g && !bbbVar.w) {
                    this.f0.add(bbbVar);
                }
            }
        }
        if (z2) {
            this.L = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.M = linearLayout;
            linearLayout.setOrientation(1);
            bwe.h(ave.b5, j63Var, linearLayout);
            linearLayout.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(pm.n > 0 ? 0.0f : f3) + pm.n);
            addView(linearLayout, g2i.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(pm.M(32.0f));
            linearLayout.setVisibility(8);
            k61 k61Var = new k61(j63Var, context, true);
            k61Var.setRoundRadius(24);
            this.N = k61Var;
            k61Var.i(rf6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(k61Var, g2i.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                k61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final nw4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        nw4 nw4Var = this.b;
                        switch (b) {
                            case 0:
                                if (nw4Var.M.getAlpha() >= 0.25f) {
                                    nw4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                nw4Var.g(false);
                                return;
                            case 2:
                                nw4Var.J.V(null, null);
                                return;
                            default:
                                if (nw4Var.M.getAlpha() >= 0.25f) {
                                    nw4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            k61 k61Var2 = new k61(j63Var, context, z3);
            k61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            fn2 fn2Var = new fn2(2131231954, 0);
            fn2Var.r = -pm.M(1.33f);
            fn2Var.s = pm.M(0.66f);
            spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.M0(2131744197, null));
            k61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(k61Var2, g2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            k61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final nw4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    nw4 nw4Var = this.b;
                    switch (b) {
                        case 0:
                            if (nw4Var.M.getAlpha() >= 0.25f) {
                                nw4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            nw4Var.g(false);
                            return;
                        case 2:
                            nw4Var.J.V(null, null);
                            return;
                        default:
                            if (nw4Var.M.getAlpha() >= 0.25f) {
                                nw4Var.g(false);
                                return;
                            }
                            return;
                    }
                }
            });
        } else {
            this.M = null;
            this.N = null;
            ImageView imageView = new ImageView(context);
            this.L = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            imageView.setImageResource(2131231204);
            int M = pm.M(56.0f);
            int i3 = ave.xi;
            ShapeDrawable I = ave.I(M, ave.u0(i3, j63Var));
            xve M2 = bwe.M(i3);
            imageView.setBackground(I);
            bwe.j(imageView, I, M2, null, j63Var);
            u8i.b(imageView, 0.1f, 1.5f);
            addView(imageView, g2i.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final nw4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    nw4 nw4Var = this.b;
                    switch (b) {
                        case 0:
                            if (nw4Var.M.getAlpha() >= 0.25f) {
                                nw4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            nw4Var.g(false);
                            return;
                        case 2:
                            nw4Var.J.V(null, null);
                            return;
                        default:
                            if (nw4Var.M.getAlpha() >= 0.25f) {
                                nw4Var.g(false);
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
        sq sqVar = this.k0;
        if (cx4.n != null) {
            yw4Var = cx4.n.d;
        } else {
            yw4Var = null;
        }
        sqVar.t(yw4Var, new tk4((byte) 23));
        if (ur6Var2 != null && ur6Var2 != p0) {
            ur6Var2 = this.k0.i(ur6Var2);
        }
        i();
        if (ur6Var2 != null && (ur6Var2 != p0 || this.f0.size() > 0)) {
            this.i0 = ur6Var2;
        } else {
            ArrayList arrayList3 = this.m0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ur6Var2 = (ur6) this.m0.get(0);
                this.i0 = ur6Var2;
            } else {
                ur6Var2 = (ur6) this.k0.f;
                this.i0 = ur6Var2;
            }
        }
        this.j0 = b(ur6Var2);
        j();
        ur6 ur6Var3 = this.i0;
        if (ur6Var3 == ((ur6) this.k0.f)) {
            this.H.setText(rf6.M0(2131752162, null));
            return;
        }
        ur6 ur6Var4 = p0;
        TextView textView2 = this.H;
        if (ur6Var3 == ur6Var4) {
            textView2.setText(rf6.M0(2131744093, null));
        } else {
            textView2.setText(ur6Var3.c);
        }
    }

    public static void d(nw4 nw4Var, yw4 yw4Var) {
        sq sqVar = nw4Var.k0;
        ArrayList arrayList = nw4Var.n0;
        if (sqVar.t(yw4Var, new tk4((byte) 21))) {
            nw4Var.i();
            ur6 ur6Var = nw4Var.i0;
            if (ur6Var == null) {
                ArrayList arrayList2 = nw4Var.m0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ur6Var = (ur6) nw4Var.m0.get(0);
                    nw4Var.i0 = ur6Var;
                } else {
                    ur6Var = (ur6) sqVar.f;
                    nw4Var.i0 = ur6Var;
                }
            } else if (ur6Var != p0) {
                ur6Var = sqVar.i(ur6Var);
                if (ur6Var == null) {
                    ur6Var = (ur6) sqVar.f;
                }
                nw4Var.i0 = ur6Var;
            }
            nw4Var.j0 = nw4Var.b(ur6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof ds6) && ((bn3) sqVar.a).p((ds6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            nw4Var.j();
            hw4 hw4Var = nw4Var.f;
            if (hw4Var != null) {
                hw4Var.f();
            }
        }
    }

    public static Bitmap e(jw4 jw4Var) {
        Bitmap bitmap;
        if (jw4Var != null && (bitmap = jw4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.F(6.0f, bitmap);
        }
        return null;
    }

    public final List b(ur6 ur6Var) {
        if (ur6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = ur6Var.e;
        wv4 wv4Var = ur6Var.f;
        boolean z = this.P;
        int i = 0;
        if (wv4Var != null) {
            if (!z) {
                return abstractList;
            }
            zv4[] zv4VarArr = wv4Var.e;
            zv4[] zv4VarArr2 = new zv4[zv4VarArr.length];
            int length = zv4VarArr.length;
            int i2 = 0;
            while (i < length) {
                zv4 zv4Var = zv4VarArr[i];
                if (!zv4Var.c) {
                    zv4VarArr2[i2] = zv4Var;
                    i2++;
                }
                i++;
            }
            bn3 bn3Var = (bn3) this.k0.a;
            if (i2 != zv4VarArr.length) {
                zv4VarArr = (zv4[]) Arrays.copyOf(zv4VarArr2, i2);
            }
            return new pw4(zv4VarArr, bn3Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            ds6 ds6Var = (ds6) abstractList.get(i);
            if (!z || !ds6Var.b) {
                arrayList.add(ds6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.H5) {
            ArrayList arrayList = this.f0;
            arrayList.clear();
            if (!this.P) {
                ArrayList arrayList2 = gg7.w1(this.a).S1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    bbb bbbVar = (bbb) obj;
                    if (!bbbVar.g && !bbbVar.w) {
                        arrayList.add(bbbVar);
                    }
                }
            }
            i();
            j();
            hw4 hw4Var = this.f;
            if (hw4Var != null) {
                hw4Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= c50.d(32.0f, a.getCurrentActionBarHeight() + pm.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float e = this.W.e(z);
        float V1 = pm.V1(h, 0.0f, e);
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
            aVar.setAlpha(e);
            if (e <= 0.0f) {
                i = 8;
            }
            if (aVar.getVisibility() != i) {
                aVar.setVisibility(i);
            }
        }
        c6 c6Var = this.o0;
        if (c6Var != null) {
            c6Var.setAlpha(1.0f - e);
        }
        RectF rectF = pm.P;
        rectF.set(0.0f, V1, getWidth(), pm.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, pm.M(14.0f), pm.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, V1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(ur6 ur6Var, boolean z) {
        this.i0 = ur6Var;
        this.j0 = b(ur6Var);
        this.n0.clear();
        j();
        ur6 ur6Var2 = this.i0;
        ur6 ur6Var3 = (ur6) this.k0.f;
        TextView textView = this.H;
        if (ur6Var2 == ur6Var3) {
            textView.setText(rf6.M0(2131752162, null));
        } else if (ur6Var2 == p0) {
            textView.setText(rf6.M0(2131744093, null));
        } else {
            textView.setText(ur6Var2.c);
        }
        this.f.f();
        o22 o22Var = this.e;
        if (z) {
            n86 n86Var = new n86(getContext(), 2);
            n86Var.a = 1;
            n86Var.p = pm.M(16.0f) + (-a.getCurrentActionBarHeight());
            o22Var.v0(n86Var);
            return;
        }
        o22Var.g1(1, pm.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        jw4 jw4Var;
        if (this.e0 != null) {
            ArrayList arrayList = this.n0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.d0.a((ds6) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    pv pvVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ds6 ds6Var = (ds6) obj;
                        if (ds6Var.b && !ds6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < pvVar.getChildCount()) {
                                    View childAt = pvVar.getChildAt(i2);
                                    if (childAt instanceof jw4) {
                                        jw4Var = (jw4) childAt;
                                        if (jw4Var.W == ds6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    jw4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(jw4Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.e0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        pm.a4(pvVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (pm.q.y * 0.35f);
    }

    public ur6 getSelectedAlbum() {
        return this.i0;
    }

    public String getTitle() {
        int i;
        if (this.P) {
            i = 2131754421;
        } else {
            i = 2131752044;
        }
        return rf6.M0(i, null);
    }

    public final int h() {
        int padding;
        pv pvVar = this.d;
        if (pvVar != null && pvVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < pvVar.getChildCount(); i2++) {
                View childAt = pvVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (pvVar == null) {
            return padding;
        }
        return pm.Y1(pvVar.getAlpha(), 0, padding);
    }

    public final void i() {
        vd vdVar;
        s52 s52Var = this.J;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = s52Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.k0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.m0 = arrayList2;
        Collections.sort(arrayList2, new bw4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.f0;
        boolean isEmpty = arrayList3.isEmpty();
        ur6 ur6Var = p0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.m0;
            arrayList4.add(!arrayList4.isEmpty(), ur6Var);
        }
        boolean isEmpty2 = this.m0.isEmpty();
        TextView textView = this.H;
        if (isEmpty2) {
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            return;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.I, (Drawable) null);
        int size = this.m0.size();
        for (int i = 0; i < size; i++) {
            ur6 ur6Var2 = (ur6) this.m0.get(i);
            j63 j63Var = this.b;
            if (ur6Var2 == ur6Var) {
                vdVar = new vd(getContext(), ur6Var2.d, rf6.N0("StoryDraftsAlbum"), arrayList3.size(), j63Var);
            } else {
                List b = b(ur6Var2);
                if (!b.isEmpty()) {
                    vdVar = new vd(getContext(), ur6Var2.d, ur6Var2.c, b.size(), j63Var);
                }
            }
            s52Var.getPopupLayout().addView(vdVar);
            vdVar.setOnClickListener(new ug3(this, ur6Var2, (byte) 18));
        }
    }

    public final void j() {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2 = this.m0;
        boolean z2 = true;
        if (arrayList2 != null && !arrayList2.isEmpty() && this.m0.get(0) == this.i0 && this.f0.size() > 2) {
            z = true;
        } else {
            z = false;
        }
        this.g0 = z;
        if (z || (this.i0 != p0 && ((arrayList = this.m0) == null || arrayList.isEmpty() || this.m0.get(0) != this.i0))) {
            z2 = false;
        }
        this.h0 = z2;
    }

    public final void k() {
        float f;
        float f2;
        int M;
        ArrayList arrayList = this.n0;
        boolean isEmpty = arrayList.isEmpty();
        boolean z = !isEmpty;
        float f3 = 0.0f;
        float f4 = 1.0f;
        ImageView imageView = this.L;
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
                M = -pm.n;
            } else {
                M = pm.M(8.0f);
            }
            qp8.u(scaleY.translationY(M), t43.h, 320L);
        }
        LinearLayout linearLayout = this.M;
        if (linearLayout != null) {
            k61 k61Var = this.N;
            if (k61Var != null) {
                k61Var.i(rf6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = pm.M(10.0f);
            int M3 = pm.M(10.0f);
            int M4 = pm.M(10.0f);
            if (pm.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, pm.M(f6) + pm.n);
            if (this.a0 != z) {
                this.a0 = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = pm.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(t43.h).setDuration(320L).setListener(new ij4(this, z, (byte) 2)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        cx4 a = cx4.a();
        ArrayList arrayList = a.c;
        zw4 zw4Var = this.l0;
        if (!arrayList.contains(zw4Var)) {
            arrayList.add(zw4Var);
        }
        yw4 yw4Var = a.d;
        if (yw4Var != null) {
            d(this, yw4Var);
        }
        ws7.f(this.a).b(this, ws7.H5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cx4.a().c(this.l0);
        ws7.f(this.a).n(this, ws7.H5);
        jw4.i0.clear();
        jw4.j0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = jw4.g0;
            if (i < arrayList.size()) {
                ((uq3) arrayList.get(i)).cleanupQueue();
                ((uq3) arrayList.get(i)).recycle();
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
        int currentActionBarHeight = a.getCurrentActionBarHeight() + pm.m;
        pv pvVar = this.d;
        pvVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = pm.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + pm.m;
        int M3 = pm.M(1.0f);
        LinearLayout linearLayout = this.M;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (pm.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = pm.M(i3 + 114);
        }
        pvVar.setPadding(M2, currentActionBarHeight2, M3, M + pm.n);
        ImageView imageView = this.L;
        if (imageView != null) {
            imageView.setTranslationY(-pm.n);
        }
        if (linearLayout != null) {
            int M4 = pm.M(10.0f);
            int M5 = pm.M(10.0f);
            int M6 = pm.M(10.0f);
            if (pm.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, pm.M(f2) + pm.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + pm.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = pm.n;
        int i4 = pm.m;
        int M7 = pm.M(10.0f);
        TextView textView = this.H;
        textView.setPadding(0, i4, M7, 0);
        if (!pm.S1()) {
            Point point = pm.q;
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
        this.V = i;
    }

    public void setMultipleOnClick(boolean z) {
        if (this.U != z) {
            this.U = z;
            pm.a4(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.c0 = runnable;
    }

    public void setOnSelectListener(rjf rjfVar) {
        this.d0 = rjfVar;
    }

    public void setOnSelectMultipleListener(tjf tjfVar) {
        this.e0 = tjfVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
