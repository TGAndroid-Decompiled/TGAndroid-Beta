package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class gk9 extends FrameLayout {
    public final tj9 a;
    public final tj9 b;
    public final e4a c;
    public il8 d;
    public fk9 e;
    public int f;

    public gk9(Activity activity) {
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
        addView((View) imageView, tzg.c(37.0f, 37));
        addView((View) imageView2, tzg.c(37.0f, 37));
        e4a g0 = ord.g0(an.M(37.0f), 0, gr2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        fk9 fk9Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (fk9Var = this.e) != null) {
                    gk9[] gk9VarArr = (gk9[]) ((dr0) ((ui9) fk9Var).b).d;
                    int length = gk9VarArr.length;
                    while (i2 < length) {
                        gk9 gk9Var = gk9VarArr[i2];
                        tj9 tj9Var = gk9Var.a;
                        tj9 tj9Var2 = gk9Var.b;
                        tj9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        tj9Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                fk9 fk9Var2 = this.e;
                if (fk9Var2 != null) {
                    gk9[] gk9VarArr2 = (gk9[]) ((dr0) ((ui9) fk9Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        gk9 gk9Var2 = gk9VarArr2[i3];
                        tj9 tj9Var3 = gk9Var2.a;
                        tj9 tj9Var4 = gk9Var2.b;
                        tj9Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        tj9Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    il8 il8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    dr0 dr0Var = (dr0) il8Var.c;
                    Activity activity = (Activity) il8Var.b;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = an.M(133.0f);
                        imageView.f(2131624194, 133, 133, null);
                        int[] iArr2 = new int[2];
                        dr0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        dr0Var.addView((View) imageView, tzg.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new ek9(dr0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    iqe iqeVar = (iqe) dr0Var.e;
                    if (iqeVar != null) {
                        iqeVar.b.P = i6;
                    }
                }
            }
        } else {
            fk9 fk9Var3 = this.e;
            if (fk9Var3 != null) {
                gk9[] gk9VarArr3 = (gk9[]) ((dr0) ((ui9) fk9Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    gk9 gk9Var3 = gk9VarArr3[i2];
                    tj9 tj9Var5 = gk9Var3.a;
                    tj9 tj9Var6 = gk9Var3.b;
                    tj9Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    tj9Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < gk9VarArr3.length; i9++) {
                    gk9 gk9Var4 = gk9VarArr3[i9];
                    tj9 tj9Var7 = gk9Var4.a;
                    tj9 tj9Var8 = gk9Var4.b;
                    tj9Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    tj9Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        e4a e4aVar = this.c;
        if (e4aVar != null) {
            e4aVar.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        e4a e4aVar = this.c;
        if (e4aVar != null) {
            e4aVar.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        e4a e4aVar = this.c;
        e4aVar.setBounds(0, 0, width, height);
        e4aVar.draw(canvas);
    }

    public void setAllStarsProvider(fk9 fk9Var) {
        this.e = fk9Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
