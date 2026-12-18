package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class ri9 extends FrameLayout {
    public final ei9 a;
    public final ei9 b;
    public final w2a c;
    public kk8 d;
    public qi9 e;
    public int f;

    public ri9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ?? imageView = new ImageView(activity);
        this.a = imageView;
        ?? imageView2 = new ImageView(activity);
        this.b = imageView2;
        imageView.f(2131624235, 37, 37, null);
        imageView2.f(2131624225, 37, 37, null);
        imageView2.setAlpha(0.0f);
        addView((View) imageView, zdf.c(37.0f, 37));
        addView((View) imageView2, zdf.c(37.0f, 37));
        w2a f0 = j6c.f0(cm.M(37.0f), 0, lq2.o(-1, 76));
        this.c = f0;
        f0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        qi9 qi9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (qi9Var = this.e) != null) {
                    ri9[] ri9VarArr = (ri9[]) ((iq0) ((td8) qi9Var).b).d;
                    int length = ri9VarArr.length;
                    while (i2 < length) {
                        ri9 ri9Var = ri9VarArr[i2];
                        ei9 ei9Var = ri9Var.a;
                        ei9 ei9Var2 = ri9Var.b;
                        ei9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        ei9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                qi9 qi9Var2 = this.e;
                if (qi9Var2 != null) {
                    ri9[] ri9VarArr2 = (ri9[]) ((iq0) ((td8) qi9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        ri9 ri9Var2 = ri9VarArr2[i3];
                        ei9 ei9Var3 = ri9Var2.a;
                        ei9 ei9Var4 = ri9Var2.b;
                        ei9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        ei9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    kk8 kk8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    iq0 iq0Var = (iq0) kk8Var.b;
                    Activity activity = (Activity) kk8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = cm.M(133.0f);
                        imageView.f(2131624193, 133, 133, null);
                        int[] iArr2 = new int[2];
                        iq0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        iq0Var.addView((View) imageView, zdf.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new pi9(iq0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    s4d s4dVar = (s4d) iq0Var.e;
                    if (s4dVar != null) {
                        s4dVar.b.P = i6;
                    }
                }
            }
        } else {
            qi9 qi9Var3 = this.e;
            if (qi9Var3 != null) {
                ri9[] ri9VarArr3 = (ri9[]) ((iq0) ((td8) qi9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    ri9 ri9Var3 = ri9VarArr3[i2];
                    ei9 ei9Var5 = ri9Var3.a;
                    ei9 ei9Var6 = ri9Var3.b;
                    ei9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    ei9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < ri9VarArr3.length; i9++) {
                    ri9 ri9Var4 = ri9VarArr3[i9];
                    ei9 ei9Var7 = ri9Var4.a;
                    ei9 ei9Var8 = ri9Var4.b;
                    ei9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    ei9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        w2a w2aVar = this.c;
        if (w2aVar != null) {
            w2aVar.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        w2a w2aVar = this.c;
        if (w2aVar != null) {
            w2aVar.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        w2a w2aVar = this.c;
        w2aVar.setBounds(0, 0, width, height);
        w2aVar.draw(canvas);
    }

    public void setAllStarsProvider(qi9 qi9Var) {
        this.e = qi9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
