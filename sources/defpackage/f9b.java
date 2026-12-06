package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class f9b extends LinearLayout implements kvb {
    public final TextView[] a;
    public final TextView[] b;
    public final TextView[] c;

    public f9b(Context context, int i) {
        super(context);
        int i2 = i << 1;
        this.a = new TextView[i2];
        this.b = new TextView[i2];
        this.c = new TextView[i2];
        setOrientation(1);
        setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        for (int i3 = 0; i3 < i; i3++) {
            LinearLayout j = to9.j(context, 0);
            for (int i4 = 0; i4 < 2; i4++) {
                LinearLayout j2 = to9.j(context, 1);
                LinearLayout j3 = to9.j(context, 0);
                int i5 = (i3 << 1) + i4;
                this.a[i5] = new TextView(context);
                this.b[i5] = new TextView(context);
                this.c[i5] = new TextView(context);
                this.a[i5].setTypeface(ul.o());
                this.a[i5].setTextSize(1, 17.0f);
                this.c[i5].setTextSize(1, 13.0f);
                this.c[i5].setGravity(3);
                this.b[i5].setTextSize(1, 13.0f);
                this.b[i5].setPadding(ul.M(4.0f), 0, 0, 0);
                j3.addView(this.a[i5]);
                j3.addView(this.b[i5]);
                j2.addView(j3);
                j2.addView(this.c[i5]);
                j.addView(j2, n0f.l(1.0f, -1, -2));
            }
            addView(j, n0f.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 16.0f));
        }
    }

    public final void a(String str, int i, String str2, String str3) {
        this.a[i].setText(str);
        this.b[i].setText(str2);
        this.c[i].setText(str3);
        updateColors();
    }

    public void setData(h9b h9bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        TextView[] textViewArr = this.a;
        textViewArr[0].setText(h9bVar.b);
        textViewArr[1].setText(h9bVar.f);
        textViewArr[2].setText(h9bVar.j);
        textViewArr[3].setText(h9bVar.n);
        TextView[] textViewArr2 = this.b;
        textViewArr2[0].setText(h9bVar.c);
        TextView textView = textViewArr2[0];
        if (h9bVar.d) {
            i = svb.x6;
        } else {
            i = svb.p7;
        }
        textView.setTag(Integer.valueOf(i));
        textViewArr2[1].setText(h9bVar.g);
        TextView textView2 = textViewArr2[1];
        if (h9bVar.h) {
            i2 = svb.x6;
        } else {
            i2 = svb.p7;
        }
        textView2.setTag(Integer.valueOf(i2));
        textViewArr2[2].setText(h9bVar.k);
        TextView textView3 = textViewArr2[2];
        if (h9bVar.l) {
            i3 = svb.x6;
        } else {
            i3 = svb.p7;
        }
        textView3.setTag(Integer.valueOf(i3));
        textViewArr2[3].setText(h9bVar.o);
        TextView textView4 = textViewArr2[3];
        if (h9bVar.p) {
            i4 = svb.x6;
        } else {
            i4 = svb.p7;
        }
        textView4.setTag(Integer.valueOf(i4));
        TextView[] textViewArr3 = this.c;
        textViewArr3[0].setText(h9bVar.a);
        textViewArr3[1].setText(h9bVar.e);
        textViewArr3[2].setText(h9bVar.i);
        textViewArr3[3].setText(h9bVar.m);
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
                int i2 = svb.G6;
                textView.setTextColor(svb.x0(null, i2, false));
                textViewArr2[i].setTextColor(svb.x0(null, svb.z6, false));
                Integer num = (Integer) textViewArr[i].getTag();
                if (num != null) {
                    textViewArr[i].setTextColor(svb.x0(null, num.intValue(), false));
                } else {
                    textViewArr[i].setTextColor(svb.x0(null, i2, false));
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
