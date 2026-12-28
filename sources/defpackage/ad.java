package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class ad extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final ImageView c;

    public ad(bd bdVar, Context context) {
        super(context);
        int i;
        setMinimumHeight(nm.M(55.0f));
        if (ki6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        int u0 = aje.u0(aje.y8, bdVar.d);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(u0);
        textView.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(i);
        int i2 = i | 48;
        addView(textView, nqh.d(-1, -2.0f, i2, 16.0f, 7.0f, 16.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        textView2.setTextSize(1, 12.0f);
        textView2.setTextColor(aje.q1(0.5f, u0));
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(i);
        addView(textView2, nqh.d(-1, -2.0f, i2, 16.0f, 30.0f, 16.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setImageResource(2131232413);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        addView(imageView, nqh.d(24, 24.0f, (ki6.a0 ? 3 : 5) | 16, 14.0f, 0.0f, 14.0f, 0.0f));
    }

    public static void b(TextView textView, int i) {
        int i2;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
        boolean z = ki6.a0;
        if (z) {
            i2 = marginLayoutParams.leftMargin;
        } else {
            i2 = marginLayoutParams.rightMargin;
        }
        if (i2 == i) {
            return;
        }
        if (z) {
            marginLayoutParams.leftMargin = i;
        } else {
            marginLayoutParams.rightMargin = i;
        }
        textView.requestLayout();
    }

    public final void a(x4d x4dVar, boolean z) {
        String str;
        int i;
        float f;
        String str2 = x4dVar.name;
        TextView textView = this.a;
        textView.setText(str2);
        if (!TextUtils.isEmpty(x4dVar.description)) {
            str = x4dVar.description;
        } else {
            str = x4dVar.id;
        }
        TextView textView2 = this.b;
        textView2.setText(str);
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        this.c.setVisibility(i);
        float f2 = 16.0f;
        if (z) {
            f = 44.0f;
        } else {
            f = 16.0f;
        }
        b(textView, nm.M(f));
        if (z) {
            f2 = 44.0f;
        }
        b(textView2, nm.M(f2));
    }
}
