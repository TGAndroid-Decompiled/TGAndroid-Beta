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
public final class f89 extends LinearLayout implements kvb {
    public final byte a = 0;
    public final nvb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public f89(Activity activity, int i, long j, String str, nvb nvbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = nvbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ul.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(ul.M(1.66f), 1.0f);
        textView.setGravity(17);
        e89 e89Var = new e89(activity, (byte) 0);
        this.d = e89Var;
        e89Var.setTextAlignment(4);
        e89Var.setGravity(17);
        e89Var.setTextSize(1, 12.0f);
        e89Var.setLineSpacing(ul.M(2.0f), 1.0f);
        e89Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        e89Var.setMaxWidth(ul.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(fg6.M0(2131742396, null));
            e89Var.setText(fg6.M0(2131742397, null));
            e89Var.setMaxWidth(Math.min(ul.M(160.0f), uk5.a(e89Var.getText(), e89Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(fg6.M0(2131752739, null));
            e89Var.setText(fg6.M0(2131752740, null));
            e89Var.setMaxWidth(Math.min(ul.M(160.0f), uk5.a(e89Var.getText(), e89Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(fg6.M0(2131752807, null));
            e89Var.setText(fg6.M0(2131752808, null));
            e89Var.setMaxWidth(Math.min(ul.M(160.0f), uk5.a(e89Var.getText(), e89Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                c89 c = d89.f(uic.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(fg6.M0(2131752641, null));
                e89Var.setMaxWidth(ul.M(208.0f));
                e89Var.setTextAlignment(2);
                e89Var.setGravity(3);
                e89Var.setText(ul.U2(fg6.a0(null, null, 2131752643, str2)));
                e89Var.setPadding(ul.M(28.0f), 0, 0, 0);
                e89 e89Var2 = new e89(activity, (byte) 0);
                this.e = e89Var2;
                e89Var2.setMaxWidth(ul.M(208.0f));
                e89Var2.setTextAlignment(2);
                e89Var2.setGravity(3);
                e89Var2.setTextSize(1, 13.0f);
                e89Var2.setText(ul.U2(fg6.M0(2131752642, null)));
                e89Var2.setPadding(ul.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, n0f.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, n0f.t(-2, -2, 49, 20, 0, 20, 6));
        addView(e89Var, n0f.t(-2, -2, 49, i3, 0, i3, ((e89) this.e) == null ? 19 : 9));
        View view = (e89) this.e;
        if (view != null) {
            addView(view, n0f.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(svb.G6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(48.0f), 1073741824));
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
        nvb nvbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                e89 e89Var = (e89) view;
                if (textView2 != null && e89Var != null) {
                    int i = svb.Zc;
                    textView2.setTextColor(svb.w0(i, nvbVar));
                    e89Var.setTextColor(svb.w0(i, nvbVar));
                    e89 e89Var2 = (e89) textView;
                    if (e89Var2 != null) {
                        e89Var2.setTextColor(svb.w0(i, nvbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = svb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(svb.w0(i2, nvbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(svb.w0(i2, nvbVar));
                textView.setTextColor(svb.r1(0.75f, svb.w0(i2, nvbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public f89(Context context, mm9 mm9Var, nvb nvbVar) {
        super(context);
        this.b = nvbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, n0f.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, n0f.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), n0f.p(0, -2, 1.0f, 119));
        addView(textView2, n0f.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(mm9Var.a);
        textView.setText(mm9Var.b);
        textView2.setText((CharSequence) mm9Var.c.get(0));
        updateColors();
    }
}
