package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class pyc extends FrameLayout implements kvb {
    public final nvb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public pyc(Context context, nvb nvbVar) {
        super(context);
        this.a = nvbVar;
        setPadding(ul.M(36.0f), ul.M(8.0f), ul.M(36.0f), ul.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, n0f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, n0f.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        gu2.s(textView, 1, 14.0f);
        TextView m = er8.m(linearLayout, textView, n0f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, n0f.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.G6));
        hashSet.add(Integer.valueOf(svb.z6));
    }

    @Override
    public final void updateColors() {
        int i = svb.G6;
        nvb nvbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(svb.w0(i, nvbVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(svb.w0(i, nvbVar));
        this.d.setTextColor(svb.w0(svb.z6, nvbVar));
    }
}
