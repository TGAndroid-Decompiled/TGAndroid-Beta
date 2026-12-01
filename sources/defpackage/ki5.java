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
public final class ki5 extends FrameLayout {
    public final oa4 a;
    public final hi5 b;
    public final TextView c;
    public final t96 d;
    public final atb e;
    public final q96 f;
    public final Paint[] h;
    public ValueAnimator n;

    public ki5(Context context, atb atbVar) {
        super(context);
        this.e = atbVar;
        LinearLayout i = nm9.i(context, 1);
        oa4 oa4Var = new oa4(context, 1, 0, (byte) 1);
        this.a = oa4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i2 = etb.Dk;
        canvas.drawColor(yn2.f(0.5f, etb.v0(i2, atbVar), etb.v0(etb.h5, atbVar)));
        oa4Var.setBackgroundBitmap(createBitmap);
        wu4 wu4Var = oa4Var.b;
        wu4Var.z = i2;
        wu4Var.A = etb.Ck;
        wu4Var.b();
        i.addView(oa4Var, vxe.r(160, 160, 1));
        hi5 hi5Var = new hi5(this, context);
        this.b = hi5Var;
        this.h = new Paint[20];
        a(0.0f);
        d0b d0bVar = hi5Var.a;
        d0bVar.q = false;
        d0bVar.J = false;
        d0bVar.K = true;
        d0bVar.H = true;
        d0bVar.l = new l22(this, (byte) 3);
        d0bVar.c();
        oa4Var.setStarParticlesView(hi5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        zo8.v(textView, 1, 22.0f);
        int i3 = etb.G6;
        cub.X(textView, i3, atbVar);
        textView.setGravity(1);
        i.addView(textView, vxe.t(-2, -2, 1, 24, -8, 24, 0));
        q96 q96Var = new q96(this);
        this.f = q96Var;
        t96 t96Var = new t96(context, q96Var, atbVar);
        this.d = t96Var;
        t96Var.setTextSize(1, 15.0f);
        t96Var.setGravity(17);
        cub.X(t96Var, i3, atbVar);
        t96Var.setMovementMethod(LinkMovementMethod.getInstance());
        cub.G(t96Var, etb.J6, atbVar);
        t96Var.setImportantForAccessibility(2);
        i.addView(t96Var, vxe.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(hi5Var, vxe.e(-1, 234, 48));
        addView(i);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = etb.Ck;
        atb atbVar = this.e;
        int v0 = etb.v0(i, atbVar);
        int v02 = etb.v0(etb.Dk, atbVar);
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
        oa4 oa4Var = this.a;
        float measuredHeight = oa4Var.getMeasuredHeight() / 2.0f;
        hi5 hi5Var = this.b;
        hi5Var.setTranslationY((measuredHeight + oa4Var.getTop()) - (hi5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -gl.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = etb.a7;
        atb atbVar = this.e;
        cub.h(i2, atbVar, this);
        this.c.setText(ue6.a0("BoostingBoostsViaGifts", null, 2131753547, new Object[0]));
        if (ae2.V(chat)) {
            i = 2131753495;
        } else {
            i = 2131753490;
        }
        String a0 = ue6.a0(null, null, i, new Object[0]);
        t96 t96Var = this.d;
        t96Var.setText(a0);
        cub.X(t96Var, etb.r5, atbVar);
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
        oa4 oa4Var = this.a;
        final float f2 = oa4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        gl.r(oa4Var.f0);
        oa4Var.a();
        oa4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                ki5 ki5Var = ki5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                ki5Var.a.b.l = gl.S1(f3, f4, floatValue);
                wu4 wu4Var = ki5Var.a.b;
                float f6 = wu4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                wu4Var.f = (f7 * i) + f6;
                ki5Var.a.b.b();
                ki5Var.a(ki5Var.a.b.l);
            }
        });
        this.n.addListener(new ji5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(q53.h);
        this.n.start();
    }
}
