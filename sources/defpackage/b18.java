package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class b18 extends FrameLayout {
    public final t49 a;

    public b18(Context context) {
        super(context);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setOnClickListener(new b97(this, (byte) 7));
        int L = hm.L(120.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(L, L);
        layoutParams.gravity = 1;
        addView((View) imageView, layoutParams);
        setPadding(0, hm.L(32.0f), 0, 0);
        setLayoutParams(new ja9(-1, -2));
    }
}
