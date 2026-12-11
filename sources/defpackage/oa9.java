package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class oa9 extends FrameLayout {
    public final ca9 a;
    public final ca9 b;
    public final pg0 c;
    public ld8 d;
    public na9 e;
    public int f;

    public oa9(Activity activity) {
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
        addView((View) imageView, b1f.c(37.0f, 37));
        addView((View) imageView2, b1f.c(37.0f, 37));
        pg0 h0 = jwb.h0(am.M(37.0f), 0, vo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        na9 na9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (na9Var = this.e) != null) {
                    oa9[] oa9VarArr = (oa9[]) ((sp0) ((e68) na9Var).b).d;
                    int length = oa9VarArr.length;
                    while (i2 < length) {
                        oa9 oa9Var = oa9VarArr[i2];
                        ca9 ca9Var = oa9Var.a;
                        ca9 ca9Var2 = oa9Var.b;
                        ca9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        ca9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                na9 na9Var2 = this.e;
                if (na9Var2 != null) {
                    oa9[] oa9VarArr2 = (oa9[]) ((sp0) ((e68) na9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        oa9 oa9Var2 = oa9VarArr2[i3];
                        ca9 ca9Var3 = oa9Var2.a;
                        ca9 ca9Var4 = oa9Var2.b;
                        ca9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        ca9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    ld8 ld8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    sp0 sp0Var = (sp0) ld8Var.b;
                    Activity activity = (Activity) ld8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = am.M(133.0f);
                        imageView.f(2131624177, 133, 133, null);
                        int[] iArr2 = new int[2];
                        sp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        sp0Var.addView((View) imageView, b1f.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new ma9(sp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    fsc fscVar = (fsc) sp0Var.e;
                    if (fscVar != null) {
                        fscVar.b.M = i6;
                    }
                }
            }
        } else {
            na9 na9Var3 = this.e;
            if (na9Var3 != null) {
                oa9[] oa9VarArr3 = (oa9[]) ((sp0) ((e68) na9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    oa9 oa9Var3 = oa9VarArr3[i2];
                    ca9 ca9Var5 = oa9Var3.a;
                    ca9 ca9Var6 = oa9Var3.b;
                    ca9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    ca9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < oa9VarArr3.length; i9++) {
                    oa9 oa9Var4 = oa9VarArr3[i9];
                    ca9 ca9Var7 = oa9Var4.a;
                    ca9 ca9Var8 = oa9Var4.b;
                    ca9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    ca9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        pg0 pg0Var = this.c;
        if (pg0Var != null) {
            pg0Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        pg0 pg0Var = this.c;
        if (pg0Var != null) {
            pg0Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        pg0 pg0Var = this.c;
        pg0Var.setBounds(0, 0, width, height);
        pg0Var.draw(canvas);
    }

    public void setAllStarsProvider(na9 na9Var) {
        this.e = na9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
