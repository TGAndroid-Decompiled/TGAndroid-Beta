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
public abstract class cv4 extends FrameLayout implements kp7 {
    public static final bq6 m0 = new bq6();
    public final TextView E;
    public final Drawable F;
    public final o62 G;
    public final r7 H;
    public final ImageView I;
    public final LinearLayout J;
    public final c61 K;
    public boolean L;
    public final boolean M;
    public final boolean N;
    public int O;
    public final float P;
    public final boolean Q;
    public boolean R;
    public int S;
    public final mn T;
    public boolean U;
    public boolean V;
    public Runnable W;
    public final int a;
    public kfc a0;
    public final f73 b;
    public mfc b0;
    public final Paint c;
    public final ArrayList c0;
    public final fv d;
    public boolean d0;
    public final as0 e;
    public boolean e0;
    public final wu4 f;
    public bq6 f0;
    public List g0;
    public final FrameLayout h;
    public final eq h0;
    public final ov4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final u99 n;
    public final uu4 r;
    public final v5b s;
    public final nz5 w;
    public boolean x;
    public final a y;

    public cv4(int i, Context context, f73 f73Var, bq6 bq6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        nv4 nv4Var;
        bq6 bq6Var2 = bq6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new mn(this, 0L, 350L, r53.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new eq((byte) 4);
        this.i0 = new ov4(new WeakReference(this), new qj4((byte) 19));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = f73Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(hm.L(2.33f), 0.0f, hm.L(-0.4f), 134217728);
        fv fvVar = new fv(this, context, f73Var, (byte) 22);
        this.d = fvVar;
        fvVar.setItemSelectorColorProvider(new qj4((byte) 21));
        wu4 wu4Var = new wu4(this);
        this.f = wu4Var;
        fvVar.setAdapter(wu4Var);
        as0 as0Var = new as0(this, (byte) 3);
        this.e = as0Var;
        fvVar.setLayoutManager(as0Var);
        fvVar.setFastScrollEnabled(1);
        fvVar.setFastScrollVisible(true);
        fvVar.getFastScroll().setAlpha(0.0f);
        as0Var.O = new as1(this, (byte) 6);
        fvVar.i(new bs1((byte) 6));
        fvVar.setClipToPadding(false);
        addView(fvVar, dve.e(-1, -1, 119));
        fvVar.setOnItemClickListener(new i99(this) {
            public final cv4 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                kfc kfcVar;
                byte b = r2;
                Bitmap bitmap = null;
                cv4 cv4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = cv4Var.k0;
                        ArrayList arrayList3 = cv4Var.c0;
                        if (i2 >= 2 && cv4Var.a0 != null && (view instanceof yu4)) {
                            yu4 yu4Var = (yu4) view;
                            int i3 = i2 - 2;
                            if (cv4Var.d0) {
                                if (i3 == 0) {
                                    cv4Var.f(cv4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (cv4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    zab zabVar = (zab) arrayList3.get(i3);
                                    kfc kfcVar2 = cv4Var.a0;
                                    if (zabVar.K) {
                                        bitmap = cv4.e(yu4Var);
                                    }
                                    kfcVar2.a(zabVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < cv4Var.g0.size()) {
                                lq6 lq6Var = (lq6) cv4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !cv4Var.R) {
                                    kfc kfcVar3 = cv4Var.a0;
                                    if (lq6Var.b && !lq6Var.d()) {
                                        bitmap = cv4.e(yu4Var);
                                    }
                                    kfcVar3.a(lq6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(lq6Var)) {
                                    arrayList2.remove(lq6Var);
                                } else if (arrayList2.size() + 1 > cv4Var.S) {
                                    int i4 = -cv4Var.O;
                                    cv4Var.O = i4;
                                    hm.A3(i4, yu4Var, null);
                                    xx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(lq6Var);
                                }
                                hm.V3(cv4Var.d);
                                cv4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        uu4 uu4Var = cv4Var.r;
                        r7 r7Var = cv4Var.H;
                        if (r7Var != null) {
                            hm.t1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < uu4Var.c.size() && (kfcVar = cv4Var.a0) != null) {
                            kfcVar.a(uu4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        fvVar.setOnItemLongClickListener(new ks3(this, (byte) 28));
        fvVar.setOnScrollListener(new tu4(this, (byte) 0));
        a aVar = new a(context, f73Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231244);
        aVar.H(436207615, false);
        aVar.I(-1, false);
        aVar.I(-1, true);
        addView(aVar, dve.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new qh2(this, (byte) 19));
        r6 u = aVar.u();
        o62 o62Var = new o62(this, context, u, f73Var, (byte) 2);
        this.G = o62Var;
        o62Var.setSubMenuOpenSide(1);
        if (hm.O1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(o62Var, 0, dve.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        o62Var.setOnClickListener(new View.OnClickListener(this) {
            public final cv4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                cv4 cv4Var = this.b;
                switch (b) {
                    case 0:
                        if (cv4Var.J.getAlpha() >= 0.25f) {
                            cv4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        cv4Var.g(false);
                        return;
                    case 2:
                        cv4Var.G.U(null, null);
                        return;
                    default:
                        if (cv4Var.J.getAlpha() >= 0.25f) {
                            cv4Var.g(false);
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
        textView.setTypeface(hm.o());
        Drawable mutate = context.getResources().getDrawable(2131231257).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(hm.L(4.0f));
        textView.setPadding(0, hm.m, hm.L(10.0f), 0);
        o62Var.addView(textView, dve.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, dve.e(-1, -1, 119));
        u99 u99Var = new u99(context, f73Var);
        this.n = u99Var;
        u99Var.setLayoutManager(new m75(3));
        uu4 uu4Var = new uu4(this);
        this.r = uu4Var;
        u99Var.setAdapter(uu4Var);
        u99Var.setOnScrollListener(new tu4(this, (byte) 1));
        u99Var.setClipToPadding(true);
        float f3 = 10.0f;
        u99Var.i(new bs1((byte) 5));
        frameLayout.addView(u99Var, dve.e(-1, -1, 119));
        ym2 ym2Var = new ym2(context, f73Var, (byte) 1);
        ym2Var.setViewType(2);
        ym2Var.setAlpha(0.0f);
        ym2Var.setVisibility(8);
        frameLayout.addView(ym2Var, dve.e(-1, -1, 119));
        v5b v5bVar = new v5b(context, ym2Var, 11, f73Var);
        this.s = v5bVar;
        v5bVar.d.setTextSize(1, 16.0f);
        asb.X(v5bVar.d, brb.y6, f73Var);
        v5bVar.d.setTypeface(null);
        v5bVar.d.setText(nd6.M0(2131745456, null));
        this.w = new nz5(this, false, new gl3(this, (byte) 10));
        frameLayout.addView(v5bVar, dve.e(-1, -1, 119));
        u99Var.setEmptyView(v5bVar);
        r7 a = u.a(0, 2131232503);
        a.N();
        a.I = new cn0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(nd6.M0(2131745457, null));
        u99Var.setOnItemClickListener(new i99(this) {
            public final cv4 b;

            {
                this.b = this;
            }

            @Override
            public final void d(int i2, View view) {
                kfc kfcVar;
                byte b = r2;
                Bitmap bitmap = null;
                cv4 cv4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = cv4Var.k0;
                        ArrayList arrayList3 = cv4Var.c0;
                        if (i2 >= 2 && cv4Var.a0 != null && (view instanceof yu4)) {
                            yu4 yu4Var = (yu4) view;
                            int i3 = i2 - 2;
                            if (cv4Var.d0) {
                                if (i3 == 0) {
                                    cv4Var.f(cv4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (cv4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    zab zabVar = (zab) arrayList3.get(i3);
                                    kfc kfcVar2 = cv4Var.a0;
                                    if (zabVar.K) {
                                        bitmap = cv4.e(yu4Var);
                                    }
                                    kfcVar2.a(zabVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < cv4Var.g0.size()) {
                                lq6 lq6Var = (lq6) cv4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !cv4Var.R) {
                                    kfc kfcVar3 = cv4Var.a0;
                                    if (lq6Var.b && !lq6Var.d()) {
                                        bitmap = cv4.e(yu4Var);
                                    }
                                    kfcVar3.a(lq6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(lq6Var)) {
                                    arrayList2.remove(lq6Var);
                                } else if (arrayList2.size() + 1 > cv4Var.S) {
                                    int i4 = -cv4Var.O;
                                    cv4Var.O = i4;
                                    hm.A3(i4, yu4Var, null);
                                    xx0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(lq6Var);
                                }
                                hm.V3(cv4Var.d);
                                cv4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        uu4 uu4Var2 = cv4Var.r;
                        r7 r7Var = cv4Var.H;
                        if (r7Var != null) {
                            hm.t1(r7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < uu4Var2.c.size() && (kfcVar = cv4Var.a0) != null) {
                            kfcVar.a(uu4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = ye7.t1(i).P1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                zab zabVar = (zab) obj;
                if (!zabVar.g && !zabVar.w) {
                    this.c0.add(zabVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            asb.h(brb.h5, f73Var, linearLayout);
            linearLayout.setPadding(hm.L(10.0f), hm.L(10.0f), hm.L(10.0f), hm.L(hm.n > 0 ? 0.0f : f3) + hm.n);
            addView(linearLayout, dve.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(hm.L(32.0f));
            linearLayout.setVisibility(8);
            c61 c61Var = new c61(f73Var, context, true);
            c61Var.setRoundRadius(24);
            this.K = c61Var;
            c61Var.i(nd6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(c61Var, dve.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                c61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final cv4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        cv4 cv4Var = this.b;
                        switch (b) {
                            case 0:
                                if (cv4Var.J.getAlpha() >= 0.25f) {
                                    cv4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                cv4Var.g(false);
                                return;
                            case 2:
                                cv4Var.G.U(null, null);
                                return;
                            default:
                                if (cv4Var.J.getAlpha() >= 0.25f) {
                                    cv4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            c61 c61Var2 = new c61(f73Var, context, z3);
            c61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            do2 do2Var = new do2(2131231946, 0);
            do2Var.r = -hm.L(1.33f);
            do2Var.s = hm.L(0.66f);
            spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) nd6.M0(2131744404, null));
            c61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(c61Var2, dve.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            c61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final cv4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cv4 cv4Var = this.b;
                    switch (b) {
                        case 0:
                            if (cv4Var.J.getAlpha() >= 0.25f) {
                                cv4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            cv4Var.g(false);
                            return;
                        case 2:
                            cv4Var.G.U(null, null);
                            return;
                        default:
                            if (cv4Var.J.getAlpha() >= 0.25f) {
                                cv4Var.g(false);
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
            imageView.setImageResource(2131231199);
            int L = hm.L(56.0f);
            int i3 = brb.Fi;
            ShapeDrawable K = brb.K(L, brb.v0(i3, f73Var));
            wrb M = asb.M(i3);
            imageView.setBackground(K);
            asb.j(imageView, K, M, null, f73Var);
            s1f.b(imageView, 0.1f, 1.5f);
            addView(imageView, dve.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final cv4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    cv4 cv4Var = this.b;
                    switch (b) {
                        case 0:
                            if (cv4Var.J.getAlpha() >= 0.25f) {
                                cv4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            cv4Var.g(false);
                            return;
                        case 2:
                            cv4Var.G.U(null, null);
                            return;
                        default:
                            if (cv4Var.J.getAlpha() >= 0.25f) {
                                cv4Var.g(false);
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
        if (rv4.n != null) {
            nv4Var = rv4.n.d;
        } else {
            nv4Var = null;
        }
        eqVar.q(nv4Var, new qj4((byte) 20));
        if (bq6Var2 != null && bq6Var2 != m0) {
            bq6Var2 = this.h0.f(bq6Var2);
        }
        i();
        if (bq6Var2 != null && (bq6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = bq6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                bq6Var2 = (bq6) this.j0.get(0);
                this.f0 = bq6Var2;
            } else {
                bq6Var2 = (bq6) this.h0.f;
                this.f0 = bq6Var2;
            }
        }
        this.g0 = b(bq6Var2);
        j();
        bq6 bq6Var3 = this.f0;
        if (bq6Var3 == ((bq6) this.h0.f)) {
            this.E.setText(nd6.M0(2131752171, null));
            return;
        }
        bq6 bq6Var4 = m0;
        TextView textView2 = this.E;
        if (bq6Var3 == bq6Var4) {
            textView2.setText(nd6.M0(2131744301, null));
        } else {
            textView2.setText(bq6Var3.c);
        }
    }

    public static void d(cv4 cv4Var, nv4 nv4Var) {
        eq eqVar = cv4Var.h0;
        ArrayList arrayList = cv4Var.k0;
        if (eqVar.q(nv4Var, new qj4((byte) 18))) {
            cv4Var.i();
            bq6 bq6Var = cv4Var.f0;
            if (bq6Var == null) {
                ArrayList arrayList2 = cv4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    bq6Var = (bq6) cv4Var.j0.get(0);
                    cv4Var.f0 = bq6Var;
                } else {
                    bq6Var = (bq6) eqVar.f;
                    cv4Var.f0 = bq6Var;
                }
            } else if (bq6Var != m0) {
                bq6Var = eqVar.f(bq6Var);
                if (bq6Var == null) {
                    bq6Var = (bq6) eqVar.f;
                }
                cv4Var.f0 = bq6Var;
            }
            cv4Var.g0 = cv4Var.b(bq6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof lq6) && ((ci4) eqVar.a).O((lq6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            cv4Var.j();
            wu4 wu4Var = cv4Var.f;
            if (wu4Var != null) {
                wu4Var.f();
            }
        }
    }

    public static Bitmap e(yu4 yu4Var) {
        Bitmap bitmap;
        if (yu4Var != null && (bitmap = yu4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(bq6 bq6Var) {
        if (bq6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = bq6Var.e;
        lu4 lu4Var = bq6Var.f;
        boolean z = this.M;
        int i = 0;
        if (lu4Var != null) {
            if (!z) {
                return abstractList;
            }
            ou4[] ou4VarArr = lu4Var.e;
            ou4[] ou4VarArr2 = new ou4[ou4VarArr.length];
            int length = ou4VarArr.length;
            int i2 = 0;
            while (i < length) {
                ou4 ou4Var = ou4VarArr[i];
                if (!ou4Var.c) {
                    ou4VarArr2[i2] = ou4Var;
                    i2++;
                }
                i++;
            }
            ci4 ci4Var = (ci4) this.h0.a;
            if (i2 != ou4VarArr.length) {
                ou4VarArr = (ou4[]) Arrays.copyOf(ou4VarArr2, i2);
            }
            return new ev4(ou4VarArr, ci4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            lq6 lq6Var = (lq6) abstractList.get(i);
            if (!z || !lq6Var.b) {
                arrayList.add(lq6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.B5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = ye7.t1(this.a).P1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    zab zabVar = (zab) obj;
                    if (!zabVar.g && !zabVar.w) {
                        arrayList.add(zabVar);
                    }
                }
            }
            i();
            j();
            wu4 wu4Var = this.f;
            if (wu4Var != null) {
                wu4Var.f();
            }
        }
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        float h = h();
        int i = 0;
        if (h <= b10.d(32.0f, a.getCurrentActionBarHeight() + hm.m, 0)) {
            z = true;
        } else {
            z = false;
        }
        float d = this.T.d(z);
        float R1 = hm.R1(h, 0.0f, d);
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
        RectF rectF = hm.P;
        rectF.set(0.0f, R1, getWidth(), hm.L(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, hm.L(14.0f), hm.L(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, R1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(bq6 bq6Var, boolean z) {
        this.f0 = bq6Var;
        this.g0 = b(bq6Var);
        this.k0.clear();
        j();
        bq6 bq6Var2 = this.f0;
        bq6 bq6Var3 = (bq6) this.h0.f;
        TextView textView = this.E;
        if (bq6Var2 == bq6Var3) {
            textView.setText(nd6.M0(2131752171, null));
        } else if (bq6Var2 == m0) {
            textView.setText(nd6.M0(2131744301, null));
        } else {
            textView.setText(bq6Var2.c);
        }
        this.f.f();
        as0 as0Var = this.e;
        if (z) {
            x66 x66Var = new x66(getContext(), 2);
            x66Var.a = 1;
            x66Var.p = hm.L(16.0f) + (-a.getCurrentActionBarHeight());
            as0Var.v0(x66Var);
            return;
        }
        as0Var.g1(1, hm.L(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        yu4 yu4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((lq6) arrayList.get(0), null);
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    fv fvVar = this.d;
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        lq6 lq6Var = (lq6) obj;
                        if (lq6Var.b && !lq6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < fvVar.getChildCount()) {
                                    View childAt = fvVar.getChildAt(i2);
                                    if (childAt instanceof yu4) {
                                        yu4Var = (yu4) childAt;
                                        if (yu4Var.T == lq6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    yu4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(yu4Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        hm.V3(fvVar);
                        k();
                        return;
                    }
                }
            }
        }
    }

    public int getPadding() {
        return (int) (hm.q.y * 0.35f);
    }

    public bq6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752054;
        }
        return nd6.M0(i, null);
    }

    public final int h() {
        int padding;
        fv fvVar = this.d;
        if (fvVar != null && fvVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < fvVar.getChildCount(); i2++) {
                View childAt = fvVar.getChildAt(i2);
                if (RecyclerView.S(childAt) > 0) {
                    i = Math.min(i, (int) childAt.getY());
                }
            }
            padding = Math.max(0, Math.min(i, getHeight()));
        } else {
            padding = getPadding();
        }
        if (fvVar == null) {
            return padding;
        }
        return hm.U1(fvVar.getAlpha(), 0, padding);
    }

    public final void i() {
        ld ldVar;
        o62 o62Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = o62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new qu4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        bq6 bq6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), bq6Var);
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
            bq6 bq6Var2 = (bq6) this.j0.get(i);
            f73 f73Var = this.b;
            if (bq6Var2 == bq6Var) {
                ldVar = new ld(getContext(), bq6Var2.d, nd6.N0("StoryDraftsAlbum"), arrayList3.size(), f73Var);
            } else {
                List b = b(bq6Var2);
                if (!b.isEmpty()) {
                    ldVar = new ld(getContext(), bq6Var2.d, bq6Var2.c, b.size(), f73Var);
                }
            }
            o62Var.getPopupLayout().addView(ldVar);
            ldVar.setOnClickListener(new sf3(this, bq6Var2, (byte) 18));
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
        int L;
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
                L = -hm.n;
            } else {
                L = hm.L(8.0f);
            }
            um8.t(scaleY.translationY(L), r53.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            c61 c61Var = this.K;
            if (c61Var != null) {
                c61Var.i(nd6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
            }
            float f6 = 10.0f;
            int L2 = hm.L(10.0f);
            int L3 = hm.L(10.0f);
            int L4 = hm.L(10.0f);
            if (hm.n > 0) {
                f6 = 0.0f;
            }
            linearLayout.setPadding(L2, L3, L4, hm.L(f6) + hm.n);
            if (this.U != z) {
                this.U = z;
                linearLayout.setVisibility(0);
                ViewPropertyAnimator animate2 = linearLayout.animate();
                if (isEmpty) {
                    f4 = 0.0f;
                }
                ViewPropertyAnimator alpha2 = animate2.alpha(f4);
                if (isEmpty) {
                    f3 = hm.L(32.0f);
                }
                alpha2.translationY(f3).setInterpolator(r53.h).setDuration(320L).setListener(new kg4((byte) 3, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        rv4 a = rv4.a();
        ArrayList arrayList = a.c;
        ov4 ov4Var = this.i0;
        if (!arrayList.contains(ov4Var)) {
            arrayList.add(ov4Var);
        }
        nv4 nv4Var = a.d;
        if (nv4Var != null) {
            d(this, nv4Var);
        }
        op7.f(this.a).b(this, op7.B5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rv4.a().c(this.i0);
        op7.f(this.a).n(this, op7.B5);
        yu4.f0.clear();
        yu4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = yu4.d0;
            if (i < arrayList.size()) {
                ((bq3) arrayList.get(i)).cleanupQueue();
                ((bq3) arrayList.get(i)).recycle();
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
        int L;
        float f;
        float f2;
        int currentActionBarHeight = a.getCurrentActionBarHeight() + hm.m;
        fv fvVar = this.d;
        fvVar.setPinnedSectionOffsetY(currentActionBarHeight);
        int L2 = hm.L(6.0f);
        int currentActionBarHeight2 = a.getCurrentActionBarHeight() + hm.m;
        int L3 = hm.L(1.0f);
        LinearLayout linearLayout = this.J;
        if (linearLayout == null) {
            L = 0;
        } else {
            if (hm.n > 0) {
                i3 = 0;
            } else {
                i3 = 10;
            }
            L = hm.L(i3 + 114);
        }
        fvVar.setPadding(L2, currentActionBarHeight2, L3, L + hm.n);
        ImageView imageView = this.I;
        if (imageView != null) {
            imageView.setTranslationY(-hm.n);
        }
        if (linearLayout != null) {
            int L4 = hm.L(10.0f);
            int L5 = hm.L(10.0f);
            int L6 = hm.L(10.0f);
            if (hm.n > 0) {
                f2 = 0.0f;
            } else {
                f2 = 10.0f;
            }
            linearLayout.setPadding(L4, L5, L6, hm.L(f2) + hm.n);
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.leftMargin = 0;
        layoutParams.topMargin = a.getCurrentActionBarHeight() + hm.m;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = hm.n;
        int i4 = hm.m;
        int L7 = hm.L(10.0f);
        TextView textView = this.E;
        textView.setPadding(0, i4, L7, 0);
        if (!hm.O1()) {
            Point point = hm.q;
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
            hm.V3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(kfc kfcVar) {
        this.a0 = kfcVar;
    }

    public void setOnSelectMultipleListener(mfc mfcVar) {
        this.b0 = mfcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
