package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class b99 extends LinearLayout implements bwb {
    public final byte a = 0;
    public final ewb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public b99(Activity activity, int i, long j, String str, ewb ewbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = ewbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(am.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(am.M(1.66f), 1.0f);
        textView.setGravity(17);
        a99 a99Var = new a99(activity, (byte) 0);
        this.d = a99Var;
        a99Var.setTextAlignment(4);
        a99Var.setGravity(17);
        a99Var.setTextSize(1, 12.0f);
        a99Var.setLineSpacing(am.M(2.0f), 1.0f);
        a99Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        a99Var.setMaxWidth(am.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(jh6.M0(2131742373, null));
            a99Var.setText(jh6.M0(2131742374, null));
            a99Var.setMaxWidth(Math.min(am.M(160.0f), xl5.a(a99Var.getText(), a99Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(jh6.M0(2131752740, null));
            a99Var.setText(jh6.M0(2131752741, null));
            a99Var.setMaxWidth(Math.min(am.M(160.0f), xl5.a(a99Var.getText(), a99Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(jh6.M0(2131752808, null));
            a99Var.setText(jh6.M0(2131752809, null));
            a99Var.setMaxWidth(Math.min(am.M(160.0f), xl5.a(a99Var.getText(), a99Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                y89 c = z89.f(djc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(jh6.M0(2131752642, null));
                a99Var.setMaxWidth(am.M(208.0f));
                a99Var.setTextAlignment(2);
                a99Var.setGravity(3);
                a99Var.setText(am.V2(jh6.a0(null, null, 2131752644, str2)));
                a99Var.setPadding(am.M(28.0f), 0, 0, 0);
                a99 a99Var2 = new a99(activity, (byte) 0);
                this.e = a99Var2;
                a99Var2.setMaxWidth(am.M(208.0f));
                a99Var2.setTextAlignment(2);
                a99Var2.setGravity(3);
                a99Var2.setTextSize(1, 13.0f);
                a99Var2.setText(am.V2(jh6.M0(2131752643, null)));
                a99Var2.setPadding(am.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, b1f.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, b1f.t(-2, -2, 49, 20, 0, 20, 6));
        addView(a99Var, b1f.t(-2, -2, 49, i3, 0, i3, ((a99) this.e) == null ? 19 : 9));
        View view = (a99) this.e;
        if (view != null) {
            addView(view, b1f.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(jwb.G6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void updateColors() {
        byte b = this.a;
        TextView textView = this.e;
        TextView textView2 = this.c;
        ewb ewbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                a99 a99Var = (a99) view;
                if (textView2 != null && a99Var != null) {
                    int i = jwb.Zc;
                    textView2.setTextColor(jwb.w0(i, ewbVar));
                    a99Var.setTextColor(jwb.w0(i, ewbVar));
                    a99 a99Var2 = (a99) textView;
                    if (a99Var2 != null) {
                        a99Var2.setTextColor(jwb.w0(i, ewbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = jwb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(jwb.w0(i2, ewbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(jwb.w0(i2, ewbVar));
                textView.setTextColor(jwb.r1(0.75f, jwb.w0(i2, ewbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public b99(Context context, xm9 xm9Var, ewb ewbVar) {
        super(context);
        this.b = ewbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, b1f.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, b1f.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), b1f.p(0, -2, 1.0f, 119));
        addView(textView2, b1f.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(xm9Var.a);
        textView.setText(xm9Var.b);
        textView2.setText((CharSequence) xm9Var.c.get(0));
        updateColors();
    }
}
