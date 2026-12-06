package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class s99 extends FrameLayout {
    public final g99 a;
    public final g99 b;
    public final kg0 c;
    public bf8 d;
    public r99 e;
    public int f;

    public s99(Activity activity) {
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
        addView((View) imageView, n0f.c(37.0f, 37));
        addView((View) imageView2, n0f.c(37.0f, 37));
        kg0 h0 = svb.h0(ul.M(37.0f), 0, qo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        r99 r99Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (r99Var = this.e) != null) {
                    s99[] s99VarArr = (s99[]) ((mp0) ((z58) r99Var).b).d;
                    int length = s99VarArr.length;
                    while (i2 < length) {
                        s99 s99Var = s99VarArr[i2];
                        g99 g99Var = s99Var.a;
                        g99 g99Var2 = s99Var.b;
                        g99Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        g99Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                r99 r99Var2 = this.e;
                if (r99Var2 != null) {
                    s99[] s99VarArr2 = (s99[]) ((mp0) ((z58) r99Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        s99 s99Var2 = s99VarArr2[i3];
                        g99 g99Var3 = s99Var2.a;
                        g99 g99Var4 = s99Var2.b;
                        g99Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        g99Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    bf8 bf8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    mp0 mp0Var = (mp0) bf8Var.b;
                    Activity activity = (Activity) bf8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = ul.M(133.0f);
                        imageView.f(2131624177, 133, 133, null);
                        int[] iArr2 = new int[2];
                        mp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        mp0Var.addView((View) imageView, n0f.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new q99(mp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    wrc wrcVar = (wrc) mp0Var.e;
                    if (wrcVar != null) {
                        wrcVar.b.M = i6;
                    }
                }
            }
        } else {
            r99 r99Var3 = this.e;
            if (r99Var3 != null) {
                s99[] s99VarArr3 = (s99[]) ((mp0) ((z58) r99Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    s99 s99Var3 = s99VarArr3[i2];
                    g99 g99Var5 = s99Var3.a;
                    g99 g99Var6 = s99Var3.b;
                    g99Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    g99Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < s99VarArr3.length; i9++) {
                    s99 s99Var4 = s99VarArr3[i9];
                    g99 g99Var7 = s99Var4.a;
                    g99 g99Var8 = s99Var4.b;
                    g99Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    g99Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        kg0 kg0Var = this.c;
        if (kg0Var != null) {
            kg0Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        kg0 kg0Var = this.c;
        if (kg0Var != null) {
            kg0Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        kg0 kg0Var = this.c;
        kg0Var.setBounds(0, 0, width, height);
        kg0Var.draw(canvas);
    }

    public void setAllStarsProvider(r99 r99Var) {
        this.e = r99Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
