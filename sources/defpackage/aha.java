package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class aha extends LinearLayout {
    public TextView a;
    public t96 b;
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
        t96 t96Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i == 0) {
            textView2.setText(ue6.a0(null, null, 2131752113, ksb.l(new StringBuilder("+"), fg7.s1(i2).X1(Long.valueOf(yfc.h(i2).n)).phone, lb8.f())));
            String M0 = ue6.M0(2131752112, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf("**");
            int lastIndexOf = M0.lastIndexOf("**");
            if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                try {
                    spannableStringBuilder.setSpan(new gdc(ue6.M0(2131752111, null), (rrb) null), indexOf, lastIndexOf - 2, 33);
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
            t96Var.setText(spannableStringBuilder);
            textView.setText(ue6.M0(2131752109, null));
            textView3.setVisibility(0);
            textView3.setText(ue6.M0(2131752110, null));
        } else if (i == 1) {
            textView2.setText(ue6.M0(2131742353, null));
            t96Var.setText(ue6.M0(2131742352, null));
            textView.setText(ue6.M0(2131742350, null));
            textView3.setVisibility(0);
            textView3.setText(ue6.M0(2131742351, null));
        } else if (i == 2) {
            textView2.setText(ue6.M0(2131749289, null));
            t96Var.setText(ue6.M0(2131749290, null));
            textView.setText(ue6.M0(2131749291, null));
            textView3.setVisibility(8);
        }
    }
}
