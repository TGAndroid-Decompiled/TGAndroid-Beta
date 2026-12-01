package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class vh5 extends FrameLayout {
    public final int a;
    public final atb b;
    public ArrayList c;
    public final FrameLayout d;
    public final vec e;
    public final qec f;
    public vhc h;

    public vh5(int i, atb atbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = atbVar;
        vec vecVar = new vec(activity, i, 0, false, new ew4(this, (byte) 11), new uh5(this), new uh5(this), atbVar);
        this.e = vecVar;
        vecVar.setClipToPadding(false);
        qec qecVar = (qec) vecVar.getAdapter();
        this.f = qecVar;
        qecVar.r = false;
        addView(vecVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = etb.m6;
        cub.s(imageView, i2, atbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231614);
        frameLayout.addView(imageView, vxe.e(56, 56, 49));
        TextView textView = new TextView(activity);
        cub.X(textView, i2, atbVar);
        textView.setText(ue6.M0(2131749099, null));
        textView.setGravity(17);
        frameLayout.addView(textView, vxe.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, vxe.e(210, -2, 17));
        vecVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(vhc vhcVar) {
        this.h = vhcVar;
    }

    public void setOnScrollListener(pc9 pc9Var) {
        this.e.j(pc9Var);
    }
}
