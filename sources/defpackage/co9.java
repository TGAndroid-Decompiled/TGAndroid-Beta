package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_iv;
public final class co9 extends FrameLayout implements ptb {
    public final LinearLayout E;
    public final ImageView F;
    public final ck3 G;
    public final kub H;
    public final FrameLayout I;
    public final o79 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final dm9 P;
    public final dm9 Q;
    public final dm9 R;
    public final dm9 S;
    public final dm9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final g92 a;
    public boolean a0;
    public final stb b;
    public int b0;
    public final View c;
    public int c0;
    public final View d;
    public boolean d0;
    public final FrameLayout e;
    public final GradientDrawable e0;
    public final ImageView f;
    public final GradientDrawable f0;
    public final ArrayList g0;
    public final LinearLayout h;
    public final ArrayList h0;
    public final ArrayList i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public int l0;
    public boolean m0;
    public final ImageView n;
    public int n0;
    public boolean o0;
    public final ImageView r;
    public final FrameLayout s;
    public final FrameLayout w;
    public final LinearLayout x;
    public final k02 y;

    public co9(Context context, final g92 g92Var) {
        super(context);
        int i;
        int i2;
        this.L = Integer.MAX_VALUE;
        this.U = new ArrayList();
        this.V = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W = arrayList;
        this.b0 = -1;
        this.c0 = 0;
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.i0 = new ArrayList();
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.a = g92Var;
        stb stbVar = g92Var.a.c;
        this.b = stbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = wtb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{wtb.v0(i3, stbVar), wtb.p1(0.0f, wtb.v0(i3, stbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, sye.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{wtb.p1(0.0f, wtb.v0(i3, stbVar)), wtb.v0(i3, stbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, sye.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, sye.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = wtb.Pl;
        int v0 = wtb.v0(i4, stbVar);
        int v02 = wtb.v0(i4, stbVar);
        int i5 = wtb.i6;
        fg0 Z = wtb.Z(v0, wtb.v(v02, wtb.v0(i5, stbVar)), pl.M(22.0f), pl.M(22.0f));
        f(imageView, i4, Z);
        imageView.setBackground(new gm9(Z));
        int i6 = wtb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        uub.s(imageView, i6, stbVar, mode);
        d5f.a(imageView);
        imageView.setContentDescription(qf6.M0(2131754874, null));
        imageView.setOnClickListener(new w10(g92Var, (byte) 14));
        frameLayout.addView(imageView, sye.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable b0 = wtb.b0(pl.M(22.0f), wtb.v0(i4, stbVar));
        f(linearLayout, i4, b0);
        linearLayout.setBackground(new gm9(b0));
        frameLayout.addView(linearLayout, sye.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231605);
        imageView2.setScaleType(scaleType);
        fg0 f0 = wtb.f0(wtb.v0(i5, stbVar), 1, -1);
        qub M = uub.M(i5);
        imageView2.setBackground(f0);
        uub.j(imageView2, f0, null, M, stbVar);
        uub.s(imageView2, i6, stbVar, mode);
        d5f.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, sye.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231588);
        imageView3.setScaleType(scaleType);
        fg0 f02 = wtb.f0(wtb.v0(i5, stbVar), 1, -1);
        qub M2 = uub.M(i5);
        imageView3.setBackground(f02);
        uub.j(imageView3, f02, null, M2, stbVar);
        uub.s(imageView3, i6, stbVar, mode);
        d5f.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, sye.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, sye.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, sye.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout3.addView(linearLayout2, sye.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new pc(context));
        imageView4.setScaleType(scaleType);
        uub.s(imageView4, i6, stbVar, mode);
        fg0 Z2 = wtb.Z(wtb.v0(i4, stbVar), wtb.v(wtb.v0(i4, stbVar), wtb.v0(i5, stbVar)), pl.M(22.0f), pl.M(22.0f));
        f(imageView4, i4, Z2);
        imageView4.setBackground(new gm9(Z2));
        linearLayout2.addView(imageView4, sye.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        d5f.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable b02 = wtb.b0(pl.M(22.0f), wtb.v0(i3, stbVar));
        f(frameLayout5, i3, b02);
        frameLayout5.setBackground(new gm9(b02));
        frameLayout4.addView(frameLayout5, sye.e(-2, 44, 81));
        ac4 ac4Var = new ac4(context, (byte) 2);
        ac4Var.setClipToOutline(true);
        ac4Var.setOutlineProvider(new gj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        ac4Var.addView(linearLayout3);
        frameLayout5.addView(ac4Var, sye.c(-1.0f, -1));
        k02 k02Var = new k02(context, 24);
        this.y = k02Var;
        k02Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        uub.s(k02Var, i6, stbVar, mode);
        fg0 Z3 = wtb.Z(wtb.v0(i3, stbVar), wtb.v0(i5, stbVar), pl.M(20.0f), pl.M(20.0f));
        qub M3 = uub.M(i3);
        qub M4 = uub.M(i5);
        k02Var.setBackground(Z3);
        uub.j(k02Var, Z3, M3, M4, stbVar);
        k02Var.j(i02.e, false);
        linearLayout3.addView(k02Var, sye.r(38, 38, 16));
        d5f.a(k02Var);
        k02Var.setContentDescription("Emoji");
        k02Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        a(2131231602, 1, false);
        a(2131231574, 2, true);
        a(2131231591, 4, true);
        a(2131231576, 7, true);
        ImageView imageView5 = new ImageView(context);
        this.F = imageView5;
        imageView5.setImageResource(2131232509);
        imageView5.setScaleType(scaleType);
        uub.s(imageView5, i6, stbVar, mode);
        fg0 Z4 = wtb.Z(wtb.v0(i3, stbVar), wtb.v0(i5, stbVar), pl.M(20.0f), pl.M(20.0f));
        qub M5 = uub.M(i3);
        qub M6 = uub.M(i5);
        imageView5.setBackground(Z4);
        uub.j(imageView5, Z4, M5, M6, stbVar);
        linearLayout3.addView(imageView5, sye.t(38, 38, 16, 2, 0, 0, 0));
        d5f.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, sye.l(1.0f, 0, 44));
        kub kubVar = new kub((byte) 14, context, this);
        this.H = kubVar;
        kubVar.setOrientation(0);
        kubVar.setClipToPadding(false);
        kubVar.setClipChildren(false);
        kubVar.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout2.addView(kubVar, sye.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout2.addView(frameLayout6, sye.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.J = imageView6;
        imageView6.f(2131624043, pl.M(16.0f), pl.M(16.0f), null);
        l79 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(wtb.v0(i6, stbVar), mode));
        ShapeDrawable b03 = wtb.b0(pl.M(22.0f), wtb.v0(i4, stbVar));
        f(imageView6, i4, b03);
        imageView6.setBackground(new gm9(b03));
        frameLayout6.addView((View) imageView6, sye.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable b04 = wtb.b0(pl.M(22.0f), wtb.v0(i4, stbVar));
        f(frameLayout7, i4, b04);
        frameLayout7.setBackground(new gm9(b04));
        kubVar.addView(frameLayout7, sye.c(44.0f, -2));
        bo9 bo9Var = new bo9(this, context, (byte) 0);
        bo9Var.setHorizontalScrollBarEnabled(false);
        bo9Var.setClipToOutline(true);
        bo9Var.setOutlineProvider(new gj((byte) 16));
        frameLayout7.addView(bo9Var, sye.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        bo9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231205, 1, false);
        b(2131231207, 2, false);
        b(2131231213, 16, false);
        b(2131231212, 8, false);
        b(2131231211, 256, false);
        b(2131231558, 4, false);
        b(2131231589, 16384, true);
        b(2131231590, 32768, true);
        dm9 dm9Var = new dm9(2131231587, stbVar, context);
        this.T = dm9Var;
        dm9Var.c(i4);
        dm9Var.setContentDescription(qf6.M0(2131746154, null));
        dm9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(dm9Var, sye.t(38, 38, 16, i, 0, 0, 0));
        dm9 dm9Var2 = new dm9(2131231555, stbVar, context);
        this.Q = dm9Var2;
        dm9Var2.c(i4);
        dm9Var2.setContentDescription(qf6.M0(2131745722, null));
        dm9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(dm9Var2, sye.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        ShapeDrawable b05 = wtb.b0(pl.M(22.0f), wtb.v0(i4, stbVar));
        f(linearLayout5, i4, b05);
        linearLayout5.setBackground(new gm9(b05));
        kubVar.addView(linearLayout5, sye.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        dm9 dm9Var3 = new dm9(2131231752, stbVar, context);
        this.P = dm9Var3;
        dm9Var3.c(i4);
        dm9Var3.setContentDescription(qf6.M0(2131751701, null));
        dm9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(dm9Var3, sye.r(38, 38, 16));
        dm9 dm9Var4 = new dm9(2131232085, stbVar, context);
        this.R = dm9Var4;
        dm9Var4.c(i4);
        dm9Var4.setContentDescription(qf6.M0(2131754857, null));
        dm9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(dm9Var4, sye.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        ShapeDrawable b06 = wtb.b0(pl.M(22.0f), wtb.v0(i4, stbVar));
        f(linearLayout6, i4, b06);
        linearLayout6.setBackground(new gm9(b06));
        kubVar.addView(linearLayout6, sye.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        dm9 dm9Var5 = new dm9(2131231576, stbVar, context);
        this.S = dm9Var5;
        dm9Var5.c(i4);
        dm9Var5.d();
        arrayList.add(dm9Var5);
        dm9Var5.setContentDescription(qf6.M0(2131754859, null));
        dm9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(dm9Var5, sye.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        ShapeDrawable b07 = wtb.b0(pl.M(22.0f), wtb.v0(i4, stbVar));
        f(linearLayout7, i4, b07);
        linearLayout7.setBackground(new gm9(b07));
        kubVar.addView(linearLayout7, 0, sye.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        dm9 dm9Var6 = new dm9(2131231499, stbVar, context);
        dm9Var6.setImageDrawable(new pc(context));
        dm9Var6.c(i4);
        dm9Var6.setContentDescription(qf6.M0(2131755003, null));
        dm9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(dm9Var6, sye.r(38, 38, 16));
        ck3 ck3Var = new ck3(this, context, stbVar);
        this.G = ck3Var;
        int i7 = wtb.Pe;
        ShapeDrawable b08 = wtb.b0(pl.M(22.0f), wtb.v0(i7, stbVar));
        f(ck3Var, i7, b08);
        ck3Var.setBackground(new gm9(b08));
        d5f.a(ck3Var);
        linearLayout2.addView(ck3Var, sye.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        ck3Var.setContentDescription("Send");
        ck3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                g92 g92Var2 = g92Var;
                switch (b) {
                    case 0:
                        k92 k92Var = g92Var2.a;
                        k92Var.K.a5();
                        k92Var.t0();
                        return;
                    case 1:
                        g92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        g92Var2.a.K.h4();
                        return;
                    case 3:
                        g92Var2.a.K.e4();
                        return;
                    case 4:
                        g92Var2.a.K.i4();
                        return;
                    case 5:
                        k92 k92Var2 = g92Var2.a;
                        on9 j2 = k92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(k92Var2.getContext(), k92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new kg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        g92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        lm9 lm9Var = g92Var2.a.K.R3;
                        if (lm9Var != null) {
                            lm9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        lm9 lm9Var2 = g92Var2.a.K.R3;
                        if (lm9Var2 != null) {
                            lm9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        k92 k92Var3 = g92Var2.a;
                        new gk9(k92Var3.J, k92Var3.c, new kg2(g92Var2, (byte) 21), k92Var3.getContext()).show();
                        return;
                    case 10:
                        g92Var2.a.q0();
                        return;
                    default:
                        k92 k92Var4 = g92Var2.a;
                        k92Var4.K.j4 = null;
                        k92Var4.k0(90, 0);
                        return;
                }
            }
        });
        ck3Var.setOnLongClickListener(new mt(g92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.E;
        dm9 dm9Var = new dm9(i, this.b, linearLayout.getContext());
        dm9Var.c(wtb.d6);
        if (z) {
            dm9Var.d();
            this.W.add(dm9Var);
        }
        dm9Var.setTag(Integer.valueOf(i2));
        dm9Var.setContentDescription(hm9.d0(i2));
        dm9Var.setOnClickListener(new ib(this, i2, (byte) 6));
        this.U.add(dm9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(dm9Var, sye.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        dm9 dm9Var = new dm9(i, this.b, getContext());
        dm9Var.c(wtb.Pl);
        if (z) {
            dm9Var.d();
            this.W.add(dm9Var);
        }
        dm9Var.setTag(Integer.valueOf(i2));
        dm9Var.setContentDescription(hm9.f0(i2));
        dm9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                co9.this.a.a.K.f4(i2);
            }
        });
        this.V.add(dm9Var);
        LinearLayout linearLayout = this.K;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(dm9Var, sye.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            dm9 dm9Var = (dm9) obj;
            int intValue = ((Integer) dm9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            dm9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                dm9Var.setEnabled(z5);
            }
        }
        dm9 dm9Var2 = this.P;
        dm9Var2.setSelected(z);
        dm9 dm9Var3 = this.R;
        dm9Var3.setSelected(z2);
        dm9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        dm9Var3.setEnabled(z3);
        this.S.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        boolean z;
        ArrayList arrayList = this.U;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            dm9 dm9Var = (dm9) obj;
            if (i == ((Integer) dm9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            dm9Var.setSelected(z);
            if (z && i2 != 0) {
                dm9Var.e(i2);
            } else {
                dm9Var.a();
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        float f;
        int i;
        if (this.d0 != z || !z2) {
            this.d0 = z;
            if (z) {
                f = 1.15f;
            } else {
                f = 1.0f;
            }
            o79 o79Var = this.J;
            if (z2) {
                o79Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(k63.h).start();
            } else {
                o79Var.animate().cancel();
                o79Var.setScaleX(f);
                o79Var.setScaleY(f);
            }
            if (z) {
                i = wtb.q7;
            } else {
                i = wtb.G6;
            }
            o79Var.setColorFilter(new PorterDuffColorFilter(wtb.v0(i, this.b), PorterDuff.Mode.SRC_IN));
            l79 animatedDrawable = o79Var.getAnimatedDrawable();
            if (animatedDrawable != null) {
                if (z) {
                    if (animatedDrawable.b0 > 34) {
                        animatedDrawable.J(0, false, false);
                    }
                    animatedDrawable.L(33);
                } else {
                    animatedDrawable.L(0);
                }
                animatedDrawable.start();
            }
        }
    }

    public final void f(View view, int i, Drawable drawable) {
        int i2;
        this.g0.add(view);
        this.h0.add(drawable);
        this.i0.add(Integer.valueOf(i));
        stb stbVar = this.b;
        this.j0.add(Integer.valueOf(wtb.v0(i, stbVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = wtb.v(wtb.v0(i, stbVar), wtb.v0(wtb.i6, stbVar));
        } else {
            i2 = 0;
        }
        this.k0.add(Integer.valueOf(i2));
    }

    public final void g(int i, boolean z) {
        int i2;
        float f;
        float f2;
        float f3;
        float M;
        int i3;
        float f4;
        float f5;
        float f6;
        float M2;
        float f7;
        float f8;
        float f9;
        float f10;
        float M3;
        float f11;
        float f12;
        float f13;
        float M4;
        float f14;
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        int i4 = 0;
        LinearLayout linearLayout = this.x;
        kub kubVar = this.H;
        float f15 = 0.0f;
        float f16 = 0.8f;
        if (z) {
            linearLayout.setVisibility(0);
            ViewPropertyAnimator animate = linearLayout.animate();
            if (i == 0) {
                f8 = 1.0f;
            } else {
                f8 = 0.0f;
            }
            ViewPropertyAnimator alpha = animate.alpha(f8);
            if (i == 0) {
                f9 = 1.0f;
            } else {
                f9 = 0.8f;
            }
            ViewPropertyAnimator scaleX = alpha.scaleX(f9);
            if (i == 0) {
                f10 = 1.0f;
            } else {
                f10 = 0.8f;
            }
            ViewPropertyAnimator scaleY = scaleX.scaleY(f10);
            if (i == 0) {
                M3 = 0.0f;
            } else {
                M3 = pl.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            k63 k63Var = k63.h;
            duration.setInterpolator(k63Var).withEndAction(new Runnable(this) {
                public final co9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    co9 co9Var = this.b;
                    switch (b) {
                        case 0:
                            if (co9Var.b0 != 0) {
                                co9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (co9Var.b0 != 1) {
                                co9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (co9Var.b0 != 2) {
                                co9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            kubVar.setVisibility(0);
            ViewPropertyAnimator animate2 = kubVar.animate();
            if (i == 1) {
                f11 = 1.0f;
            } else {
                f11 = 0.0f;
            }
            ViewPropertyAnimator alpha2 = animate2.alpha(f11);
            if (i == 1) {
                f12 = 1.0f;
            } else {
                f12 = 0.8f;
            }
            ViewPropertyAnimator scaleX2 = alpha2.scaleX(f12);
            if (i == 1) {
                f13 = 1.0f;
            } else {
                f13 = 0.8f;
            }
            ViewPropertyAnimator scaleY2 = scaleX2.scaleY(f13);
            if (i == 1) {
                M4 = 0.0f;
            } else {
                M4 = pl.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(k63Var).withEndAction(new Runnable(this) {
                public final co9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    co9 co9Var = this.b;
                    switch (b) {
                        case 0:
                            if (co9Var.b0 != 0) {
                                co9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (co9Var.b0 != 1) {
                                co9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (co9Var.b0 != 2) {
                                co9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            frameLayout.setVisibility(0);
            ViewPropertyAnimator animate3 = frameLayout.animate();
            if (i == 2) {
                f15 = 1.0f;
            }
            ViewPropertyAnimator alpha3 = animate3.alpha(f15);
            if (i == 2) {
                f14 = 1.0f;
            } else {
                f14 = 0.8f;
            }
            ViewPropertyAnimator scaleX3 = alpha3.scaleX(f14);
            if (i == 2) {
                f16 = 1.0f;
            }
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(k63Var).withEndAction(new Runnable(this) {
                public final co9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    co9 co9Var = this.b;
                    switch (b) {
                        case 0:
                            if (co9Var.b0 != 0) {
                                co9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (co9Var.b0 != 1) {
                                co9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (co9Var.b0 != 2) {
                                co9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            return;
        }
        if (i == 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        linearLayout.setAlpha(f);
        if (i == 0) {
            f2 = 1.0f;
        } else {
            f2 = 0.8f;
        }
        linearLayout.setScaleX(f2);
        if (i == 0) {
            f3 = 1.0f;
        } else {
            f3 = 0.8f;
        }
        linearLayout.setScaleY(f3);
        if (i == 0) {
            M = 0.0f;
        } else {
            M = pl.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        kubVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        kubVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        kubVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        kubVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = pl.M(30.0f);
        }
        kubVar.setTranslationY(M2);
        if (i != 2) {
            i4 = 8;
        }
        frameLayout.setVisibility(i4);
        if (i == 2) {
            f15 = 1.0f;
        }
        frameLayout.setAlpha(f15);
        if (i == 2) {
            f7 = 1.0f;
        } else {
            f7 = 0.8f;
        }
        frameLayout.setScaleX(f7);
        if (i == 2) {
            f16 = 1.0f;
        }
        frameLayout.setScaleY(f16);
    }

    public ImageView getAddButton() {
        return this.F;
    }

    public FrameLayout getBottomContainer() {
        return this.s;
    }

    public FrameLayout getBottomInnerContainer() {
        return this.w;
    }

    public LinearLayout getBottomPanel() {
        return this.x;
    }

    public View getEmojiButton() {
        return this.y;
    }

    public d02 getSendButton() {
        return this.G;
    }

    public void setBackVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.f.setVisibility(i);
    }

    public void setBottomGradientTranslationY(float f) {
        this.d.setTranslationY(f);
    }

    public void setEmojiOpened(boolean z) {
        i02 i02Var;
        String str;
        if (z) {
            i02Var = i02.d;
        } else {
            i02Var = i02.e;
        }
        k02 k02Var = this.y;
        k02Var.j(i02Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        k02Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dm9) obj).setPremiumLocked(z);
        }
    }

    public void setQuoteState(boolean z) {
        this.T.setSelected(z);
    }

    public void setSelectedBlockType(int i) {
        d(i, 0);
    }

    public void setSendEditing(boolean z) {
        int i;
        if (z) {
            i = 2131231508;
        } else {
            i = 2131232714;
        }
        this.G.setResourceId(i);
    }

    public void setSendEnabled(boolean z) {
        float f;
        ck3 ck3Var = this.G;
        if (ck3Var.isEnabled() == z) {
            return;
        }
        ck3Var.setEnabled(z);
        ViewPropertyAnimator animate = ck3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        op8.s(animate, f, 150L);
    }

    public void setSendLoading(boolean z) {
        if (this.a0 == z) {
            return;
        }
        this.a0 = z;
        this.G.invalidate();
    }

    public void setTopButtonsOffset(int i) {
        LinearLayout linearLayout = this.h;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) linearLayout.getLayoutParams();
        if (layoutParams.topMargin != i) {
            layoutParams.topMargin = i;
            linearLayout.setLayoutParams(layoutParams);
        }
        ImageView imageView = this.f;
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView.getLayoutParams();
        if (layoutParams2.topMargin != i) {
            layoutParams2.topMargin = i;
            imageView.setLayoutParams(layoutParams2);
        }
    }

    public void setTopButtonsTranslationY(float f) {
        this.h.setTranslationY(f);
        this.f.setTranslationY(f);
    }

    public void setTopGradientVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.c.setVisibility(i);
    }

    public void setTopPanelVisible(boolean z) {
        int i;
        int i2 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.e.setVisibility(i);
        if (z) {
            i2 = 0;
        }
        this.c.setVisibility(i2);
    }

    @Override
    public final void updateColors() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.co9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
