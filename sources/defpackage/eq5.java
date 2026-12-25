package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class eq5 extends j11 {
    public final byte R1 = 0;
    public final LinearLayout S1;
    public jtc T1;

    public eq5(Activity activity, z6c z6cVar, qy9 qy9Var) {
        super((Context) activity, (e) null, false, false, z6cVar);
        int i;
        E();
        this.t1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = d7c.xi;
        paint.setColor(d7c.u0(i2, z6cVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setPadding(cn.M(6.0f) + this.v0, 0, cn.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231610);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable I = d7c.I(cn.M(80.0f), d7c.u0(i2, z6cVar));
        b8c M = f8c.M(i2);
        imageView.setBackground(I);
        f8c.j(imageView, I, M, null, z6cVar);
        frameLayout.addView(imageView, eff.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(uo6.M0(2131745387, null));
        textView.setTypeface(cn.o());
        int i3 = d7c.A6;
        f8c.X(textView, i3, z6cVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, eff.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(uo6.M0(2131745388, null));
        f8c.X(textView2, i3, z6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, eff.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new s79(this, activity, 2131231873, uo6.M0(2131745395, null), (CharSequence) uo6.M0(2131745396, null)), eff.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = yuc.h(this.a).p();
        String M0 = uo6.M0(2131745392, null);
        if (p) {
            i = 2131745393;
        } else {
            i = 2131745394;
        }
        linearLayout.addView(new s79(this, activity, 2131231820, M0, (CharSequence) cn.H2(cn.R2(uo6.M0(i, null), -1, 0, new r47(this, p, qy9Var, (byte) 23), null), true)), eff.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        f8c.h(d7c.X6, z6cVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(cn.M(24.0f), cn.M(20.0f), cn.M(24.0f), cn.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(uo6.M0(2131745389, null));
        textView3.setTypeface(cn.o());
        f8c.X(textView3, i3, z6cVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, eff.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder K2 = cn.K2(cn.W2(uo6.M0(2131745390, null)), cn.H2(cn.R2(uo6.M0(2131745391, null), -1, 0, new ov9(this, (byte) 20), null), true), "%1$s");
        tj6 tj6Var = new tj6(activity, null);
        tj6Var.setText(K2);
        f8c.X(tj6Var, i3, z6cVar);
        f8c.G(tj6Var, d7c.Rc, z6cVar);
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setGravity(1);
        tj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout.addView(tj6Var, eff.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        f8c.X(textView4, d7c.Bi, z6cVar);
        textView4.setTypeface(cn.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(uo6.M0(2131745386, null));
        k3a e = v6c.e(d7c.u0(i2, z6cVar), 24.0f);
        b8c M2 = f8c.M(i2);
        b8c e2 = f8c.e(i2);
        textView4.setBackground(e);
        f8c.j(textView4, e, M2, e2, z6cVar);
        textView4.setOnClickListener(new uy8(this, (byte) 20));
        linearLayout.addView(textView4, eff.t(-1, 48, 0, 14, 22, 14, 14));
        this.T1.O(false);
    }

    public static r79 U0(Activity activity, TLObject tLObject, int i) {
        r79 r79Var = new r79(activity);
        r79Var.setRoundRadius(i / 2);
        le0 le0Var = new le0((z6c) null);
        le0Var.k(tLObject);
        r79Var.setImageDrawable(le0Var);
        r79Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return r79Var;
    }

    public static eq5 V0(Context context, e eVar, z6c z6cVar, x0 x0Var) {
        eq5 eq5Var = new eq5(context, z6cVar, x0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(eq5Var);
            }
            return eq5Var;
        }
        eq5Var.show();
        return eq5Var;
    }

    public static void W0(wx1 wx1Var, z6c z6cVar, Context context) {
        V0(context, wx1Var, z6cVar, null);
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        switch (this.R1) {
            case 0:
                jtc jtcVar = new jtc(this.m1, getContext(), this.a, 0, true, new m35(this, (byte) 10), this.K0);
                this.T1 = jtcVar;
                jtcVar.r = false;
                return jtcVar;
            case 1:
                jtc jtcVar2 = new jtc(un9Var, getContext(), this.a, 0, true, new my8(this, (byte) 12), this.K0);
                this.T1 = jtcVar2;
                return jtcVar2;
            case 2:
                jtc jtcVar3 = new jtc(un9Var, getContext(), this.a, 0, true, new my8(this, (byte) 17), this.K0);
                this.T1 = jtcVar3;
                return jtcVar3;
            default:
                pe4 pe4Var = new pe4(un9Var, getContext(), this.a, 0, true, new nc2(this, (byte) 28), this.K0, (byte) 0);
                this.T1 = pe4Var;
                return pe4Var;
        }
    }

    @Override
    public final CharSequence F0() {
        switch (this.R1) {
            case 0:
                return "";
            case 1:
                return uo6.M0(2131754939, null);
            case 2:
                return uo6.M0(2131754939, null);
            default:
                return uo6.M0(2131750783, null);
        }
    }

    public eq5(Context context) {
        super(context, (e) null, false, false, (z6c) null);
        this.t1 = 0.1f;
        E();
        un9 un9Var = this.m1;
        int i = this.v0;
        un9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        jhb jhbVar = new jhb(context, 70, 0);
        frameLayout.addView(jhbVar, eff.c(-1.0f, -1));
        o25 o25Var = new o25(context, 1, 2);
        e25 e25Var = o25Var.b;
        e25Var.z = d7c.Ok;
        e25Var.A = d7c.Pk;
        e25Var.b();
        o25Var.setStarParticlesView(jhbVar);
        frameLayout.addView(o25Var, eff.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        o25Var.setPaused(false);
        linearLayout.addView(frameLayout, eff.c(150.0f, -1));
        TextView textView = new TextView(context);
        yw2.t(textView, 1, 20.0f);
        int i2 = d7c.d5;
        f8c.X(textView, i2, this.K0);
        hd9.p(textView, 17, null, 2131750783);
        TextView l = hd9.l(linearLayout, textView, eff.t(-2, -2, 1, 0, 2, 0, 0), context);
        l.setTextSize(1, 14.0f);
        f8c.X(l, i2, this.K0);
        hd9.p(l, 17, null, 2131750782);
        linearLayout.addView(l, eff.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        d81 d81Var = new d81(this.K0, context, true);
        d81Var.i(uo6.M0(2131750792, null), false, true);
        d81Var.setOnClickListener(new vk3(this, (byte) 11));
        frameLayout2.addView(d81Var, eff.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.v0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        f8c.h(d7c.b5, null, frameLayout2);
        this.b.addView(frameLayout2, eff.e(-1, -2, 87));
        ((pe4) this.T1).O(false);
    }

    public eq5(Activity activity, z6c z6cVar, TLRPC.User user, TLObject tLObject, th2 th2Var) {
        super(activity, null, false, false, 1, z6cVar);
        E();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        r79 U0 = U0(activity, user, cn.M(60.0f));
        r79 U02 = U0(activity, tLObject, cn.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232071);
        f8c.s(imageView, d7c.t6, z6cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(U0, eff.o(60, 60));
        linearLayout2.addView(imageView, eff.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(U02, eff.o(60, 60));
        frameLayout.addView(linearLayout2, eff.e(-2, -2, 17));
        linearLayout.addView(frameLayout, eff.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setText(uo6.M0(2131749011, null));
        textView.setTextSize(1, 20.0f);
        int i = d7c.A6;
        f8c.X(textView, i, z6cVar);
        linearLayout.addView(textView, eff.t(-1, -2, 17, 20, 0, 20, 6));
        String t = im3.t(user);
        String t2 = im3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        hd9.q(null, null, 2131749012, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        f8c.X(textView2, i, z6cVar);
        textView2.setLineSpacing(cn.M(2.66f), 1.0f);
        linearLayout.addView(textView2, eff.t(-1, -2, 17, 24, 0, 24, 29));
        d81 d81Var = new d81(z6cVar, activity, true);
        d81Var.f();
        d81Var.i(uo6.a0(null, null, 2131749010, t2), false, true);
        d81Var.setOnClickListener(new wk3(this, th2Var, (byte) 29));
        linearLayout.addView(d81Var, eff.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        d81 d81Var2 = new d81(z6cVar, activity, true);
        d81Var2.f();
        d81Var2.e();
        d81Var2.i(uo6.a0(null, null, 2131749013, t), false, true);
        d81Var2.setOnClickListener(new w75(this, (byte) 13));
        linearLayout.addView(d81Var2, eff.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        un9 un9Var = this.m1;
        int i2 = this.v0;
        un9Var.setPadding(i2, 0, i2, 0);
        this.T1.O(false);
    }

    public eq5(Context context, z6c z6cVar, x0 x0Var) {
        super(context, (e) null, false, false, z6cVar);
        z6c z6cVar2;
        E();
        this.t1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setPadding(cn.M(6.0f) + this.v0, 0, cn.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new eh6(context, context), eff.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231278);
        f8c.s(imageView, d7c.g6, null, PorterDuff.Mode.SRC_IN);
        int i = d7c.c6;
        imageView.setBackground(d7c.d0(d7c.u0(i, z6cVar), 1, -1));
        imageView.setContentDescription(uo6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final eq5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                eq5 eq5Var = this.b;
                switch (b) {
                    case 0:
                        eq5Var.dismiss();
                        return;
                    default:
                        eq5Var.dismiss();
                        k31.u(eq5Var.getContext(), uo6.M0(2131746182, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, eff.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (x0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231253));
            imageView2.setContentDescription(uo6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            f8c.s(imageView2, d7c.l5, null, PorterDuff.Mode.SRC_ATOP);
            k3a d0 = d7c.d0(d7c.v0(null, i, false), 1, -1);
            b8c M = f8c.M(i);
            imageView2.setBackground(d0);
            f8c.j(imageView2, d0, null, M, null);
            z6cVar2 = z6cVar;
            imageView2.setOnClickListener(new xh(this, x0Var, z6cVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, eff.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            z6cVar2 = z6cVar;
        }
        linearLayout.addView(frameLayout, eff.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(uo6.M0(2131754335, null));
        textView.setTypeface(cn.o());
        f8c.X(textView, d7c.A6, z6cVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, eff.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = uo6.M0(2131754337, null);
        int i2 = d7c.k6;
        linearLayout.addView(new s79(this, context, 2131230864, uo6.M0(2131754336, null), cn.R2(M0, i2, 0, new Runnable(this) {
            public final eq5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                eq5 eq5Var = this.b;
                switch (b) {
                    case 0:
                        eq5Var.dismiss();
                        k31.u(eq5Var.getContext(), uo6.M0(2131746347, null));
                        return;
                    default:
                        eq5Var.dismiss();
                        k31.u(eq5Var.getContext(), uo6.M0(2131746182, null));
                        return;
                }
            }
        }, null)), eff.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new s79(this, context, 2131230866, uo6.M0(2131754338, null), uo6.M0(2131754339, null)), eff.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new s79(this, context, 2131230865, uo6.M0(2131754340, null), cn.R2(uo6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final eq5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                eq5 eq5Var = this.b;
                switch (b) {
                    case 0:
                        eq5Var.dismiss();
                        k31.u(eq5Var.getContext(), uo6.M0(2131746347, null));
                        return;
                    default:
                        eq5Var.dismiss();
                        k31.u(eq5Var.getContext(), uo6.M0(2131746182, null));
                        return;
                }
            }
        }, null)), eff.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        ev9 ev9Var = new ev9(context, z6cVar2, fArr);
        d81 g = bxb.g(24, z6cVar2, context, true);
        g.i(uo6.M0(2131754342, null), false, true);
        g.setOnClickListener(new View.OnClickListener(this) {
            public final eq5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                eq5 eq5Var = this.b;
                switch (b) {
                    case 0:
                        eq5Var.dismiss();
                        return;
                    default:
                        eq5Var.dismiss();
                        k31.u(eq5Var.getContext(), uo6.M0(2131746182, null));
                        return;
                }
            }
        });
        ev9Var.addView(g, eff.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i3 = this.v0;
        ev9Var.setPadding(i3, 0, i3, 0);
        this.b.addView(ev9Var, eff.e(-1, 84, 87));
        un9 un9Var = this.m1;
        un9Var.setPadding(un9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), cn.M(76.0f));
        this.m1.setClipToPadding(false);
        ig9 ig9Var = new ig9(this, fArr, ev9Var, (byte) 6);
        this.m1.l(new wj7(ig9Var, (byte) 18));
        this.m1.addOnLayoutChangeListener(new tn1(ig9Var, (byte) 8));
        this.T1.O(false);
    }
}
