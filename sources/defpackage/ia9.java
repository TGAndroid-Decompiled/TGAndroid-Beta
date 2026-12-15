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
public final class ia9 extends LinearLayout implements zxb {
    public final byte a = 0;
    public final cyb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public ia9(Activity activity, int i, long j, String str, cyb cybVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = cybVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(bm.M(1.66f), 1.0f);
        textView.setGravity(17);
        ha9 ha9Var = new ha9(activity, (byte) 0);
        this.d = ha9Var;
        ha9Var.setTextAlignment(4);
        ha9Var.setGravity(17);
        ha9Var.setTextSize(1, 12.0f);
        ha9Var.setLineSpacing(bm.M(2.0f), 1.0f);
        ha9Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ha9Var.setMaxWidth(bm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(ki6.M0(2131742353, null));
            ha9Var.setText(ki6.M0(2131742354, null));
            ha9Var.setMaxWidth(Math.min(bm.M(160.0f), xm5.a(ha9Var.getText(), ha9Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(ki6.M0(2131752740, null));
            ha9Var.setText(ki6.M0(2131752741, null));
            ha9Var.setMaxWidth(Math.min(bm.M(160.0f), xm5.a(ha9Var.getText(), ha9Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(ki6.M0(2131752808, null));
            ha9Var.setText(ki6.M0(2131752809, null));
            ha9Var.setMaxWidth(Math.min(bm.M(160.0f), xm5.a(ha9Var.getText(), ha9Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                fa9 c = ga9.f(ilc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(ki6.M0(2131752642, null));
                ha9Var.setMaxWidth(bm.M(208.0f));
                ha9Var.setTextAlignment(2);
                ha9Var.setGravity(3);
                ha9Var.setText(bm.V2(ki6.a0(null, null, 2131752644, str2)));
                ha9Var.setPadding(bm.M(28.0f), 0, 0, 0);
                ha9 ha9Var2 = new ha9(activity, (byte) 0);
                this.e = ha9Var2;
                ha9Var2.setMaxWidth(bm.M(208.0f));
                ha9Var2.setTextAlignment(2);
                ha9Var2.setGravity(3);
                ha9Var2.setTextSize(1, 13.0f);
                ha9Var2.setText(bm.V2(ki6.M0(2131752643, null)));
                ha9Var2.setPadding(bm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, l3f.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, l3f.t(-2, -2, 49, 20, 0, 20, 6));
        addView(ha9Var, l3f.t(-2, -2, 49, i3, 0, i3, ((ha9) this.e) == null ? 19 : 9));
        View view = (ha9) this.e;
        if (view != null) {
            addView(view, l3f.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(gyb.A6));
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
        cyb cybVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                ha9 ha9Var = (ha9) view;
                if (textView2 != null && ha9Var != null) {
                    int i = gyb.Tc;
                    textView2.setTextColor(gyb.u0(i, cybVar));
                    ha9Var.setTextColor(gyb.u0(i, cybVar));
                    ha9 ha9Var2 = (ha9) textView;
                    if (ha9Var2 != null) {
                        ha9Var2.setTextColor(gyb.u0(i, cybVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = gyb.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(gyb.u0(i2, cybVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(gyb.u0(i2, cybVar));
                textView.setTextColor(gyb.p1(0.75f, gyb.u0(i2, cybVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public ia9(Context context, io9 io9Var, cyb cybVar) {
        super(context);
        this.b = cybVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, l3f.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, l3f.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), l3f.p(0, -2, 1.0f, 119));
        addView(textView2, l3f.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(io9Var.a);
        textView.setText(io9Var.b);
        textView2.setText((CharSequence) io9Var.c.get(0));
        updateColors();
    }
}
