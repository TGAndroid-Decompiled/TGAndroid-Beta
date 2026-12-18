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
public final class bp5 extends k01 {
    public final byte R1 = 2;
    public final LinearLayout S1;
    public ksc T1;

    public bp5(Activity activity, f6c f6cVar, ay9 ay9Var) {
        super(activity, null, false, false, f6cVar);
        int i;
        D();
        this.t1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = j6c.xi;
        paint.setColor(j6c.u0(i2, f6cVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setPadding(cm.M(6.0f) + this.v0, 0, cm.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231609);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable H = j6c.H(cm.M(80.0f), j6c.u0(i2, f6cVar));
        i7c M = m7c.M(i2);
        imageView.setBackground(H);
        m7c.j(imageView, H, M, null, f6cVar);
        frameLayout.addView(imageView, zdf.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(on6.M0(2131745429, null));
        textView.setTypeface(cm.o());
        int i3 = j6c.A6;
        m7c.X(textView, i3, f6cVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, zdf.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(on6.M0(2131745430, null));
        m7c.X(textView2, i3, f6cVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, zdf.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new d79(this, activity, 2131231872, on6.M0(2131745437, null), (CharSequence) on6.M0(2131745438, null)), zdf.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = ztc.h(this.a).p();
        String M0 = on6.M0(2131745434, null);
        if (p) {
            i = 2131745435;
        } else {
            i = 2131745436;
        }
        linearLayout.addView(new d79(this, activity, 2131231819, M0, (CharSequence) cm.G2(cm.Q2(on6.M0(i, null), -1, 0, new w37(this, p, ay9Var, (byte) 23), null), true)), zdf.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        m7c.h(j6c.X6, f6cVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(cm.M(24.0f), cm.M(20.0f), cm.M(24.0f), cm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(on6.M0(2131745431, null));
        textView3.setTypeface(cm.o());
        m7c.X(textView3, i3, f6cVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, zdf.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder J2 = cm.J2(cm.V2(on6.M0(2131745432, null)), cm.G2(cm.Q2(on6.M0(2131745433, null), -1, 0, new w0a(this, (byte) 13), null), true), "%1$s");
        mi6 mi6Var = new mi6(activity, null);
        mi6Var.setText(J2);
        m7c.X(mi6Var, i3, f6cVar);
        m7c.G(mi6Var, j6c.Rc, f6cVar);
        mi6Var.setTextSize(1, 14.0f);
        mi6Var.setGravity(1);
        mi6Var.setLineSpacing(cm.M(2.0f), 1.0f);
        linearLayout.addView(mi6Var, zdf.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        m7c.X(textView4, j6c.Bi, f6cVar);
        textView4.setTypeface(cm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(on6.M0(2131745428, null));
        w2a e = b6c.e(j6c.u0(i2, f6cVar), 24.0f);
        i7c M2 = m7c.M(i2);
        i7c e2 = m7c.e(i2);
        textView4.setBackground(e);
        m7c.j(textView4, e, M2, e2, f6cVar);
        textView4.setOnClickListener(new b19(this, (byte) 18));
        linearLayout.addView(textView4, zdf.t(-1, 48, 0, 14, 22, 14, 14));
        this.T1.O(false);
    }

    public static c79 T0(Activity activity, TLObject tLObject, int i) {
        c79 c79Var = new c79(activity);
        c79Var.setRoundRadius(i / 2);
        ld0 ld0Var = new ld0((f6c) null);
        ld0Var.k(tLObject);
        c79Var.setImageDrawable(ld0Var);
        c79Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return c79Var;
    }

    public static bp5 U0(Context context, e eVar, f6c f6cVar, x0 x0Var) {
        bp5 bp5Var = new bp5(context, f6cVar, x0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(bp5Var);
            }
            return bp5Var;
        }
        bp5Var.show();
        return bp5Var;
    }

    public static void V0(zw1 zw1Var, f6c f6cVar, Context context) {
        U0(context, zw1Var, f6cVar, null);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        switch (this.R1) {
            case 0:
                ksc kscVar = new ksc(this.m1, getContext(), this.a, 0, true, new k25(this, (byte) 10), this.K0);
                this.T1 = kscVar;
                kscVar.r = false;
                return kscVar;
            case 1:
                ksc kscVar2 = new ksc(bn9Var, getContext(), this.a, 0, true, new zx8(this, (byte) 12), this.K0);
                this.T1 = kscVar2;
                return kscVar2;
            default:
                ksc kscVar3 = new ksc(bn9Var, getContext(), this.a, 0, true, new zx8(this, (byte) 17), this.K0);
                this.T1 = kscVar3;
                return kscVar3;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.R1) {
            case 0:
                return "";
            case 1:
                return on6.M0(2131754939, null);
            default:
                return on6.M0(2131754939, null);
        }
    }

    public bp5(Activity activity, f6c f6cVar, TLRPC.User user, TLObject tLObject, sg2 sg2Var) {
        super(activity, null, false, false, 1, f6cVar);
        D();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.S1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        c79 T0 = T0(activity, user, cm.M(60.0f));
        c79 T02 = T0(activity, tLObject, cm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232070);
        m7c.s(imageView, j6c.t6, f6cVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, zdf.o(60, 60));
        linearLayout2.addView(imageView, zdf.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, zdf.o(60, 60));
        frameLayout.addView(linearLayout2, zdf.e(-2, -2, 17));
        linearLayout.addView(frameLayout, zdf.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        textView.setText(on6.M0(2131749054, null));
        textView.setTextSize(1, 20.0f);
        int i = j6c.A6;
        m7c.X(textView, i, f6cVar);
        linearLayout.addView(textView, zdf.t(-1, -2, 17, 20, 0, 20, 6));
        String t = gl3.t(user);
        String t2 = gl3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        le9.r(null, null, 2131749055, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        m7c.X(textView2, i, f6cVar);
        textView2.setLineSpacing(cm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, zdf.t(-1, -2, 17, 24, 0, 24, 29));
        f71 f71Var = new f71(f6cVar, activity, true);
        f71Var.f();
        f71Var.i(on6.a0(null, null, 2131749053, t2), false, true);
        f71Var.setOnClickListener(new tj3(this, sg2Var, (byte) 29));
        linearLayout.addView(f71Var, zdf.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        f71 f71Var2 = new f71(f6cVar, activity, true);
        f71Var2.f();
        f71Var2.e();
        f71Var2.i(on6.a0(null, null, 2131749056, t), false, true);
        f71Var2.setOnClickListener(new ck5(this, (byte) 11));
        linearLayout.addView(f71Var2, zdf.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        bn9 bn9Var = this.m1;
        int i2 = this.v0;
        bn9Var.setPadding(i2, 0, i2, 0);
        this.T1.O(false);
    }

    public bp5(Context context, f6c f6cVar, x0 x0Var) {
        super(context, null, false, false, f6cVar);
        f6c f6cVar2;
        D();
        this.t1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.S1 = linearLayout;
        linearLayout.setPadding(cm.M(6.0f) + this.v0, 0, cm.M(6.0f) + this.v0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new xf6(context, context), zdf.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231277);
        m7c.s(imageView, j6c.g6, null, PorterDuff.Mode.SRC_IN);
        int i = j6c.c6;
        imageView.setBackground(j6c.c0(j6c.u0(i, f6cVar), 1, -1));
        imageView.setContentDescription(on6.M0(2131752000, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final bp5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bp5 bp5Var = this.b;
                switch (b) {
                    case 0:
                        bp5Var.dismiss();
                        return;
                    default:
                        bp5Var.dismiss();
                        l21.u(bp5Var.getContext(), on6.M0(2131746224, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, zdf.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (x0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231252));
            imageView2.setContentDescription(on6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            m7c.s(imageView2, j6c.l5, null, PorterDuff.Mode.SRC_ATOP);
            w2a c0 = j6c.c0(j6c.v0(null, i, false), 1, -1);
            i7c M = m7c.M(i);
            imageView2.setBackground(c0);
            m7c.j(imageView2, c0, null, M, null);
            f6cVar2 = f6cVar;
            imageView2.setOnClickListener(new xg(this, x0Var, f6cVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, zdf.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            f6cVar2 = f6cVar;
        }
        linearLayout.addView(frameLayout, zdf.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(on6.M0(2131754335, null));
        textView.setTypeface(cm.o());
        m7c.X(textView, j6c.A6, f6cVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, zdf.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = on6.M0(2131754337, null);
        int i2 = j6c.k6;
        linearLayout.addView(new d79(this, context, 2131230864, on6.M0(2131754336, null), cm.Q2(M0, i2, 0, new Runnable(this) {
            public final bp5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                bp5 bp5Var = this.b;
                switch (b) {
                    case 0:
                        bp5Var.dismiss();
                        l21.u(bp5Var.getContext(), on6.M0(2131746389, null));
                        return;
                    default:
                        bp5Var.dismiss();
                        l21.u(bp5Var.getContext(), on6.M0(2131746224, null));
                        return;
                }
            }
        }, null)), zdf.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new d79(this, context, 2131230866, on6.M0(2131754338, null), on6.M0(2131754339, null)), zdf.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new d79(this, context, 2131230865, on6.M0(2131754340, null), cm.Q2(on6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final bp5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                bp5 bp5Var = this.b;
                switch (b) {
                    case 0:
                        bp5Var.dismiss();
                        l21.u(bp5Var.getContext(), on6.M0(2131746389, null));
                        return;
                    default:
                        bp5Var.dismiss();
                        l21.u(bp5Var.getContext(), on6.M0(2131746224, null));
                        return;
                }
            }
        }, null)), zdf.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        nu9 nu9Var = new nu9(context, f6cVar2, fArr);
        f71 f = cyb.f(24, f6cVar2, context, true);
        f.i(on6.M0(2131754342, null), false, true);
        f.setOnClickListener(new View.OnClickListener(this) {
            public final bp5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                bp5 bp5Var = this.b;
                switch (b) {
                    case 0:
                        bp5Var.dismiss();
                        return;
                    default:
                        bp5Var.dismiss();
                        l21.u(bp5Var.getContext(), on6.M0(2131746224, null));
                        return;
                }
            }
        });
        nu9Var.addView(f, zdf.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i3 = this.v0;
        nu9Var.setPadding(i3, 0, i3, 0);
        this.b.addView(nu9Var, zdf.e(-1, 84, 87));
        bn9 bn9Var = this.m1;
        bn9Var.setPadding(bn9Var.getPaddingLeft(), this.m1.getPaddingTop(), this.m1.getPaddingRight(), cm.M(76.0f));
        this.m1.setClipToPadding(false);
        es9 es9Var = new es9(this, fArr, nu9Var, (byte) 2);
        this.m1.l(new xu7(es9Var, (byte) 17));
        this.m1.addOnLayoutChangeListener(new xm1(es9Var, (byte) 8));
        this.T1.O(false);
    }
}
