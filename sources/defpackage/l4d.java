package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class l4d extends FrameLayout implements h0c {
    public final k0c a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public l4d(Context context, k0c k0cVar) {
        super(context);
        this.a = k0cVar;
        setPadding(bm.M(36.0f), bm.M(8.0f), bm.M(36.0f), bm.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, o6f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, o6f.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        xu2.r(textView, 1, 14.0f);
        TextView j = nu9.j(linearLayout, textView, o6f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = j;
        j.setTextSize(1, 14.0f);
        linearLayout.addView(j, o6f.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.t6));
    }

    @Override
    public final void updateColors() {
        int i = p0c.A6;
        k0c k0cVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(p0c.u0(i, k0cVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(p0c.u0(i, k0cVar));
        this.d.setTextColor(p0c.u0(p0c.t6, k0cVar));
    }
}
