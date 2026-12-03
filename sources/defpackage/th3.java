package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class th3 {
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
        mo2 mo2Var = (mo2) sparseArray.get(i);
        if (mo2Var == null) {
            mo2Var = new mo2(i, 0);
            mo2Var.a(wtb.Zl);
            sparseArray.put(i, mo2Var);
        }
        spannableStringBuilder.setSpan(mo2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
