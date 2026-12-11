package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class c68 extends FrameLayout {
    public final ca9 a;

    public c68(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new fb7(this, (byte) 9));
        int M = am.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, am.M(32.0f), 0, 0);
        setLayoutParams(new lf9(-1, -2));
    }
}
