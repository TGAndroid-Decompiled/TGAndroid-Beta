package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class vh5 extends FrameLayout {
    public final int a;
    public final vsb b;
    public ArrayList c;
    public final FrameLayout d;
    public final qec e;
    public final lec f;
    public phc h;

    public vh5(int i, vsb vsbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = vsbVar;
        qec qecVar = new qec(activity, i, 0, false, new ew4(this, (byte) 11), new uh5(this), new uh5(this), vsbVar);
        this.e = qecVar;
        qecVar.setClipToPadding(false);
        lec lecVar = (lec) qecVar.getAdapter();
        this.f = lecVar;
        lecVar.r = false;
        addView(qecVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = zsb.m6;
        xtb.s(imageView, i2, vsbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231614);
        frameLayout.addView(imageView, rxe.e(56, 56, 49));
        TextView textView = new TextView(activity);
        xtb.X(textView, i2, vsbVar);
        textView.setText(ue6.M0(2131749099, null));
        textView.setGravity(17);
        frameLayout.addView(textView, rxe.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, rxe.e(210, -2, 17));
        qecVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(phc phcVar) {
        this.h = phcVar;
    }

    public void setOnScrollListener(lc9 lc9Var) {
        this.e.j(lc9Var);
    }
}
