package defpackage;

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
public abstract class nta extends LinearLayout {
    public TextView a;
    public mi6 b;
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
        mi6 mi6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i == 0) {
            textView2.setText(on6.a0(null, null, 2131752115, cyb.i(new StringBuilder("+"), ep7.s1(i2).X1(Long.valueOf(ztc.h(i2).n)).phone, om8.g())));
            String M0 = on6.M0(2131752114, null);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
            int indexOf = M0.indexOf("**");
            int lastIndexOf = M0.lastIndexOf("**");
            if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
                spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
                spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
                try {
                    spannableStringBuilder.setSpan(new drc(on6.M0(2131752113, null), (a5c) null), indexOf, lastIndexOf - 2, 33);
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
            mi6Var.setText(spannableStringBuilder);
            textView.setText(on6.M0(2131752111, null));
            textView3.setVisibility(0);
            textView3.setText(on6.M0(2131752112, null));
        } else if (i == 1) {
            textView2.setText(on6.M0(2131742222, null));
            mi6Var.setText(on6.M0(2131742221, null));
            textView.setText(on6.M0(2131742219, null));
            textView3.setVisibility(0);
            textView3.setText(on6.M0(2131742220, null));
        } else if (i == 2) {
            textView2.setText(on6.M0(2131749228, null));
            mi6Var.setText(on6.M0(2131749229, null));
            textView.setText(on6.M0(2131749230, null));
            textView3.setVisibility(8);
        }
    }
}
