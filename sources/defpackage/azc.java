package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class azc extends FrameLayout implements bwb {
    public final ewb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public azc(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        setPadding(am.M(36.0f), am.M(8.0f), am.M(36.0f), am.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, b1f.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, b1f.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        ku2.s(textView, 1, 14.0f);
        TextView m = zr8.m(linearLayout, textView, b1f.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, b1f.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.z6));
    }

    @Override
    public final void updateColors() {
        int i = jwb.G6;
        ewb ewbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(jwb.w0(i, ewbVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(jwb.w0(i, ewbVar));
        this.d.setTextColor(jwb.w0(jwb.z6, ewbVar));
    }
}
