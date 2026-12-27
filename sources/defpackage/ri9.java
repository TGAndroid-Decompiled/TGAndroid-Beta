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
public final class ri9 extends LinearLayout implements hrd {
    public final byte a = 0;
    public final krd b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public ri9(Activity activity, int i, long j, String str, krd krdVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = krdVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(an.M(1.66f), 1.0f);
        textView.setGravity(17);
        qi9 qi9Var = new qi9(activity, (byte) 0);
        this.d = qi9Var;
        qi9Var.setTextAlignment(4);
        qi9Var.setGravity(17);
        qi9Var.setTextSize(1, 12.0f);
        qi9Var.setLineSpacing(an.M(2.0f), 1.0f);
        qi9Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        qi9Var.setMaxWidth(an.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231616);
            textView.setText(qo6.M0(2131742242, null));
            qi9Var.setText(qo6.M0(2131742243, null));
            qi9Var.setMaxWidth(Math.min(an.M(160.0f), ns5.a(qi9Var.getText(), qi9Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231616);
            textView.setText(qo6.M0(2131752708, null));
            qi9Var.setText(qo6.M0(2131752709, null));
            qi9Var.setMaxWidth(Math.min(an.M(160.0f), ns5.a(qi9Var.getText(), qi9Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(qo6.M0(2131752776, null));
            qi9Var.setText(qo6.M0(2131752777, null));
            qi9Var.setMaxWidth(Math.min(an.M(160.0f), ns5.a(qi9Var.getText(), qi9Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231624);
                oi9 c = pi9.f(mfe.w0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(qo6.M0(2131752610, null));
                qi9Var.setMaxWidth(an.M(208.0f));
                qi9Var.setTextAlignment(2);
                qi9Var.setGravity(3);
                qi9Var.setText(an.X2(qo6.a0(null, null, 2131752612, str2)));
                qi9Var.setPadding(an.M(28.0f), 0, 0, 0);
                qi9 qi9Var2 = new qi9(activity, (byte) 0);
                this.e = qi9Var2;
                qi9Var2.setMaxWidth(an.M(208.0f));
                qi9Var2.setTextAlignment(2);
                qi9Var2.setGravity(3);
                qi9Var2.setTextSize(1, 13.0f);
                qi9Var2.setText(an.X2(qo6.M0(2131752611, null)));
                qi9Var2.setPadding(an.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, tzg.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, tzg.t(-2, -2, 49, 20, 0, 20, 6));
        addView(qi9Var, tzg.t(-2, -2, 49, i3, 0, i3, ((qi9) this.e) == null ? 19 : 9));
        View view = (qi9) this.e;
        if (view != null) {
            addView(view, tzg.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(ord.A6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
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
        krd krdVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                qi9 qi9Var = (qi9) view;
                if (textView2 != null && qi9Var != null) {
                    int i = ord.Tc;
                    textView2.setTextColor(ord.u0(i, krdVar));
                    qi9Var.setTextColor(ord.u0(i, krdVar));
                    qi9 qi9Var2 = (qi9) textView;
                    if (qi9Var2 != null) {
                        qi9Var2.setTextColor(ord.u0(i, krdVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = ord.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(ord.u0(i2, krdVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(ord.u0(i2, krdVar));
                textView.setTextColor(ord.q1(0.75f, ord.u0(i2, krdVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public ri9(Context context, qw9 qw9Var, krd krdVar) {
        super(context);
        this.b = krdVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, tzg.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, tzg.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), tzg.p(0, -2, 1.0f, 119));
        addView(textView2, tzg.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(qw9Var.a);
        textView.setText(qw9Var.b);
        textView2.setText((CharSequence) qw9Var.c.get(0));
        updateColors();
    }
}
