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
public abstract class e45 extends ry0 {
    public static final int h1 = 0;

    public e45(Activity activity, e eVar) {
        super(activity, true);
        int i;
        int i2 = 0;
        this.u0 = false;
        this.t0 = false;
        LinearLayout k = xu2.k(activity, 1);
        this.N = k;
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(true);
        imageView.f(2131624322, 120, 120, null);
        imageView.d();
        k.addView((View) imageView, o6f.t(160, 160, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        vu8.w(textView, 1, 24.0f);
        vu8.y(textView, p0c.d5, null, null, 2131749243);
        k.addView(textView, o6f.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        k.addView(linearLayout, o6f.t(-2, -2, 1, 0, 12, 0, 0));
        int i3 = 0;
        while (true) {
            if (i3 < 3) {
                LinearLayout k2 = xu2.k(activity, i2);
                if (wi6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                linearLayout.addView(k2, o6f.t(-2, -2, i, 0, 8, 0, 0));
                ImageView imageView2 = new ImageView(activity);
                int i4 = p0c.l5;
                r1c.s(imageView2, i4, null, PorterDuff.Mode.MULTIPLY);
                imageView2.setImageResource(2131231632);
                TextView textView2 = new TextView(activity);
                int i5 = i2;
                textView2.setTextSize(1, 15.0f);
                r1c.X(textView2, i4, null);
                textView2.setGravity((wi6.a0 ? 5 : 3) | 16);
                textView2.setMaxWidth(bm.M(260.0f));
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            textView2.setText(wi6.M0(2131749245, null));
                        }
                    } else {
                        textView2.setText(wi6.M0(2131749246, null));
                    }
                } else {
                    textView2.setText(wi6.M0(2131749247, null));
                }
                if (wi6.a0) {
                    k2.addView(textView2, o6f.o(-2, -2));
                    k2.addView(imageView2, o6f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    k2.addView(imageView2, o6f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                    k2.addView(textView2, o6f.o(-2, -2));
                }
                i3++;
                i2 = i5;
            } else {
                int i6 = i2;
                ?? frameLayout = new FrameLayout(activity);
                View view = new View(activity);
                frameLayout.a = view;
                int i7 = p0c.xi;
                float[] fArr = new float[1];
                fArr[i6] = 4.0f;
                view.setBackground(g0c.f(i7, fArr));
                frameLayout.addView(view, o6f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView3 = new TextView(activity);
                frameLayout.b = textView3;
                textView3.setLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity(1);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setGravity(17);
                xu2.s(textView3, p0c.Bi, null, 1, 14.0f);
                frameLayout.addView(textView3, o6f.e(-2, -2, 17));
                frameLayout.setBackground(null);
                frameLayout.setText(wi6.M0(2131749244, null));
                view.setOnClickListener(new p25(this, activity, eVar, (byte) 2));
                k.addView((View) frameLayout, o6f.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                vu8.y(textView4, p0c.h5, null, null, 2131749249);
                textView4.setGravity(17);
                k.addView(textView4, o6f.t(-2, 48, 49, 17, 0, 17, 16));
                textView4.setOnClickListener(new th3(this, (byte) 29));
                return;
            }
        }
    }

    public abstract void A0();

    public void z0() {
    }
}
