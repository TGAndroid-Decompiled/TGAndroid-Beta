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
public final class cl9 extends FrameLayout implements hqb {
    public final LinearLayout E;
    public final ImageView F;
    public final mi3 G;
    public final drb H;
    public final FrameLayout I;
    public final m49 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final cj9 P;
    public final cj9 Q;
    public final cj9 R;
    public final cj9 S;
    public final cj9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final x72 a;
    public boolean a0;
    public final kqb b;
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

    public cl9(Context context, final x72 x72Var) {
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
        this.a = x72Var;
        kqb kqbVar = x72Var.a.a;
        this.b = kqbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = pqb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{pqb.v0(i3, kqbVar), pqb.p1(0.0f, pqb.v0(i3, kqbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, que.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{pqb.p1(0.0f, pqb.v0(i3, kqbVar)), pqb.v0(i3, kqbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, que.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, que.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = pqb.Pl;
        int v0 = pqb.v0(i4, kqbVar);
        int v02 = pqb.v0(i4, kqbVar);
        int i5 = pqb.i6;
        hf0 Z = pqb.Z(v0, pqb.v(v02, pqb.v0(i5, kqbVar)), gl.M(22.0f), gl.M(22.0f));
        f(imageView, i4, Z);
        imageView.setBackground(new fj9(Z));
        int i6 = pqb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        nrb.s(imageView, i6, kqbVar, mode);
        g1f.a(imageView);
        imageView.setContentDescription(sc6.M0(2131754874, null));
        imageView.setOnClickListener(new x00(x72Var, (byte) 14));
        frameLayout.addView(imageView, que.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable b0 = pqb.b0(gl.M(22.0f), pqb.v0(i4, kqbVar));
        f(linearLayout, i4, b0);
        linearLayout.setBackground(new fj9(b0));
        frameLayout.addView(linearLayout, que.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231605);
        imageView2.setScaleType(scaleType);
        hf0 f0 = pqb.f0(pqb.v0(i5, kqbVar), 1, -1);
        jrb M = nrb.M(i5);
        imageView2.setBackground(f0);
        nrb.j(imageView2, f0, null, M, kqbVar);
        nrb.s(imageView2, i6, kqbVar, mode);
        g1f.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, que.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231588);
        imageView3.setScaleType(scaleType);
        hf0 f02 = pqb.f0(pqb.v0(i5, kqbVar), 1, -1);
        jrb M2 = nrb.M(i5);
        imageView3.setBackground(f02);
        nrb.j(imageView3, f02, null, M2, kqbVar);
        nrb.s(imageView3, i6, kqbVar, mode);
        g1f.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, que.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, que.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, que.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout3.addView(linearLayout2, que.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new gc(context));
        imageView4.setScaleType(scaleType);
        nrb.s(imageView4, i6, kqbVar, mode);
        hf0 Z2 = pqb.Z(pqb.v0(i4, kqbVar), pqb.v(pqb.v0(i4, kqbVar), pqb.v0(i5, kqbVar)), gl.M(22.0f), gl.M(22.0f));
        f(imageView4, i4, Z2);
        imageView4.setBackground(new fj9(Z2));
        linearLayout2.addView(imageView4, que.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        g1f.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable b02 = pqb.b0(gl.M(22.0f), pqb.v0(i3, kqbVar));
        f(frameLayout5, i3, b02);
        frameLayout5.setBackground(new fj9(b02));
        frameLayout4.addView(frameLayout5, que.e(-2, 44, 81));
        ea4 ea4Var = new ea4(context, (byte) 2);
        ea4Var.setClipToOutline(true);
        ea4Var.setOutlineProvider(new xi((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        ea4Var.addView(linearLayout3);
        frameLayout5.addView(ea4Var, que.c(-1.0f, -1));
        lz1 lz1Var = new lz1(context, 24);
        this.y = lz1Var;
        lz1Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        nrb.s(lz1Var, i6, kqbVar, mode);
        hf0 Z3 = pqb.Z(pqb.v0(i3, kqbVar), pqb.v0(i5, kqbVar), gl.M(20.0f), gl.M(20.0f));
        jrb M3 = nrb.M(i3);
        jrb M4 = nrb.M(i5);
        lz1Var.setBackground(Z3);
        nrb.j(lz1Var, Z3, M3, M4, kqbVar);
        lz1Var.j(jz1.e, false);
        linearLayout3.addView(lz1Var, que.r(38, 38, 16));
        g1f.a(lz1Var);
        lz1Var.setContentDescription("Emoji");
        lz1Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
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
        nrb.s(imageView5, i6, kqbVar, mode);
        hf0 Z4 = pqb.Z(pqb.v0(i3, kqbVar), pqb.v0(i5, kqbVar), gl.M(20.0f), gl.M(20.0f));
        jrb M5 = nrb.M(i3);
        jrb M6 = nrb.M(i5);
        imageView5.setBackground(Z4);
        nrb.j(imageView5, Z4, M5, M6, kqbVar);
        linearLayout3.addView(imageView5, que.t(38, 38, 16, 2, 0, 0, 0));
        g1f.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, que.l(1.0f, 0, 44));
        drb drbVar = new drb((byte) 14, context, this);
        this.H = drbVar;
        drbVar.setOrientation(0);
        drbVar.setClipToPadding(false);
        drbVar.setClipChildren(false);
        drbVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(drbVar, que.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(frameLayout6, que.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.J = imageView6;
        imageView6.f(2131624043, gl.M(16.0f), gl.M(16.0f), null);
        j49 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(pqb.v0(i6, kqbVar), mode));
        ShapeDrawable b03 = pqb.b0(gl.M(22.0f), pqb.v0(i4, kqbVar));
        f(imageView6, i4, b03);
        imageView6.setBackground(new fj9(b03));
        frameLayout6.addView((View) imageView6, que.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable b04 = pqb.b0(gl.M(22.0f), pqb.v0(i4, kqbVar));
        f(frameLayout7, i4, b04);
        frameLayout7.setBackground(new fj9(b04));
        drbVar.addView(frameLayout7, que.c(44.0f, -2));
        bl9 bl9Var = new bl9(this, context, (byte) 0);
        bl9Var.setHorizontalScrollBarEnabled(false);
        bl9Var.setClipToOutline(true);
        bl9Var.setOutlineProvider(new xi((byte) 16));
        frameLayout7.addView(bl9Var, que.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        bl9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231205, 1, false);
        b(2131231207, 2, false);
        b(2131231213, 16, false);
        b(2131231212, 8, false);
        b(2131231211, 256, false);
        b(2131231558, 4, false);
        b(2131231589, 16384, true);
        b(2131231590, 32768, true);
        cj9 cj9Var = new cj9(2131231587, kqbVar, context);
        this.T = cj9Var;
        cj9Var.c(i4);
        cj9Var.setContentDescription(sc6.M0(2131746159, null));
        cj9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(cj9Var, que.t(38, 38, 16, i, 0, 0, 0));
        cj9 cj9Var2 = new cj9(2131231555, kqbVar, context);
        this.Q = cj9Var2;
        cj9Var2.c(i4);
        cj9Var2.setContentDescription(sc6.M0(2131745730, null));
        cj9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(cj9Var2, que.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        ShapeDrawable b05 = pqb.b0(gl.M(22.0f), pqb.v0(i4, kqbVar));
        f(linearLayout5, i4, b05);
        linearLayout5.setBackground(new fj9(b05));
        drbVar.addView(linearLayout5, que.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        cj9 cj9Var3 = new cj9(2131231752, kqbVar, context);
        this.P = cj9Var3;
        cj9Var3.c(i4);
        cj9Var3.setContentDescription(sc6.M0(2131751701, null));
        cj9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(cj9Var3, que.r(38, 38, 16));
        cj9 cj9Var4 = new cj9(2131232085, kqbVar, context);
        this.R = cj9Var4;
        cj9Var4.c(i4);
        cj9Var4.setContentDescription(sc6.M0(2131754857, null));
        cj9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(cj9Var4, que.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        ShapeDrawable b06 = pqb.b0(gl.M(22.0f), pqb.v0(i4, kqbVar));
        f(linearLayout6, i4, b06);
        linearLayout6.setBackground(new fj9(b06));
        drbVar.addView(linearLayout6, que.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        cj9 cj9Var5 = new cj9(2131231576, kqbVar, context);
        this.S = cj9Var5;
        cj9Var5.c(i4);
        cj9Var5.d();
        arrayList.add(cj9Var5);
        cj9Var5.setContentDescription(sc6.M0(2131754859, null));
        cj9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(cj9Var5, que.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        ShapeDrawable b07 = pqb.b0(gl.M(22.0f), pqb.v0(i4, kqbVar));
        f(linearLayout7, i4, b07);
        linearLayout7.setBackground(new fj9(b07));
        drbVar.addView(linearLayout7, 0, que.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        cj9 cj9Var6 = new cj9(2131231499, kqbVar, context);
        cj9Var6.setImageDrawable(new gc(context));
        cj9Var6.c(i4);
        cj9Var6.setContentDescription(sc6.M0(2131755003, null));
        cj9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(cj9Var6, que.r(38, 38, 16));
        mi3 mi3Var = new mi3(this, context, kqbVar);
        this.G = mi3Var;
        int i7 = pqb.Pe;
        ShapeDrawable b08 = pqb.b0(gl.M(22.0f), pqb.v0(i7, kqbVar));
        f(mi3Var, i7, b08);
        mi3Var.setBackground(new fj9(b08));
        g1f.a(mi3Var);
        linearLayout2.addView(mi3Var, que.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        mi3Var.setContentDescription("Send");
        mi3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                x72 x72Var2 = x72Var;
                switch (b) {
                    case 0:
                        b82 b82Var = x72Var2.a;
                        b82Var.r.W4();
                        b82Var.a0();
                        return;
                    case 1:
                        x72Var2.a.r.c4(view3);
                        return;
                    case 2:
                        x72Var2.a.r.d4();
                        return;
                    case 3:
                        x72Var2.a.r.a4();
                        return;
                    case 4:
                        x72Var2.a.r.e4();
                        return;
                    case 5:
                        b82 b82Var2 = x72Var2.a;
                        ok9 f2 = b82Var2.r.f2();
                        if (f2 != null) {
                            TL_iv.RichMessage a = f2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(b82Var2.getContext(), b82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new cf2(f2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        x72Var2.a.L(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        kj9 kj9Var = x72Var2.a.r.R3;
                        if (kj9Var != null) {
                            kj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        kj9 kj9Var2 = x72Var2.a.r.R3;
                        if (kj9Var2 != null) {
                            kj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        b82 b82Var3 = x72Var2.a;
                        new fh9(b82Var3.n, b82Var3.a, new cf2(x72Var2, (byte) 21), b82Var3.getContext()).show();
                        return;
                    case 10:
                        x72Var2.a.X();
                        return;
                    default:
                        b82 b82Var4 = x72Var2.a;
                        b82Var4.r.j4 = null;
                        b82Var4.S(90, 0);
                        return;
                }
            }
        });
        mi3Var.setOnLongClickListener(new ys(x72Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.E;
        cj9 cj9Var = new cj9(i, this.b, linearLayout.getContext());
        cj9Var.c(pqb.d6);
        if (z) {
            cj9Var.d();
            this.W.add(cj9Var);
        }
        cj9Var.setTag(Integer.valueOf(i2));
        cj9Var.setContentDescription(gj9.b0(i2));
        cj9Var.setOnClickListener(new hb(this, i2, (byte) 6));
        this.U.add(cj9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(cj9Var, que.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        cj9 cj9Var = new cj9(i, this.b, getContext());
        cj9Var.c(pqb.Pl);
        if (z) {
            cj9Var.d();
            this.W.add(cj9Var);
        }
        cj9Var.setTag(Integer.valueOf(i2));
        cj9Var.setContentDescription(gj9.d0(i2));
        cj9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                cl9.this.a.a.r.b4(i2);
            }
        });
        this.V.add(cj9Var);
        LinearLayout linearLayout = this.K;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(cj9Var, que.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            cj9 cj9Var = (cj9) obj;
            int intValue = ((Integer) cj9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            cj9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                cj9Var.setEnabled(z5);
            }
        }
        cj9 cj9Var2 = this.P;
        cj9Var2.setSelected(z);
        cj9 cj9Var3 = this.R;
        cj9Var3.setSelected(z2);
        cj9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        cj9Var3.setEnabled(z3);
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
            cj9 cj9Var = (cj9) obj;
            if (i == ((Integer) cj9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            cj9Var.setSelected(z);
            if (z && i2 != 0) {
                cj9Var.e(i2);
            } else {
                cj9Var.a();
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
            m49 m49Var = this.J;
            if (z2) {
                m49Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(t43.h).start();
            } else {
                m49Var.animate().cancel();
                m49Var.setScaleX(f);
                m49Var.setScaleY(f);
            }
            if (z) {
                i = pqb.q7;
            } else {
                i = pqb.G6;
            }
            m49Var.setColorFilter(new PorterDuffColorFilter(pqb.v0(i, this.b), PorterDuff.Mode.SRC_IN));
            j49 animatedDrawable = m49Var.getAnimatedDrawable();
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
        kqb kqbVar = this.b;
        this.j0.add(Integer.valueOf(pqb.v0(i, kqbVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = pqb.v(pqb.v0(i, kqbVar), pqb.v0(pqb.i6, kqbVar));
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
        drb drbVar = this.H;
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
                M3 = gl.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            t43 t43Var = t43.h;
            duration.setInterpolator(t43Var).withEndAction(new Runnable(this) {
                public final cl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    cl9 cl9Var = this.b;
                    switch (b) {
                        case 0:
                            if (cl9Var.b0 != 0) {
                                cl9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (cl9Var.b0 != 1) {
                                cl9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (cl9Var.b0 != 2) {
                                cl9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            drbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = drbVar.animate();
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
                M4 = gl.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(t43Var).withEndAction(new Runnable(this) {
                public final cl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    cl9 cl9Var = this.b;
                    switch (b) {
                        case 0:
                            if (cl9Var.b0 != 0) {
                                cl9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (cl9Var.b0 != 1) {
                                cl9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (cl9Var.b0 != 2) {
                                cl9Var.I.setVisibility(8);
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
                public final cl9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    cl9 cl9Var = this.b;
                    switch (b) {
                        case 0:
                            if (cl9Var.b0 != 0) {
                                cl9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (cl9Var.b0 != 1) {
                                cl9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (cl9Var.b0 != 2) {
                                cl9Var.I.setVisibility(8);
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
            M = gl.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        drbVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        drbVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        drbVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        drbVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = gl.M(30.0f);
        }
        drbVar.setTranslationY(M2);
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
            ((cj9) obj).setPremiumLocked(z);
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
        mi3 mi3Var = this.G;
        if (mi3Var.isEnabled() == z) {
            return;
        }
        mi3Var.setEnabled(z);
        ViewPropertyAnimator animate = mi3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        km8.s(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
