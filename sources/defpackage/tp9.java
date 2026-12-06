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
public final class tp9 extends FrameLayout implements kvb {
    public final LinearLayout E;
    public final ImageView F;
    public final hk3 G;
    public final gwb H;
    public final FrameLayout I;
    public final g99 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final un9 P;
    public final un9 Q;
    public final un9 R;
    public final un9 S;
    public final un9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final k92 a;
    public boolean a0;
    public final nvb b;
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
    public final o02 y;

    public tp9(Context context, final k92 k92Var) {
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
        this.a = k92Var;
        nvb nvbVar = k92Var.a.c;
        this.b = nvbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = svb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{svb.w0(i3, nvbVar), svb.r1(0.0f, svb.w0(i3, nvbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, n0f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{svb.r1(0.0f, svb.w0(i3, nvbVar)), svb.w0(i3, nvbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, n0f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, n0f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = svb.Nl;
        int w0 = svb.w0(i4, nvbVar);
        int w02 = svb.w0(i4, nvbVar);
        int i5 = svb.i6;
        kg0 Z = svb.Z(w0, svb.v(w02, svb.w0(i5, nvbVar)), ul.M(22.0f), ul.M(22.0f));
        f(imageView, i4, Z);
        imageView.setBackground(new xn9(Z));
        int i6 = svb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        qwb.s(imageView, i6, nvbVar, mode);
        b7f.a(imageView);
        imageView.setContentDescription(fg6.M0(2131754874, null));
        imageView.setOnClickListener(new b20(k92Var, (byte) 14));
        frameLayout.addView(imageView, n0f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable b0 = svb.b0(ul.M(22.0f), svb.w0(i4, nvbVar));
        f(linearLayout, i4, b0);
        linearLayout.setBackground(new xn9(b0));
        frameLayout.addView(linearLayout, n0f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231605);
        imageView2.setScaleType(scaleType);
        kg0 f0 = svb.f0(svb.w0(i5, nvbVar), 1, -1);
        mwb M = qwb.M(i5);
        imageView2.setBackground(f0);
        qwb.j(imageView2, f0, null, M, nvbVar);
        qwb.s(imageView2, i6, nvbVar, mode);
        b7f.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, n0f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231588);
        imageView3.setScaleType(scaleType);
        kg0 f02 = svb.f0(svb.w0(i5, nvbVar), 1, -1);
        mwb M2 = qwb.M(i5);
        imageView3.setBackground(f02);
        qwb.j(imageView3, f02, null, M2, nvbVar);
        qwb.s(imageView3, i6, nvbVar, mode);
        b7f.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, n0f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, n0f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, n0f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        frameLayout3.addView(linearLayout2, n0f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new rc(context));
        imageView4.setScaleType(scaleType);
        qwb.s(imageView4, i6, nvbVar, mode);
        kg0 Z2 = svb.Z(svb.w0(i4, nvbVar), svb.v(svb.w0(i4, nvbVar), svb.w0(i5, nvbVar)), ul.M(22.0f), ul.M(22.0f));
        f(imageView4, i4, Z2);
        imageView4.setBackground(new xn9(Z2));
        linearLayout2.addView(imageView4, n0f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        b7f.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable b02 = svb.b0(ul.M(22.0f), svb.w0(i3, nvbVar));
        f(frameLayout5, i3, b02);
        frameLayout5.setBackground(new xn9(b02));
        frameLayout4.addView(frameLayout5, n0f.e(-2, 44, 81));
        cc4 cc4Var = new cc4(context, (byte) 2);
        cc4Var.setClipToOutline(true);
        cc4Var.setOutlineProvider(new mj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        cc4Var.addView(linearLayout3);
        frameLayout5.addView(cc4Var, n0f.c(-1.0f, -1));
        o02 o02Var = new o02(context, 24);
        this.y = o02Var;
        o02Var.setPadding(ul.M(7.0f), ul.M(7.0f), ul.M(7.0f), ul.M(7.0f));
        qwb.s(o02Var, i6, nvbVar, mode);
        kg0 Z3 = svb.Z(svb.w0(i3, nvbVar), svb.w0(i5, nvbVar), ul.M(20.0f), ul.M(20.0f));
        mwb M3 = qwb.M(i3);
        mwb M4 = qwb.M(i5);
        o02Var.setBackground(Z3);
        qwb.j(o02Var, Z3, M3, M4, nvbVar);
        o02Var.j(m02.e, false);
        linearLayout3.addView(o02Var, n0f.r(38, 38, 16));
        b7f.a(o02Var);
        o02Var.setContentDescription("Emoji");
        o02Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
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
        imageView5.setImageResource(2131232513);
        imageView5.setScaleType(scaleType);
        qwb.s(imageView5, i6, nvbVar, mode);
        kg0 Z4 = svb.Z(svb.w0(i3, nvbVar), svb.w0(i5, nvbVar), ul.M(20.0f), ul.M(20.0f));
        mwb M5 = qwb.M(i3);
        mwb M6 = qwb.M(i5);
        imageView5.setBackground(Z4);
        qwb.j(imageView5, Z4, M5, M6, nvbVar);
        linearLayout3.addView(imageView5, n0f.t(38, 38, 16, 2, 0, 0, 0));
        b7f.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, n0f.l(1.0f, 0, 44));
        gwb gwbVar = new gwb((byte) 14, context, this);
        this.H = gwbVar;
        gwbVar.setOrientation(0);
        gwbVar.setClipToPadding(false);
        gwbVar.setClipChildren(false);
        gwbVar.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        frameLayout2.addView(gwbVar, n0f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
        frameLayout2.addView(frameLayout6, n0f.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.J = imageView6;
        imageView6.f(2131624044, ul.M(16.0f), ul.M(16.0f), null);
        d99 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(svb.w0(i6, nvbVar), mode));
        ShapeDrawable b03 = svb.b0(ul.M(22.0f), svb.w0(i4, nvbVar));
        f(imageView6, i4, b03);
        imageView6.setBackground(new xn9(b03));
        frameLayout6.addView((View) imageView6, n0f.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable b04 = svb.b0(ul.M(22.0f), svb.w0(i4, nvbVar));
        f(frameLayout7, i4, b04);
        frameLayout7.setBackground(new xn9(b04));
        gwbVar.addView(frameLayout7, n0f.c(44.0f, -2));
        sp9 sp9Var = new sp9(this, context, (byte) 0);
        sp9Var.setHorizontalScrollBarEnabled(false);
        sp9Var.setClipToOutline(true);
        sp9Var.setOutlineProvider(new mj((byte) 16));
        frameLayout7.addView(sp9Var, n0f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        sp9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231205, 1, false);
        b(2131231207, 2, false);
        b(2131231213, 16, false);
        b(2131231212, 8, false);
        b(2131231211, 256, false);
        b(2131231558, 4, false);
        b(2131231589, 16384, true);
        b(2131231590, 32768, true);
        un9 un9Var = new un9(2131231587, nvbVar, context);
        this.T = un9Var;
        un9Var.c(i4);
        un9Var.setContentDescription(fg6.M0(2131746115, null));
        un9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(un9Var, n0f.t(38, 38, 16, i, 0, 0, 0));
        un9 un9Var2 = new un9(2131231555, nvbVar, context);
        this.Q = un9Var2;
        un9Var2.c(i4);
        un9Var2.setContentDescription(fg6.M0(2131745683, null));
        un9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(un9Var2, n0f.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        ShapeDrawable b05 = svb.b0(ul.M(22.0f), svb.w0(i4, nvbVar));
        f(linearLayout5, i4, b05);
        linearLayout5.setBackground(new xn9(b05));
        gwbVar.addView(linearLayout5, n0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        un9 un9Var3 = new un9(2131231752, nvbVar, context);
        this.P = un9Var3;
        un9Var3.c(i4);
        un9Var3.setContentDescription(fg6.M0(2131751702, null));
        un9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(un9Var3, n0f.r(38, 38, 16));
        un9 un9Var4 = new un9(2131232085, nvbVar, context);
        this.R = un9Var4;
        un9Var4.c(i4);
        un9Var4.setContentDescription(fg6.M0(2131754857, null));
        un9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(un9Var4, n0f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        ShapeDrawable b06 = svb.b0(ul.M(22.0f), svb.w0(i4, nvbVar));
        f(linearLayout6, i4, b06);
        linearLayout6.setBackground(new xn9(b06));
        gwbVar.addView(linearLayout6, n0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        un9 un9Var5 = new un9(2131231576, nvbVar, context);
        this.S = un9Var5;
        un9Var5.c(i4);
        un9Var5.d();
        arrayList.add(un9Var5);
        un9Var5.setContentDescription(fg6.M0(2131754859, null));
        un9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(un9Var5, n0f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        ShapeDrawable b07 = svb.b0(ul.M(22.0f), svb.w0(i4, nvbVar));
        f(linearLayout7, i4, b07);
        linearLayout7.setBackground(new xn9(b07));
        gwbVar.addView(linearLayout7, 0, n0f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        un9 un9Var6 = new un9(2131231499, nvbVar, context);
        un9Var6.setImageDrawable(new rc(context));
        un9Var6.c(i4);
        un9Var6.setContentDescription(fg6.M0(2131755003, null));
        un9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(un9Var6, n0f.r(38, 38, 16));
        hk3 hk3Var = new hk3(this, context, nvbVar);
        this.G = hk3Var;
        int i7 = svb.Pe;
        ShapeDrawable b08 = svb.b0(ul.M(22.0f), svb.w0(i7, nvbVar));
        f(hk3Var, i7, b08);
        hk3Var.setBackground(new xn9(b08));
        b7f.a(hk3Var);
        linearLayout2.addView(hk3Var, n0f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        hk3Var.setContentDescription("Send");
        hk3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                k92 k92Var2 = k92Var;
                switch (b) {
                    case 0:
                        o92 o92Var = k92Var2.a;
                        o92Var.K.a5();
                        o92Var.t0();
                        return;
                    case 1:
                        k92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        k92Var2.a.K.h4();
                        return;
                    case 3:
                        k92Var2.a.K.e4();
                        return;
                    case 4:
                        k92Var2.a.K.i4();
                        return;
                    case 5:
                        o92 o92Var2 = k92Var2.a;
                        fp9 j2 = o92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(o92Var2.getContext(), o92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new og2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        k92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        co9 co9Var = k92Var2.a.K.S3;
                        if (co9Var != null) {
                            co9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        co9 co9Var2 = k92Var2.a.K.S3;
                        if (co9Var2 != null) {
                            co9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        o92 o92Var3 = k92Var2.a;
                        new xl9(o92Var3.J, o92Var3.c, new og2(k92Var2, (byte) 21), o92Var3.getContext()).show();
                        return;
                    case 10:
                        k92Var2.a.q0();
                        return;
                    default:
                        o92 o92Var4 = k92Var2.a;
                        o92Var4.K.k4 = null;
                        o92Var4.k0(90, 0);
                        return;
                }
            }
        });
        hk3Var.setOnLongClickListener(new rt(k92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.E;
        un9 un9Var = new un9(i, this.b, linearLayout.getContext());
        un9Var.c(svb.d6);
        if (z) {
            un9Var.d();
            this.W.add(un9Var);
        }
        un9Var.setTag(Integer.valueOf(i2));
        un9Var.setContentDescription(yn9.d0(i2));
        un9Var.setOnClickListener(new kb(this, i2, (byte) 6));
        this.U.add(un9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(un9Var, n0f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        un9 un9Var = new un9(i, this.b, getContext());
        un9Var.c(svb.Nl);
        if (z) {
            un9Var.d();
            this.W.add(un9Var);
        }
        un9Var.setTag(Integer.valueOf(i2));
        un9Var.setContentDescription(yn9.f0(i2));
        un9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                tp9.this.a.a.K.f4(i2);
            }
        });
        this.V.add(un9Var);
        LinearLayout linearLayout = this.K;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(un9Var, n0f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            un9 un9Var = (un9) obj;
            int intValue = ((Integer) un9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            un9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                un9Var.setEnabled(z5);
            }
        }
        un9 un9Var2 = this.P;
        un9Var2.setSelected(z);
        un9 un9Var3 = this.R;
        un9Var3.setSelected(z2);
        un9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        un9Var3.setEnabled(z3);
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
            un9 un9Var = (un9) obj;
            if (i == ((Integer) un9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            un9Var.setSelected(z);
            if (z && i2 != 0) {
                un9Var.e(i2);
            } else {
                un9Var.a();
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
            g99 g99Var = this.J;
            if (z2) {
                g99Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(n63.h).start();
            } else {
                g99Var.animate().cancel();
                g99Var.setScaleX(f);
                g99Var.setScaleY(f);
            }
            if (z) {
                i = svb.q7;
            } else {
                i = svb.G6;
            }
            g99Var.setColorFilter(new PorterDuffColorFilter(svb.w0(i, this.b), PorterDuff.Mode.SRC_IN));
            d99 animatedDrawable = g99Var.getAnimatedDrawable();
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
        nvb nvbVar = this.b;
        this.j0.add(Integer.valueOf(svb.w0(i, nvbVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = svb.v(svb.w0(i, nvbVar), svb.w0(svb.i6, nvbVar));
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
        gwb gwbVar = this.H;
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
                M3 = ul.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            n63 n63Var = n63.h;
            duration.setInterpolator(n63Var).withEndAction(new Runnable(this) {
                public final tp9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    tp9 tp9Var = this.b;
                    switch (b) {
                        case 0:
                            if (tp9Var.b0 != 0) {
                                tp9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (tp9Var.b0 != 1) {
                                tp9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (tp9Var.b0 != 2) {
                                tp9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            gwbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = gwbVar.animate();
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
                M4 = ul.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(n63Var).withEndAction(new Runnable(this) {
                public final tp9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    tp9 tp9Var = this.b;
                    switch (b) {
                        case 0:
                            if (tp9Var.b0 != 0) {
                                tp9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (tp9Var.b0 != 1) {
                                tp9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (tp9Var.b0 != 2) {
                                tp9Var.I.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(n63Var).withEndAction(new Runnable(this) {
                public final tp9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    tp9 tp9Var = this.b;
                    switch (b) {
                        case 0:
                            if (tp9Var.b0 != 0) {
                                tp9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (tp9Var.b0 != 1) {
                                tp9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (tp9Var.b0 != 2) {
                                tp9Var.I.setVisibility(8);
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
            M = ul.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        gwbVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        gwbVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        gwbVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        gwbVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = ul.M(30.0f);
        }
        gwbVar.setTranslationY(M2);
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

    public h02 getSendButton() {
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
        m02 m02Var;
        String str;
        if (z) {
            m02Var = m02.d;
        } else {
            m02Var = m02.e;
        }
        o02 o02Var = this.y;
        o02Var.j(m02Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        o02Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((un9) obj).setPremiumLocked(z);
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
            i = 2131232718;
        }
        this.G.setResourceId(i);
    }

    public void setSendEnabled(boolean z) {
        float f;
        hk3 hk3Var = this.G;
        if (hk3Var.isEnabled() == z) {
            return;
        }
        hk3Var.setEnabled(z);
        ViewPropertyAnimator animate = hk3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        er8.s(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tp9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
