package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class e98 extends FrameLayout {
    public final lc9 a;

    public e98(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new cr6(this, (byte) 12));
        int M = nm.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, nm.M(32.0f), 0, 0);
        setLayoutParams(new oh9(-1, -2));
    }
}
