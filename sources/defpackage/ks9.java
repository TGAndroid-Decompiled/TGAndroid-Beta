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
public final class ks9 extends FrameLayout implements rle {
    public final LinearLayout H;
    public final ImageView I;
    public final ml3 J;
    public final mme K;
    public final FrameLayout L;
    public final lc9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final mq9 S;
    public final mq9 T;
    public final mq9 U;
    public final mq9 V;
    public final mq9 W;
    public final kq6 a;
    public final ArrayList a0;
    public final ule b;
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
    public final n02 y;

    public ks9(Context context, final kq6 kq6Var) {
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
        this.a = kq6Var;
        ule uleVar = ((i92) kq6Var.b).c;
        this.b = uleVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = yle.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{yle.u0(i3, uleVar), yle.q1(0.0f, yle.u0(i3, uleVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, euh.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{yle.q1(0.0f, yle.u0(i3, uleVar)), yle.u0(i3, uleVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, euh.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, euh.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = yle.Hl;
        int u0 = yle.u0(i4, uleVar);
        int u02 = yle.u0(i4, uleVar);
        int i5 = yle.c6;
        qw9 X = yle.X(u0, yle.s(u02, yle.u0(i5, uleVar)), nm.M(22.0f), nm.M(22.0f));
        f(imageView, i4, X);
        imageView.setBackground(new pq9(X));
        int i6 = yle.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ane.s(imageView, i6, uleVar, mode);
        u0i.a(imageView);
        imageView.setContentDescription(fj6.M0(2131754874, null));
        imageView.setOnClickListener(new z20(kq6Var, (byte) 15));
        frameLayout.addView(imageView, euh.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable Z = yle.Z(nm.M(22.0f), yle.u0(i4, uleVar));
        f(linearLayout, i4, Z);
        linearLayout.setBackground(new pq9(Z));
        frameLayout.addView(linearLayout, euh.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231608);
        imageView2.setScaleType(scaleType);
        qw9 d0 = yle.d0(yle.u0(i5, uleVar), 1, -1);
        wme M = ane.M(i5);
        imageView2.setBackground(d0);
        ane.j(imageView2, d0, null, M, uleVar);
        ane.s(imageView2, i6, uleVar, mode);
        u0i.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, euh.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231591);
        imageView3.setScaleType(scaleType);
        qw9 d02 = yle.d0(yle.u0(i5, uleVar), 1, -1);
        wme M2 = ane.M(i5);
        imageView3.setBackground(d02);
        ane.j(imageView3, d02, null, M2, uleVar);
        ane.s(imageView3, i6, uleVar, mode);
        u0i.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, euh.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, euh.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, euh.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout3.addView(linearLayout2, euh.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new qd(context));
        imageView4.setScaleType(scaleType);
        ane.s(imageView4, i6, uleVar, mode);
        qw9 X2 = yle.X(yle.u0(i4, uleVar), yle.s(yle.u0(i4, uleVar), yle.u0(i5, uleVar)), nm.M(22.0f), nm.M(22.0f));
        f(imageView4, i4, X2);
        imageView4.setBackground(new pq9(X2));
        linearLayout2.addView(imageView4, euh.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        u0i.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable Z2 = yle.Z(nm.M(22.0f), yle.u0(i3, uleVar));
        f(frameLayout5, i3, Z2);
        frameLayout5.setBackground(new pq9(Z2));
        frameLayout4.addView(frameLayout5, euh.e(-2, 44, 81));
        pd4 pd4Var = new pd4(context, (byte) 2);
        pd4Var.setClipToOutline(true);
        pd4Var.setOutlineProvider(new hk((byte) 14));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        pd4Var.addView(linearLayout3);
        frameLayout5.addView(pd4Var, euh.c(-1.0f, -1));
        n02 n02Var = new n02(context, 24);
        this.y = n02Var;
        n02Var.setPadding(nm.M(7.0f), nm.M(7.0f), nm.M(7.0f), nm.M(7.0f));
        ane.s(n02Var, i6, uleVar, mode);
        qw9 X3 = yle.X(yle.u0(i3, uleVar), yle.u0(i5, uleVar), nm.M(20.0f), nm.M(20.0f));
        wme M3 = ane.M(i3);
        wme M4 = ane.M(i5);
        n02Var.setBackground(X3);
        ane.j(n02Var, X3, M3, M4, uleVar);
        n02Var.j(l02.e, false);
        linearLayout3.addView(n02Var, euh.r(38, 38, 16));
        u0i.a(n02Var);
        n02Var.setContentDescription("Emoji");
        n02Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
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
        ane.s(imageView5, i6, uleVar, mode);
        qw9 X4 = yle.X(yle.u0(i3, uleVar), yle.u0(i5, uleVar), nm.M(20.0f), nm.M(20.0f));
        wme M5 = ane.M(i3);
        wme M6 = ane.M(i5);
        imageView5.setBackground(X4);
        ane.j(imageView5, X4, M5, M6, uleVar);
        linearLayout3.addView(imageView5, euh.t(38, 38, 16, 2, 0, 0, 0));
        u0i.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, euh.l(1.0f, 0, 44));
        mme mmeVar = new mme((byte) 15, context, this);
        this.K = mmeVar;
        mmeVar.setOrientation(0);
        mmeVar.setClipToPadding(false);
        mmeVar.setClipChildren(false);
        mmeVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout2.addView(mmeVar, euh.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
        frameLayout2.addView(frameLayout6, euh.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.M = imageView6;
        imageView6.f(2131624059, nm.M(16.0f), nm.M(16.0f), null);
        ic9 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(yle.u0(i6, uleVar), mode));
        ShapeDrawable Z3 = yle.Z(nm.M(22.0f), yle.u0(i4, uleVar));
        f(imageView6, i4, Z3);
        imageView6.setBackground(new pq9(Z3));
        frameLayout6.addView((View) imageView6, euh.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable Z4 = yle.Z(nm.M(22.0f), yle.u0(i4, uleVar));
        f(frameLayout7, i4, Z4);
        frameLayout7.setBackground(new pq9(Z4));
        mmeVar.addView(frameLayout7, euh.c(44.0f, -2));
        js9 js9Var = new js9(this, context, (byte) 0);
        js9Var.setHorizontalScrollBarEnabled(false);
        js9Var.setClipToOutline(true);
        js9Var.setOutlineProvider(new hk((byte) 15));
        frameLayout7.addView(js9Var, euh.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        js9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231208, 1, false);
        b(2131231210, 2, false);
        b(2131231216, 16, false);
        b(2131231215, 8, false);
        b(2131231214, 256, false);
        b(2131231561, 4, false);
        b(2131231592, 16384, true);
        b(2131231593, 32768, true);
        mq9 mq9Var = new mq9(2131231590, uleVar, context);
        this.W = mq9Var;
        mq9Var.c(i4);
        mq9Var.setContentDescription(fj6.M0(2131745971, null));
        mq9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(mq9Var, euh.t(38, 38, 16, i, 0, 0, 0));
        mq9 mq9Var2 = new mq9(2131231558, uleVar, context);
        this.T = mq9Var2;
        mq9Var2.c(i4);
        mq9Var2.setContentDescription(fj6.M0(2131745539, null));
        mq9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(mq9Var2, euh.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        ShapeDrawable Z5 = yle.Z(nm.M(22.0f), yle.u0(i4, uleVar));
        f(linearLayout5, i4, Z5);
        linearLayout5.setBackground(new pq9(Z5));
        mmeVar.addView(linearLayout5, euh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mq9 mq9Var3 = new mq9(2131231758, uleVar, context);
        this.S = mq9Var3;
        mq9Var3.c(i4);
        mq9Var3.setContentDescription(fj6.M0(2131751667, null));
        mq9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(mq9Var3, euh.r(38, 38, 16));
        mq9 mq9Var4 = new mq9(2131232092, uleVar, context);
        this.U = mq9Var4;
        mq9Var4.c(i4);
        mq9Var4.setContentDescription(fj6.M0(2131754857, null));
        mq9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(mq9Var4, euh.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        ShapeDrawable Z6 = yle.Z(nm.M(22.0f), yle.u0(i4, uleVar));
        f(linearLayout6, i4, Z6);
        linearLayout6.setBackground(new pq9(Z6));
        mmeVar.addView(linearLayout6, euh.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mq9 mq9Var5 = new mq9(2131231579, uleVar, context);
        this.V = mq9Var5;
        mq9Var5.c(i4);
        mq9Var5.d();
        arrayList.add(mq9Var5);
        mq9Var5.setContentDescription(fj6.M0(2131754859, null));
        mq9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(mq9Var5, euh.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        ShapeDrawable Z7 = yle.Z(nm.M(22.0f), yle.u0(i4, uleVar));
        f(linearLayout7, i4, Z7);
        linearLayout7.setBackground(new pq9(Z7));
        mmeVar.addView(linearLayout7, 0, euh.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        mq9 mq9Var6 = new mq9(2131231502, uleVar, context);
        mq9Var6.setImageDrawable(new qd(context));
        mq9Var6.c(i4);
        mq9Var6.setContentDescription(fj6.M0(2131755003, null));
        mq9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(mq9Var6, euh.r(38, 38, 16));
        ml3 ml3Var = new ml3(this, context, uleVar);
        this.J = ml3Var;
        int i7 = yle.Je;
        ShapeDrawable Z8 = yle.Z(nm.M(22.0f), yle.u0(i7, uleVar));
        f(ml3Var, i7, Z8);
        ml3Var.setBackground(new pq9(Z8));
        u0i.a(ml3Var);
        linearLayout2.addView(ml3Var, euh.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        ml3Var.setContentDescription("Send");
        ml3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kq6 kq6Var2 = kq6Var;
                switch (b) {
                    case 0:
                        i92 i92Var = (i92) kq6Var2.b;
                        i92Var.N.c5();
                        i92Var.u0();
                        return;
                    case 1:
                        ((i92) kq6Var2.b).N.i4(view3);
                        return;
                    case 2:
                        ((i92) kq6Var2.b).N.j4();
                        return;
                    case 3:
                        ((i92) kq6Var2.b).N.g4();
                        return;
                    case 4:
                        ((i92) kq6Var2.b).N.k4();
                        return;
                    case 5:
                        i92 i92Var2 = (i92) kq6Var2.b;
                        wr9 l2 = i92Var2.N.l2();
                        if (l2 != null) {
                            qoc a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(i92Var2.getContext(), i92Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new ng2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        ((i92) kq6Var2.b).X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uq9 uq9Var = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var != null) {
                            uq9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uq9 uq9Var2 = ((i92) kq6Var2.b).N.U3;
                        if (uq9Var2 != null) {
                            uq9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        i92 i92Var3 = (i92) kq6Var2.b;
                        new qo9(i92Var3.M, i92Var3.c, new ng2(kq6Var2, (byte) 21), i92Var3.getContext()).show();
                        return;
                    case 10:
                        ((i92) kq6Var2.b).r0();
                        return;
                    default:
                        i92 i92Var4 = (i92) kq6Var2.b;
                        i92Var4.N.m4 = null;
                        i92Var4.l0(90, 0);
                        return;
                }
            }
        });
        ml3Var.setOnLongClickListener(new ku(kq6Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.H;
        mq9 mq9Var = new mq9(i, this.b, linearLayout.getContext());
        mq9Var.c(yle.X5);
        if (z) {
            mq9Var.d();
            this.c0.add(mq9Var);
        }
        mq9Var.setTag(Integer.valueOf(i2));
        mq9Var.setContentDescription(qq9.l0(i2));
        mq9Var.setOnClickListener(new jb(this, i2, (byte) 6));
        this.a0.add(mq9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(mq9Var, euh.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        mq9 mq9Var = new mq9(i, this.b, getContext());
        mq9Var.c(yle.Hl);
        if (z) {
            mq9Var.d();
            this.c0.add(mq9Var);
        }
        mq9Var.setTag(Integer.valueOf(i2));
        mq9Var.setContentDescription(qq9.n0(i2));
        mq9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ((i92) ks9.this.a.b).N.h4(i2);
            }
        });
        this.b0.add(mq9Var);
        LinearLayout linearLayout = this.N;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(mq9Var, euh.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mq9 mq9Var = (mq9) obj;
            int intValue = ((Integer) mq9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            mq9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                mq9Var.setEnabled(z5);
            }
        }
        mq9 mq9Var2 = this.S;
        mq9Var2.setSelected(z);
        mq9 mq9Var3 = this.U;
        mq9Var3.setSelected(z2);
        mq9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        mq9Var3.setEnabled(z3);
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
            mq9 mq9Var = (mq9) obj;
            if (i == ((Integer) mq9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            mq9Var.setSelected(z);
            if (z && i2 != 0) {
                mq9Var.e(i2);
            } else {
                mq9Var.a();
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
            lc9 lc9Var = this.M;
            if (z2) {
                lc9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(i63.h).start();
            } else {
                lc9Var.animate().cancel();
                lc9Var.setScaleX(f);
                lc9Var.setScaleY(f);
            }
            if (z) {
                i = yle.k7;
            } else {
                i = yle.A6;
            }
            lc9Var.setColorFilter(new PorterDuffColorFilter(yle.u0(i, this.b), PorterDuff.Mode.SRC_IN));
            ic9 animatedDrawable = lc9Var.getAnimatedDrawable();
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
        ule uleVar = this.b;
        this.m0.add(Integer.valueOf(yle.u0(i, uleVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = yle.s(yle.u0(i, uleVar), yle.u0(yle.c6, uleVar));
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
        mme mmeVar = this.K;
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
                M3 = nm.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            i63 i63Var = i63.h;
            duration.setInterpolator(i63Var).withEndAction(new Runnable(this) {
                public final ks9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ks9 ks9Var = this.b;
                    switch (b) {
                        case 0:
                            if (ks9Var.e0 != 0) {
                                ks9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (ks9Var.e0 != 1) {
                                ks9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (ks9Var.e0 != 2) {
                                ks9Var.L.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            mmeVar.setVisibility(0);
            ViewPropertyAnimator animate2 = mmeVar.animate();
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
                M4 = nm.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(i63Var).withEndAction(new Runnable(this) {
                public final ks9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ks9 ks9Var = this.b;
                    switch (b) {
                        case 0:
                            if (ks9Var.e0 != 0) {
                                ks9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (ks9Var.e0 != 1) {
                                ks9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (ks9Var.e0 != 2) {
                                ks9Var.L.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(i63Var).withEndAction(new Runnable(this) {
                public final ks9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ks9 ks9Var = this.b;
                    switch (b) {
                        case 0:
                            if (ks9Var.e0 != 0) {
                                ks9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (ks9Var.e0 != 1) {
                                ks9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (ks9Var.e0 != 2) {
                                ks9Var.L.setVisibility(8);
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
            M = nm.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        mmeVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        mmeVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        mmeVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        mmeVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = nm.M(30.0f);
        }
        mmeVar.setTranslationY(M2);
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

    public f02 getSendButton() {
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
        l02 l02Var;
        String str;
        if (z) {
            l02Var = l02.d;
        } else {
            l02Var = l02.e;
        }
        n02 n02Var = this.y;
        n02Var.j(l02Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        n02Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mq9) obj).setPremiumLocked(z);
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
        ml3 ml3Var = this.J;
        if (ml3Var.isEnabled() == z) {
            return;
        }
        ml3Var.setEnabled(z);
        ViewPropertyAnimator animate = ml3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        nu8.t(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ks9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
