package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class hr5 extends FrameLayout {
    public final int a;
    public final h8c b;
    public ArrayList c;
    public final FrameLayout d;
    public final yuc e;
    public final suc f;
    public kyc h;

    public hr5(int i, h8c h8cVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = h8cVar;
        yuc yucVar = new yuc(activity, i, 0, false, new o35(this, (byte) 11), new gr5(this), new gr5(this), h8cVar);
        this.e = yucVar;
        yucVar.setClipToPadding(false);
        suc sucVar = (suc) yucVar.getAdapter();
        this.f = sucVar;
        sucVar.r = false;
        addView(yucVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = l8c.g6;
        n9c.s(imageView, i2, h8cVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231617);
        frameLayout.addView(imageView, mgf.e(56, 56, 49));
        TextView textView = new TextView(activity);
        n9c.X(textView, i2, h8cVar);
        textView.setText(xo6.M0(2131748992, null));
        textView.setGravity(17);
        frameLayout.addView(textView, mgf.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, mgf.e(210, -2, 17));
        yucVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(kyc kycVar) {
        this.h = kycVar;
    }

    public void setOnScrollListener(lp9 lp9Var) {
        this.e.l(lp9Var);
    }
}
