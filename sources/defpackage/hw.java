package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.HashSet;
import org.telegram.ui.l;
public final class hw extends HorizontalScrollView implements tue, ix {
    public final gm5 a;
    public final FrameLayout b;
    public final ImageView c;
    public int d;

    public hw(Activity activity, gm5 gm5Var) {
        super(activity);
        this.a = gm5Var;
        FrameLayout frameLayout = new FrameLayout(activity);
        this.b = frameLayout;
        addView(frameLayout, g2i.c(-2.0f, -2));
        ImageView imageView = new ImageView(activity);
        this.c = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, g2i.c(-2.0f, -2));
        updateColors();
    }

    @Override
    public int getBoundLeft() {
        if (this.d > getMeasuredWidth()) {
            return 0;
        }
        return (getMeasuredWidth() - this.d) / 2;
    }

    @Override
    public int getBoundRight() {
        if (this.d > getMeasuredWidth()) {
            return getMeasuredWidth();
        }
        return (getMeasuredWidth() + this.d) / 2;
    }

    @Override
    public int getLastLineBoundRight() {
        return getBoundRight();
    }

    public int getMinWidth() {
        return this.d;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = this.d;
        if (i6 > i5) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        FrameLayout frameLayout = this.b;
        frameLayout.layout((i5 - i6) / 2, 0, (i5 + i6) / 2, frameLayout.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setBlock(flc flcVar) {
        g36 a;
        ImageView imageView = this.c;
        imageView.setImageBitmap(null);
        gm5 gm5Var = this.a;
        gm5Var.getClass();
        int M = pm.M(18.0f);
        gm5Var.getClass();
        imageView.setPadding(M, 0, pm.M(18.0f), 0);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(0, 0));
        gm5Var.getClass();
        this.d = pm.M(36.0f);
        if (flcVar != null && (a = g36.a(flcVar.source, pm.M(20.0f), false)) != null) {
            imageView.setImageBitmap(a.a);
            int D = qp8.D(gm5Var, 36.0f, a.b);
            this.d = D;
            imageView.setLayoutParams(new FrameLayout.LayoutParams(D, a.c));
        }
    }

    @Override
    public final void updateColors() {
        ((l) this.a).getClass();
        this.c.setColorFilter(new PorterDuffColorFilter(ave.t0(ave.A6), PorterDuff.Mode.SRC_IN));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
