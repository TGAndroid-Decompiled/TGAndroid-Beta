package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class mk9 extends FrameLayout {
    public final yj9 a;
    public final yj9 b;
    public final l4a c;
    public ol8 d;
    public lk9 e;
    public int f;

    public mk9(Activity activity) {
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
        addView((View) imageView, mgf.c(37.0f, 37));
        addView((View) imageView2, mgf.c(37.0f, 37));
        l4a g0 = l8c.g0(cn.M(37.0f), 0, or2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        lk9 lk9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (lk9Var = this.e) != null) {
                    mk9[] mk9VarArr = (mk9[]) ((ir0) ((jk9) lk9Var).b).d;
                    int length = mk9VarArr.length;
                    while (i2 < length) {
                        mk9 mk9Var = mk9VarArr[i2];
                        yj9 yj9Var = mk9Var.a;
                        yj9 yj9Var2 = mk9Var.b;
                        yj9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        yj9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                lk9 lk9Var2 = this.e;
                if (lk9Var2 != null) {
                    mk9[] mk9VarArr2 = (mk9[]) ((ir0) ((jk9) lk9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        mk9 mk9Var2 = mk9VarArr2[i3];
                        yj9 yj9Var3 = mk9Var2.a;
                        yj9 yj9Var4 = mk9Var2.b;
                        yj9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        yj9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    ol8 ol8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    ir0 ir0Var = (ir0) ol8Var.b;
                    Activity activity = (Activity) ol8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = cn.M(133.0f);
                        imageView.f(2131624194, 133, 133, null);
                        int[] iArr2 = new int[2];
                        ir0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        ir0Var.addView((View) imageView, mgf.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new kk9(ir0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    b7d b7dVar = (b7d) ir0Var.e;
                    if (b7dVar != null) {
                        b7dVar.b.P = i6;
                    }
                }
            }
        } else {
            lk9 lk9Var3 = this.e;
            if (lk9Var3 != null) {
                mk9[] mk9VarArr3 = (mk9[]) ((ir0) ((jk9) lk9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    mk9 mk9Var3 = mk9VarArr3[i2];
                    yj9 yj9Var5 = mk9Var3.a;
                    yj9 yj9Var6 = mk9Var3.b;
                    yj9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    yj9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < mk9VarArr3.length; i9++) {
                    mk9 mk9Var4 = mk9VarArr3[i9];
                    yj9 yj9Var7 = mk9Var4.a;
                    yj9 yj9Var8 = mk9Var4.b;
                    yj9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    yj9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        l4a l4aVar = this.c;
        if (l4aVar != null) {
            l4aVar.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        l4a l4aVar = this.c;
        if (l4aVar != null) {
            l4aVar.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        l4a l4aVar = this.c;
        l4aVar.setBounds(0, 0, width, height);
        l4aVar.draw(canvas);
    }

    public void setAllStarsProvider(lk9 lk9Var) {
        this.e = lk9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
