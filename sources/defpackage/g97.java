package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
public final class g97 {
    public SpannableStringBuilder a;
    public int b;
    public Drawable c;
    public float d;
    public final int e;
    public final int f;
    public int g = -1;
    public int h = -1;
    public float i = 4.66f;

    public g97(int i, int i2) {
        this.e = i;
        this.f = i2;
    }

    public final CharSequence a(Context context, ysb ysbVar) {
        int M;
        int M2;
        SpannableStringBuilder spannableStringBuilder = this.a;
        int i = this.f;
        if (spannableStringBuilder != null && this.c != null && gl.p == this.d) {
            if (this.b != ctb.v0(i, ysbVar)) {
                Drawable drawable = this.c;
                int v0 = ctb.v0(i, ysbVar);
                this.b = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            return this.a;
        } else if (context == null) {
            return null;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("v ");
            this.d = gl.p;
            Drawable mutate = context.getResources().getDrawable(this.e).mutate();
            this.c = mutate;
            int v02 = ctb.v0(i, ysbVar);
            this.b = v02;
            mutate.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.SRC_IN));
            int i2 = this.g;
            if (i2 <= 0) {
                M = this.c.getIntrinsicWidth();
            } else {
                M = gl.M(i2);
            }
            int i3 = this.h;
            if (i3 <= 0) {
                M2 = this.c.getIntrinsicHeight();
            } else {
                M2 = gl.M(i3);
            }
            int M3 = gl.M(this.i);
            this.c.setBounds(0, M3, M, M2 + M3);
            spannableStringBuilder2.setSpan(new ImageSpan(this.c, 2), 0, 1, 33);
            spannableStringBuilder2.setSpan(new rg3(gl.M(2.0f)), 1, 2, 33);
            this.a = spannableStringBuilder2;
            return spannableStringBuilder2;
        }
    }
}
