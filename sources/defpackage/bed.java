package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class bed extends FrameLayout implements e8c {
    public final h8c a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public bed(Context context, h8c h8cVar) {
        super(context);
        this.a = h8cVar;
        setPadding(cn.M(36.0f), cn.M(8.0f), cn.M(36.0f), cn.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, mgf.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, mgf.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        ax2.t(textView, 1, 14.0f);
        TextView l = dg9.l(linearLayout, textView, mgf.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = l;
        l.setTextSize(1, 14.0f);
        linearLayout.addView(l, mgf.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.t6));
    }

    @Override
    public final void updateColors() {
        int i = l8c.A6;
        h8c h8cVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(l8c.u0(i, h8cVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(l8c.u0(i, h8cVar));
        this.d.setTextColor(l8c.u0(l8c.t6, h8cVar));
    }
}
