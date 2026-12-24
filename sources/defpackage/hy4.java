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
public abstract class hy4 extends FrameLayout implements tw7 {
    public static final mv6 m0 = new mv6();
    public final TextView E;
    public final Drawable F;
    public final x62 G;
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
    public vpc a0;
    public final n83 b;
    public xpc b0;
    public final Paint c;
    public final ArrayList c0;
    public final cv d;
    public boolean d0;
    public final r32 e;
    public boolean e0;
    public final by4 f;
    public mv6 f0;
    public List g0;
    public final FrameLayout h;
    public final eq h0;
    public final ty4 i0;
    public ArrayList j0;
    public final ArrayList k0;
    public b6 l0;
    public final bi9 n;
    public final zx4 r;
    public final teb s;
    public final r46 w;
    public boolean x;
    public final a y;

    public hy4(int i, Context context, n83 n83Var, mv6 mv6Var, boolean z, float f, boolean z2, boolean z3) {
        super(context);
        float f2;
        sy4 sy4Var;
        mv6 mv6Var2 = mv6Var;
        Paint paint = new Paint(1);
        this.c = paint;
        this.O = -2;
        this.T = new gn(this, 0L, 350L, a73.h);
        this.V = true;
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.h0 = new eq((byte) 5);
        this.i0 = new ty4(new WeakReference(this), new nm4((byte) 18));
        this.k0 = new ArrayList();
        this.P = f;
        this.a = i;
        this.b = n83Var;
        this.M = z;
        this.N = z2;
        this.Q = z3;
        paint.setColor(-14737633);
        paint.setShadowLayer(bm.M(2.33f), 0.0f, bm.M(-0.4f), 134217728);
        cv cvVar = new cv(this, context, n83Var, (byte) 22);
        this.d = cvVar;
        cvVar.setItemSelectorColorProvider(new nm4((byte) 20));
        by4 by4Var = new by4(this);
        this.f = by4Var;
        cvVar.setAdapter(by4Var);
        r32 r32Var = new r32(this);
        this.e = r32Var;
        cvVar.setLayoutManager(r32Var);
        cvVar.setFastScrollEnabled(1);
        cvVar.setFastScrollVisible(true);
        cvVar.getFastScroll().setAlpha(0.0f);
        r32Var.O = new es0(this, (byte) 7);
        cvVar.i(new ej3((byte) 5));
        cvVar.setClipToPadding(false);
        addView(cvVar, n6f.e(-1, -1, 119));
        cvVar.setOnItemClickListener(new ph9(this) {
            public final hy4 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i2, View view) {
                vpc vpcVar;
                byte b = r2;
                Bitmap bitmap = null;
                hy4 hy4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = hy4Var.k0;
                        ArrayList arrayList3 = hy4Var.c0;
                        if (i2 >= 2 && hy4Var.a0 != null && (view instanceof dy4)) {
                            dy4 dy4Var = (dy4) view;
                            int i3 = i2 - 2;
                            if (hy4Var.d0) {
                                if (i3 == 0) {
                                    hy4Var.f(hy4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (hy4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    hkb hkbVar = (hkb) arrayList3.get(i3);
                                    vpc vpcVar2 = hy4Var.a0;
                                    if (hkbVar.K) {
                                        bitmap = hy4.e(dy4Var);
                                    }
                                    vpcVar2.a(hkbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < hy4Var.g0.size()) {
                                xv6 xv6Var = (xv6) hy4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !hy4Var.R) {
                                    vpc vpcVar3 = hy4Var.a0;
                                    if (xv6Var.b && !xv6Var.d()) {
                                        bitmap = hy4.e(dy4Var);
                                    }
                                    vpcVar3.a(xv6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(xv6Var)) {
                                    arrayList2.remove(xv6Var);
                                } else if (arrayList2.size() + 1 > hy4Var.S) {
                                    int i4 = -hy4Var.O;
                                    hy4Var.O = i4;
                                    bm.E3(i4, dy4Var, null);
                                    cy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(xv6Var);
                                }
                                bm.Z3(hy4Var.d);
                                hy4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        zx4 zx4Var = hy4Var.r;
                        t7 t7Var = hy4Var.H;
                        if (t7Var != null) {
                            bm.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < zx4Var.c.size() && (vpcVar = hy4Var.a0) != null) {
                            vpcVar.a(zx4Var.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        cvVar.setOnItemLongClickListener(new dx3(this, (byte) 26));
        cvVar.setOnScrollListener(new yx4(this, (byte) 0));
        a aVar = new a(context, n83Var);
        this.y = aVar;
        aVar.setBackgroundColor(-14737633);
        aVar.setTitleColor(-1);
        aVar.setAlpha(0.0f);
        aVar.setVisibility(8);
        aVar.setBackButtonImage(2131231248);
        aVar.J(436207615, false);
        aVar.K(-1, false);
        aVar.K(-1, true);
        addView(aVar, n6f.e(-1, -2, 55));
        aVar.setActionBarMenuOnItemClick(new ui2(this, (byte) 19));
        s6 w = aVar.w();
        x62 x62Var = new x62(this, context, w, n83Var, (byte) 1);
        this.G = x62Var;
        x62Var.setSubMenuOpenSide(1);
        if (bm.S1()) {
            f2 = 64.0f;
        } else {
            f2 = 56.0f;
        }
        aVar.addView(x62Var, 0, n6f.d(-2, -1.0f, 51, f2, 0.0f, 40.0f, 0.0f));
        x62Var.setOnClickListener(new View.OnClickListener(this) {
            public final hy4 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                hy4 hy4Var = this.b;
                switch (b) {
                    case 0:
                        if (hy4Var.J.getAlpha() >= 0.25f) {
                            hy4Var.g(true);
                            return;
                        }
                        return;
                    case 1:
                        hy4Var.g(false);
                        return;
                    case 2:
                        hy4Var.G.U(null, null);
                        return;
                    default:
                        if (hy4Var.J.getAlpha() >= 0.25f) {
                            hy4Var.g(false);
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
        Drawable mutate = context.getResources().getDrawable(2131231261).mutate();
        this.F = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        textView.setCompoundDrawablePadding(bm.M(4.0f));
        textView.setPadding(0, bm.m, bm.M(10.0f), 0);
        x62Var.addView(textView, n6f.d(-2, -2.0f, 16, 16.0f, 0.0f, 0.0f, 0.0f));
        FrameLayout frameLayout = new FrameLayout(context);
        this.h = frameLayout;
        frameLayout.setVisibility(8);
        frameLayout.setAlpha(0.0f);
        addView(frameLayout, n6f.e(-1, -1, 119));
        bi9 bi9Var = new bi9(context, n83Var);
        this.n = bi9Var;
        float f3 = 10.0f;
        bi9Var.setLayoutManager(new jc5(3));
        zx4 zx4Var = new zx4(this);
        this.r = zx4Var;
        bi9Var.setAdapter(zx4Var);
        bi9Var.setOnScrollListener(new yx4(this, (byte) 1));
        bi9Var.setClipToPadding(true);
        bi9Var.i(new ej3((byte) 4));
        frameLayout.addView(bi9Var, n6f.e(-1, -1, 119));
        bo2 bo2Var = new bo2(context, n83Var, (byte) 1);
        bo2Var.setViewType(2);
        bo2Var.setAlpha(0.0f);
        bo2Var.setVisibility(8);
        frameLayout.addView(bo2Var, n6f.e(-1, -1, 119));
        teb tebVar = new teb(context, bo2Var, 11, n83Var);
        this.s = tebVar;
        tebVar.d.setTextSize(1, 16.0f);
        r1c.X(tebVar.d, p0c.s6, n83Var);
        tebVar.d.setTypeface(null);
        tebVar.d.setText(wi6.M0(2131745350, null));
        this.w = new r46(this, false, new zh3(this, (byte) 11));
        frameLayout.addView(tebVar, n6f.e(-1, -1, 119));
        bi9Var.setEmptyView(tebVar);
        t7 a = w.a(0, 2131232516);
        a.N();
        a.I = new jn0(this);
        this.H = a;
        a.setVisibility(8);
        a.setSearchFieldHint(wi6.M0(2131745351, null));
        bi9Var.setOnItemClickListener(new ph9(this) {
            public final hy4 b;

            {
                this.b = this;
            }

            @Override
            public final void e(int i2, View view) {
                vpc vpcVar;
                byte b = r2;
                Bitmap bitmap = null;
                hy4 hy4Var = this.b;
                switch (b) {
                    case 0:
                        ArrayList arrayList2 = hy4Var.k0;
                        ArrayList arrayList3 = hy4Var.c0;
                        if (i2 >= 2 && hy4Var.a0 != null && (view instanceof dy4)) {
                            dy4 dy4Var = (dy4) view;
                            int i3 = i2 - 2;
                            if (hy4Var.d0) {
                                if (i3 == 0) {
                                    hy4Var.f(hy4.m0, true);
                                    return;
                                }
                                i3 = i2 - 3;
                            } else if (hy4Var.e0) {
                                if (i3 >= 0 && i3 < arrayList3.size()) {
                                    hkb hkbVar = (hkb) arrayList3.get(i3);
                                    vpc vpcVar2 = hy4Var.a0;
                                    if (hkbVar.K) {
                                        bitmap = hy4.e(dy4Var);
                                    }
                                    vpcVar2.a(hkbVar, bitmap);
                                    return;
                                }
                                i3 -= arrayList3.size();
                            }
                            if (i3 >= 0 && i3 < hy4Var.g0.size()) {
                                xv6 xv6Var = (xv6) hy4Var.g0.get(i3);
                                if (arrayList2.isEmpty() && !hy4Var.R) {
                                    vpc vpcVar3 = hy4Var.a0;
                                    if (xv6Var.b && !xv6Var.d()) {
                                        bitmap = hy4.e(dy4Var);
                                    }
                                    vpcVar3.a(xv6Var, bitmap);
                                    return;
                                }
                                if (arrayList2.contains(xv6Var)) {
                                    arrayList2.remove(xv6Var);
                                } else if (arrayList2.size() + 1 > hy4Var.S) {
                                    int i4 = -hy4Var.O;
                                    hy4Var.O = i4;
                                    bm.E3(i4, dy4Var, null);
                                    cy0.APP_ERROR.a();
                                    return;
                                } else {
                                    arrayList2.add(xv6Var);
                                }
                                bm.Z3(hy4Var.d);
                                hy4Var.k();
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        zx4 zx4Var2 = hy4Var.r;
                        t7 t7Var = hy4Var.H;
                        if (t7Var != null) {
                            bm.x1(t7Var.getSearchContainer());
                        }
                        if (i2 >= 0 && i2 < zx4Var2.c.size() && (vpcVar = hy4Var.a0) != null) {
                            vpcVar.a(zx4Var2.c.get(i2), null);
                            return;
                        }
                        return;
                }
            }
        });
        arrayList.clear();
        if (!z) {
            ArrayList arrayList2 = pk7.u1(i).Q1().w.b;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                hkb hkbVar = (hkb) obj;
                if (!hkbVar.g && !hkbVar.w) {
                    this.c0.add(hkbVar);
                }
            }
        }
        if (z2) {
            this.I = null;
            LinearLayout linearLayout = new LinearLayout(context);
            this.J = linearLayout;
            linearLayout.setOrientation(1);
            r1c.h(p0c.b5, n83Var, linearLayout);
            linearLayout.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(bm.n > 0 ? 0.0f : f3) + bm.n);
            addView(linearLayout, n6f.d(-1, -2.0f, 87, 0.0f, 0.0f, 0.0f, 0.0f));
            linearLayout.setAlpha(0.0f);
            linearLayout.setTranslationY(bm.M(32.0f));
            linearLayout.setVisibility(8);
            l61 l61Var = new l61(n83Var, context, true);
            l61Var.setRoundRadius(24);
            this.K = l61Var;
            l61Var.i(wi6.H(',', "StoriesCreate", 1), false, true);
            if (!z3) {
                linearLayout.addView(l61Var, n6f.k(0.0f, 0.0f, 0.0f, 8.0f, -1, 48));
                l61Var.setOnClickListener(new View.OnClickListener(this) {
                    public final hy4 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        hy4 hy4Var = this.b;
                        switch (b) {
                            case 0:
                                if (hy4Var.J.getAlpha() >= 0.25f) {
                                    hy4Var.g(true);
                                    return;
                                }
                                return;
                            case 1:
                                hy4Var.g(false);
                                return;
                            case 2:
                                hy4Var.G.U(null, null);
                                return;
                            default:
                                if (hy4Var.J.getAlpha() >= 0.25f) {
                                    hy4Var.g(false);
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            l61 l61Var2 = new l61(n83Var, context, z3);
            l61Var2.setRoundRadius(24);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("v");
            gp2 gp2Var = new gp2(2131231953, 0);
            gp2Var.r = -bm.M(1.33f);
            gp2Var.s = bm.M(0.66f);
            spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) wi6.M0(2131744260, null));
            l61Var2.i(spannableStringBuilder, false, true);
            linearLayout.addView(l61Var2, n6f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 48));
            l61Var2.setOnClickListener(new View.OnClickListener(this) {
                public final hy4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    hy4 hy4Var = this.b;
                    switch (b) {
                        case 0:
                            if (hy4Var.J.getAlpha() >= 0.25f) {
                                hy4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            hy4Var.g(false);
                            return;
                        case 2:
                            hy4Var.G.U(null, null);
                            return;
                        default:
                            if (hy4Var.J.getAlpha() >= 0.25f) {
                                hy4Var.g(false);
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
            imageView.setImageResource(2131231203);
            int M = bm.M(56.0f);
            int i3 = p0c.xi;
            ShapeDrawable I = p0c.I(M, p0c.u0(i3, n83Var));
            n1c M2 = r1c.M(i3);
            imageView.setBackground(I);
            r1c.j(imageView, I, M2, null, n83Var);
            bdf.b(imageView, 0.1f, 1.5f);
            addView(imageView, n6f.d(-2, -2.0f, 85, 0.0f, 0.0f, 14.0f, 14.0f));
            imageView.setOnClickListener(new View.OnClickListener(this) {
                public final hy4 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    byte b = r2;
                    hy4 hy4Var = this.b;
                    switch (b) {
                        case 0:
                            if (hy4Var.J.getAlpha() >= 0.25f) {
                                hy4Var.g(true);
                                return;
                            }
                            return;
                        case 1:
                            hy4Var.g(false);
                            return;
                        case 2:
                            hy4Var.G.U(null, null);
                            return;
                        default:
                            if (hy4Var.J.getAlpha() >= 0.25f) {
                                hy4Var.g(false);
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
        if (wy4.n != null) {
            sy4Var = wy4.n.d;
        } else {
            sy4Var = null;
        }
        eqVar.q(sy4Var, new nm4((byte) 19));
        if (mv6Var2 != null && mv6Var2 != m0) {
            mv6Var2 = this.h0.f(mv6Var2);
        }
        i();
        if (mv6Var2 != null && (mv6Var2 != m0 || this.c0.size() > 0)) {
            this.f0 = mv6Var2;
        } else {
            ArrayList arrayList3 = this.j0;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                mv6Var2 = (mv6) this.j0.get(0);
                this.f0 = mv6Var2;
            } else {
                mv6Var2 = (mv6) this.h0.f;
                this.f0 = mv6Var2;
            }
        }
        this.g0 = b(mv6Var2);
        j();
        mv6 mv6Var3 = this.f0;
        if (mv6Var3 == ((mv6) this.h0.f)) {
            this.E.setText(wi6.M0(2131752194, null));
            return;
        }
        mv6 mv6Var4 = m0;
        TextView textView2 = this.E;
        if (mv6Var3 == mv6Var4) {
            textView2.setText(wi6.M0(2131744157, null));
        } else {
            textView2.setText(mv6Var3.c);
        }
    }

    public static void d(hy4 hy4Var, sy4 sy4Var) {
        eq eqVar = hy4Var.h0;
        ArrayList arrayList = hy4Var.k0;
        if (eqVar.q(sy4Var, new nm4((byte) 17))) {
            hy4Var.i();
            mv6 mv6Var = hy4Var.f0;
            if (mv6Var == null) {
                ArrayList arrayList2 = hy4Var.j0;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    mv6Var = (mv6) hy4Var.j0.get(0);
                    hy4Var.f0 = mv6Var;
                } else {
                    mv6Var = (mv6) eqVar.f;
                    hy4Var.f0 = mv6Var;
                }
            } else if (mv6Var != m0) {
                mv6Var = eqVar.f(mv6Var);
                if (mv6Var == null) {
                    mv6Var = (mv6) eqVar.f;
                }
                hy4Var.f0 = mv6Var;
            }
            hy4Var.g0 = hy4Var.b(mv6Var);
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if ((obj instanceof xv6) && ((en4) eqVar.a).L((xv6) obj) == null) {
                    arrayList.remove(size);
                }
            }
            hy4Var.j();
            by4 by4Var = hy4Var.f;
            if (by4Var != null) {
                by4Var.f();
            }
        }
    }

    public static Bitmap e(dy4 dy4Var) {
        Bitmap bitmap;
        if (dy4Var != null && (bitmap = dy4Var.a) != null && !bitmap.isRecycled()) {
            return Utilities.E(6.0f, bitmap);
        }
        return null;
    }

    public final List b(mv6 mv6Var) {
        if (mv6Var == null) {
            return new ArrayList();
        }
        AbstractList abstractList = mv6Var.e;
        px4 px4Var = mv6Var.f;
        boolean z = this.M;
        int i = 0;
        if (px4Var != null) {
            if (!z) {
                return abstractList;
            }
            sx4[] sx4VarArr = px4Var.e;
            sx4[] sx4VarArr2 = new sx4[sx4VarArr.length];
            int length = sx4VarArr.length;
            int i2 = 0;
            while (i < length) {
                sx4 sx4Var = sx4VarArr[i];
                if (!sx4Var.c) {
                    sx4VarArr2[i2] = sx4Var;
                    i2++;
                }
                i++;
            }
            en4 en4Var = (en4) this.h0.a;
            if (i2 != sx4VarArr.length) {
                sx4VarArr = (sx4[]) Arrays.copyOf(sx4VarArr2, i2);
            }
            return new jy4(sx4VarArr, en4Var);
        }
        ArrayList arrayList = new ArrayList();
        while (i < abstractList.size()) {
            xv6 xv6Var = (xv6) abstractList.get(i);
            if (!z || !xv6Var.b) {
                arrayList.add(xv6Var);
            }
            i++;
        }
        return arrayList;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.G5) {
            ArrayList arrayList = this.c0;
            arrayList.clear();
            if (!this.M) {
                ArrayList arrayList2 = pk7.u1(this.a).Q1().w.b;
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    hkb hkbVar = (hkb) obj;
                    if (!hkbVar.g && !hkbVar.w) {
                        arrayList.add(hkbVar);
                    }
                }
            }
            i();
            j();
            by4 by4Var = this.f;
            if (by4Var != null) {
                by4Var.f();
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
        float e = this.T.e(z);
        float V1 = bm.V1(h, 0.0f, e);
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
        b6 b6Var = this.l0;
        if (b6Var != null) {
            b6Var.setAlpha(1.0f - e);
        }
        RectF rectF = bm.P;
        rectF.set(0.0f, V1, getWidth(), bm.M(14.0f) + getHeight());
        canvas.drawRoundRect(rectF, bm.M(14.0f), bm.M(14.0f), this.c);
        canvas.save();
        canvas.clipRect(0.0f, V1, getWidth(), getHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    public final void f(mv6 mv6Var, boolean z) {
        this.f0 = mv6Var;
        this.g0 = b(mv6Var);
        this.k0.clear();
        j();
        mv6 mv6Var2 = this.f0;
        mv6 mv6Var3 = (mv6) this.h0.f;
        TextView textView = this.E;
        if (mv6Var2 == mv6Var3) {
            textView.setText(wi6.M0(2131752194, null));
        } else if (mv6Var2 == m0) {
            textView.setText(wi6.M0(2131744157, null));
        } else {
            textView.setText(mv6Var2.c);
        }
        this.f.f();
        r32 r32Var = this.e;
        if (z) {
            ec6 ec6Var = new ec6(getContext(), 2);
            ec6Var.a = 1;
            ec6Var.p = bm.M(16.0f) + (-a.getCurrentActionBarHeight());
            r32Var.v0(ec6Var);
            return;
        }
        r32Var.g1(1, bm.M(16.0f) + (-a.getCurrentActionBarHeight()));
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        dy4 dy4Var;
        if (this.b0 != null) {
            ArrayList arrayList = this.k0;
            if (!arrayList.isEmpty()) {
                if (arrayList.size() == 1) {
                    this.a0.a((xv6) arrayList.get(0), null);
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
                        xv6 xv6Var = (xv6) obj;
                        if (xv6Var.b && !xv6Var.d()) {
                            int i2 = 0;
                            while (true) {
                                if (i2 < cvVar.getChildCount()) {
                                    View childAt = cvVar.getChildAt(i2);
                                    if (childAt instanceof dy4) {
                                        dy4Var = (dy4) childAt;
                                        if (dy4Var.T == xv6Var) {
                                            break;
                                        }
                                    }
                                    i2++;
                                } else {
                                    dy4Var = null;
                                    break;
                                }
                            }
                            bitmap = e(dy4Var);
                        } else {
                            bitmap = null;
                        }
                        arrayList2.add(bitmap);
                    } else {
                        this.b0.a(Boolean.valueOf(z), new ArrayList(arrayList), arrayList2);
                        arrayList.clear();
                        bm.Z3(cvVar);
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

    public mv6 getSelectedAlbum() {
        return this.f0;
    }

    public String getTitle() {
        int i;
        if (this.M) {
            i = 2131754421;
        } else {
            i = 2131752077;
        }
        return wi6.M0(i, null);
    }

    public final int h() {
        int padding;
        cv cvVar = this.d;
        if (cvVar != null && cvVar.getChildCount() > 0) {
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < cvVar.getChildCount(); i2++) {
                View childAt = cvVar.getChildAt(i2);
                if (RecyclerView.U(childAt) > 0) {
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
        return bm.Y1(cvVar.getAlpha(), 0, padding);
    }

    public final void i() {
        wc wcVar;
        x62 x62Var = this.G;
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = x62Var.b;
        if (actionBarPopupWindow$ActionBarPopupWindowLayout != null) {
            actionBarPopupWindow$ActionBarPopupWindowLayout.d();
        }
        ArrayList arrayList = (ArrayList) this.h0.d;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.j0 = arrayList2;
        Collections.sort(arrayList2, new ux4(arrayList, (byte) 0));
        ArrayList arrayList3 = this.c0;
        boolean isEmpty = arrayList3.isEmpty();
        mv6 mv6Var = m0;
        if (!isEmpty) {
            ArrayList arrayList4 = this.j0;
            arrayList4.add(!arrayList4.isEmpty(), mv6Var);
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
            mv6 mv6Var2 = (mv6) this.j0.get(i);
            n83 n83Var = this.b;
            if (mv6Var2 == mv6Var) {
                wcVar = new wc(getContext(), mv6Var2.d, wi6.N0("StoryDraftsAlbum"), arrayList3.size(), n83Var);
            } else {
                List b = b(mv6Var2);
                if (!b.isEmpty()) {
                    wcVar = new wc(getContext(), mv6Var2.d, mv6Var2.c, b.size(), n83Var);
                }
            }
            x62Var.getPopupLayout().addView(wcVar);
            wcVar.setOnClickListener(new bh3(this, mv6Var2, (byte) 19));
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
            vu8.u(scaleY.translationY(M), a73.h, 320L);
        }
        LinearLayout linearLayout = this.J;
        if (linearLayout != null) {
            l61 l61Var = this.K;
            if (l61Var != null) {
                l61Var.i(wi6.H(',', "StoriesCreate", Math.max(1, arrayList.size())), true, true);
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
                alpha2.translationY(f3).setInterpolator(a73.h).setDuration(320L).setListener(new xk4((byte) 2, this, z)).start();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        wy4 a = wy4.a();
        ArrayList arrayList = a.c;
        ty4 ty4Var = this.i0;
        if (!arrayList.contains(ty4Var)) {
            arrayList.add(ty4Var);
        }
        sy4 sy4Var = a.d;
        if (sy4Var != null) {
            d(this, sy4Var);
        }
        xw7.f(this.a).b(this, xw7.G5);
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        wy4.a().c(this.i0);
        xw7.f(this.a).n(this, xw7.G5);
        dy4.f0.clear();
        dy4.g0.evictAll();
        int i = 0;
        while (true) {
            ArrayList arrayList = dy4.d0;
            if (i < arrayList.size()) {
                ((xr3) arrayList.get(i)).cleanupQueue();
                ((xr3) arrayList.get(i)).recycle();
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
        if (!bm.S1()) {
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
            bm.Z3(this.d);
        }
    }

    public void setOnBackClickListener(Runnable runnable) {
        this.W = runnable;
    }

    public void setOnSelectListener(vpc vpcVar) {
        this.a0 = vpcVar;
    }

    public void setOnSelectMultipleListener(xpc xpcVar) {
        this.b0 = xpcVar;
    }

    public void a() {
    }

    public void c(boolean z) {
    }
}
