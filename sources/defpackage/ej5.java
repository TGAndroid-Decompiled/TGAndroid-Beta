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
public final class ej5 extends FrameLayout {
    public final ib4 a;
    public final bj5 b;
    public final TextView c;
    public final ma6 d;
    public final rtb e;
    public final ja6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public ej5(Context context, rtb rtbVar) {
        super(context);
        this.e = rtbVar;
        LinearLayout j = cn9.j(context, 1);
        ib4 ib4Var = new ib4(context, 1, 0, (byte) 1);
        this.a = ib4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = wtb.Dk;
        canvas.drawColor(lo2.f(0.5f, wtb.v0(i, rtbVar), wtb.v0(wtb.h5, rtbVar)));
        ib4Var.setBackgroundBitmap(createBitmap);
        pv4 pv4Var = ib4Var.b;
        pv4Var.z = i;
        pv4Var.A = wtb.Ck;
        pv4Var.b();
        j.addView(ib4Var, sye.r(160, 160, 1));
        bj5 bj5Var = new bj5(this, context);
        this.b = bj5Var;
        this.h = new Paint[20];
        a(0.0f);
        v0b v0bVar = bj5Var.a;
        v0bVar.q = false;
        v0bVar.J = false;
        v0bVar.K = true;
        v0bVar.H = true;
        v0bVar.l = new y22(this, (byte) 3);
        v0bVar.c();
        ib4Var.setStarParticlesView(bj5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        np8.v(textView, 1, 22.0f);
        int i2 = wtb.G6;
        uub.X(textView, i2, rtbVar);
        textView.setGravity(1);
        j.addView(textView, sye.t(-2, -2, 1, 24, -8, 24, 0));
        ja6 ja6Var = new ja6(this);
        this.f = ja6Var;
        ma6 ma6Var = new ma6(context, ja6Var, rtbVar);
        this.d = ma6Var;
        ma6Var.setTextSize(1, 15.0f);
        ma6Var.setGravity(17);
        uub.X(ma6Var, i2, rtbVar);
        ma6Var.setMovementMethod(LinkMovementMethod.getInstance());
        uub.G(ma6Var, wtb.J6, rtbVar);
        ma6Var.setImportantForAccessibility(2);
        j.addView(ma6Var, sye.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(bj5Var, sye.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = wtb.Ck;
        rtb rtbVar = this.e;
        int v0 = wtb.v0(i, rtbVar);
        int v02 = wtb.v0(wtb.Dk, rtbVar);
        int f2 = lo2.f(f, v0, -371690);
        int f3 = lo2.f(f, v02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(lo2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ja6 ja6Var = this.f;
        if (ja6Var != null) {
            canvas.save();
            ma6 ma6Var = this.d;
            canvas.translate(ma6Var.getLeft(), ma6Var.getTop());
            if (ja6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ib4 ib4Var = this.a;
        float measuredHeight = ib4Var.getMeasuredHeight() / 2.0f;
        bj5 bj5Var = this.b;
        bj5Var.setTranslationY((measuredHeight + ib4Var.getTop()) - (bj5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -ol.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = wtb.a7;
        rtb rtbVar = this.e;
        uub.h(i2, rtbVar, this);
        this.c.setText(of6.a0("BoostingBoostsViaGifts", null, 2131753547, new Object[0]));
        if (ne2.V(chat)) {
            i = 2131753495;
        } else {
            i = 2131753490;
        }
        String a0 = of6.a0(null, null, i, new Object[0]);
        ma6 ma6Var = this.d;
        ma6Var.setText(a0);
        uub.X(ma6Var, wtb.r5, rtbVar);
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
        ib4 ib4Var = this.a;
        final float f2 = ib4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        ol.r(ib4Var.f0);
        ib4Var.a();
        ib4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                ej5 ej5Var = ej5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                ej5Var.a.b.l = ol.S1(f3, f4, floatValue);
                pv4 pv4Var = ej5Var.a.b;
                float f6 = pv4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                pv4Var.f = (f7 * i) + f6;
                ej5Var.a.b.b();
                ej5Var.a(ej5Var.a.b.l);
            }
        });
        this.n.addListener(new dj5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(j63.h);
        this.n.start();
    }
}
