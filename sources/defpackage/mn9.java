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
public final class mn9 extends FrameLayout implements vsb {
    public final LinearLayout E;
    public final ImageView F;
    public final ij3 G;
    public final qtb H;
    public final FrameLayout I;
    public final u69 J;
    public final LinearLayout K;
    public int L;
    public final LinearLayout M;
    public final LinearLayout N;
    public final LinearLayout O;
    public final ml9 P;
    public final ml9 Q;
    public final ml9 R;
    public final ml9 S;
    public final ml9 T;
    public final ArrayList U;
    public final ArrayList V;
    public final ArrayList W;
    public final s82 a;
    public boolean a0;
    public final ysb b;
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
    public final wz1 y;

    public mn9(Context context, final s82 s82Var) {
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
        this.a = s82Var;
        ysb ysbVar = s82Var.a.c;
        this.b = ysbVar;
        setClipChildren(false);
        setClipToPadding(false);
        View view = new View(context);
        this.c = view;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        int i3 = ctb.d6;
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{ctb.v0(i3, ysbVar), ctb.p1(0.0f, ctb.v0(i3, ysbVar))});
        this.e0 = gradientDrawable;
        view.setBackground(gradientDrawable);
        addView(view, uxe.e(-1, 68, 55));
        View view2 = new View(context);
        this.d = view2;
        GradientDrawable gradientDrawable2 = new GradientDrawable(orientation, new int[]{ctb.p1(0.0f, ctb.v0(i3, ysbVar)), ctb.v0(i3, ysbVar)});
        this.f0 = gradientDrawable2;
        view2.setBackground(gradientDrawable2);
        addView(view2, uxe.e(-1, 68, 87));
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        addView(frameLayout, uxe.e(-1, -1, 55));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231246);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        int i4 = ctb.Pl;
        int v0 = ctb.v0(i4, ysbVar);
        int v02 = ctb.v0(i4, ysbVar);
        int i5 = ctb.i6;
        rf0 Z = ctb.Z(v0, ctb.v(v02, ctb.v0(i5, ysbVar)), gl.M(22.0f), gl.M(22.0f));
        f(imageView, i4, Z);
        imageView.setBackground(new pl9(Z));
        int i6 = ctb.G6;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        aub.s(imageView, i6, ysbVar, mode);
        f4f.a(imageView);
        imageView.setContentDescription(ve6.M0(2131754874, null));
        imageView.setOnClickListener(new i10(s82Var, (byte) 14));
        frameLayout.addView(imageView, uxe.d(44, 44.0f, 51, 8.0f, 8.0f, 8.0f, 8.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.h = linearLayout;
        linearLayout.setOrientation(0);
        ShapeDrawable b0 = ctb.b0(gl.M(22.0f), ctb.v0(i4, ysbVar));
        f(linearLayout, i4, b0);
        linearLayout.setBackground(new pl9(b0));
        frameLayout.addView(linearLayout, uxe.d(82, 44.0f, 53, 8.0f, 8.0f, 8.0f, 8.0f));
        ImageView imageView2 = new ImageView(context);
        this.n = imageView2;
        imageView2.setImageResource(2131231605);
        imageView2.setScaleType(scaleType);
        rf0 f0 = ctb.f0(ctb.v0(i5, ysbVar), 1, -1);
        wtb M = aub.M(i5);
        imageView2.setBackground(f0);
        aub.j(imageView2, f0, null, M, ysbVar);
        aub.s(imageView2, i6, ysbVar, mode);
        f4f.a(imageView2);
        imageView2.setContentDescription("Undo");
        imageView2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView2, uxe.r(41, 41, 16));
        ImageView imageView3 = new ImageView(context);
        this.r = imageView3;
        imageView3.setImageResource(2131231588);
        imageView3.setScaleType(scaleType);
        rf0 f02 = ctb.f0(ctb.v0(i5, ysbVar), 1, -1);
        wtb M2 = aub.M(i5);
        imageView3.setBackground(f02);
        aub.j(imageView3, f02, null, M2, ysbVar);
        aub.s(imageView3, i6, ysbVar, mode);
        f4f.a(imageView3);
        imageView3.setContentDescription("Redo");
        imageView3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout.addView(imageView3, uxe.r(41, 41, 16));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.setClipChildren(false);
        frameLayout2.setClipToPadding(false);
        addView(frameLayout2, uxe.e(-1, -1, 87));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.w = frameLayout3;
        frameLayout3.setClipChildren(false);
        frameLayout3.setClipToPadding(false);
        frameLayout2.addView(frameLayout3, uxe.e(-1, 60, 87));
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.x = linearLayout2;
        linearLayout2.setClipToPadding(false);
        linearLayout2.setClipChildren(false);
        linearLayout2.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout3.addView(linearLayout2, uxe.e(-1, 60, 87));
        ImageView imageView4 = new ImageView(context);
        imageView4.setImageDrawable(new gc(context));
        imageView4.setScaleType(scaleType);
        aub.s(imageView4, i6, ysbVar, mode);
        rf0 Z2 = ctb.Z(ctb.v0(i4, ysbVar), ctb.v(ctb.v0(i4, ysbVar), ctb.v0(i5, ysbVar)), gl.M(22.0f), gl.M(22.0f));
        f(imageView4, i4, Z2);
        imageView4.setBackground(new pl9(Z2));
        linearLayout2.addView(imageView4, uxe.q(44, 44, 0.0f, 19, 0, 0, 8, 0));
        f4f.a(imageView4);
        imageView4.setContentDescription("AI");
        imageView4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        FrameLayout frameLayout4 = new FrameLayout(context);
        frameLayout4.setClipToPadding(false);
        frameLayout4.setClipChildren(false);
        FrameLayout frameLayout5 = new FrameLayout(context);
        ShapeDrawable b02 = ctb.b0(gl.M(22.0f), ctb.v0(i3, ysbVar));
        f(frameLayout5, i3, b02);
        frameLayout5.setBackground(new pl9(b02));
        frameLayout4.addView(frameLayout5, uxe.e(-2, 44, 81));
        gb4 gb4Var = new gb4(context, (byte) 2);
        gb4Var.setClipToOutline(true);
        gb4Var.setOutlineProvider(new xi((byte) 15));
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.E = linearLayout3;
        linearLayout3.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        linearLayout3.setOrientation(0);
        gb4Var.addView(linearLayout3);
        frameLayout5.addView(gb4Var, uxe.c(-1.0f, -1));
        wz1 wz1Var = new wz1(context, 24);
        this.y = wz1Var;
        wz1Var.setPadding(gl.M(7.0f), gl.M(7.0f), gl.M(7.0f), gl.M(7.0f));
        aub.s(wz1Var, i6, ysbVar, mode);
        rf0 Z3 = ctb.Z(ctb.v0(i3, ysbVar), ctb.v0(i5, ysbVar), gl.M(20.0f), gl.M(20.0f));
        wtb M3 = aub.M(i3);
        wtb M4 = aub.M(i5);
        wz1Var.setBackground(Z3);
        aub.j(wz1Var, Z3, M3, M4, ysbVar);
        wz1Var.j(uz1.e, false);
        linearLayout3.addView(wz1Var, uxe.r(38, 38, 16));
        f4f.a(wz1Var);
        wz1Var.setContentDescription("Emoji");
        wz1Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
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
        aub.s(imageView5, i6, ysbVar, mode);
        rf0 Z4 = ctb.Z(ctb.v0(i3, ysbVar), ctb.v0(i5, ysbVar), gl.M(20.0f), gl.M(20.0f));
        wtb M5 = aub.M(i3);
        wtb M6 = aub.M(i5);
        imageView5.setBackground(Z4);
        aub.j(imageView5, Z4, M5, M6, ysbVar);
        linearLayout3.addView(imageView5, uxe.t(38, 38, 16, 2, 0, 0, 0));
        f4f.a(imageView5);
        imageView5.setContentDescription("Attach");
        imageView5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout2.addView(frameLayout4, uxe.l(1.0f, 0, 44));
        qtb qtbVar = new qtb((byte) 14, context, this);
        this.H = qtbVar;
        qtbVar.setOrientation(0);
        qtbVar.setClipToPadding(false);
        qtbVar.setClipChildren(false);
        qtbVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(qtbVar, uxe.e(-2, 60, 81));
        FrameLayout frameLayout6 = new FrameLayout(context);
        this.I = frameLayout6;
        frameLayout6.setClipChildren(false);
        frameLayout6.setClipToPadding(false);
        frameLayout6.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
        frameLayout2.addView(frameLayout6, uxe.e(80, 60, 81));
        ?? imageView6 = new ImageView(context);
        this.J = imageView6;
        imageView6.f(2131624043, gl.M(16.0f), gl.M(16.0f), null);
        r69 animatedDrawable = imageView6.getAnimatedDrawable();
        if (animatedDrawable != null) {
            animatedDrawable.h = true;
            animatedDrawable.F(0);
            animatedDrawable.K(0);
        }
        imageView6.setScaleType(scaleType);
        imageView6.setColorFilter(new PorterDuffColorFilter(ctb.v0(i6, ysbVar), mode));
        ShapeDrawable b03 = ctb.b0(gl.M(22.0f), ctb.v0(i4, ysbVar));
        f(imageView6, i4, b03);
        imageView6.setBackground(new pl9(b03));
        frameLayout6.addView((View) imageView6, uxe.e(-1, -1, 119));
        FrameLayout frameLayout7 = new FrameLayout(context);
        ShapeDrawable b04 = ctb.b0(gl.M(22.0f), ctb.v0(i4, ysbVar));
        f(frameLayout7, i4, b04);
        frameLayout7.setBackground(new pl9(b04));
        qtbVar.addView(frameLayout7, uxe.c(44.0f, -2));
        ln9 ln9Var = new ln9(this, context, (byte) 0);
        ln9Var.setHorizontalScrollBarEnabled(false);
        ln9Var.setClipToOutline(true);
        ln9Var.setOutlineProvider(new xi((byte) 16));
        frameLayout7.addView(ln9Var, uxe.c(-1.0f, -1));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.K = linearLayout4;
        linearLayout4.setOrientation(0);
        linearLayout4.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        ln9Var.addView(linearLayout4, new FrameLayout.LayoutParams(-2, -1));
        b(2131231205, 1, false);
        b(2131231207, 2, false);
        b(2131231213, 16, false);
        b(2131231212, 8, false);
        b(2131231211, 256, false);
        b(2131231558, 4, false);
        b(2131231589, 16384, true);
        b(2131231590, 32768, true);
        ml9 ml9Var = new ml9(2131231587, ysbVar, context);
        this.T = ml9Var;
        ml9Var.c(i4);
        ml9Var.setContentDescription(ve6.M0(2131746159, null));
        ml9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i = 0;
        } else {
            i = 2;
        }
        linearLayout4.addView(ml9Var, uxe.t(38, 38, 16, i, 0, 0, 0));
        ml9 ml9Var2 = new ml9(2131231555, ysbVar, context);
        this.Q = ml9Var2;
        ml9Var2.c(i4);
        ml9Var2.setContentDescription(ve6.M0(2131745730, null));
        ml9Var2.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        if (linearLayout4.getChildCount() == 0) {
            i2 = 0;
        } else {
            i2 = 2;
        }
        linearLayout4.addView(ml9Var2, uxe.t(38, 38, 16, i2, 0, 0, 0));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.N = linearLayout5;
        linearLayout5.setOrientation(0);
        linearLayout5.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        ShapeDrawable b05 = ctb.b0(gl.M(22.0f), ctb.v0(i4, ysbVar));
        f(linearLayout5, i4, b05);
        linearLayout5.setBackground(new pl9(b05));
        qtbVar.addView(linearLayout5, uxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        ml9 ml9Var3 = new ml9(2131231752, ysbVar, context);
        this.P = ml9Var3;
        ml9Var3.c(i4);
        ml9Var3.setContentDescription(ve6.M0(2131751701, null));
        ml9Var3.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(ml9Var3, uxe.r(38, 38, 16));
        ml9 ml9Var4 = new ml9(2131232085, ysbVar, context);
        this.R = ml9Var4;
        ml9Var4.c(i4);
        ml9Var4.setContentDescription(ve6.M0(2131754857, null));
        ml9Var4.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout5.addView(ml9Var4, uxe.r(38, 38, 16));
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.O = linearLayout6;
        linearLayout6.setOrientation(0);
        linearLayout6.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        ShapeDrawable b06 = ctb.b0(gl.M(22.0f), ctb.v0(i4, ysbVar));
        f(linearLayout6, i4, b06);
        linearLayout6.setBackground(new pl9(b06));
        qtbVar.addView(linearLayout6, uxe.d(-2, 44.0f, 80, 8.0f, 0.0f, 0.0f, 0.0f));
        ml9 ml9Var5 = new ml9(2131231576, ysbVar, context);
        this.S = ml9Var5;
        ml9Var5.c(i4);
        ml9Var5.d();
        arrayList.add(ml9Var5);
        ml9Var5.setContentDescription(ve6.M0(2131754859, null));
        ml9Var5.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout6.addView(ml9Var5, uxe.r(38, 38, 16));
        LinearLayout linearLayout7 = new LinearLayout(context);
        this.M = linearLayout7;
        linearLayout7.setOrientation(0);
        linearLayout7.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        ShapeDrawable b07 = ctb.b0(gl.M(22.0f), ctb.v0(i4, ysbVar));
        f(linearLayout7, i4, b07);
        linearLayout7.setBackground(new pl9(b07));
        qtbVar.addView(linearLayout7, 0, uxe.d(-2, 44.0f, 80, 0.0f, 0.0f, 8.0f, 0.0f));
        ml9 ml9Var6 = new ml9(2131231499, ysbVar, context);
        ml9Var6.setImageDrawable(new gc(context));
        ml9Var6.c(i4);
        ml9Var6.setContentDescription(ve6.M0(2131755003, null));
        ml9Var6.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        linearLayout7.addView(ml9Var6, uxe.r(38, 38, 16));
        ij3 ij3Var = new ij3(this, context, ysbVar);
        this.G = ij3Var;
        int i7 = ctb.Pe;
        ShapeDrawable b08 = ctb.b0(gl.M(22.0f), ctb.v0(i7, ysbVar));
        f(ij3Var, i7, b08);
        ij3Var.setBackground(new pl9(b08));
        f4f.a(ij3Var);
        linearLayout2.addView(ij3Var, uxe.q(44, 44, 0.0f, 5, 8, 0, 0, 0));
        ij3Var.setContentDescription("Send");
        ij3Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view3) {
                byte b = r2;
                s82 s82Var2 = s82Var;
                switch (b) {
                    case 0:
                        w82 w82Var = s82Var2.a;
                        w82Var.K.Z4();
                        w82Var.t0();
                        return;
                    case 1:
                        s82Var2.a.K.f4(view3);
                        return;
                    case 2:
                        s82Var2.a.K.g4();
                        return;
                    case 3:
                        s82Var2.a.K.d4();
                        return;
                    case 4:
                        s82Var2.a.K.h4();
                        return;
                    case 5:
                        w82 w82Var2 = s82Var2.a;
                        ym9 i22 = w82Var2.K.i2();
                        if (i22 != null) {
                            TL_iv.RichMessage a = i22.a();
                            if (!a.blocks.isEmpty()) {
                                b1 b1Var = new b1(w82Var2.getContext(), w82Var2.c);
                                b1Var.j1(a);
                                b1Var.b2 = new wf2(i22, (byte) 20);
                                b1Var.show();
                                return;
                            }
                            return;
                        }
                        return;
                    case 6:
                        s82Var2.a.W(true, 0, 0, 0L, false);
                        return;
                    case 7:
                        ul9 ul9Var = s82Var2.a.K.R3;
                        if (ul9Var != null) {
                            ul9Var.k();
                            return;
                        }
                        return;
                    case 8:
                        ul9 ul9Var2 = s82Var2.a.K.R3;
                        if (ul9Var2 != null) {
                            ul9Var2.i();
                            return;
                        }
                        return;
                    case 9:
                        w82 w82Var3 = s82Var2.a;
                        new qj9(w82Var3.J, w82Var3.c, new wf2(s82Var2, (byte) 21), w82Var3.getContext()).show();
                        return;
                    case 10:
                        s82Var2.a.q0();
                        return;
                    default:
                        w82 w82Var4 = s82Var2.a;
                        w82Var4.K.j4 = null;
                        w82Var4.k0(90, 0);
                        return;
                }
            }
        });
        ij3Var.setOnLongClickListener(new xs(s82Var, (byte) 14));
        g(0, false);
    }

    public final void a(int i, int i2, boolean z) {
        int i3;
        LinearLayout linearLayout = this.E;
        ml9 ml9Var = new ml9(i, this.b, linearLayout.getContext());
        ml9Var.c(ctb.d6);
        if (z) {
            ml9Var.d();
            this.W.add(ml9Var);
        }
        ml9Var.setTag(Integer.valueOf(i2));
        ml9Var.setContentDescription(ql9.c0(i2));
        ml9Var.setOnClickListener(new hb(this, i2, (byte) 6));
        this.U.add(ml9Var);
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(ml9Var, uxe.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void b(int i, final int i2, boolean z) {
        int i3;
        ml9 ml9Var = new ml9(i, this.b, getContext());
        ml9Var.c(ctb.Pl);
        if (z) {
            ml9Var.d();
            this.W.add(ml9Var);
        }
        ml9Var.setTag(Integer.valueOf(i2));
        ml9Var.setContentDescription(ql9.e0(i2));
        ml9Var.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                mn9.this.a.a.K.e4(i2);
            }
        });
        this.V.add(ml9Var);
        LinearLayout linearLayout = this.K;
        if (linearLayout.getChildCount() == 0) {
            i3 = 0;
        } else {
            i3 = 2;
        }
        linearLayout.addView(ml9Var, uxe.t(38, 38, 16, i3, 0, 0, 0));
    }

    public final void c(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        ArrayList arrayList = this.V;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ml9 ml9Var = (ml9) obj;
            int intValue = ((Integer) ml9Var.getTag()).intValue();
            if ((i & intValue) != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            ml9Var.setSelected(z6);
            if (intValue == 1 || intValue == 2) {
                ml9Var.setEnabled(z5);
            }
        }
        ml9 ml9Var2 = this.P;
        ml9Var2.setSelected(z);
        ml9 ml9Var3 = this.R;
        ml9Var3.setSelected(z2);
        ml9Var2.setEnabled(z3);
        this.Q.setEnabled(z4);
        ml9Var3.setEnabled(z3);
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
            ml9 ml9Var = (ml9) obj;
            if (i == ((Integer) ml9Var.getTag()).intValue()) {
                z = true;
            } else {
                z = false;
            }
            ml9Var.setSelected(z);
            if (z && i2 != 0) {
                ml9Var.e(i2);
            } else {
                ml9Var.a();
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
            u69 u69Var = this.J;
            if (z2) {
                u69Var.animate().scaleX(f).scaleY(f).setDuration(180L).setInterpolator(q53.h).start();
            } else {
                u69Var.animate().cancel();
                u69Var.setScaleX(f);
                u69Var.setScaleY(f);
            }
            if (z) {
                i = ctb.q7;
            } else {
                i = ctb.G6;
            }
            u69Var.setColorFilter(new PorterDuffColorFilter(ctb.v0(i, this.b), PorterDuff.Mode.SRC_IN));
            r69 animatedDrawable = u69Var.getAnimatedDrawable();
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
        ysb ysbVar = this.b;
        this.j0.add(Integer.valueOf(ctb.v0(i, ysbVar)));
        if (drawable instanceof RippleDrawable) {
            i2 = ctb.v(ctb.v0(i, ysbVar), ctb.v0(ctb.i6, ysbVar));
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
        qtb qtbVar = this.H;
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
            q53 q53Var = q53.h;
            duration.setInterpolator(q53Var).withEndAction(new Runnable(this) {
                public final mn9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    mn9 mn9Var = this.b;
                    switch (b) {
                        case 0:
                            if (mn9Var.b0 != 0) {
                                mn9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (mn9Var.b0 != 1) {
                                mn9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (mn9Var.b0 != 2) {
                                mn9Var.I.setVisibility(8);
                                return;
                            }
                            return;
                    }
                }
            }).start();
            qtbVar.setVisibility(0);
            ViewPropertyAnimator animate2 = qtbVar.animate();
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
            scaleY2.translationY(M4).setDuration(420L).setInterpolator(q53Var).withEndAction(new Runnable(this) {
                public final mn9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    mn9 mn9Var = this.b;
                    switch (b) {
                        case 0:
                            if (mn9Var.b0 != 0) {
                                mn9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (mn9Var.b0 != 1) {
                                mn9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (mn9Var.b0 != 2) {
                                mn9Var.I.setVisibility(8);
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
            scaleX3.scaleY(f16).setDuration(420L).setInterpolator(q53Var).withEndAction(new Runnable(this) {
                public final mn9 b;

                {
                    this.b = this;
                }

                @Override
                public final void run() {
                    byte b = r2;
                    mn9 mn9Var = this.b;
                    switch (b) {
                        case 0:
                            if (mn9Var.b0 != 0) {
                                mn9Var.x.setVisibility(8);
                                return;
                            }
                            return;
                        case 1:
                            if (mn9Var.b0 != 1) {
                                mn9Var.H.setVisibility(8);
                                return;
                            }
                            return;
                        default:
                            if (mn9Var.b0 != 2) {
                                mn9Var.I.setVisibility(8);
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
        qtbVar.setVisibility(i3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        qtbVar.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.8f;
        }
        qtbVar.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.8f;
        }
        qtbVar.setScaleY(f6);
        if (i == 1) {
            M2 = 0.0f;
        } else {
            M2 = gl.M(30.0f);
        }
        qtbVar.setTranslationY(M2);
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

    public pz1 getSendButton() {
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
        uz1 uz1Var;
        String str;
        if (z) {
            uz1Var = uz1.d;
        } else {
            uz1Var = uz1.e;
        }
        wz1 wz1Var = this.y;
        wz1Var.j(uz1Var, true);
        if (z) {
            str = "Keyboard";
        } else {
            str = "Emoji";
        }
        wz1Var.setContentDescription(str);
    }

    public void setPremiumLocked(boolean z) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ml9) obj).setPremiumLocked(z);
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
        ij3 ij3Var = this.G;
        if (ij3Var.isEnabled() == z) {
            return;
        }
        ij3Var.setEnabled(z);
        ViewPropertyAnimator animate = ij3Var.animate();
        if (z) {
            f = 1.0f;
        } else {
            f = 0.5f;
        }
        yo8.s(animate, f, 150L);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn9.updateColors():void");
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
