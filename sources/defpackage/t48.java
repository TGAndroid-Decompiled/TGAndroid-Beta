package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class t48 extends FrameLayout {
    public final d79 a;

    public t48(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new ln6(this, (byte) 12));
        int M = pm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, pm.M(32.0f), 0, 0);
        setLayoutParams(new dc9(-1, -2));
    }
}
