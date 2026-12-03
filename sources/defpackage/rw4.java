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
public abstract class rw4 extends FrameLayout implements zr7 {
    public static final as6 m0 = new as6();
    public final TextView E;
    public final Drawable F;
    public final x62 G;
    public final r7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final a61 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final tm T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public iic a0;
    public final w73 b;
    public kic b0;
    public final Paint c;
    public final ArrayList c0;
    public final ru d;
    public boolean d0;
    public final xr0 e;
    public boolean e0;
    public final lw4 f;
    public as6 f0;
    public List g0;
    public final FrameLayout h;
    public final qp h0;
    public final ex4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final lc9 n;
    public final jw4 r;
    public final s8b s;
    public final m16 w;
    public boolean x;
    public final a y;

    public rw4(int i, Context context, w73 w73Var, as6 as6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        dx4 dx4Var;
        as6 as6Var2 = as6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new tm(this, 0L, 350L, j63.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new qp((byte) 4);
        this.i0 = new ex4(new WeakReference(this), new dl4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = w73Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(ol.M(2.33f), 0.0f, ol.M(-0.4f), 134217728);
        ru ruVar = new ru(this, context, w73Var, (byte) 22);
        this.d = ruVar;
        ruVar.setItemSelectorColorProvider(new dl4((byte) 21));
        lw4 lw4Var = new lw4(this);
        this.f = lw4Var;
        ruVar.setAdapter(lw4Var);
        xr0 xr0Var = new xr0(this, (byte) 3);
        this.e = xr0Var;
        ruVar.setLayoutManager(xr0Var);
        ruVar.setFastScrollEnabled(1);
        ruVar.setFastScrollVisible(true);
        ruVar.getFastScroll().setAlpha(0.0f);
        xr0Var.O = new as1(this, (byte) 6);
        ruVar.i(new bs1((byte) 6));
        ruVar.setClipToPadding(false);
        addView(ruVar, sye.e(-1, -1, 119));
        ruVar.setOnItemClickListener(new zb9(this) {
            public final rw4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                iic iicVar;
                byte b = r2;
                Bitmap bitmap = null;
                rw4 rw4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = rw4Var.k0;
                        ArrayList arrayList3 = rw4Var.c0;
                        if (i2 >= 2 && rw4Var.a0 != null && (view instanceof nw4)) {
                            nw4 nw4Var = (nw4) view;
                            int i3 = i2 - 2;
                            if (rw4Var.d0) {
                                if (i3 == 0) {
                                    rw4Var.f(rw4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (rw4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    vdb vdbVar = (vdb) arrayList3.get(i3);
                                    iic iicVar2 = rw4Var.a0;
                                    if (vdbVar.K) {
                                        bitmap = rw4.e(nw4Var);
                                    }
                                    iicVar2.a(vdbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < rw4Var.g0.size()) {
                                ks6 ks6Var = (ks6) rw4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !rw4Var.R) {
                                    iic iicVar3 = rw4Var.a0;
                                    if (ks6Var.b && !ks6Var.d()) {
                                        bitmap = rw4.e(nw4Var);
                                    }
                                    iicVar3.a(ks6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(ks6Var)) {
                                    arrayList2.remove(ks6Var);
                                } else if (arrayList2.size() + 1 > rw4Var.S) {
                                    int i4 = -rw4Var.O;
                                    rw4Var.O = i4;
                                    ol.B3(i4, nw4Var, null);
                                    vx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(ks6Var);
                                }
                                ol.W3(rw4Var.d);
                                rw4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        jw4 jw4Var = rw4Var.r;
                        r7 r7Var = rw4Var.H;
                        if (r7Var != null) {
                            ol.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < jw4Var.c.size() && (iicVar = rw4Var.a0) != null) {
                            iicVar.a(jw4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        ruVar.setOnItemLongClickListener(new iw3(this, (byte) 25));
        ruVar.setOnScrollListener(new iw4(this, (byte) 0));
        a aVar = new a(context, w73Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231246);
        aVar.K(436207615, false);
        aVar.L(-1, false);
        aVar.L(-1, true);
        addView(aVar, sye.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new ep2(this, (byte) 18));
        r6 w = aVar.w();
        x62 x62Var = new x62(this, context, w, w73Var, (byte) 1);
        this.G = x62Var;
        x62Var.setSubMenuOpenSide(1);
        if (ol.P1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(x62Var, 0, sye.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        x62Var.setOnClickListener(new View.OnClickListener(this) {
            public final rw4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                rw4 rw4Var = this.b;
                switch (b) {
                    case 0:
                        if (rw4Var.J.getAlpha() >= 0.25f) {
                            rw4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        rw4Var.g(false);
                        return;
                    case 2:
                        rw4Var.G.U(null, null);
                        return;
                    default:
                        if (rw4Var.J.getAlpha() >= 0.25f) {
                            rw4Var.g(false);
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
        textView.setTypeface(ol.o());
        Drawable mutate = context.getResources().getDrawable(2131231259).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(ol.M(4.0f));
        textView.setPadding(0, ol.m, ol.M(10.0f), 0);
        x62Var.addView(textView, sye.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, sye.e(-1, -1, 119));
        lc9 lc9Var = new lc9(context, w73Var);
        this.n = lc9Var;
        lc9Var.setLayoutManager(new l95(3));
        jw4 jw4Var = new jw4(this);
        this.r = jw4Var;
        lc9Var.setAdapter(jw4Var);
        lc9Var.setOnScrollListener(new iw4(this, (byte) 1));
        lc9Var.setClipToPadding(true);
        float f3 = 10.0f;
        lc9Var.i(new bs1((byte) 5));
        frameLayout.addView(lc9Var, sye.e(-1, -1, 119));
        in2 in2Var = new in2(context, w73Var, (byte) 1);
        in2Var.setViewType(2);
        in2Var.setAlpha(0.0f);
        in2Var.setVisibility(8);
        frameLayout.addView(in2Var, sye.e(-1, -1, 119));
        s8b s8bVar = new s8b(context, in2Var, 11, w73Var);
        this.s = s8bVar;
        s8bVar.d.setTextSize(1, 16.0f);
        uub.X(s8bVar.d, wtb.y6, w73Var);
        s8bVar.d.setTypeface(null);
        s8bVar.d.setText(of6.M0(2131745475, null));
        this.w = new m16(this, false, new wl3(this, (byte) 10));
        frameLayout.addView(s8bVar, sye.e(-1, -1, 119));
        lc9Var.setEmptyView(s8bVar);
        r7 a = w.a(0, 2131232506);
        a.N();
        a.I = new zm0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(of6.M0(2131745476, null));
        lc9Var.setOnItemClickListener(new zb9(this) {
            public final rw4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                iic iicVar;
                byte b = r2;
                Bitmap bitmap = null;
                rw4 rw4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = rw4Var.k0;
                        ArrayList arrayList3 = rw4Var.c0;
                        if (i2 >= 2 && rw4Var.a0 != null && (view instanceof nw4)) {
                            nw4 nw4Var = (nw4) view;
                            int i3 = i2 - 2;
                            if (rw4Var.d0) {
                                if (i3 == 0) {
                                    rw4Var.f(rw4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (rw4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    vdb vdbVar = (vdb) arrayList3.get(i3);
                                    iic iicVar2 = rw4Var.a0;
                                    if (vdbVar.K) {
                                        bitmap = rw4.e(nw4Var);
                                    }
                                    iicVar2.a(vdbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < rw4Var.g0.size()) {
                                ks6 ks6Var = (ks6) rw4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !rw4Var.R) {
                                    iic iicVar3 = rw4Var.a0;
                                    if (ks6Var.b && !ks6Var.d()) {
                                        bitmap = rw4.e(nw4Var);
                                    }
                                    iicVar3.a(ks6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(ks6Var)) {
                                    arrayList2.remove(ks6Var);
                                } else if (arrayList2.size() + 1 > rw4Var.S) {
                                    int i4 = -rw4Var.O;
                                    rw4Var.O = i4;
                                    ol.B3(i4, nw4Var, null);
                                    vx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(ks6Var);
                                }
                                ol.W3(rw4Var.d);
                                rw4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        jw4 jw4Var2 = rw4Var.r;
                        r7 r7Var = rw4Var.H;
                        if (r7Var != null) {
                            ol.u1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < jw4Var2.c.size() && (iicVar = rw4Var.a0) != null) {
                            iicVar.a(jw4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = yg7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                vdb vdbVar = (vdb) obj;
                if (!vdbVar.g && !vdbVar.w) {
                    this.c0.add(vdbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            uub.h(wtb.h5, w73Var, linearLayout);
            linearLayout.setPadding(ol.M(10.0f), ol.M(10.0f), ol.M(10.0f), ol.M(ol.n > 0 ? 0.0f : f3) + ol.n);
            addView(linearLayout, sye.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(ol.M(32.0f));
            linearLayout.setVisibility(8);
            a61 a61Var = new a61(w73Var, context, true);
            a61Var.setRoundRadius(24);
            this.K = a61Var;
            a61Var.i(of6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(a61Var, sye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                a61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final rw4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        rw4 rw4Var = this.b;
                        switch (b) {
                            case 0:
                                if (rw4Var.J.getAlpha() >= 0.25f) {
                                    rw4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                rw4Var.g(false);
                                return;
                            case 2:
                                rw4Var.G.U(null, null);
                                return;
                            default:
                                if (rw4Var.J.getAlpha() >= 0.25f) {
                                    rw4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            a61 a61Var2 = new a61(w73Var, context, z3);
            a61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            mo2 mo2Var = new mo2(2131231948, 0);
            mo2Var.r = -ol.M(1.33f);
            mo2Var.s = ol.M(0.66f);
            spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) of6.M0(2131744422, null));
            a61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(a61Var2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            a61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final rw4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    rw4 rw4Var = this.b;
                    switch (b) {
                        case 0:
                            if (rw4Var.J.getAlpha() >= 0.25f) {
                                rw4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            rw4Var.g(false);
                            return;
                        case 2:
                            rw4Var.G.U(null, null);
                            return;
                        default:
                            if (rw4Var.J.getAlpha() >= 0.25f) {
                                rw4Var.g(false);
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
            int M = ol.M(56.0f);
            int i3 = wtb.Fi;
            ShapeDrawable K = wtb.K(M, wtb.v0(i3, w73Var));
            qub M2 = uub.M(i3);
            imageView.setBackground(K);
            uub.j(imageView, K, M2, null, w73Var);
            d5f.b(imageView, 0.1f, 1.5f);
            addView(imageView, sye.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final rw4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    rw4 rw4Var = this.b;
                    switch (b) {
                        case 0:
                            if (rw4Var.J.getAlpha() >= 0.25f) {
                                rw4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            rw4Var.g(false);
                            return;
                        case 2:
                            rw4Var.G.U(null, null);
                            return;
                        default:
                            if (rw4Var.J.getAlpha() >= 0.25f) {
                                rw4Var.g(false);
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
        qp qpVar = this.h0;
        if (hx4.n != null) {
            dx4Var = hx4.n.d;
        } else {
            dx4Var = null;
        }
        qpVar.q(dx4Var, new dl4((byte) 20));
        if (as6Var2 != null && as6Var2 != m0) {
            as6Var2 = this.h0.f(as6Var2);
        }
        i();
        if (as6Var2 != null && (as6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = as6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                as6Var2 = (as6) this.j0.get(0);
                this.f0 = as6Var2;
            } else {
                as6Var2 = (as6) this.h0.f;
                this.f0 = as6Var2;
            }
        }
        this.g0 = b(as6Var2);
        j();
        as6 as6Var3 = this.f0;
        if (as6Var3 == ((as6) this.h0.f)) {
            this.E.setText(of6.M0(2131752195, null));
            return;
        }
        as6 as6Var4 = m0;
        TextView textView2 = this.E;
        if (as6Var3 == as6Var4) {
            textView2.setText(of6.M0(2131744319, null));
        } else {
            textView2.setText(as6Var3.c);
        }
    }

    public static void d(rw4 rw4Var, dx4 dx4Var) {
        qp qpVar = rw4Var.h0;
        ArrayList arrayList = rw4Var.k0;
        if (qpVar.q(dx4Var, new dl4((byte) 18))) {
            rw4Var.i();
            as6 as6Var = rw4Var.f0;
            if (as6Var == null) {
                ArrayList arrayList2 = rw4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    as6Var = (as6) rw4Var.j0.get(0);
                    rw4Var.f0 = as6Var;
                } else {
                    as6Var = (as6) qpVar.f;
                    rw4Var.f0 = as6Var;
                }
            } else if (as6Var != m0) {
                as6Var = qpVar.f(as6Var);
                if (as6Var == null) {
                    as6Var = (as6) qpVar.f;
                }
                rw4Var.f0 = as6Var;
            }
            rw4Var.g0 = rw4Var.b(as6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof ks6) && ((ww4) qpVar.a).b((ks6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            rw4Var.j();
            lw4 lw4Var = rw4Var.f;
            if (lw4Var != null) {
                lw4Var.f();
            }
        }
    }

    public static Bitmap e(nw4 nw4Var) {
        Bitmap bitmap;
        if (nw4Var != null && (bitmap = nw4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(as6 as6Var) {
        if (as6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = as6Var.e;
        aw4 aw4Var = as6Var.f;
        boolean z = this.M;
        int i = 0;
        if (aw4Var != null) {
            if (!z) {
                return abstractList;
            }
            dw4[] dw4VarArr = aw4Var.e;
            dw4[] dw4VarArr2 = new dw4[dw4VarArr.length];
            int length = dw4VarArr.length;
            int i2 = 0;
            while (i < length) {
                dw4 dw4Var = dw4VarArr[i];
                if (!dw4Var.c) {
                    dw4VarArr2[i2] = dw4Var;
                    i2++;
                }
                i++;
            }
            ww4 ww4Var = (ww4) this.h0.a;
            if (i2 != dw4VarArr.length) {
                dw4VarArr = (dw4[]) Arrays.copyOf(dw4VarArr2, i2);
            }
            return new tw4(dw4VarArr, ww4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            ks6 ks6Var = (ks6) abstractList.get(i);
            if (!z || !ks6Var.b) {
                arrayList.add(ks6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ds7.B5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = yg7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    vdb vdbVar = (vdb) obj;
                    if (!vdbVar.g && !vdbVar.w) {
                        arrayList.add(vdbVar);
                    }
                }
            }
            i();
            j();
            lw4 lw4Var = this.f;
            if (lw4Var != null) {
                lw4Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= z00.d(32.0f, a.getCurrentActionBarHeight() + ol.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float d = this.T.d(z);
        float S1 = ol.S1(h, 0.0f, d);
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
        RectF rectF = ol.P;
        rectF.set(0.0f, S1, getWidth(), ol.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, ol.M(14.0f), ol.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, S1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(as6 as6Var, boolean z) {
        this.f0 = as6Var;
        this.g0 = b(as6Var);
        this.k0.clear();
        j();
        as6 as6Var2 = this.f0;
        as6 as6Var3 = (as6) this.h0.f;
        TextView textView = this.E;
        if (as6Var2 == as6Var3) {
            textView.setText(of6.M0(2131752195, null));
        } else if (as6Var2 == m0) {
            textView.setText(of6.M0(2131744319, null));
        } else {
            textView.setText(as6Var2.c);
        }
        this.f.f();
        xr0 xr0Var = this.e;
        if (z) {
            w86 w86Var = new w86(getContext(), 2);
            w86Var.a = 1;
            w86Var.p = ol.M(16.0f) + (-a.getCurrentActionBarHeight());
            xr0Var.v0(w86Var);
            return;
        }
        xr0Var.g1(1, ol.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        nw4 nw4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((ks6) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    ru ruVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ks6 ks6Var = (ks6) obj;
                        if (ks6Var.b && !ks6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < ruVar.getChildCount()) {
                                    View childAt = ruVar.getChildAt(i2);
                                    if (childAt instanceof nw4) {
                                        nw4Var = (nw4) childAt;
                                        if (nw4Var.T == ks6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    nw4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(nw4Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        ol.W3(ruVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (ol.q.y * 0.35f);
    }

    public as6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752078;
        }
        return of6.M0(i, null);
    }

    public final int h() {
        int padding;
        ru ruVar = this.d;
        if (ruVar != null && ruVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < ruVar.getChildCount(); i2++) {
                View childAt = ruVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (ruVar == null) {
            return padding;
        }
        return ol.V1(ruVar.getAlpha(), 0, padding);
    }

    public final void i() {
        sc scVar;
        x62 x62Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = x62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new fw4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        as6 as6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), as6Var);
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
            as6 as6Var2 = (as6) this.j0.get(i);
            w73 w73Var = this.b;
            if (as6Var2 == as6Var) {
                scVar = new sc(getContext(), as6Var2.d, of6.N0("StoryDraftsAlbum"), arrayList3.size(), w73Var);
            } else {
                List b = b(as6Var2);
                if (!b.isEmpty()) {
                    scVar = new sc(getContext(), as6Var2.d, as6Var2.c, b.size(), w73Var);
                }
            }
            x62Var.getPopupLayout().addView(scVar);
            scVar.setOnClickListener(new ig3(this, as6Var2, (byte) 18));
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
                M = -ol.n;
            } else {
                M = ol.M(8.0f);
            }
            np8.t(scaleY.translationY(M), j63.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            a61 a61Var = this.K;
            if (a61Var != null) {
                a61Var.i(of6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = ol.M(10.0f);
            int M3 = ol.M(10.0f);
            int M4 = ol.M(10.0f);
            if (ol.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, ol.M(f6) + ol.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = ol.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(j63.h).setDuration(320L).setListener(new zh4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        hx4 a = hx4.a();
        ArrayList arrayList = a.c;
        ex4 ex4Var = this.i0;
        if (!arrayList.contains(ex4Var)) {
            arrayList.add(ex4Var);
        }
        dx4 dx4Var = a.d;
        if (dx4Var != null) {
            d(this, dx4Var);
        }
        ds7.f(this.a).b(this, ds7.B5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hx4.a().c(this.i0);
        ds7.f(this.a).n(this, ds7.B5);
        nw4.f0.clear();
        nw4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = nw4.d0;
            if (i < arrayList.size()) {
                ((vq3) arrayList.get(i)).cleanupQueue();
                ((vq3) arrayList.get(i)).recycle();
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
        int currentActionBarHeight = a.getCurrentActionBarHeight() + ol.m;
        ru ruVar = this.d;
        ruVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = ol.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + ol.m;
        int M3 = ol.M(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (ol.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = ol.M(i3 + 114);
        }
        ruVar.setPadding(M2, currentActionBarHeight2, M3, M + ol.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-ol.n);
        }
        if (linearLayout != null) {
            int M4 = ol.M(10.0f);
            int M5 = ol.M(10.0f);
            int M6 = ol.M(10.0f);
            if (ol.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, ol.M(f2) + ol.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + ol.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = ol.n;
        int i4 = ol.m;
        int M7 = ol.M(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i4, M7, 0);
        if (!ol.P1()) {
            Point point = ol.q;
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
            ol.W3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(iic iicVar) {
        this.a0 = iicVar;
    }

    public void setOnSelectMultipleListener(kic kicVar) {
        this.b0 = kicVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
