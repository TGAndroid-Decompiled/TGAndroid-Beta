package defpackage;

import java.util.ArrayList;
import java.util.regex.Pattern;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
public abstract class e66 {
    public static final Pattern a = Pattern.compile("(?:\\b[a-zA-Z][a-zA-Z0-9+.\\-]*://|\\bwww\\.)\\S+|(?<![\\p{L}\\p{N}_])@[a-zA-Z0-9_]+");

    public static void a(String str, d66 d66Var, c66 c66Var) {
        b(str, d66Var, c66Var, false);
    }

    public static void b(String str, d66 d66Var, c66 c66Var, boolean z) {
        if (z) {
            try {
                do7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, d66Var, c66Var, true);
                    return;
                }
                c66Var.l(e);
                ug4.g(e, false);
                return;
            } catch (Exception e2) {
                c66Var.l(e2);
                ug4.g(e2, true);
                return;
            } catch (Throwable th) {
                c66Var.l(null);
                ug4.g(th, false);
                return;
            }
        }
        yth.a().d(str).addOnSuccessListener(new t15(d66Var, (byte) 24)).addOnFailureListener(new t15(c66Var, (byte) 25));
    }

    public static void c(String str, jx3 jx3Var, bi6 bi6Var, boolean z) {
        Exception exc;
        if (z) {
            try {
                do7.d(a.b);
            } catch (IllegalStateException e) {
                if (!z) {
                    c(str, jx3Var, bi6Var, true);
                    return;
                }
                bi6Var.l(e);
                ug4.g(e, false);
                return;
            } catch (Throwable th) {
                if (th instanceof Exception) {
                    exc = th;
                } else {
                    exc = null;
                }
                bi6Var.l(exc);
                ug4.g(th, false);
                return;
            }
        }
        yth.a().e(str).addOnSuccessListener(new t15(jx3Var, (byte) 26)).addOnFailureListener(new t15(bi6Var, (byte) 27));
    }

    public static String d(String str, ArrayList arrayList) {
        boolean z;
        boolean z2;
        int i;
        if (str != null && !str.isEmpty()) {
            StringBuilder sb = new StringBuilder(str);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    TLRPC.MessageEntity messageEntity = (TLRPC.MessageEntity) arrayList.get(i2);
                    if ((messageEntity instanceof TLRPC.TL_messageEntityUrl) || (messageEntity instanceof TLRPC.TL_messageEntityMention) || (messageEntity instanceof TLRPC.TL_messageEntityEmail) || (messageEntity instanceof TLRPC.TL_messageEntityPhone) || (messageEntity instanceof TLRPC.TL_messageEntityBotCommand) || (messageEntity instanceof TLRPC.TL_messageEntityCashtag) || (messageEntity instanceof TLRPC.TL_messageEntityBankCard) || (messageEntity instanceof TLRPC.TL_messageEntityCustomEmoji)) {
                        int min = Math.min(sb.length(), messageEntity.offset + messageEntity.length);
                        for (int max = Math.max(0, messageEntity.offset); max < min; max++) {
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
