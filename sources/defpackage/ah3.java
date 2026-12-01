package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class ah3 {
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
        zn2 zn2Var = (zn2) sparseArray.get(i);
        if (zn2Var == null) {
            zn2Var = new zn2(i, 0);
            zn2Var.a(ctb.Zl);
            sparseArray.put(i, zn2Var);
        }
        spannableStringBuilder.setSpan(zn2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
