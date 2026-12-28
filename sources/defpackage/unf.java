package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class unf extends FrameLayout implements tie {
    public final wie a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public unf(Context context, wie wieVar) {
        super(context);
        this.a = wieVar;
        setPadding(nm.M(36.0f), nm.M(8.0f), nm.M(36.0f), nm.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, nqh.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, nqh.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        du2.t(textView, 1, 14.0f);
        TextView l = g59.l(linearLayout, textView, nqh.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = l;
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, nqh.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.t6));
    }

    @Override
    public final void updateColors() {
        int i = aje.A6;
        wie wieVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(aje.u0(i, wieVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(aje.u0(i, wieVar));
        this.d.setTextColor(aje.u0(aje.t6, wieVar));
    }
}
