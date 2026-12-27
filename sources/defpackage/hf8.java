package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class hf8 extends FrameLayout {
    public final tj9 a;

    public hf8(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new pw6(this, (byte) 12));
        int M = an.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, an.M(32.0f), 0, 0);
        setLayoutParams(new bp9(-1, -2));
    }
}
