package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.method.LinkMovementMethod;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class nh5 extends FrameLayout {
    public final t94 a;
    public final kh5 b;
    public final TextView c;
    public final v86 d;
    public final trb e;
    public final s86 f;
    public final Paint[] h;
    public ValueAnimator n;

    public nh5(Context context, trb trbVar) {
        super(context);
        this.e = trbVar;
        LinearLayout i = jl9.i(context, 1);
        t94 t94Var = new t94(context, 1, 0, (byte) 1);
        this.a = t94Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i2 = xrb.Dk;
        canvas.drawColor(fn2.f(0.5f, xrb.v0(i2, trbVar), xrb.v0(xrb.h5, trbVar)));
        t94Var.setBackgroundBitmap(createBitmap);
        au4 au4Var = t94Var.b;
        au4Var.z = i2;
        au4Var.A = xrb.Ck;
        au4Var.b();
        i.addView(t94Var, rwe.r(160, 160, 1));
        kh5 kh5Var = new kh5(this, context);
        this.b = kh5Var;
        this.h = new Paint[20];
        a(0.0f);
        yya yyaVar = kh5Var.a;
        yyaVar.q = false;
        yyaVar.J = false;
        yyaVar.K = true;
        yyaVar.H = true;
        yyaVar.l = new u12(this, (byte) 3);
        yyaVar.c();
        t94Var.setStarParticlesView(kh5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        tn8.v(textView, 1, 22.0f);
        int i3 = xrb.G6;
        vsb.X(textView, i3, trbVar);
        textView.setGravity(1);
        i.addView(textView, rwe.t(-2, -2, 1, 24, -8, 24, 0));
        s86 s86Var = new s86(this);
        this.f = s86Var;
        v86 v86Var = new v86(context, s86Var, trbVar);
        this.d = v86Var;
        v86Var.setTextSize(1, 15.0f);
        v86Var.setGravity(17);
        vsb.X(v86Var, i3, trbVar);
        v86Var.setMovementMethod(LinkMovementMethod.getInstance());
        vsb.G(v86Var, xrb.J6, trbVar);
        v86Var.setImportantForAccessibility(2);
        i.addView(v86Var, rwe.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(kh5Var, rwe.e(-1, 234, 48));
        addView(i);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = xrb.Ck;
        trb trbVar = this.e;
        int v0 = xrb.v0(i, trbVar);
        int v02 = xrb.v0(xrb.Dk, trbVar);
        int f2 = fn2.f(f, v0, -371690);
        int f3 = fn2.f(f, v02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(fn2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        s86 s86Var = this.f;
        if (s86Var != null) {
            canvas.save();
            v86 v86Var = this.d;
            canvas.translate(v86Var.getLeft(), v86Var.getTop());
            if (s86Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        t94 t94Var = this.a;
        float measuredHeight = t94Var.getMeasuredHeight() / 2.0f;
        kh5 kh5Var = this.b;
        kh5Var.setTranslationY((measuredHeight + t94Var.getTop()) - (kh5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -hl.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = xrb.a7;
        trb trbVar = this.e;
        vsb.h(i2, trbVar, this);
        this.c.setText(xd6.a0("BoostingBoostsViaGifts", null, 2131753547, new Object[0]));
        if (gd2.V(chat)) {
            i = 2131753495;
        } else {
            i = 2131753490;
        }
        String a0 = xd6.a0(null, null, i, new Object[0]);
        v86 v86Var = this.d;
        v86Var.setText(a0);
        vsb.X(v86Var, xrb.r5, trbVar);
    }

    public void setPaused(boolean z) {
        this.a.setPaused(z);
        this.b.setPaused(z);
    }

    public void setStars(final boolean z) {
        final float f;
        ValueAnimator valueAnimator = this.n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        t94 t94Var = this.a;
        final float f2 = t94Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        hl.r(t94Var.f0);
        t94Var.a();
        t94Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                nh5 nh5Var = nh5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                nh5Var.a.b.l = hl.S1(f3, f4, floatValue);
                au4 au4Var = nh5Var.a.b;
                float f6 = au4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                au4Var.f = (f7 * i) + f6;
                nh5Var.a.b.b();
                nh5Var.a(nh5Var.a.b.l);
            }
        });
        this.n.addListener(new mh5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(v43.h);
        this.n.start();
    }
}
