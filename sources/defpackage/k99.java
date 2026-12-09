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
public final class k99 extends LinearLayout implements fwb {
    public final byte a = 0;
    public final iwb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public k99(Activity activity, int i, long j, String str, iwb iwbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = iwbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(bm.M(1.66f), 1.0f);
        textView.setGravity(17);
        j99 j99Var = new j99(activity, (byte) 0);
        this.d = j99Var;
        j99Var.setTextAlignment(4);
        j99Var.setGravity(17);
        j99Var.setTextSize(1, 12.0f);
        j99Var.setLineSpacing(bm.M(2.0f), 1.0f);
        j99Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        j99Var.setMaxWidth(bm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(kh6.M0(2131742387, null));
            j99Var.setText(kh6.M0(2131742388, null));
            j99Var.setMaxWidth(Math.min(bm.M(160.0f), yl5.a(j99Var.getText(), j99Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(kh6.M0(2131752739, null));
            j99Var.setText(kh6.M0(2131752740, null));
            j99Var.setMaxWidth(Math.min(bm.M(160.0f), yl5.a(j99Var.getText(), j99Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(kh6.M0(2131752807, null));
            j99Var.setText(kh6.M0(2131752808, null));
            j99Var.setMaxWidth(Math.min(bm.M(160.0f), yl5.a(j99Var.getText(), j99Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                h99 c = i99.f(njc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(kh6.M0(2131752641, null));
                j99Var.setMaxWidth(bm.M(208.0f));
                j99Var.setTextAlignment(2);
                j99Var.setGravity(3);
                j99Var.setText(bm.V2(kh6.a0(null, null, 2131752643, str2)));
                j99Var.setPadding(bm.M(28.0f), 0, 0, 0);
                j99 j99Var2 = new j99(activity, (byte) 0);
                this.e = j99Var2;
                j99Var2.setMaxWidth(bm.M(208.0f));
                j99Var2.setTextAlignment(2);
                j99Var2.setGravity(3);
                j99Var2.setTextSize(1, 13.0f);
                j99Var2.setText(bm.V2(kh6.M0(2131752642, null)));
                j99Var2.setPadding(bm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, k1f.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, k1f.t(-2, -2, 49, 20, 0, 20, 6));
        addView(j99Var, k1f.t(-2, -2, 49, i3, 0, i3, ((j99) this.e) == null ? 19 : 9));
        View view = (j99) this.e;
        if (view != null) {
            addView(view, k1f.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(nwb.G6));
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
        iwb iwbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                j99 j99Var = (j99) view;
                if (textView2 != null && j99Var != null) {
                    int i = nwb.Zc;
                    textView2.setTextColor(nwb.w0(i, iwbVar));
                    j99Var.setTextColor(nwb.w0(i, iwbVar));
                    j99 j99Var2 = (j99) textView;
                    if (j99Var2 != null) {
                        j99Var2.setTextColor(nwb.w0(i, iwbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = nwb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(nwb.w0(i2, iwbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(nwb.w0(i2, iwbVar));
                textView.setTextColor(nwb.r1(0.75f, nwb.w0(i2, iwbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public k99(Context context, gn9 gn9Var, iwb iwbVar) {
        super(context);
        this.b = iwbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, k1f.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, k1f.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), k1f.p(0, -2, 1.0f, 119));
        addView(textView2, k1f.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(gn9Var.a);
        textView.setText(gn9Var.b);
        textView2.setText((CharSequence) gn9Var.c.get(0));
        updateColors();
    }
}
