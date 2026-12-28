package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class fb9 extends FrameLayout {
    public final sa9 a;
    public final sa9 b;
    public final wu9 c;
    public ed8 d;
    public eb9 e;
    public int f;

    public fb9(Activity activity) {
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
        addView((View) imageView, nqh.c(37.0f, 37));
        addView((View) imageView2, nqh.c(37.0f, 37));
        wu9 g0 = aje.g0(nm.M(37.0f), 0, ro2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        eb9 eb9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (eb9Var = this.e) != null) {
                    fb9[] fb9VarArr = (fb9[]) ((fq0) ((e58) eb9Var).b).d;
                    int length = fb9VarArr.length;
                    while (i2 < length) {
                        fb9 fb9Var = fb9VarArr[i2];
                        sa9 sa9Var = fb9Var.a;
                        sa9 sa9Var2 = fb9Var.b;
                        sa9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        sa9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                eb9 eb9Var2 = this.e;
                if (eb9Var2 != null) {
                    fb9[] fb9VarArr2 = (fb9[]) ((fq0) ((e58) eb9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        fb9 fb9Var2 = fb9VarArr2[i3];
                        sa9 sa9Var3 = fb9Var2.a;
                        sa9 sa9Var4 = fb9Var2.b;
                        sa9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        sa9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    ed8 ed8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    fq0 fq0Var = (fq0) ed8Var.c;
                    Activity activity = (Activity) ed8Var.b;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = nm.M(133.0f);
                        imageView.f(2131624194, 133, 133, null);
                        int[] iArr2 = new int[2];
                        fq0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        fq0Var.addView((View) imageView, nqh.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new db9(fq0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    wgf wgfVar = (wgf) fq0Var.e;
                    if (wgfVar != null) {
                        wgfVar.b.P = i6;
                    }
                }
            }
        } else {
            eb9 eb9Var3 = this.e;
            if (eb9Var3 != null) {
                fb9[] fb9VarArr3 = (fb9[]) ((fq0) ((e58) eb9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    fb9 fb9Var3 = fb9VarArr3[i2];
                    sa9 sa9Var5 = fb9Var3.a;
                    sa9 sa9Var6 = fb9Var3.b;
                    sa9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    sa9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < fb9VarArr3.length; i9++) {
                    fb9 fb9Var4 = fb9VarArr3[i9];
                    sa9 sa9Var7 = fb9Var4.a;
                    sa9 sa9Var8 = fb9Var4.b;
                    sa9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    sa9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        wu9 wu9Var = this.c;
        if (wu9Var != null) {
            wu9Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        wu9 wu9Var = this.c;
        if (wu9Var != null) {
            wu9Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        wu9 wu9Var = this.c;
        wu9Var.setBounds(0, 0, width, height);
        wu9Var.draw(canvas);
    }

    public void setAllStarsProvider(eb9 eb9Var) {
        this.e = eb9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
