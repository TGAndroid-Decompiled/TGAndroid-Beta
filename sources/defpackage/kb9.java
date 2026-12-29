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
public final class kb9 extends LinearLayout implements rle {
    public final byte a = 0;
    public final ule b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public kb9(Activity activity, int i, long j, String str, ule uleVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = uleVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(nm.M(1.66f), 1.0f);
        textView.setGravity(17);
        r87 r87Var = new r87(activity, (byte) 5);
        this.d = r87Var;
        r87Var.setTextAlignment(4);
        r87Var.setGravity(17);
        r87Var.setTextSize(1, 12.0f);
        r87Var.setLineSpacing(nm.M(2.0f), 1.0f);
        r87Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        r87Var.setMaxWidth(nm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231616);
            textView.setText(fj6.M0(2131742207, null));
            r87Var.setText(fj6.M0(2131742208, null));
            r87Var.setMaxWidth(Math.min(nm.M(160.0f), an5.a(r87Var.getText(), r87Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231616);
            textView.setText(fj6.M0(2131752708, null));
            r87Var.setText(fj6.M0(2131752709, null));
            r87Var.setMaxWidth(Math.min(nm.M(160.0f), an5.a(r87Var.getText(), r87Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(fj6.M0(2131752776, null));
            r87Var.setText(fj6.M0(2131752777, null));
            r87Var.setMaxWidth(Math.min(nm.M(160.0f), an5.a(r87Var.getText(), r87Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231624);
                ib9 c = jb9.f(t9f.w0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(fj6.M0(2131752610, null));
                r87Var.setMaxWidth(nm.M(208.0f));
                r87Var.setTextAlignment(2);
                r87Var.setGravity(3);
                r87Var.setText(nm.X2(fj6.a0(null, null, 2131752612, str2)));
                r87Var.setPadding(nm.M(28.0f), 0, 0, 0);
                r87 r87Var2 = new r87(activity, (byte) 5);
                this.e = r87Var2;
                r87Var2.setMaxWidth(nm.M(208.0f));
                r87Var2.setTextAlignment(2);
                r87Var2.setGravity(3);
                r87Var2.setTextSize(1, 13.0f);
                r87Var2.setText(nm.X2(fj6.M0(2131752611, null)));
                r87Var2.setPadding(nm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, euh.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, euh.t(-2, -2, 49, 20, 0, 20, 6));
        addView(r87Var, euh.t(-2, -2, 49, i3, 0, i3, ((r87) this.e) == null ? 19 : 9));
        View view = (r87) this.e;
        if (view != null) {
            addView(view, euh.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(yle.A6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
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
        ule uleVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                r87 r87Var = (r87) view;
                if (textView2 != null && r87Var != null) {
                    int i = yle.Tc;
                    textView2.setTextColor(yle.u0(i, uleVar));
                    r87Var.setTextColor(yle.u0(i, uleVar));
                    r87 r87Var2 = (r87) textView;
                    if (r87Var2 != null) {
                        r87Var2.setTextColor(yle.u0(i, uleVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = yle.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(yle.u0(i2, uleVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(yle.u0(i2, uleVar));
                textView.setTextColor(yle.q1(0.75f, yle.u0(i2, uleVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public kb9(Context context, ep9 ep9Var, ule uleVar) {
        super(context);
        this.b = uleVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, euh.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, euh.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), euh.p(0, -2, 1.0f, 119));
        addView(textView2, euh.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(ep9Var.a);
        textView.setText(ep9Var.b);
        textView2.setText((CharSequence) ep9Var.c.get(0));
        updateColors();
    }
}
