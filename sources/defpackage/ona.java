package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class ona extends LinearLayout {
    public TextView a;
    public ud6 b;
    public TextView c;
    public TextView d;
    public int e;
    public int f;

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setType(int i) {
        int i2 = this.f;
        TextView textView = this.c;
        ud6 ud6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i == 0) {
            textView2.setText(wi6.a0(null, null, 2131752112, m0c.k(new StringBuilder("+"), pk7.u1(i2).Z1(Long.valueOf(znc.h(i2).n)).phone, mh8.g())));
            String M0 = wi6.M0(2131752111, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf("**");
            int lastIndexOf = M0.lastIndexOf("**");
            if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                try {
                    spannableStringBuilder.setSpan(new clc(wi6.M0(2131752110, null), (gzb) null), indexOf, lastIndexOf - 2, 33);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            ud6Var.setText(spannableStringBuilder);
            textView.setText(wi6.M0(2131752108, null));
            textView3.setVisibility(0);
            textView3.setText(wi6.M0(2131752109, null));
        } else if (i == 1) {
            textView2.setText(wi6.M0(2131742177, null));
            ud6Var.setText(wi6.M0(2131742176, null));
            textView.setText(wi6.M0(2131742174, null));
            textView3.setVisibility(0);
            textView3.setText(wi6.M0(2131742175, null));
        } else if (i == 2) {
            textView2.setText(wi6.M0(2131749215, null));
            ud6Var.setText(wi6.M0(2131749216, null));
            textView.setText(wi6.M0(2131749217, null));
            textView3.setVisibility(8);
        }
    }
}
