package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class ik5 extends FrameLayout {
    public final int a;
    public final ewb b;
    public ArrayList c;
    public final FrameLayout d;
    public final whc e;
    public final rhc f;
    public xkc h;

    public ik5(int i, ewb ewbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = ewbVar;
        whc whcVar = new whc(activity, i, 0, false, new qx4(this, (byte) 11), new hk5(this), new hk5(this), ewbVar);
        this.e = whcVar;
        whcVar.setClipToPadding(false);
        rhc rhcVar = (rhc) whcVar.getAdapter();
        this.f = rhcVar;
        rhcVar.r = false;
        addView(whcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = jwb.m6;
        hxb.s(imageView, i2, ewbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231614);
        frameLayout.addView(imageView, b1f.e(56, 56, 49));
        TextView textView = new TextView(activity);
        hxb.X(textView, i2, ewbVar);
        textView.setText(jh6.M0(2131749083, null));
        textView.setGravity(17);
        frameLayout.addView(textView, b1f.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, b1f.e(210, -2, 17));
        whcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(xkc xkcVar) {
        this.h = xkcVar;
    }

    public void setOnScrollListener(pf9 pf9Var) {
        this.e.j(pf9Var);
    }
}
