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
public final class uj5 extends FrameLayout {
    public final mb4 a;
    public final rj5 b;
    public final TextView c;
    public final db6 d;
    public final nvb e;
    public final ab6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public uj5(Context context, nvb nvbVar) {
        super(context);
        this.e = nvbVar;
        LinearLayout j = to9.j(context, 1);
        mb4 mb4Var = new mb4(context, 1, 0, (byte) 1);
        this.a = mb4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = svb.Bk;
        canvas.drawColor(qo2.f(0.5f, svb.w0(i, nvbVar), svb.w0(svb.h5, nvbVar)));
        mb4Var.setBackgroundBitmap(createBitmap);
        ew4 ew4Var = mb4Var.b;
        ew4Var.z = i;
        ew4Var.A = svb.Ak;
        ew4Var.b();
        j.addView(mb4Var, n0f.r(160, 160, 1));
        rj5 rj5Var = new rj5(this, context);
        this.b = rj5Var;
        this.h = new Paint[20];
        a(0.0f);
        s2b s2bVar = rj5Var.a;
        s2bVar.q = false;
        s2bVar.J = false;
        s2bVar.K = true;
        s2bVar.H = true;
        s2bVar.l = new d32(this, (byte) 3);
        s2bVar.c();
        mb4Var.setStarParticlesView(rj5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        er8.v(textView, 1, 22.0f);
        int i2 = svb.G6;
        qwb.X(textView, i2, nvbVar);
        textView.setGravity(1);
        j.addView(textView, n0f.t(-2, -2, 1, 24, -8, 24, 0));
        ab6 ab6Var = new ab6(this);
        this.f = ab6Var;
        db6 db6Var = new db6(context, ab6Var, nvbVar);
        this.d = db6Var;
        db6Var.setTextSize(1, 15.0f);
        db6Var.setGravity(17);
        qwb.X(db6Var, i2, nvbVar);
        db6Var.setMovementMethod(LinkMovementMethod.getInstance());
        qwb.G(db6Var, svb.J6, nvbVar);
        db6Var.setImportantForAccessibility(2);
        j.addView(db6Var, n0f.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(rj5Var, n0f.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = svb.Ak;
        nvb nvbVar = this.e;
        int w0 = svb.w0(i, nvbVar);
        int w02 = svb.w0(svb.Bk, nvbVar);
        int f2 = qo2.f(f, w0, -371690);
        int f3 = qo2.f(f, w02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(qo2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ab6 ab6Var = this.f;
        if (ab6Var != null) {
            canvas.save();
            db6 db6Var = this.d;
            canvas.translate(db6Var.getLeft(), db6Var.getTop());
            if (ab6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        mb4 mb4Var = this.a;
        float measuredHeight = mb4Var.getMeasuredHeight() / 2.0f;
        rj5 rj5Var = this.b;
        rj5Var.setTranslationY((measuredHeight + mb4Var.getTop()) - (rj5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -ul.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = svb.a7;
        nvb nvbVar = this.e;
        qwb.h(i2, nvbVar, this);
        this.c.setText(fg6.a0("BoostingBoostsViaGifts", null, 2131753548, new Object[0]));
        if (se2.V(chat)) {
            i = 2131753496;
        } else {
            i = 2131753491;
        }
        String a0 = fg6.a0(null, null, i, new Object[0]);
        db6 db6Var = this.d;
        db6Var.setText(a0);
        qwb.X(db6Var, svb.r5, nvbVar);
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
        mb4 mb4Var = this.a;
        final float f2 = mb4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        ul.r(mb4Var.f0);
        mb4Var.a();
        mb4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                uj5 uj5Var = uj5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                uj5Var.a.b.l = ul.T1(f3, f4, floatValue);
                ew4 ew4Var = uj5Var.a.b;
                float f6 = ew4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                ew4Var.f = (f7 * i) + f6;
                uj5Var.a.b.b();
                uj5Var.a(uj5Var.a.b.l);
            }
        });
        this.n.addListener(new tj5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(n63.h);
        this.n.start();
    }
}
