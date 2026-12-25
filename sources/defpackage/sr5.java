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
public final class sr5 extends FrameLayout {
    public final vg4 a;
    public final pr5 b;
    public final TextView c;
    public final tj6 d;
    public final z6c e;
    public final qj6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public sr5(Context context, z6c z6cVar) {
        super(context);
        this.e = z6cVar;
        LinearLayout j = hd9.j(context, 1);
        vg4 vg4Var = new vg4(context, 1, 0, (byte) 1);
        this.a = vg4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = d7c.vk;
        canvas.drawColor(mr2.f(0.5f, d7c.u0(i, z6cVar), d7c.u0(d7c.b5, z6cVar)));
        vg4Var.setBackgroundBitmap(createBitmap);
        e25 e25Var = vg4Var.b;
        e25Var.z = i;
        e25Var.A = d7c.uk;
        e25Var.b();
        j.addView(vg4Var, eff.r(160, 160, 1));
        pr5 pr5Var = new pr5(this, context);
        this.b = pr5Var;
        this.h = new Paint[20];
        a(0.0f);
        tdb tdbVar = pr5Var.a;
        tdbVar.q = false;
        tdbVar.J = false;
        tdbVar.K = true;
        tdbVar.H = true;
        tdbVar.l = new a52(this, (byte) 3);
        tdbVar.c();
        vg4Var.setStarParticlesView(pr5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        k09.w(textView, 1, 22.0f);
        int i2 = d7c.A6;
        f8c.X(textView, i2, z6cVar);
        textView.setGravity(1);
        j.addView(textView, eff.t(-2, -2, 1, 24, -8, 24, 0));
        qj6 qj6Var = new qj6(this);
        this.f = qj6Var;
        tj6 tj6Var = new tj6(context, qj6Var, z6cVar);
        this.d = tj6Var;
        tj6Var.setTextSize(1, 15.0f);
        tj6Var.setGravity(17);
        f8c.X(tj6Var, i2, z6cVar);
        tj6Var.setMovementMethod(LinkMovementMethod.getInstance());
        f8c.G(tj6Var, d7c.D6, z6cVar);
        tj6Var.setImportantForAccessibility(2);
        j.addView(tj6Var, eff.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(pr5Var, eff.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = d7c.uk;
        z6c z6cVar = this.e;
        int u0 = d7c.u0(i, z6cVar);
        int u02 = d7c.u0(d7c.vk, z6cVar);
        int f2 = mr2.f(f, u0, -371690);
        int f3 = mr2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(mr2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        qj6 qj6Var = this.f;
        if (qj6Var != null) {
            canvas.save();
            tj6 tj6Var = this.d;
            canvas.translate(tj6Var.getLeft(), tj6Var.getTop());
            if (qj6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        vg4 vg4Var = this.a;
        float measuredHeight = vg4Var.getMeasuredHeight() / 2.0f;
        pr5 pr5Var = this.b;
        pr5Var.setTranslationY((measuredHeight + vg4Var.getTop()) - (pr5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -cn.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = d7c.U6;
        z6c z6cVar = this.e;
        f8c.h(i2, z6cVar, this);
        this.c.setText(uo6.a0("BoostingBoostsViaGifts", null, 2131753517, new Object[0]));
        if (fh2.V(chat)) {
            i = 2131753465;
        } else {
            i = 2131753460;
        }
        String a0 = uo6.a0(null, null, i, new Object[0]);
        tj6 tj6Var = this.d;
        tj6Var.setText(a0);
        f8c.X(tj6Var, d7c.l5, z6cVar);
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
        vg4 vg4Var = this.a;
        final float f2 = vg4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        cn.r(vg4Var.i0);
        vg4Var.a();
        vg4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                sr5 sr5Var = sr5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                sr5Var.a.b.l = cn.V1(f3, f4, floatValue);
                e25 e25Var = sr5Var.a.b;
                float f6 = e25Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                e25Var.f = (f7 * i) + f6;
                sr5Var.a.b.b();
                sr5Var.a(sr5Var.a.b.l);
            }
        });
        this.n.addListener(new rr5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(k93.h);
        this.n.start();
    }
}
