package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class g58 extends FrameLayout {
    public final g99 a;

    public g58(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new os7(this, (byte) 6));
        int M = ul.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, ul.M(32.0f), 0, 0);
        setLayoutParams(new qe9(-1, -2));
    }
}
