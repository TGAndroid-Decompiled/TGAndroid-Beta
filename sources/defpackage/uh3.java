package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class uh3 {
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
        no2 no2Var = (no2) sparseArray.get(i);
        if (no2Var == null) {
            no2Var = new no2(i, 0);
            no2Var.a(wtb.Zl);
            sparseArray.put(i, no2Var);
        }
        spannableStringBuilder.setSpan(no2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
