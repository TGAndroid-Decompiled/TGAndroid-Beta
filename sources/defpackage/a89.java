package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class a89 extends FrameLayout {
    public final o79 a;
    public final o79 b;
    public final fg0 c;
    public md8 d;
    public z79 e;
    public int f;

    public a89(Activity activity) {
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
        addView((View) imageView, sye.c(37.0f, 37));
        addView((View) imageView2, sye.c(37.0f, 37));
        fg0 h0 = wtb.h0(pl.M(37.0f), 0, mo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        z79 z79Var;
        int action = motionEvent.getAction();
        int i2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action == 3 && (z79Var = this.e) != null) {
                    a89[] a89VarArr = (a89[]) ((hp0) ((i48) z79Var).b).d;
                    int length = a89VarArr.length;
                    while (i2 < length) {
                        a89 a89Var = a89VarArr[i2];
                        o79 o79Var = a89Var.a;
                        o79 o79Var2 = a89Var.b;
                        o79Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        o79Var2.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        i2++;
                    }
                }
            } else {
                z79 z79Var2 = this.e;
                if (z79Var2 != null) {
                    a89[] a89VarArr2 = (a89[]) ((hp0) ((i48) z79Var2).b).d;
                    for (int i3 = 0; i3 <= this.f; i3++) {
                        a89 a89Var2 = a89VarArr2[i3];
                        o79 o79Var3 = a89Var2.a;
                        o79 o79Var4 = a89Var2.b;
                        o79Var3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                        o79Var4.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    }
                }
                if (this.d != null) {
                    int[] iArr = new int[2];
                    getLocationOnScreen(iArr);
                    int i4 = iArr[0];
                    int i5 = iArr[1];
                    md8 md8Var = this.d;
                    float width = (getWidth() / 2.0f) + i4;
                    float height = (getHeight() / 2.0f) + i5;
                    int i6 = this.f + 1;
                    hp0 hp0Var = (hp0) md8Var.b;
                    Activity activity = (Activity) md8Var.c;
                    if (i6 >= 4) {
                        ?? imageView = new ImageView(activity);
                        int M = pl.M(133.0f);
                        imageView.f(2131624176, 133, 133, null);
                        int[] iArr2 = new int[2];
                        hp0Var.getLocationOnScreen(iArr2);
                        int i7 = iArr2[0];
                        int i8 = iArr2[1];
                        hp0Var.addView((View) imageView, sye.c(133.0f, 133));
                        float f = M / 2.0f;
                        imageView.setTranslationX((width - i7) - f);
                        imageView.setTranslationY((height - i8) - f);
                        imageView.setOnAnimationEndListener(new y79(hp0Var, imageView, (byte) 0));
                        imageView.d();
                    }
                    zpc zpcVar = (zpc) hp0Var.e;
                    if (zpcVar != null) {
                        zpcVar.b.M = i6;
                    }
                }
            }
        } else {
            z79 z79Var3 = this.e;
            if (z79Var3 != null) {
                a89[] a89VarArr3 = (a89[]) ((hp0) ((i48) z79Var3).b).d;
                while (true) {
                    i = this.f;
                    if (i2 > i) {
                        break;
                    }
                    a89 a89Var3 = a89VarArr3[i2];
                    o79 o79Var5 = a89Var3.a;
                    o79 o79Var6 = a89Var3.b;
                    o79Var5.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    o79Var6.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    i2++;
                }
                for (int i9 = i + 1; i9 < a89VarArr3.length; i9++) {
                    a89 a89Var4 = a89VarArr3[i9];
                    o79 o79Var7 = a89Var4.a;
                    o79 o79Var8 = a89Var4.b;
                    o79Var7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    o79Var8.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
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

    public void setAllStarsProvider(z79 z79Var) {
        this.e = z79Var;
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (this.c != drawable && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
