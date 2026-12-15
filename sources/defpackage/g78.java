package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class g78 extends FrameLayout {
    public final gb9 a;

    public g78(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new dc7(this, (byte) 9));
        int M = bm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, bm.M(32.0f), 0, 0);
        setLayoutParams(new qg9(-1, -2));
    }
}
