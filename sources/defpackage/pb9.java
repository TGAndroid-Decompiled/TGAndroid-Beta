package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class pb9 extends FrameLayout {
    public final db9 a;
    public final db9 b;
    public final tv9 c;
    public me8 d;
    public ob9 e;
    public int f;

    public pb9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ?? imageView = new ImageView(activity);
        this.a = imageView;
        ?? imageView2 = new ImageView(activity);
        this.b = imageView2;
        imageView.f(2131624222, 37, 37, null);
        imageView2.f(2131624212, 37, 37, null);
        imageView2.setAlpha(0.0f);
        addView((View) imageView, x2f.c(37.0f, 37));
        addView((View) imageView2, x2f.c(37.0f, 37));
        tv9 f0 = vxb.f0(bm.M(37.0f), 0, hp2.o(-1, 76));
        this.c = f0;
        f0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        ob9 ob9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (ob9Var = this.e) != null) {
                    pb9[] pb9VarArr = (pb9[]) ((sp0) ((u78) ob9Var).b).d;
                    int length = pb9VarArr.length;
                    while (i2 < length) {
                        pb9 pb9Var = pb9VarArr[i2];
                        db9 db9Var = pb9Var.a;
                        db9 db9Var2 = pb9Var.b;
                        db9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        db9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                ob9 ob9Var2 = this.e;
                if (ob9Var2 != null) {
                    pb9[] pb9VarArr2 = (pb9[]) ((sp0) ((u78) ob9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        pb9 pb9Var2 = pb9VarArr2[i3];
                        db9 db9Var3 = pb9Var2.a;
                        db9 db9Var4 = pb9Var2.b;
                        db9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        db9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    me8 me8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    sp0 sp0Var = (sp0) me8Var.b;
                    Activity activity = (Activity) me8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = bm.M(133.0f);
                        imageView.f(2131624177, 133, 133, null);
                        int[] iArr2 = new int[2];
                        sp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        sp0Var.addView((View) imageView, x2f.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new nb9(sp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    ytc ytcVar = (ytc) sp0Var.e;
                    if (ytcVar != null) {
                        ytcVar.b.M = i6;
                    }
                }
            }
        } else {
            ob9 ob9Var3 = this.e;
            if (ob9Var3 != null) {
                pb9[] pb9VarArr3 = (pb9[]) ((sp0) ((u78) ob9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    pb9 pb9Var3 = pb9VarArr3[i2];
                    db9 db9Var5 = pb9Var3.a;
                    db9 db9Var6 = pb9Var3.b;
                    db9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    db9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < pb9VarArr3.length; i9++) {
                    pb9 pb9Var4 = pb9VarArr3[i9];
                    db9 db9Var7 = pb9Var4.a;
                    db9 db9Var8 = pb9Var4.b;
                    db9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    db9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        tv9 tv9Var = this.c;
        if (tv9Var != null) {
            tv9Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        tv9 tv9Var = this.c;
        if (tv9Var != null) {
            tv9Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        tv9 tv9Var = this.c;
        tv9Var.setBounds(0, 0, width, height);
        tv9Var.draw(canvas);
    }

    public void setAllStarsProvider(ob9 ob9Var) {
        this.e = ob9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
