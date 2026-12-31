package defpackage;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public final class jp9 {
    public final urc a;
    public final IdentityHashMap b;
    public final int c;
    public final int d;

    public jp9(urc urcVar, IdentityHashMap identityHashMap, int i, int i2) {
        this.a = urcVar;
        this.b = identityHashMap;
        this.c = i;
        this.d = i2;
    }

    public static jp9 a(fp9 fp9Var, wr wrVar) {
        IdentityHashMap identityHashMap = new IdentityHashMap();
        zn9 zn9Var = (zn9) wrVar.c;
        SpannableStringBuilder o = fp9Var.o(zn9Var.a, zn9Var.b, identityHashMap);
        Spanned spanned = (Spanned) wrVar.d;
        int spanEnd = spanned.getSpanEnd(zn9Var);
        int i = wrVar.b;
        int i2 = spanEnd - i;
        if (o.length() == i2 && TextUtils.regionMatches(o, 0, spanned, i, i2)) {
            return new jp9(zn9Var.a, identityHashMap, o.length(), zn9Var.b);
        }
        qe4.d("RichQuote: laid out text doesn't match the formatted one");
        return null;
    }

    public final urc b(int i, int i2) {
        int max = Math.max(0, i);
        int i3 = this.c;
        int min = Math.min(i3, i2);
        if (max >= min) {
            return null;
        }
        urc urcVar = this.a;
        if (max == 0 && min == i3) {
            return urcVar;
        }
        return c(urcVar, max, min);
    }

    public final urc c(urc urcVar, int i, int i2) {
        int[] iArr;
        int i3;
        int i4;
        if (urcVar != null && (iArr = (int[]) this.b.get(urcVar)) != null && (i3 = iArr[0]) != (i4 = iArr[1]) && i4 > i && i3 < i2) {
            if (i > i3 || i4 > i2) {
                if (urcVar instanceof ssc) {
                    String str = ((ssc) urcVar).text_plain;
                    if (str != null && str.length() == i4 - i3) {
                        int max = Math.max(i, i3) - i3;
                        int min = Math.min(i2, i4) - i3;
                        if (max > 0 && max < str.length() && Character.isLowSurrogate(str.charAt(max))) {
                            max--;
                        }
                        if (min > 0 && min < str.length() && Character.isLowSurrogate(str.charAt(min))) {
                            min++;
                        }
                        ?? urcVar2 = new urc();
                        urcVar2.text_plain = str.substring(max, min);
                        return urcVar2;
                    }
                } else if (urcVar instanceof dsc) {
                    ArrayList<urc> arrayList = new ArrayList<>();
                    ArrayList<urc> arrayList2 = urcVar.texts;
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        urc urcVar3 = arrayList2.get(i5);
                        i5++;
                        urc c = c(urcVar3, i, i2);
                        if (c != null) {
                            arrayList.add(c);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        if (arrayList.size() == 1) {
                            return arrayList.get(0);
                        }
                        urc urcVar4 = new urc();
                        urcVar4.texts = arrayList;
                        return urcVar4;
                    }
                } else {
                    if (!(urcVar instanceof osc) && !(urcVar instanceof esc) && !(urcVar instanceof fsc) && !(urcVar instanceof gsc) && !(urcVar instanceof TL_iv.textButton)) {
                        urc urcVar5 = urcVar.text;
                        if (urcVar5 != null) {
                            urc c2 = c(urcVar5, i, i2);
                            if (c2 != null) {
                                try {
                                    urcVar = (urc) TLObject.deepCopy(urcVar, new gp9((byte) 0));
                                } catch (Exception e) {
                                    qe4.g(e, true);
                                    urcVar = null;
                                }
                                if (urcVar != null) {
                                    urcVar.text = c2;
                                }
                            }
                        }
                    }
                    return urcVar;
                }
            }
            return urcVar;
        }
        return null;
    }
}
