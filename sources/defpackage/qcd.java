package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class qcd extends FrameLayout implements w6c {
    public final z6c a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public qcd(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        setPadding(cn.M(36.0f), cn.M(8.0f), cn.M(36.0f), cn.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, eff.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, eff.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        yw2.t(textView, 1, 14.0f);
        TextView l = hd9.l(linearLayout, textView, eff.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = l;
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, eff.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.t6));
    }

    @Override
    public final void updateColors() {
        int i = d7c.A6;
        z6c z6cVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(d7c.u0(i, z6cVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(d7c.u0(i, z6cVar));
        this.d.setTextColor(d7c.u0(d7c.t6, z6cVar));
    }
}
