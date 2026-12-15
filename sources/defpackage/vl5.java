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
public final class vl5 extends FrameLayout {
    public final gc4 a;
    public final sl5 b;
    public final TextView c;
    public final gd6 d;
    public final ayb e;
    public final dd6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public vl5(Context context, ayb aybVar) {
        super(context);
        this.e = aybVar;
        LinearLayout i = qs9.i(context, 1);
        gc4 gc4Var = new gc4(context, 1, 0, (byte) 1);
        this.a = gc4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i2 = eyb.vk;
        canvas.drawColor(hp2.f(0.5f, eyb.u0(i2, aybVar), eyb.u0(eyb.b5, aybVar)));
        gc4Var.setBackgroundBitmap(createBitmap);
        xw4 xw4Var = gc4Var.b;
        xw4Var.z = i2;
        xw4Var.A = eyb.uk;
        xw4Var.b();
        i.addView(gc4Var, j3f.r(160, 160, 1));
        sl5 sl5Var = new sl5(this, context);
        this.b = sl5Var;
        this.h = new Paint[20];
        a(0.0f);
        z4b z4bVar = sl5Var.a;
        z4bVar.q = false;
        z4bVar.J = false;
        z4bVar.K = true;
        z4bVar.H = true;
        z4bVar.l = new d32(this, (byte) 3);
        z4bVar.c();
        gc4Var.setStarParticlesView(sl5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        dt8.w(textView, 1, 22.0f);
        int i3 = eyb.A6;
        gzb.X(textView, i3, aybVar);
        textView.setGravity(1);
        i.addView(textView, j3f.t(-2, -2, 1, 24, -8, 24, 0));
        dd6 dd6Var = new dd6(this);
        this.f = dd6Var;
        gd6 gd6Var = new gd6(context, dd6Var, aybVar);
        this.d = gd6Var;
        gd6Var.setTextSize(1, 15.0f);
        gd6Var.setGravity(17);
        gzb.X(gd6Var, i3, aybVar);
        gd6Var.setMovementMethod(LinkMovementMethod.getInstance());
        gzb.G(gd6Var, eyb.D6, aybVar);
        gd6Var.setImportantForAccessibility(2);
        i.addView(gd6Var, j3f.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(sl5Var, j3f.e(-1, 234, 48));
        addView(i);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = eyb.uk;
        ayb aybVar = this.e;
        int u0 = eyb.u0(i, aybVar);
        int u02 = eyb.u0(eyb.vk, aybVar);
        int f2 = hp2.f(f, u0, -371690);
        int f3 = hp2.f(f, u02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(hp2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        dd6 dd6Var = this.f;
        if (dd6Var != null) {
            canvas.save();
            gd6 gd6Var = this.d;
            canvas.translate(gd6Var.getLeft(), gd6Var.getTop());
            if (dd6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        gc4 gc4Var = this.a;
        float measuredHeight = gc4Var.getMeasuredHeight() / 2.0f;
        sl5 sl5Var = this.b;
        sl5Var.setTranslationY((measuredHeight + gc4Var.getTop()) - (sl5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -bm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = eyb.U6;
        ayb aybVar = this.e;
        gzb.h(i2, aybVar, this);
        this.c.setText(ii6.a0("BoostingBoostsViaGifts", null, 2131753549, new Object[0]));
        if (bf2.V(chat)) {
            i = 2131753497;
        } else {
            i = 2131753492;
        }
        String a0 = ii6.a0(null, null, i, new Object[0]);
        gd6 gd6Var = this.d;
        gd6Var.setText(a0);
        gzb.X(gd6Var, eyb.l5, aybVar);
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
        gc4 gc4Var = this.a;
        final float f2 = gc4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        bm.r(gc4Var.f0);
        gc4Var.a();
        gc4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                vl5 vl5Var = vl5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                vl5Var.a.b.l = bm.U1(f3, f4, floatValue);
                xw4 xw4Var = vl5Var.a.b;
                float f6 = xw4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                xw4Var.f = (f7 * i) + f6;
                vl5Var.a.b.b();
                vl5Var.a(vl5Var.a.b.l);
            }
        });
        this.n.addListener(new ul5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(f73.h);
        this.n.start();
    }
}
