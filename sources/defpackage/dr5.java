package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class dr5 extends FrameLayout {
    public final int a;
    public final z6c b;
    public ArrayList c;
    public final FrameLayout d;
    public final ptc e;
    public final jtc f;
    public cxc h;

    public dr5(int i, z6c z6cVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = z6cVar;
        ptc ptcVar = new ptc(activity, i, 0, false, new m35(this, (byte) 11), new cr5(this), new cr5(this), z6cVar);
        this.e = ptcVar;
        ptcVar.setClipToPadding(false);
        jtc jtcVar = (jtc) ptcVar.getAdapter();
        this.f = jtcVar;
        jtcVar.r = false;
        addView(ptcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = d7c.g6;
        f8c.s(imageView, i2, z6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231617);
        frameLayout.addView(imageView, eff.e(56, 56, 49));
        TextView textView = new TextView(activity);
        f8c.X(textView, i2, z6cVar);
        textView.setText(uo6.M0(2131748995, null));
        textView.setGravity(17);
        frameLayout.addView(textView, eff.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, eff.e(210, -2, 17));
        ptcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(cxc cxcVar) {
        this.h = cxcVar;
    }

    public void setOnScrollListener(lo9 lo9Var) {
        this.e.l(lo9Var);
    }
}
