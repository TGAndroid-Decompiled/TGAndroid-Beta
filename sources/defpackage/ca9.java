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
public final class ca9 extends LinearLayout implements oxb {
    public final byte a = 0;
    public final rxb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public ca9(Activity activity, int i, long j, String str, rxb rxbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = rxbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(bm.M(1.66f), 1.0f);
        textView.setGravity(17);
        ba9 ba9Var = new ba9(activity, (byte) 0);
        this.d = ba9Var;
        ba9Var.setTextAlignment(4);
        ba9Var.setGravity(17);
        ba9Var.setTextSize(1, 12.0f);
        ba9Var.setLineSpacing(bm.M(2.0f), 1.0f);
        ba9Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ba9Var.setMaxWidth(bm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(fi6.M0(2131742353, null));
            ba9Var.setText(fi6.M0(2131742354, null));
            ba9Var.setMaxWidth(Math.min(bm.M(160.0f), sm5.a(ba9Var.getText(), ba9Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(fi6.M0(2131752740, null));
            ba9Var.setText(fi6.M0(2131752741, null));
            ba9Var.setMaxWidth(Math.min(bm.M(160.0f), sm5.a(ba9Var.getText(), ba9Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(fi6.M0(2131752808, null));
            ba9Var.setText(fi6.M0(2131752809, null));
            ba9Var.setMaxWidth(Math.min(bm.M(160.0f), sm5.a(ba9Var.getText(), ba9Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                z99 c = aa9.f(wkc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(fi6.M0(2131752642, null));
                ba9Var.setMaxWidth(bm.M(208.0f));
                ba9Var.setTextAlignment(2);
                ba9Var.setGravity(3);
                ba9Var.setText(bm.V2(fi6.a0(null, null, 2131752644, str2)));
                ba9Var.setPadding(bm.M(28.0f), 0, 0, 0);
                ba9 ba9Var2 = new ba9(activity, (byte) 0);
                this.e = ba9Var2;
                ba9Var2.setMaxWidth(bm.M(208.0f));
                ba9Var2.setTextAlignment(2);
                ba9Var2.setGravity(3);
                ba9Var2.setTextSize(1, 13.0f);
                ba9Var2.setText(bm.V2(fi6.M0(2131752643, null)));
                ba9Var2.setPadding(bm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, x2f.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, x2f.t(-2, -2, 49, 20, 0, 20, 6));
        addView(ba9Var, x2f.t(-2, -2, 49, i3, 0, i3, ((ba9) this.e) == null ? 19 : 9));
        View view = (ba9) this.e;
        if (view != null) {
            addView(view, x2f.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(vxb.A6));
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
        rxb rxbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                ba9 ba9Var = (ba9) view;
                if (textView2 != null && ba9Var != null) {
                    int i = vxb.Tc;
                    textView2.setTextColor(vxb.u0(i, rxbVar));
                    ba9Var.setTextColor(vxb.u0(i, rxbVar));
                    ba9 ba9Var2 = (ba9) textView;
                    if (ba9Var2 != null) {
                        ba9Var2.setTextColor(vxb.u0(i, rxbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = vxb.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(vxb.u0(i2, rxbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(vxb.u0(i2, rxbVar));
                textView.setTextColor(vxb.p1(0.75f, vxb.u0(i2, rxbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public ca9(Context context, co9 co9Var, rxb rxbVar) {
        super(context);
        this.b = rxbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, x2f.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, x2f.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), x2f.p(0, -2, 1.0f, 119));
        addView(textView2, x2f.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(co9Var.a);
        textView.setText(co9Var.b);
        textView2.setText((CharSequence) co9Var.c.get(0));
        updateColors();
    }
}
