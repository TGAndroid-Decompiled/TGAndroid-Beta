package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class ml5 extends FrameLayout {
    public final int a;
    public final ule b;
    public ArrayList c;
    public final FrameLayout d;
    public final l8f e;
    public final f8f f;
    public ubf h;

    public ml5(int i, ule uleVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = uleVar;
        l8f l8fVar = new l8f(activity, i, 0, false, new jz4(this, (byte) 11), new ll5(this), new ll5(this), uleVar);
        this.e = l8fVar;
        l8fVar.setClipToPadding(false);
        f8f f8fVar = (f8f) l8fVar.getAdapter();
        this.f = f8fVar;
        f8fVar.r = false;
        addView(l8fVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = yle.g6;
        ane.s(imageView, i2, uleVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231617);
        frameLayout.addView(imageView, euh.e(56, 56, 49));
        TextView textView = new TextView(activity);
        ane.X(textView, i2, uleVar);
        textView.setText(fj6.M0(2131748995, null));
        textView.setGravity(17);
        frameLayout.addView(textView, euh.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, euh.e(210, -2, 17));
        l8fVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(ubf ubfVar) {
        this.h = ubfVar;
    }

    public void setOnScrollListener(sh9 sh9Var) {
        this.e.l(sh9Var);
    }
}
