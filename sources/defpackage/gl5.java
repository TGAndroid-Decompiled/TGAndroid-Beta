package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class gl5 extends FrameLayout {
    public final int a;
    public final ayb b;
    public ArrayList c;
    public final FrameLayout d;
    public final yjc e;
    public final tjc f;
    public zmc h;

    public gl5(int i, ayb aybVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = aybVar;
        yjc yjcVar = new yjc(activity, i, 0, false, new hy4(this, (byte) 11), new fl5(this), new fl5(this), aybVar);
        this.e = yjcVar;
        yjcVar.setClipToPadding(false);
        tjc tjcVar = (tjc) yjcVar.getAdapter();
        this.f = tjcVar;
        tjcVar.r = false;
        addView(yjcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = eyb.g6;
        gzb.s(imageView, i2, aybVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231614);
        frameLayout.addView(imageView, j3f.e(56, 56, 49));
        TextView textView = new TextView(activity);
        gzb.X(textView, i2, aybVar);
        textView.setText(ii6.M0(2131749074, null));
        textView.setGravity(17);
        frameLayout.addView(textView, j3f.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, j3f.e(210, -2, 17));
        yjcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(zmc zmcVar) {
        this.h = zmcVar;
    }

    public void setOnScrollListener(vg9 vg9Var) {
        this.e.k(vg9Var);
    }
}
