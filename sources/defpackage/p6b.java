package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class p6b extends LinearLayout implements vsb {
    public final TextView[] a;
    public final TextView[] b;
    public final TextView[] c;

    public p6b(Context context, int i) {
        super(context);
        int i2 = i << 1;
        this.a = new TextView[i2];
        this.b = new TextView[i2];
        this.c = new TextView[i2];
        setOrientation(1);
        setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        for (int i3 = 0; i3 < i; i3++) {
            LinearLayout i4 = mm9.i(context, 0);
            for (int i5 = 0; i5 < 2; i5++) {
                LinearLayout i6 = mm9.i(context, 1);
                LinearLayout i7 = mm9.i(context, 0);
                int i8 = (i3 << 1) + i5;
                this.a[i8] = new TextView(context);
                this.b[i8] = new TextView(context);
                this.c[i8] = new TextView(context);
                this.a[i8].setTypeface(gl.o());
                this.a[i8].setTextSize(1, 17.0f);
                this.c[i8].setTextSize(1, 13.0f);
                this.c[i8].setGravity(3);
                this.b[i8].setTextSize(1, 13.0f);
                this.b[i8].setPadding(gl.M(4.0f), 0, 0, 0);
                i7.addView(this.a[i8]);
                i7.addView(this.b[i8]);
                i6.addView(i7);
                i6.addView(this.c[i8]);
                i4.addView(i6, uxe.l(1.0f, -1, -2));
            }
            addView(i4, uxe.d(-1, -2.0f, 0, 0.0f, 0.0f, 0.0f, 16.0f));
        }
    }

    public final void a(String str, int i, String str2, String str3) {
        this.a[i].setText(str);
        this.b[i].setText(str2);
        this.c[i].setText(str3);
        updateColors();
    }

    public void setData(r6b r6bVar) {
        int i;
        int i2;
        int i3;
        int i4;
        TextView[] textViewArr = this.a;
        textViewArr[0].setText(r6bVar.b);
        textViewArr[1].setText(r6bVar.f);
        textViewArr[2].setText(r6bVar.j);
        textViewArr[3].setText(r6bVar.n);
        TextView[] textViewArr2 = this.b;
        textViewArr2[0].setText(r6bVar.c);
        TextView textView = textViewArr2[0];
        if (r6bVar.d) {
            i = ctb.x6;
        } else {
            i = ctb.p7;
        }
        textView.setTag(Integer.valueOf(i));
        textViewArr2[1].setText(r6bVar.g);
        TextView textView2 = textViewArr2[1];
        if (r6bVar.h) {
            i2 = ctb.x6;
        } else {
            i2 = ctb.p7;
        }
        textView2.setTag(Integer.valueOf(i2));
        textViewArr2[2].setText(r6bVar.k);
        TextView textView3 = textViewArr2[2];
        if (r6bVar.l) {
            i3 = ctb.x6;
        } else {
            i3 = ctb.p7;
        }
        textView3.setTag(Integer.valueOf(i3));
        textViewArr2[3].setText(r6bVar.o);
        TextView textView4 = textViewArr2[3];
        if (r6bVar.p) {
            i4 = ctb.x6;
        } else {
            i4 = ctb.p7;
        }
        textView4.setTag(Integer.valueOf(i4));
        TextView[] textViewArr3 = this.c;
        textViewArr3[0].setText(r6bVar.a);
        textViewArr3[1].setText(r6bVar.e);
        textViewArr3[2].setText(r6bVar.i);
        textViewArr3[3].setText(r6bVar.m);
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
                int i2 = ctb.G6;
                textView.setTextColor(ctb.w0(null, i2, false));
                textViewArr2[i].setTextColor(ctb.w0(null, ctb.z6, false));
                Integer num = (Integer) textViewArr[i].getTag();
                if (num != null) {
                    textViewArr[i].setTextColor(ctb.w0(null, num.intValue(), false));
                } else {
                    textViewArr[i].setTextColor(ctb.w0(null, i2, false));
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
