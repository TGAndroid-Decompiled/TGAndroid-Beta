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
public final class or9 extends FrameLayout implements vxb {
    public final LinearLayout E;
    public final ImageView F;
    public final yk3 G;
    public final qyb H;
    public final FrameLayout I;
    public final gb9 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final pp9 P;
    public final pp9 Q;
    public final pp9 R;
    public final pp9 S;
    public final pp9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final m92 a;
    public boolean a0;
    public final yxb b;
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
    public final p02 y;

    public or9(Context context, final m92 m92Var) {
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
        this.a = m92Var;
        yxb yxbVar = m92Var.a.c;
        this.b = yxbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = cyb.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{cyb.u0(i3, yxbVar), cyb.p1(0.0f, cyb.u0(i3, yxbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, h3f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{cyb.p1(0.0f, cyb.u0(i3, yxbVar)), cyb.u0(i3, yxbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, h3f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, h3f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = cyb.Hl;
        int u0 = cyb.u0(i4, yxbVar);
        int u02 = cyb.u0(i4, yxbVar);
        int i5 = cyb.c6;
        wv9 W = cyb.W(u0, cyb.s(u02, cyb.u0(i5, yxbVar)), bm.M(22.0f), bm.M(22.0f));
        f(imageView, i4, W);
        imageView.setBackground(new sp9(W));
        int i6 = cyb.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        ezb.s(imageView, i6, yxbVar, mode);
        r9f.a(imageView);
        imageView.setContentDescription(hi6.M0(2131754874, null));
        imageView.setOnClickListener(new f20(m92Var, (byte) 14));
        frameLayout.addView(imageView, h3f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable Y = cyb.Y(bm.M(22.0f), cyb.u0(i4, yxbVar));
        f(linearLayout, i4, Y);
        linearLayout.setBackground(new sp9(Y));
        frameLayout.addView(linearLayout, h3f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231605);
        imageView2.setScaleType(scaleType);
        wv9 c0 = cyb.c0(cyb.u0(i5, yxbVar), 1, -1);
        azb M = ezb.M(i5);
        imageView2.setBackground(c0);
        ezb.j(imageView2, c0, null, M, yxbVar);
        ezb.s(imageView2, i6, yxbVar, mode);
        r9f.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, h3f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231588);
        imageView3.setScaleType(scaleType);
        wv9 c02 = cyb.c0(cyb.u0(i5, yxbVar), 1, -1);
        azb M2 = ezb.M(i5);
        imageView3.setBackground(c02);
        ezb.j(imageView3, c02, null, M2, yxbVar);
        ezb.s(imageView3, i6, yxbVar, mode);
        r9f.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, h3f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, h3f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, h3f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout3.addView(linearLayout2, h3f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new sc(context));
        imageView4.setScaleType(scaleType);
        ezb.s(imageView4, i6, yxbVar, mode);
        wv9 W2 = cyb.W(cyb.u0(i4, yxbVar), cyb.s(cyb.u0(i4, yxbVar), cyb.u0(i5, yxbVar)), bm.M(22.0f), bm.M(22.0f));
        f(imageView4, i4, W2);
        imageView4.setBackground(new sp9(W2));
        linearLayout2.addView(imageView4, h3f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        r9f.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable Y2 = cyb.Y(bm.M(22.0f), cyb.u0(i3, yxbVar));
        f(frameLayout5, i3, Y2);
        frameLayout5.setBackground(new sp9(Y2));
        frameLayout4.addView(frameLayout5, h3f.e(-2, 44, 81));
        vc4 vc4Var = new vc4(context, (byte) 2);
        vc4Var.setClipToOutline(true);
        vc4Var.setOutlineProvider(new sj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        vc4Var.addView(linearLayout3);
        frameLayout5.addView(vc4Var, h3f.c(-1.0f, -1));
        p02 p02Var = new p02(context, 24);
        this.y = p02Var;
        p02Var.setPadding(bm.M(7.0f), bm.M(7.0f), bm.M(7.0f), bm.M(7.0f));
        ezb.s(p02Var, i6, yxbVar, mode);
        wv9 W3 = cyb.W(cyb.u0(i3, yxbVar), cyb.u0(i5, yxbVar), bm.M(20.0f), bm.M(20.0f));
        azb M3 = ezb.M(i3);
        azb M4 = ezb.M(i5);
        p02Var.setBackground(W3);
        ezb.j(p02Var, W3, M3, M4, yxbVar);
        p02Var.j(n02.e, false);
        linearLayout3.addView(p02Var, h3f.r(38, 38, 16));
        r9f.a(p02Var);
        p02Var.setContentDescription("Emoji");
        p02Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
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
        imageView5.setImageResource(2131232515);
        imageView5.setScaleType(scaleType);
        ezb.s(imageView5, i6, yxbVar, mode);
        wv9 W4 = cyb.W(cyb.u0(i3, yxbVar), cyb.u0(i5, yxbVar), bm.M(20.0f), bm.M(20.0f));
        azb M5 = ezb.M(i3);
        azb M6 = ezb.M(i5);
        imageView5.setBackground(W4);
        ezb.j(imageView5, W4, M5, M6, yxbVar);
        linearLayout3.addView(imageView5, h3f.t(38, 38, 16, 2, 0, 0, 0));
        r9f.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, h3f.l(1.0f, 0, 44));
        qyb qybVar = new qyb((byte) 13, context, this);
        this.H = qybVar;
        qybVar.setOrientation(0);
        qybVar.setClipToPadding(false);
        qybVar.setClipChildren(false);
        qybVar.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(qybVar, h3f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(bm.M(8.0f), bm.M(8.0f), bm.M(8.0f), bm.M(8.0f));
        frameLayout2.addView(frameLayout6, h3f.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.J = imageView6;
        imageView6.f(2131624044, bm.M(16.0f), bm.M(16.0f), null);
        db9 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(cyb.u0(i6, yxbVar), mode));
        ShapeDrawable Y3 = cyb.Y(bm.M(22.0f), cyb.u0(i4, yxbVar));
        f(imageView6, i4, Y3);
        imageView6.setBackground(new sp9(Y3));
        frameLayout6.addView((View) imageView6, h3f.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable Y4 = cyb.Y(bm.M(22.0f), cyb.u0(i4, yxbVar));
        f(frameLayout7, i4, Y4);
        frameLayout7.setBackground(new sp9(Y4));
        qybVar.addView(frameLayout7, h3f.c(44.0f, -2));
        nr9 nr9Var = new nr9(this, context, (byte) 0);
        nr9Var.setHorizontalScrollBarEnabled(false);
        nr9Var.setClipToOutline(true);
        nr9Var.setOutlineProvider(new sj((byte) 16));
        frameLayout7.addView(nr9Var, h3f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        nr9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231205, 1, false);
        b(2131231207, 2, false);
        b(2131231213, 16, false);
        b(2131231212, 8, false);
        b(2131231211, 256, false);
        b(2131231558, 4, false);
        b(2131231589, 16384, true);
        b(2131231590, 32768, true);
        pp9 pp9Var = new pp9(2131231587, yxbVar, context);
        this.T = pp9Var;
        pp9Var.c(i4);
        pp9Var.setContentDescription(hi6.M0(2131746082, null));
        pp9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(pp9Var, h3f.t(38, 38, 16, i, 0, 0, 0));
        pp9 pp9Var2 = new pp9(2131231555, yxbVar, context);
        this.Q = pp9Var2;
        pp9Var2.c(i4);
        pp9Var2.setContentDescription(hi6.M0(2131745650, null));
        pp9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(pp9Var2, h3f.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        ShapeDrawable Y5 = cyb.Y(bm.M(22.0f), cyb.u0(i4, yxbVar));
        f(linearLayout5, i4, Y5);
        linearLayout5.setBackground(new sp9(Y5));
        qybVar.addView(linearLayout5, h3f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        pp9 pp9Var3 = new pp9(2131231753, yxbVar, context);
        this.P = pp9Var3;
        pp9Var3.c(i4);
        pp9Var3.setContentDescription(hi6.M0(2131751703, null));
        pp9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(pp9Var3, h3f.r(38, 38, 16));
        pp9 pp9Var4 = new pp9(2131232087, yxbVar, context);
        this.R = pp9Var4;
        pp9Var4.c(i4);
        pp9Var4.setContentDescription(hi6.M0(2131754857, null));
        pp9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(pp9Var4, h3f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        ShapeDrawable Y6 = cyb.Y(bm.M(22.0f), cyb.u0(i4, yxbVar));
        f(linearLayout6, i4, Y6);
        linearLayout6.setBackground(new sp9(Y6));
        qybVar.addView(linearLayout6, h3f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        pp9 pp9Var5 = new pp9(2131231576, yxbVar, context);
        this.S = pp9Var5;
        pp9Var5.c(i4);
        pp9Var5.d();
        arrayList.add(pp9Var5);
        pp9Var5.setContentDescription(hi6.M0(2131754859, null));
        pp9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(pp9Var5, h3f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        ShapeDrawable Y7 = cyb.Y(bm.M(22.0f), cyb.u0(i4, yxbVar));
        f(linearLayout7, i4, Y7);
        linearLayout7.setBackground(new sp9(Y7));
        qybVar.addView(linearLayout7, 0, h3f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        pp9 pp9Var6 = new pp9(2131231499, yxbVar, context);
        pp9Var6.setImageDrawable(new sc(context));
        pp9Var6.c(i4);
        pp9Var6.setContentDescription(hi6.M0(2131755003, null));
        pp9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(pp9Var6, h3f.r(38, 38, 16));
        yk3 yk3Var = new yk3(this, context, yxbVar);
        this.G = yk3Var;
        int i7 = cyb.Je;
        ShapeDrawable Y8 = cyb.Y(bm.M(22.0f), cyb.u0(i7, yxbVar));
        f(yk3Var, i7, Y8);
        yk3Var.setBackground(new sp9(Y8));
        r9f.a(yk3Var);
        linearLayout2.addView(yk3Var, h3f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        yk3Var.setContentDescription("Send");
        yk3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.u0();
                        return;
                    case 1:
                        m92Var2.a.K.g4(view3);
                        return;
                    case 2:
                        m92Var2.a.K.h4();
                        return;
                    case 3:
                        m92Var2.a.K.e4();
                        return;
                    case 4:
                        m92Var2.a.K.i4();
                        return;
                    case 5:
                        q92 q92Var2 = m92Var2.a;
                        ar9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new ah2(j2, (byte) 21);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.X(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xp9 xp9Var = m92Var2.a.K.S3;
                        if (xp9Var != null) {
                            xp9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xp9 xp9Var2 = m92Var2.a.K.S3;
                        if (xp9Var2 != null) {
                            xp9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new qn9(q92Var3.J, q92Var3.c, new ah2(m92Var2, (byte) 22), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.r0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.l0(90, 0);
                        return;
                }
            }
        });
        yk3Var.setOnLongClickListener(new yt(m92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.E;
        pp9 pp9Var = new pp9(i, this.b, linearLayout.getContext());
        pp9Var.c(cyb.X5);
        if (z) {
            pp9Var.d();
            this.W.add(pp9Var);
        }
        pp9Var.setTag(Integer.valueOf(i2));
        pp9Var.setContentDescription(tp9.e0(i2));
        pp9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.U.add(pp9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(pp9Var, h3f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        pp9 pp9Var = new pp9(i, this.b, getContext());
        pp9Var.c(cyb.Hl);
        if (z) {
            pp9Var.d();
            this.W.add(pp9Var);
        }
        pp9Var.setTag(Integer.valueOf(i2));
        pp9Var.setContentDescription(tp9.g0(i2));
        pp9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                or9.this.a.a.K.f4(i2);
            }
        });
        this.V.add(pp9Var);
        LinearLayout linearLayout = this.K;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(pp9Var, h3f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            pp9 pp9Var = (pp9) obj;
            int intValue = ((Integer) pp9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            pp9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                pp9Var.setEnabled(z5);
            }
        }
        pp9 pp9Var2 = this.P;
        pp9Var2.setSelected(z);
        pp9 pp9Var3 = this.R;
        pp9Var3.setSelected(z2);
        pp9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        pp9Var3.setEnabled(z3);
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
            pp9 pp9Var = (pp9) obj;
            if (i == ((Integer) pp9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            pp9Var.setSelected(z);
            if (z && i2 != 0) {
                pp9Var.e(i2);
            } else {
                pp9Var.a();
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
            gb9 gb9Var = this.J;
            if (z2) {
                gb9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(f73.h).start();
            } else {
                gb9Var.animate().cancel();
                gb9Var.setScaleX(f);
                gb9Var.setScaleY(f);
            }
            if (z) {
                i = cyb.k7;
            } else {
                i = cyb.A6;
            }
            gb9Var.setColorFilter(new PorterDuffColorFilter(cyb.u0(i, this.b), PorterDuff.Mode.SRC_IN));
            db9 animatedDrawable = gb9Var.getAnimatedDrawable();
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
        yxb yxbVar = this.b;
        this.j0.add(Integer.valueOf(cyb.u0(i, yxbVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = cyb.s(cyb.u0(i, yxbVar), cyb.u0(cyb.c6, yxbVar));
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
        qyb qybVar = this.H;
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
            f73 f73Var = f73.h;
            duration.setInterpolator(f73Var).withEndAction(new Runnable(this) {
                public final or9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    or9 or9Var = this.b;
                    switch (b) {
                        case 0:
                            if (or9Var.b0 != 0) {
                                or9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (or9Var.b0 != 1) {
                                or9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (or9Var.b0 != 2) {
                                or9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            qybVar.setVisibility(0);
            ViewPropertyAnimator animate2 = qybVar.animate();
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
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(f73Var).withEndAction(new Runnable(this) {
                public final or9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    or9 or9Var = this.b;
                    switch (b) {
                        case 0:
                            if (or9Var.b0 != 0) {
                                or9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (or9Var.b0 != 1) {
                                or9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (or9Var.b0 != 2) {
                                or9Var.I.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(f73Var).withEndAction(new Runnable(this) {
                public final or9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    or9 or9Var = this.b;
                    switch (b) {
                        case 0:
                            if (or9Var.b0 != 0) {
                                or9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (or9Var.b0 != 1) {
                                or9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (or9Var.b0 != 2) {
                                or9Var.I.setVisibility(8);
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
        qybVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        qybVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        qybVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        qybVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = bm.M(30.0f);
        }
        qybVar.setTranslationY(M2);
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

    public i02 getSendButton() {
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
        n02 n02Var;
        String str;
        if (z) {
            n02Var = n02.d;
        } else {
            n02Var = n02.e;
        }
        p02 p02Var = this.y;
        p02Var.j(n02Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        p02Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pp9) obj).setPremiumLocked(z);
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
            i = 2131232720;
        }
        this.G.setResourceId(i);
    }

    public void setSendEnabled(boolean z) {
        float f;
        yk3 yk3Var = this.G;
        if (yk3Var.isEnabled() == z) {
            return;
        }
        yk3Var.setEnabled(z);
        ViewPropertyAnimator animate = yk3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        ct8.t(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.or9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
