package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class tl5 extends FrameLayout {
    public final int a;
    public final k0c b;
    public ArrayList c;
    public final FrameLayout d;
    public final pmc e;
    public final jmc f;
    public cqc h;

    public tl5(int i, k0c k0cVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = k0cVar;
        pmc pmcVar = new pmc(activity, i, 0, false, new ny4(this, (byte) 11), new sl5(this), new sl5(this), k0cVar);
        this.e = pmcVar;
        pmcVar.setClipToPadding(false);
        jmc jmcVar = (jmc) pmcVar.getAdapter();
        this.f = jmcVar;
        jmcVar.r = false;
        addView(pmcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = p0c.g6;
        r1c.s(imageView, i2, k0cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231616);
        frameLayout.addView(imageView, o6f.e(56, 56, 49));
        TextView textView = new TextView(activity);
        r1c.X(textView, i2, k0cVar);
        textView.setText(wi6.M0(2131749025, null));
        textView.setGravity(17);
        frameLayout.addView(textView, o6f.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, o6f.e(210, -2, 17));
        pmcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(cqc cqcVar) {
        this.h = cqcVar;
    }

    public void setOnScrollListener(si9 si9Var) {
        this.e.l(si9Var);
    }
}
