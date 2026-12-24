package defpackage;

import android.app.Activity;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public abstract class g95 extends i01 {
    public static final int k1 = 0;

    public g95(Activity activity, e eVar) {
        super(activity, true);
        int i;
        int i2;
        this.x0 = false;
        this.w0 = false;
        LinearLayout m = rl4.m(activity, 1);
        this.Q = m;
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(true);
        imageView.f(2131624335, 120, 120, null);
        imageView.d();
        m.addView((View) imageView, mgf.t(160, 160, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        j19.w(textView, 1, 24.0f);
        j19.y(textView, l8c.d5, null, null, 2131749210);
        m.addView(textView, mgf.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, mgf.t(-2, -2, 1, 0, 12, 0, 0));
        for (int i3 = 0; i3 < 3; i3++) {
            LinearLayout m2 = rl4.m(activity, 0);
            if (xo6.a0) {
                i = 5;
            } else {
                i = 3;
            }
            linearLayout.addView(m2, mgf.t(-2, -2, i, 0, 8, 0, 0));
            ImageView imageView2 = new ImageView(activity);
            int i4 = l8c.l5;
            n9c.s(imageView2, i4, null, PorterDuff.Mode.MULTIPLY);
            imageView2.setImageResource(2131231633);
            TextView textView2 = new TextView(activity);
            textView2.setTextSize(1, 15.0f);
            n9c.X(textView2, i4, null);
            if (xo6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            textView2.setGravity(i2 | 16);
            textView2.setMaxWidth(cn.M(260.0f));
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 == 2) {
                        textView2.setText(xo6.M0(2131749212, null));
                    }
                } else {
                    textView2.setText(xo6.M0(2131749213, null));
                }
            } else {
                textView2.setText(xo6.M0(2131749214, null));
            }
            if (xo6.a0) {
                m2.addView(textView2, mgf.o(-2, -2));
                m2.addView(imageView2, mgf.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
            } else {
                m2.addView(imageView2, mgf.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                m2.addView(textView2, mgf.o(-2, -2));
            }
        }
        ?? frameLayout = new FrameLayout(activity);
        View view = new View(activity);
        frameLayout.a = view;
        view.setBackground(d8c.f(l8c.xi, 4.0f));
        frameLayout.addView(view, mgf.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
        TextView textView3 = new TextView(activity);
        frameLayout.b = textView3;
        textView3.setLines(1);
        textView3.setSingleLine(true);
        textView3.setGravity(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setGravity(17);
        rl4.w(textView3, l8c.Bi, null, 1, 14.0f);
        frameLayout.addView(textView3, mgf.e(-2, -2, 17));
        frameLayout.setBackground(null);
        frameLayout.setText(xo6.M0(2131749211, null));
        view.setOnClickListener(new r75(this, activity, eVar, (byte) 2));
        m.addView((View) frameLayout, mgf.t(-1, 50, 51, 0, 29, 0, 0));
        TextView textView4 = new TextView(activity);
        textView4.setTextSize(1, 14.0f);
        j19.y(textView4, l8c.h5, null, null, 2131749216);
        textView4.setGravity(17);
        m.addView(textView4, mgf.t(-2, 48, 49, 17, 0, 17, 16));
        textView4.setOnClickListener(new e95(this, (byte) 0));
    }

    public abstract void A0();

    public void z0() {
    }
}
