package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class svc extends FrameLayout implements ssb {
    public final vsb a;
    public final ImageView b;
    public final TextView c;
    public final TextView d;

    public svc(Context context, vsb vsbVar) {
        super(context);
        this.a = vsbVar;
        setPadding(gl.M(36.0f), gl.M(8.0f), gl.M(36.0f), gl.M(8.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        addView(imageView, rxe.d(28, 28.0f, 51, 0.0f, 2.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        addView(linearLayout, rxe.d(-1, -2.0f, 55, 42.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        et2.s(textView, 1, 14.0f);
        TextView m = vo8.m(linearLayout, textView, rxe.t(-1, -2, 55, 0, 0, 0, 2), context);
        this.d = m;
        m.setTextSize(1, 14.0f);
        linearLayout.addView(m, rxe.t(-1, -2, 55, 0, 0, 0, 2));
        updateColors();
    }

    public final void a(int i, CharSequence charSequence, CharSequence charSequence2) {
        this.b.setImageResource(i);
        this.c.setText(charSequence);
        this.d.setText(charSequence2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(zsb.G6));
        hashSet.add(Integer.valueOf(zsb.z6));
    }

    @Override
    public final void updateColors() {
        int i = zsb.G6;
        vsb vsbVar = this.a;
        this.b.setColorFilter(new PorterDuffColorFilter(zsb.v0(i, vsbVar), PorterDuff.Mode.SRC_IN));
        this.c.setTextColor(zsb.v0(i, vsbVar));
        this.d.setTextColor(zsb.v0(zsb.z6, vsbVar));
    }
}
