package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class e69 extends FrameLayout {
    public final s59 a;
    public final s59 b;
    public final hf0 c;
    public rb8 d;
    public d69 e;
    public int f;

    public e69(Activity activity) {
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
        addView((View) imageView, rwe.c(37.0f, 37));
        addView((View) imageView2, rwe.c(37.0f, 37));
        hf0 h0 = xrb.h0(hl.M(37.0f), 0, fn2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        d69 d69Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (d69Var = this.e) != null) {
                    e69[] e69VarArr = (e69[]) ((jo0) ((o28) d69Var).b).d;
                    int length = e69VarArr.length;
                    while (i2 < length) {
                        e69 e69Var = e69VarArr[i2];
                        s59 s59Var = e69Var.a;
                        s59 s59Var2 = e69Var.b;
                        s59Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        s59Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                d69 d69Var2 = this.e;
                if (d69Var2 != null) {
                    e69[] e69VarArr2 = (e69[]) ((jo0) ((o28) d69Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        e69 e69Var2 = e69VarArr2[i3];
                        s59 s59Var3 = e69Var2.a;
                        s59 s59Var4 = e69Var2.b;
                        s59Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        s59Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    rb8 rb8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    jo0 jo0Var = (jo0) rb8Var.b;
                    Activity activity = (Activity) rb8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = hl.M(133.0f);
                        imageView.f(2131624176, 133, 133, null);
                        int[] iArr2 = new int[2];
                        jo0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        jo0Var.addView((View) imageView, rwe.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new c69(jo0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    xnc xncVar = (xnc) jo0Var.e;
                    if (xncVar != null) {
                        xncVar.b.M = i6;
                    }
                }
            }
        } else {
            d69 d69Var3 = this.e;
            if (d69Var3 != null) {
                e69[] e69VarArr3 = (e69[]) ((jo0) ((o28) d69Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    e69 e69Var3 = e69VarArr3[i2];
                    s59 s59Var5 = e69Var3.a;
                    s59 s59Var6 = e69Var3.b;
                    s59Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    s59Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < e69VarArr3.length; i9++) {
                    e69 e69Var4 = e69VarArr3[i9];
                    s59 s59Var7 = e69Var4.a;
                    s59 s59Var8 = e69Var4.b;
                    s59Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    s59Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        hf0 hf0Var = this.c;
        if (hf0Var != null) {
            hf0Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        hf0 hf0Var = this.c;
        if (hf0Var != null) {
            hf0Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        hf0 hf0Var = this.c;
        hf0Var.setBounds(0, 0, width, height);
        hf0Var.draw(canvas);
    }

    public void setAllStarsProvider(d69 d69Var) {
        this.e = d69Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
