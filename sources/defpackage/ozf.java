package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ozf extends FrameLayout implements tue {
    public final wue a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public ozf(Context context, wue wueVar) {
        super(context);
        this.a = wueVar;
        setPadding(pm.M(36.0f), pm.M(8.0f), pm.M(36.0f), pm.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, g2i.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, g2i.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        os2.t(textView, 1, 14.0f);
        TextView l = dd8.l(linearLayout, textView, g2i.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = l;
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, g2i.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.t6));
    }

    @Override
    public final void updateColors() {
        int i = ave.A6;
        wue wueVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(ave.u0(i, wueVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(ave.u0(i, wueVar));
        this.d.setTextColor(ave.u0(ave.t6, wueVar));
    }
}
