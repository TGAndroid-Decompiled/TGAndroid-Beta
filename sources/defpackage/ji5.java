package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class ji5 extends FrameLayout {
    public final int a;
    public final wue b;
    public ArrayList c;
    public final FrameLayout d;
    public final pgf e;
    public final kgf f;
    public yjf h;

    public ji5(int i, wue wueVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = wueVar;
        pgf pgfVar = new pgf(activity, i, 0, false, new tw4(this, (byte) 11), new ii5(this), new ii5(this), wueVar);
        this.e = pgfVar;
        pgfVar.setClipToPadding(false);
        kgf kgfVar = (kgf) pgfVar.getAdapter();
        this.f = kgfVar;
        kgfVar.r = false;
        addView(pgfVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = ave.g6;
        bwe.s(imageView, i2, wueVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231617);
        frameLayout.addView(imageView, g2i.e(56, 56, 49));
        TextView textView = new TextView(activity);
        bwe.X(textView, i2, wueVar);
        textView.setText(rf6.M0(2131748995, null));
        textView.setGravity(17);
        frameLayout.addView(textView, g2i.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, g2i.e(210, -2, 17));
        pgfVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(yjf yjfVar) {
        this.h = yjfVar;
    }

    public void setOnScrollListener(hc9 hc9Var) {
        this.e.l(hc9Var);
    }
}
