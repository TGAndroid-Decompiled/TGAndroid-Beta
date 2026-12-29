package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class orf extends FrameLayout implements rle {
    public final ule a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public orf(Context context, ule uleVar) {
        super(context);
        this.a = uleVar;
        setPadding(nm.M(36.0f), nm.M(8.0f), nm.M(36.0f), nm.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, euh.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        eu2.t(textView, 1, 14.0f);
        TextView l = y69.l(linearLayout, textView, euh.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = l;
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, euh.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.t6));
    }

    @Override
    public final void updateColors() {
        int i = yle.A6;
        ule uleVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(yle.u0(i, uleVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(yle.u0(i, uleVar));
        this.d.setTextColor(yle.u0(yle.t6, uleVar));
    }
}
