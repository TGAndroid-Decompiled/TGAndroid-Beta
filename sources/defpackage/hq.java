package defpackage;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
public final class hq {
    public final TextView a;
    public final a55 b;

    public hq(TextView textView) {
        this.a = textView;
        ?? obj = new Object();
        obj.a = new k14(textView);
        this.b = obj;
    }

    public final void a(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, u99.i, i, 0);
        try {
            boolean z = true;
            if (obtainStyledAttributes.hasValue(14)) {
                z = obtainStyledAttributes.getBoolean(14, true);
            }
            obtainStyledAttributes.recycle();
            c(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(boolean z) {
        ((cte) this.b.a).b(z);
    }

    public final void c(boolean z) {
        ((cte) this.b.a).c(z);
    }
}
