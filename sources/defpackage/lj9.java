package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class lj9 extends FrameLayout {
    public final yi9 a;
    public final yi9 b;
    public final k3a c;
    public nk8 d;
    public kj9 e;
    public int f;

    public lj9(Activity activity) {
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
        addView((View) imageView, eff.c(37.0f, 37));
        addView((View) imageView2, eff.c(37.0f, 37));
        k3a g0 = d7c.g0(cn.M(37.0f), 0, mr2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        kj9 kj9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (kj9Var = this.e) != null) {
                    lj9[] lj9VarArr = (lj9[]) ((hr0) ((dc8) kj9Var).b).d;
                    int length = lj9VarArr.length;
                    while (i2 < length) {
                        lj9 lj9Var = lj9VarArr[i2];
                        yi9 yi9Var = lj9Var.a;
                        yi9 yi9Var2 = lj9Var.b;
                        yi9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        yi9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                kj9 kj9Var2 = this.e;
                if (kj9Var2 != null) {
                    lj9[] lj9VarArr2 = (lj9[]) ((hr0) ((dc8) kj9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        lj9 lj9Var2 = lj9VarArr2[i3];
                        yi9 yi9Var3 = lj9Var2.a;
                        yi9 yi9Var4 = lj9Var2.b;
                        yi9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        yi9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    nk8 nk8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    hr0 hr0Var = (hr0) nk8Var.b;
                    Activity activity = (Activity) nk8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = cn.M(133.0f);
                        imageView.f(2131624194, 133, 133, null);
                        int[] iArr2 = new int[2];
                        hr0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        hr0Var.addView((View) imageView, eff.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new jj9(hr0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    q5d q5dVar = (q5d) hr0Var.e;
                    if (q5dVar != null) {
                        q5dVar.b.P = i6;
                    }
                }
            }
        } else {
            kj9 kj9Var3 = this.e;
            if (kj9Var3 != null) {
                lj9[] lj9VarArr3 = (lj9[]) ((hr0) ((dc8) kj9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    lj9 lj9Var3 = lj9VarArr3[i2];
                    yi9 yi9Var5 = lj9Var3.a;
                    yi9 yi9Var6 = lj9Var3.b;
                    yi9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    yi9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < lj9VarArr3.length; i9++) {
                    lj9 lj9Var4 = lj9VarArr3[i9];
                    yi9 yi9Var7 = lj9Var4.a;
                    yi9 yi9Var8 = lj9Var4.b;
                    yi9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    yi9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        k3a k3aVar = this.c;
        if (k3aVar != null) {
            k3aVar.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        k3a k3aVar = this.c;
        if (k3aVar != null) {
            k3aVar.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        k3a k3aVar = this.c;
        k3aVar.setBounds(0, 0, width, height);
        k3aVar.draw(canvas);
    }

    public void setAllStarsProvider(kj9 kj9Var) {
        this.e = kj9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
