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
public final class hq9 extends FrameLayout implements bwb {
    public final LinearLayout E;
    public final ImageView F;
    public final kk3 G;
    public final xwb H;
    public final FrameLayout I;
    public final ca9 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final go9 P;
    public final go9 Q;
    public final go9 R;
    public final go9 S;
    public final go9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final m92 a;
    public boolean a0;
    public final ewb b;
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

    public hq9(Context context, final m92 m92Var) {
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
        ewb ewbVar = m92Var.a.c;
        this.b = ewbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = jwb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{jwb.w0(i3, ewbVar), jwb.r1(0.0f, jwb.w0(i3, ewbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, b1f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{jwb.r1(0.0f, jwb.w0(i3, ewbVar)), jwb.w0(i3, ewbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, b1f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, b1f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = jwb.Nl;
        int w0 = jwb.w0(i4, ewbVar);
        int w02 = jwb.w0(i4, ewbVar);
        int i5 = jwb.i6;
        pg0 Z = jwb.Z(w0, jwb.v(w02, jwb.w0(i5, ewbVar)), am.M(22.0f), am.M(22.0f));
        f(imageView, i4, Z);
        imageView.setBackground(new jo9(Z));
        int i6 = jwb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        hxb.s(imageView, i6, ewbVar, mode);
        n7f.a(imageView);
        imageView.setContentDescription(jh6.M0(2131754874, null));
        imageView.setOnClickListener(new f20(m92Var, (byte) 14));
        frameLayout.addView(imageView, b1f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable b0 = jwb.b0(am.M(22.0f), jwb.w0(i4, ewbVar));
        f(linearLayout, i4, b0);
        linearLayout.setBackground(new jo9(b0));
        frameLayout.addView(linearLayout, b1f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231605);
        imageView2.setScaleType(scaleType);
        pg0 f0 = jwb.f0(jwb.w0(i5, ewbVar), 1, -1);
        dxb M = hxb.M(i5);
        imageView2.setBackground(f0);
        hxb.j(imageView2, f0, null, M, ewbVar);
        hxb.s(imageView2, i6, ewbVar, mode);
        n7f.a(imageView2);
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
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, b1f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231588);
        imageView3.setScaleType(scaleType);
        pg0 f02 = jwb.f0(jwb.w0(i5, ewbVar), 1, -1);
        dxb M2 = hxb.M(i5);
        imageView3.setBackground(f02);
        hxb.j(imageView3, f02, null, M2, ewbVar);
        hxb.s(imageView3, i6, ewbVar, mode);
        n7f.a(imageView3);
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
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, b1f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, b1f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, b1f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        frameLayout3.addView(linearLayout2, b1f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new rc(context));
        imageView4.setScaleType(scaleType);
        hxb.s(imageView4, i6, ewbVar, mode);
        pg0 Z2 = jwb.Z(jwb.w0(i4, ewbVar), jwb.v(jwb.w0(i4, ewbVar), jwb.w0(i5, ewbVar)), am.M(22.0f), am.M(22.0f));
        f(imageView4, i4, Z2);
        imageView4.setBackground(new jo9(Z2));
        linearLayout2.addView(imageView4, b1f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        n7f.a(imageView4);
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
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable b02 = jwb.b0(am.M(22.0f), jwb.w0(i3, ewbVar));
        f(frameLayout5, i3, b02);
        frameLayout5.setBackground(new jo9(b02));
        frameLayout4.addView(frameLayout5, b1f.e(-2, 44, 81));
        fc4 fc4Var = new fc4(context, (byte) 2);
        fc4Var.setClipToOutline(true);
        fc4Var.setOutlineProvider(new rj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        fc4Var.addView(linearLayout3);
        frameLayout5.addView(fc4Var, b1f.c(-1.0f, -1));
        p02 p02Var = new p02(context, 24);
        this.y = p02Var;
        p02Var.setPadding(am.M(7.0f), am.M(7.0f), am.M(7.0f), am.M(7.0f));
        hxb.s(p02Var, i6, ewbVar, mode);
        pg0 Z3 = jwb.Z(jwb.w0(i3, ewbVar), jwb.w0(i5, ewbVar), am.M(20.0f), am.M(20.0f));
        dxb M3 = hxb.M(i3);
        dxb M4 = hxb.M(i5);
        p02Var.setBackground(Z3);
        hxb.j(p02Var, Z3, M3, M4, ewbVar);
        p02Var.j(n02.e, false);
        linearLayout3.addView(p02Var, b1f.r(38, 38, 16));
        n7f.a(p02Var);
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
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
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
        hxb.s(imageView5, i6, ewbVar, mode);
        pg0 Z4 = jwb.Z(jwb.w0(i3, ewbVar), jwb.w0(i5, ewbVar), am.M(20.0f), am.M(20.0f));
        dxb M5 = hxb.M(i3);
        dxb M6 = hxb.M(i5);
        imageView5.setBackground(Z4);
        hxb.j(imageView5, Z4, M5, M6, ewbVar);
        linearLayout3.addView(imageView5, b1f.t(38, 38, 16, 2, 0, 0, 0));
        n7f.a(imageView5);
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
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, b1f.l(1.0f, 0, 44));
        xwb xwbVar = new xwb((byte) 13, context, this);
        this.H = xwbVar;
        xwbVar.setOrientation(0);
        xwbVar.setClipToPadding(false);
        xwbVar.setClipChildren(false);
        xwbVar.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        frameLayout2.addView(xwbVar, b1f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(am.M(8.0f), am.M(8.0f), am.M(8.0f), am.M(8.0f));
        frameLayout2.addView(frameLayout6, b1f.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.J = imageView6;
        imageView6.f(2131624044, am.M(16.0f), am.M(16.0f), null);
        z99 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(jwb.w0(i6, ewbVar), mode));
        ShapeDrawable b03 = jwb.b0(am.M(22.0f), jwb.w0(i4, ewbVar));
        f(imageView6, i4, b03);
        imageView6.setBackground(new jo9(b03));
        frameLayout6.addView((View) imageView6, b1f.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable b04 = jwb.b0(am.M(22.0f), jwb.w0(i4, ewbVar));
        f(frameLayout7, i4, b04);
        frameLayout7.setBackground(new jo9(b04));
        xwbVar.addView(frameLayout7, b1f.c(44.0f, -2));
        gq9 gq9Var = new gq9(this, context, (byte) 0);
        gq9Var.setHorizontalScrollBarEnabled(false);
        gq9Var.setClipToOutline(true);
        gq9Var.setOutlineProvider(new rj((byte) 16));
        frameLayout7.addView(gq9Var, b1f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        gq9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231205, 1, false);
        b(2131231207, 2, false);
        b(2131231213, 16, false);
        b(2131231212, 8, false);
        b(2131231211, 256, false);
        b(2131231558, 4, false);
        b(2131231589, 16384, true);
        b(2131231590, 32768, true);
        go9 go9Var = new go9(2131231587, ewbVar, context);
        this.T = go9Var;
        go9Var.c(i4);
        go9Var.setContentDescription(jh6.M0(2131746098, null));
        go9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(go9Var, b1f.t(38, 38, 16, i, 0, 0, 0));
        go9 go9Var2 = new go9(2131231555, ewbVar, context);
        this.Q = go9Var2;
        go9Var2.c(i4);
        go9Var2.setContentDescription(jh6.M0(2131745666, null));
        go9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(go9Var2, b1f.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        ShapeDrawable b05 = jwb.b0(am.M(22.0f), jwb.w0(i4, ewbVar));
        f(linearLayout5, i4, b05);
        linearLayout5.setBackground(new jo9(b05));
        xwbVar.addView(linearLayout5, b1f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        go9 go9Var3 = new go9(2131231753, ewbVar, context);
        this.P = go9Var3;
        go9Var3.c(i4);
        go9Var3.setContentDescription(jh6.M0(2131751703, null));
        go9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(go9Var3, b1f.r(38, 38, 16));
        go9 go9Var4 = new go9(2131232087, ewbVar, context);
        this.R = go9Var4;
        go9Var4.c(i4);
        go9Var4.setContentDescription(jh6.M0(2131754857, null));
        go9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(go9Var4, b1f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        ShapeDrawable b06 = jwb.b0(am.M(22.0f), jwb.w0(i4, ewbVar));
        f(linearLayout6, i4, b06);
        linearLayout6.setBackground(new jo9(b06));
        xwbVar.addView(linearLayout6, b1f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        go9 go9Var5 = new go9(2131231576, ewbVar, context);
        this.S = go9Var5;
        go9Var5.c(i4);
        go9Var5.d();
        arrayList.add(go9Var5);
        go9Var5.setContentDescription(jh6.M0(2131754859, null));
        go9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(go9Var5, b1f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(am.M(2.0f), 0, am.M(2.0f), 0);
        ShapeDrawable b07 = jwb.b0(am.M(22.0f), jwb.w0(i4, ewbVar));
        f(linearLayout7, i4, b07);
        linearLayout7.setBackground(new jo9(b07));
        xwbVar.addView(linearLayout7, 0, b1f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        go9 go9Var6 = new go9(2131231499, ewbVar, context);
        go9Var6.setImageDrawable(new rc(context));
        go9Var6.c(i4);
        go9Var6.setContentDescription(jh6.M0(2131755003, null));
        go9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(go9Var6, b1f.r(38, 38, 16));
        kk3 kk3Var = new kk3(this, context, ewbVar);
        this.G = kk3Var;
        int i7 = jwb.Pe;
        ShapeDrawable b08 = jwb.b0(am.M(22.0f), jwb.w0(i7, ewbVar));
        f(kk3Var, i7, b08);
        kk3Var.setBackground(new jo9(b08));
        n7f.a(kk3Var);
        linearLayout2.addView(kk3Var, b1f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        kk3Var.setContentDescription("Send");
        kk3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                m92 m92Var2 = m92Var;
                switch (b) {
                    case 0:
                        q92 q92Var = m92Var2.a;
                        q92Var.K.a5();
                        q92Var.t0();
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
                        tp9 j2 = q92Var2.K.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(q92Var2.getContext(), q92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new rg2(j2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        m92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        oo9 oo9Var = m92Var2.a.K.S3;
                        if (oo9Var != null) {
                            oo9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        oo9 oo9Var2 = m92Var2.a.K.S3;
                        if (oo9Var2 != null) {
                            oo9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        q92 q92Var3 = m92Var2.a;
                        new jm9(q92Var3.J, q92Var3.c, new rg2(m92Var2, (byte) 21), q92Var3.getContext()).show();
                        return;
                    case 10:
                        m92Var2.a.q0();
                        return;
                    default:
                        q92 q92Var4 = m92Var2.a;
                        q92Var4.K.k4 = null;
                        q92Var4.k0(90, 0);
                        return;
                }
            }
        });
        kk3Var.setOnLongClickListener(new xt(m92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.E;
        go9 go9Var = new go9(i, this.b, linearLayout.getContext());
        go9Var.c(jwb.d6);
        if (z) {
            go9Var.d();
            this.W.add(go9Var);
        }
        go9Var.setTag(Integer.valueOf(i2));
        go9Var.setContentDescription(ko9.e0(i2));
        go9Var.setOnClickListener(new kb(this, i2, (byte) 6));
        this.U.add(go9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(go9Var, b1f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        go9 go9Var = new go9(i, this.b, getContext());
        go9Var.c(jwb.Nl);
        if (z) {
            go9Var.d();
            this.W.add(go9Var);
        }
        go9Var.setTag(Integer.valueOf(i2));
        go9Var.setContentDescription(ko9.g0(i2));
        go9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                hq9.this.a.a.K.f4(i2);
            }
        });
        this.V.add(go9Var);
        LinearLayout linearLayout = this.K;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(go9Var, b1f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            go9 go9Var = (go9) obj;
            int intValue = ((Integer) go9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            go9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                go9Var.setEnabled(z5);
            }
        }
        go9 go9Var2 = this.P;
        go9Var2.setSelected(z);
        go9 go9Var3 = this.R;
        go9Var3.setSelected(z2);
        go9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        go9Var3.setEnabled(z3);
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
            go9 go9Var = (go9) obj;
            if (i == ((Integer) go9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            go9Var.setSelected(z);
            if (z && i2 != 0) {
                go9Var.e(i2);
            } else {
                go9Var.a();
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
            ca9 ca9Var = this.J;
            if (z2) {
                ca9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(r63.h).start();
            } else {
                ca9Var.animate().cancel();
                ca9Var.setScaleX(f);
                ca9Var.setScaleY(f);
            }
            if (z) {
                i = jwb.q7;
            } else {
                i = jwb.G6;
            }
            ca9Var.setColorFilter(new PorterDuffColorFilter(jwb.w0(i, this.b), PorterDuff.Mode.SRC_IN));
            z99 animatedDrawable = ca9Var.getAnimatedDrawable();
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
        ewb ewbVar = this.b;
        this.j0.add(Integer.valueOf(jwb.w0(i, ewbVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = jwb.v(jwb.w0(i, ewbVar), jwb.w0(jwb.i6, ewbVar));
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
        xwb xwbVar = this.H;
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
                M3 = am.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            r63 r63Var = r63.h;
            duration.setInterpolator(r63Var).withEndAction(new Runnable(this) {
                public final hq9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    hq9 hq9Var = this.b;
                    switch (b) {
                        case 0:
                            if (hq9Var.b0 != 0) {
                                hq9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (hq9Var.b0 != 1) {
                                hq9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (hq9Var.b0 != 2) {
                                hq9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            xwbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = xwbVar.animate();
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
                M4 = am.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(r63Var).withEndAction(new Runnable(this) {
                public final hq9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    hq9 hq9Var = this.b;
                    switch (b) {
                        case 0:
                            if (hq9Var.b0 != 0) {
                                hq9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (hq9Var.b0 != 1) {
                                hq9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (hq9Var.b0 != 2) {
                                hq9Var.I.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(r63Var).withEndAction(new Runnable(this) {
                public final hq9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    hq9 hq9Var = this.b;
                    switch (b) {
                        case 0:
                            if (hq9Var.b0 != 0) {
                                hq9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (hq9Var.b0 != 1) {
                                hq9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (hq9Var.b0 != 2) {
                                hq9Var.I.setVisibility(8);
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
            M = am.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        xwbVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        xwbVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        xwbVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        xwbVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = am.M(30.0f);
        }
        xwbVar.setTranslationY(M2);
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
            ((go9) obj).setPremiumLocked(z);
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
        kk3 kk3Var = this.G;
        if (kk3Var.isEnabled() == z) {
            return;
        }
        kk3Var.setEnabled(z);
        ViewPropertyAnimator animate = kk3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        zr8.s(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hq9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
