package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class pi3 {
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
        gp2 gp2Var = (gp2) sparseArray.get(i);
        if (gp2Var == null) {
            gp2Var = new gp2(i, 0);
            gp2Var.a(p0c.Rl);
            sparseArray.put(i, gp2Var);
        }
        spannableStringBuilder.setSpan(gp2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
