package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class q79 extends FrameLayout {
    public final d79 a;
    public final d79 b;
    public final rq9 c;
    public ga8 d;
    public p79 e;
    public int f;

    public q79(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ?? imageView = new ImageView(activity);
        this.a = imageView;
        ?? imageView2 = new ImageView(activity);
        this.b = imageView2;
        imageView.f(2131624236, 37, 37, null);
        imageView2.f(2131624226, 37, 37, null);
        imageView2.setAlpha(0.0f);
        addView((View) imageView, g2i.c(37.0f, 37));
        addView((View) imageView2, g2i.c(37.0f, 37));
        rq9 g0 = ave.g0(pm.M(37.0f), 0, en2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        p79 p79Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (p79Var = this.e) != null) {
                    q79[] q79VarArr = (q79[]) ((xp0) ((s09) p79Var).b).d;
                    int length = q79VarArr.length;
                    while (i2 < length) {
                        q79 q79Var = q79VarArr[i2];
                        d79 d79Var = q79Var.a;
                        d79 d79Var2 = q79Var.b;
                        d79Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        d79Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                p79 p79Var2 = this.e;
                if (p79Var2 != null) {
                    q79[] q79VarArr2 = (q79[]) ((xp0) ((s09) p79Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        q79 q79Var2 = q79VarArr2[i3];
                        d79 d79Var3 = q79Var2.a;
                        d79 d79Var4 = q79Var2.b;
                        d79Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        d79Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    ga8 ga8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    xp0 xp0Var = (xp0) ga8Var.c;
                    Activity activity = (Activity) ga8Var.b;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = pm.M(133.0f);
                        imageView.f(2131624194, 133, 133, null);
                        int[] iArr2 = new int[2];
                        xp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        xp0Var.addView((View) imageView, g2i.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new o79(xp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    ysf ysfVar = (ysf) xp0Var.e;
                    if (ysfVar != null) {
                        ysfVar.b.P = i6;
                    }
                }
            }
        } else {
            p79 p79Var3 = this.e;
            if (p79Var3 != null) {
                q79[] q79VarArr3 = (q79[]) ((xp0) ((s09) p79Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    q79 q79Var3 = q79VarArr3[i2];
                    d79 d79Var5 = q79Var3.a;
                    d79 d79Var6 = q79Var3.b;
                    d79Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    d79Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < q79VarArr3.length; i9++) {
                    q79 q79Var4 = q79VarArr3[i9];
                    d79 d79Var7 = q79Var4.a;
                    d79 d79Var8 = q79Var4.b;
                    d79Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    d79Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        rq9 rq9Var = this.c;
        if (rq9Var != null) {
            rq9Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        rq9 rq9Var = this.c;
        if (rq9Var != null) {
            rq9Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        rq9 rq9Var = this.c;
        rq9Var.setBounds(0, 0, width, height);
        rq9Var.draw(canvas);
    }

    public void setAllStarsProvider(p79 p79Var) {
        this.e = p79Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
