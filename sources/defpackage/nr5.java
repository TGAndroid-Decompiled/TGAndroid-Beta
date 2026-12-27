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
public final class nr5 extends FrameLayout {
    public final qg4 a;
    public final kr5 b;
    public final TextView c;
    public final pj6 d;
    public final krd e;
    public final mj6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public nr5(Context context, krd krdVar) {
        super(context);
        this.e = krdVar;
        LinearLayout j = de9.j(context, 1);
        qg4 qg4Var = new qg4(context, 1, 0, (byte) 1);
        this.a = qg4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = ord.vk;
        canvas.drawColor(gr2.f(0.5f, ord.u0(i, krdVar), ord.u0(ord.b5, krdVar)));
        qg4Var.setBackgroundBitmap(createBitmap);
        a25 a25Var = qg4Var.b;
        a25Var.z = i;
        a25Var.A = ord.uk;
        a25Var.b();
        j.addView(qg4Var, tzg.r(160, 160, 1));
        kr5 kr5Var = new kr5(this, context);
        this.b = kr5Var;
        this.h = new Paint[20];
        a(0.0f);
        meb mebVar = kr5Var.a;
        mebVar.q = false;
        mebVar.J = false;
        mebVar.K = true;
        mebVar.H = true;
        mebVar.l = new v42(this, (byte) 3);
        mebVar.c();
        qg4Var.setStarParticlesView(kr5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        g19.w(textView, 1, 22.0f);
        int i2 = ord.A6;
        qsd.X(textView, i2, krdVar);
        textView.setGravity(1);
        j.addView(textView, tzg.t(-2, -2, 1, 24, -8, 24, 0));
        mj6 mj6Var = new mj6(this);
        this.f = mj6Var;
        pj6 pj6Var = new pj6(context, mj6Var, krdVar);
        this.d = pj6Var;
        pj6Var.setTextSize(1, 15.0f);
        pj6Var.setGravity(17);
        qsd.X(pj6Var, i2, krdVar);
        pj6Var.setMovementMethod(LinkMovementMethod.getInstance());
        qsd.G(pj6Var, ord.D6, krdVar);
        pj6Var.setImportantForAccessibility(2);
        j.addView(pj6Var, tzg.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(kr5Var, tzg.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = ord.uk;
        krd krdVar = this.e;
        int u0 = ord.u0(i, krdVar);
        int u02 = ord.u0(ord.vk, krdVar);
        int f2 = gr2.f(f, u0, -371690);
        int f3 = gr2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(gr2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        mj6 mj6Var = this.f;
        if (mj6Var != null) {
            canvas.save();
            pj6 pj6Var = this.d;
            canvas.translate(pj6Var.getLeft(), pj6Var.getTop());
            if (mj6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        qg4 qg4Var = this.a;
        float measuredHeight = qg4Var.getMeasuredHeight() / 2.0f;
        kr5 kr5Var = this.b;
        kr5Var.setTranslationY((measuredHeight + qg4Var.getTop()) - (kr5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -an.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = ord.U6;
        krd krdVar = this.e;
        qsd.h(i2, krdVar, this);
        this.c.setText(qo6.a0("BoostingBoostsViaGifts", null, 2131753517, new Object[0]));
        if (yg2.V(chat)) {
            i = 2131753465;
        } else {
            i = 2131753460;
        }
        String a0 = qo6.a0(null, null, i, new Object[0]);
        pj6 pj6Var = this.d;
        pj6Var.setText(a0);
        qsd.X(pj6Var, ord.l5, krdVar);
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
        qg4 qg4Var = this.a;
        final float f2 = qg4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        an.r(qg4Var.i0);
        qg4Var.a();
        qg4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                nr5 nr5Var = nr5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                nr5Var.a.b.l = an.V1(f3, f4, floatValue);
                a25 a25Var = nr5Var.a.b;
                float f6 = a25Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                a25Var.f = (f7 * i) + f6;
                nr5Var.a.b.b();
                nr5Var.a(nr5Var.a.b.l);
            }
        });
        this.n.addListener(new mr5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(d93.h);
        this.n.start();
    }
}
