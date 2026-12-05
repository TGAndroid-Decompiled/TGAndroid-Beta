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
public final class ip9 extends FrameLayout implements evb {
    public final LinearLayout E;
    public final ImageView F;
    public final bk3 G;
    public final zvb H;
    public final FrameLayout I;
    public final x89 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final jn9 P;
    public final jn9 Q;
    public final jn9 R;
    public final jn9 S;
    public final jn9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final f92 a;
    public boolean a0;
    public final hvb b;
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
    public final j02 y;

    public ip9(Context context, final f92 f92Var) {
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
        this.a = f92Var;
        hvb hvbVar = f92Var.a.c;
        this.b = hvbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = lvb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{lvb.v0(i3, hvbVar), lvb.p1(0.0f, lvb.v0(i3, hvbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, j0f.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{lvb.p1(0.0f, lvb.v0(i3, hvbVar)), lvb.v0(i3, hvbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, j0f.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, j0f.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = lvb.Pl;
        int v0 = lvb.v0(i4, hvbVar);
        int v02 = lvb.v0(i4, hvbVar);
        int i5 = lvb.i6;
        fg0 Z = lvb.Z(v0, lvb.v(v02, lvb.v0(i5, hvbVar)), pl.M(22.0f), pl.M(22.0f));
        f(imageView, i4, Z);
        imageView.setBackground(new mn9(Z));
        int i6 = lvb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        jwb.s(imageView, i6, hvbVar, mode);
        x6f.a(imageView);
        imageView.setContentDescription(ag6.M0(2131754874, null));
        imageView.setOnClickListener(new w10(f92Var, (byte) 14));
        frameLayout.addView(imageView, j0f.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable b0 = lvb.b0(pl.M(22.0f), lvb.v0(i4, hvbVar));
        f(linearLayout, i4, b0);
        linearLayout.setBackground(new mn9(b0));
        frameLayout.addView(linearLayout, j0f.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231605);
        imageView2.setScaleType(scaleType);
        fg0 f0 = lvb.f0(lvb.v0(i5, hvbVar), 1, -1);
        fwb M = jwb.M(i5);
        imageView2.setBackground(f0);
        jwb.j(imageView2, f0, null, M, hvbVar);
        jwb.s(imageView2, i6, hvbVar, mode);
        x6f.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, j0f.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231588);
        imageView3.setScaleType(scaleType);
        fg0 f02 = lvb.f0(lvb.v0(i5, hvbVar), 1, -1);
        fwb M2 = jwb.M(i5);
        imageView3.setBackground(f02);
        jwb.j(imageView3, f02, null, M2, hvbVar);
        jwb.s(imageView3, i6, hvbVar, mode);
        x6f.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, j0f.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, j0f.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, j0f.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout3.addView(linearLayout2, j0f.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new pc(context));
        imageView4.setScaleType(scaleType);
        jwb.s(imageView4, i6, hvbVar, mode);
        fg0 Z2 = lvb.Z(lvb.v0(i4, hvbVar), lvb.v(lvb.v0(i4, hvbVar), lvb.v0(i5, hvbVar)), pl.M(22.0f), pl.M(22.0f));
        f(imageView4, i4, Z2);
        imageView4.setBackground(new mn9(Z2));
        linearLayout2.addView(imageView4, j0f.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        x6f.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable b02 = lvb.b0(pl.M(22.0f), lvb.v0(i3, hvbVar));
        f(frameLayout5, i3, b02);
        frameLayout5.setBackground(new mn9(b02));
        frameLayout4.addView(frameLayout5, j0f.e(-2, 44, 81));
        yb4 yb4Var = new yb4(context, (byte) 2);
        yb4Var.setClipToOutline(true);
        yb4Var.setOutlineProvider(new gj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        yb4Var.addView(linearLayout3);
        frameLayout5.addView(yb4Var, j0f.c(-1.0f, -1));
        j02 j02Var = new j02(context, 24);
        this.y = j02Var;
        j02Var.setPadding(pl.M(7.0f), pl.M(7.0f), pl.M(7.0f), pl.M(7.0f));
        jwb.s(j02Var, i6, hvbVar, mode);
        fg0 Z3 = lvb.Z(lvb.v0(i3, hvbVar), lvb.v0(i5, hvbVar), pl.M(20.0f), pl.M(20.0f));
        fwb M3 = jwb.M(i3);
        fwb M4 = jwb.M(i5);
        j02Var.setBackground(Z3);
        jwb.j(j02Var, Z3, M3, M4, hvbVar);
        j02Var.j(h02.e, false);
        linearLayout3.addView(j02Var, j0f.r(38, 38, 16));
        x6f.a(j02Var);
        j02Var.setContentDescription("Emoji");
        j02Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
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
        jwb.s(imageView5, i6, hvbVar, mode);
        fg0 Z4 = lvb.Z(lvb.v0(i3, hvbVar), lvb.v0(i5, hvbVar), pl.M(20.0f), pl.M(20.0f));
        fwb M5 = jwb.M(i3);
        fwb M6 = jwb.M(i5);
        imageView5.setBackground(Z4);
        jwb.j(imageView5, Z4, M5, M6, hvbVar);
        linearLayout3.addView(imageView5, j0f.t(38, 38, 16, 2, 0, 0, 0));
        x6f.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, j0f.l(1.0f, 0, 44));
        zvb zvbVar = new zvb((byte) 14, context, this);
        this.H = zvbVar;
        zvbVar.setOrientation(0);
        zvbVar.setClipToPadding(false);
        zvbVar.setClipChildren(false);
        zvbVar.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout2.addView(zvbVar, j0f.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
        frameLayout2.addView(frameLayout6, j0f.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.J = imageView6;
        imageView6.f(2131624043, pl.M(16.0f), pl.M(16.0f), null);
        u89 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(lvb.v0(i6, hvbVar), mode));
        ShapeDrawable b03 = lvb.b0(pl.M(22.0f), lvb.v0(i4, hvbVar));
        f(imageView6, i4, b03);
        imageView6.setBackground(new mn9(b03));
        frameLayout6.addView((View) imageView6, j0f.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable b04 = lvb.b0(pl.M(22.0f), lvb.v0(i4, hvbVar));
        f(frameLayout7, i4, b04);
        frameLayout7.setBackground(new mn9(b04));
        zvbVar.addView(frameLayout7, j0f.c(44.0f, -2));
        hp9 hp9Var = new hp9(this, context, (byte) 0);
        hp9Var.setHorizontalScrollBarEnabled(false);
        hp9Var.setClipToOutline(true);
        hp9Var.setOutlineProvider(new gj((byte) 16));
        frameLayout7.addView(hp9Var, j0f.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        hp9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231205, 1, false);
        b(2131231207, 2, false);
        b(2131231213, 16, false);
        b(2131231212, 8, false);
        b(2131231211, 256, false);
        b(2131231558, 4, false);
        b(2131231589, 16384, true);
        b(2131231590, 32768, true);
        jn9 jn9Var = new jn9(2131231587, hvbVar, context);
        this.T = jn9Var;
        jn9Var.c(i4);
        jn9Var.setContentDescription(ag6.M0(2131746114, null));
        jn9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(jn9Var, j0f.t(38, 38, 16, i, 0, 0, 0));
        jn9 jn9Var2 = new jn9(2131231555, hvbVar, context);
        this.Q = jn9Var2;
        jn9Var2.c(i4);
        jn9Var2.setContentDescription(ag6.M0(2131745682, null));
        jn9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(jn9Var2, j0f.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        ShapeDrawable b05 = lvb.b0(pl.M(22.0f), lvb.v0(i4, hvbVar));
        f(linearLayout5, i4, b05);
        linearLayout5.setBackground(new mn9(b05));
        zvbVar.addView(linearLayout5, j0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jn9 jn9Var3 = new jn9(2131231752, hvbVar, context);
        this.P = jn9Var3;
        jn9Var3.c(i4);
        jn9Var3.setContentDescription(ag6.M0(2131751701, null));
        jn9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(jn9Var3, j0f.r(38, 38, 16));
        jn9 jn9Var4 = new jn9(2131232085, hvbVar, context);
        this.R = jn9Var4;
        jn9Var4.c(i4);
        jn9Var4.setContentDescription(ag6.M0(2131754857, null));
        jn9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(jn9Var4, j0f.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        ShapeDrawable b06 = lvb.b0(pl.M(22.0f), lvb.v0(i4, hvbVar));
        f(linearLayout6, i4, b06);
        linearLayout6.setBackground(new mn9(b06));
        zvbVar.addView(linearLayout6, j0f.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jn9 jn9Var5 = new jn9(2131231576, hvbVar, context);
        this.S = jn9Var5;
        jn9Var5.c(i4);
        jn9Var5.d();
        arrayList.add(jn9Var5);
        jn9Var5.setContentDescription(ag6.M0(2131754859, null));
        jn9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(jn9Var5, j0f.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        ShapeDrawable b07 = lvb.b0(pl.M(22.0f), lvb.v0(i4, hvbVar));
        f(linearLayout7, i4, b07);
        linearLayout7.setBackground(new mn9(b07));
        zvbVar.addView(linearLayout7, 0, j0f.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        jn9 jn9Var6 = new jn9(2131231499, hvbVar, context);
        jn9Var6.setImageDrawable(new pc(context));
        jn9Var6.c(i4);
        jn9Var6.setContentDescription(ag6.M0(2131755003, null));
        jn9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(jn9Var6, j0f.r(38, 38, 16));
        bk3 bk3Var = new bk3(this, context, hvbVar);
        this.G = bk3Var;
        int i7 = lvb.Pe;
        ShapeDrawable b08 = lvb.b0(pl.M(22.0f), lvb.v0(i7, hvbVar));
        f(bk3Var, i7, b08);
        bk3Var.setBackground(new mn9(b08));
        x6f.a(bk3Var);
        linearLayout2.addView(bk3Var, j0f.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        bk3Var.setContentDescription("Send");
        bk3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                f92 f92Var2 = f92Var;
                switch (b) {
                    case 0:
                        j92 j92Var = f92Var2.a;
                        j92Var.K.Z4();
                        j92Var.t0();
                        return;
                    case 1:
                        f92Var2.a.K.f4(view3);
                        return;
                    case 2:
                        f92Var2.a.K.g4();
                        return;
                    case 3:
                        f92Var2.a.K.d4();
                        return;
                    case 4:
                        f92Var2.a.K.h4();
                        return;
                    case 5:
                        j92 j92Var2 = f92Var2.a;
                        uo9 i22 = j92Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(j92Var2.getContext(), j92Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new jg2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        f92Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rn9 rn9Var = f92Var2.a.K.R3;
                        if (rn9Var != null) {
                            rn9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rn9 rn9Var2 = f92Var2.a.K.R3;
                        if (rn9Var2 != null) {
                            rn9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        j92 j92Var3 = f92Var2.a;
                        new ml9(j92Var3.J, j92Var3.c, new jg2(f92Var2, (byte) 21), j92Var3.getContext()).show();
                        return;
                    case 10:
                        f92Var2.a.q0();
                        return;
                    default:
                        j92 j92Var4 = f92Var2.a;
                        j92Var4.K.j4 = null;
                        j92Var4.k0(90, 0);
                        return;
                }
            }
        });
        bk3Var.setOnLongClickListener(new mt(f92Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.E;
        jn9 jn9Var = new jn9(i, this.b, linearLayout.getContext());
        jn9Var.c(lvb.d6);
        if (z) {
            jn9Var.d();
            this.W.add(jn9Var);
        }
        jn9Var.setTag(Integer.valueOf(i2));
        jn9Var.setContentDescription(nn9.d0(i2));
        jn9Var.setOnClickListener(new ib(this, i2, (byte) 6));
        this.U.add(jn9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(jn9Var, j0f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        jn9 jn9Var = new jn9(i, this.b, getContext());
        jn9Var.c(lvb.Pl);
        if (z) {
            jn9Var.d();
            this.W.add(jn9Var);
        }
        jn9Var.setTag(Integer.valueOf(i2));
        jn9Var.setContentDescription(nn9.f0(i2));
        jn9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ip9.this.a.a.K.e4(i2);
            }
        });
        this.V.add(jn9Var);
        LinearLayout linearLayout = this.K;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(jn9Var, j0f.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jn9 jn9Var = (jn9) obj;
            int intValue = ((Integer) jn9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            jn9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                jn9Var.setEnabled(z5);
            }
        }
        jn9 jn9Var2 = this.P;
        jn9Var2.setSelected(z);
        jn9 jn9Var3 = this.R;
        jn9Var3.setSelected(z2);
        jn9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        jn9Var3.setEnabled(z3);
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
            jn9 jn9Var = (jn9) obj;
            if (i == ((Integer) jn9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            jn9Var.setSelected(z);
            if (z && i2 != 0) {
                jn9Var.e(i2);
            } else {
                jn9Var.a();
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
            x89 x89Var = this.J;
            if (z2) {
                x89Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(j63.h).start();
            } else {
                x89Var.animate().cancel();
                x89Var.setScaleX(f);
                x89Var.setScaleY(f);
            }
            if (z) {
                i = lvb.q7;
            } else {
                i = lvb.G6;
            }
            x89Var.setColorFilter(new PorterDuffColorFilter(lvb.v0(i, this.b), PorterDuff.Mode.SRC_IN));
            u89 animatedDrawable = x89Var.getAnimatedDrawable();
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
        hvb hvbVar = this.b;
        this.j0.add(Integer.valueOf(lvb.v0(i, hvbVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = lvb.v(lvb.v0(i, hvbVar), lvb.v0(lvb.i6, hvbVar));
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
        zvb zvbVar = this.H;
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
            j63 j63Var = j63.h;
            duration.setInterpolator(j63Var).withEndAction(new Runnable(this) {
                public final ip9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ip9 ip9Var = this.b;
                    switch (b) {
                        case 0:
                            if (ip9Var.b0 != 0) {
                                ip9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (ip9Var.b0 != 1) {
                                ip9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (ip9Var.b0 != 2) {
                                ip9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            zvbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = zvbVar.animate();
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
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(j63Var).withEndAction(new Runnable(this) {
                public final ip9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ip9 ip9Var = this.b;
                    switch (b) {
                        case 0:
                            if (ip9Var.b0 != 0) {
                                ip9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (ip9Var.b0 != 1) {
                                ip9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (ip9Var.b0 != 2) {
                                ip9Var.I.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(j63Var).withEndAction(new Runnable(this) {
                public final ip9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ip9 ip9Var = this.b;
                    switch (b) {
                        case 0:
                            if (ip9Var.b0 != 0) {
                                ip9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (ip9Var.b0 != 1) {
                                ip9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (ip9Var.b0 != 2) {
                                ip9Var.I.setVisibility(8);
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
        zvbVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        zvbVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        zvbVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        zvbVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = pl.M(30.0f);
        }
        zvbVar.setTranslationY(M2);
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

    public c02 getSendButton() {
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
        h02 h02Var;
        String str;
        if (z) {
            h02Var = h02.d;
        } else {
            h02Var = h02.e;
        }
        j02 j02Var = this.y;
        j02Var.j(h02Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        j02Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jn9) obj).setPremiumLocked(z);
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
        bk3 bk3Var = this.G;
        if (bk3Var.isEnabled() == z) {
            return;
        }
        bk3Var.setEnabled(z);
        ViewPropertyAnimator animate = bk3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        xq8.s(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
