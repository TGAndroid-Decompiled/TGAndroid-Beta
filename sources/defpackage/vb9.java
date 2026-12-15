package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class vb9 extends FrameLayout {
    public final jb9 a;
    public final jb9 b;
    public final zv9 c;
    public se8 d;
    public ub9 e;
    public int f;

    public vb9(Activity activity) {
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
        addView((View) imageView, l3f.c(37.0f, 37));
        addView((View) imageView2, l3f.c(37.0f, 37));
        zv9 f0 = gyb.f0(bm.M(37.0f), 0, hp2.o(-1, 76));
        this.c = f0;
        f0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        ub9 ub9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (ub9Var = this.e) != null) {
                    vb9[] vb9VarArr = (vb9[]) ((sp0) ((a88) ub9Var).b).d;
                    int length = vb9VarArr.length;
                    while (i2 < length) {
                        vb9 vb9Var = vb9VarArr[i2];
                        jb9 jb9Var = vb9Var.a;
                        jb9 jb9Var2 = vb9Var.b;
                        jb9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        jb9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                ub9 ub9Var2 = this.e;
                if (ub9Var2 != null) {
                    vb9[] vb9VarArr2 = (vb9[]) ((sp0) ((a88) ub9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        vb9 vb9Var2 = vb9VarArr2[i3];
                        jb9 jb9Var3 = vb9Var2.a;
                        jb9 jb9Var4 = vb9Var2.b;
                        jb9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        jb9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    se8 se8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    sp0 sp0Var = (sp0) se8Var.b;
                    Activity activity = (Activity) se8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = bm.M(133.0f);
                        imageView.f(2131624177, 133, 133, null);
                        int[] iArr2 = new int[2];
                        sp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        sp0Var.addView((View) imageView, l3f.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new tb9(sp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    kuc kucVar = (kuc) sp0Var.e;
                    if (kucVar != null) {
                        kucVar.b.M = i6;
                    }
                }
            }
        } else {
            ub9 ub9Var3 = this.e;
            if (ub9Var3 != null) {
                vb9[] vb9VarArr3 = (vb9[]) ((sp0) ((a88) ub9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    vb9 vb9Var3 = vb9VarArr3[i2];
                    jb9 jb9Var5 = vb9Var3.a;
                    jb9 jb9Var6 = vb9Var3.b;
                    jb9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    jb9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < vb9VarArr3.length; i9++) {
                    vb9 vb9Var4 = vb9VarArr3[i9];
                    jb9 jb9Var7 = vb9Var4.a;
                    jb9 jb9Var8 = vb9Var4.b;
                    jb9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    jb9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        zv9 zv9Var = this.c;
        if (zv9Var != null) {
            zv9Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        zv9 zv9Var = this.c;
        if (zv9Var != null) {
            zv9Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        zv9 zv9Var = this.c;
        zv9Var.setBounds(0, 0, width, height);
        zv9Var.draw(canvas);
    }

    public void setAllStarsProvider(ub9 ub9Var) {
        this.e = ub9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
