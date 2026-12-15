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
public abstract class ay4 extends FrameLayout implements nv7 {
    public static final iu6 m0 = new iu6();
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
    public qmc a0;
    public final s83 b;
    public smc b0;
    public final Paint c;
    public final ArrayList c0;
    public final cv d;
    public boolean d0;
    public final js0 e;
    public boolean e0;
    public final ux4 f;
    public iu6 f0;
    public List g0;
    public final FrameLayout h;
    public final eq h0;
    public final my4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final dg9 n;
    public final rx4 r;
    public final wcb s;
    public final d46 w;
    public boolean x;
    public final a y;

    public ay4(int i, Context context, s83 s83Var, iu6 iu6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        ly4 ly4Var;
        iu6 iu6Var2 = iu6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new gn(this, 0L, 350L, f73.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new eq((byte) 4);
        this.i0 = new my4(new WeakReference(this), new km4((byte) 19));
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
        cvVar.setItemSelectorColorProvider(new km4((byte) 21));
        ux4 ux4Var = new ux4(this);
        this.f = ux4Var;
        cvVar.setAdapter(ux4Var);
        js0 js0Var = new js0(this, (byte) 3);
        this.e = js0Var;
        cvVar.setLayoutManager(js0Var);
        cvVar.setFastScrollEnabled(1);
        cvVar.setFastScrollVisible(true);
        cvVar.getFastScroll().setAlpha(0.0f);
        js0Var.O = new is1(this, (byte) 6);
        cvVar.i(new js1((byte) 6));
        cvVar.setClipToPadding(false);
        addView(cvVar, h3f.e(-1, -1, 119));
        cvVar.setOnItemClickListener(new rf9(this) {
            public final ay4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                qmc qmcVar;
                byte b = r2;
                Bitmap bitmap = null;
                ay4 ay4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = ay4Var.k0;
                        ArrayList arrayList3 = ay4Var.c0;
                        if (i2 >= 2 && ay4Var.a0 != null && (view instanceof wx4)) {
                            wx4 wx4Var = (wx4) view;
                            int i3 = i2 - 2;
                            if (ay4Var.d0) {
                                if (i3 == 0) {
                                    ay4Var.f(ay4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (ay4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    dib dibVar = (dib) arrayList3.get(i3);
                                    qmc qmcVar2 = ay4Var.a0;
                                    if (dibVar.K) {
                                        bitmap = ay4.e(wx4Var);
                                    }
                                    qmcVar2.a(dibVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < ay4Var.g0.size()) {
                                tu6 tu6Var = (tu6) ay4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !ay4Var.R) {
                                    qmc qmcVar3 = ay4Var.a0;
                                    if (tu6Var.b && !tu6Var.d()) {
                                        bitmap = ay4.e(wx4Var);
                                    }
                                    qmcVar3.a(tu6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(tu6Var)) {
                                    arrayList2.remove(tu6Var);
                                } else if (arrayList2.size() + 1 > ay4Var.S) {
                                    int i4 = -ay4Var.O;
                                    ay4Var.O = i4;
                                    bm.D3(i4, wx4Var, null);
                                    gy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(tu6Var);
                                }
                                bm.Y3(ay4Var.d);
                                ay4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        rx4 rx4Var = ay4Var.r;
                        t7 t7Var = ay4Var.H;
                        if (t7Var != null) {
                            bm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < rx4Var.c.size() && (qmcVar = ay4Var.a0) != null) {
                            qmcVar.a(rx4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        cvVar.setOnItemLongClickListener(new gx3(this, (byte) 25));
        cvVar.setOnScrollListener(new qx4(this, (byte) 0));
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
        addView(aVar, h3f.e(-1, -2, 55));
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
        aVar.addView(c72Var, 0, h3f.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        c72Var.setOnClickListener(new View.OnClickListener(this) {
            public final ay4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                ay4 ay4Var = this.b;
                switch (b) {
                    case 0:
                        if (ay4Var.J.getAlpha() >= 0.25f) {
                            ay4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        ay4Var.g(false);
                        return;
                    case 2:
                        ay4Var.G.U(null, null);
                        return;
                    default:
                        if (ay4Var.J.getAlpha() >= 0.25f) {
                            ay4Var.g(false);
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
        c72Var.addView(textView, h3f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, h3f.e(-1, -1, 119));
        dg9 dg9Var = new dg9(context, s83Var);
        this.n = dg9Var;
        dg9Var.setLayoutManager(new ac5(3));
        rx4 rx4Var = new rx4(this);
        this.r = rx4Var;
        dg9Var.setAdapter(rx4Var);
        dg9Var.setOnScrollListener(new qx4(this, (byte) 1));
        dg9Var.setClipToPadding(true);
        float f3 = 10.0f;
        dg9Var.i(new js1((byte) 5));
        frameLayout.addView(dg9Var, h3f.e(-1, -1, 119));
        do2 do2Var = new do2(context, s83Var, (byte) 1);
        do2Var.setViewType(2);
        do2Var.setAlpha(0.0f);
        do2Var.setVisibility(8);
        frameLayout.addView(do2Var, h3f.e(-1, -1, 119));
        wcb wcbVar = new wcb(context, do2Var, 11, s83Var);
        this.s = wcbVar;
        wcbVar.d.setTextSize(1, 16.0f);
        ezb.X(wcbVar.d, cyb.s6, s83Var);
        wcbVar.d.setTypeface(null);
        wcbVar.d.setText(hi6.M0(2131745400, null));
        this.w = new d46(this, false, new bi3(this, (byte) 11));
        frameLayout.addView(wcbVar, h3f.e(-1, -1, 119));
        dg9Var.setEmptyView(wcbVar);
        t7 a = x.a(0, 2131232512);
        a.N();
        a.I = new ln0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(hi6.M0(2131745401, null));
        dg9Var.setOnItemClickListener(new rf9(this) {
            public final ay4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                qmc qmcVar;
                byte b = r2;
                Bitmap bitmap = null;
                ay4 ay4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = ay4Var.k0;
                        ArrayList arrayList3 = ay4Var.c0;
                        if (i2 >= 2 && ay4Var.a0 != null && (view instanceof wx4)) {
                            wx4 wx4Var = (wx4) view;
                            int i3 = i2 - 2;
                            if (ay4Var.d0) {
                                if (i3 == 0) {
                                    ay4Var.f(ay4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (ay4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    dib dibVar = (dib) arrayList3.get(i3);
                                    qmc qmcVar2 = ay4Var.a0;
                                    if (dibVar.K) {
                                        bitmap = ay4.e(wx4Var);
                                    }
                                    qmcVar2.a(dibVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < ay4Var.g0.size()) {
                                tu6 tu6Var = (tu6) ay4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !ay4Var.R) {
                                    qmc qmcVar3 = ay4Var.a0;
                                    if (tu6Var.b && !tu6Var.d()) {
                                        bitmap = ay4.e(wx4Var);
                                    }
                                    qmcVar3.a(tu6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(tu6Var)) {
                                    arrayList2.remove(tu6Var);
                                } else if (arrayList2.size() + 1 > ay4Var.S) {
                                    int i4 = -ay4Var.O;
                                    ay4Var.O = i4;
                                    bm.D3(i4, wx4Var, null);
                                    gy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(tu6Var);
                                }
                                bm.Y3(ay4Var.d);
                                ay4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        rx4 rx4Var2 = ay4Var.r;
                        t7 t7Var = ay4Var.H;
                        if (t7Var != null) {
                            bm.w1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < rx4Var2.c.size() && (qmcVar = ay4Var.a0) != null) {
                            qmcVar.a(rx4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = lj7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                dib dibVar = (dib) obj;
                if (!dibVar.g && !dibVar.w) {
                    this.c0.add(dibVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            ezb.h(cyb.b5, s83Var, linearLayout);
            linearLayout.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(bm.n > 0 ? 0.0f : f3) + bm.n);
            addView(linearLayout, h3f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(bm.M(32.0f));
            linearLayout.setVisibility(8);
            o61 o61Var = new o61(s83Var, context, true);
            o61Var.setRoundRadius(24);
            this.K = o61Var;
            o61Var.i(hi6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(o61Var, h3f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                o61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final ay4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ay4 ay4Var = this.b;
                        switch (b) {
                            case 0:
                                if (ay4Var.J.getAlpha() >= 0.25f) {
                                    ay4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                ay4Var.g(false);
                                return;
                            case 2:
                                ay4Var.G.U(null, null);
                                return;
                            default:
                                if (ay4Var.J.getAlpha() >= 0.25f) {
                                    ay4Var.g(false);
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
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) hi6.M0(2131744339, null));
            o61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(o61Var2, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            o61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final ay4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ay4 ay4Var = this.b;
                    switch (b) {
                        case 0:
                            if (ay4Var.J.getAlpha() >= 0.25f) {
                                ay4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            ay4Var.g(false);
                            return;
                        case 2:
                            ay4Var.G.U(null, null);
                            return;
                        default:
                            if (ay4Var.J.getAlpha() >= 0.25f) {
                                ay4Var.g(false);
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
            int i3 = cyb.xi;
            ShapeDrawable H = cyb.H(M, cyb.u0(i3, s83Var));
            azb M2 = ezb.M(i3);
            imageView.setBackground(H);
            ezb.j(imageView, H, M2, null, s83Var);
            r9f.b(imageView, 0.1f, 1.5f);
            addView(imageView, h3f.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final ay4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    ay4 ay4Var = this.b;
                    switch (b) {
                        case 0:
                            if (ay4Var.J.getAlpha() >= 0.25f) {
                                ay4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            ay4Var.g(false);
                            return;
                        case 2:
                            ay4Var.G.U(null, null);
                            return;
                        default:
                            if (ay4Var.J.getAlpha() >= 0.25f) {
                                ay4Var.g(false);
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
        if (py4.n != null) {
            ly4Var = py4.n.d;
        } else {
            ly4Var = null;
        }
        eqVar.q(ly4Var, new km4((byte) 20));
        if (iu6Var2 != null && iu6Var2 != m0) {
            iu6Var2 = this.h0.f(iu6Var2);
        }
        i();
        if (iu6Var2 != null && (iu6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = iu6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                iu6Var2 = (iu6) this.j0.get(0);
                this.f0 = iu6Var2;
            } else {
                iu6Var2 = (iu6) this.h0.f;
                this.f0 = iu6Var2;
            }
        }
        this.g0 = b(iu6Var2);
        j();
        iu6 iu6Var3 = this.f0;
        if (iu6Var3 == ((iu6) this.h0.f)) {
            this.E.setText(hi6.M0(2131752197, null));
            return;
        }
        iu6 iu6Var4 = m0;
        TextView textView2 = this.E;
        if (iu6Var3 == iu6Var4) {
            textView2.setText(hi6.M0(2131744236, null));
        } else {
            textView2.setText(iu6Var3.c);
        }
    }

    public static void d(ay4 ay4Var, ly4 ly4Var) {
        eq eqVar = ay4Var.h0;
        ArrayList arrayList = ay4Var.k0;
        if (eqVar.q(ly4Var, new km4((byte) 18))) {
            ay4Var.i();
            iu6 iu6Var = ay4Var.f0;
            if (iu6Var == null) {
                ArrayList arrayList2 = ay4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    iu6Var = (iu6) ay4Var.j0.get(0);
                    ay4Var.f0 = iu6Var;
                } else {
                    iu6Var = (iu6) eqVar.f;
                    ay4Var.f0 = iu6Var;
                }
            } else if (iu6Var != m0) {
                iu6Var = eqVar.f(iu6Var);
                if (iu6Var == null) {
                    iu6Var = (iu6) eqVar.f;
                }
                ay4Var.f0 = iu6Var;
            }
            ay4Var.g0 = ay4Var.b(iu6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof tu6) && ((pd3) eqVar.a).G((tu6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            ay4Var.j();
            ux4 ux4Var = ay4Var.f;
            if (ux4Var != null) {
                ux4Var.f();
            }
        }
    }

    public static Bitmap e(wx4 wx4Var) {
        Bitmap bitmap;
        if (wx4Var != null && (bitmap = wx4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(iu6 iu6Var) {
        if (iu6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = iu6Var.e;
        hx4 hx4Var = iu6Var.f;
        boolean z = this.M;
        int i = 0;
        if (hx4Var != null) {
            if (!z) {
                return abstractList;
            }
            kx4[] kx4VarArr = hx4Var.e;
            kx4[] kx4VarArr2 = new kx4[kx4VarArr.length];
            int length = kx4VarArr.length;
            int i2 = 0;
            while (i < length) {
                kx4 kx4Var = kx4VarArr[i];
                if (!kx4Var.c) {
                    kx4VarArr2[i2] = kx4Var;
                    i2++;
                }
                i++;
            }
            pd3 pd3Var = (pd3) this.h0.a;
            if (i2 != kx4VarArr.length) {
                kx4VarArr = (kx4[]) Arrays.copyOf(kx4VarArr2, i2);
            }
            return new cy4(kx4VarArr, pd3Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            tu6 tu6Var = (tu6) abstractList.get(i);
            if (!z || !tu6Var.b) {
                arrayList.add(tu6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.D5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = lj7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    dib dibVar = (dib) obj;
                    if (!dibVar.g && !dibVar.w) {
                        arrayList.add(dibVar);
                    }
                }
            }
            i();
            j();
            ux4 ux4Var = this.f;
            if (ux4Var != null) {
                ux4Var.f();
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

    public final void f(iu6 iu6Var, boolean z) {
        this.f0 = iu6Var;
        this.g0 = b(iu6Var);
        this.k0.clear();
        j();
        iu6 iu6Var2 = this.f0;
        iu6 iu6Var3 = (iu6) this.h0.f;
        TextView textView = this.E;
        if (iu6Var2 == iu6Var3) {
            textView.setText(hi6.M0(2131752197, null));
        } else if (iu6Var2 == m0) {
            textView.setText(hi6.M0(2131744236, null));
        } else {
            textView.setText(iu6Var2.c);
        }
        this.f.f();
        js0 js0Var = this.e;
        if (z) {
            pb6 pb6Var = new pb6(getContext(), 2);
            pb6Var.a = 1;
            pb6Var.p = bm.M(16.0f) + (-a.getCurrentActionBarHeight());
            js0Var.v0(pb6Var);
            return;
        }
        js0Var.g1(1, bm.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        wx4 wx4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((tu6) arrayList.get(0), null);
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
                        tu6 tu6Var = (tu6) obj;
                        if (tu6Var.b && !tu6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < cvVar.getChildCount()) {
                                    View childAt = cvVar.getChildAt(i2);
                                    if (childAt instanceof wx4) {
                                        wx4Var = (wx4) childAt;
                                        if (wx4Var.T == tu6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    wx4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(wx4Var);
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

    public iu6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752080;
        }
        return hi6.M0(i, null);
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
        Collections.sort(arrayList2, new mx4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        iu6 iu6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), iu6Var);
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
            iu6 iu6Var2 = (iu6) this.j0.get(i);
            s83 s83Var = this.b;
            if (iu6Var2 == iu6Var) {
                wcVar = new wc(getContext(), iu6Var2.d, hi6.N0("StoryDraftsAlbum"), arrayList3.size(), s83Var);
            } else {
                List b = b(iu6Var2);
                if (!b.isEmpty()) {
                    wcVar = new wc(getContext(), iu6Var2.d, iu6Var2.c, b.size(), s83Var);
                }
            }
            c72Var.getPopupLayout().addView(wcVar);
            wcVar.setOnClickListener(new eh3(this, iu6Var2, (byte) 19));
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
            ct8.u(scaleY.translationY(M), f73.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            o61 o61Var = this.K;
            if (o61Var != null) {
                o61Var.i(hi6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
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
                alpha2.translationY(f3).setInterpolator(f73.h).setDuration(320L).setListener(new fj4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        py4 a = py4.a();
        ArrayList arrayList = a.c;
        my4 my4Var = this.i0;
        if (!arrayList.contains(my4Var)) {
            arrayList.add(my4Var);
        }
        ly4 ly4Var = a.d;
        if (ly4Var != null) {
            d(this, ly4Var);
        }
        rv7.f(this.a).b(this, rv7.D5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        py4.a().c(this.i0);
        rv7.f(this.a).n(this, rv7.D5);
        wx4.f0.clear();
        wx4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = wx4.d0;
            if (i < arrayList.size()) {
                ((tr3) arrayList.get(i)).cleanupQueue();
                ((tr3) arrayList.get(i)).recycle();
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

    public void setOnSelectListener(qmc qmcVar) {
        this.a0 = qmcVar;
    }

    public void setOnSelectMultipleListener(smc smcVar) {
        this.b0 = smcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
