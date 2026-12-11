package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
public final class jb7 {
    public SpannableStringBuilder a;
    public int b;
    public Drawable c;
    public float d;
    public final int e;
    public final int f;
    public int g = -1;
    public int h = -1;
    public float i = 4.66f;

    public jb7(int i, int i2) {
        this.e = i;
        this.f = i2;
    }

    public final CharSequence a(Context context, ewb ewbVar) {
        int M;
        int M2;
        SpannableStringBuilder spannableStringBuilder = this.a;
        int i = this.f;
        if (spannableStringBuilder != null && this.c != null && am.p == this.d) {
            if (this.b != jwb.w0(i, ewbVar)) {
                Drawable drawable = this.c;
                int w0 = jwb.w0(i, ewbVar);
                this.b = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
            }
            return this.a;
        } else if (context == null) {
            return null;
        } else {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("v ");
            this.d = am.p;
            Drawable mutate = context.getResources().getDrawable(this.e).mutate();
            this.c = mutate;
            int w02 = jwb.w0(i, ewbVar);
            this.b = w02;
            mutate.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
            int i2 = this.g;
            if (i2 <= 0) {
                M = this.c.getIntrinsicWidth();
            } else {
                M = am.M(i2);
            }
            int i3 = this.h;
            if (i3 <= 0) {
                M2 = this.c.getIntrinsicHeight();
            } else {
                M2 = am.M(i3);
            }
            int M3 = am.M(this.i);
            this.c.setBounds(0, M3, M, M2 + M3);
            spannableStringBuilder2.setSpan(new ImageSpan(this.c, 2), 0, 1, 33);
            spannableStringBuilder2.setSpan(new vh3(am.M(2.0f)), 1, 2, 33);
            this.a = spannableStringBuilder2;
            return spannableStringBuilder2;
        }
    }
}
