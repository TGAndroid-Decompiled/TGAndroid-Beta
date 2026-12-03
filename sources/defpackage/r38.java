package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class r38 extends FrameLayout {
    public final o79 a;

    public r38(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new ov7(this, (byte) 5));
        int M = pl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, pl.M(32.0f), 0, 0);
        setLayoutParams(new bd9(-1, -2));
    }
}
