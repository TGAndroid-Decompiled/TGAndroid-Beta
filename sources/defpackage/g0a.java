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
public final class g0a extends FrameLayout implements e8c {
    public final LinearLayout H;
    public final ImageView I;
    public final qo3 J;
    public final z8c K;
    public final FrameLayout L;
    public final yj9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final gy9 S;
    public final gy9 T;
    public final gy9 U;
    public final gy9 V;
    public final gy9 W;
    public final mb2 a;
    public final ArrayList a0;
    public final h8c b;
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
    public final o22 y;

    public g0a(Context context, final mb2 mb2Var) {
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
        this.a = mb2Var;
        h8c h8cVar = mb2Var.a.c;
        this.b = h8cVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = l8c.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{l8c.u0(i3, h8cVar), l8c.q1(0.0f, l8c.u0(i3, h8cVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, mgf.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{l8c.q1(0.0f, l8c.u0(i3, h8cVar)), l8c.u0(i3, h8cVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, mgf.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, mgf.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = l8c.Hl;
        int u0 = l8c.u0(i4, h8cVar);
        int u02 = l8c.u0(i4, h8cVar);
        int i5 = l8c.c6;
        l4a X = l8c.X(u0, l8c.s(u02, l8c.u0(i5, h8cVar)), cn.M(22.0f), cn.M(22.0f));
        f(imageView, i4, X);
        imageView.setBackground(new ky9(X));
        int i6 = l8c.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        n9c.s(imageView, i6, h8cVar, mode);
        anf.a(imageView);
        imageView.setContentDescription(xo6.M0(2131754874, null));
        imageView.setOnClickListener(new q30(mb2Var, (byte) 15));
        frameLayout.addView(imageView, mgf.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable Z = l8c.Z(cn.M(22.0f), l8c.u0(i4, h8cVar));
        f(linearLayout, i4, Z);
        linearLayout.setBackground(new ky9(Z));
        frameLayout.addView(linearLayout, mgf.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231608);
        imageView2.setScaleType(scaleType);
        l4a d0 = l8c.d0(l8c.u0(i5, h8cVar), 1, -1);
        j9c M = n9c.M(i5);
        imageView2.setBackground(d0);
        n9c.j(imageView2, d0, null, M, h8cVar);
        n9c.s(imageView2, i6, h8cVar, mode);
        anf.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, mgf.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231591);
        imageView3.setScaleType(scaleType);
        l4a d02 = l8c.d0(l8c.u0(i5, h8cVar), 1, -1);
        j9c M2 = n9c.M(i5);
        imageView3.setBackground(d02);
        n9c.j(imageView3, d02, null, M2, h8cVar);
        n9c.s(imageView3, i6, h8cVar, mode);
        anf.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, mgf.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, mgf.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, mgf.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout3.addView(linearLayout2, mgf.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new ud(context));
        imageView4.setScaleType(scaleType);
        n9c.s(imageView4, i6, h8cVar, mode);
        l4a X2 = l8c.X(l8c.u0(i4, h8cVar), l8c.s(l8c.u0(i4, h8cVar), l8c.u0(i5, h8cVar)), cn.M(22.0f), cn.M(22.0f));
        f(imageView4, i4, X2);
        imageView4.setBackground(new ky9(X2));
        linearLayout2.addView(imageView4, mgf.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        anf.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable Z2 = l8c.Z(cn.M(22.0f), l8c.u0(i3, h8cVar));
        f(frameLayout5, i3, Z2);
        frameLayout5.setBackground(new ky9(Z2));
        frameLayout4.addView(frameLayout5, mgf.e(-2, 44, 81));
        oh4 oh4Var = new oh4(context, (byte) 2);
        oh4Var.setClipToOutline(true);
        oh4Var.setOutlineProvider(new tk((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        oh4Var.addView(linearLayout3);
        frameLayout5.addView(oh4Var, mgf.c(-1.0f, -1));
        o22 o22Var = new o22(context, 24);
        this.y = o22Var;
        o22Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        n9c.s(o22Var, i6, h8cVar, mode);
        l4a X3 = l8c.X(l8c.u0(i3, h8cVar), l8c.u0(i5, h8cVar), cn.M(20.0f), cn.M(20.0f));
        j9c M3 = n9c.M(i3);
        j9c M4 = n9c.M(i5);
        o22Var.setBackground(X3);
        n9c.j(o22Var, X3, M3, M4, h8cVar);
        o22Var.j(m22.e, false);
        linearLayout3.addView(o22Var, mgf.r(38, 38, 16));
        anf.a(o22Var);
        o22Var.setContentDescription("Emoji");
        o22Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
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
        n9c.s(imageView5, i6, h8cVar, mode);
        l4a X4 = l8c.X(l8c.u0(i3, h8cVar), l8c.u0(i5, h8cVar), cn.M(20.0f), cn.M(20.0f));
        j9c M5 = n9c.M(i3);
        j9c M6 = n9c.M(i5);
        imageView5.setBackground(X4);
        n9c.j(imageView5, X4, M5, M6, h8cVar);
        linearLayout3.addView(imageView5, mgf.t(38, 38, 16, 2, 0, 0, 0));
        anf.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, mgf.l(1.0f, 0, 44));
        z8c z8cVar = new z8c((byte) 14, context, this);
        this.K = z8cVar;
        z8cVar.setOrientation(0);
        z8cVar.setClipToPadding(false);
        z8cVar.setClipChildren(false);
        z8cVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout2.addView(z8cVar, mgf.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout2.addView(frameLayout6, mgf.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.M = imageView6;
        imageView6.f(2131624059, cn.M(16.0f), cn.M(16.0f), null);
        vj9 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(l8c.u0(i6, h8cVar), mode));
        ShapeDrawable Z3 = l8c.Z(cn.M(22.0f), l8c.u0(i4, h8cVar));
        f(imageView6, i4, Z3);
        imageView6.setBackground(new ky9(Z3));
        frameLayout6.addView((View) imageView6, mgf.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable Z4 = l8c.Z(cn.M(22.0f), l8c.u0(i4, h8cVar));
        f(frameLayout7, i4, Z4);
        frameLayout7.setBackground(new ky9(Z4));
        z8cVar.addView(frameLayout7, mgf.c(44.0f, -2));
        f0a f0aVar = new f0a(this, context, (byte) 0);
        f0aVar.setHorizontalScrollBarEnabled(false);
        f0aVar.setClipToOutline(true);
        f0aVar.setOutlineProvider(new tk((byte) 14));
        frameLayout7.addView(f0aVar, mgf.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        f0aVar.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231208, 1, false);
        b(2131231210, 2, false);
        b(2131231216, 16, false);
        b(2131231215, 8, false);
        b(2131231214, 256, false);
        b(2131231561, 4, false);
        b(2131231592, 16384, true);
        b(2131231593, 32768, true);
        gy9 gy9Var = new gy9(2131231590, h8cVar, context);
        this.W = gy9Var;
        gy9Var.c(i4);
        gy9Var.setContentDescription(xo6.M0(2131746001, null));
        gy9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(gy9Var, mgf.t(38, 38, 16, i, 0, 0, 0));
        gy9 gy9Var2 = new gy9(2131231558, h8cVar, context);
        this.T = gy9Var2;
        gy9Var2.c(i4);
        gy9Var2.setContentDescription(xo6.M0(2131745569, null));
        gy9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(gy9Var2, mgf.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        ShapeDrawable Z5 = l8c.Z(cn.M(22.0f), l8c.u0(i4, h8cVar));
        f(linearLayout5, i4, Z5);
        linearLayout5.setBackground(new ky9(Z5));
        z8cVar.addView(linearLayout5, mgf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gy9 gy9Var3 = new gy9(2131231758, h8cVar, context);
        this.S = gy9Var3;
        gy9Var3.c(i4);
        gy9Var3.setContentDescription(xo6.M0(2131751667, null));
        gy9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(gy9Var3, mgf.r(38, 38, 16));
        gy9 gy9Var4 = new gy9(2131232092, h8cVar, context);
        this.U = gy9Var4;
        gy9Var4.c(i4);
        gy9Var4.setContentDescription(xo6.M0(2131754857, null));
        gy9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(gy9Var4, mgf.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        ShapeDrawable Z6 = l8c.Z(cn.M(22.0f), l8c.u0(i4, h8cVar));
        f(linearLayout6, i4, Z6);
        linearLayout6.setBackground(new ky9(Z6));
        z8cVar.addView(linearLayout6, mgf.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gy9 gy9Var5 = new gy9(2131231579, h8cVar, context);
        this.V = gy9Var5;
        gy9Var5.c(i4);
        gy9Var5.d();
        arrayList.add(gy9Var5);
        gy9Var5.setContentDescription(xo6.M0(2131754859, null));
        gy9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(gy9Var5, mgf.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        ShapeDrawable Z7 = l8c.Z(cn.M(22.0f), l8c.u0(i4, h8cVar));
        f(linearLayout7, i4, Z7);
        linearLayout7.setBackground(new ky9(Z7));
        z8cVar.addView(linearLayout7, 0, mgf.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        gy9 gy9Var6 = new gy9(2131231502, h8cVar, context);
        gy9Var6.setImageDrawable(new ud(context));
        gy9Var6.c(i4);
        gy9Var6.setContentDescription(xo6.M0(2131755003, null));
        gy9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(gy9Var6, mgf.r(38, 38, 16));
        qo3 qo3Var = new qo3(this, context, h8cVar);
        this.J = qo3Var;
        int i7 = l8c.Je;
        ShapeDrawable Z8 = l8c.Z(cn.M(22.0f), l8c.u0(i7, h8cVar));
        f(qo3Var, i7, Z8);
        qo3Var.setBackground(new ky9(Z8));
        anf.a(qo3Var);
        linearLayout2.addView(qo3Var, mgf.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        qo3Var.setContentDescription("Send");
        qo3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                mb2 mb2Var2 = mb2Var;
                switch (b) {
                    case 0:
                        qb2 qb2Var = mb2Var2.a;
                        qb2Var.N.b5();
                        qb2Var.t0();
                        return;
                    case 1:
                        mb2Var2.a.N.h4(view3);
                        return;
                    case 2:
                        mb2Var2.a.N.i4();
                        return;
                    case 3:
                        mb2Var2.a.N.f4();
                        return;
                    case 4:
                        mb2Var2.a.N.j4();
                        return;
                    case 5:
                        qb2 qb2Var2 = mb2Var2.a;
                        sz9 k2 = qb2Var2.N.k2();
                        if (k2 != null) {
                            TL_iv.RichMessage a = k2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(qb2Var2.getContext(), qb2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new hj2(k2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        mb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        py9 py9Var = mb2Var2.a.N.U3;
                        if (py9Var != null) {
                            py9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        py9 py9Var2 = mb2Var2.a.N.U3;
                        if (py9Var2 != null) {
                            py9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        qb2 qb2Var3 = mb2Var2.a;
                        new jw9(qb2Var3.M, qb2Var3.c, new hj2(mb2Var2, (byte) 21), qb2Var3.getContext()).show();
                        return;
                    case 10:
                        mb2Var2.a.q0();
                        return;
                    default:
                        qb2 qb2Var4 = mb2Var2.a;
                        qb2Var4.N.m4 = null;
                        qb2Var4.k0(90, 0);
                        return;
                }
            }
        });
        qo3Var.setOnLongClickListener(new av(mb2Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.H;
        gy9 gy9Var = new gy9(i, this.b, linearLayout.getContext());
        gy9Var.c(l8c.X5);
        if (z) {
            gy9Var.d();
            this.c0.add(gy9Var);
        }
        gy9Var.setTag(Integer.valueOf(i2));
        gy9Var.setContentDescription(ly9.k0(i2));
        gy9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(gy9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(gy9Var, mgf.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        gy9 gy9Var = new gy9(i, this.b, getContext());
        gy9Var.c(l8c.Hl);
        if (z) {
            gy9Var.d();
            this.c0.add(gy9Var);
        }
        gy9Var.setTag(Integer.valueOf(i2));
        gy9Var.setContentDescription(ly9.m0(i2));
        gy9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                g0a.this.a.a.N.g4(i2);
            }
        });
        this.b0.add(gy9Var);
        LinearLayout linearLayout = this.N;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(gy9Var, mgf.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gy9 gy9Var = (gy9) obj;
            int intValue = ((Integer) gy9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            gy9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                gy9Var.setEnabled(z5);
            }
        }
        gy9 gy9Var2 = this.S;
        gy9Var2.setSelected(z);
        gy9 gy9Var3 = this.U;
        gy9Var3.setSelected(z2);
        gy9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        gy9Var3.setEnabled(z3);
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
            gy9 gy9Var = (gy9) obj;
            if (i == ((Integer) gy9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            gy9Var.setSelected(z);
            if (z && i2 != 0) {
                gy9Var.e(i2);
            } else {
                gy9Var.a();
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
            yj9 yj9Var = this.M;
            if (z2) {
                yj9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(m93.h).start();
            } else {
                yj9Var.animate().cancel();
                yj9Var.setScaleX(f);
                yj9Var.setScaleY(f);
            }
            if (z) {
                i = l8c.k7;
            } else {
                i = l8c.A6;
            }
            yj9Var.setColorFilter(new PorterDuffColorFilter(l8c.u0(i, this.b), PorterDuff.Mode.SRC_IN));
            vj9 animatedDrawable = yj9Var.getAnimatedDrawable();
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
        h8c h8cVar = this.b;
        this.m0.add(Integer.valueOf(l8c.u0(i, h8cVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = l8c.s(l8c.u0(i, h8cVar), l8c.u0(l8c.c6, h8cVar));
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
        z8c z8cVar = this.K;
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
                M3 = cn.M(30.0f);
            }
            ViewPropertyAnimator duration = scaleY.translationY(M3).setDuration(420L);
            m93 m93Var = m93.h;
            duration.setInterpolator(m93Var).withEndAction(new Runnable(this) {
                public final g0a b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    g0a g0aVar = this.b;
                    switch (b) {
                        case 0:
                            if (g0aVar.e0 != 0) {
                                g0aVar.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (g0aVar.e0 != 1) {
                                g0aVar.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (g0aVar.e0 != 2) {
                                g0aVar.L.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            z8cVar.setVisibility(0);
            ViewPropertyAnimator animate2 = z8cVar.animate();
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
                M4 = cn.M(30.0f);
            }
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(m93Var).withEndAction(new Runnable(this) {
                public final g0a b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    g0a g0aVar = this.b;
                    switch (b) {
                        case 0:
                            if (g0aVar.e0 != 0) {
                                g0aVar.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (g0aVar.e0 != 1) {
                                g0aVar.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (g0aVar.e0 != 2) {
                                g0aVar.L.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(m93Var).withEndAction(new Runnable(this) {
                public final g0a b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    g0a g0aVar = this.b;
                    switch (b) {
                        case 0:
                            if (g0aVar.e0 != 0) {
                                g0aVar.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (g0aVar.e0 != 1) {
                                g0aVar.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (g0aVar.e0 != 2) {
                                g0aVar.L.setVisibility(8);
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
            M = cn.M(30.0f);
        }
        linearLayout.setTranslationY(M);
        if (i == 1) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        z8cVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        z8cVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        z8cVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        z8cVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = cn.M(30.0f);
        }
        z8cVar.setTranslationY(M2);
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

    public g22 getSendButton() {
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
        m22 m22Var;
        String str;
        if (z) {
            m22Var = m22.d;
        } else {
            m22Var = m22.e;
        }
        o22 o22Var = this.y;
        o22Var.j(m22Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        o22Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gy9) obj).setPremiumLocked(z);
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
        qo3 qo3Var = this.J;
        if (qo3Var.isEnabled() == z) {
            return;
        }
        qo3Var.setEnabled(z);
        ViewPropertyAnimator animate = qo3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        j19.t(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g0a.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
