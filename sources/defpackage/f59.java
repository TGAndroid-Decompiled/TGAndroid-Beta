package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class f59 extends FrameLayout {
    public final t49 a;
    public final t49 b;
    public final hg0 c;
    public va8 d;
    public e59 e;
    public int f;

    public f59(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        ?? imageView = new ImageView(activity);
        this.a = imageView;
        ?? imageView2 = new ImageView(activity);
        this.b = imageView2;
        imageView.f(2131624219, 37, 37, null);
        imageView2.f(2131624209, 37, 37, null);
        imageView2.setAlpha(0.0f);
        addView((View) imageView, dve.c(37.0f, 37));
        addView((View) imageView2, dve.c(37.0f, 37));
        hg0 h0 = brb.h0(hm.L(37.0f), 0, co2.p(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        e59 e59Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (e59Var = this.e) != null) {
                    f59[] f59VarArr = (f59[]) ((jp0) ((ez7) e59Var).b).d;
                    int length = f59VarArr.length;
                    while (i2 < length) {
                        f59 f59Var = f59VarArr[i2];
                        t49 t49Var = f59Var.a;
                        t49 t49Var2 = f59Var.b;
                        t49Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        t49Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                e59 e59Var2 = this.e;
                if (e59Var2 != null) {
                    f59[] f59VarArr2 = (f59[]) ((jp0) ((ez7) e59Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        f59 f59Var2 = f59VarArr2[i3];
                        t49 t49Var3 = f59Var2.a;
                        t49 t49Var4 = f59Var2.b;
                        t49Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        t49Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    va8 va8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    jp0 jp0Var = (jp0) va8Var.b;
                    Activity activity = (Activity) va8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int L = hm.L(133.0f);
                        imageView.f(2131624174, 133, 133, null);
                        int[] iArr2 = new int[2];
                        jp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        jp0Var.addView((View) imageView, dve.c(133.0f, 133));
                        float f = L / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new d59(jp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    zmc zmcVar = (zmc) jp0Var.e;
                    if (zmcVar != null) {
                        zmcVar.b.M = i6;
                    }
                }
            }
        } else {
            e59 e59Var3 = this.e;
            if (e59Var3 != null) {
                f59[] f59VarArr3 = (f59[]) ((jp0) ((ez7) e59Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    f59 f59Var3 = f59VarArr3[i2];
                    t49 t49Var5 = f59Var3.a;
                    t49 t49Var6 = f59Var3.b;
                    t49Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    t49Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < f59VarArr3.length; i9++) {
                    f59 f59Var4 = f59VarArr3[i9];
                    t49 t49Var7 = f59Var4.a;
                    t49 t49Var8 = f59Var4.b;
                    t49Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    t49Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        hg0 hg0Var = this.c;
        if (hg0Var != null) {
            hg0Var.setState(getDrawableState());
        }
    }

    @Override
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        hg0 hg0Var = this.c;
        if (hg0Var != null) {
            hg0Var.jumpToCurrentState();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        hg0 hg0Var = this.c;
        hg0Var.setBounds(0, 0, width, height);
        hg0Var.draw(canvas);
    }

    public void setAllStarsProvider(e59 e59Var) {
        this.e = e59Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
