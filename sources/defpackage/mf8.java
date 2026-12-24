package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class mf8 extends FrameLayout {
    public final yj9 a;

    public mf8(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new jx6(this, (byte) 11));
        int M = cn.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, cn.M(32.0f), 0, 0);
        setLayoutParams(new hp9(-1, -2));
    }
}
