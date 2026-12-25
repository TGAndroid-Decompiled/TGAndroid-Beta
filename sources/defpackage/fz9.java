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
public final class fz9 extends FrameLayout implements w6c {
    public final LinearLayout H;
    public final ImageView I;
    public final oo3 J;
    public final r7c K;
    public final FrameLayout L;
    public final yi9 M;
    public final LinearLayout N;
    public int O;
    public final LinearLayout P;
    public final LinearLayout Q;
    public final LinearLayout R;
    public final gx9 S;
    public final gx9 T;
    public final gx9 U;
    public final gx9 V;
    public final gx9 W;
    public final kb2 a;
    public final ArrayList a0;
    public final z6c b;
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
    public final m22 y;

    public fz9(Context context, final kb2 kb2Var) {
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
        this.a = kb2Var;
        z6c z6cVar = kb2Var.a.c;
        this.b = z6cVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = d7c.X5;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{d7c.u0(i3, z6cVar), d7c.q1(0.0f, d7c.u0(i3, z6cVar))});
        this.h0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, eff.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{d7c.q1(0.0f, d7c.u0(i3, z6cVar)), d7c.u0(i3, z6cVar)});
        this.i0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, eff.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, eff.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231249);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = d7c.Hl;
        int u0 = d7c.u0(i4, z6cVar);
        int u02 = d7c.u0(i4, z6cVar);
        int i5 = d7c.c6;
        k3a X = d7c.X(u0, d7c.s(u02, d7c.u0(i5, z6cVar)), cn.M(22.0f), cn.M(22.0f));
        f(imageView, i4, X);
        imageView.setBackground(new jx9(X));
        int i6 = d7c.A6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        f8c.s(imageView, i6, z6cVar, mode);
        slf.a(imageView);
        imageView.setContentDescription(uo6.M0(2131754874, null));
        imageView.setOnClickListener(new q30(kb2Var, (byte) 14));
        frameLayout.addView(imageView, eff.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable Z = d7c.Z(cn.M(22.0f), d7c.u0(i4, z6cVar));
        f(linearLayout, i4, Z);
        linearLayout.setBackground(new jx9(Z));
        frameLayout.addView(linearLayout, eff.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231608);
        imageView2.setScaleType(scaleType);
        k3a d0 = d7c.d0(d7c.u0(i5, z6cVar), 1, -1);
        b8c M = f8c.M(i5);
        imageView2.setBackground(d0);
        f8c.j(imageView2, d0, null, M, z6cVar);
        f8c.s(imageView2, i6, z6cVar, mode);
        slf.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, eff.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231591);
        imageView3.setScaleType(scaleType);
        k3a d02 = d7c.d0(d7c.u0(i5, z6cVar), 1, -1);
        b8c M2 = f8c.M(i5);
        imageView3.setBackground(d02);
        f8c.j(imageView3, d02, null, M2, z6cVar);
        f8c.s(imageView3, i6, z6cVar, mode);
        slf.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, eff.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, eff.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, eff.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout3.addView(linearLayout2, eff.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new ud(context));
        imageView4.setScaleType(scaleType);
        f8c.s(imageView4, i6, z6cVar, mode);
        k3a X2 = d7c.X(d7c.u0(i4, z6cVar), d7c.s(d7c.u0(i4, z6cVar), d7c.u0(i5, z6cVar)), cn.M(22.0f), cn.M(22.0f));
        f(imageView4, i4, X2);
        imageView4.setBackground(new jx9(X2));
        linearLayout2.addView(imageView4, eff.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        slf.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable Z2 = d7c.Z(cn.M(22.0f), d7c.u0(i3, z6cVar));
        f(frameLayout5, i3, Z2);
        frameLayout5.setBackground(new jx9(Z2));
        frameLayout4.addView(frameLayout5, eff.e(-2, 44, 81));
        mh4 mh4Var = new mh4(context, (byte) 2);
        mh4Var.setClipToOutline(true);
        mh4Var.setOutlineProvider(new tk((byte) 13));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.H = linearLayout3;
        linearLayout3.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        mh4Var.addView(linearLayout3);
        frameLayout5.addView(mh4Var, eff.c(-1.0f, -1));
        m22 m22Var = new m22(context, 24);
        this.y = m22Var;
        m22Var.setPadding(cn.M(7.0f), cn.M(7.0f), cn.M(7.0f), cn.M(7.0f));
        f8c.s(m22Var, i6, z6cVar, mode);
        k3a X3 = d7c.X(d7c.u0(i3, z6cVar), d7c.u0(i5, z6cVar), cn.M(20.0f), cn.M(20.0f));
        b8c M3 = f8c.M(i3);
        b8c M4 = f8c.M(i5);
        m22Var.setBackground(X3);
        f8c.j(m22Var, X3, M3, M4, z6cVar);
        m22Var.j(k22.e, false);
        linearLayout3.addView(m22Var, eff.r(38, 38, 16));
        slf.a(m22Var);
        m22Var.setContentDescription("Emoji");
        m22Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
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
        f8c.s(imageView5, i6, z6cVar, mode);
        k3a X4 = d7c.X(d7c.u0(i3, z6cVar), d7c.u0(i5, z6cVar), cn.M(20.0f), cn.M(20.0f));
        b8c M5 = f8c.M(i3);
        b8c M6 = f8c.M(i5);
        imageView5.setBackground(X4);
        f8c.j(imageView5, X4, M5, M6, z6cVar);
        linearLayout3.addView(imageView5, eff.t(38, 38, 16, 2, 0, 0, 0));
        slf.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, eff.l(1.0f, 0, 44));
        r7c r7cVar = new r7c((byte) 14, context, this);
        this.K = r7cVar;
        r7cVar.setOrientation(0);
        r7cVar.setClipToPadding(false);
        r7cVar.setClipChildren(false);
        r7cVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout2.addView(r7cVar, eff.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.L = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
        frameLayout2.addView(frameLayout6, eff.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.M = imageView6;
        imageView6.f(2131624059, cn.M(16.0f), cn.M(16.0f), null);
        vi9 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.G(0);
            animatedDrawable.L(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(d7c.u0(i6, z6cVar), mode));
        ShapeDrawable Z3 = d7c.Z(cn.M(22.0f), d7c.u0(i4, z6cVar));
        f(imageView6, i4, Z3);
        imageView6.setBackground(new jx9(Z3));
        frameLayout6.addView((View) imageView6, eff.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable Z4 = d7c.Z(cn.M(22.0f), d7c.u0(i4, z6cVar));
        f(frameLayout7, i4, Z4);
        frameLayout7.setBackground(new jx9(Z4));
        r7cVar.addView(frameLayout7, eff.c(44.0f, -2));
        ez9 ez9Var = new ez9(this, context, (byte) 0);
        ez9Var.setHorizontalScrollBarEnabled(false);
        ez9Var.setClipToOutline(true);
        ez9Var.setOutlineProvider(new tk((byte) 14));
        frameLayout7.addView(ez9Var, eff.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.N = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        ez9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231208, 1, false);
        b(2131231210, 2, false);
        b(2131231216, 16, false);
        b(2131231215, 8, false);
        b(2131231214, 256, false);
        b(2131231561, 4, false);
        b(2131231592, 16384, true);
        b(2131231593, 32768, true);
        gx9 gx9Var = new gx9(2131231590, z6cVar, context);
        this.W = gx9Var;
        gx9Var.c(i4);
        gx9Var.setContentDescription(uo6.M0(2131746004, null));
        gx9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(gx9Var, eff.t(38, 38, 16, i, 0, 0, 0));
        gx9 gx9Var2 = new gx9(2131231558, z6cVar, context);
        this.T = gx9Var2;
        gx9Var2.c(i4);
        gx9Var2.setContentDescription(uo6.M0(2131745572, null));
        gx9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(gx9Var2, eff.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.Q = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        ShapeDrawable Z5 = d7c.Z(cn.M(22.0f), d7c.u0(i4, z6cVar));
        f(linearLayout5, i4, Z5);
        linearLayout5.setBackground(new jx9(Z5));
        r7cVar.addView(linearLayout5, eff.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gx9 gx9Var3 = new gx9(2131231758, z6cVar, context);
        this.S = gx9Var3;
        gx9Var3.c(i4);
        gx9Var3.setContentDescription(uo6.M0(2131751667, null));
        gx9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(gx9Var3, eff.r(38, 38, 16));
        gx9 gx9Var4 = new gx9(2131232092, z6cVar, context);
        this.U = gx9Var4;
        gx9Var4.c(i4);
        gx9Var4.setContentDescription(uo6.M0(2131754857, null));
        gx9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(gx9Var4, eff.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        ShapeDrawable Z6 = d7c.Z(cn.M(22.0f), d7c.u0(i4, z6cVar));
        f(linearLayout6, i4, Z6);
        linearLayout6.setBackground(new jx9(Z6));
        r7cVar.addView(linearLayout6, eff.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        gx9 gx9Var5 = new gx9(2131231579, z6cVar, context);
        this.V = gx9Var5;
        gx9Var5.c(i4);
        gx9Var5.d();
        arrayList.add(gx9Var5);
        gx9Var5.setContentDescription(uo6.M0(2131754859, null));
        gx9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(gx9Var5, eff.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.P = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        ShapeDrawable Z7 = d7c.Z(cn.M(22.0f), d7c.u0(i4, z6cVar));
        f(linearLayout7, i4, Z7);
        linearLayout7.setBackground(new jx9(Z7));
        r7cVar.addView(linearLayout7, 0, eff.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        gx9 gx9Var6 = new gx9(2131231502, z6cVar, context);
        gx9Var6.setImageDrawable(new ud(context));
        gx9Var6.c(i4);
        gx9Var6.setContentDescription(uo6.M0(2131755003, null));
        gx9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(gx9Var6, eff.r(38, 38, 16));
        oo3 oo3Var = new oo3(this, context, z6cVar);
        this.J = oo3Var;
        int i7 = d7c.Je;
        ShapeDrawable Z8 = d7c.Z(cn.M(22.0f), d7c.u0(i7, z6cVar));
        f(oo3Var, i7, Z8);
        oo3Var.setBackground(new jx9(Z8));
        slf.a(oo3Var);
        linearLayout2.addView(oo3Var, eff.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        oo3Var.setContentDescription("Send");
        oo3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                kb2 kb2Var2 = kb2Var;
                switch (b) {
                    case 0:
                        ob2 ob2Var = kb2Var2.a;
                        ob2Var.N.c5();
                        ob2Var.t0();
                        return;
                    case 1:
                        kb2Var2.a.N.i4(view3);
                        return;
                    case 2:
                        kb2Var2.a.N.j4();
                        return;
                    case 3:
                        kb2Var2.a.N.g4();
                        return;
                    case 4:
                        kb2Var2.a.N.k4();
                        return;
                    case 5:
                        ob2 ob2Var2 = kb2Var2.a;
                        ry9 l2 = ob2Var2.N.l2();
                        if (l2 != null) {
                            TL_iv.RichMessage a = l2.a();
                            if (!a.blocks.isEmpty()) {
                                a1 a1Var = new a1(ob2Var2.getContext(), ob2Var2.c);
                                a1Var.k1(a);
                                a1Var.e2 = new fj2(l2, (byte) 20);
                                a1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        kb2Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ox9 ox9Var = kb2Var2.a.N.U3;
                        if (ox9Var != null) {
                            ox9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ox9 ox9Var2 = kb2Var2.a.N.U3;
                        if (ox9Var2 != null) {
                            ox9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        ob2 ob2Var3 = kb2Var2.a;
                        new iv9(ob2Var3.M, ob2Var3.c, new fj2(kb2Var2, (byte) 21), ob2Var3.getContext()).show();
                        return;
                    case 10:
                        kb2Var2.a.q0();
                        return;
                    default:
                        ob2 ob2Var4 = kb2Var2.a;
                        ob2Var4.N.m4 = null;
                        ob2Var4.k0(90, 0);
                        return;
                }
            }
        });
        oo3Var.setOnLongClickListener(new av(kb2Var, (byte) 15));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.H;
        gx9 gx9Var = new gx9(i, this.b, linearLayout.getContext());
        gx9Var.c(d7c.X5);
        if (z) {
            gx9Var.d();
            this.c0.add(gx9Var);
        }
        gx9Var.setTag(Integer.valueOf(i2));
        gx9Var.setContentDescription(kx9.k0(i2));
        gx9Var.setOnClickListener(new lb(this, i2, (byte) 6));
        this.a0.add(gx9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(gx9Var, eff.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        gx9 gx9Var = new gx9(i, this.b, getContext());
        gx9Var.c(d7c.Hl);
        if (z) {
            gx9Var.d();
            this.c0.add(gx9Var);
        }
        gx9Var.setTag(Integer.valueOf(i2));
        gx9Var.setContentDescription(kx9.m0(i2));
        gx9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                fz9.this.a.a.N.h4(i2);
            }
        });
        this.b0.add(gx9Var);
        LinearLayout linearLayout = this.N;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(gx9Var, eff.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.b0;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            gx9 gx9Var = (gx9) obj;
            int intValue = ((Integer) gx9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            gx9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                gx9Var.setEnabled(z5);
            }
        }
        gx9 gx9Var2 = this.S;
        gx9Var2.setSelected(z);
        gx9 gx9Var3 = this.U;
        gx9Var3.setSelected(z2);
        gx9Var2.setEnabled(z3);
        this.T.setEnabled(z4);
        gx9Var3.setEnabled(z3);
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
            gx9 gx9Var = (gx9) obj;
            if (i == ((Integer) gx9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            gx9Var.setSelected(z);
            if (z && i2 != 0) {
                gx9Var.e(i2);
            } else {
                gx9Var.a();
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
            yi9 yi9Var = this.M;
            if (z2) {
                yi9Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(k93.h).start();
            } else {
                yi9Var.animate().cancel();
                yi9Var.setScaleX(f);
                yi9Var.setScaleY(f);
            }
            if (z) {
                i = d7c.k7;
            } else {
                i = d7c.A6;
            }
            yi9Var.setColorFilter(new PorterDuffColorFilter(d7c.u0(i, this.b), PorterDuff.Mode.SRC_IN));
            vi9 animatedDrawable = yi9Var.getAnimatedDrawable();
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
        z6c z6cVar = this.b;
        this.m0.add(Integer.valueOf(d7c.u0(i, z6cVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = d7c.s(d7c.u0(i, z6cVar), d7c.u0(d7c.c6, z6cVar));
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
        r7c r7cVar = this.K;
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
            k93 k93Var = k93.h;
            duration.setInterpolator(k93Var).withEndAction(new Runnable(this) {
                public final fz9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    fz9 fz9Var = this.b;
                    switch (b) {
                        case 0:
                            if (fz9Var.e0 != 0) {
                                fz9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (fz9Var.e0 != 1) {
                                fz9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (fz9Var.e0 != 2) {
                                fz9Var.L.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            r7cVar.setVisibility(0);
            ViewPropertyAnimator animate2 = r7cVar.animate();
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
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(k93Var).withEndAction(new Runnable(this) {
                public final fz9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    fz9 fz9Var = this.b;
                    switch (b) {
                        case 0:
                            if (fz9Var.e0 != 0) {
                                fz9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (fz9Var.e0 != 1) {
                                fz9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (fz9Var.e0 != 2) {
                                fz9Var.L.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(k93Var).withEndAction(new Runnable(this) {
                public final fz9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    fz9 fz9Var = this.b;
                    switch (b) {
                        case 0:
                            if (fz9Var.e0 != 0) {
                                fz9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (fz9Var.e0 != 1) {
                                fz9Var.K.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (fz9Var.e0 != 2) {
                                fz9Var.L.setVisibility(8);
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
        r7cVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        r7cVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        r7cVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        r7cVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = cn.M(30.0f);
        }
        r7cVar.setTranslationY(M2);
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

    public e22 getSendButton() {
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
        k22 k22Var;
        String str;
        if (z) {
            k22Var = k22.d;
        } else {
            k22Var = k22.e;
        }
        m22 m22Var = this.y;
        m22Var.j(k22Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        m22Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.c0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((gx9) obj).setPremiumLocked(z);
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
        oo3 oo3Var = this.J;
        if (oo3Var.isEnabled() == z) {
            return;
        }
        oo3Var.setEnabled(z);
        ViewPropertyAnimator animate = oo3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        k09.t(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fz9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
