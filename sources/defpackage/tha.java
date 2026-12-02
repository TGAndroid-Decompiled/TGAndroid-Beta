package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class tha extends LinearLayout {
    public TextView a;
    public na6 b;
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
        na6 na6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i == 0) {
            textView2.setText(pf6.a0(null, null, 2131752113, utb.k(new StringBuilder("+"), zg7.s1(i2).X1(Long.valueOf(ygc.h(i2).n)).phone, fc8.f())));
            String M0 = pf6.M0(2131752112, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf("**");
            int lastIndexOf = M0.lastIndexOf("**");
            if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                try {
                    spannableStringBuilder.setSpan(new gec(pf6.M0(2131752111, null), (psb) null), indexOf, lastIndexOf - 2, 33);
                } catch (Exception e) {
                    ve4.g(e, true);
                }
            }
            na6Var.setText(spannableStringBuilder);
            textView.setText(pf6.M0(2131752109, null));
            textView3.setVisibility(0);
            textView3.setText(pf6.M0(2131752110, null));
        } else if (i == 1) {
            textView2.setText(pf6.M0(2131742347, null));
            na6Var.setText(pf6.M0(2131742346, null));
            textView.setText(pf6.M0(2131742344, null));
            textView3.setVisibility(0);
            textView3.setText(pf6.M0(2131742345, null));
        } else if (i == 2) {
            textView2.setText(pf6.M0(2131749289, null));
            na6Var.setText(pf6.M0(2131749290, null));
            textView.setText(pf6.M0(2131749291, null));
            textView3.setVisibility(8);
        }
    }
}
