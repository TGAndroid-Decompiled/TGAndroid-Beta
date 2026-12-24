package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class h64 {
    public static final int[] h = {l8c.la, l8c.lb, l8c.xi, l8c.ye, l8c.ze, l8c.Ae, l8c.Be, l8c.Ce};
    public boolean a;
    public boolean b;
    public s9c c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public h64(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new s9c(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        g64 g64Var = new g64();
        g64Var.b = tL_theme;
        g64Var.d = 0;
        arrayList.add(g64Var);
        g64 g64Var2 = new g64();
        g64Var2.b = tL_theme;
        g64Var2.d = 1;
        arrayList.add(g64Var2);
    }

    public static h64 a(int i) {
        h64 h64Var = new h64(i);
        h64Var.e = "❌";
        h64Var.c = s9c.d("❌");
        h64Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        h64Var.b = true;
        g64 g64Var = new g64();
        g64Var.a = d(true);
        ArrayList arrayList = h64Var.f;
        arrayList.add(g64Var);
        g64 g64Var2 = new g64();
        g64Var2.a = d(false);
        arrayList.add(g64Var2);
        return h64Var;
    }

    public static h64 b(int i) {
        h64 h64Var = new h64(i);
        h64Var.e = "🏠";
        h64Var.c = s9c.d("🏠");
        h64Var.d = TLRPC.ChatTheme.ofEmoticon(h64Var.e);
        g64 g64Var = new g64();
        g64Var.a = l8c.Q0("Blue");
        g64Var.e = 99;
        ArrayList arrayList = h64Var.f;
        arrayList.add(g64Var);
        g64 g64Var2 = new g64();
        g64Var2.a = l8c.Q0("Day");
        g64Var2.e = 9;
        arrayList.add(g64Var2);
        g64 g64Var3 = new g64();
        g64Var3.a = l8c.Q0("Night");
        g64Var3.e = 0;
        arrayList.add(g64Var3);
        g64 g64Var4 = new g64();
        g64Var4.a = l8c.Q0("Dark Blue");
        g64Var4.e = 0;
        arrayList.add(g64Var4);
        return h64Var;
    }

    public static h64 c(int i, TLRPC.TL_theme tL_theme) {
        h64 h64Var = new h64(i);
        String str = tL_theme.emoticon;
        h64Var.e = str;
        h64Var.c = new s9c(str, null);
        h64Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            g64 g64Var = new g64();
            g64Var.b = tL_theme;
            g64Var.d = i2;
            h64Var.f.add(g64Var);
        }
        return h64Var;
    }

    public static k8c d(boolean z) {
        k8c B0;
        String string;
        if (z) {
            B0 = l8c.J;
        } else {
            B0 = l8c.B0();
        }
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            B0 = l8c.Q0(string);
            if (B0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                B0 = l8c.Q0(str);
            }
        }
        return new k8c(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return l8c.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
        return l8c.D0(i);
    }

    public static void p(int i, long j, kyc kycVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            cn.g3(new tq3(i, kjd.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new ga2(kycVar, (byte) 1)));
            return;
        }
        oj2.e(i);
        oj2.s.b(new jv(j, new mw0(i, j, kycVar, wallPaper), (byte) 9));
    }

    public static void r(k8c k8cVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        j8c j8cVar;
        if (k8cVar != null) {
            if (i < 0 || (sparseArray = k8cVar.e0) == null || ((j8cVar = (j8c) sparseArray.get(i)) != null && !j8cVar.z)) {
                if (!k8cVar.k().equals("Blue") || i != 99) {
                    if (!k8cVar.k().equals("Day") || i != 9) {
                        if (!k8cVar.k().equals("Night") || i != 0) {
                            if (k8cVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (k8cVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, k8cVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return aec.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return x57.e0(this.g).W(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        j8c j8cVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        k8c k8cVar;
        k8c Q0;
        j8c j8cVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((g64) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        k8c j = j(i2);
        if (j == null) {
            int i3 = ((g64) arrayList.get(i2)).d;
            sx5 sx5Var = (sx5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((g64) arrayList.get(i2)).b;
            if (sx5Var != null) {
                Q0 = l8c.Q0(l8c.p0(((g64) sx5Var).b(i3)));
            } else {
                Q0 = l8c.Q0("Blue");
            }
            if (Q0 != null) {
                k8c k8cVar2 = new k8c(Q0);
                if (sx5Var != null) {
                    g64 g64Var = (g64) sx5Var;
                    j8cVar2 = k8cVar2.c(g64Var.a(), g64Var.b(i3), tL_theme, i, true);
                } else {
                    j8cVar2 = null;
                }
                if (j8cVar2 != null) {
                    k8cVar2.u(j8cVar2.a);
                }
                j8cVar = j8cVar2;
                j = k8cVar2;
            }
            j8cVar = null;
        } else {
            SparseArray sparseArray = j.e0;
            if (sparseArray != null) {
                j8cVar = (j8c) sparseArray.get(((g64) arrayList.get(i2)).e);
            }
            j8cVar = null;
        }
        if (j == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (j.b != null) {
            sparseIntArray = l8c.T0(new File(j.b), null, strArr);
        } else {
            String str = j.d;
            if (str != null) {
                sparseIntArray = l8c.T0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i4 = 0;
        ((g64) arrayList.get(i2)).g = strArr[0];
        if (j8cVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            j8cVar.d(sparseIntArray, clone);
            s9c s9cVar = this.c;
            if (s9cVar != null && !TextUtils.isEmpty(s9cVar.b) && (k8cVar = j8cVar.b) != null && k8cVar.b == null && !k8cVar.o()) {
                j8c.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = l8c.am;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((g64) arrayList.get(i2)).f = sparseIntArray4;
        while (true) {
            try {
                int[] iArr = h;
                if (i4 < iArr.length) {
                    int i5 = iArr[i4];
                    int indexOfKey2 = sparseIntArray.indexOfKey(i5);
                    if (indexOfKey2 >= 0) {
                        sparseIntArray4.put(i5, sparseIntArray.valueAt(indexOfKey2));
                    } else {
                        int i6 = sparseIntArray3.get(i5, -1);
                        if (i6 >= 0 && (indexOfKey = sparseIntArray.indexOfKey(i6)) >= 0) {
                            sparseIntArray4.put(i5, sparseIntArray.valueAt(indexOfKey));
                        }
                    }
                    i4++;
                } else {
                    return sparseIntArray4;
                }
            } catch (Exception e) {
                tk4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final TL_stars.TL_starGiftUnique h() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TL_stars.StarGift starGift = ((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) starGift;
            }
            return null;
        }
        return null;
    }

    public final long i(int i) {
        return ((g64) this.f.get(i)).a();
    }

    public final k8c j(int i) {
        return ((g64) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper k(int i) {
        g64 g64Var = (g64) this.f.get(i);
        TLRPC.ThemeSettings b = g64Var.b(g64Var.d);
        if (b != null) {
            return b.wallpaper;
        }
        return null;
    }

    public final void l() {
        g(0, 0);
        g(0, 1);
    }

    public final boolean m() {
        if (!this.a && !this.b) {
            return false;
        }
        return true;
    }

    public final void n(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i3 < arrayList.size()) {
                if (arrayList.get(i3) != null) {
                    SparseIntArray g = g(i, i3);
                    ((g64) arrayList.get(i3)).h = f(g, l8c.la);
                    ((g64) arrayList.get(i3)).i = f(g, l8c.lb);
                    ((g64) arrayList.get(i3)).j = f(g, l8c.xi);
                    ((g64) arrayList.get(i3)).k = g.get(l8c.ye, 0);
                    ((g64) arrayList.get(i3)).l = g.get(l8c.ze, 0);
                    ((g64) arrayList.get(i3)).m = g.get(l8c.Ae, 0);
                    ((g64) arrayList.get(i3)).n = g.get(l8c.Be, 0);
                    g.get(l8c.Ce, 0);
                    ((g64) arrayList.get(i3)).getClass();
                    if (((g64) arrayList.get(i3)).a != null && ((g64) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((g64) arrayList.get(i3)).e >= 0) {
                            i2 = ((g64) arrayList.get(i3)).e;
                        } else {
                            i2 = ((g64) arrayList.get(i3)).a.c0;
                        }
                        if (i2 == 99) {
                            ((g64) arrayList.get(i3)).k = -2368069;
                            ((g64) arrayList.get(i3)).l = -9722489;
                            ((g64) arrayList.get(i3)).m = -2762611;
                            ((g64) arrayList.get(i3)).n = -7817084;
                        }
                    }
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void o(int i, ResultCallback resultCallback) {
        TLRPC.WallPaper k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long i2 = i(i);
        p(this.g, k.id, new f64(resultCallback, i2, (byte) 0), k);
    }

    public final void q(int i, ResultCallback resultCallback) {
        TLRPC.WallPaper k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long i2 = i(i);
        if (i2 == 0) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        Bitmap bitmap = (Bitmap) oj2.e(this.g).a.get(Long.valueOf(i2));
        if (bitmap == null) {
            bitmap = srf.b("thumb_" + i2);
        }
        if (bitmap != null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), bitmap));
                return;
            }
            return;
        }
        TLRPC.Document document = k.document;
        if (document == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), null));
                return;
            }
            return;
        }
        xz5 c = xz5.c(ok4.y(document.thumbs, 140, false, null, false), k.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.C1 = false;
        imageReceiver.c0(c, "120_140", null, null, null, 1);
        imageReceiver.k1 = new l32(resultCallback, i2, (byte) 5);
        wz5.z().J(imageReceiver, null);
    }

    public h64(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public h64(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = s9c.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        g64 g64Var = new g64();
        g64Var.c = tL_chatThemeUniqueGift;
        g64Var.d = 0;
        arrayList.add(g64Var);
        g64 g64Var2 = new g64();
        g64Var2.c = tL_chatThemeUniqueGift;
        g64Var2.d = 1;
        arrayList.add(g64Var2);
    }
}
