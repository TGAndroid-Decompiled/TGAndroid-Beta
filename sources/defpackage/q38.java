package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class q38 extends FrameLayout {
    public final n79 a;

    public q38(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new nv7(this, (byte) 5));
        int M = ol.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, ol.M(32.0f), 0, 0);
        setLayoutParams(new ad9(-1, -2));
    }
}
