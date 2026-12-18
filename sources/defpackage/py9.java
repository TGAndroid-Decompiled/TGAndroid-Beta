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
public final class py9 extends FrameLayout implements c6c {
    public final LinearLayout H;
    public final ImageView I;
    public final ln3 J;
    public final y6c K;
    public final FrameLayout L;
    public final ei9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final pw9 S;
    public final pw9 T;
    public final pw9 U;
    public final pw9 V;
    public final pw9 W;
    public final pa2 a;
    public final ArrayList a0;
    public final f6c b;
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
    public final r12 y;

    public py9(Context context, final pa2 pa2Var) {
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
        this.a = pa2Var;
        f6c f6cVar = pa2Var.a.c;
        this.b = f6cVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = j6c.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{j6c.u0(i3, f6cVar), j6c.p1(0.0f, j6c.u0(i3, f6cVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, zdf.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{j6c.p1(0.0f, j6c.u0(i3, f6cVar)), j6c.u0(i3, f6cVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, zdf.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, zdf.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231248);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = j6c.Hl;
        int u0 = j6c.u0(i4, f6cVar);
        int u02 = j6c.u0(i4, f6cVar);
        int i5 = j6c.c6;
        w2a W = j6c.W(u0, j6c.s(u02, j6c.u0(i5, f6cVar)), cm.M(22.0f), cm.M(22.0f));
        f(imageView, i4, W);
        imageView.setBackground(new sw9(W));
        int i6 = j6c.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        m7c.s(imageView, i6, f6cVar, mode);
        nkf.a(imageView);
        imageView.setContentDescription(on6.M0(2131754874, null));
        imageView.setOnClickListener(new p20(pa2Var, (byte) 15));
        frameLayout.addView(imageView, zdf.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable Y = j6c.Y(cm.M(22.0f), j6c.u0(i4, f6cVar));
        f(linearLayout, i4, Y);
        linearLayout.setBackground(new sw9(Y));
        frameLayout.addView(linearLayout, zdf.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231607);
        imageView2.setScaleType(scaleType);
        w2a c0 = j6c.c0(j6c.u0(i5, f6cVar), 1, -1);
        i7c M = m7c.M(i5);
        imageView2.setBackground(c0);
        m7c.j(imageView2, c0, null, M, f6cVar);
        m7c.s(imageView2, i6, f6cVar, mode);
        nkf.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, zdf.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231590);
        imageView3.setScaleType(scaleType);
        w2a c02 = j6c.c0(j6c.u0(i5, f6cVar), 1, -1);
        i7c M2 = m7c.M(i5);
        imageView3.setBackground(c02);
        m7c.j(imageView3, c02, null, M2, f6cVar);
        m7c.s(imageView3, i6, f6cVar, mode);
        nkf.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, zdf.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, zdf.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, zdf.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        frameLayout3.addView(linearLayout2, zdf.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new sc(context));
        imageView4.setScaleType(scaleType);
        m7c.s(imageView4, i6, f6cVar, mode);
        w2a W2 = j6c.W(j6c.u0(i4, f6cVar), j6c.s(j6c.u0(i4, f6cVar), j6c.u0(i5, f6cVar)), cm.M(22.0f), cm.M(22.0f));
        f(imageView4, i4, W2);
        imageView4.setBackground(new sw9(W2));
        linearLayout2.addView(imageView4, zdf.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        nkf.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable Y2 = j6c.Y(cm.M(22.0f), j6c.u0(i3, f6cVar));
        f(frameLayout5, i3, Y2);
        frameLayout5.setBackground(new sw9(Y2));
        frameLayout4.addView(frameLayout5, zdf.e(-2, 44, 81));
        jg4 jg4Var = new jg4(context, (byte) 2);
        jg4Var.setClipToOutline(true);
        jg4Var.setOutlineProvider(new tj((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        jg4Var.addView(linearLayout3);
        frameLayout5.addView(jg4Var, zdf.c(-1.0f, -1));
        r12 r12Var = new r12(context, 24);
        this.y = r12Var;
        r12Var.setPadding(cm.M(7.0f), cm.M(7.0f), cm.M(7.0f), cm.M(7.0f));
        m7c.s(r12Var, i6, f6cVar, mode);
        w2a W3 = j6c.W(j6c.u0(i3, f6cVar), j6c.u0(i5, f6cVar), cm.M(20.0f), cm.M(20.0f));
        i7c M3 = m7c.M(i3);
        i7c M4 = m7c.M(i5);
        r12Var.setBackground(W3);
        m7c.j(r12Var, W3, M3, M4, f6cVar);
        r12Var.j(p12.e, false);
        linearLayout3.addView(r12Var, zdf.r(38, 38, 16));
        nkf.a(r12Var);
        r12Var.setContentDescription("Emoji");
        r12Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        a(2131231604, 1, false);
        a(2131231576, 2, true);
        a(2131231593, 4, true);
        a(2131231578, 7, true);
        ImageView imageView5 = new ImageView(context);
        this.I = imageView5;
        imageView5.setImageResource(2131232519);
        imageView5.setScaleType(scaleType);
        m7c.s(imageView5, i6, f6cVar, mode);
        w2a W4 = j6c.W(j6c.u0(i3, f6cVar), j6c.u0(i5, f6cVar), cm.M(20.0f), cm.M(20.0f));
        i7c M5 = m7c.M(i3);
        i7c M6 = m7c.M(i5);
        imageView5.setBackground(W4);
        m7c.j(imageView5, W4, M5, M6, f6cVar);
        linearLayout3.addView(imageView5, zdf.t(38, 38, 16, 2, 0, 0, 0));
        nkf.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, zdf.l(1.0f, 0, 44));
        y6c y6cVar = new y6c((byte) 14, context, this);
        this.K = y6cVar;
        y6cVar.setOrientation(0);
        y6cVar.setClipToPadding(false);
        y6cVar.setClipChildren(false);
        y6cVar.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        frameLayout2.addView(y6cVar, zdf.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(cm.M(8.0f), cm.M(8.0f), cm.M(8.0f), cm.M(8.0f));
        frameLayout2.addView(frameLayout6, zdf.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.M = imageView6;
        imageView6.f(2131624058, cm.M(16.0f), cm.M(16.0f), null);
        bi9 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(j6c.u0(i6, f6cVar), mode));
        ShapeDrawable Y3 = j6c.Y(cm.M(22.0f), j6c.u0(i4, f6cVar));
        f(imageView6, i4, Y3);
        imageView6.setBackground(new sw9(Y3));
        frameLayout6.addView((View) imageView6, zdf.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable Y4 = j6c.Y(cm.M(22.0f), j6c.u0(i4, f6cVar));
        f(frameLayout7, i4, Y4);
        frameLayout7.setBackground(new sw9(Y4));
        y6cVar.addView(frameLayout7, zdf.c(44.0f, -2));
        oy9 oy9Var = new oy9(this, context, (byte) 0);
        oy9Var.setHorizontalScrollBarEnabled(false);
        oy9Var.setClipToOutline(true);
        oy9Var.setOutlineProvider(new tj((byte) 14));
        frameLayout7.addView(oy9Var, zdf.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        oy9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231207, 1, false);
        b(2131231209, 2, false);
        b(2131231215, 16, false);
        b(2131231214, 8, false);
        b(2131231213, 256, false);
        b(2131231560, 4, false);
        b(2131231591, 16384, true);
        b(2131231592, 32768, true);
        pw9 pw9Var = new pw9(2131231589, f6cVar, context);
        this.W = pw9Var;
        pw9Var.c(i4);
        pw9Var.setContentDescription(on6.M0(2131746046, null));
        pw9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(pw9Var, zdf.t(38, 38, 16, i, 0, 0, 0));
        pw9 pw9Var2 = new pw9(2131231557, f6cVar, context);
        this.T = pw9Var2;
        pw9Var2.c(i4);
        pw9Var2.setContentDescription(on6.M0(2131745614, null));
        pw9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(pw9Var2, zdf.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        ShapeDrawable Y5 = j6c.Y(cm.M(22.0f), j6c.u0(i4, f6cVar));
        f(linearLayout5, i4, Y5);
        linearLayout5.setBackground(new sw9(Y5));
        y6cVar.addView(linearLayout5, zdf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        pw9 pw9Var3 = new pw9(2131231757, f6cVar, context);
        this.S = pw9Var3;
        pw9Var3.c(i4);
        pw9Var3.setContentDescription(on6.M0(2131751703, null));
        pw9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(pw9Var3, zdf.r(38, 38, 16));
        pw9 pw9Var4 = new pw9(2131232091, f6cVar, context);
        this.U = pw9Var4;
        pw9Var4.c(i4);
        pw9Var4.setContentDescription(on6.M0(2131754857, null));
        pw9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(pw9Var4, zdf.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        ShapeDrawable Y6 = j6c.Y(cm.M(22.0f), j6c.u0(i4, f6cVar));
        f(linearLayout6, i4, Y6);
        linearLayout6.setBackground(new sw9(Y6));
        y6cVar.addView(linearLayout6, zdf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        pw9 pw9Var5 = new pw9(2131231578, f6cVar, context);
        this.V = pw9Var5;
        pw9Var5.c(i4);
        pw9Var5.d();
        arrayList.add(pw9Var5);
        pw9Var5.setContentDescription(on6.M0(2131754859, null));
        pw9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(pw9Var5, zdf.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(cm.M(2.0f), 0, cm.M(2.0f), 0);
        ShapeDrawable Y7 = j6c.Y(cm.M(22.0f), j6c.u0(i4, f6cVar));
        f(linearLayout7, i4, Y7);
        linearLayout7.setBackground(new sw9(Y7));
        y6cVar.addView(linearLayout7, 0, zdf.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        pw9 pw9Var6 = new pw9(2131231501, f6cVar, context);
        pw9Var6.setImageDrawable(new sc(context));
        pw9Var6.c(i4);
        pw9Var6.setContentDescription(on6.M0(2131755003, null));
        pw9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(pw9Var6, zdf.r(38, 38, 16));
        ln3 ln3Var = new ln3(this, context, f6cVar);
        this.J = ln3Var;
        int i7 = j6c.Je;
        ShapeDrawable Y8 = j6c.Y(cm.M(22.0f), j6c.u0(i7, f6cVar));
        f(ln3Var, i7, Y8);
        ln3Var.setBackground(new sw9(Y8));
        nkf.a(ln3Var);
        linearLayout2.addView(ln3Var, zdf.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        ln3Var.setContentDescription("Send");
        ln3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                pa2 pa2Var2 = pa2Var;
                switch (b) {
                    case 0:
                        ta2 ta2Var = pa2Var2.a;
                        ta2Var.N.a5();
                        ta2Var.t0();
                        return;
                    case 1:
                        pa2Var2.a.N.g4(view3);
                        return;
                    case 2:
                        pa2Var2.a.N.h4();
                        return;
                    case 3:
                        pa2Var2.a.N.e4();
                        return;
                    case 4:
                        pa2Var2.a.N.i4();
                        return;
                    case 5:
                        ta2 ta2Var2 = pa2Var2.a;
                        by9 j2 = ta2Var2.N.j2();
                        if (j2 != null) {
                            TL_iv.RichMessage a = j2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ta2Var2.getContext(), ta2Var2.c);
                                a1Var.j1(a);
                                a1Var.e2 = new di2(j2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        pa2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        xw9 xw9Var = pa2Var2.a.N.V3;
                        if (xw9Var != null) {
                            xw9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        xw9 xw9Var2 = pa2Var2.a.N.V3;
                        if (xw9Var2 != null) {
                            xw9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ta2 ta2Var3 = pa2Var2.a;
                        new ru9(ta2Var3.M, ta2Var3.c, new di2(pa2Var2, (byte) 21), ta2Var3.getContext()).show();
                        return;
                    case 10:
                        pa2Var2.a.q0();
                        return;
                    default:
                        ta2 ta2Var4 = pa2Var2.a;
                        ta2Var4.N.n4 = null;
                        ta2Var4.k0(90, 0);
                        return;
                }
            }
        });
        ln3Var.setOnLongClickListener(new au(pa2Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.H;
        pw9 pw9Var = new pw9(i, this.b, linearLayout.getContext());
        pw9Var.c(j6c.X5);
        if (z) {
            pw9Var.d();
            this.c0.add(pw9Var);
        }
        pw9Var.setTag(Integer.valueOf(i2));
        pw9Var.setContentDescription(tw9.k0(i2));
        pw9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(pw9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(pw9Var, zdf.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        pw9 pw9Var = new pw9(i, this.b, getContext());
        pw9Var.c(j6c.Hl);
        if (z) {
            pw9Var.d();
            this.c0.add(pw9Var);
        }
        pw9Var.setTag(Integer.valueOf(i2));
        pw9Var.setContentDescription(tw9.m0(i2));
        pw9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                py9.this.a.a.N.f4(i2);
            }
        });
        this.b0.add(pw9Var);
        LinearLayout linearLayout = this.N;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(pw9Var, zdf.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            pw9 pw9Var = (pw9) obj;
            int intValue = ((Integer) pw9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            pw9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                pw9Var.setEnabled(z5);
            }
        }
        pw9 pw9Var2 = this.S;
        pw9Var2.setSelected(z);
        pw9 pw9Var3 = this.U;
        pw9Var3.setSelected(z2);
        pw9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        pw9Var3.setEnabled(z3);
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
            pw9 pw9Var = (pw9) obj;
            if (i == ((Integer) pw9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            pw9Var.setSelected(z);
            if (z && i2 != 0) {
                pw9Var.e(i2);
            } else {
                pw9Var.a();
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
            ei9 ei9Var = this.M;
            if (z2) {
                ei9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(i83.h).start();
            } else {
                ei9Var.animate().cancel();
                ei9Var.setScaleX(f);
                ei9Var.setScaleY(f);
            }
            if (z) {
                i = j6c.k7;
            } else {
                i = j6c.A6;
            }
            ei9Var.setColorFilter(new PorterDuffColorFilter(j6c.u0(i, this.b), PorterDuff.Mode.SRC_IN));
            bi9 animatedDrawable = ei9Var.getAnimatedDrawable();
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
        f6c f6cVar = this.b;
        this.m0.add(Integer.valueOf(j6c.u0(i, f6cVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = j6c.s(j6c.u0(i, f6cVar), j6c.u0(j6c.c6, f6cVar));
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
        y6c y6cVar = this.K;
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
                M3 = cm.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            i83 i83Var = i83.h;
            duration.setInterpolator(i83Var).withEndAction(new Runnable(this) {
                public final py9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    py9 py9Var = this.b;
                    switch (b) {
                        case 0:
                            if (py9Var.e0 != 0) {
                                py9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (py9Var.e0 != 1) {
                                py9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (py9Var.e0 != 2) {
                                py9Var.L.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            y6cVar.setVisibility(0);
            ViewPropertyAnimator animate2 = y6cVar.animate();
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
                M4 = cm.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(i83Var).withEndAction(new Runnable(this) {
                public final py9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    py9 py9Var = this.b;
                    switch (b) {
                        case 0:
                            if (py9Var.e0 != 0) {
                                py9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (py9Var.e0 != 1) {
                                py9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (py9Var.e0 != 2) {
                                py9Var.L.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(i83Var).withEndAction(new Runnable(this) {
                public final py9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    py9 py9Var = this.b;
                    switch (b) {
                        case 0:
                            if (py9Var.e0 != 0) {
                                py9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (py9Var.e0 != 1) {
                                py9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (py9Var.e0 != 2) {
                                py9Var.L.setVisibility(8);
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
            M = cm.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        y6cVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        y6cVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        y6cVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        y6cVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = cm.M(30.0f);
        }
        y6cVar.setTranslationY(M2);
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

    public j12 getSendButton() {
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
        p12 p12Var;
        String str;
        if (z) {
            p12Var = p12.d;
        } else {
            p12Var = p12.e;
        }
        r12 r12Var = this.y;
        r12Var.j(p12Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        r12Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pw9) obj).setPremiumLocked(z);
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
            i = 2131231510;
        } else {
            i = 2131232724;
        }
        this.J.setResourceId(i);
    }

    public void setSendEnabled(boolean z) {
        float f;
        ln3 ln3Var = this.J;
        if (ln3Var.isEnabled() == z) {
            return;
        }
        ln3Var.setEnabled(z);
        ViewPropertyAnimator animate = ln3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        wz8.t(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
