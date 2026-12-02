package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
public final class qi5 extends FrameLayout {
    public final int a;
    public final stb b;
    public ArrayList c;
    public final FrameLayout d;
    public final qfc e;
    public final lfc f;
    public qic h;

    public qi5(int i, stb stbVar, Activity activity) {
        super(activity);
        this.a = i;
        this.b = stbVar;
        qfc qfcVar = new qfc(activity, i, 0, false, new zw4(this, (byte) 11), new pi5(this), new pi5(this), stbVar);
        this.e = qfcVar;
        qfcVar.setClipToPadding(false);
        lfc lfcVar = (lfc) qfcVar.getAdapter();
        this.f = lfcVar;
        lfcVar.r = false;
        addView(qfcVar, -1, -1);
        FrameLayout frameLayout = new FrameLayout(activity);
        this.d = frameLayout;
        ImageView imageView = new ImageView(activity);
        int i2 = xtb.m6;
        vub.s(imageView, i2, stbVar, PorterDuff.Mode.MULTIPLY);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231614);
        frameLayout.addView(imageView, tye.e(56, 56, 49));
        TextView textView = new TextView(activity);
        vub.X(textView, i2, stbVar);
        textView.setText(pf6.M0(2131749099, null));
        textView.setGravity(17);
        frameLayout.addView(textView, tye.d(-2, -2.0f, 81, 0.0f, 56.0f, 0.0f, 0.0f));
        addView(frameLayout, tye.e(210, -2, 17));
        qfcVar.setEmptyView(frameLayout);
    }

    public void setOnHashtagClickListener(qic qicVar) {
        this.h = qicVar;
    }

    public void setOnScrollListener(fd9 fd9Var) {
        this.e.j(fd9Var);
    }
}
