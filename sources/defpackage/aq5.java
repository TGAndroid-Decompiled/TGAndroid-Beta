package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class aq5 extends FrameLayout {
    public final int a;
    public final f6c b;
    public ArrayList c;
    public final FrameLayout d;
    public final qsc e;
    public final ksc f;
    public yvc h;

    public aq5(int i, f6c f6cVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = f6cVar;
        qsc qscVar = new qsc(activity, i, 0, false, new k25(this, (byte) 11), new zp5(this), new zp5(this), f6cVar);
        this.e = qscVar;
        qscVar.setClipToPadding(false);
        ksc kscVar = (ksc) qscVar.getAdapter();
        this.f = kscVar;
        kscVar.r = false;
        addView(qscVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = j6c.g6;
        m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231616);
        frameLayout.addView(imageView, zdf.e(56, 56, 49));
        TextView textView = new TextView(activity);
        m7c.X(textView, i2, f6cVar);
        textView.setText(on6.M0(2131749038, null));
        textView.setGravity(17);
        frameLayout.addView(textView, zdf.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, zdf.e(210, -2, 17));
        qscVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(yvc yvcVar) {
        this.h = yvcVar;
    }

    public void setOnScrollListener(sn9 sn9Var) {
        this.e.l(sn9Var);
    }
}
