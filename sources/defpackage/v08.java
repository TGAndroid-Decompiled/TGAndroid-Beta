package defpackage;

import android.text.TextUtils;
import java.lang.Character;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
public final class v08 {
    public final int a;
    public final ry7 b;
    public final HashMap c = new HashMap();
    public final HashMap d = new HashMap();
    public final HashSet e = new HashSet();
    public final HashSet f = new HashSet();
    public final ArrayList g = new ArrayList();
    public final HashSet h = new HashSet();
    public final ArrayList i = new ArrayList();
    public vf7 j;
    public int k;
    public boolean l;

    public v08(int i, ry7 ry7Var) {
        this.a = i;
        this.b = ry7Var;
        t08.b(i).c(null);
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
        if (h08.e(i).d && ztc.h(i).p()) {
            return true;
        }
        return false;
    }

    public static String g(TLRPC.Message message) {
        return ug7.B0(message) + "_" + message.id;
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
        String str = h08.e(i).e;
        if (!TextUtils.isEmpty(str)) {
            return i(str);
        }
        String j = boc.j();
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
        hw0 hw0Var = new hw0(this, message, l(this.a), g, (byte) 13);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(runnable);
        hashMap2.put(g, arrayList2);
        try {
            tdf.b(message.message, new p08(hw0Var), new p08(hw0Var), false);
        } catch (Exception unused) {
            hw0Var.a("");
        }
    }

    public final void c() {
        int length;
        v08 v08Var = this;
        v08Var.j = null;
        int i = 0;
        v08Var.k = 0;
        int i2 = v08Var.a;
        String l = l(i2);
        ArrayList arrayList = v08Var.i;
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
            r08 r08Var = new r08(l, arrayList5);
            TL_feed.TL_feed_translatePosts tL_feed_translatePosts = new TL_feed.TL_feed_translatePosts();
            int size3 = arrayList5.size();
            int i7 = i;
            while (i7 < size3) {
                Object obj2 = arrayList5.get(i7);
                i7++;
                TLRPC.Message message2 = (TLRPC.Message) obj2;
                v08Var.e.add(a(message2, l));
                TL_feed.TL_inputFeedPost tL_inputFeedPost = new TL_feed.TL_inputFeedPost();
                tL_inputFeedPost.peer = ep7.s1(i2).j1(ug7.B0(message2));
                tL_inputFeedPost.msg_id = message2.id;
                tL_feed_translatePosts.posts.add(tL_inputFeedPost);
                i2 = i2;
            }
            tL_feed_translatePosts.to_lang = l;
            v08Var.g.add(r08Var);
            r08Var.d = ConnectionsManager.getInstance(i2).sendRequest(tL_feed_translatePosts, new xv0((Object) v08Var, (Object) r08Var, (Object) arrayList5, l, (byte) 12));
            i = 0;
            v08Var = this;
            i5 = i6;
        }
    }

    public final boolean e(TLRPC.Message message, String str) {
        if (message.translatedText == null || !str.equals(message.translatedToLanguage) || TextUtils.isEmpty(message.translatedText.text)) {
            t08 b = t08.b(this.a);
            u08 u08Var = (u08) b.b.get(a(message, str));
            if (u08Var == null) {
                return false;
            }
            message.translatedText = u08Var.b;
            message.translatedToLanguage = str;
            if (!TextUtils.isEmpty(u08Var.a)) {
                String g = g(message);
                HashMap hashMap = this.c;
                if (hashMap.get(g) == null) {
                    hashMap.put(g(message), u08Var.a);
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
                if (TextUtils.isEmpty(str) || (g = h08.g(i)) == null || !g.contains(str)) {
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
            HashSet g = h08.g(this.a);
            if (g == null || !g.contains(str)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
