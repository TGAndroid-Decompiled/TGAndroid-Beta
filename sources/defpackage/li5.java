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
public final class li5 extends FrameLayout {
    public final pa4 a;
    public final ii5 b;
    public final TextView c;
    public final t96 d;
    public final ysb e;
    public final q96 f;
    public final Paint[] h;
    public ValueAnimator n;

    public li5(Context context, ysb ysbVar) {
        super(context);
        this.e = ysbVar;
        LinearLayout i = mm9.i(context, 1);
        pa4 pa4Var = new pa4(context, 1, 0, (byte) 1);
        this.a = pa4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i2 = ctb.Dk;
        canvas.drawColor(yn2.f(0.5f, ctb.v0(i2, ysbVar), ctb.v0(ctb.h5, ysbVar)));
        pa4Var.setBackgroundBitmap(createBitmap);
        xu4 xu4Var = pa4Var.b;
        xu4Var.z = i2;
        xu4Var.A = ctb.Ck;
        xu4Var.b();
        i.addView(pa4Var, uxe.r(160, 160, 1));
        ii5 ii5Var = new ii5(this, context);
        this.b = ii5Var;
        this.h = new Paint[20];
        a(0.0f);
        c0b c0bVar = ii5Var.a;
        c0bVar.q = false;
        c0bVar.J = false;
        c0bVar.K = true;
        c0bVar.H = true;
        c0bVar.l = new l22(this, (byte) 3);
        c0bVar.c();
        pa4Var.setStarParticlesView(ii5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        yo8.v(textView, 1, 22.0f);
        int i3 = ctb.G6;
        aub.X(textView, i3, ysbVar);
        textView.setGravity(1);
        i.addView(textView, uxe.t(-2, -2, 1, 24, -8, 24, 0));
        q96 q96Var = new q96(this);
        this.f = q96Var;
        t96 t96Var = new t96(context, q96Var, ysbVar);
        this.d = t96Var;
        t96Var.setTextSize(1, 15.0f);
        t96Var.setGravity(17);
        aub.X(t96Var, i3, ysbVar);
        t96Var.setMovementMethod(LinkMovementMethod.getInstance());
        aub.G(t96Var, ctb.J6, ysbVar);
        t96Var.setImportantForAccessibility(2);
        i.addView(t96Var, uxe.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(ii5Var, uxe.e(-1, 234, 48));
        addView(i);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = ctb.Ck;
        ysb ysbVar = this.e;
        int v0 = ctb.v0(i, ysbVar);
        int v02 = ctb.v0(ctb.Dk, ysbVar);
        int f2 = yn2.f(f, v0, -371690);
        int f3 = yn2.f(f, v02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(yn2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        q96 q96Var = this.f;
        if (q96Var != null) {
            canvas.save();
            t96 t96Var = this.d;
            canvas.translate(t96Var.getLeft(), t96Var.getTop());
            if (q96Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        pa4 pa4Var = this.a;
        float measuredHeight = pa4Var.getMeasuredHeight() / 2.0f;
        ii5 ii5Var = this.b;
        ii5Var.setTranslationY((measuredHeight + pa4Var.getTop()) - (ii5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -gl.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = ctb.a7;
        ysb ysbVar = this.e;
        aub.h(i2, ysbVar, this);
        this.c.setText(ve6.a0("BoostingBoostsViaGifts", null, 2131753547, new Object[0]));
        if (ae2.V(chat)) {
            i = 2131753495;
        } else {
            i = 2131753490;
        }
        String a0 = ve6.a0(null, null, i, new Object[0]);
        t96 t96Var = this.d;
        t96Var.setText(a0);
        aub.X(t96Var, ctb.r5, ysbVar);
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
        pa4 pa4Var = this.a;
        final float f2 = pa4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        gl.r(pa4Var.f0);
        pa4Var.a();
        pa4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                li5 li5Var = li5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                li5Var.a.b.l = gl.S1(f3, f4, floatValue);
                xu4 xu4Var = li5Var.a.b;
                float f6 = xu4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                xu4Var.f = (f7 * i) + f6;
                li5Var.a.b.b();
                li5Var.a(li5Var.a.b.l);
            }
        });
        this.n.addListener(new ki5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(q53.h);
        this.n.start();
    }
}
