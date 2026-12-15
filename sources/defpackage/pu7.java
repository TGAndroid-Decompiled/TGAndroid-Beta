package defpackage;

import android.text.TextUtils;
import java.lang.Character;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
public final class pu7 {
    public final int a;
    public final js7 b;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public final HashSet f = new HashSet();
    public final ArrayList g = new ArrayList();
    public final HashSet h = new HashSet();
    public final ArrayList i = new ArrayList();
    public z97 j;
    public int k;
    public boolean l;

    public pu7(int i, js7 js7Var) {
        this.a = i;
        this.b = js7Var;
        nu7.b(i).c(null);
    }

    public static String a(TLRPC.Message message, String str) {
        return g(message) + "_" + message.edit_date + ">" + str;
    }

    public static boolean d(TLRPC.Message message) {
        if (message != null && message.id > 0 && !TextUtils.isEmpty(message.message)) {
            return true;
        }
        return false;
    }

    public static boolean f(int i) {
        if (bu7.e(i).d && wkc.h(i).p()) {
            return true;
        }
        return false;
    }

    public static String g(TLRPC.Message message) {
        return xa7.B0(message) + "_" + message.id;
    }

    public static String i(String str) {
        if (str == null) {
            return "";
        }
        String lowerCase = str.toLowerCase();
        int indexOf = lowerCase.indexOf(45);
        if (indexOf < 0) {
            indexOf = lowerCase.indexOf(95);
        }
        if (indexOf > 0) {
            return lowerCase.substring(0, indexOf);
        }
        return lowerCase;
    }

    public static String l(int i) {
        String str = bu7.e(i).e;
        if (!TextUtils.isEmpty(str)) {
            return i(str);
        }
        String j = afc.j();
        if (j == null) {
            return "en";
        }
        return i(j);
    }

    public final void b(TLRPC.Message message, Runnable runnable) {
        String g = g(message);
        HashMap hashMap = this.c;
        if (hashMap.containsKey(g)) {
            runnable.run();
            return;
        }
        HashMap hashMap2 = this.d;
        ArrayList arrayList = (ArrayList) hashMap2.get(g);
        if (arrayList != null) {
            arrayList.add(runnable);
            return;
        }
        String str = message.originalLanguage;
        if (str != null) {
            hashMap.put(g, i(str));
            runnable.run();
            return;
        }
        tv0 tv0Var = new tv0(this, message, l(this.a), g, (byte) 13);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        hashMap2.put(g, arrayList2);
        try {
            q2f.b(message.message, new ju7(tv0Var), new ju7(tv0Var), false);
        } catch (Exception unused) {
            tv0Var.a("");
        }
    }

