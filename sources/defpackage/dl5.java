package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class dl5 extends FrameLayout {
    public final int a;
    public final rxb b;
    public ArrayList c;
    public final FrameLayout d;
    public final pjc e;
    public final kjc f;
    public qmc h;

    public dl5(int i, rxb rxbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = rxbVar;
        pjc pjcVar = new pjc(activity, i, 0, false, new ey4(this, (byte) 11), new cl5(this), new cl5(this), rxbVar);
        this.e = pjcVar;
        pjcVar.setClipToPadding(false);
        kjc kjcVar = (kjc) pjcVar.getAdapter();
        this.f = kjcVar;
        kjcVar.r = false;
        addView(pjcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = vxb.g6;
        xyb.s(imageView, i2, rxbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231614);
        frameLayout.addView(imageView, x2f.e(56, 56, 49));
        TextView textView = new TextView(activity);
        xyb.X(textView, i2, rxbVar);
        textView.setText(fi6.M0(2131749074, null));
        textView.setGravity(17);
        frameLayout.addView(textView, x2f.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, x2f.e(210, -2, 17));
        pjcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(qmc qmcVar) {
        this.h = qmcVar;
    }

    public void setOnScrollListener(rg9 rg9Var) {
        this.e.k(rg9Var);
    }
}
