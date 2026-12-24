package defpackage;

import java.util.List;
import java.util.Map;
public abstract class r3e {
    public static final String a(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (Character.isUpperCase(charAt)) {
                sb.append("_");
            }
            sb.append(Character.toLowerCase(charAt));
        }
        return sb.toString();
    }

    public static final void b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            for (Object obj2 : (List) obj) {
                b(sb, i, str, obj2);
            }
        } else if (obj instanceof Map) {
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                b(sb, i, str, entry);
            }
        } else {
            sb.append('\n');
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                sb.append(' ');
            }
            sb.append(str);
            if (obj instanceof String) {
                sb.append(": \"");
                u1f u1fVar = u1f.c;
                sb.append(ymf.a(new u1f(((String) obj).getBytes(j7f.a))));
                sb.append('\"');
            } else if (obj instanceof u1f) {
                sb.append(": \"");
                sb.append(ymf.a((u1f) obj));
                sb.append('\"');
            } else if (obj instanceof q6f) {
                sb.append(" {");
                c((q6f) obj, sb, i + 2);
                sb.append("\n");
                while (i2 < i) {
                    sb.append(' ');
                    i2++;
                }
                sb.append("}");
            } else if (obj instanceof Map.Entry) {
                sb.append(" {");
                Map.Entry entry2 = (Map.Entry) obj;
                int i4 = i + 2;
                b(sb, i4, "key", entry2.getKey());
                b(sb, i4, "value", entry2.getValue());
                sb.append("\n");
                while (i2 < i) {
                    sb.append(' ');
                    i2++;
                }
                sb.append("}");
            } else {
                sb.append(": ");
                sb.append(obj.toString());
            }
        }
    }

    public static void c(defpackage.q6f r13, java.lang.StringBuilder r14, int r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r3e.c(q6f, java.lang.StringBuilder, int):void");
    }
}
