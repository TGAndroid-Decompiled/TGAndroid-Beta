package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class me8 extends FrameLayout {
    public final yi9 a;

    public me8(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new tw6(this, (byte) 12));
        int M = cn.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, cn.M(32.0f), 0, 0);
        setLayoutParams(new ho9(-1, -2));
    }
}
