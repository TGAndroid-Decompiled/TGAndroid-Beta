package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
public final class be extends FrameLayout {
    public final TextView a;
    public final ImageView b;

    public be(Context context, wqb wqbVar) {
        super(context);
        int i;
        int i2 = brb.I5;
        Drawable f0 = brb.f0(brb.v0(i2, wqbVar), 2, -1);
        wrb M = asb.M(i2);
        setBackground(f0);
        asb.j(this, f0, null, M, wqbVar);
        setPadding(hm.L(23.0f), 0, hm.L(23.0f), 0);
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        asb.s(imageView, brb.J5, wqbVar, PorterDuff.Mode.MULTIPLY);
        if (nd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, dve.e(-2, 40, i | 16));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        asb.X(textView, brb.j5, wqbVar);
        textView.setTextSize(1, 16.0f);
        addView(textView, dve.e(-2, -2, (nd6.a0 ? 5 : 3) | 16));
    }

    public final void a(int i, CharSequence charSequence) {
        int L;
        int i2;
        TextView textView = this.a;
        textView.setText(charSequence);
        ImageView imageView = this.b;
        if (i != 0) {
            imageView.setImageResource(i);
            imageView.setVisibility(0);
            if (nd6.a0) {
                L = 0;
            } else {
                L = hm.L(56.0f);
            }
            if (nd6.a0) {
                i2 = hm.L(56.0f);
            } else {
                i2 = 0;
            }
            textView.setPadding(L, 0, i2, 0);
            return;
        }
        imageView.setVisibility(4);
        textView.setPadding(0, 0, 0, 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
    }

    public void setGravity(int i) {
        this.a.setGravity(i);
    }

    public void setTextColor(int i) {
        this.a.setTextColor(i);
    }
}
