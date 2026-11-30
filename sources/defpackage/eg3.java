package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class eg3 {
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
        fn2 fn2Var = (fn2) sparseArray.get(i);
        if (fn2Var == null) {
            fn2Var = new fn2(i, 0);
            fn2Var.a(pqb.Zl);
            sparseArray.put(i, fn2Var);
        }
        spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
