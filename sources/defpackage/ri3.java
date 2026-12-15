package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class ri3 {
    public static final SparseArray a = new SparseArray(6);

    public static SpannableStringBuilder a(int i, CharSequence charSequence, boolean z) {
        SpannableStringBuilder spannableStringBuilder;
        if (charSequence instanceof SpannableStringBuilder) {
            spannableStringBuilder = (SpannableStringBuilder) charSequence;
        } else {
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
        }
        if (z) {
            spannableStringBuilder.insert(0, (CharSequence) "* \u2068");
        } else {
            spannableStringBuilder.insert(0, (CharSequence) "* ");
        }
        SparseArray sparseArray = a;
        ip2 ip2Var = (ip2) sparseArray.get(i);
        if (ip2Var == null) {
            ip2Var = new ip2(i, 0);
            ip2Var.a(eyb.Rl);
            sparseArray.put(i, ip2Var);
        }
        spannableStringBuilder.setSpan(ip2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
