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
public abstract class tw4 extends FrameLayout implements as7 {
    public static final cs6 m0 = new cs6();
    public final TextView E;
    public final Drawable F;
    public final y62 G;
    public final r7 H;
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
    public jic a0;
    public final x73 b;
    public lic b0;
    public final Paint c;
    public final ArrayList c0;
    public final su d;
    public boolean d0;
    public final yr0 e;
    public boolean e0;
    public final nw4 f;
    public cs6 f0;
    public List g0;
    public final FrameLayout h;
    public final rp h0;
    public final gx4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final mc9 n;
    public final lw4 r;
    public final t8b s;
    public final o16 w;
    public boolean x;
    public final a y;

    public tw4(int i, Context context, x73 x73Var, cs6 cs6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        fx4 fx4Var;
        cs6 cs6Var2 = cs6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new um(this, 0L, 350L, k63.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new rp((byte) 4);
        this.i0 = new gx4(new WeakReference(this), new el4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = x73Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(pl.M(2.33f), 0.0f, pl.M(-0.4f), 134217728);
        su suVar = new su(this, context, x73Var, (byte) 22);
        this.d = suVar;
        suVar.setItemSelectorColorProvider(new el4((byte) 21));
        nw4 nw4Var = new nw4(this);
        this.f = nw4Var;
        suVar.setAdapter(nw4Var);
        yr0 yr0Var = new yr0(this, (byte) 3);
        this.e = yr0Var;
        suVar.setLayoutManager(yr0Var);
        suVar.setFastScrollEnabled(1);
        suVar.setFastScrollVisible(true);
        suVar.getFastScroll().setAlpha(0.0f);
        yr0Var.O = new bs1(this, (byte) 6);
        suVar.i(new cs1((byte) 6));
        suVar.setClipToPadding(false);
        addView(suVar, sye.e(-1, -1, 119));
        suVar.setOnItemClickListener(new ac9(this) {
            public final tw4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                jic jicVar;
                byte b = r2;
                Bitmap bitmap = null;
                tw4 tw4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = tw4Var.k0;
                        ArrayList arrayList3 = tw4Var.c0;
                        if (i2 >= 2 && tw4Var.a0 != null && (view instanceof pw4)) {
                            pw4 pw4Var = (pw4) view;
                            int i3 = i2 - 2;
                            if (tw4Var.d0) {
                                if (i3 == 0) {
                                    tw4Var.f(tw4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (tw4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    wdb wdbVar = (wdb) arrayList3.get(i3);
                                    jic jicVar2 = tw4Var.a0;
                                    if (wdbVar.K) {
                                        bitmap = tw4.e(pw4Var);
                                    }
                                    jicVar2.a(wdbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < tw4Var.g0.size()) {
                                ms6 ms6Var = (ms6) tw4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !tw4Var.R) {
                                    jic jicVar3 = tw4Var.a0;
                                    if (ms6Var.b && !ms6Var.d()) {
                                        bitmap = tw4.e(pw4Var);
                                    }
                                    jicVar3.a(ms6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(ms6Var)) {
                                    arrayList2.remove(ms6Var);
                                } else if (arrayList2.size() + 1 > tw4Var.S) {
                                    int i4 = -tw4Var.O;
                                    tw4Var.O = i4;
                                    pl.C3(i4, pw4Var, null);
                                    wx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(ms6Var);
                                }
                                pl.X3(tw4Var.d);
                                tw4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        lw4 lw4Var = tw4Var.r;
                        r7 r7Var = tw4Var.H;
                        if (r7Var != null) {
                            pl.v1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < lw4Var.c.size() && (jicVar = tw4Var.a0) != null) {
                            jicVar.a(lw4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        suVar.setOnItemLongClickListener(new jw3(this, (byte) 25));
        suVar.setOnScrollListener(new kw4(this, (byte) 0));
        a aVar = new a(context, x73Var);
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
        aVar.setActionBarMenuOnItemClick(new fp2(this, (byte) 18));
        r6 w = aVar.w();
        y62 y62Var = new y62(this, context, w, x73Var, (byte) 1);
        this.G = y62Var;
        y62Var.setSubMenuOpenSide(1);
        if (pl.Q1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(y62Var, 0, sye.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        y62Var.setOnClickListener(new View.OnClickListener(this) {
            public final tw4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                tw4 tw4Var = this.b;
                switch (b) {
                    case 0:
                        if (tw4Var.J.getAlpha() >= 0.25f) {
                            tw4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        tw4Var.g(false);
                        return;
                    case 2:
                        tw4Var.G.U(null, null);
                        return;
                    default:
                        if (tw4Var.J.getAlpha() >= 0.25f) {
                            tw4Var.g(false);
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
        y62Var.addView(textView, sye.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, sye.e(-1, -1, 119));
        mc9 mc9Var = new mc9(context, x73Var);
        this.n = mc9Var;
        mc9Var.setLayoutManager(new n95(3));
        lw4 lw4Var = new lw4(this);
        this.r = lw4Var;
        mc9Var.setAdapter(lw4Var);
        mc9Var.setOnScrollListener(new kw4(this, (byte) 1));
        mc9Var.setClipToPadding(true);
        float f3 = 10.0f;
        mc9Var.i(new cs1((byte) 5));
        frameLayout.addView(mc9Var, sye.e(-1, -1, 119));
        jn2 jn2Var = new jn2(context, x73Var, (byte) 1);
        jn2Var.setViewType(2);
        jn2Var.setAlpha(0.0f);
        jn2Var.setVisibility(8);
        frameLayout.addView(jn2Var, sye.e(-1, -1, 119));
        t8b t8bVar = new t8b(context, jn2Var, 11, x73Var);
        this.s = t8bVar;
        t8bVar.d.setTextSize(1, 16.0f);
        uub.X(t8bVar.d, wtb.y6, x73Var);
        t8bVar.d.setTypeface(null);
        t8bVar.d.setText(qf6.M0(2131745472, null));
        this.w = new o16(this, false, new xl3(this, (byte) 10));
        frameLayout.addView(t8bVar, sye.e(-1, -1, 119));
        mc9Var.setEmptyView(t8bVar);
        r7 a = w.a(0, 2131232506);
        a.N();
        a.I = new an0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(qf6.M0(2131745473, null));
        mc9Var.setOnItemClickListener(new ac9(this) {
            public final tw4 b;

            {
                this.b = this;
            }

            @Override
            public final void c(int i2, View view) {
                jic jicVar;
                byte b = r2;
                Bitmap bitmap = null;
                tw4 tw4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = tw4Var.k0;
                        ArrayList arrayList3 = tw4Var.c0;
                        if (i2 >= 2 && tw4Var.a0 != null && (view instanceof pw4)) {
                            pw4 pw4Var = (pw4) view;
                            int i3 = i2 - 2;
                            if (tw4Var.d0) {
                                if (i3 == 0) {
                                    tw4Var.f(tw4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (tw4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    wdb wdbVar = (wdb) arrayList3.get(i3);
                                    jic jicVar2 = tw4Var.a0;
                                    if (wdbVar.K) {
                                        bitmap = tw4.e(pw4Var);
                                    }
                                    jicVar2.a(wdbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < tw4Var.g0.size()) {
                                ms6 ms6Var = (ms6) tw4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !tw4Var.R) {
                                    jic jicVar3 = tw4Var.a0;
                                    if (ms6Var.b && !ms6Var.d()) {
                                        bitmap = tw4.e(pw4Var);
                                    }
                                    jicVar3.a(ms6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(ms6Var)) {
                                    arrayList2.remove(ms6Var);
                                } else if (arrayList2.size() + 1 > tw4Var.S) {
                                    int i4 = -tw4Var.O;
                                    tw4Var.O = i4;
                                    pl.C3(i4, pw4Var, null);
                                    wx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(ms6Var);
                                }
                                pl.X3(tw4Var.d);
                                tw4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        lw4 lw4Var2 = tw4Var.r;
                        r7 r7Var = tw4Var.H;
                        if (r7Var != null) {
                            pl.v1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < lw4Var2.c.size() && (jicVar = tw4Var.a0) != null) {
                            jicVar.a(lw4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = ah7.s1(i).O1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                wdb wdbVar = (wdb) obj;
                if (!wdbVar.g && !wdbVar.w) {
                    this.c0.add(wdbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            uub.h(wtb.h5, x73Var, linearLayout);
            linearLayout.setPadding(pl.M(10.0f), pl.M(10.0f), pl.M(10.0f), pl.M(pl.n > 0 ? 0.0f : f3) + pl.n);
            addView(linearLayout, sye.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(pl.M(32.0f));
            linearLayout.setVisibility(8);
            b61 b61Var = new b61(x73Var, context, true);
            b61Var.setRoundRadius(24);
            this.K = b61Var;
            b61Var.i(qf6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(b61Var, sye.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                b61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final tw4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        tw4 tw4Var = this.b;
                        switch (b) {
                            case 0:
                                if (tw4Var.J.getAlpha() >= 0.25f) {
                                    tw4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                tw4Var.g(false);
                                return;
                            case 2:
                                tw4Var.G.U(null, null);
                                return;
                            default:
                                if (tw4Var.J.getAlpha() >= 0.25f) {
                                    tw4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            b61 b61Var2 = new b61(x73Var, context, z3);
            b61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            no2 no2Var = new no2(2131231948, 0);
            no2Var.r = -pl.M(1.33f);
            no2Var.s = pl.M(0.66f);
            spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qf6.M0(2131744419, null));
            b61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(b61Var2, sye.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            b61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final tw4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    tw4 tw4Var = this.b;
                    switch (b) {
                        case 0:
                            if (tw4Var.J.getAlpha() >= 0.25f) {
                                tw4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            tw4Var.g(false);
                            return;
                        case 2:
                            tw4Var.G.U(null, null);
                            return;
                        default:
                            if (tw4Var.J.getAlpha() >= 0.25f) {
                                tw4Var.g(false);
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
            int i3 = wtb.Fi;
            ShapeDrawable K = wtb.K(M, wtb.v0(i3, x73Var));
            qub M2 = uub.M(i3);
            imageView.setBackground(K);
            uub.j(imageView, K, M2, null, x73Var);
            d5f.b(imageView, 0.1f, 1.5f);
            addView(imageView, sye.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final tw4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    tw4 tw4Var = this.b;
                    switch (b) {
                        case 0:
                            if (tw4Var.J.getAlpha() >= 0.25f) {
                                tw4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            tw4Var.g(false);
                            return;
                        case 2:
                            tw4Var.G.U(null, null);
                            return;
                        default:
                            if (tw4Var.J.getAlpha() >= 0.25f) {
                                tw4Var.g(false);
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
        if (jx4.n != null) {
            fx4Var = jx4.n.d;
        } else {
            fx4Var = null;
        }
        rpVar.q(fx4Var, new el4((byte) 20));
        if (cs6Var2 != null && cs6Var2 != m0) {
            cs6Var2 = this.h0.f(cs6Var2);
        }
        i();
        if (cs6Var2 != null && (cs6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = cs6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                cs6Var2 = (cs6) this.j0.get(0);
                this.f0 = cs6Var2;
            } else {
                cs6Var2 = (cs6) this.h0.f;
                this.f0 = cs6Var2;
            }
        }
        this.g0 = b(cs6Var2);
        j();
        cs6 cs6Var3 = this.f0;
        if (cs6Var3 == ((cs6) this.h0.f)) {
            this.E.setText(qf6.M0(2131752195, null));
            return;
        }
        cs6 cs6Var4 = m0;
        TextView textView2 = this.E;
        if (cs6Var3 == cs6Var4) {
            textView2.setText(qf6.M0(2131744316, null));
        } else {
            textView2.setText(cs6Var3.c);
        }
    }

    public static void d(tw4 tw4Var, fx4 fx4Var) {
        rp rpVar = tw4Var.h0;
        ArrayList arrayList = tw4Var.k0;
        if (rpVar.q(fx4Var, new el4((byte) 18))) {
            tw4Var.i();
            cs6 cs6Var = tw4Var.f0;
            if (cs6Var == null) {
                ArrayList arrayList2 = tw4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    cs6Var = (cs6) tw4Var.j0.get(0);
                    tw4Var.f0 = cs6Var;
                } else {
                    cs6Var = (cs6) rpVar.f;
                    tw4Var.f0 = cs6Var;
                }
            } else if (cs6Var != m0) {
                cs6Var = rpVar.f(cs6Var);
                if (cs6Var == null) {
                    cs6Var = (cs6) rpVar.f;
                }
                tw4Var.f0 = cs6Var;
            }
            tw4Var.g0 = tw4Var.b(cs6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof ms6) && ((yw4) rpVar.a).b((ms6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            tw4Var.j();
            nw4 nw4Var = tw4Var.f;
            if (nw4Var != null) {
                nw4Var.f();
            }
        }
    }

    public static Bitmap e(pw4 pw4Var) {
        Bitmap bitmap;
        if (pw4Var != null && (bitmap = pw4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(cs6 cs6Var) {
        if (cs6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = cs6Var.e;
        cw4 cw4Var = cs6Var.f;
        boolean z = this.M;
        int i = 0;
        if (cw4Var != null) {
            if (!z) {
                return abstractList;
            }
            fw4[] fw4VarArr = cw4Var.e;
            fw4[] fw4VarArr2 = new fw4[fw4VarArr.length];
            int length = fw4VarArr.length;
            int i2 = 0;
            while (i < length) {
                fw4 fw4Var = fw4VarArr[i];
                if (!fw4Var.c) {
                    fw4VarArr2[i2] = fw4Var;
                    i2++;
                }
                i++;
            }
            yw4 yw4Var = (yw4) this.h0.a;
            if (i2 != fw4VarArr.length) {
                fw4VarArr = (fw4[]) Arrays.copyOf(fw4VarArr2, i2);
            }
            return new vw4(fw4VarArr, yw4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            ms6 ms6Var = (ms6) abstractList.get(i);
            if (!z || !ms6Var.b) {
                arrayList.add(ms6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.B5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = ah7.s1(this.a).O1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    wdb wdbVar = (wdb) obj;
                    if (!wdbVar.g && !wdbVar.w) {
                        arrayList.add(wdbVar);
                    }
                }
            }
            i();
            j();
            nw4 nw4Var = this.f;
            if (nw4Var != null) {
                nw4Var.f();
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

    public final void f(cs6 cs6Var, boolean z) {
        this.f0 = cs6Var;
        this.g0 = b(cs6Var);
        this.k0.clear();
        j();
        cs6 cs6Var2 = this.f0;
        cs6 cs6Var3 = (cs6) this.h0.f;
        TextView textView = this.E;
        if (cs6Var2 == cs6Var3) {
            textView.setText(qf6.M0(2131752195, null));
        } else if (cs6Var2 == m0) {
            textView.setText(qf6.M0(2131744316, null));
        } else {
            textView.setText(cs6Var2.c);
        }
        this.f.f();
        yr0 yr0Var = this.e;
        if (z) {
            y86 y86Var = new y86(getContext(), 2);
            y86Var.a = 1;
            y86Var.p = pl.M(16.0f) + (-a.getCurrentActionBarHeight());
            yr0Var.v0(y86Var);
            return;
        }
        yr0Var.g1(1, pl.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        pw4 pw4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((ms6) arrayList.get(0), null);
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
                        ms6 ms6Var = (ms6) obj;
                        if (ms6Var.b && !ms6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < suVar.getChildCount()) {
                                    View childAt = suVar.getChildAt(i2);
                                    if (childAt instanceof pw4) {
                                        pw4Var = (pw4) childAt;
                                        if (pw4Var.T == ms6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    pw4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(pw4Var);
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

    public cs6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752078;
        }
        return qf6.M0(i, null);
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
        y62 y62Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = y62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new hw4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        cs6 cs6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), cs6Var);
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
            cs6 cs6Var2 = (cs6) this.j0.get(i);
            x73 x73Var = this.b;
            if (cs6Var2 == cs6Var) {
                tcVar = new tc(getContext(), cs6Var2.d, qf6.N0("StoryDraftsAlbum"), arrayList3.size(), x73Var);
            } else {
                List b = b(cs6Var2);
                if (!b.isEmpty()) {
                    tcVar = new tc(getContext(), cs6Var2.d, cs6Var2.c, b.size(), x73Var);
                }
            }
            y62Var.getPopupLayout().addView(tcVar);
            tcVar.setOnClickListener(new jg3(this, cs6Var2, (byte) 18));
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
            op8.t(scaleY.translationY(M), k63.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            b61 b61Var = this.K;
            if (b61Var != null) {
                b61Var.i(qf6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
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
                alpha2.translationY(f3).setInterpolator(k63.h).setDuration(320L).setListener(new ai4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        jx4 a = jx4.a();
        ArrayList arrayList = a.c;
        gx4 gx4Var = this.i0;
        if (!arrayList.contains(gx4Var)) {
            arrayList.add(gx4Var);
        }
        fx4 fx4Var = a.d;
        if (fx4Var != null) {
            d(this, fx4Var);
        }
        es7.f(this.a).b(this, es7.B5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        jx4.a().c(this.i0);
        es7.f(this.a).n(this, es7.B5);
        pw4.f0.clear();
        pw4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = pw4.d0;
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

    public void setOnSelectListener(jic jicVar) {
        this.a0 = jicVar;
    }

    public void setOnSelectMultipleListener(lic licVar) {
        this.b0 = licVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
