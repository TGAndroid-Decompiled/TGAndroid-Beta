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
public abstract class k15 extends ky0 {
    public static final int h1 = 0;

    public k15(Activity activity, e eVar) {
        super(activity, true);
        int i;
        int i2 = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout m = wt2.m(activity, 1);
        this.N = m;
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(true);
        imageView.f(2131624320, 120, 120, null);
        imageView.d();
        m.addView((View) imageView, tye.t(160, 160, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        op8.v(textView, 1, 24.0f);
        op8.x(textView, xtb.j5, null, null, 2131749317);
        m.addView(textView, tye.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, tye.t(-2, -2, 1, 0, 12, 0, 0));
        int i3 = 0;
        while (true) {
            if (i3 < 3) {
                LinearLayout m2 = wt2.m(activity, i2);
                if (pf6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                linearLayout.addView(m2, tye.t(-2, -2, i, 0, 8, 0, 0));
                ImageView imageView2 = new ImageView(activity);
                int i4 = xtb.r5;
                vub.s(imageView2, i4, null, PorterDuff.Mode.MULTIPLY);
                imageView2.setImageResource(2131231630);
                TextView textView2 = new TextView(activity);
                int i5 = i2;
                textView2.setTextSize(1, 15.0f);
                vub.X(textView2, i4, null);
                textView2.setGravity((pf6.a0 ? 5 : 3) | 16);
                textView2.setMaxWidth(ol.M(260.0f));
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            textView2.setText(pf6.M0(2131749319, null));
                        }
                    } else {
                        textView2.setText(pf6.M0(2131749320, null));
                    }
                } else {
                    textView2.setText(pf6.M0(2131749321, null));
                }
                if (pf6.a0) {
                    m2.addView(textView2, tye.o(-2, -2));
                    m2.addView(imageView2, tye.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    m2.addView(imageView2, tye.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                    m2.addView(textView2, tye.o(-2, -2));
                }
                i3++;
                i2 = i5;
            } else {
                int i6 = i2;
                ?? frameLayout = new FrameLayout(activity);
                View view = new View(activity);
                frameLayout.a = view;
                int i7 = xtb.Fi;
                float[] fArr = new float[1];
                fArr[i6] = 4.0f;
                view.setBackground(otb.f(i7, fArr));
                frameLayout.addView(view, tye.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView3 = new TextView(activity);
                frameLayout.b = textView3;
                textView3.setLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity(1);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setGravity(17);
                jg4.w(textView3, xtb.Ji, null, 1, 14.0f);
                frameLayout.addView(textView3, tye.e(-2, -2, 17));
                frameLayout.setBackground(null);
                frameLayout.setText(pf6.M0(2131749318, null));
                view.setOnClickListener(new uz4(this, activity, eVar, (byte) 2));
                m.addView((View) frameLayout, tye.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                op8.x(textView4, xtb.n5, null, null, 2131749323);
                textView4.setGravity(17);
                m.addView(textView4, tye.t(-2, 48, 49, 17, 0, 17, 16));
                textView4.setOnClickListener(new kj3(this, (byte) 26));
                return;
            }
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
