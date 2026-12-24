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
public final class iq5 extends k11 {
    public final byte R1 = 2;
    public final LinearLayout S1;
    public suc T1;

    public iq5(Activity activity, h8c h8cVar, hw9 hw9Var) {
        super((Context) activity, (e) null, false, false, h8cVar);
        int i;
        E();
        this.t1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = l8c.xi;
        paint.setColor(l8c.u0(i2, h8cVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setPadding(cn.M(6.0f) + this.v0, 0, cn.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231610);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable I = l8c.I(cn.M(80.0f), l8c.u0(i2, h8cVar));
        j9c M = n9c.M(i2);
        imageView.setBackground(I);
        n9c.j(imageView, I, M, null, h8cVar);
        frameLayout.addView(imageView, mgf.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(xo6.M0(2131745384, null));
        textView.setTypeface(cn.o());
        int i3 = l8c.A6;
        n9c.X(textView, i3, h8cVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, mgf.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(xo6.M0(2131745385, null));
        n9c.X(textView2, i3, h8cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, mgf.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new p89(this, activity, 2131231873, xo6.M0(2131745392, null), (CharSequence) xo6.M0(2131745393, null)), mgf.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = hwc.h(this.a).p();
        String M0 = xo6.M0(2131745389, null);
        if (p) {
            i = 2131745390;
        } else {
            i = 2131745391;
        }
        linearLayout.addView(new p89(this, activity, 2131231820, M0, (CharSequence) cn.H2(cn.R2(xo6.M0(i, null), -1, 0, new f57(this, p, hw9Var, (byte) 23), null), true)), mgf.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        n9c.h(l8c.X6, h8cVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(cn.M(24.0f), cn.M(20.0f), cn.M(24.0f), cn.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(xo6.M0(2131745386, null));
        textView3.setTypeface(cn.o());
        n9c.X(textView3, i3, h8cVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, mgf.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder K2 = cn.K2(cn.W2(xo6.M0(2131745387, null)), cn.H2(cn.R2(xo6.M0(2131745388, null), -1, 0, new hy9(this, (byte) 18), null), true), "%1$s");
        vj6 vj6Var = new vj6(activity, null);
        vj6Var.setText(K2);
        n9c.X(vj6Var, i3, h8cVar);
        n9c.G(vj6Var, l8c.Rc, h8cVar);
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setGravity(1);
        vj6Var.setLineSpacing(cn.M(2.0f), 1.0f);
        linearLayout.addView(vj6Var, mgf.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        n9c.X(textView4, l8c.Bi, h8cVar);
        textView4.setTypeface(cn.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(xo6.M0(2131745383, null));
        l4a e = d8c.e(l8c.u0(i2, h8cVar), 24.0f);
        j9c M2 = n9c.M(i2);
        j9c e2 = n9c.e(i2);
        textView4.setBackground(e);
        n9c.j(textView4, e, M2, e2, h8cVar);
        textView4.setOnClickListener(new h29(this, (byte) 19));
        linearLayout.addView(textView4, mgf.t(-1, 48, 0, 14, 22, 14, 14));
        this.T1.O(false);
    }

    public static o89 U0(Activity activity, TLObject tLObject, int i) {
        o89 o89Var = new o89(activity);
        o89Var.setRoundRadius(i / 2);
        le0 le0Var = new le0((h8c) null);
        le0Var.k(tLObject);
        o89Var.setImageDrawable(le0Var);
        o89Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return o89Var;
    }

    public static iq5 V0(Context context, e eVar, h8c h8cVar, x0 x0Var) {
        iq5 iq5Var = new iq5(context, h8cVar, x0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(iq5Var);
            }
            return iq5Var;
        }
        iq5Var.show();
        return iq5Var;
    }

    public static void W0(yx1 yx1Var, h8c h8cVar, Context context) {
        V0(context, yx1Var, h8cVar, null);
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        switch (this.R1) {
            case 0:
                suc sucVar = new suc(this.m1, getContext(), this.a, 0, true, new o35(this, (byte) 10), this.K0);
                this.T1 = sucVar;
                sucVar.r = false;
                return sucVar;
            case 1:
                suc sucVar2 = new suc(uo9Var, getContext(), this.a, 0, true, new mz8(this, (byte) 12), this.K0);
                this.T1 = sucVar2;
                return sucVar2;
            case 2:
                suc sucVar3 = new suc(uo9Var, getContext(), this.a, 0, true, new mz8(this, (byte) 17), this.K0);
                this.T1 = sucVar3;
                return sucVar3;
            default:
                re4 re4Var = new re4(uo9Var, getContext(), this.a, 0, true, new pc2(this, (byte) 28), this.K0, (byte) 0);
                this.T1 = re4Var;
                return re4Var;
        }
    }

    @Override
    public final CharSequence F0() {
        switch (this.R1) {
            case 0:
                return "";
            case 1:
                return xo6.M0(2131754939, null);
            case 2:
                return xo6.M0(2131754939, null);
            default:
                return xo6.M0(2131750783, null);
        }
    }

    public iq5(Context context) {
        super(context, (e) null, false, false, (h8c) null);
        this.t1 = 0.1f;
        E();
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        iib iibVar = new iib(context, 70, 0);
        frameLayout.addView(iibVar, mgf.c(-1.0f, -1));
        q25 q25Var = new q25(context, 1, 2);
        g25 g25Var = q25Var.b;
        g25Var.z = l8c.Ok;
        g25Var.A = l8c.Pk;
        g25Var.b();
        q25Var.setStarParticlesView(iibVar);
        frameLayout.addView(q25Var, mgf.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        q25Var.setPaused(false);
        linearLayout.addView(frameLayout, mgf.c(150.0f, -1));
        TextView textView = new TextView(context);
        ax2.t(textView, 1, 20.0f);
        int i2 = l8c.d5;
        n9c.X(textView, i2, this.K0);
        dg9.q(textView, 17, null, 2131750783);
        TextView l = dg9.l(linearLayout, textView, mgf.t(-2, -2, 1, 0, 2, 0, 0), context);
        l.setTextSize(1, 14.0f);
        n9c.X(l, i2, this.K0);
        dg9.q(l, 17, null, 2131750782);
        linearLayout.addView(l, mgf.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        f81 f81Var = new f81(this.K0, context, true);
        f81Var.i(xo6.M0(2131750792, null), false, true);
        f81Var.setOnClickListener(new xk3(this, (byte) 11));
        frameLayout2.addView(f81Var, mgf.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.v0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        n9c.h(l8c.b5, null, frameLayout2);
        this.b.addView(frameLayout2, mgf.e(-1, -2, 87));
        ((re4) this.T1).O(false);
    }

    public iq5(Activity activity, h8c h8cVar, TLRPC.User user, TLObject tLObject, vh2 vh2Var) {
        super(activity, null, false, false, 1, h8cVar);
        E();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        o89 U0 = U0(activity, user, cn.M(60.0f));
        o89 U02 = U0(activity, tLObject, cn.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232071);
        n9c.s(imageView, l8c.t6, h8cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(U0, mgf.o(60, 60));
        linearLayout2.addView(imageView, mgf.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(U02, mgf.o(60, 60));
        frameLayout.addView(linearLayout2, mgf.e(-2, -2, 17));
        linearLayout.addView(frameLayout, mgf.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setText(xo6.M0(2131749008, null));
        textView.setTextSize(1, 20.0f);
        int i = l8c.A6;
        n9c.X(textView, i, h8cVar);
        linearLayout.addView(textView, mgf.t(-1, -2, 17, 20, 0, 20, 6));
        String t = km3.t(user);
        String t2 = km3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        dg9.r(null, null, 2131749009, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        n9c.X(textView2, i, h8cVar);
        textView2.setLineSpacing(cn.M(2.66f), 1.0f);
        linearLayout.addView(textView2, mgf.t(-1, -2, 17, 24, 0, 24, 29));
        f81 f81Var = new f81(h8cVar, activity, true);
        f81Var.f();
        f81Var.i(xo6.a0(null, null, 2131749007, t2), false, true);
        f81Var.setOnClickListener(new yk3(this, vh2Var, (byte) 29));
        linearLayout.addView(f81Var, mgf.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        f81 f81Var2 = new f81(h8cVar, activity, true);
        f81Var2.f();
        f81Var2.e();
        f81Var2.i(xo6.a0(null, null, 2131749010, t), false, true);
        f81Var2.setOnClickListener(new e95(this, (byte) 12));
        linearLayout.addView(f81Var2, mgf.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        uo9 uo9Var = this.m1;
        int i2 = this.v0;
        uo9Var.setPadding(i2, 0, i2, 0);
        this.T1.O(false);
    }

    public iq5(Context context, h8c h8cVar, x0 x0Var) {
        super(context, (e) null, false, false, h8cVar);
        h8c h8cVar2;
        E();
        this.t1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setPadding(cn.M(6.0f) + this.v0, 0, cn.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new gh6(context, context), mgf.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231278);
        n9c.s(imageView, l8c.g6, null, PorterDuff.Mode.SRC_IN);
        int i = l8c.c6;
        imageView.setBackground(l8c.d0(l8c.u0(i, h8cVar), 1, -1));
        imageView.setContentDescription(xo6.M0(2131751964, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final iq5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iq5 iq5Var = this.b;
                switch (b) {
                    case 0:
                        iq5Var.dismiss();
                        return;
                    default:
                        iq5Var.dismiss();
                        m31.u(iq5Var.getContext(), xo6.M0(2131746179, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, mgf.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (x0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231253));
            imageView2.setContentDescription(xo6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            n9c.s(imageView2, l8c.l5, null, PorterDuff.Mode.SRC_ATOP);
            l4a d0 = l8c.d0(l8c.v0(null, i, false), 1, -1);
            j9c M = n9c.M(i);
            imageView2.setBackground(d0);
            n9c.j(imageView2, d0, null, M, null);
            h8cVar2 = h8cVar;
            imageView2.setOnClickListener(new xh(this, x0Var, h8cVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, mgf.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            h8cVar2 = h8cVar;
        }
        linearLayout.addView(frameLayout, mgf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(xo6.M0(2131754335, null));
        textView.setTypeface(cn.o());
        n9c.X(textView, l8c.A6, h8cVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, mgf.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = xo6.M0(2131754337, null);
        int i2 = l8c.k6;
        linearLayout.addView(new p89(this, context, 2131230864, xo6.M0(2131754336, null), cn.R2(M0, i2, 0, new Runnable(this) {
            public final iq5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                iq5 iq5Var = this.b;
                switch (b) {
                    case 0:
                        iq5Var.dismiss();
                        m31.u(iq5Var.getContext(), xo6.M0(2131746344, null));
                        return;
                    default:
                        iq5Var.dismiss();
                        m31.u(iq5Var.getContext(), xo6.M0(2131746179, null));
                        return;
                }
            }
        }, null)), mgf.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new p89(this, context, 2131230866, xo6.M0(2131754338, null), xo6.M0(2131754339, null)), mgf.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new p89(this, context, 2131230865, xo6.M0(2131754340, null), cn.R2(xo6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final iq5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                iq5 iq5Var = this.b;
                switch (b) {
                    case 0:
                        iq5Var.dismiss();
                        m31.u(iq5Var.getContext(), xo6.M0(2131746344, null));
                        return;
                    default:
                        iq5Var.dismiss();
                        m31.u(iq5Var.getContext(), xo6.M0(2131746179, null));
                        return;
                }
            }
        }, null)), mgf.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        ew9 ew9Var = new ew9(context, h8cVar2, fArr);
        f81 g = xyb.g(24, h8cVar2, context, true);
        g.i(xo6.M0(2131754342, null), false, true);
        g.setOnClickListener(new View.OnClickListener(this) {
            public final iq5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                iq5 iq5Var = this.b;
                switch (b) {
                    case 0:
                        iq5Var.dismiss();
                        return;
                    default:
                        iq5Var.dismiss();
                        m31.u(iq5Var.getContext(), xo6.M0(2131746179, null));
                        return;
                }
            }
        });
        ew9Var.addView(g, mgf.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i3 = this.v0;
        ew9Var.setPadding(i3, 0, i3, 0);
        this.b.addView(ew9Var, mgf.e(-1, 84, 87));
        uo9 uo9Var = this.m1;
        uo9Var.setPadding(uo9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), cn.M(76.0f));
        this.m1.setClipToPadding(false);
        dd9 dd9Var = new dd9(this, fArr, ew9Var, (byte) 7);
        this.m1.l(new lk7(dd9Var, (byte) 18));
        this.m1.addOnLayoutChangeListener(new vn1(dd9Var, (byte) 8));
        this.T1.O(false);
    }
}
