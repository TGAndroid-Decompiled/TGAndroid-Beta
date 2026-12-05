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
public abstract class cx4 extends FrameLayout implements nt7 {
    public static final ms6 m0 = new ms6();
    public final TextView E;
    public final Drawable F;
    public final x62 G;
    public final s7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final b61 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final um T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public yjc a0;
    public final w73 b;
    public akc b0;
    public final Paint c;
    public final ArrayList c0;
    public final su d;
    public boolean d0;
    public final yr0 e;
    public boolean e0;
    public final ww4 f;
    public ms6 f0;
    public List g0;
    public final FrameLayout h;
    public final rp h0;
    public final ox4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final td9 n;
    public final uw4 r;
    public final gab s;
    public final x16 w;
    public boolean x;
    public final a y;

    public cx4(int i, Context context, w73 w73Var, ms6 ms6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        nx4 nx4Var;
        ms6 ms6Var2 = ms6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new um(this, 0L, 350L, j63.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new rp((byte) 4);
        this.i0 = new ox4(new WeakReference(this), new ol4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = w73Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(pl.M(2.33f), 0.0f, pl.M(-0.4f), 134217728);
        su suVar = new su(this, context, w73Var, (byte) 22);
        this.d = suVar;
        suVar.setItemSelectorColorProvider(new ol4((byte) 21));
        ww4 ww4Var = new ww4(this);
        this.f = ww4Var;
        suVar.setAdapter(ww4Var);
        yr0 yr0Var = new yr0(this, (byte) 3);
        this.e = yr0Var;
        suVar.setLayoutManager(yr0Var);
        suVar.setFastScrollEnabled(1);
        suVar.setFastScrollVisible(true);
        suVar.getFastScroll().setAlpha(0.0f);
        yr0Var.O = new as1(this, (byte) 6);
        suVar.i(new bs1((byte) 6));
        suVar.setClipToPadding(false);
        addView(suVar, j0f.e(-1, -1, 119));
        suVar.setOnItemClickListener(new hd9(this) {
            public final cx4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                yjc yjcVar;
                byte b = r2;
                Bitmap bitmap = null;
                cx4 cx4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = cx4Var.k0;
                        ArrayList arrayList3 = cx4Var.c0;
                        if (i2 >= 2 && cx4Var.a0 != null && (view instanceof yw4)) {
                            yw4 yw4Var = (yw4) view;
                            int i3 = i2 - 2;
                            if (cx4Var.d0) {
                                if (i3 == 0) {
                                    cx4Var.f(cx4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (cx4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    lfb lfbVar = (lfb) arrayList3.get(i3);
                                    yjc yjcVar2 = cx4Var.a0;
                                    if (lfbVar.K) {
                                        bitmap = cx4.e(yw4Var);
                                    }
                                    yjcVar2.a(lfbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < cx4Var.g0.size()) {
                                ws6 ws6Var = (ws6) cx4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !cx4Var.R) {
                                    yjc yjcVar3 = cx4Var.a0;
                                    if (ws6Var.b && !ws6Var.d()) {
                                        bitmap = cx4.e(yw4Var);
                                    }
                                    yjcVar3.a(ws6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(ws6Var)) {
                                    arrayList2.remove(ws6Var);
                                } else if (arrayList2.size() + 1 > cx4Var.S) {
                                    int i4 = -cx4Var.O;
                                    cx4Var.O = i4;
                                    pl.C3(i4, yw4Var, null);
                                    wx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(ws6Var);
                                }
                                pl.X3(cx4Var.d);
                                cx4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        uw4 uw4Var = cx4Var.r;
                        s7 s7Var = cx4Var.H;
                        if (s7Var != null) {
                            pl.v1(s7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < uw4Var.c.size() && (yjcVar = cx4Var.a0) != null) {
                            yjcVar.a(uw4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        suVar.setOnItemLongClickListener(new kw3(this, (byte) 25));
        suVar.setOnScrollListener(new tw4(this, (byte) 0));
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
        addView(aVar, j0f.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new fp2(this, (byte) 18));
        r6 w = aVar.w();
        x62 x62Var = new x62(this, context, w, w73Var, (byte) 1);
        this.G = x62Var;
        x62Var.setSubMenuOpenSide(1);
        if (pl.Q1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(x62Var, 0, j0f.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        x62Var.setOnClickListener(new View.OnClickListener(this) {
            public final cx4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cx4 cx4Var = this.b;
                switch (b) {
                    case 0:
                        if (cx4Var.J.getAlpha() >= 0.25f) {
                            cx4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        cx4Var.g(false);
                        return;
                    case 2:
                        cx4Var.G.U(null, null);
                        return;
                    default:
                        if (cx4Var.J.getAlpha() >= 0.25f) {
                            cx4Var.g(false);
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
        textView.setTypeface(pl.o());
        Drawable mutate = context.getResources().getDrawable(2131231259).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(pl.M(4.0f));
        textView.setPadding(0, pl.m, pl.M(10.0f), 0);
        x62Var.addView(textView, j0f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, j0f.e(-1, -1, 119));
        td9 td9Var = new td9(context, w73Var);
        this.n = td9Var;
        td9Var.setLayoutManager(new v95(3));
        uw4 uw4Var = new uw4(this);
        this.r = uw4Var;
        td9Var.setAdapter(uw4Var);
        td9Var.setOnScrollListener(new tw4(this, (byte) 1));
        td9Var.setClipToPadding(true);
        float f3 = 10.0f;
        td9Var.i(new bs1((byte) 5));
        frameLayout.addView(td9Var, j0f.e(-1, -1, 119));
        in2 in2Var = new in2(context, w73Var, (byte) 1);
        in2Var.setViewType(2);
        in2Var.setAlpha(0.0f);
        in2Var.setVisibility(8);
        frameLayout.addView(in2Var, j0f.e(-1, -1, 119));
        gab gabVar = new gab(context, in2Var, 11, w73Var);
        this.s = gabVar;
        gabVar.d.setTextSize(1, 16.0f);
        jwb.X(gabVar.d, lvb.y6, w73Var);
        gabVar.d.setTypeface(null);
        gabVar.d.setText(ag6.M0(2131745432, null));
        this.w = new x16(this, false, new wl3(this, (byte) 10));
        frameLayout.addView(gabVar, j0f.e(-1, -1, 119));
        td9Var.setEmptyView(gabVar);
        s7 a = w.a(0, 2131232510);
        a.N();
        a.I = new an0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(ag6.M0(2131745433, null));
        td9Var.setOnItemClickListener(new hd9(this) {
            public final cx4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                yjc yjcVar;
                byte b = r2;
                Bitmap bitmap = null;
                cx4 cx4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = cx4Var.k0;
                        ArrayList arrayList3 = cx4Var.c0;
                        if (i2 >= 2 && cx4Var.a0 != null && (view instanceof yw4)) {
                            yw4 yw4Var = (yw4) view;
                            int i3 = i2 - 2;
                            if (cx4Var.d0) {
                                if (i3 == 0) {
                                    cx4Var.f(cx4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (cx4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    lfb lfbVar = (lfb) arrayList3.get(i3);
                                    yjc yjcVar2 = cx4Var.a0;
                                    if (lfbVar.K) {
                                        bitmap = cx4.e(yw4Var);
                                    }
                                    yjcVar2.a(lfbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < cx4Var.g0.size()) {
                                ws6 ws6Var = (ws6) cx4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !cx4Var.R) {
                                    yjc yjcVar3 = cx4Var.a0;
                                    if (ws6Var.b && !ws6Var.d()) {
                                        bitmap = cx4.e(yw4Var);
                                    }
                                    yjcVar3.a(ws6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(ws6Var)) {
                                    arrayList2.remove(ws6Var);
                                } else if (arrayList2.size() + 1 > cx4Var.S) {
                                    int i4 = -cx4Var.O;
                                    cx4Var.O = i4;
                                    pl.C3(i4, yw4Var, null);
                                    wx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(ws6Var);
                                }
                                pl.X3(cx4Var.d);
                                cx4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        uw4 uw4Var2 = cx4Var.r;
                        s7 s7Var = cx4Var.H;
                        if (s7Var != null) {
                            pl.v1(s7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < uw4Var2.c.size() && (yjcVar = cx4Var.a0) != null) {
                            yjcVar.a(uw4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = kh7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                lfb lfbVar = (lfb) obj;
                if (!lfbVar.g && !lfbVar.w) {
                    this.c0.add(lfbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            jwb.h(lvb.h5, w73Var, linearLayout);
            linearLayout.setPadding(pl.M(10.0f), pl.M(10.0f), pl.M(10.0f), pl.M(pl.n > 0 ? 0.0f : f3) + pl.n);
            addView(linearLayout, j0f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(pl.M(32.0f));
            linearLayout.setVisibility(8);
            b61 b61Var = new b61(w73Var, context, true);
            b61Var.setRoundRadius(24);
            this.K = b61Var;
            b61Var.i(ag6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(b61Var, j0f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                b61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final cx4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        cx4 cx4Var = this.b;
                        switch (b) {
                            case 0:
                                if (cx4Var.J.getAlpha() >= 0.25f) {
                                    cx4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                cx4Var.g(false);
                                return;
                            case 2:
                                cx4Var.G.U(null, null);
                                return;
                            default:
                                if (cx4Var.J.getAlpha() >= 0.25f) {
                                    cx4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            b61 b61Var2 = new b61(w73Var, context, z3);
            b61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            no2 no2Var = new no2(2131231948, 0);
            no2Var.r = -pl.M(1.33f);
            no2Var.s = pl.M(0.66f);
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ag6.M0(2131744377, null));
            b61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(b61Var2, j0f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            b61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final cx4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cx4 cx4Var = this.b;
                    switch (b) {
                        case 0:
                            if (cx4Var.J.getAlpha() >= 0.25f) {
                                cx4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            cx4Var.g(false);
                            return;
                        case 2:
                            cx4Var.G.U(null, null);
                            return;
                        default:
                            if (cx4Var.J.getAlpha() >= 0.25f) {
                                cx4Var.g(false);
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
            int M = pl.M(56.0f);
            int i3 = lvb.Fi;
            ShapeDrawable K = lvb.K(M, lvb.v0(i3, w73Var));
            fwb M2 = jwb.M(i3);
            imageView.setBackground(K);
            jwb.j(imageView, K, M2, null, w73Var);
            x6f.b(imageView, 0.1f, 1.5f);
            addView(imageView, j0f.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final cx4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cx4 cx4Var = this.b;
                    switch (b) {
                        case 0:
                            if (cx4Var.J.getAlpha() >= 0.25f) {
                                cx4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            cx4Var.g(false);
                            return;
                        case 2:
                            cx4Var.G.U(null, null);
                            return;
                        default:
                            if (cx4Var.J.getAlpha() >= 0.25f) {
                                cx4Var.g(false);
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
        rp rpVar = this.h0;
        if (rx4.n != null) {
            nx4Var = rx4.n.d;
        } else {
            nx4Var = null;
        }
        rpVar.q(nx4Var, new ol4((byte) 20));
        if (ms6Var2 != null && ms6Var2 != m0) {
            ms6Var2 = this.h0.f(ms6Var2);
        }
        i();
        if (ms6Var2 != null && (ms6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = ms6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                ms6Var2 = (ms6) this.j0.get(0);
                this.f0 = ms6Var2;
            } else {
                ms6Var2 = (ms6) this.h0.f;
                this.f0 = ms6Var2;
            }
        }
        this.g0 = b(ms6Var2);
        j();
        ms6 ms6Var3 = this.f0;
        if (ms6Var3 == ((ms6) this.h0.f)) {
            this.E.setText(ag6.M0(2131752195, null));
            return;
        }
        ms6 ms6Var4 = m0;
        TextView textView2 = this.E;
        if (ms6Var3 == ms6Var4) {
            textView2.setText(ag6.M0(2131744274, null));
        } else {
            textView2.setText(ms6Var3.c);
        }
    }

    public static void d(cx4 cx4Var, nx4 nx4Var) {
        rp rpVar = cx4Var.h0;
        ArrayList arrayList = cx4Var.k0;
        if (rpVar.q(nx4Var, new ol4((byte) 18))) {
            cx4Var.i();
            ms6 ms6Var = cx4Var.f0;
            if (ms6Var == null) {
                ArrayList arrayList2 = cx4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    ms6Var = (ms6) cx4Var.j0.get(0);
                    cx4Var.f0 = ms6Var;
                } else {
                    ms6Var = (ms6) rpVar.f;
                    cx4Var.f0 = ms6Var;
                }
            } else if (ms6Var != m0) {
                ms6Var = rpVar.f(ms6Var);
                if (ms6Var == null) {
                    ms6Var = (ms6) rpVar.f;
                }
                cx4Var.f0 = ms6Var;
            }
            cx4Var.g0 = cx4Var.b(ms6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof ws6) && ((ap3) rpVar.a).I((ws6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            cx4Var.j();
            ww4 ww4Var = cx4Var.f;
            if (ww4Var != null) {
                ww4Var.f();
            }
        }
    }

    public static Bitmap e(yw4 yw4Var) {
        Bitmap bitmap;
        if (yw4Var != null && (bitmap = yw4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(ms6 ms6Var) {
        if (ms6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = ms6Var.e;
        kw4 kw4Var = ms6Var.f;
        boolean z = this.M;
        int i = 0;
        if (kw4Var != null) {
            if (!z) {
                return abstractList;
            }
            nw4[] nw4VarArr = kw4Var.e;
            nw4[] nw4VarArr2 = new nw4[nw4VarArr.length];
            int length = nw4VarArr.length;
            int i2 = 0;
            while (i < length) {
                nw4 nw4Var = nw4VarArr[i];
                if (!nw4Var.c) {
                    nw4VarArr2[i2] = nw4Var;
                    i2++;
                }
                i++;
            }
            ap3 ap3Var = (ap3) this.h0.a;
            if (i2 != nw4VarArr.length) {
                nw4VarArr = (nw4[]) Arrays.copyOf(nw4VarArr2, i2);
            }
            return new ex4(nw4VarArr, ap3Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            ws6 ws6Var = (ws6) abstractList.get(i);
            if (!z || !ws6Var.b) {
                arrayList.add(ws6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.D5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = kh7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    lfb lfbVar = (lfb) obj;
                    if (!lfbVar.g && !lfbVar.w) {
                        arrayList.add(lfbVar);
                    }
                }
            }
            i();
            j();
            ww4 ww4Var = this.f;
            if (ww4Var != null) {
                ww4Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= a10.d(32.0f, a.getCurrentActionBarHeight() + pl.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float d = this.T.d(z);
        float T1 = pl.T1(h, 0.0f, d);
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
        RectF rectF = pl.P;
        rectF.set(0.0f, T1, getWidth(), pl.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, pl.M(14.0f), pl.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, T1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(ms6 ms6Var, boolean z) {
        this.f0 = ms6Var;
        this.g0 = b(ms6Var);
        this.k0.clear();
        j();
        ms6 ms6Var2 = this.f0;
        ms6 ms6Var3 = (ms6) this.h0.f;
        TextView textView = this.E;
        if (ms6Var2 == ms6Var3) {
            textView.setText(ag6.M0(2131752195, null));
        } else if (ms6Var2 == m0) {
            textView.setText(ag6.M0(2131744274, null));
        } else {
            textView.setText(ms6Var2.c);
        }
        this.f.f();
        yr0 yr0Var = this.e;
        if (z) {
            i96 i96Var = new i96(getContext(), 2);
            i96Var.a = 1;
            i96Var.p = pl.M(16.0f) + (-a.getCurrentActionBarHeight());
            yr0Var.v0(i96Var);
            return;
        }
        yr0Var.g1(1, pl.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        yw4 yw4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((ws6) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    su suVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ws6 ws6Var = (ws6) obj;
                        if (ws6Var.b && !ws6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < suVar.getChildCount()) {
                                    View childAt = suVar.getChildAt(i2);
                                    if (childAt instanceof yw4) {
                                        yw4Var = (yw4) childAt;
                                        if (yw4Var.T == ws6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    yw4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(yw4Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        pl.X3(suVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (pl.q.y * 0.35f);
    }

    public ms6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752078;
        }
        return ag6.M0(i, null);
    }

    public final int h() {
        int padding;
        su suVar = this.d;
        if (suVar != null && suVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < suVar.getChildCount(); i2++) {
                View childAt = suVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (suVar == null) {
            return padding;
        }
        return pl.W1(suVar.getAlpha(), 0, padding);
    }

    public final void i() {
        tc tcVar;
        x62 x62Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = x62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new pw4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        ms6 ms6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), ms6Var);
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
            ms6 ms6Var2 = (ms6) this.j0.get(i);
            w73 w73Var = this.b;
            if (ms6Var2 == ms6Var) {
                tcVar = new tc(getContext(), ms6Var2.d, ag6.N0("StoryDraftsAlbum"), arrayList3.size(), w73Var);
            } else {
                List b = b(ms6Var2);
                if (!b.isEmpty()) {
                    tcVar = new tc(getContext(), ms6Var2.d, ms6Var2.c, b.size(), w73Var);
                }
            }
            x62Var.getPopupLayout().addView(tcVar);
            tcVar.setOnClickListener(new ig3(this, ms6Var2, (byte) 19));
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
                M = -pl.n;
            } else {
                M = pl.M(8.0f);
            }
            xq8.t(scaleY.translationY(M), j63.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            b61 b61Var = this.K;
            if (b61Var != null) {
                b61Var.i(ag6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int M2 = pl.M(10.0f);
            int M3 = pl.M(10.0f);
            int M4 = pl.M(10.0f);
            if (pl.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(M2, M3, M4, pl.M(f6) + pl.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = pl.M(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(j63.h).setDuration(320L).setListener(new ki4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        rx4 a = rx4.a();
        ArrayList arrayList = a.c;
        ox4 ox4Var = this.i0;
        if (!arrayList.contains(ox4Var)) {
            arrayList.add(ox4Var);
        }
        nx4 nx4Var = a.d;
        if (nx4Var != null) {
            d(this, nx4Var);
        }
        rt7.f(this.a).b(this, rt7.D5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rx4.a().c(this.i0);
        rt7.f(this.a).n(this, rt7.D5);
        yw4.f0.clear();
        yw4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = yw4.d0;
            if (i < arrayList.size()) {
                ((wq3) arrayList.get(i)).cleanupQueue();
                ((wq3) arrayList.get(i)).recycle();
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
        int currentActionBarHeight = a.getCurrentActionBarHeight() + pl.m;
        su suVar = this.d;
        suVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int M2 = pl.M(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + pl.m;
        int M3 = pl.M(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            M = 0;
        } else {
            if (pl.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            M = pl.M(i3 + 114);
        }
        suVar.setPadding(M2, currentActionBarHeight2, M3, M + pl.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-pl.n);
        }
        if (linearLayout != null) {
            int M4 = pl.M(10.0f);
            int M5 = pl.M(10.0f);
            int M6 = pl.M(10.0f);
            if (pl.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(M4, M5, M6, pl.M(f2) + pl.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + pl.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = pl.n;
        int i4 = pl.m;
        int M7 = pl.M(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i4, M7, 0);
        if (!pl.Q1()) {
            Point point = pl.q;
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
            pl.X3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(yjc yjcVar) {
        this.a0 = yjcVar;
    }

    public void setOnSelectMultipleListener(akc akcVar) {
        this.b0 = akcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
