package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class eua extends LinearLayout {
    public TextView a;
    public tj6 b;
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
        tj6 tj6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i == 0) {
            textView2.setText(uo6.a0(null, null, 2131752079, bxb.k(new StringBuilder("+"), cq7.w1(i2).b2(Long.valueOf(yuc.h(i2).n)).phone, an8.g())));
            String M0 = uo6.M0(2131752078, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf("**");
            int lastIndexOf = M0.lastIndexOf("**");
            if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                try {
                    spannableStringBuilder.setSpan(new csc(uo6.M0(2131752077, null), (v5c) null), indexOf, lastIndexOf - 2, 33);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
            tj6Var.setText(spannableStringBuilder);
            textView.setText(uo6.M0(2131752075, null));
            textView3.setVisibility(0);
            textView3.setText(uo6.M0(2131752076, null));
        } else if (i == 1) {
            textView2.setText(uo6.M0(2131742149, null));
            tj6Var.setText(uo6.M0(2131742148, null));
            textView.setText(uo6.M0(2131742146, null));
            textView3.setVisibility(0);
            textView3.setText(uo6.M0(2131742147, null));
        } else if (i == 2) {
            textView2.setText(uo6.M0(2131749185, null));
            tj6Var.setText(uo6.M0(2131749186, null));
            textView.setText(uo6.M0(2131749187, null));
            textView3.setVisibility(8);
        }
    }
}
