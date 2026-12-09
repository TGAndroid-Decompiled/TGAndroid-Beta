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
public final class kj5 extends wz0 {
    public final byte O1 = 0;
    public final LinearLayout P1;
    public bic Q1;

    public kj5(Activity activity, iwb iwbVar, wx9 wx9Var) {
        super(activity, null, false, false, iwbVar);
        int i;
        G();
        this.q1 = 0.2f;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        int i2 = nwb.Di;
        paint.setColor(nwb.w0(i2, iwbVar));
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(activity);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231607);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ShapeDrawable K = nwb.K(bm.M(80.0f), nwb.w0(i2, iwbVar));
        hxb M = lxb.M(i2);
        imageView.setBackground(K);
        lxb.j(imageView, K, M, null, iwbVar);
        frameLayout.addView(imageView, k1f.d(80, 80.0f, 1, 0.0f, 20.0f, 0.0f, 0.0f));
        linearLayout.addView(frameLayout, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 100));
        TextView textView = new TextView(activity);
        textView.setText(kh6.M0(2131745489, null));
        textView.setTypeface(bm.o());
        int i3 = nwb.G6;
        lxb.X(textView, i3, iwbVar);
        textView.setTextSize(1, 20.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, k1f.t(-2, -2, 1, 22, 14, 22, 0));
        TextView textView2 = new TextView(activity);
        textView2.setText(kh6.M0(2131745490, null));
        lxb.X(textView2, i3, iwbVar);
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        linearLayout.addView(textView2, k1f.t(-2, -2, 1, 22, 8, 22, 0));
        linearLayout.addView(new mz8(this, activity, 2131231868, kh6.M0(2131745497, null), (CharSequence) kh6.M0(2131745498, null)), k1f.q(-1, -2, 0.0f, 0, 0, 20, 0, 0));
        boolean p = njc.h(this.a).p();
        String M0 = kh6.M0(2131745494, null);
        if (p) {
            i = 2131745495;
        } else {
            i = 2131745496;
        }
        linearLayout.addView(new mz8(this, activity, 2131231815, M0, (CharSequence) bm.G2(bm.Q2(kh6.M0(i, null), -1, 0, new ox6(this, p, wx9Var, (byte) 23), null), true)), k1f.q(-1, -2, 0.0f, 0, 0, 16, 0, 0));
        View view = new View(getContext());
        lxb.h(nwb.d7, iwbVar, view);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 1);
        layoutParams.setMargins(bm.M(24.0f), bm.M(20.0f), bm.M(24.0f), bm.M(20.0f));
        linearLayout.addView(view, layoutParams);
        TextView textView3 = new TextView(activity);
        textView3.setText(kh6.M0(2131745491, null));
        textView3.setTypeface(bm.o());
        lxb.X(textView3, i3, iwbVar);
        textView3.setTextSize(1, 20.0f);
        textView3.setTextAlignment(4);
        textView3.setGravity(17);
        linearLayout.addView(textView3, k1f.t(-2, -2, 1, 22, 0, 22, 0));
        SpannableStringBuilder J2 = bm.J2(bm.V2(kh6.M0(2131745492, null)), bm.G2(bm.Q2(kh6.M0(2131745493, null), -1, 0, new ku9(this, (byte) 10), null), true), "%1$s");
        ic6 ic6Var = new ic6(activity, null);
        ic6Var.setText(J2);
        lxb.X(ic6Var, i3, iwbVar);
        lxb.G(ic6Var, nwb.Xc, iwbVar);
        ic6Var.setTextSize(1, 14.0f);
        ic6Var.setGravity(1);
        ic6Var.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(ic6Var, k1f.t(-2, -2, 1, 26, 8, 26, 0));
        TextView textView4 = new TextView(activity);
        textView4.setLines(1);
        textView4.setSingleLine(true);
        textView4.setGravity(17);
        textView4.setEllipsize(TextUtils.TruncateAt.END);
        lxb.X(textView4, nwb.Hi, iwbVar);
        textView4.setTypeface(bm.o());
        textView4.setTextSize(1, 14.0f);
        textView4.setText(kh6.M0(2131745488, null));
        pg0 e = ewb.e(nwb.w0(i2, iwbVar), 24.0f);
        hxb M2 = lxb.M(i2);
        hxb e2 = lxb.e(i2);
        textView4.setBackground(e);
        lxb.j(textView4, e, M2, e2, iwbVar);
        textView4.setOnClickListener(new zt8(this, (byte) 17));
        linearLayout.addView(textView4, k1f.t(-1, 48, 0, 14, 22, 14, 14));
        this.Q1.O(false);
    }

    public static lz8 T0(Activity activity, TLObject tLObject, int i) {
        lz8 lz8Var = new lz8(activity);
        lz8Var.setRoundRadius(i / 2);
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.k(tLObject);
        lz8Var.setImageDrawable(zc0Var);
        lz8Var.setLayoutParams(new FrameLayout.LayoutParams(i, i));
        return lz8Var;
    }

    public static kj5 U0(Context context, e eVar, iwb iwbVar, y0 y0Var) {
        kj5 kj5Var = new kj5(context, iwbVar, y0Var);
        if (eVar != null) {
            if (eVar.getParentActivity() != null) {
                eVar.showDialog(kj5Var);
            }
            return kj5Var;
        }
        kj5Var.show();
        return kj5Var;
    }

    public static void V0(kw1 kw1Var, iwb iwbVar, Context context) {
        U0(context, kw1Var, iwbVar, null);
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        switch (this.O1) {
            case 0:
                bic bicVar = new bic(this.j1, getContext(), this.a, 0, true, new sx4(this, (byte) 10), this.H0);
                this.Q1 = bicVar;
                bicVar.r = false;
                return bicVar;
            case 1:
                bic bicVar2 = new bic(hf9Var, getContext(), this.a, 0, true, new mq8(this, (byte) 12), this.H0);
                this.Q1 = bicVar2;
                return bicVar2;
            case 2:
                bic bicVar3 = new bic(hf9Var, getContext(), this.a, 0, true, new mq8(this, (byte) 17), this.H0);
                this.Q1 = bicVar3;
                return bicVar3;
            default:
                r94 r94Var = new r94(hf9Var, getContext(), this.a, 0, true, new ka2(this, (byte) 28), this.H0, (byte) 0);
                this.Q1 = r94Var;
                return r94Var;
        }
    }

    @Override
    public final CharSequence E0() {
        switch (this.O1) {
            case 0:
                return "";
            case 1:
                return kh6.M0(2131754939, null);
            case 2:
                return kh6.M0(2131754939, null);
            default:
                return kh6.M0(2131750818, null);
        }
    }

    public kj5(Context context) {
        super(context, null, false, false, null);
        this.q1 = 0.1f;
        G();
        hf9 hf9Var = this.j1;
        int i = this.s0;
        hf9Var.setPadding(i, 0, i, 0);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        d7b d7bVar = new d7b(context, 70, 0);
        frameLayout.addView(d7bVar, k1f.c(-1.0f, -1));
        tw4 tw4Var = new tw4(context, 1, 2);
        jw4 jw4Var = tw4Var.b;
        jw4Var.z = nwb.Uk;
        jw4Var.A = nwb.Vk;
        jw4Var.b();
        tw4Var.setStarParticlesView(d7bVar);
        frameLayout.addView(tw4Var, k1f.d(170, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        tw4Var.setPaused(false);
        linearLayout.addView(frameLayout, k1f.c(150.0f, -1));
        TextView textView = new TextView(context);
        lu2.s(textView, 1, 20.0f);
        int i2 = nwb.j5;
        lxb.X(textView, i2, this.H0);
        op9.q(textView, 17, null, 2131750818);
        TextView m = js8.m(linearLayout, textView, k1f.t(-2, -2, 1, 0, 2, 0, 0), context);
        m.setTextSize(1, 14.0f);
        lxb.X(m, i2, this.H0);
        op9.q(m, 17, null, 2131750817);
        linearLayout.addView(m, k1f.t(-1, -2, 1, 16, 9, 16, 18));
        FrameLayout frameLayout2 = new FrameLayout(context);
        l61 l61Var = new l61(this.H0, context, true);
        l61Var.i(kh6.M0(2131750827, null), false, true);
        l61Var.setOnClickListener(new kh3(this, (byte) 10));
        frameLayout2.addView(l61Var, k1f.d(-1, 48.0f, 119, 10.0f, 10.0f, 10.0f, 10.0f));
        int i3 = this.s0;
        frameLayout2.setPadding(i3, 0, i3, 0);
        lxb.h(nwb.h5, null, frameLayout2);
        this.b.addView(frameLayout2, k1f.e(-1, -2, 87));
        ((r94) this.Q1).O(false);
    }

    public kj5(Activity activity, iwb iwbVar, TLRPC.User user, TLObject tLObject, hf2 hf2Var) {
        super(activity, null, false, false, 1, iwbVar);
        G();
        LinearLayout linearLayout = new LinearLayout(activity);
        this.P1 = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        FrameLayout frameLayout = new FrameLayout(activity);
        lz8 T0 = T0(activity, user, bm.M(60.0f));
        lz8 T02 = T0(activity, tLObject, bm.M(60.0f));
        ImageView imageView = new ImageView(activity);
        imageView.setImageResource(2131232066);
        lxb.s(imageView, nwb.z6, iwbVar, PorterDuff.Mode.SRC_ATOP);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setClipChildren(false);
        linearLayout2.addView(T0, k1f.o(60, 60));
        linearLayout2.addView(imageView, k1f.t(24, 24, 16, 7, 0, 7, 0));
        linearLayout2.addView(T02, k1f.o(60, 60));
        frameLayout.addView(linearLayout2, k1f.e(-2, -2, 17));
        linearLayout.addView(frameLayout, k1f.t(-1, -2, 1, 0, 23, 0, 19));
        TextView textView = new TextView(activity);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setText(kh6.M0(2131749107, null));
        textView.setTextSize(1, 20.0f);
        int i = nwb.G6;
        lxb.X(textView, i, iwbVar);
        linearLayout.addView(textView, k1f.t(-1, -2, 17, 20, 0, 20, 6));
        String t = gi3.t(user);
        String t2 = gi3.t(tLObject);
        TextView textView2 = new TextView(activity);
        textView2.setGravity(17);
        op9.r(null, null, 2131749108, new Object[]{t, t2}, textView2);
        textView2.setTextSize(1, 14.0f);
        lxb.X(textView2, i, iwbVar);
        textView2.setLineSpacing(bm.M(2.66f), 1.0f);
        linearLayout.addView(textView2, k1f.t(-1, -2, 17, 24, 0, 24, 29));
        l61 l61Var = new l61(iwbVar, activity, true);
        l61Var.f();
        l61Var.i(kh6.a0(null, null, 2131749106, t2), false, true);
        l61Var.setOnClickListener(new tg3(this, hf2Var, (byte) 29));
        linearLayout.addView(l61Var, k1f.k(14.0f, 0.0f, 14.0f, 10.0f, -1, 48));
        l61 l61Var2 = new l61(iwbVar, activity, true);
        l61Var2.f();
        l61Var2.e();
        l61Var2.i(kh6.a0(null, null, 2131749109, t), false, true);
        l61Var2.setOnClickListener(new tf5(this, (byte) 9));
        linearLayout.addView(l61Var2, k1f.k(14.0f, 0.0f, 14.0f, 14.0f, -1, 48));
        hf9 hf9Var = this.j1;
        int i2 = this.s0;
        hf9Var.setPadding(i2, 0, i2, 0);
        this.Q1.O(false);
    }

    public kj5(Context context, iwb iwbVar, y0 y0Var) {
        super(context, null, false, false, iwbVar);
        iwb iwbVar2;
        G();
        this.q1 = 0.2f;
        new Paint(1);
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setPadding(bm.M(6.0f) + this.s0, 0, bm.M(6.0f) + this.s0, 0);
        linearLayout.setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(new u96(context, context), k1f.d(84, 84.0f, 49, 0.0f, 22.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231275);
        lxb.s(imageView, nwb.m6, null, PorterDuff.Mode.SRC_IN);
        int i = nwb.i6;
        imageView.setBackground(nwb.f0(nwb.w0(i, iwbVar), 1, -1));
        imageView.setContentDescription(kh6.M0(2131751999, null));
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final kj5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                kj5 kj5Var = this.b;
                switch (b) {
                    case 0:
                        kj5Var.dismiss();
                        return;
                    default:
                        kj5Var.dismiss();
                        v11.u(kj5Var.getContext(), kh6.M0(2131746284, null));
                        return;
                }
            }
        });
        frameLayout.addView(imageView, k1f.d(40, 40.0f, 53, 0.0f, 8.0f, 6.0f, 0.0f));
        if (y0Var != null) {
            ImageView imageView2 = new ImageView(context);
            imageView2.setImageDrawable(context.getDrawable(2131231250));
            imageView2.setContentDescription(kh6.M0(2131754834, null));
            imageView2.setScaleType(scaleType);
            lxb.s(imageView2, nwb.r5, null, PorterDuff.Mode.SRC_ATOP);
            pg0 f0 = nwb.f0(nwb.x0(null, i, false), 1, -1);
            hxb M = lxb.M(i);
            imageView2.setBackground(f0);
            lxb.j(imageView2, f0, null, M, null);
            iwbVar2 = iwbVar;
            imageView2.setOnClickListener(new wg(this, y0Var, iwbVar, imageView2, (byte) 17));
            frameLayout.addView(imageView2, k1f.d(24, 24.0f, 53, 12.0f, 16.0f, 52.0f, 12.0f));
        } else {
            iwbVar2 = iwbVar;
        }
        linearLayout.addView(frameLayout, k1f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, 106));
        TextView textView = new TextView(context);
        textView.setText(kh6.M0(2131754335, null));
        textView.setTypeface(bm.o());
        lxb.X(textView, nwb.G6, iwbVar2);
        textView.setTextSize(1, 22.0f);
        textView.setGravity(1);
        linearLayout.addView(textView, k1f.t(-2, -2, 1, 22, 14, 22, 0));
        String M0 = kh6.M0(2131754337, null);
        int i2 = nwb.q6;
        linearLayout.addView(new mz8(this, context, 2131230864, kh6.M0(2131754336, null), bm.Q2(M0, i2, 0, new Runnable(this) {
            public final kj5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                kj5 kj5Var = this.b;
                switch (b) {
                    case 0:
                        kj5Var.dismiss();
                        v11.u(kj5Var.getContext(), kh6.M0(2131746449, null));
                        return;
                    default:
                        kj5Var.dismiss();
                        v11.u(kj5Var.getContext(), kh6.M0(2131746284, null));
                        return;
                }
            }
        }, null)), k1f.q(-1, -2, 0.0f, 0, 0, 24, 0, 0));
        linearLayout.addView(new mz8(this, context, 2131230866, kh6.M0(2131754338, null), kh6.M0(2131754339, null)), k1f.q(-1, -2, 0.0f, 0, 0, 18, 0, 0));
        linearLayout.addView(new mz8(this, context, 2131230865, kh6.M0(2131754340, null), bm.Q2(kh6.M0(2131754341, null), i2, 0, new Runnable(this) {
            public final kj5 b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                kj5 kj5Var = this.b;
                switch (b) {
                    case 0:
                        kj5Var.dismiss();
                        v11.u(kj5Var.getContext(), kh6.M0(2131746449, null));
                        return;
                    default:
                        kj5Var.dismiss();
                        v11.u(kj5Var.getContext(), kh6.M0(2131746284, null));
                        return;
                }
            }
        }, null)), k1f.q(-1, -2, 0.0f, 0, 0, 18, 0, 8));
        float[] fArr = {1.0f};
        nm9 nm9Var = new nm9(context, iwbVar2, fArr);
        l61 i3 = kwb.i(24, iwbVar2, context, true);
        i3.i(kh6.M0(2131754342, null), false, true);
        i3.setOnClickListener(new View.OnClickListener(this) {
            public final kj5 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                kj5 kj5Var = this.b;
                switch (b) {
                    case 0:
                        kj5Var.dismiss();
                        return;
                    default:
                        kj5Var.dismiss();
                        v11.u(kj5Var.getContext(), kh6.M0(2131746284, null));
                        return;
                }
            }
        });
        nm9Var.addView(i3, k1f.d(-1, 48.0f, 87, 14.0f, 0.0f, 14.0f, 12.0f));
        int i4 = this.s0;
        nm9Var.setPadding(i4, 0, i4, 0);
        this.b.addView(nm9Var, k1f.e(-1, 84, 87));
        hf9 hf9Var = this.j1;
        hf9Var.setPadding(hf9Var.getPaddingLeft(), this.j1.getPaddingTop(), this.j1.getPaddingRight(), bm.M(76.0f));
        this.j1.setClipToPadding(false);
        wd8 wd8Var = new wd8(this, fArr, nm9Var, (byte) 26);
        this.j1.j(new no7(wd8Var, (byte) 17));
        this.j1.addOnLayoutChangeListener(new bm1(wd8Var, (byte) 8));
        this.Q1.O(false);
    }
}
