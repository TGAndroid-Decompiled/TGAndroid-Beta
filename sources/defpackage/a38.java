package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class a38 extends FrameLayout {
    public final u69 a;

    public a38(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new xu7(this, (byte) 5));
        int M = gl.M(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(M, M);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, gl.M(32.0f), 0, 0);
        setLayoutParams(new kc9(-1, -2));
    }
}
