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
public final class ul5 extends FrameLayout {
    public final fc4 a;
    public final rl5 b;
    public final TextView c;
    public final fd6 d;
    public final yxb e;
    public final cd6 f;
    public final Paint[] h;
    public ValueAnimator n;

    public ul5(Context context, yxb yxbVar) {
        super(context);
        this.e = yxbVar;
        LinearLayout i = ps9.i(context, 1);
        fc4 fc4Var = new fc4(context, 1, 0, (byte) 1);
        this.a = fc4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i2 = cyb.vk;
        canvas.drawColor(hp2.f(0.5f, cyb.u0(i2, yxbVar), cyb.u0(cyb.b5, yxbVar)));
        fc4Var.setBackgroundBitmap(createBitmap);
        ww4 ww4Var = fc4Var.b;
        ww4Var.z = i2;
        ww4Var.A = cyb.uk;
        ww4Var.b();
        i.addView(fc4Var, h3f.r(160, 160, 1));
        rl5 rl5Var = new rl5(this, context);
        this.b = rl5Var;
        this.h = new Paint[20];
        a(0.0f);
        y4b y4bVar = rl5Var.a;
        y4bVar.q = false;
        y4bVar.J = false;
        y4bVar.K = true;
        y4bVar.H = true;
        y4bVar.l = new d32(this, (byte) 3);
        y4bVar.c();
        fc4Var.setStarParticlesView(rl5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        ct8.w(textView, 1, 22.0f);
        int i3 = cyb.A6;
        ezb.X(textView, i3, yxbVar);
        textView.setGravity(1);
        i.addView(textView, h3f.t(-2, -2, 1, 24, -8, 24, 0));
        cd6 cd6Var = new cd6(this);
        this.f = cd6Var;
        fd6 fd6Var = new fd6(context, cd6Var, yxbVar);
        this.d = fd6Var;
        fd6Var.setTextSize(1, 15.0f);
        fd6Var.setGravity(17);
        ezb.X(fd6Var, i3, yxbVar);
        fd6Var.setMovementMethod(LinkMovementMethod.getInstance());
        ezb.G(fd6Var, cyb.D6, yxbVar);
        fd6Var.setImportantForAccessibility(2);
        i.addView(fd6Var, h3f.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(rl5Var, h3f.e(-1, 234, 48));
        addView(i);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = cyb.uk;
        yxb yxbVar = this.e;
        int u0 = cyb.u0(i, yxbVar);
        int u02 = cyb.u0(cyb.vk, yxbVar);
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
        cd6 cd6Var = this.f;
        if (cd6Var != null) {
            canvas.save();
            fd6 fd6Var = this.d;
            canvas.translate(fd6Var.getLeft(), fd6Var.getTop());
            if (cd6Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        fc4 fc4Var = this.a;
        float measuredHeight = fc4Var.getMeasuredHeight() / 2.0f;
        rl5 rl5Var = this.b;
        rl5Var.setTranslationY((measuredHeight + fc4Var.getTop()) - (rl5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -bm.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = cyb.U6;
        yxb yxbVar = this.e;
        ezb.h(i2, yxbVar, this);
        this.c.setText(hi6.a0("BoostingBoostsViaGifts", null, 2131753549, new Object[0]));
        if (bf2.V(chat)) {
            i = 2131753497;
        } else {
            i = 2131753492;
        }
        String a0 = hi6.a0(null, null, i, new Object[0]);
        fd6 fd6Var = this.d;
        fd6Var.setText(a0);
        ezb.X(fd6Var, cyb.l5, yxbVar);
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
        fc4 fc4Var = this.a;
        final float f2 = fc4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        bm.r(fc4Var.f0);
        fc4Var.a();
        fc4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                ul5 ul5Var = ul5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                ul5Var.a.b.l = bm.U1(f3, f4, floatValue);
                ww4 ww4Var = ul5Var.a.b;
                float f6 = ww4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                ww4Var.f = (f7 * i) + f6;
                ul5Var.a.b.b();
                ul5Var.a(ul5Var.a.b.l);
            }
        });
        this.n.addListener(new tl5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(f73.h);
        this.n.start();
    }
}
