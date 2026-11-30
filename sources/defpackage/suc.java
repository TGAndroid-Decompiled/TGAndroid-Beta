package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class suc extends FrameLayout implements qrb {
    public final trb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public suc(Context context, trb trbVar) {
        super(context);
        this.a = trbVar;
        setPadding(hl.M(36.0f), hl.M(8.0f), hl.M(36.0f), hl.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, rwe.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rwe.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        ls2.s(textView, 1, 14.0f);
        TextView m = tn8.m(linearLayout, textView, rwe.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, rwe.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.z6));
    }

    @Override
    public final void updateColors() {
        int i = xrb.G6;
        trb trbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(xrb.v0(i, trbVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(xrb.v0(i, trbVar));
        this.d.setTextColor(xrb.v0(xrb.z6, trbVar));
    }
}
