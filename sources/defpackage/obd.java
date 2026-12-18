package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class obd extends FrameLayout implements c6c {
    public final f6c a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public obd(Context context, f6c f6cVar) {
        super(context);
        this.a = f6cVar;
        setPadding(cm.M(36.0f), cm.M(8.0f), cm.M(36.0f), cm.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, zdf.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, zdf.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        xv2.t(textView, 1, 14.0f);
        TextView m = wz8.m(linearLayout, textView, zdf.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, zdf.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.A6));
        hashSet.add(Integer.valueOf(j6c.t6));
    }

    @Override
    public final void updateColors() {
        int i = j6c.A6;
        f6c f6cVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(j6c.u0(i, f6cVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(j6c.u0(i, f6cVar));
        this.d.setTextColor(j6c.u0(j6c.t6, f6cVar));
    }
}
