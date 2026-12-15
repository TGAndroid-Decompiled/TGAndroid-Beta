package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class sb9 extends FrameLayout {
    public final gb9 a;
    public final gb9 b;
    public final wv9 c;
    public pe8 d;
    public rb9 e;
    public int f;

    public sb9(Activity activity) {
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
        addView((View) imageView, h3f.c(37.0f, 37));
        addView((View) imageView2, h3f.c(37.0f, 37));
        wv9 f0 = cyb.f0(bm.M(37.0f), 0, hp2.o(-1, 76));
        this.c = f0;
        f0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        rb9 rb9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (rb9Var = this.e) != null) {
                    sb9[] sb9VarArr = (sb9[]) ((sp0) ((x78) rb9Var).b).d;
                    int length = sb9VarArr.length;
                    while (i2 < length) {
                        sb9 sb9Var = sb9VarArr[i2];
                        gb9 gb9Var = sb9Var.a;
                        gb9 gb9Var2 = sb9Var.b;
                        gb9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        gb9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                rb9 rb9Var2 = this.e;
                if (rb9Var2 != null) {
                    sb9[] sb9VarArr2 = (sb9[]) ((sp0) ((x78) rb9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        sb9 sb9Var2 = sb9VarArr2[i3];
                        gb9 gb9Var3 = sb9Var2.a;
                        gb9 gb9Var4 = sb9Var2.b;
                        gb9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        gb9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    pe8 pe8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    sp0 sp0Var = (sp0) pe8Var.b;
                    Activity activity = (Activity) pe8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = bm.M(133.0f);
                        imageView.f(2131624177, 133, 133, null);
                        int[] iArr2 = new int[2];
                        sp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        sp0Var.addView((View) imageView, h3f.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new qb9(sp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    guc gucVar = (guc) sp0Var.e;
                    if (gucVar != null) {
                        gucVar.b.M = i6;
                    }
                }
            }
        } else {
            rb9 rb9Var3 = this.e;
            if (rb9Var3 != null) {
                sb9[] sb9VarArr3 = (sb9[]) ((sp0) ((x78) rb9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    sb9 sb9Var3 = sb9VarArr3[i2];
                    gb9 gb9Var5 = sb9Var3.a;
                    gb9 gb9Var6 = sb9Var3.b;
                    gb9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    gb9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < sb9VarArr3.length; i9++) {
                    sb9 sb9Var4 = sb9VarArr3[i9];
                    gb9 gb9Var7 = sb9Var4.a;
                    gb9 gb9Var8 = sb9Var4.b;
                    gb9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    gb9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        wv9 wv9Var = this.c;
        if (wv9Var != null) {
            wv9Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        wv9 wv9Var = this.c;
        if (wv9Var != null) {
            wv9Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        wv9 wv9Var = this.c;
        wv9Var.setBounds(0, 0, width, height);
        wv9Var.draw(canvas);
    }

    public void setAllStarsProvider(rb9 rb9Var) {
        this.e = rb9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
