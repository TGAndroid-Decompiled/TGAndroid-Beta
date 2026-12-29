package defpackage;

import java.lang.Character;
import java.util.HashMap;
public final class o3f {
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();

    public static Character.UnicodeScript b(String str) {
        int intValue;
        HashMap hashMap = new HashMap();
        Character.UnicodeScript unicodeScript = null;
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            if (Character.isLetter(codePointAt)) {
                Character.UnicodeScript of = Character.UnicodeScript.of(codePointAt);
                if (of == Character.UnicodeScript.HIRAGANA || of == Character.UnicodeScript.KATAKANA || of == Character.UnicodeScript.HANGUL) {
                    of = Character.UnicodeScript.HAN;
                }
                Integer num = (Integer) hashMap.get(of);
                if (num == null) {
                    intValue = 0;
                } else {
                    intValue = num.intValue();
                }
                hashMap.put(of, Integer.valueOf(intValue + 1));
                if (unicodeScript == null || ((Integer) hashMap.get(of)).intValue() > ((Integer) hashMap.get(unicodeScript)).intValue()) {
                    unicodeScript = of;
                }
            }
            i += Character.charCount(codePointAt);
        }
        return unicodeScript;
    }

    public final boolean a(String str) {
        if (str != null) {
            int i = 0;
            int i2 = 0;
            for (n3f n3fVar : this.a.values()) {
                if (n3fVar.d) {
                    i2++;
                    if (str.equals(n3fVar.e)) {
                        i++;
                    }
                }
            }
            float f = i;
            float f2 = i2;
            if (f > Math.max(3.0f, 0.1f * f2) || f > f2 * 0.5f) {
                return true;
            }
        }
        return false;
    }
}
