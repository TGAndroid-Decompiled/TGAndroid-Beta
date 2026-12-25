package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class hm3 {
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
        nr2 nr2Var = (nr2) sparseArray.get(i);
        if (nr2Var == null) {
            nr2Var = new nr2(i, 0);
            nr2Var.a(d7c.Rl);
            sparseArray.put(i, nr2Var);
        }
        spannableStringBuilder.setSpan(nr2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
