package defpackage;

import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
public abstract class t26 {
    public static final Pattern a = Pattern.compile("(?:\\b[a-zA-Z][a-zA-Z0-9+.\\-]*://|\\bwww\\.)\\S+|(?<![\\p{L}\\p{N}_])@[a-zA-Z0-9_]+");

    public static void a(String str, s26 s26Var, r26 r26Var) {
        b(str, s26Var, r26Var, false);
    }

    public static void b(String str, s26 s26Var, r26 r26Var, boolean z) {
        if (z) {
            try {
                xj7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, s26Var, r26Var, true);
                    return;
                }
                r26Var.m(e);
                qe4.g(e, false);
                return;
            } catch (Exception e2) {
                r26Var.m(e2);
                qe4.g(e2, true);
                return;
            } catch (Throwable th) {
                r26Var.m(null);
                qe4.g(th, false);
                return;
            }
        }
        b2i.a().d(str).addOnSuccessListener(new dz4(s26Var, (byte) 24)).addOnFailureListener(new dz4(r26Var, (byte) 25));
    }

    public static void c(String str, sv3 sv3Var, ne6 ne6Var, boolean z) {
        Exception exc;
        if (z) {
            try {
                xj7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    c(str, sv3Var, ne6Var, true);
                    return;
                }
                ne6Var.m(e);
                qe4.g(e, false);
                return;
            } catch (Throwable th) {
                if (th instanceof Exception) {
                    exc = th;
                } else {
                    exc = null;
                }
                ne6Var.m(exc);
                qe4.g(th, false);
                return;
            }
        }
        b2i.a().e(str).addOnSuccessListener(new dz4(sv3Var, (byte) 26)).addOnFailureListener(new dz4(ne6Var, (byte) 27));
    }

    public static String d(String str, ArrayList arrayList) {
        boolean z;
        boolean z2;
        int i;
        if (str != null && !str.isEmpty()) {
            StringBuilder sb = new StringBuilder(str);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    fec fecVar = (fec) arrayList.get(i2);
                    if ((fecVar instanceof ffc) || (fecVar instanceof vec) || (fecVar instanceof rec) || (fecVar instanceof xec) || (fecVar instanceof kec) || (fecVar instanceof lec) || (fecVar instanceof hec) || (fecVar instanceof nec)) {
                        int min = Math.min(sb.length(), fecVar.offset + fecVar.length);
                        for (int max = Math.max(0, fecVar.offset); max < min; max++) {
                            sb.setCharAt(max, ' ');
                        }
                    }
                }
            }
            String replaceAll = a.matcher(sb).replaceAll(" ");
            StringBuilder sb2 = new StringBuilder(replaceAll.length());
            int i3 = 0;
            boolean z3 = false;
            while (i3 < replaceAll.length()) {
                int codePointAt = replaceAll.codePointAt(i3);
                int charCount = Character.charCount(codePointAt);
                int type = Character.getType(codePointAt);
                if (type != 6 && type != 8) {
                    z = false;
                } else {
                    z = true;
                }
                if (codePointAt != 39 && codePointAt != 8217 && codePointAt != 700 && codePointAt != 45 && codePointAt != 8204 && codePointAt != 8205) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (Character.isLetter(codePointAt) && codePointAt != 8505 && codePointAt != 700) {
                    if (!z3 && sb2.length() > 0) {
                        sb2.append(' ');
                    }
                    sb2.appendCodePoint(codePointAt);
                    z3 = true;
                } else if (z3 && (z || (z2 && (i = i3 + charCount) < replaceAll.length() && Character.isLetter(replaceAll.codePointAt(i))))) {
                    sb2.appendCodePoint(codePointAt);
                } else {
                    z3 = false;
                }
                i3 += charCount;
            }
            return sb2.toString();
        }
        return "";
    }
}
