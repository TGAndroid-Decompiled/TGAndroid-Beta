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
public final class pq5 extends FrameLayout {
    public final tf4 a;
    public final mq5 b;
    public final TextView c;
    public final mi6 d;
    public final f6c e;
    public final ji6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public pq5(Context context, f6c f6cVar) {
        super(context);
        this.e = f6cVar;
        LinearLayout k = le9.k(context, 1);
        tf4 tf4Var = new tf4(context, 1, 0, (byte) 1);
        this.a = tf4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = j6c.vk;
        canvas.drawColor(lq2.f(0.5f, j6c.u0(i, f6cVar), j6c.u0(j6c.b5, f6cVar)));
        tf4Var.setBackgroundBitmap(createBitmap);
        b15 b15Var = tf4Var.b;
        b15Var.z = i;
        b15Var.A = j6c.uk;
        b15Var.b();
        k.addView(tf4Var, zdf.r(160, 160, 1));
        mq5 mq5Var = new mq5(this, context);
        this.b = mq5Var;
        this.h = new Paint[20];
        a(0.0f);
        vcb vcbVar = mq5Var.a;
        vcbVar.q = false;
        vcbVar.J = false;
        vcbVar.K = true;
        vcbVar.H = true;
        vcbVar.l = new f42(this, (byte) 3);
        vcbVar.c();
        tf4Var.setStarParticlesView(mq5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        wz8.w(textView, 1, 22.0f);
        int i2 = j6c.A6;
        m7c.X(textView, i2, f6cVar);
        textView.setGravity(1);
        k.addView(textView, zdf.t(-2, -2, 1, 24, -8, 24, 0));
        ji6 ji6Var = new ji6(this);
        this.f = ji6Var;
        mi6 mi6Var = new mi6(context, ji6Var, f6cVar);
        this.d = mi6Var;
        mi6Var.setTextSize(1, 15.0f);
        mi6Var.setGravity(17);
        m7c.X(mi6Var, i2, f6cVar);
        mi6Var.setMovementMethod(LinkMovementMethod.getInstance());
        m7c.G(mi6Var, j6c.D6, f6cVar);
        mi6Var.setImportantForAccessibility(2);
        k.addView(mi6Var, zdf.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(mq5Var, zdf.e(-1, 234, 48));
        addView(k);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = j6c.uk;
        f6c f6cVar = this.e;
        int u0 = j6c.u0(i, f6cVar);
        int u02 = j6c.u0(j6c.vk, f6cVar);
        int f2 = lq2.f(f, u0, -371690);
        int f3 = lq2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(lq2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ji6 ji6Var = this.f;
        if (ji6Var != null) {
            canvas.save();
            mi6 mi6Var = this.d;
            canvas.translate(mi6Var.getLeft(), mi6Var.getTop());
            if (ji6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        tf4 tf4Var = this.a;
        float measuredHeight = tf4Var.getMeasuredHeight() / 2.0f;
        mq5 mq5Var = this.b;
        mq5Var.setTranslationY((measuredHeight + tf4Var.getTop()) - (mq5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -cm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = j6c.U6;
        f6c f6cVar = this.e;
        m7c.h(i2, f6cVar, this);
        this.c.setText(on6.a0("BoostingBoostsViaGifts", null, 2131753549, new Object[0]));
        if (dg2.V(chat)) {
            i = 2131753497;
        } else {
            i = 2131753492;
        }
        String a0 = on6.a0(null, null, i, new Object[0]);
        mi6 mi6Var = this.d;
        mi6Var.setText(a0);
        m7c.X(mi6Var, j6c.l5, f6cVar);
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
        tf4 tf4Var = this.a;
        final float f2 = tf4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        cm.r(tf4Var.i0);
        tf4Var.a();
        tf4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                pq5 pq5Var = pq5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                pq5Var.a.b.l = cm.U1(f3, f4, floatValue);
                b15 b15Var = pq5Var.a.b;
                float f6 = b15Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                b15Var.f = (f7 * i) + f6;
                pq5Var.a.b.b();
                pq5Var.a(pq5Var.a.b.l);
            }
        });
        this.n.addListener(new oq5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(i83.h);
        this.n.start();
    }
}
