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
public abstract class v35 extends vy0 {
    public static final int h1 = 0;

    public v35(Activity activity, e eVar) {
        super(activity, true);
        int i;
        this.u0 = false;
        this.t0 = false;
        LinearLayout k = zu2.k(activity, 1);
        this.N = k;
        ?? imageView = new ImageView(activity);
        imageView.setAutoRepeat(true);
        imageView.f(2131624321, 120, 120, null);
        imageView.d();
        k.addView((View) imageView, l3f.t(160, 160, 49, 17, 30, 17, 0));
        TextView textView = new TextView(activity);
        ft8.w(textView, 1, 24.0f);
        ft8.y(textView, gyb.d5, null, null, 2131749292);
        k.addView(textView, l3f.t(-2, -2, 49, 17, 18, 17, 0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        k.addView(linearLayout, l3f.t(-2, -2, 1, 0, 12, 0, 0));
        int i2 = 0;
        while (true) {
            if (i2 < 3) {
                LinearLayout k2 = zu2.k(activity, 0);
                if (ki6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                linearLayout.addView(k2, l3f.t(-2, -2, i, 0, 8, 0, 0));
                ImageView imageView2 = new ImageView(activity);
                int i3 = gyb.l5;
                izb.s(imageView2, i3, null, PorterDuff.Mode.MULTIPLY);
                imageView2.setImageResource(2131231630);
                TextView textView2 = new TextView(activity);
                textView2.setTextSize(1, 15.0f);
                izb.X(textView2, i3, null);
                textView2.setGravity((ki6.a0 ? 5 : 3) | 16);
                textView2.setMaxWidth(bm.M(260.0f));
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            textView2.setText(ki6.M0(2131749294, null));
                        }
                    } else {
                        textView2.setText(ki6.M0(2131749295, null));
                    }
                } else {
                    textView2.setText(ki6.M0(2131749296, null));
                }
                if (ki6.a0) {
                    k2.addView(textView2, l3f.o(-2, -2));
                    k2.addView(imageView2, l3f.k(8.0f, 7.0f, 0.0f, 0.0f, -2, -2));
                } else {
                    k2.addView(imageView2, l3f.k(0.0f, 8.0f, 8.0f, 0.0f, -2, -2));
                    k2.addView(textView2, l3f.o(-2, -2));
                }
                i2++;
            } else {
                ?? frameLayout = new FrameLayout(activity);
                View view = new View(activity);
                frameLayout.a = view;
                view.setBackground(yxb.f(gyb.xi, 4.0f));
                frameLayout.addView(view, l3f.d(-1, -1.0f, 0, 16.0f, 16.0f, 16.0f, 16.0f));
                TextView textView3 = new TextView(activity);
                frameLayout.b = textView3;
                textView3.setLines(1);
                textView3.setSingleLine(true);
                textView3.setGravity(1);
                textView3.setEllipsize(TextUtils.TruncateAt.END);
                textView3.setGravity(17);
                zu2.s(textView3, gyb.Bi, null, 1, 14.0f);
                frameLayout.addView(textView3, l3f.e(-2, -2, 17));
                frameLayout.setBackground(null);
                frameLayout.setText(ki6.M0(2131749293, null));
                view.setOnClickListener(new wx4(this, activity, eVar, (byte) 3));
                k.addView((View) frameLayout, l3f.t(-1, 50, 51, 0, 29, 0, 0));
                TextView textView4 = new TextView(activity);
                textView4.setTextSize(1, 14.0f);
                ft8.y(textView4, gyb.h5, null, null, 2131749298);
                textView4.setGravity(17);
                k.addView(textView4, l3f.t(-2, 48, 49, 17, 0, 17, 16));
                textView4.setOnClickListener(new vh3(this, (byte) 28));
                return;
            }
        }
    }

    public abstract void z0();

    public void y0() {
    }
}
