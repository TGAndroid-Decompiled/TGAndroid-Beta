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
public final class jm9 extends FrameLayout implements qrb {
    public final LinearLayout E;
    public final ImageView F;
    public final pi3 G;
    public final lsb H;
    public final FrameLayout I;
    public final s59 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final jk9 P;
    public final jk9 Q;
    public final jk9 R;
    public final jk9 S;
    public final jk9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final y72 a;
    public boolean a0;
    public final trb b;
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
    public final lz1 y;

    public jm9(Context context, final y72 y72Var) {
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
        this.a = y72Var;
        trb trbVar = y72Var.a.a;
        this.b = trbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = xrb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{xrb.v0(i3, trbVar), xrb.p1(0.0f, xrb.v0(i3, trbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, rwe.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{xrb.p1(0.0f, xrb.v0(i3, trbVar)), xrb.v0(i3, trbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, rwe.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, rwe.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = xrb.Pl;
        int v0 = xrb.v0(i4, trbVar);
        int v02 = xrb.v0(i4, trbVar);
        int i5 = xrb.i6;
        hf0 Z = xrb.Z(v0, xrb.v(v02, xrb.v0(i5, trbVar)), hl.M(22.0f), hl.M(22.0f));
        f(imageView, i4, Z);
        imageView.setBackground(new mk9(Z));
        int i6 = xrb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        vsb.s(imageView, i6, trbVar, mode);
        c3f.a(imageView);
        imageView.setContentDescription(xd6.M0(2131754874, null));
        imageView.setOnClickListener(new x00(y72Var, (byte) 14));
        frameLayout.addView(imageView, rwe.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable b0 = xrb.b0(hl.M(22.0f), xrb.v0(i4, trbVar));
        f(linearLayout, i4, b0);
        linearLayout.setBackground(new mk9(b0));
        frameLayout.addView(linearLayout, rwe.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231605);
        imageView2.setScaleType(scaleType);
        hf0 f0 = xrb.f0(xrb.v0(i5, trbVar), 1, -1);
        rsb M = vsb.M(i5);
        imageView2.setBackground(f0);
        vsb.j(imageView2, f0, null, M, trbVar);
        vsb.s(imageView2, i6, trbVar, mode);
        c3f.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, rwe.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231588);
        imageView3.setScaleType(scaleType);
        hf0 f02 = xrb.f0(xrb.v0(i5, trbVar), 1, -1);
        rsb M2 = vsb.M(i5);
        imageView3.setBackground(f02);
        vsb.j(imageView3, f02, null, M2, trbVar);
        vsb.s(imageView3, i6, trbVar, mode);
        c3f.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, rwe.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, rwe.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, rwe.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        frameLayout3.addView(linearLayout2, rwe.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new hc(context));
        imageView4.setScaleType(scaleType);
        vsb.s(imageView4, i6, trbVar, mode);
        hf0 Z2 = xrb.Z(xrb.v0(i4, trbVar), xrb.v(xrb.v0(i4, trbVar), xrb.v0(i5, trbVar)), hl.M(22.0f), hl.M(22.0f));
        f(imageView4, i4, Z2);
        imageView4.setBackground(new mk9(Z2));
        linearLayout2.addView(imageView4, rwe.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        c3f.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable b02 = xrb.b0(hl.M(22.0f), xrb.v0(i3, trbVar));
        f(frameLayout5, i3, b02);
        frameLayout5.setBackground(new mk9(b02));
        frameLayout4.addView(frameLayout5, rwe.e(-2, 44, 81));
        ka4 ka4Var = new ka4(context, (byte) 2);
        ka4Var.setClipToOutline(true);
        ka4Var.setOutlineProvider(new yi((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        ka4Var.addView(linearLayout3);
        frameLayout5.addView(ka4Var, rwe.c(-1.0f, -1));
        lz1 lz1Var = new lz1(context, 24);
        this.y = lz1Var;
        lz1Var.setPadding(hl.M(7.0f), hl.M(7.0f), hl.M(7.0f), hl.M(7.0f));
        vsb.s(lz1Var, i6, trbVar, mode);
        hf0 Z3 = xrb.Z(xrb.v0(i3, trbVar), xrb.v0(i5, trbVar), hl.M(20.0f), hl.M(20.0f));
        rsb M3 = vsb.M(i3);
        rsb M4 = vsb.M(i5);
        lz1Var.setBackground(Z3);
        vsb.j(lz1Var, Z3, M3, M4, trbVar);
        lz1Var.j(jz1.e, false);
        linearLayout3.addView(lz1Var, rwe.r(38, 38, 16));
        c3f.a(lz1Var);
        lz1Var.setContentDescription("Emoji");
        lz1Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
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
        imageView5.setImageResource(2131232508);
        imageView5.setScaleType(scaleType);
        vsb.s(imageView5, i6, trbVar, mode);
        hf0 Z4 = xrb.Z(xrb.v0(i3, trbVar), xrb.v0(i5, trbVar), hl.M(20.0f), hl.M(20.0f));
        rsb M5 = vsb.M(i3);
        rsb M6 = vsb.M(i5);
        imageView5.setBackground(Z4);
        vsb.j(imageView5, Z4, M5, M6, trbVar);
        linearLayout3.addView(imageView5, rwe.t(38, 38, 16, 2, 0, 0, 0));
        c3f.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, rwe.l(1.0f, 0, 44));
        lsb lsbVar = new lsb((byte) 14, context, this);
        this.H = lsbVar;
        lsbVar.setOrientation(0);
        lsbVar.setClipToPadding(false);
        lsbVar.setClipChildren(false);
        lsbVar.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        frameLayout2.addView(lsbVar, rwe.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(hl.M(8.0f), hl.M(8.0f), hl.M(8.0f), hl.M(8.0f));
        frameLayout2.addView(frameLayout6, rwe.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.J = imageView6;
        imageView6.f(2131624043, hl.M(16.0f), hl.M(16.0f), null);
        p59 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(xrb.v0(i6, trbVar), mode));
        ShapeDrawable b03 = xrb.b0(hl.M(22.0f), xrb.v0(i4, trbVar));
        f(imageView6, i4, b03);
        imageView6.setBackground(new mk9(b03));
        frameLayout6.addView((View) imageView6, rwe.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable b04 = xrb.b0(hl.M(22.0f), xrb.v0(i4, trbVar));
        f(frameLayout7, i4, b04);
        frameLayout7.setBackground(new mk9(b04));
        lsbVar.addView(frameLayout7, rwe.c(44.0f, -2));
        im9 im9Var = new im9(this, context, (byte) 0);
        im9Var.setHorizontalScrollBarEnabled(false);
        im9Var.setClipToOutline(true);
        im9Var.setOutlineProvider(new yi((byte) 16));
        frameLayout7.addView(im9Var, rwe.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        im9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231205, 1, false);
        b(2131231207, 2, false);
        b(2131231213, 16, false);
        b(2131231212, 8, false);
        b(2131231211, 256, false);
        b(2131231558, 4, false);
        b(2131231589, 16384, true);
        b(2131231590, 32768, true);
        jk9 jk9Var = new jk9(2131231587, trbVar, context);
        this.T = jk9Var;
        jk9Var.c(i4);
        jk9Var.setContentDescription(xd6.M0(2131746159, null));
        jk9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(jk9Var, rwe.t(38, 38, 16, i, 0, 0, 0));
        jk9 jk9Var2 = new jk9(2131231555, trbVar, context);
        this.Q = jk9Var2;
        jk9Var2.c(i4);
        jk9Var2.setContentDescription(xd6.M0(2131745730, null));
        jk9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(jk9Var2, rwe.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        ShapeDrawable b05 = xrb.b0(hl.M(22.0f), xrb.v0(i4, trbVar));
        f(linearLayout5, i4, b05);
        linearLayout5.setBackground(new mk9(b05));
        lsbVar.addView(linearLayout5, rwe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jk9 jk9Var3 = new jk9(2131231752, trbVar, context);
        this.P = jk9Var3;
        jk9Var3.c(i4);
        jk9Var3.setContentDescription(xd6.M0(2131751701, null));
        jk9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(jk9Var3, rwe.r(38, 38, 16));
        jk9 jk9Var4 = new jk9(2131232085, trbVar, context);
        this.R = jk9Var4;
        jk9Var4.c(i4);
        jk9Var4.setContentDescription(xd6.M0(2131754857, null));
        jk9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(jk9Var4, rwe.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        ShapeDrawable b06 = xrb.b0(hl.M(22.0f), xrb.v0(i4, trbVar));
        f(linearLayout6, i4, b06);
        linearLayout6.setBackground(new mk9(b06));
        lsbVar.addView(linearLayout6, rwe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        jk9 jk9Var5 = new jk9(2131231576, trbVar, context);
        this.S = jk9Var5;
        jk9Var5.c(i4);
        jk9Var5.d();
        arrayList.add(jk9Var5);
        jk9Var5.setContentDescription(xd6.M0(2131754859, null));
        jk9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(jk9Var5, rwe.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(hl.M(2.0f), 0, hl.M(2.0f), 0);
        ShapeDrawable b07 = xrb.b0(hl.M(22.0f), xrb.v0(i4, trbVar));
        f(linearLayout7, i4, b07);
        linearLayout7.setBackground(new mk9(b07));
        lsbVar.addView(linearLayout7, 0, rwe.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        jk9 jk9Var6 = new jk9(2131231499, trbVar, context);
        jk9Var6.setImageDrawable(new hc(context));
        jk9Var6.c(i4);
        jk9Var6.setContentDescription(xd6.M0(2131755003, null));
        jk9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(jk9Var6, rwe.r(38, 38, 16));
        pi3 pi3Var = new pi3(this, context, trbVar);
        this.G = pi3Var;
        int i7 = xrb.Pe;
        ShapeDrawable b08 = xrb.b0(hl.M(22.0f), xrb.v0(i7, trbVar));
        f(pi3Var, i7, b08);
        pi3Var.setBackground(new mk9(b08));
        c3f.a(pi3Var);
        linearLayout2.addView(pi3Var, rwe.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        pi3Var.setContentDescription("Send");
        pi3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                y72 y72Var2 = y72Var;
                switch (b) {
                    case 0:
                        c82 c82Var = y72Var2.a;
                        c82Var.r.W4();
                        c82Var.b0();
                        return;
                    case 1:
                        y72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        y72Var2.a.r.d4();
                        return;
                    case 3:
                        y72Var2.a.r.a4();
                        return;
                    case 4:
                        y72Var2.a.r.e4();
                        return;
                    case 5:
                        c82 c82Var2 = y72Var2.a;
                        vl9 f2 = c82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(c82Var2.getContext(), c82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new df2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        y72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        rk9 rk9Var = y72Var2.a.r.R3;
                        if (rk9Var != null) {
                            rk9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        rk9 rk9Var2 = y72Var2.a.r.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        c82 c82Var3 = y72Var2.a;
                        new mi9(c82Var3.n, c82Var3.a, new df2(y72Var2, (byte) 21), c82Var3.getContext()).show();
                        return;
                    case 10:
                        y72Var2.a.Y();
                        return;
                    default:
                        c82 c82Var4 = y72Var2.a;
                        c82Var4.r.j4 = null;
                        c82Var4.S(90, 0);
                        return;
                }
            }
        });
        pi3Var.setOnLongClickListener(new ys(y72Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.E;
        jk9 jk9Var = new jk9(i, this.b, linearLayout.getContext());
        jk9Var.c(xrb.d6);
        if (z) {
            jk9Var.d();
            this.W.add(jk9Var);
        }
        jk9Var.setTag(Integer.valueOf(i2));
        jk9Var.setContentDescription(nk9.c0(i2));
        jk9Var.setOnClickListener(new ib(this, i2, (byte) 6));
        this.U.add(jk9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(jk9Var, rwe.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        jk9 jk9Var = new jk9(i, this.b, getContext());
        jk9Var.c(xrb.Pl);
        if (z) {
            jk9Var.d();
            this.W.add(jk9Var);
        }
        jk9Var.setTag(Integer.valueOf(i2));
        jk9Var.setContentDescription(nk9.e0(i2));
        jk9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                jm9.this.a.a.r.b4(i2);
            }
        });
        this.V.add(jk9Var);
        LinearLayout linearLayout = this.K;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(jk9Var, rwe.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            jk9 jk9Var = (jk9) obj;
            int intValue = ((Integer) jk9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            jk9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                jk9Var.setEnabled(z5);
            }
        }
        jk9 jk9Var2 = this.P;
        jk9Var2.setSelected(z);
        jk9 jk9Var3 = this.R;
        jk9Var3.setSelected(z2);
        jk9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        jk9Var3.setEnabled(z3);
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
            jk9 jk9Var = (jk9) obj;
            if (i == ((Integer) jk9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            jk9Var.setSelected(z);
            if (z && i2 != 0) {
                jk9Var.e(i2);
            } else {
                jk9Var.a();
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
            s59 s59Var = this.J;
            if (z2) {
                s59Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(v43.h).start();
            } else {
                s59Var.animate().cancel();
                s59Var.setScaleX(f);
                s59Var.setScaleY(f);
            }
            if (z) {
                i = xrb.q7;
            } else {
                i = xrb.G6;
            }
            s59Var.setColorFilter(new PorterDuffColorFilter(xrb.v0(i, this.b), PorterDuff.Mode.SRC_IN));
            p59 animatedDrawable = s59Var.getAnimatedDrawable();
            if (animatedDrawable != null) {
                if (z) {
                    if (animatedDrawable.b0 > 34) {
                        animatedDrawable.I(0, false, false);
                    }
                    animatedDrawable.K(33);
                } else {
                    animatedDrawable.K(0);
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
        trb trbVar = this.b;
        this.j0.add(Integer.valueOf(xrb.v0(i, trbVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = xrb.v(xrb.v0(i, trbVar), xrb.v0(xrb.i6, trbVar));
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
        lsb lsbVar = this.H;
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
                M3 = hl.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            v43 v43Var = v43.h;
            duration.setInterpolator(v43Var).withEndAction(new Runnable(this) {
                public final jm9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    jm9 jm9Var = this.b;
                    switch (b) {
                        case 0:
                            if (jm9Var.b0 != 0) {
                                jm9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (jm9Var.b0 != 1) {
                                jm9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (jm9Var.b0 != 2) {
                                jm9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            lsbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = lsbVar.animate();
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
                M4 = hl.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(v43Var).withEndAction(new Runnable(this) {
                public final jm9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    jm9 jm9Var = this.b;
                    switch (b) {
                        case 0:
                            if (jm9Var.b0 != 0) {
                                jm9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (jm9Var.b0 != 1) {
                                jm9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (jm9Var.b0 != 2) {
                                jm9Var.I.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(v43Var).withEndAction(new Runnable(this) {
                public final jm9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    jm9 jm9Var = this.b;
                    switch (b) {
                        case 0:
                            if (jm9Var.b0 != 0) {
                                jm9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (jm9Var.b0 != 1) {
                                jm9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (jm9Var.b0 != 2) {
                                jm9Var.I.setVisibility(8);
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
            M = hl.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        lsbVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        lsbVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        lsbVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        lsbVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = hl.M(30.0f);
        }
        lsbVar.setTranslationY(M2);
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

    public ez1 getSendButton() {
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
        jz1 jz1Var;
        String str;
        if (z) {
            jz1Var = jz1.d;
        } else {
            jz1Var = jz1.e;
        }
        lz1 lz1Var = this.y;
        lz1Var.j(jz1Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        lz1Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jk9) obj).setPremiumLocked(z);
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
            i = 2131232713;
        }
        this.G.setResourceId(i);
    }

    public void setSendEnabled(boolean z) {
        float f;
        pi3 pi3Var = this.G;
        if (pi3Var.isEnabled() == z) {
            return;
        }
        pi3Var.setEnabled(z);
        ViewPropertyAnimator animate = pi3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        tn8.s(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
