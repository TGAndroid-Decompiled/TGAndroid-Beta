package defpackage;

import android.text.SpannableStringBuilder;
import android.util.SparseArray;
public abstract class fl3 {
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
        mq2 mq2Var = (mq2) sparseArray.get(i);
        if (mq2Var == null) {
            mq2Var = new mq2(i, 0);
            mq2Var.a(j6c.Rl);
            sparseArray.put(i, mq2Var);
        }
        spannableStringBuilder.setSpan(mq2Var, 0, 1, 33);
        if (z) {
            spannableStringBuilder.append((char) 8297);
        }
        return spannableStringBuilder;
    }
}
