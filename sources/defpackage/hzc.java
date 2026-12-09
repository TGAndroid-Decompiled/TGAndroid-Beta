package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class hzc extends FrameLayout implements fwb {
    public final iwb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public hzc(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        setPadding(bm.M(36.0f), bm.M(8.0f), bm.M(36.0f), bm.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, k1f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, k1f.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        lu2.s(textView, 1, 14.0f);
        TextView m = js8.m(linearLayout, textView, k1f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, k1f.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.z6));
    }

    @Override
    public final void updateColors() {
        int i = nwb.G6;
        iwb iwbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(nwb.w0(i, iwbVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(nwb.w0(i, iwbVar));
        this.d.setTextColor(nwb.w0(nwb.z6, iwbVar));
    }
}
