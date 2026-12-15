package defpackage;

import android.view.View;
import android.widget.TextView;
public final class r7 {
    public final byte a;
    public byte b;
    public int c;
    public db9 d;
    public CharSequence e;
    public boolean f;
    public View g;
    public eq1 h;
    public byte i;
    public View j;
    public bq1 k;
    public byte l = 0;
    public byte m = 0;
    public Integer n;
    public Integer o;

    public r7(int i) {
        this.a = i;
    }

    public final void a(int i, int i2) {
        Integer num = this.n;
        if (num == null || this.o == null || num.intValue() != i || this.o.intValue() != i2) {
            this.n = Integer.valueOf(i);
            this.o = Integer.valueOf(i2);
            View view = this.j;
            if (view instanceof c8) {
                ((c8) view).d(i, i2);
            }
        }
    }

    public final void b(int i) {
        if (i != this.c) {
            this.c = i;
            View view = this.j;
            if (view instanceof c8) {
                ((c8) view).setIcon(i);
            }
        }
    }

    public final void c(bq1 bq1Var) {
        this.k = bq1Var;
        View view = this.j;
        if (view != null) {
            view.setOnClickListener(bq1Var);
        }
    }

    public final void d(CharSequence charSequence) {
        this.e = charSequence;
        View view = this.j;
        if (view instanceof c8) {
            ((c8) view).setText(charSequence);
        } else if (view instanceof TextView) {
            ((TextView) view).setText(charSequence);
        }
    }

    public final void e(int i) {
        this.l = i;
        View view = this.j;
        if (view != null) {
            view.setVisibility(i);
        }
    }
}
