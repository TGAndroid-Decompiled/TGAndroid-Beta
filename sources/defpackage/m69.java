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
public final class m69 extends LinearLayout implements otb {
    public final byte a = 0;
    public final rtb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public m69(Activity activity, int i, long j, String str, rtb rtbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = rtbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(ol.M(1.66f), 1.0f);
        textView.setGravity(17);
        l69 l69Var = new l69(activity, (byte) 0);
        this.d = l69Var;
        l69Var.setTextAlignment(4);
        l69Var.setGravity(17);
        l69Var.setTextSize(1, 12.0f);
        l69Var.setLineSpacing(ol.M(2.0f), 1.0f);
        l69Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        l69Var.setMaxWidth(ol.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(of6.M0(2131742440, null));
            l69Var.setText(of6.M0(2131742441, null));
            l69Var.setMaxWidth(Math.min(ol.M(160.0f), ek5.a(l69Var.getText(), l69Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(of6.M0(2131752738, null));
            l69Var.setText(of6.M0(2131752739, null));
            l69Var.setMaxWidth(Math.min(ol.M(160.0f), ek5.a(l69Var.getText(), l69Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(of6.M0(2131752806, null));
            l69Var.setText(of6.M0(2131752807, null));
            l69Var.setMaxWidth(Math.min(ol.M(160.0f), ek5.a(l69Var.getText(), l69Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                j69 c = k69.f(xgc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(of6.M0(2131752640, null));
                l69Var.setMaxWidth(ol.M(208.0f));
                l69Var.setTextAlignment(2);
                l69Var.setGravity(3);
                l69Var.setText(ol.T2(of6.a0(null, null, 2131752642, str2)));
                l69Var.setPadding(ol.M(28.0f), 0, 0, 0);
                l69 l69Var2 = new l69(activity, (byte) 0);
                this.e = l69Var2;
                l69Var2.setMaxWidth(ol.M(208.0f));
                l69Var2.setTextAlignment(2);
                l69Var2.setGravity(3);
                l69Var2.setTextSize(1, 13.0f);
                l69Var2.setText(ol.T2(of6.M0(2131752641, null)));
                l69Var2.setPadding(ol.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, sye.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, sye.t(-2, -2, 49, 20, 0, 20, 6));
        addView(l69Var, sye.t(-2, -2, 49, i3, 0, i3, ((l69) this.e) == null ? 19 : 9));
        View view = (l69) this.e;
        if (view != null) {
            addView(view, sye.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(wtb.G6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), 1073741824));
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
        rtb rtbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                l69 l69Var = (l69) view;
                if (textView2 != null && l69Var != null) {
                    int i = wtb.Zc;
                    textView2.setTextColor(wtb.v0(i, rtbVar));
                    l69Var.setTextColor(wtb.v0(i, rtbVar));
                    l69 l69Var2 = (l69) textView;
                    if (l69Var2 != null) {
                        l69Var2.setTextColor(wtb.v0(i, rtbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = wtb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(wtb.v0(i2, rtbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(wtb.v0(i2, rtbVar));
                textView.setTextColor(wtb.p1(0.75f, wtb.v0(i2, rtbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public m69(Context context, uk9 uk9Var, rtb rtbVar) {
        super(context);
        this.b = rtbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, sye.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), sye.p(0, -2, 1.0f, 119));
        addView(textView2, sye.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(uk9Var.a);
        textView.setText(uk9Var.b);
        textView2.setText((CharSequence) uk9Var.c.get(0));
        updateColors();
    }
}
