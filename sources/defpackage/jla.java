package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class jla extends LinearLayout {
    public TextView a;
    public dd6 b;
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
        dd6 dd6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i == 0) {
            textView2.setText(fi6.a0(null, null, 2131752115, c4c.k(new StringBuilder("+"), ij7.s1(i2).X1(Long.valueOf(wkc.h(i2).n)).phone, sf8.g())));
            String M0 = fi6.M0(2131752114, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf("**");
            int lastIndexOf = M0.lastIndexOf("**");
            if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                try {
                    spannableStringBuilder.setSpan(new dic(fi6.M0(2131752113, null), (owb) null), indexOf, lastIndexOf - 2, 33);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            dd6Var.setText(spannableStringBuilder);
            textView.setText(fi6.M0(2131752111, null));
            textView3.setVisibility(0);
            textView3.setText(fi6.M0(2131752112, null));
        } else if (i == 1) {
            textView2.setText(fi6.M0(2131742260, null));
            dd6Var.setText(fi6.M0(2131742259, null));
            textView.setText(fi6.M0(2131742257, null));
            textView3.setVisibility(0);
            textView3.setText(fi6.M0(2131742258, null));
        } else if (i == 2) {
            textView2.setText(fi6.M0(2131749264, null));
            dd6Var.setText(fi6.M0(2131749265, null));
            textView.setText(fi6.M0(2131749266, null));
            textView3.setVisibility(8);
        }
    }
}
