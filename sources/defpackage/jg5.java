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
public final class jg5 extends FrameLayout {
    public final r94 a;
    public final gg5 b;
    public final TextView c;
    public final s76 d;
    public final kqb e;
    public final p76 f;
    public final Paint[] h;
    public ValueAnimator n;

    public jg5(Context context, kqb kqbVar) {
        super(context);
        this.e = kqbVar;
        LinearLayout j = ck9.j(context, 1);
        r94 r94Var = new r94(context, 1, 0, (byte) 1);
        this.a = r94Var;
        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        int i = pqb.Dk;
        canvas.drawColor(en2.f(0.5f, pqb.v0(i, kqbVar), pqb.v0(pqb.h5, kqbVar)));
        r94Var.setBackgroundBitmap(createBitmap);
        vt4 vt4Var = r94Var.b;
        vt4Var.z = i;
        vt4Var.A = pqb.Ck;
        vt4Var.b();
        j.addView(r94Var, que.r(160, 160, 1));
        gg5 gg5Var = new gg5(this, context);
        this.b = gg5Var;
        this.h = new Paint[20];
        a(0.0f);
        rxa rxaVar = gg5Var.a;
        rxaVar.q = false;
        rxaVar.J = false;
        rxaVar.K = true;
        rxaVar.H = true;
        rxaVar.l = new u12(this, (byte) 3);
        rxaVar.c();
        r94Var.setStarParticlesView(gg5Var);
        TextView textView = new TextView(context);
        this.c = textView;
        km8.v(textView, 1, 22.0f);
        int i2 = pqb.G6;
        nrb.X(textView, i2, kqbVar);
        textView.setGravity(1);
        j.addView(textView, que.t(-2, -2, 1, 24, -8, 24, 0));
        p76 p76Var = new p76(this);
        this.f = p76Var;
        s76 s76Var = new s76(context, p76Var, kqbVar);
        this.d = s76Var;
        s76Var.setTextSize(1, 15.0f);
        s76Var.setGravity(17);
        nrb.X(s76Var, i2, kqbVar);
        s76Var.setMovementMethod(LinkMovementMethod.getInstance());
        nrb.G(s76Var, pqb.J6, kqbVar);
        s76Var.setImportantForAccessibility(2);
        j.addView(s76Var, que.d(-1, -2.0f, 17, 24.0f, 8.0f, 24.0f, 18.0f));
        setClipChildren(false);
        addView(gg5Var, que.e(-1, 234, 48));
        addView(j);
        setWillNotDraw(false);
    }

    public final void a(float f) {
        int i = pqb.Ck;
        kqb kqbVar = this.e;
        int v0 = pqb.v0(i, kqbVar);
        int v02 = pqb.v0(pqb.Dk, kqbVar);
        int f2 = en2.f(f, v0, -371690);
        int f3 = en2.f(f, v02, -14281);
        int i2 = 0;
        while (true) {
            Paint[] paintArr = this.h;
            if (i2 < paintArr.length) {
                paintArr[i2] = new Paint(1);
                paintArr[i2].setColorFilter(new PorterDuffColorFilter(en2.f(i2 / (paintArr.length - 1), f2, f3), PorterDuff.Mode.SRC_IN));
                i2++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        p76 p76Var = this.f;
        if (p76Var != null) {
            canvas.save();
            s76 s76Var = this.d;
            canvas.translate(s76Var.getLeft(), s76Var.getTop());
            if (p76Var.g(canvas)) {
                invalidate();
            }
            canvas.restore();
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        r94 r94Var = this.a;
        float measuredHeight = r94Var.getMeasuredHeight() / 2.0f;
        gg5 gg5Var = this.b;
        gg5Var.setTranslationY((measuredHeight + r94Var.getTop()) - (gg5Var.getMeasuredHeight() / 2.0f));
    }

    public void setBoostViaGifsText(TLRPC.Chat chat) {
        int i;
        setOutlineProvider(new ViewOutlineProvider());
        setClipToOutline(true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
        marginLayoutParams.topMargin = -gl.M(6.0f);
        setLayoutParams(marginLayoutParams);
        int i2 = pqb.a7;
        kqb kqbVar = this.e;
        nrb.h(i2, kqbVar, this);
        this.c.setText(sc6.a0("BoostingBoostsViaGifts", null, 2131753547, new Object[0]));
        if (fd2.V(chat)) {
            i = 2131753495;
        } else {
            i = 2131753490;
        }
        String a0 = sc6.a0(null, null, i, new Object[0]);
        s76 s76Var = this.d;
        s76Var.setText(a0);
        nrb.X(s76Var, pqb.r5, kqbVar);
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
        r94 r94Var = this.a;
        final float f2 = r94Var.b.l;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.n = ValueAnimator.ofFloat(0.0f, 1.0f);
        final float[] fArr = {0.0f};
        gl.r(r94Var.f0);
        r94Var.a();
        r94Var.l();
        this.n.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
            @Override
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                int i;
                jg5 jg5Var = jg5.this;
                float[] fArr2 = fArr;
                float f3 = f2;
                float f4 = f;
                boolean z2 = z;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                float f5 = floatValue - fArr2[0];
                fArr2[0] = floatValue;
                jg5Var.a.b.l = gl.S1(f3, f4, floatValue);
                vt4 vt4Var = jg5Var.a.b;
                float f6 = vt4Var.f;
                float f7 = f5 * 360.0f;
                if (z2) {
                    i = 1;
                } else {
                    i = -1;
                }
                vt4Var.f = (f7 * i) + f6;
                jg5Var.a.b.b();
                jg5Var.a(jg5Var.a.b.l);
            }
        });
        this.n.addListener(new ig5(this, fArr, f2, f, z));
        this.n.setDuration(680L);
        this.n.setInterpolator(t43.h);
        this.n.start();
    }
}
