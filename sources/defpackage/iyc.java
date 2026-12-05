package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class iyc extends FrameLayout implements evb {
    public final hvb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public iyc(Context context, hvb hvbVar) {
        super(context);
        this.a = hvbVar;
        setPadding(pl.M(36.0f), pl.M(8.0f), pl.M(36.0f), pl.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, j0f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, j0f.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        zt2.s(textView, 1, 14.0f);
        TextView m = xq8.m(linearLayout, textView, j0f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, j0f.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.z6));
    }

    @Override
    public final void updateColors() {
        int i = lvb.G6;
        hvb hvbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(lvb.v0(i, hvbVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(lvb.v0(i, hvbVar));
        this.d.setTextColor(lvb.v0(lvb.z6, hvbVar));
    }
}
