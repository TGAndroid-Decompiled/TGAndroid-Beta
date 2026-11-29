package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class rtc extends FrameLayout implements tqb {
    public final wqb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public rtc(Context context, wqb wqbVar) {
        super(context);
        this.a = wqbVar;
        setPadding(hm.L(36.0f), hm.L(8.0f), hm.L(36.0f), hm.L(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, dve.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, dve.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        ht2.t(textView, 1, 14.0f);
        TextView m = um8.m(linearLayout, textView, dve.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, dve.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
        hashSet.add(Integer.valueOf(brb.z6));
    }

    @Override
    public final void updateColors() {
        int i = brb.G6;
        wqb wqbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(brb.v0(i, wqbVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(brb.v0(i, wqbVar));
        this.d.setTextColor(brb.v0(brb.z6, wqbVar));
    }
}
