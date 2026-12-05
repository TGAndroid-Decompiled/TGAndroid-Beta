package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class j99 extends FrameLayout {
    public final x89 a;
    public final x89 b;
    public final fg0 c;
    public ue8 d;
    public i99 e;
    public int f;

    public j99(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ?? imageView = new ImageView(activity);
        this.a = imageView;
        ?? imageView2 = new ImageView(activity);
        this.b = imageView2;
        imageView.f(2131624221, 37, 37, null);
        imageView2.f(2131624211, 37, 37, null);
        imageView2.setAlpha(0.0f);
        addView((View) imageView, j0f.c(37.0f, 37));
        addView((View) imageView2, j0f.c(37.0f, 37));
        fg0 h0 = lvb.h0(pl.M(37.0f), 0, mo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        i99 i99Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (i99Var = this.e) != null) {
                    j99[] j99VarArr = (j99[]) ((hp0) ((r58) i99Var).b).d;
                    int length = j99VarArr.length;
                    while (i2 < length) {
                        j99 j99Var = j99VarArr[i2];
                        x89 x89Var = j99Var.a;
                        x89 x89Var2 = j99Var.b;
                        x89Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        x89Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                i99 i99Var2 = this.e;
                if (i99Var2 != null) {
                    j99[] j99VarArr2 = (j99[]) ((hp0) ((r58) i99Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        j99 j99Var2 = j99VarArr2[i3];
                        x89 x89Var3 = j99Var2.a;
                        x89 x89Var4 = j99Var2.b;
                        x89Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        x89Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    ue8 ue8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    hp0 hp0Var = (hp0) ue8Var.b;
                    Activity activity = (Activity) ue8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = pl.M(133.0f);
                        imageView.f(2131624176, 133, 133, null);
                        int[] iArr2 = new int[2];
                        hp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        hp0Var.addView((View) imageView, j0f.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new h99(hp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    orc orcVar = (orc) hp0Var.e;
                    if (orcVar != null) {
                        orcVar.b.M = i6;
                    }
                }
            }
        } else {
            i99 i99Var3 = this.e;
            if (i99Var3 != null) {
                j99[] j99VarArr3 = (j99[]) ((hp0) ((r58) i99Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    j99 j99Var3 = j99VarArr3[i2];
                    x89 x89Var5 = j99Var3.a;
                    x89 x89Var6 = j99Var3.b;
                    x89Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    x89Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < j99VarArr3.length; i9++) {
                    j99 j99Var4 = j99VarArr3[i9];
                    x89 x89Var7 = j99Var4.a;
                    x89 x89Var8 = j99Var4.b;
                    x89Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    x89Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        fg0 fg0Var = this.c;
        if (fg0Var != null) {
            fg0Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        fg0 fg0Var = this.c;
        if (fg0Var != null) {
            fg0Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        fg0 fg0Var = this.c;
        fg0Var.setBounds(0, 0, width, height);
        fg0Var.draw(canvas);
    }

    public void setAllStarsProvider(i99 i99Var) {
        this.e = i99Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
