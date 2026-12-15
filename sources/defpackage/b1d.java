package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class b1d extends FrameLayout implements vxb {
    public final yxb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public b1d(Context context, yxb yxbVar) {
        super(context);
        this.a = yxbVar;
        setPadding(bm.M(36.0f), bm.M(8.0f), bm.M(36.0f), bm.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, h3f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, h3f.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        zu2.r(textView, 1, 14.0f);
        TextView m = ct8.m(linearLayout, textView, h3f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, h3f.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.t6));
    }

    @Override
    public final void updateColors() {
        int i = cyb.A6;
        yxb yxbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(cyb.u0(i, yxbVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(cyb.u0(i, yxbVar));
        this.d.setTextColor(cyb.u0(cyb.t6, yxbVar));
    }
}
