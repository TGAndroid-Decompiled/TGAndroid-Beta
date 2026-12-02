package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class rwc extends FrameLayout implements ptb {
    public final stb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public rwc(Context context, stb stbVar) {
        super(context);
        this.a = stbVar;
        setPadding(ol.M(36.0f), ol.M(8.0f), ol.M(36.0f), ol.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, tye.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, tye.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        wt2.t(textView, 1, 14.0f);
        TextView m = op8.m(linearLayout, textView, tye.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, tye.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.z6));
    }

    @Override
    public final void updateColors() {
        int i = xtb.G6;
        stb stbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(xtb.v0(i, stbVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(xtb.v0(i, stbVar));
        this.d.setTextColor(xtb.v0(xtb.z6, stbVar));
    }
}
