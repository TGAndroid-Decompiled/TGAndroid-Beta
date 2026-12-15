package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class fl5 extends FrameLayout {
    public final int a;
    public final yxb b;
    public ArrayList c;
    public final FrameLayout d;
    public final wjc e;
    public final rjc f;
    public xmc h;

    public fl5(int i, yxb yxbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = yxbVar;
        wjc wjcVar = new wjc(activity, i, 0, false, new gy4(this, (byte) 11), new el5(this), new el5(this), yxbVar);
        this.e = wjcVar;
        wjcVar.setClipToPadding(false);
        rjc rjcVar = (rjc) wjcVar.getAdapter();
        this.f = rjcVar;
        rjcVar.r = false;
        addView(wjcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = cyb.g6;
        ezb.s(imageView, i2, yxbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231614);
        frameLayout.addView(imageView, h3f.e(56, 56, 49));
        TextView textView = new TextView(activity);
        ezb.X(textView, i2, yxbVar);
        textView.setText(hi6.M0(2131749074, null));
        textView.setGravity(17);
        frameLayout.addView(textView, h3f.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, h3f.e(210, -2, 17));
        wjcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(xmc xmcVar) {
        this.h = xmcVar;
    }

    public void setOnScrollListener(ug9 ug9Var) {
        this.e.k(ug9Var);
    }
}
