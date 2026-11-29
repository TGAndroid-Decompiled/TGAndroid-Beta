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
public final class eh5 extends FrameLayout {
    public final la4 a;
    public final bh5 b;
    public final TextView c;
    public final n86 d;
    public final wqb e;
    public final k86 f;
    public final Paint[] h;
    public ValueAnimator n;

    public eh5(Context context, wqb wqbVar) {
        super(context);
        this.e = wqbVar;
        LinearLayout j = mk9.j(context, 1);
        la4 la4Var = new la4(context, 1, 0, (byte) 1);
        this.a = la4Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = brb.Dk;
        canvas.drawColor(co2.f(0.5f, brb.v0(i, wqbVar), brb.v0(brb.h5, wqbVar)));
        la4Var.setBackgroundBitmap(createBitmap);
        au4 au4Var = la4Var.b;
        au4Var.z = i;
        au4Var.A = brb.Ck;
        au4Var.b();
        j.addView(la4Var, dve.r(160, 160, 1));
        bh5 bh5Var = new bh5(this, context);
        this.b = bh5Var;
        this.h = new Paint[20];
        a(0.0f);
        yxa yxaVar = bh5Var.a;
        yxaVar.q = false;
        yxaVar.J = false;
        yxaVar.K = true;
        yxaVar.H = true;
        yxaVar.l = new q22(this, (byte) 3);
        yxaVar.c();
        la4Var.setStarParticlesView(bh5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        um8.v(textView, 1, 22.0f);
        int i2 = brb.G6;
        asb.X(textView, i2, wqbVar);
        textView.setGravity(1);
        j.addView(textView, dve.t(-2, -2, 1, 24, -8, 24, 0));
        k86 k86Var = new k86(this);
        this.f = k86Var;
        n86 n86Var = new n86(context, k86Var, wqbVar);
        this.d = n86Var;
        n86Var.setTextSize(1, 15.0f);
        n86Var.setGravity(17);
        asb.X(n86Var, i2, wqbVar);
        n86Var.setMovementMethod(LinkMovementMethod.getInstance());
        asb.G(n86Var, brb.J6, wqbVar);
        n86Var.setImportantForAccessibility(2);
        j.addView(n86Var, dve.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(bh5Var, dve.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = brb.Ck;
        wqb wqbVar = this.e;
        int v0 = brb.v0(i, wqbVar);
        int v02 = brb.v0(brb.Dk, wqbVar);
        int f2 = co2.f(f, v0, -371690);
        int f3 = co2.f(f, v02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(co2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k86 k86Var = this.f;
        if (k86Var != null) {
            canvas.save();
            n86 n86Var = this.d;
            canvas.translate(n86Var.getLeft(), n86Var.getTop());
            if (k86Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        la4 la4Var = this.a;
        float measuredHeight = la4Var.getMeasuredHeight() / 2.0f;
        bh5 bh5Var = this.b;
        bh5Var.setTranslationY((measuredHeight + la4Var.getTop()) - (bh5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -hm.L(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = brb.a7;
        wqb wqbVar = this.e;
        asb.h(i2, wqbVar, this);
        this.c.setText(nd6.a0("BoostingBoostsViaGifts", null, 2131753523, new Object[0]));
        if (de2.V(chat)) {
            i = 2131753471;
        } else {
            i = 2131753466;
        }
        String a0 = nd6.a0(null, null, i, new Object[0]);
        n86 n86Var = this.d;
        n86Var.setText(a0);
        asb.X(n86Var, brb.r5, wqbVar);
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
        la4 la4Var = this.a;
        final float f2 = la4Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        hm.r(la4Var.f0);
        la4Var.a();
        la4Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                eh5 eh5Var = eh5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                eh5Var.a.b.l = hm.R1(f3, f4, floatValue);
                au4 au4Var = eh5Var.a.b;
                float f6 = au4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                au4Var.f = (f7 * i) + f6;
                eh5Var.a.b.b();
                eh5Var.a(eh5Var.a.b.l);
            }
        });
        this.n.addListener(new dh5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(r53.h);
        this.n.start();
    }
}
