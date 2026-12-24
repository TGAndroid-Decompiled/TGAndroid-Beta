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
public final class mt9 extends FrameLayout implements h0c {
    public final LinearLayout E;
    public final ImageView F;
    public final xk3 G;
    public final d1c H;
    public final FrameLayout I;
    public final fd9 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final or9 P;
    public final or9 Q;
    public final or9 R;
    public final or9 S;
    public final or9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final h92 a;
    public boolean a0;
    public final k0c b;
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
    public final i02 y;

    public mt9(Context context, final h92 h92Var) {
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
        this.a = h92Var;
        k0c k0cVar = h92Var.a.c;
        this.b = k0cVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = p0c.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{p0c.u0(i3, k0cVar), p0c.p1(0.0f, p0c.u0(i3, k0cVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, n6f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{p0c.p1(0.0f, p0c.u0(i3, k0cVar)), p0c.u0(i3, k0cVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, n6f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, n6f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231248);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = p0c.Hl;
        int u0 = p0c.u0(i4, k0cVar);
        int u02 = p0c.u0(i4, k0cVar);
        int i5 = p0c.c6;
        tx9 X = p0c.X(u0, p0c.s(u02, p0c.u0(i5, k0cVar)), bm.M(22.0f), bm.M(22.0f));
        f(imageView, i4, X);
        imageView.setBackground(new rr9(X));
        int i6 = p0c.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        r1c.s(imageView, i6, k0cVar, mode);
        bdf.a(imageView);
        imageView.setContentDescription(wi6.M0(2131754874, null));
        imageView.setOnClickListener(new f20(h92Var, (byte) 15));
        frameLayout.addView(imageView, n6f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable Z = p0c.Z(bm.M(22.0f), p0c.u0(i4, k0cVar));
        f(linearLayout, i4, Z);
        linearLayout.setBackground(new rr9(Z));
        frameLayout.addView(linearLayout, n6f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231607);
        imageView2.setScaleType(scaleType);
        tx9 d0 = p0c.d0(p0c.u0(i5, k0cVar), 1, -1);
        n1c M = r1c.M(i5);
        imageView2.setBackground(d0);
        r1c.j(imageView2, d0, null, M, k0cVar);
        r1c.s(imageView2, i6, k0cVar, mode);
        bdf.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, n6f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231590);
        imageView3.setScaleType(scaleType);
        tx9 d02 = p0c.d0(p0c.u0(i5, k0cVar), 1, -1);
        n1c M2 = r1c.M(i5);
        imageView3.setBackground(d02);
        r1c.j(imageView3, d02, null, M2, k0cVar);
        r1c.s(imageView3, i6, k0cVar, mode);
        bdf.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, n6f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, n6f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, n6f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout3.addView(linearLayout2, n6f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new sc(context));
        imageView4.setScaleType(scaleType);
        r1c.s(imageView4, i6, k0cVar, mode);
        tx9 X2 = p0c.X(p0c.u0(i4, k0cVar), p0c.s(p0c.u0(i4, k0cVar), p0c.u0(i5, k0cVar)), bm.M(22.0f), bm.M(22.0f));
        f(imageView4, i4, X2);
        imageView4.setBackground(new rr9(X2));
        linearLayout2.addView(imageView4, n6f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        bdf.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable Z2 = p0c.Z(bm.M(22.0f), p0c.u0(i3, k0cVar));
        f(frameLayout5, i3, Z2);
        frameLayout5.setBackground(new rr9(Z2));
        frameLayout4.addView(frameLayout5, n6f.e(-2, 44, 81));
        tc4 tc4Var = new tc4(context, (byte) 2);
        tc4Var.setClipToOutline(true);
        tc4Var.setOutlineProvider(new sj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        tc4Var.addView(linearLayout3);
        frameLayout5.addView(tc4Var, n6f.c(-1.0f, -1));
        i02 i02Var = new i02(context, 24);
        this.y = i02Var;
        i02Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        r1c.s(i02Var, i6, k0cVar, mode);
        tx9 X3 = p0c.X(p0c.u0(i3, k0cVar), p0c.u0(i5, k0cVar), bm.M(20.0f), bm.M(20.0f));
        n1c M3 = r1c.M(i3);
        n1c M4 = r1c.M(i5);
        i02Var.setBackground(X3);
        r1c.j(i02Var, X3, M3, M4, k0cVar);
        i02Var.j(g02.e, false);
        linearLayout3.addView(i02Var, n6f.r(38, 38, 16));
        bdf.a(i02Var);
        i02Var.setContentDescription("Emoji");
        i02Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        a(2131231604, 1, false);
        a(2131231576, 2, true);
        a(2131231593, 4, true);
        a(2131231578, 7, true);
        ImageView imageView5 = new ImageView(context);
        this.F = imageView5;
        imageView5.setImageResource(2131232519);
        imageView5.setScaleType(scaleType);
        r1c.s(imageView5, i6, k0cVar, mode);
        tx9 X4 = p0c.X(p0c.u0(i3, k0cVar), p0c.u0(i5, k0cVar), bm.M(20.0f), bm.M(20.0f));
        n1c M5 = r1c.M(i3);
        n1c M6 = r1c.M(i5);
        imageView5.setBackground(X4);
        r1c.j(imageView5, X4, M5, M6, k0cVar);
        linearLayout3.addView(imageView5, n6f.t(38, 38, 16, 2, 0, 0, 0));
        bdf.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, n6f.l(1.0f, 0, 44));
        d1c d1cVar = new d1c((byte) 13, context, this);
        this.H = d1cVar;
        d1cVar.setOrientation(0);
        d1cVar.setClipToPadding(false);
        d1cVar.setClipChildren(false);
        d1cVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(d1cVar, n6f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(frameLayout6, n6f.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.J = imageView6;
        imageView6.f(2131624045, bm.M(16.0f), bm.M(16.0f), null);
        cd9 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(p0c.u0(i6, k0cVar), mode));
        ShapeDrawable Z3 = p0c.Z(bm.M(22.0f), p0c.u0(i4, k0cVar));
        f(imageView6, i4, Z3);
        imageView6.setBackground(new rr9(Z3));
        frameLayout6.addView((View) imageView6, n6f.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable Z4 = p0c.Z(bm.M(22.0f), p0c.u0(i4, k0cVar));
        f(frameLayout7, i4, Z4);
        frameLayout7.setBackground(new rr9(Z4));
        d1cVar.addView(frameLayout7, n6f.c(44.0f, -2));
        lt9 lt9Var = new lt9(this, context, (byte) 0);
        lt9Var.setHorizontalScrollBarEnabled(false);
        lt9Var.setClipToOutline(true);
        lt9Var.setOutlineProvider(new sj((byte) 16));
        frameLayout7.addView(lt9Var, n6f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        lt9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231207, 1, false);
        b(2131231209, 2, false);
        b(2131231215, 16, false);
        b(2131231214, 8, false);
        b(2131231213, 256, false);
        b(2131231560, 4, false);
        b(2131231591, 16384, true);
        b(2131231592, 32768, true);
        or9 or9Var = new or9(2131231589, k0cVar, context);
        this.T = or9Var;
        or9Var.c(i4);
        or9Var.setContentDescription(wi6.M0(2131746032, null));
        or9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(or9Var, n6f.t(38, 38, 16, i, 0, 0, 0));
        or9 or9Var2 = new or9(2131231557, k0cVar, context);
        this.Q = or9Var2;
        or9Var2.c(i4);
        or9Var2.setContentDescription(wi6.M0(2131745600, null));
        or9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(or9Var2, n6f.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        ShapeDrawable Z5 = p0c.Z(bm.M(22.0f), p0c.u0(i4, k0cVar));
        f(linearLayout5, i4, Z5);
        linearLayout5.setBackground(new rr9(Z5));
        d1cVar.addView(linearLayout5, n6f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        or9 or9Var3 = new or9(2131231757, k0cVar, context);
        this.P = or9Var3;
        or9Var3.c(i4);
        or9Var3.setContentDescription(wi6.M0(2131751700, null));
        or9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(or9Var3, n6f.r(38, 38, 16));
        or9 or9Var4 = new or9(2131232091, k0cVar, context);
        this.R = or9Var4;
        or9Var4.c(i4);
        or9Var4.setContentDescription(wi6.M0(2131754857, null));
        or9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(or9Var4, n6f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        ShapeDrawable Z6 = p0c.Z(bm.M(22.0f), p0c.u0(i4, k0cVar));
        f(linearLayout6, i4, Z6);
        linearLayout6.setBackground(new rr9(Z6));
        d1cVar.addView(linearLayout6, n6f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        or9 or9Var5 = new or9(2131231578, k0cVar, context);
        this.S = or9Var5;
        or9Var5.c(i4);
        or9Var5.d();
        arrayList.add(or9Var5);
        or9Var5.setContentDescription(wi6.M0(2131754859, null));
        or9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(or9Var5, n6f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        ShapeDrawable Z7 = p0c.Z(bm.M(22.0f), p0c.u0(i4, k0cVar));
        f(linearLayout7, i4, Z7);
        linearLayout7.setBackground(new rr9(Z7));
        d1cVar.addView(linearLayout7, 0, n6f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        or9 or9Var6 = new or9(2131231501, k0cVar, context);
        or9Var6.setImageDrawable(new sc(context));
        or9Var6.c(i4);
        or9Var6.setContentDescription(wi6.M0(2131755003, null));
        or9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(or9Var6, n6f.r(38, 38, 16));
        xk3 xk3Var = new xk3(this, context, k0cVar);
        this.G = xk3Var;
        int i7 = p0c.Je;
        ShapeDrawable Z8 = p0c.Z(bm.M(22.0f), p0c.u0(i7, k0cVar));
        f(xk3Var, i7, Z8);
        xk3Var.setBackground(new rr9(Z8));
        bdf.a(xk3Var);
        linearLayout2.addView(xk3Var, n6f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        xk3Var.setContentDescription("Send");
        xk3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                h92 h92Var2 = h92Var;
                switch (b) {
                    case 0:
                        l92 l92Var = h92Var2.a;
                        l92Var.K.b5();
                        l92Var.u0();
                        return;
                    case 1:
                        h92Var2.a.K.h4(view3);
                        return;
                    case 2:
                        h92Var2.a.K.i4();
                        return;
                    case 3:
                        h92Var2.a.K.f4();
                        return;
                    case 4:
                        h92Var2.a.K.j4();
                        return;
                    case 5:
                        l92 l92Var2 = h92Var2.a;
                        ys9 k2 = l92Var2.K.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(l92Var2.getContext(), l92Var2.c);
                                b1Var.k1(a);
                                b1Var.b2 = new ah2(k2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        h92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        wr9 wr9Var = h92Var2.a.K.R3;
                        if (wr9Var != null) {
                            wr9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        wr9 wr9Var2 = h92Var2.a.K.R3;
                        if (wr9Var2 != null) {
                            wr9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        l92 l92Var3 = h92Var2.a;
                        new pp9(l92Var3.J, l92Var3.c, new ah2(h92Var2, (byte) 22), l92Var3.getContext()).show();
                        return;
                    case 10:
                        h92Var2.a.r0();
                        return;
                    default:
                        l92 l92Var4 = h92Var2.a;
                        l92Var4.K.j4 = null;
                        l92Var4.k0(90, 0);
                        return;
                }
            }
        });
        xk3Var.setOnLongClickListener(new yt(h92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.E;
        or9 or9Var = new or9(i, this.b, linearLayout.getContext());
        or9Var.c(p0c.X5);
        if (z) {
            or9Var.d();
            this.W.add(or9Var);
        }
        or9Var.setTag(Integer.valueOf(i2));
        or9Var.setContentDescription(sr9.d0(i2));
        or9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.U.add(or9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(or9Var, n6f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        or9 or9Var = new or9(i, this.b, getContext());
        or9Var.c(p0c.Hl);
        if (z) {
            or9Var.d();
            this.W.add(or9Var);
        }
        or9Var.setTag(Integer.valueOf(i2));
        or9Var.setContentDescription(sr9.f0(i2));
        or9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                mt9.this.a.a.K.g4(i2);
            }
        });
        this.V.add(or9Var);
        LinearLayout linearLayout = this.K;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(or9Var, n6f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            or9 or9Var = (or9) obj;
            int intValue = ((Integer) or9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            or9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                or9Var.setEnabled(z5);
            }
        }
        or9 or9Var2 = this.P;
        or9Var2.setSelected(z);
        or9 or9Var3 = this.R;
        or9Var3.setSelected(z2);
        or9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        or9Var3.setEnabled(z3);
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
            or9 or9Var = (or9) obj;
            if (i == ((Integer) or9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            or9Var.setSelected(z);
            if (z && i2 != 0) {
                or9Var.e(i2);
            } else {
                or9Var.a();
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
            fd9 fd9Var = this.J;
            if (z2) {
                fd9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(a73.h).start();
            } else {
                fd9Var.animate().cancel();
                fd9Var.setScaleX(f);
                fd9Var.setScaleY(f);
            }
            if (z) {
                i = p0c.k7;
            } else {
                i = p0c.A6;
            }
            fd9Var.setColorFilter(new PorterDuffColorFilter(p0c.u0(i, this.b), PorterDuff.Mode.SRC_IN));
            cd9 animatedDrawable = fd9Var.getAnimatedDrawable();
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
        k0c k0cVar = this.b;
        this.j0.add(Integer.valueOf(p0c.u0(i, k0cVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = p0c.s(p0c.u0(i, k0cVar), p0c.u0(p0c.c6, k0cVar));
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
        d1c d1cVar = this.H;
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
                M3 = bm.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            a73 a73Var = a73.h;
            duration.setInterpolator(a73Var).withEndAction(new Runnable(this) {
                public final mt9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    mt9 mt9Var = this.b;
                    switch (b) {
                        case 0:
                            if (mt9Var.b0 != 0) {
                                mt9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (mt9Var.b0 != 1) {
                                mt9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (mt9Var.b0 != 2) {
                                mt9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            d1cVar.setVisibility(0);
            ViewPropertyAnimator animate2 = d1cVar.animate();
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
                M4 = bm.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(a73Var).withEndAction(new Runnable(this) {
                public final mt9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    mt9 mt9Var = this.b;
                    switch (b) {
                        case 0:
                            if (mt9Var.b0 != 0) {
                                mt9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (mt9Var.b0 != 1) {
                                mt9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (mt9Var.b0 != 2) {
                                mt9Var.I.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(a73Var).withEndAction(new Runnable(this) {
                public final mt9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    mt9 mt9Var = this.b;
                    switch (b) {
                        case 0:
                            if (mt9Var.b0 != 0) {
                                mt9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (mt9Var.b0 != 1) {
                                mt9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (mt9Var.b0 != 2) {
                                mt9Var.I.setVisibility(8);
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
            M = bm.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        d1cVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        d1cVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        d1cVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        d1cVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(30.0f);
        }
        d1cVar.setTranslationY(M2);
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

    public b02 getSendButton() {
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
        g02 g02Var;
        String str;
        if (z) {
            g02Var = g02.d;
        } else {
            g02Var = g02.e;
        }
        i02 i02Var = this.y;
        i02Var.j(g02Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        i02Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((or9) obj).setPremiumLocked(z);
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
            i = 2131231510;
        } else {
            i = 2131232724;
        }
        this.G.setResourceId(i);
    }

    public void setSendEnabled(boolean z) {
        float f;
        xk3 xk3Var = this.G;
        if (xk3Var.isEnabled() == z) {
            return;
        }
        xk3Var.setEnabled(z);
        ViewPropertyAnimator animate = xk3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        vu8.t(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mt9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
