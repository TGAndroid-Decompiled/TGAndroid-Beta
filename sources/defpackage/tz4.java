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
public abstract class tz4 extends nx0 {
    public static final int l1 = 0;

    public tz4(Activity activity, e eVar) {
        super(activity, true);
        int i;
        int i2 = 0;
        this.w0 = false;
        this.v0 = false;
        LinearLayout l = se4.l(activity, 1);
        this.O = l;
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(true);
        imageView.f(2131624320, 120, 120, null);
        imageView.d();
        l.addView((View) imageView, rwe.t(160, 160, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        tn8.v(textView, 1, 24.0f);
        tn8.x(textView, xrb.j5, null, null, 2131749317);
        l.addView(textView, rwe.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        l.addView(linearLayout, rwe.t(-2, -2, 1, 0, 12, 0, 0));
        int i3 = 0;
        while (true) {
            if (i3 < 3) {
                LinearLayout l2 = se4.l(activity, i2);
                if (xd6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                linearLayout.addView(l2, rwe.t(-2, -2, i, 0, 8, 0, 0));
                ImageView imageView2 = new ImageView(activity);
                int i4 = xrb.r5;
                vsb.s(imageView2, i4, null, PorterDuff.Mode.MULTIPLY);
                imageView2.setImageResource(2131231630);
                TextView textView2 = new TextView(activity);
                int i5 = i2;
                textView2.setTextSize(1, 15.0f);
                vsb.X(textView2, i4, null);
                textView2.setGravity((xd6.a0 ? 5 : 3) | 16);
                textView2.setMaxWidth(hl.M(260.0f));
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            textView2.setText(xd6.M0(2131749319, null));
                        }
                    } else {
                        textView2.setText(xd6.M0(2131749320, null));
                    }
                } else {
                    textView2.setText(xd6.M0(2131749321, null));
                }
                if (xd6.a0) {
                    l2.addView(textView2, rwe.o(-2, -2));
                    l2.addView(imageView2, rwe.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    l2.addView(imageView2, rwe.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                    l2.addView(textView2, rwe.o(-2, -2));
                }
                i3++;
                i2 = i5;
            } else {
                int i6 = i2;
                ?? frameLayout = new FrameLayout(activity);
                View view = new View(activity);
                frameLayout.a = view;
                int i7 = xrb.Fi;
                float[] fArr = new float[1];
                fArr[i6] = 4.0f;
                view.setBackground(prb.f(i7, fArr));
                frameLayout.addView(view, rwe.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView3 = new TextView(activity);
                frameLayout.b = textView3;
                textView3.setLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity(1);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setGravity(17);
                se4.x(textView3, xrb.Ji, null, 1, 14.0f);
                frameLayout.addView(textView3, rwe.e(-2, -2, 17));
                frameLayout.setBackground(null);
                frameLayout.setText(xd6.M0(2131749318, null));
                view.setOnClickListener(new dy4(this, activity, eVar, (byte) 2));
                l.addView((View) frameLayout, rwe.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                tn8.x(textView4, xrb.n5, null, null, 2131749323);
                textView4.setGravity(17);
                l.addView(textView4, rwe.t(-2, 48, 49, 17, 0, 17, 16));
                textView4.setOnClickListener(new yh3(this, (byte) 26));
                return;
            }
        }
    }

    public abstract void F0();

    public void E0() {
    }
}
