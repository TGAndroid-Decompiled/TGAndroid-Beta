package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class hg3 {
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
        gn2 gn2Var = (gn2) sparseArray.get(i);
        if (gn2Var == null) {
            gn2Var = new gn2(i, 0);
            gn2Var.a(xrb.Zl);
            sparseArray.put(i, gn2Var);
        }
        spannableStringBuilder.setSpan(gn2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
