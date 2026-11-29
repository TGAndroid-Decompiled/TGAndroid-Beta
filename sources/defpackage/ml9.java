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
public final class ml9 extends FrameLayout implements tqb {
    public final LinearLayout E;
    public final ImageView F;
    public final kj3 G;
    public final qrb H;
    public final FrameLayout I;
    public final t49 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final mj9 P;
    public final mj9 Q;
    public final mj9 R;
    public final mj9 S;
    public final mj9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final u82 a;
    public boolean a0;
    public final wqb b;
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
    public final h02 y;

    public ml9(Context context, final u82 u82Var) {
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
        this.a = u82Var;
        wqb wqbVar = u82Var.a.a;
        this.b = wqbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = brb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{brb.v0(i3, wqbVar), brb.p1(0.0f, brb.v0(i3, wqbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, dve.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{brb.p1(0.0f, brb.v0(i3, wqbVar)), brb.v0(i3, wqbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, dve.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, dve.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231244);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = brb.Pl;
        int v0 = brb.v0(i4, wqbVar);
        int v02 = brb.v0(i4, wqbVar);
        int i5 = brb.i6;
        hg0 Z = brb.Z(v0, brb.v(v02, brb.v0(i5, wqbVar)), hm.L(22.0f), hm.L(22.0f));
        f(imageView, i4, Z);
        imageView.setBackground(new pj9(Z));
        int i6 = brb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        asb.s(imageView, i6, wqbVar, mode);
        s1f.a(imageView);
        imageView.setContentDescription(nd6.M0(2131754874, null));
        imageView.setOnClickListener(new x10(u82Var, (byte) 14));
        frameLayout.addView(imageView, dve.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable b0 = brb.b0(hm.L(22.0f), brb.v0(i4, wqbVar));
        f(linearLayout, i4, b0);
        linearLayout.setBackground(new pj9(b0));
        frameLayout.addView(linearLayout, dve.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231603);
        imageView2.setScaleType(scaleType);
        hg0 f0 = brb.f0(brb.v0(i5, wqbVar), 1, -1);
        wrb M = asb.M(i5);
        imageView2.setBackground(f0);
        asb.j(imageView2, f0, null, M, wqbVar);
        asb.s(imageView2, i6, wqbVar, mode);
        s1f.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, dve.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231586);
        imageView3.setScaleType(scaleType);
        hg0 f02 = brb.f0(brb.v0(i5, wqbVar), 1, -1);
        wrb M2 = asb.M(i5);
        imageView3.setBackground(f02);
        asb.j(imageView3, f02, null, M2, wqbVar);
        asb.s(imageView3, i6, wqbVar, mode);
        s1f.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, dve.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, dve.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, dve.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        frameLayout3.addView(linearLayout2, dve.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new id(context));
        imageView4.setScaleType(scaleType);
        asb.s(imageView4, i6, wqbVar, mode);
        hg0 Z2 = brb.Z(brb.v0(i4, wqbVar), brb.v(brb.v0(i4, wqbVar), brb.v0(i5, wqbVar)), hm.L(22.0f), hm.L(22.0f));
        f(imageView4, i4, Z2);
        imageView4.setBackground(new pj9(Z2));
        linearLayout2.addView(imageView4, dve.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        s1f.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable b02 = brb.b0(hm.L(22.0f), brb.v0(i3, wqbVar));
        f(frameLayout5, i3, b02);
        frameLayout5.setBackground(new pj9(b02));
        frameLayout4.addView(frameLayout5, dve.e(-2, 44, 81));
        kj9 kj9Var = new kj9(context, (byte) 1);
        kj9Var.setClipToOutline(true);
        kj9Var.setOutlineProvider(new yj((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        linearLayout3.setOrientation(0);
        kj9Var.addView(linearLayout3);
        frameLayout5.addView(kj9Var, dve.c(-1.0f, -1));
        h02 h02Var = new h02(context, 24);
        this.y = h02Var;
        h02Var.setPadding(hm.L(7.0f), hm.L(7.0f), hm.L(7.0f), hm.L(7.0f));
        asb.s(h02Var, i6, wqbVar, mode);
        hg0 Z3 = brb.Z(brb.v0(i3, wqbVar), brb.v0(i5, wqbVar), hm.L(20.0f), hm.L(20.0f));
        wrb M3 = asb.M(i3);
        wrb M4 = asb.M(i5);
        h02Var.setBackground(Z3);
        asb.j(h02Var, Z3, M3, M4, wqbVar);
        h02Var.j(f02.e, false);
        linearLayout3.addView(h02Var, dve.r(38, 38, 16));
        s1f.a(h02Var);
        h02Var.setContentDescription("Emoji");
        h02Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        a(2131231600, 1, false);
        a(2131231572, 2, true);
        a(2131231589, 4, true);
        a(2131231574, 7, true);
        ImageView imageView5 = new ImageView(context);
        this.F = imageView5;
        imageView5.setImageResource(2131232506);
        imageView5.setScaleType(scaleType);
        asb.s(imageView5, i6, wqbVar, mode);
        hg0 Z4 = brb.Z(brb.v0(i3, wqbVar), brb.v0(i5, wqbVar), hm.L(20.0f), hm.L(20.0f));
        wrb M5 = asb.M(i3);
        wrb M6 = asb.M(i5);
        imageView5.setBackground(Z4);
        asb.j(imageView5, Z4, M5, M6, wqbVar);
        linearLayout3.addView(imageView5, dve.t(38, 38, 16, 2, 0, 0, 0));
        s1f.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, dve.l(1.0f, 0, 44));
        qrb qrbVar = new qrb((byte) 14, context, this);
        this.H = qrbVar;
        qrbVar.setOrientation(0);
        qrbVar.setClipToPadding(false);
        qrbVar.setClipChildren(false);
        qrbVar.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        frameLayout2.addView(qrbVar, dve.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
        frameLayout2.addView(frameLayout6, dve.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.J = imageView6;
        imageView6.f(2131624043, hm.L(16.0f), hm.L(16.0f), null);
        q49 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(brb.v0(i6, wqbVar), mode));
        ShapeDrawable b03 = brb.b0(hm.L(22.0f), brb.v0(i4, wqbVar));
        f(imageView6, i4, b03);
        imageView6.setBackground(new pj9(b03));
        frameLayout6.addView((View) imageView6, dve.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable b04 = brb.b0(hm.L(22.0f), brb.v0(i4, wqbVar));
        f(frameLayout7, i4, b04);
        frameLayout7.setBackground(new pj9(b04));
        qrbVar.addView(frameLayout7, dve.c(44.0f, -2));
        ll9 ll9Var = new ll9(this, context, (byte) 0);
        ll9Var.setHorizontalScrollBarEnabled(false);
        ll9Var.setClipToOutline(true);
        ll9Var.setOutlineProvider(new yj((byte) 16));
        frameLayout7.addView(ll9Var, dve.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        ll9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231203, 1, false);
        b(2131231205, 2, false);
        b(2131231211, 16, false);
        b(2131231210, 8, false);
        b(2131231209, 256, false);
        b(2131231556, 4, false);
        b(2131231587, 16384, true);
        b(2131231588, 32768, true);
        mj9 mj9Var = new mj9(2131231585, wqbVar, context);
        this.T = mj9Var;
        mj9Var.c(i4);
        mj9Var.setContentDescription(nd6.M0(2131746135, null));
        mj9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(mj9Var, dve.t(38, 38, 16, i, 0, 0, 0));
        mj9 mj9Var2 = new mj9(2131231553, wqbVar, context);
        this.Q = mj9Var2;
        mj9Var2.c(i4);
        mj9Var2.setContentDescription(nd6.M0(2131745706, null));
        mj9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(mj9Var2, dve.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        ShapeDrawable b05 = brb.b0(hm.L(22.0f), brb.v0(i4, wqbVar));
        f(linearLayout5, i4, b05);
        linearLayout5.setBackground(new pj9(b05));
        qrbVar.addView(linearLayout5, dve.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mj9 mj9Var3 = new mj9(2131231750, wqbVar, context);
        this.P = mj9Var3;
        mj9Var3.c(i4);
        mj9Var3.setContentDescription(nd6.M0(2131751677, null));
        mj9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(mj9Var3, dve.r(38, 38, 16));
        mj9 mj9Var4 = new mj9(2131232083, wqbVar, context);
        this.R = mj9Var4;
        mj9Var4.c(i4);
        mj9Var4.setContentDescription(nd6.M0(2131754857, null));
        mj9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(mj9Var4, dve.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        ShapeDrawable b06 = brb.b0(hm.L(22.0f), brb.v0(i4, wqbVar));
        f(linearLayout6, i4, b06);
        linearLayout6.setBackground(new pj9(b06));
        qrbVar.addView(linearLayout6, dve.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        mj9 mj9Var5 = new mj9(2131231574, wqbVar, context);
        this.S = mj9Var5;
        mj9Var5.c(i4);
        mj9Var5.d();
        arrayList.add(mj9Var5);
        mj9Var5.setContentDescription(nd6.M0(2131754859, null));
        mj9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(mj9Var5, dve.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        ShapeDrawable b07 = brb.b0(hm.L(22.0f), brb.v0(i4, wqbVar));
        f(linearLayout7, i4, b07);
        linearLayout7.setBackground(new pj9(b07));
        qrbVar.addView(linearLayout7, 0, dve.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        mj9 mj9Var6 = new mj9(2131231497, wqbVar, context);
        mj9Var6.setImageDrawable(new id(context));
        mj9Var6.c(i4);
        mj9Var6.setContentDescription(nd6.M0(2131755003, null));
        mj9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(mj9Var6, dve.r(38, 38, 16));
        kj3 kj3Var = new kj3(this, context, wqbVar);
        this.G = kj3Var;
        int i7 = brb.Pe;
        ShapeDrawable b08 = brb.b0(hm.L(22.0f), brb.v0(i7, wqbVar));
        f(kj3Var, i7, b08);
        kj3Var.setBackground(new pj9(b08));
        s1f.a(kj3Var);
        linearLayout2.addView(kj3Var, dve.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        kj3Var.setContentDescription("Send");
        kj3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                u82 u82Var2 = u82Var;
                switch (b) {
                    case 0:
                        y82 y82Var = u82Var2.a;
                        y82Var.r.V4();
                        y82Var.b0();
                        return;
                    case 1:
                        u82Var2.a.r.b4(view3);
                        return;
                    case 2:
                        u82Var2.a.r.c4();
                        return;
                    case 3:
                        u82Var2.a.r.Z3();
                        return;
                    case 4:
                        u82Var2.a.r.d4();
                        return;
                    case 5:
                        y82 y82Var2 = u82Var2.a;
                        yk9 e2 = y82Var2.r.e2();
                        if (e2 != null) {
                            TL_iv.RichMessage a = e2.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(y82Var2.getContext(), y82Var2.a);
                                b1Var.p1(a);
                                b1Var.f2 = new zf2(e2, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        u82Var2.a.K(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        uj9 uj9Var = u82Var2.a.r.R3;
                        if (uj9Var != null) {
                            uj9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        uj9 uj9Var2 = u82Var2.a.r.R3;
                        if (uj9Var2 != null) {
                            uj9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        y82 y82Var3 = u82Var2.a;
                        new oh9(y82Var3.n, y82Var3.a, new zf2(u82Var2, (byte) 21), y82Var3.getContext()).show();
                        return;
                    case 10:
                        u82Var2.a.Y();
                        return;
                    default:
                        y82 y82Var4 = u82Var2.a;
                        y82Var4.r.j4 = null;
                        y82Var4.S(90, 0);
                        return;
                }
            }
        });
        kj3Var.setOnLongClickListener(new zt(u82Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.E;
        mj9 mj9Var = new mj9(i, this.b, linearLayout.getContext());
        mj9Var.c(brb.d6);
        if (z) {
            mj9Var.d();
            this.W.add(mj9Var);
        }
        mj9Var.setTag(Integer.valueOf(i2));
        mj9Var.setContentDescription(qj9.d0(i2));
        mj9Var.setOnClickListener(new ib(this, i2, (byte) 6));
        this.U.add(mj9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(mj9Var, dve.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        mj9 mj9Var = new mj9(i, this.b, getContext());
        mj9Var.c(brb.Pl);
        if (z) {
            mj9Var.d();
            this.W.add(mj9Var);
        }
        mj9Var.setTag(Integer.valueOf(i2));
        mj9Var.setContentDescription(qj9.f0(i2));
        mj9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                ml9.this.a.a.r.a4(i2);
            }
        });
        this.V.add(mj9Var);
        LinearLayout linearLayout = this.K;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(mj9Var, dve.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            mj9 mj9Var = (mj9) obj;
            int intValue = ((Integer) mj9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            mj9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                mj9Var.setEnabled(z5);
            }
        }
        mj9 mj9Var2 = this.P;
        mj9Var2.setSelected(z);
        mj9 mj9Var3 = this.R;
        mj9Var3.setSelected(z2);
        mj9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        mj9Var3.setEnabled(z3);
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
            mj9 mj9Var = (mj9) obj;
            if (i == ((Integer) mj9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            mj9Var.setSelected(z);
            if (z && i2 != 0) {
                mj9Var.e(i2);
            } else {
                mj9Var.a();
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
            t49 t49Var = this.J;
            if (z2) {
                t49Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(r53.h).start();
            } else {
                t49Var.animate().cancel();
                t49Var.setScaleX(f);
                t49Var.setScaleY(f);
            }
            if (z) {
                i = brb.q7;
            } else {
                i = brb.G6;
            }
            t49Var.setColorFilter(new PorterDuffColorFilter(brb.v0(i, this.b), PorterDuff.Mode.SRC_IN));
            q49 animatedDrawable = t49Var.getAnimatedDrawable();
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
        wqb wqbVar = this.b;
        this.j0.add(Integer.valueOf(brb.v0(i, wqbVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = brb.v(brb.v0(i, wqbVar), brb.v0(brb.i6, wqbVar));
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
        float L;
        int i3;
        float f4;
        float f5;
        float f6;
        float L2;
        float f7;
        float f8;
        float f9;
        float f10;
        float L3;
        float f11;
        float f12;
        float f13;
        float L4;
        float f14;
        if (this.b0 == i) {
            return;
        }
        this.b0 = i;
        FrameLayout frameLayout = this.I;
        int i4 = 0;
        LinearLayout linearLayout = this.x;
        qrb qrbVar = this.H;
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
                L3 = 0.0f;
            } else {
                L3 = hm.L(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(L3).setDuration(420L);
            r53 r53Var = r53.h;
            duration.setInterpolator(r53Var).withEndAction(new Runnable(this) {
                public final ml9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ml9 ml9Var = this.b;
                    switch (b) {
                        case 0:
                            if (ml9Var.b0 != 0) {
                                ml9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (ml9Var.b0 != 1) {
                                ml9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (ml9Var.b0 != 2) {
                                ml9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            qrbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = qrbVar.animate();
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
                L4 = 0.0f;
            } else {
                L4 = hm.L(30.0f);
            }
            scaleY2.translationY(L4).setDuration(420L).setInterpolator(r53Var).withEndAction(new Runnable(this) {
                public final ml9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ml9 ml9Var = this.b;
                    switch (b) {
                        case 0:
                            if (ml9Var.b0 != 0) {
                                ml9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (ml9Var.b0 != 1) {
                                ml9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (ml9Var.b0 != 2) {
                                ml9Var.I.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(r53Var).withEndAction(new Runnable(this) {
                public final ml9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    ml9 ml9Var = this.b;
                    switch (b) {
                        case 0:
                            if (ml9Var.b0 != 0) {
                                ml9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (ml9Var.b0 != 1) {
                                ml9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (ml9Var.b0 != 2) {
                                ml9Var.I.setVisibility(8);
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
            L = 0.0f;
        } else {
            L = hm.L(30.0f);
        }
        linearLayout.setTranslationY(L);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        qrbVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        qrbVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        qrbVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        qrbVar.setScaleY(f6);
        if (i == 1) {
            L2 = 0.0f;
        } else {
            L2 = hm.L(30.0f);
        }
        qrbVar.setTranslationY(L2);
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

    public a02 getSendButton() {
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
        f02 f02Var;
        String str;
        if (z) {
            f02Var = f02.d;
        } else {
            f02Var = f02.e;
        }
        h02 h02Var = this.y;
        h02Var.j(f02Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        h02Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mj9) obj).setPremiumLocked(z);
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
            i = 2131231506;
        } else {
            i = 2131232711;
        }
        this.G.setResourceId(i);
    }

    public void setSendEnabled(boolean z) {
        float f;
        kj3 kj3Var = this.G;
        if (kj3Var.isEnabled() == z) {
            return;
        }
        kj3Var.setEnabled(z);
        ViewPropertyAnimator animate = kj3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        um8.s(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
