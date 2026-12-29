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
public final class au1 extends dz0 {
    public static final int m1 = 0;
    public final byte k1;
    public final e l1;

    public au1(e eVar, Activity activity, e eVar2, byte b) {
        super(activity, true);
        int i;
        this.k1 = b;
        this.l1 = eVar;
        int i2 = 0;
        this.x0 = false;
        this.w0 = false;
        LinearLayout m = sh4.m(activity, 1);
        this.Q = m;
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(true);
        imageView.f(2131624335, 120, 120, null);
        imageView.d();
        m.addView((View) imageView, euh.t(160, 160, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        nu8.w(textView, 1, 24.0f);
        nu8.y(textView, yle.d5, null, null, 2131749213);
        m.addView(textView, euh.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        m.addView(linearLayout, euh.t(-2, -2, 1, 0, 12, 0, 0));
        int i3 = 0;
        while (true) {
            if (i3 < 3) {
                LinearLayout m2 = sh4.m(activity, i2);
                if (fj6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                linearLayout.addView(m2, euh.t(-2, -2, i, 0, 8, 0, 0));
                ImageView imageView2 = new ImageView(activity);
                int i4 = yle.l5;
                ane.s(imageView2, i4, null, PorterDuff.Mode.MULTIPLY);
                imageView2.setImageResource(2131231633);
                TextView textView2 = new TextView(activity);
                int i5 = i2;
                textView2.setTextSize(1, 15.0f);
                ane.X(textView2, i4, null);
                textView2.setGravity((fj6.a0 ? 5 : 3) | 16);
                textView2.setMaxWidth(nm.M(260.0f));
                if (i3 != 0) {
                    if (i3 != 1) {
                        if (i3 == 2) {
                            textView2.setText(fj6.M0(2131749215, null));
                        }
                    } else {
                        textView2.setText(fj6.M0(2131749216, null));
                    }
                } else {
                    textView2.setText(fj6.M0(2131749217, null));
                }
                if (fj6.a0) {
                    m2.addView(textView2, euh.o(-2, -2));
                    m2.addView(imageView2, euh.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    m2.addView(imageView2, euh.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                    m2.addView(textView2, euh.o(-2, -2));
                }
                i3++;
                i2 = i5;
            } else {
                int i6 = i2;
                ?? frameLayout = new FrameLayout(activity);
                View view = new View(activity);
                int i7 = yle.xi;
                float[] fArr = new float[1];
                fArr[i6] = 4.0f;
                view.setBackground(qle.f(i7, fArr));
                frameLayout.addView(view, euh.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView3 = new TextView(activity);
                frameLayout.b = textView3;
                textView3.setLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity(1);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setGravity(17);
                sh4.w(textView3, yle.Bi, null, 1, 14.0f);
                frameLayout.addView(textView3, euh.e(-2, -2, 17));
                frameLayout.setBackground(null);
                frameLayout.setText(fj6.M0(2131749214, null));
                view.setOnClickListener(new l35(this, activity, eVar2, (byte) 2));
                m.addView((View) frameLayout, euh.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                nu8.y(textView4, yle.h5, null, null, 2131749219);
                textView4.setGravity(17);
                m.addView(textView4, euh.t(-2, 48, 49, 17, 0, 17, 16));
                textView4.setOnClickListener(new t35(this, (byte) 1));
                return;
            }
        }
    }

    private final void z0() {
    }
}
