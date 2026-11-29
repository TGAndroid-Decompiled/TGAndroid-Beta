package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class eh3 {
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
        do2 do2Var = (do2) sparseArray.get(i);
        if (do2Var == null) {
            do2Var = new do2(i, 0);
            do2Var.a(brb.Zl);
            sparseArray.put(i, do2Var);
        }
        spannableStringBuilder.setSpan(do2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
