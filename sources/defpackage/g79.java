package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class g79 extends FrameLayout {
    public final u69 a;
    public final u69 b;
    public final rf0 c;
    public vc8 d;
    public f79 e;
    public int f;

    public g79(Activity activity) {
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
        addView((View) imageView, uxe.c(37.0f, 37));
        addView((View) imageView2, uxe.c(37.0f, 37));
        rf0 h0 = ctb.h0(gl.M(37.0f), 0, yn2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        f79 f79Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (f79Var = this.e) != null) {
                    g79[] g79VarArr = (g79[]) ((uo0) ((d38) f79Var).b).d;
                    int length = g79VarArr.length;
                    while (i2 < length) {
                        g79 g79Var = g79VarArr[i2];
                        u69 u69Var = g79Var.a;
                        u69 u69Var2 = g79Var.b;
                        u69Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        u69Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                f79 f79Var2 = this.e;
                if (f79Var2 != null) {
                    g79[] g79VarArr2 = (g79[]) ((uo0) ((d38) f79Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        g79 g79Var2 = g79VarArr2[i3];
                        u69 u69Var3 = g79Var2.a;
                        u69 u69Var4 = g79Var2.b;
                        u69Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        u69Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    vc8 vc8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    uo0 uo0Var = (uo0) vc8Var.b;
                    Activity activity = (Activity) vc8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = gl.M(133.0f);
                        imageView.f(2131624176, 133, 133, null);
                        int[] iArr2 = new int[2];
                        uo0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        uo0Var.addView((View) imageView, uxe.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new e79(uo0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    bpc bpcVar = (bpc) uo0Var.e;
                    if (bpcVar != null) {
                        bpcVar.b.M = i6;
                    }
                }
            }
        } else {
            f79 f79Var3 = this.e;
            if (f79Var3 != null) {
                g79[] g79VarArr3 = (g79[]) ((uo0) ((d38) f79Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    g79 g79Var3 = g79VarArr3[i2];
                    u69 u69Var5 = g79Var3.a;
                    u69 u69Var6 = g79Var3.b;
                    u69Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    u69Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < g79VarArr3.length; i9++) {
                    g79 g79Var4 = g79VarArr3[i9];
                    u69 u69Var7 = g79Var4.a;
                    u69 u69Var8 = g79Var4.b;
                    u69Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    u69Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        rf0 rf0Var = this.c;
        if (rf0Var != null) {
            rf0Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        rf0 rf0Var = this.c;
        if (rf0Var != null) {
            rf0Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        rf0 rf0Var = this.c;
        rf0Var.setBounds(0, 0, width, height);
        rf0Var.draw(canvas);
    }

    public void setAllStarsProvider(f79 f79Var) {
        this.e = f79Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
