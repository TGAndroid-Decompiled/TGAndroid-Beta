package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class uf5 extends FrameLayout {
    public final int a;
    public final kqb b;
    public ArrayList c;
    public final FrameLayout d;
    public final hcc e;
    public final ccc f;
    public gfc h;

    public uf5(int i, kqb kqbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = kqbVar;
        hcc hccVar = new hcc(activity, i, 0, false, new vu4(this, (byte) 10), new tf5(this), new tf5(this), kqbVar);
        this.e = hccVar;
        hccVar.setClipToPadding(false);
        ccc cccVar = (ccc) hccVar.getAdapter();
        this.f = cccVar;
        cccVar.r = false;
        addView(hccVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = pqb.m6;
        nrb.s(imageView, i2, kqbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231614);
        frameLayout.addView(imageView, que.e(56, 56, 49));
        TextView textView = new TextView(activity);
        nrb.X(textView, i2, kqbVar);
        textView.setText(sc6.M0(2131749099, null));
        textView.setGravity(17);
        frameLayout.addView(textView, que.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, que.e(210, -2, 17));
        hccVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(gfc gfcVar) {
        this.h = gfcVar;
    }

    public void setOnScrollListener(da9 da9Var) {
        this.e.j(da9Var);
    }
}
