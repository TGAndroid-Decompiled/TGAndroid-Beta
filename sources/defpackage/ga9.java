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
public final class ga9 extends LinearLayout implements xxb {
    public final byte a = 0;
    public final ayb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public ga9(Activity activity, int i, long j, String str, ayb aybVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = aybVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(bm.M(1.66f), 1.0f);
        textView.setGravity(17);
        fa9 fa9Var = new fa9(activity, (byte) 0);
        this.d = fa9Var;
        fa9Var.setTextAlignment(4);
        fa9Var.setGravity(17);
        fa9Var.setTextSize(1, 12.0f);
        fa9Var.setLineSpacing(bm.M(2.0f), 1.0f);
        fa9Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        fa9Var.setMaxWidth(bm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(ii6.M0(2131742353, null));
            fa9Var.setText(ii6.M0(2131742354, null));
            fa9Var.setMaxWidth(Math.min(bm.M(160.0f), vm5.a(fa9Var.getText(), fa9Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(ii6.M0(2131752740, null));
            fa9Var.setText(ii6.M0(2131752741, null));
            fa9Var.setMaxWidth(Math.min(bm.M(160.0f), vm5.a(fa9Var.getText(), fa9Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(ii6.M0(2131752808, null));
            fa9Var.setText(ii6.M0(2131752809, null));
            fa9Var.setMaxWidth(Math.min(bm.M(160.0f), vm5.a(fa9Var.getText(), fa9Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                da9 c = ea9.f(glc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(ii6.M0(2131752642, null));
                fa9Var.setMaxWidth(bm.M(208.0f));
                fa9Var.setTextAlignment(2);
                fa9Var.setGravity(3);
                fa9Var.setText(bm.V2(ii6.a0(null, null, 2131752644, str2)));
                fa9Var.setPadding(bm.M(28.0f), 0, 0, 0);
                fa9 fa9Var2 = new fa9(activity, (byte) 0);
                this.e = fa9Var2;
                fa9Var2.setMaxWidth(bm.M(208.0f));
                fa9Var2.setTextAlignment(2);
                fa9Var2.setGravity(3);
                fa9Var2.setTextSize(1, 13.0f);
                fa9Var2.setText(bm.V2(ii6.M0(2131752643, null)));
                fa9Var2.setPadding(bm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, j3f.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, j3f.t(-2, -2, 49, 20, 0, 20, 6));
        addView(fa9Var, j3f.t(-2, -2, 49, i3, 0, i3, ((fa9) this.e) == null ? 19 : 9));
        View view = (fa9) this.e;
        if (view != null) {
            addView(view, j3f.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(eyb.A6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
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
        ayb aybVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                fa9 fa9Var = (fa9) view;
                if (textView2 != null && fa9Var != null) {
                    int i = eyb.Tc;
                    textView2.setTextColor(eyb.u0(i, aybVar));
                    fa9Var.setTextColor(eyb.u0(i, aybVar));
                    fa9 fa9Var2 = (fa9) textView;
                    if (fa9Var2 != null) {
                        fa9Var2.setTextColor(eyb.u0(i, aybVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = eyb.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(eyb.u0(i2, aybVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(eyb.u0(i2, aybVar));
                textView.setTextColor(eyb.p1(0.75f, eyb.u0(i2, aybVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public ga9(Context context, go9 go9Var, ayb aybVar) {
        super(context);
        this.b = aybVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, j3f.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, j3f.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), j3f.p(0, -2, 1.0f, 119));
        addView(textView2, j3f.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(go9Var.a);
        textView.setText(go9Var.b);
        textView2.setText((CharSequence) go9Var.c.get(0));
        updateColors();
    }
}
