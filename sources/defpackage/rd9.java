package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class rd9 extends FrameLayout {
    public final fd9 a;
    public final fd9 b;
    public final tx9 c;
    public if8 d;
    public qd9 e;
    public int f;

    public rd9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ?? imageView = new ImageView(activity);
        this.a = imageView;
        ?? imageView2 = new ImageView(activity);
        this.b = imageView2;
        imageView.f(2131624223, 37, 37, null);
        imageView2.f(2131624213, 37, 37, null);
        imageView2.setAlpha(0.0f);
        addView((View) imageView, n6f.c(37.0f, 37));
        addView((View) imageView2, n6f.c(37.0f, 37));
        tx9 g0 = p0c.g0(bm.M(37.0f), 0, fp2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        qd9 qd9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (qd9Var = this.e) != null) {
                    rd9[] rd9VarArr = (rd9[]) ((qp0) ((e78) qd9Var).b).d;
                    int length = rd9VarArr.length;
                    while (i2 < length) {
                        rd9 rd9Var = rd9VarArr[i2];
                        fd9 fd9Var = rd9Var.a;
                        fd9 fd9Var2 = rd9Var.b;
                        fd9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        fd9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                qd9 qd9Var2 = this.e;
                if (qd9Var2 != null) {
                    rd9[] rd9VarArr2 = (rd9[]) ((qp0) ((e78) qd9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        rd9 rd9Var2 = rd9VarArr2[i3];
                        fd9 fd9Var3 = rd9Var2.a;
                        fd9 fd9Var4 = rd9Var2.b;
                        fd9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        fd9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    if8 if8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    qp0 qp0Var = (qp0) if8Var.b;
                    Activity activity = (Activity) if8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = bm.M(133.0f);
                        imageView.f(2131624178, 133, 133, null);
                        int[] iArr2 = new int[2];
                        qp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        qp0Var.addView((View) imageView, n6f.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new pd9(qp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    qxc qxcVar = (qxc) qp0Var.e;
                    if (qxcVar != null) {
                        qxcVar.b.M = i6;
                    }
                }
            }
        } else {
            qd9 qd9Var3 = this.e;
            if (qd9Var3 != null) {
                rd9[] rd9VarArr3 = (rd9[]) ((qp0) ((e78) qd9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    rd9 rd9Var3 = rd9VarArr3[i2];
                    fd9 fd9Var5 = rd9Var3.a;
                    fd9 fd9Var6 = rd9Var3.b;
                    fd9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    fd9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < rd9VarArr3.length; i9++) {
                    rd9 rd9Var4 = rd9VarArr3[i9];
                    fd9 fd9Var7 = rd9Var4.a;
                    fd9 fd9Var8 = rd9Var4.b;
                    fd9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    fd9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        tx9 tx9Var = this.c;
        if (tx9Var != null) {
            tx9Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        tx9 tx9Var = this.c;
        if (tx9Var != null) {
            tx9Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        tx9 tx9Var = this.c;
        tx9Var.setBounds(0, 0, width, height);
        tx9Var.draw(canvas);
    }

    public void setAllStarsProvider(qd9 qd9Var) {
        this.e = qd9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
