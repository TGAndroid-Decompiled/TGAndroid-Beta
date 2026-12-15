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
public final class fa9 extends LinearLayout implements vxb {
    public final byte a = 0;
    public final yxb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public fa9(Activity activity, int i, long j, String str, yxb yxbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = yxbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(bm.M(1.66f), 1.0f);
        textView.setGravity(17);
        ea9 ea9Var = new ea9(activity, (byte) 0);
        this.d = ea9Var;
        ea9Var.setTextAlignment(4);
        ea9Var.setGravity(17);
        ea9Var.setTextSize(1, 12.0f);
        ea9Var.setLineSpacing(bm.M(2.0f), 1.0f);
        ea9Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ea9Var.setMaxWidth(bm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(hi6.M0(2131742353, null));
            ea9Var.setText(hi6.M0(2131742354, null));
            ea9Var.setMaxWidth(Math.min(bm.M(160.0f), um5.a(ea9Var.getText(), ea9Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(hi6.M0(2131752740, null));
            ea9Var.setText(hi6.M0(2131752741, null));
            ea9Var.setMaxWidth(Math.min(bm.M(160.0f), um5.a(ea9Var.getText(), ea9Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(hi6.M0(2131752808, null));
            ea9Var.setText(hi6.M0(2131752809, null));
            ea9Var.setMaxWidth(Math.min(bm.M(160.0f), um5.a(ea9Var.getText(), ea9Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                ca9 c = da9.f(dlc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(hi6.M0(2131752642, null));
                ea9Var.setMaxWidth(bm.M(208.0f));
                ea9Var.setTextAlignment(2);
                ea9Var.setGravity(3);
                ea9Var.setText(bm.V2(hi6.a0(null, null, 2131752644, str2)));
                ea9Var.setPadding(bm.M(28.0f), 0, 0, 0);
                ea9 ea9Var2 = new ea9(activity, (byte) 0);
                this.e = ea9Var2;
                ea9Var2.setMaxWidth(bm.M(208.0f));
                ea9Var2.setTextAlignment(2);
                ea9Var2.setGravity(3);
                ea9Var2.setTextSize(1, 13.0f);
                ea9Var2.setText(bm.V2(hi6.M0(2131752643, null)));
                ea9Var2.setPadding(bm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, h3f.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, h3f.t(-2, -2, 49, 20, 0, 20, 6));
        addView(ea9Var, h3f.t(-2, -2, 49, i3, 0, i3, ((ea9) this.e) == null ? 19 : 9));
        View view = (ea9) this.e;
        if (view != null) {
            addView(view, h3f.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(cyb.A6));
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
        yxb yxbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                ea9 ea9Var = (ea9) view;
                if (textView2 != null && ea9Var != null) {
                    int i = cyb.Tc;
                    textView2.setTextColor(cyb.u0(i, yxbVar));
                    ea9Var.setTextColor(cyb.u0(i, yxbVar));
                    ea9 ea9Var2 = (ea9) textView;
                    if (ea9Var2 != null) {
                        ea9Var2.setTextColor(cyb.u0(i, yxbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = cyb.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(cyb.u0(i2, yxbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(cyb.u0(i2, yxbVar));
                textView.setTextColor(cyb.p1(0.75f, cyb.u0(i2, yxbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public fa9(Context context, fo9 fo9Var, yxb yxbVar) {
        super(context);
        this.b = yxbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, h3f.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, h3f.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), h3f.p(0, -2, 1.0f, 119));
        addView(textView2, h3f.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(fo9Var.a);
        textView.setText(fo9Var.b);
        textView2.setText((CharSequence) fo9Var.c.get(0));
        updateColors();
    }
}
