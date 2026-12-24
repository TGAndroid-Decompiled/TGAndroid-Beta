package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class a98 extends FrameLayout {
    public final fd9 a;

    public a98(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new v17(this, (byte) 10));
        int M = bm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, bm.M(32.0f), 0, 0);
        setLayoutParams(new oi9(-1, -2));
    }
}