    public final void c() {
        int length;
        pu7 pu7Var = this;
        pu7Var.j = null;
        int i = 0;
        pu7Var.k = 0;
        int i2 = pu7Var.a;
        String l = l(i2);
        ArrayList arrayList = pu7Var.i;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList2.size();
        int i3 = 0;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList2.get(i4);
            i4++;
            TLRPC.Message message = (TLRPC.Message) obj;
            String str = message.message;
            if (str == null) {
                length = 0;
            } else {
                length = str.length();
            }
            if (!arrayList4.isEmpty() && (arrayList4.size() >= 20 || i3 + length > 32000)) {
                arrayList3.add(arrayList4);
                arrayList4 = new ArrayList();
                i3 = 0;
            }
            arrayList4.add(message);
            i3 += length;
        }
        if (!arrayList4.isEmpty()) {
            arrayList3.add(arrayList4);
        }
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            int i6 = i5 + 1;
            ArrayList arrayList5 = (ArrayList) arrayList3.get(i5);
            lu7 lu7Var = new lu7(l, arrayList5);
            TL_feed.TL_feed_translatePosts tL_feed_translatePosts = new TL_feed.TL_feed_translatePosts();
            int size3 = arrayList5.size();
            int i7 = i;
            while (i7 < size3) {
                Object obj2 = arrayList5.get(i7);
                i7++;
                TLRPC.Message message2 = (TLRPC.Message) obj2;
                pu7Var.e.add(a(message2, l));
                TL_feed.TL_inputFeedPost tL_inputFeedPost = new TL_feed.TL_inputFeedPost();
                tL_inputFeedPost.peer = ij7.s1(i2).j1(xa7.B0(message2));
                tL_inputFeedPost.msg_id = message2.id;
                tL_feed_translatePosts.posts.add(tL_inputFeedPost);
                i2 = i2;
            }
            tL_feed_translatePosts.to_lang = l;
            pu7Var.g.add(lu7Var);
            lu7Var.d = ConnectionsManager.getInstance(i2).sendRequest(tL_feed_translatePosts, new jv0((Object) pu7Var, (Object) lu7Var, (Object) arrayList5, l, (byte) 12));
            i = 0;
            pu7Var = this;
            i5 = i6;
        }
    }

    public final boolean e(TLRPC.Message message, String str) {
        if (message.translatedText == null || !str.equals(message.translatedToLanguage) || TextUtils.isEmpty(message.translatedText.text)) {
            nu7 b = nu7.b(this.a);
            ou7 ou7Var = (ou7) b.b.get(a(message, str));
            if (ou7Var == null) {
                return false;
            }
            message.translatedText = ou7Var.b;
            message.translatedToLanguage = str;
            if (!TextUtils.isEmpty(ou7Var.a)) {
                String g = g(message);
                HashMap hashMap = this.c;
                if (hashMap.get(g) == null) {
                    hashMap.put(g(message), ou7Var.a);
                }
            }
        }
        return true;
    }

    public final void h(TLRPC.Message message, String str, String str2, String str3) {
        boolean z;
        String i = i(str3);
        int i2 = 0;
        if (i.isEmpty() || "und".equals(i)) {
            String str4 = message.message;
            int i3 = 0;
            int i4 = 0;
            for (int i5 = 0; i5 < str4.length(); i5++) {
                char charAt = str4.charAt(i5);
                if (Character.isLetter(charAt)) {
                    if (Character.UnicodeScript.of(charAt) == Character.UnicodeScript.LATIN) {
                        i4++;
                    } else {
                        i3++;
                    }
                }
            }
            if (!"ru".equals(str) && !"uk".equals(str) && !"ar".equals(str) && !"fa".equals(str) && !"zh".equals(str) && !"ja".equals(str) && !"ko".equals(str)) {
                z = true;
            } else {
                z = false;
            }
            int i6 = i4 + i3;
            if (i6 >= 8 && (!z ? i4 > i6 * 0.5f : i3 > i6 * 0.5f)) {
                String str5 = message.message;
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                for (int i10 = 0; i10 < str5.length(); i10++) {
                    char charAt2 = str5.charAt(i10);
                    if (Character.isLetter(charAt2)) {
                        Character.UnicodeScript of = Character.UnicodeScript.of(charAt2);
                        if (of == Character.UnicodeScript.CYRILLIC) {
                            i7++;
                        } else if (of == Character.UnicodeScript.ARABIC) {
                            i8++;
                        } else if (of == Character.UnicodeScript.HAN) {
                            i9++;
                        }
                    }
                }
                int max = Math.max(i7, Math.max(i8, i9));
                i = max == 0 ? "?" : max == i7 ? "ru" : max == i8 ? "ar" : "zh";
            }
        }
        this.c.put(str2, i);
        ArrayList arrayList = (ArrayList) this.d.remove(str2);
        if (arrayList != null) {
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((Runnable) obj).run();
            }
        }
    }

    public final String j(TLRPC.Message message) {
        String str;
        if (message != null) {
            String str2 = (String) this.c.get(g(message));
            if (TextUtils.isEmpty(str2) && (str = message.originalLanguage) != null) {
                str2 = i(str);
            }
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
        }
        return null;
    }

    public final int k(TLRPC.Message message) {
        HashSet g;
        if (d(message)) {
            int i = this.a;
            if (f(i)) {
                String l = l(i);
                String g2 = g(message);
                boolean e = e(message, l);
                HashMap hashMap = this.c;
                String str = (String) hashMap.get(g2);
                if (TextUtils.isEmpty(str) || (g = bu7.g(i)) == null || !g.contains(str)) {
                    if (e) {
                        if (this.h.contains(g2)) {
                            return 3;
                        }
                        return 2;
                    }
                    String str2 = (String) hashMap.get(g2);
                    if (str2 != null && m(str2, l) && !this.f.contains(a(message, l)) && !this.l) {
                        return 1;
                    }
                    return 0;
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }

    public final boolean m(String str, String str2) {
        if (str != null && !str.isEmpty() && !"und".equals(str) && !str.equals(str2)) {
            HashSet g = bu7.g(this.a);
            if (g == null || !g.contains(str)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
