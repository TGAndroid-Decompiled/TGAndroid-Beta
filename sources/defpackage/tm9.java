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
public final class tm9 extends FrameLayout implements tue {
    public final LinearLayout H;
    public final ImageView I;
    public final wj3 J;
    public final nve K;
    public final FrameLayout L;
    public final d79 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final vk9 S;
    public final vk9 T;
    public final vk9 U;
    public final vk9 V;
    public final vk9 W;
    public final jt2 a;
    public final ArrayList a0;
    public final wue b;
    public final ArrayList b0;
    public final View c;
    public final ArrayList c0;
    public final View d;
    public boolean d0;
    public final FrameLayout e;
    public int e0;
    public final ImageView f;
    public int f0;
    public boolean g0;
    public final LinearLayout h;
    public final GradientDrawable h0;
    public final GradientDrawable i0;
    public final ArrayList j0;
    public final ArrayList k0;
    public final ArrayList l0;
    public final ArrayList m0;
    public final ImageView n;
    public final ArrayList n0;
    public int o0;
    public boolean p0;
    public int q0;
    public final ImageView r;
    public boolean r0;
    public final FrameLayout s;
    public final FrameLayout w;
    public final LinearLayout x;
    public final jz1 y;

    public tm9(Context context, final jt2 jt2Var) {
        super(context);
        int i;
        int i2;
        this.O = Integer.MAX_VALUE;
        this.a0 = new ArrayList();
        this.b0 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.c0 = arrayList;
        this.e0 = -1;
        this.f0 = 0;
        this.j0 = new ArrayList();
        this.k0 = new ArrayList();
        this.l0 = new ArrayList();
        this.m0 = new ArrayList();
        this.n0 = new ArrayList();
        this.a = jt2Var;
        wue wueVar = ((b82) jt2Var.b).c;
        this.b = wueVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = ave.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{ave.u0(i3, wueVar), ave.q1(0.0f, ave.u0(i3, wueVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, g2i.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{ave.q1(0.0f, ave.u0(i3, wueVar)), ave.u0(i3, wueVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, g2i.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, g2i.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = ave.Hl;
        int u0 = ave.u0(i4, wueVar);
        int u02 = ave.u0(i4, wueVar);
        int i5 = ave.c6;
        rq9 X = ave.X(u0, ave.s(u02, ave.u0(i5, wueVar)), pm.M(22.0f), pm.M(22.0f));
        f(imageView, i4, X);
        imageView.setBackground(new yk9(X));
        int i6 = ave.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        bwe.s(imageView, i6, wueVar, mode);
        u8i.a(imageView);
        imageView.setContentDescription(rf6.M0(2131754874, null));
        imageView.setOnClickListener(new u20(jt2Var, (byte) 15));
        frameLayout.addView(imageView, g2i.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable Z = ave.Z(pm.M(22.0f), ave.u0(i4, wueVar));
        f(linearLayout, i4, Z);
        linearLayout.setBackground(new yk9(Z));
        frameLayout.addView(linearLayout, g2i.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231608);
        imageView2.setScaleType(scaleType);
        rq9 d0 = ave.d0(ave.u0(i5, wueVar), 1, -1);
        xve M = bwe.M(i5);
        imageView2.setBackground(d0);
        bwe.j(imageView2, d0, null, M, wueVar);
        bwe.s(imageView2, i6, wueVar, mode);
        u8i.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, g2i.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231591);
        imageView3.setScaleType(scaleType);
        rq9 d02 = ave.d0(ave.u0(i5, wueVar), 1, -1);
        xve M2 = bwe.M(i5);
        imageView3.setBackground(d02);
        bwe.j(imageView3, d02, null, M2, wueVar);
        bwe.s(imageView3, i6, wueVar, mode);
        u8i.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, g2i.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, g2i.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, g2i.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout3.addView(linearLayout2, g2i.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new sd(context));
        imageView4.setScaleType(scaleType);
        bwe.s(imageView4, i6, wueVar, mode);
        rq9 X2 = ave.X(ave.u0(i4, wueVar), ave.s(ave.u0(i4, wueVar), ave.u0(i5, wueVar)), pm.M(22.0f), pm.M(22.0f));
        f(imageView4, i4, X2);
        imageView4.setBackground(new yk9(X2));
        linearLayout2.addView(imageView4, g2i.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        u8i.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable Z2 = ave.Z(pm.M(22.0f), ave.u0(i3, wueVar));
        f(frameLayout5, i3, Z2);
        frameLayout5.setBackground(new yk9(Z2));
        frameLayout4.addView(frameLayout5, g2i.e(-2, 44, 81));
        ob4 ob4Var = new ob4(context, (byte) 2);
        ob4Var.setClipToOutline(true);
        ob4Var.setOutlineProvider(new jk((byte) 14));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        ob4Var.addView(linearLayout3);
        frameLayout5.addView(ob4Var, g2i.c(-1.0f, -1));
        jz1 jz1Var = new jz1(context, 24);
        this.y = jz1Var;
        jz1Var.setPadding(pm.M(7.0f), pm.M(7.0f), pm.M(7.0f), pm.M(7.0f));
        bwe.s(jz1Var, i6, wueVar, mode);
        rq9 X3 = ave.X(ave.u0(i3, wueVar), ave.u0(i5, wueVar), pm.M(20.0f), pm.M(20.0f));
        xve M3 = bwe.M(i3);
        xve M4 = bwe.M(i5);
        jz1Var.setBackground(X3);
        bwe.j(jz1Var, X3, M3, M4, wueVar);
        jz1Var.j(hz1.e, false);
        linearLayout3.addView(jz1Var, g2i.r(38, 38, 16));
        u8i.a(jz1Var);
        jz1Var.setContentDescription("Emoji");
        jz1Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        a(2131231605, 1, false);
        a(2131231577, 2, true);
        a(2131231594, 4, true);
        a(2131231579, 7, true);
        ImageView imageView5 = new ImageView(context);
        this.I = imageView5;
        imageView5.setImageResource(2131232520);
        imageView5.setScaleType(scaleType);
        bwe.s(imageView5, i6, wueVar, mode);
        rq9 X4 = ave.X(ave.u0(i3, wueVar), ave.u0(i5, wueVar), pm.M(20.0f), pm.M(20.0f));
        xve M5 = bwe.M(i3);
        xve M6 = bwe.M(i5);
        imageView5.setBackground(X4);
        bwe.j(imageView5, X4, M5, M6, wueVar);
        linearLayout3.addView(imageView5, g2i.t(38, 38, 16, 2, 0, 0, 0));
        u8i.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, g2i.l(1.0f, 0, 44));
        nve nveVar = new nve((byte) 15, context, this);
        this.K = nveVar;
        nveVar.setOrientation(0);
        nveVar.setClipToPadding(false);
        nveVar.setClipChildren(false);
        nveVar.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout2.addView(nveVar, g2i.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
        frameLayout2.addView(frameLayout6, g2i.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.M = imageView6;
        imageView6.f(2131624059, pm.M(16.0f), pm.M(16.0f), null);
        a79 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(ave.u0(i6, wueVar), mode));
        ShapeDrawable Z3 = ave.Z(pm.M(22.0f), ave.u0(i4, wueVar));
        f(imageView6, i4, Z3);
        imageView6.setBackground(new yk9(Z3));
        frameLayout6.addView((View) imageView6, g2i.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable Z4 = ave.Z(pm.M(22.0f), ave.u0(i4, wueVar));
        f(frameLayout7, i4, Z4);
        frameLayout7.setBackground(new yk9(Z4));
        nveVar.addView(frameLayout7, g2i.c(44.0f, -2));
        sm9 sm9Var = new sm9(this, context, (byte) 0);
        sm9Var.setHorizontalScrollBarEnabled(false);
        sm9Var.setClipToOutline(true);
        sm9Var.setOutlineProvider(new jk((byte) 15));
        frameLayout7.addView(sm9Var, g2i.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        sm9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231208, 1, false);
        b(2131231210, 2, false);
        b(2131231216, 16, false);
        b(2131231215, 8, false);
        b(2131231214, 256, false);
        b(2131231561, 4, false);
        b(2131231592, 16384, true);
        b(2131231593, 32768, true);
        vk9 vk9Var = new vk9(2131231590, wueVar, context);
        this.W = vk9Var;
        vk9Var.c(i4);
        vk9Var.setContentDescription(rf6.M0(2131745971, null));
        vk9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(vk9Var, g2i.t(38, 38, 16, i, 0, 0, 0));
        vk9 vk9Var2 = new vk9(2131231558, wueVar, context);
        this.T = vk9Var2;
        vk9Var2.c(i4);
        vk9Var2.setContentDescription(rf6.M0(2131745539, null));
        vk9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(vk9Var2, g2i.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        ShapeDrawable Z5 = ave.Z(pm.M(22.0f), ave.u0(i4, wueVar));
        f(linearLayout5, i4, Z5);
        linearLayout5.setBackground(new yk9(Z5));
        nveVar.addView(linearLayout5, g2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        vk9 vk9Var3 = new vk9(2131231758, wueVar, context);
        this.S = vk9Var3;
        vk9Var3.c(i4);
        vk9Var3.setContentDescription(rf6.M0(2131751667, null));
        vk9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(vk9Var3, g2i.r(38, 38, 16));
        vk9 vk9Var4 = new vk9(2131232092, wueVar, context);
        this.U = vk9Var4;
        vk9Var4.c(i4);
        vk9Var4.setContentDescription(rf6.M0(2131754857, null));
        vk9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(vk9Var4, g2i.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        ShapeDrawable Z6 = ave.Z(pm.M(22.0f), ave.u0(i4, wueVar));
        f(linearLayout6, i4, Z6);
        linearLayout6.setBackground(new yk9(Z6));
        nveVar.addView(linearLayout6, g2i.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        vk9 vk9Var5 = new vk9(2131231579, wueVar, context);
        this.V = vk9Var5;
        vk9Var5.c(i4);
        vk9Var5.d();
        arrayList.add(vk9Var5);
        vk9Var5.setContentDescription(rf6.M0(2131754859, null));
        vk9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(vk9Var5, g2i.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        ShapeDrawable Z7 = ave.Z(pm.M(22.0f), ave.u0(i4, wueVar));
        f(linearLayout7, i4, Z7);
        linearLayout7.setBackground(new yk9(Z7));
        nveVar.addView(linearLayout7, 0, g2i.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        vk9 vk9Var6 = new vk9(2131231502, wueVar, context);
        vk9Var6.setImageDrawable(new sd(context));
        vk9Var6.c(i4);
        vk9Var6.setContentDescription(rf6.M0(2131755003, null));
        vk9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(vk9Var6, g2i.r(38, 38, 16));
        wj3 wj3Var = new wj3(this, context, wueVar);
        this.J = wj3Var;
        int i7 = ave.Je;
        ShapeDrawable Z8 = ave.Z(pm.M(22.0f), ave.u0(i7, wueVar));
        f(wj3Var, i7, Z8);
        wj3Var.setBackground(new yk9(Z8));
        u8i.a(wj3Var);
        linearLayout2.addView(wj3Var, g2i.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        wj3Var.setContentDescription("Send");
        wj3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                jt2 jt2Var2 = jt2Var;
                switch (b) {
                    case 0:
                        b82 b82Var = (b82) jt2Var2.b;
                        b82Var.N.c5();
                        b82Var.t0();
                        return;
                    case 1:
                        ((b82) jt2Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((b82) jt2Var2.b).N.j4();
                        return;
                    case 3:
                        ((b82) jt2Var2.b).N.g4();
                        return;
                    case 4:
                        ((b82) jt2Var2.b).N.k4();
                        return;
                    case 5:
                        b82 b82Var2 = (b82) jt2Var2.b;
                        fm9 l2 = b82Var2.N.l2();
                        if (l2 != null) {
                            trc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(b82Var2.getContext(), b82Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new af2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((b82) jt2Var2.b).W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        dl9 dl9Var = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var != null) {
                            dl9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        dl9 dl9Var2 = ((b82) jt2Var2.b).N.U3;
                        if (dl9Var2 != null) {
                            dl9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = (b82) jt2Var2.b;
                        new dj9(b82Var3.M, b82Var3.c, new af2(jt2Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        ((b82) jt2Var2.b).q0();
                        return;
                    default:
                        b82 b82Var4 = (b82) jt2Var2.b;
                        b82Var4.N.m4 = null;
                        b82Var4.k0(90, 0);
                        return;
                }
            }
        });
        wj3Var.setOnLongClickListener(new lu(jt2Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.H;
        vk9 vk9Var = new vk9(i, this.b, linearLayout.getContext());
        vk9Var.c(ave.X5);
        if (z) {
            vk9Var.d();
            this.c0.add(vk9Var);
        }
        vk9Var.setTag(Integer.valueOf(i2));
        vk9Var.setContentDescription(zk9.k0(i2));
        vk9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(vk9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(vk9Var, g2i.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        vk9 vk9Var = new vk9(i, this.b, getContext());
        vk9Var.c(ave.Hl);
        if (z) {
            vk9Var.d();
            this.c0.add(vk9Var);
        }
        vk9Var.setTag(Integer.valueOf(i2));
        vk9Var.setContentDescription(zk9.m0(i2));
        vk9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ((b82) tm9.this.a.b).N.h4(i2);
            }
        });
        this.b0.add(vk9Var);
        LinearLayout linearLayout = this.N;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(vk9Var, g2i.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vk9 vk9Var = (vk9) obj;
            int intValue = ((Integer) vk9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            vk9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                vk9Var.setEnabled(z5);
            }
        }
        vk9 vk9Var2 = this.S;
        vk9Var2.setSelected(z);
        vk9 vk9Var3 = this.U;
        vk9Var3.setSelected(z2);
        vk9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        vk9Var3.setEnabled(z3);
        this.V.setEnabled(z3);
    }

    public final void d(int i, int i2) {
        boolean z;
        ArrayList arrayList = this.a0;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            vk9 vk9Var = (vk9) obj;
            if (i == ((Integer) vk9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            vk9Var.setSelected(z);
            if (z && i2 != 0) {
                vk9Var.e(i2);
            } else {
                vk9Var.a();
            }
        }
    }

    public final void e(boolean z, boolean z2) {
        float f;
        int i;
        if (this.g0 != z || !z2) {
            this.g0 = z;
            if (z) {
                f = 1.15f;
            } else {
                f = 1.0f;
            }
            d79 d79Var = this.M;
            if (z2) {
                d79Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(t43.h).start();
            } else {
                d79Var.animate().cancel();
                d79Var.setScaleX(f);
                d79Var.setScaleY(f);
            }
            if (z) {
                i = ave.k7;
            } else {
                i = ave.A6;
            }
            d79Var.setColorFilter(new PorterDuffColorFilter(ave.u0(i, this.b), PorterDuff.Mode.SRC_IN));
            a79 animatedDrawable = d79Var.getAnimatedDrawable();
            if (animatedDrawable != null) {
                if (z) {
                    if (animatedDrawable.e0 > 34) {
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
        this.j0.add(view);
        this.k0.add(drawable);
        this.l0.add(Integer.valueOf(i));
        wue wueVar = this.b;
        this.m0.add(Integer.valueOf(ave.u0(i, wueVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = ave.s(ave.u0(i, wueVar), ave.u0(ave.c6, wueVar));
        } else {
            i2 = 0;
        }
        this.n0.add(Integer.valueOf(i2));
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
        if (this.e0 == i) {
            return;
        }
        this.e0 = i;
        FrameLayout frameLayout = this.L;
        int i4 = 0;
        LinearLayout linearLayout = this.x;
        nve nveVar = this.K;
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
                M3 = pm.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new Runnable(this) {
                public final tm9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    tm9 tm9Var = this.b;
                    switch (b) {
                        case 0:
                            if (tm9Var.e0 != 0) {
                                tm9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (tm9Var.e0 != 1) {
                                tm9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (tm9Var.e0 != 2) {
                                tm9Var.L.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            nveVar.setVisibility(0);
            ViewPropertyAnimator animate2 = nveVar.animate();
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
                M4 = pm.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(t43Var).withEndAction(new Runnable(this) {
                public final tm9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    tm9 tm9Var = this.b;
                    switch (b) {
                        case 0:
                            if (tm9Var.e0 != 0) {
                                tm9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (tm9Var.e0 != 1) {
                                tm9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (tm9Var.e0 != 2) {
                                tm9Var.L.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(t43Var).withEndAction(new Runnable(this) {
                public final tm9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    tm9 tm9Var = this.b;
                    switch (b) {
                        case 0:
                            if (tm9Var.e0 != 0) {
                                tm9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (tm9Var.e0 != 1) {
                                tm9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (tm9Var.e0 != 2) {
                                tm9Var.L.setVisibility(8);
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
            M = pm.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        nveVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        nveVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        nveVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        nveVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = pm.M(30.0f);
        }
        nveVar.setTranslationY(M2);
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
        return this.I;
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

    public bz1 getSendButton() {
        return this.J;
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
        hz1 hz1Var;
        String str;
        if (z) {
            hz1Var = hz1.d;
        } else {
            hz1Var = hz1.e;
        }
        jz1 jz1Var = this.y;
        jz1Var.j(hz1Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        jz1Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vk9) obj).setPremiumLocked(z);
        }
    }

    public void setQuoteState(boolean z) {
        this.W.setSelected(z);
    }

    public void setSelectedBlockType(int i) {
        d(i, 0);
    }

    public void setSendEditing(boolean z) {
        int i;
        if (z) {
            i = 2131231511;
        } else {
            i = 2131232725;
        }
        this.J.setResourceId(i);
    }

    public void setSendEnabled(boolean z) {
        float f;
        wj3 wj3Var = this.J;
        if (wj3Var.isEnabled() == z) {
            return;
        }
        wj3Var.setEnabled(z);
        ViewPropertyAnimator animate = wj3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        qp8.t(animate, f, 150L);
    }

    public void setSendLoading(boolean z) {
        if (this.d0 == z) {
            return;
        }
        this.d0 = z;
        this.J.invalidate();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tm9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
