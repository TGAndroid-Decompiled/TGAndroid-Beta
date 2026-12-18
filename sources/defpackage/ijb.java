package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ijb extends LinearLayout implements c6c {
    public final TextView[] a;
    public final TextView[] b;
    public final TextView[] c;

    public ijb(Context context, int i) {
        super(context);
        int i2 = i << 1;
        this.a = new TextView[i2];
        this.b = new TextView[i2];
        this.c = new TextView[i2];
        setOrientation(1);
        setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        for (int i3 = 0; i3 < i; i3++) {
            LinearLayout k = le9.k(context, 0);
            for (int i4 = 0; i4 < 2; i4++) {
                LinearLayout k2 = le9.k(context, 1);
                LinearLayout k3 = le9.k(context, 0);
                int i5 = (i3 << 1) + i4;
                this.a[i5] = new TextView(context);
                this.b[i5] = new TextView(context);
                this.c[i5] = new TextView(context);
                this.a[i5].setTypeface(cm.o());
                this.a[i5].setTextSize(1, 17.0f);
                this.c[i5].setTextSize(1, 13.0f);
                this.c[i5].setGravity(3);
                this.b[i5].setTextSize(1, 13.0f);
                this.b[i5].setPadding(cm.M(4.0f), 0, 0, 0);
                k3.addView(this.a[i5]);
                k3.addView(this.b[i5]);
                k2.addView(k3);
                k2.addView(this.c[i5]);
                k.addView(k2, zdf.l(1.0f, -1, -2));
            }
            addView(k, zdf.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 16.0f));
        }
    }

    public final void a(String str, int i, String str2, String str3) {
        this.a[i].setText(str);
        this.b[i].setText(str2);
        this.c[i].setText(str3);
        updateColors();
    }

    public void setData(kjb kjbVar) {
        int i;
        int i2;
        int i3;
        int i4;
        TextView[] textViewArr = this.a;
        textViewArr[0].setText(kjbVar.b);
        textViewArr[1].setText(kjbVar.f);
        textViewArr[2].setText(kjbVar.j);
        textViewArr[3].setText(kjbVar.n);
        TextView[] textViewArr2 = this.b;
        textViewArr2[0].setText(kjbVar.c);
        TextView textView = textViewArr2[0];
        if (kjbVar.d) {
            i = j6c.r6;
        } else {
            i = j6c.j7;
        }
        textView.setTag(Integer.valueOf(i));
        textViewArr2[1].setText(kjbVar.g);
        TextView textView2 = textViewArr2[1];
        if (kjbVar.h) {
            i2 = j6c.r6;
        } else {
            i2 = j6c.j7;
        }
        textView2.setTag(Integer.valueOf(i2));
        textViewArr2[2].setText(kjbVar.k);
        TextView textView3 = textViewArr2[2];
        if (kjbVar.l) {
            i3 = j6c.r6;
        } else {
            i3 = j6c.j7;
        }
        textView3.setTag(Integer.valueOf(i3));
        textViewArr2[3].setText(kjbVar.o);
        TextView textView4 = textViewArr2[3];
        if (kjbVar.p) {
            i4 = j6c.r6;
        } else {
            i4 = j6c.j7;
        }
        textView4.setTag(Integer.valueOf(i4));
        TextView[] textViewArr3 = this.c;
        textViewArr3[0].setText(kjbVar.a);
        textViewArr3[1].setText(kjbVar.e);
        textViewArr3[2].setText(kjbVar.i);
        textViewArr3[3].setText(kjbVar.m);
        updateColors();
    }

    @Override
    public final void updateColors() {
        TextView[] textViewArr;
        TextView[] textViewArr2;
        TextView[] textViewArr3 = this.a;
        if (textViewArr3 != null && (textViewArr = this.b) != null && (textViewArr2 = this.c) != null) {
            for (int i = 0; i < textViewArr3.length; i++) {
                TextView textView = textViewArr3[i];
                int i2 = j6c.A6;
                textView.setTextColor(j6c.v0(null, i2, false));
                textViewArr2[i].setTextColor(j6c.v0(null, j6c.t6, false));
                Integer num = (Integer) textViewArr[i].getTag();
                if (num != null) {
                    textViewArr[i].setTextColor(j6c.v0(null, num.intValue(), false));
                } else {
                    textViewArr[i].setTextColor(j6c.v0(null, i2, false));
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
