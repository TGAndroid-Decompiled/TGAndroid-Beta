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
public final class e24 {
    public static final int[] h = {p0c.la, p0c.lb, p0c.xi, p0c.ye, p0c.ze, p0c.Ae, p0c.Be, p0c.Ce};
    public boolean a;
    public boolean b;
    public w1c c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public e24(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new w1c(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        d24 d24Var = new d24();
        d24Var.b = tL_theme;
        d24Var.d = 0;
        arrayList.add(d24Var);
        d24 d24Var2 = new d24();
        d24Var2.b = tL_theme;
        d24Var2.d = 1;
        arrayList.add(d24Var2);
    }

    public static e24 a(int i) {
        e24 e24Var = new e24(i);
        e24Var.e = "❌";
        e24Var.c = w1c.d("❌");
        e24Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        e24Var.b = true;
        d24 d24Var = new d24();
        d24Var.a = d(true);
        ArrayList arrayList = e24Var.f;
        arrayList.add(d24Var);
        d24 d24Var2 = new d24();
        d24Var2.a = d(false);
        arrayList.add(d24Var2);
        return e24Var;
    }

    public static e24 b(int i) {
        e24 e24Var = new e24(i);
        e24Var.e = "🏠";
        e24Var.c = w1c.d("🏠");
        e24Var.d = TLRPC.ChatTheme.ofEmoticon(e24Var.e);
        d24 d24Var = new d24();
        d24Var.a = p0c.P0("Blue");
        d24Var.e = 99;
        ArrayList arrayList = e24Var.f;
        arrayList.add(d24Var);
        d24 d24Var2 = new d24();
        d24Var2.a = p0c.P0("Day");
        d24Var2.e = 9;
        arrayList.add(d24Var2);
        d24 d24Var3 = new d24();
        d24Var3.a = p0c.P0("Night");
        d24Var3.e = 0;
        arrayList.add(d24Var3);
        d24 d24Var4 = new d24();
        d24Var4.a = p0c.P0("Dark Blue");
        d24Var4.e = 0;
        arrayList.add(d24Var4);
        return e24Var;
    }

    public static e24 c(int i, TLRPC.TL_theme tL_theme) {
        e24 e24Var = new e24(i);
        String str = tL_theme.emoticon;
        e24Var.e = str;
        e24Var.c = new w1c(str, null);
        e24Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            d24 d24Var = new d24();
            d24Var.b = tL_theme;
            d24Var.d = i2;
            e24Var.f.add(d24Var);
        }
        return e24Var;
    }

    public static o0c d(boolean z) {
        o0c B0;
        String string;
        if (z) {
            B0 = p0c.J;
        } else {
            B0 = p0c.B0();
        }
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            B0 = p0c.P0(string);
            if (B0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                B0 = p0c.P0(str);
            }
        }
        return new o0c(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return p0c.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        return p0c.D0(i);
    }

    public static void o(int i, long j, cqc cqcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            bm.g3(new an3(i, u9d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new b82(cqcVar, (byte) 1)));
            return;
        }
        hh2.e(i);
        hh2.s.b(new hu(j, new vu0(i, j, cqcVar, wallPaper), (byte) 9));
    }

    public static void q(o0c o0cVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        n0c n0cVar;
        if (o0cVar != null) {
            if (i < 0 || (sparseArray = o0cVar.b0) == null || ((n0cVar = (n0c) sparseArray.get(i)) != null && !n0cVar.z)) {
                if (!o0cVar.k().equals("Blue") || i != 99) {
                    if (!o0cVar.k().equals("Day") || i != 9) {
                        if (!o0cVar.k().equals("Night") || i != 0) {
                            if (o0cVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (o0cVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, o0cVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return c6c.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return uz6.e0(this.g).W(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        n0c n0cVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        o0c o0cVar;
        o0c P0;
        n0c n0cVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((d24) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        o0c i3 = i(i2);
        if (i3 == null) {
            int i4 = ((d24) arrayList.get(i2)).d;
            es5 es5Var = (es5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((d24) arrayList.get(i2)).b;
            if (es5Var != null) {
                P0 = p0c.P0(p0c.p0(((d24) es5Var).b(i4)));
            } else {
                P0 = p0c.P0("Blue");
            }
            if (P0 != null) {
                o0c o0cVar2 = new o0c(P0);
                if (es5Var != null) {
                    d24 d24Var = (d24) es5Var;
                    n0cVar2 = o0cVar2.c(d24Var.a(), d24Var.b(i4), tL_theme, i, true);
                } else {
                    n0cVar2 = null;
                }
                if (n0cVar2 != null) {
                    o0cVar2.u(n0cVar2.a);
                }
                n0cVar = n0cVar2;
                i3 = o0cVar2;
            }
            n0cVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                n0cVar = (n0c) sparseArray.get(((d24) arrayList.get(i2)).e);
            }
            n0cVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = p0c.S0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = p0c.S0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((d24) arrayList.get(i2)).g = strArr[0];
        if (n0cVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            n0cVar.d(sparseIntArray, clone);
            w1c w1cVar = this.c;
            if (w1cVar != null && !TextUtils.isEmpty(w1cVar.b) && (o0cVar = n0cVar.b) != null && o0cVar.b == null && !o0cVar.o()) {
                n0c.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = p0c.am;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((d24) arrayList.get(i2)).f = sparseIntArray4;
        while (true) {
            try {
                int[] iArr = h;
                if (i5 < iArr.length) {
                    int i6 = iArr[i5];
                    int indexOfKey2 = sparseIntArray.indexOfKey(i6);
                    if (indexOfKey2 >= 0) {
                        sparseIntArray4.put(i6, sparseIntArray.valueAt(indexOfKey2));
                    } else {
                        int i7 = sparseIntArray3.get(i6, -1);
                        if (i7 >= 0 && (indexOfKey = sparseIntArray.indexOfKey(i7)) >= 0) {
                            sparseIntArray4.put(i6, sparseIntArray.valueAt(indexOfKey));
                        }
                    }
                    i5++;
                } else {
                    return sparseIntArray4;
                }
            } catch (Exception e) {
                zf4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((d24) this.f.get(i)).a();
    }

    public final o0c i(int i) {
        return ((d24) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        d24 d24Var = (d24) this.f.get(i);
        TLRPC.ThemeSettings b = d24Var.b(d24Var.d);
        if (b != null) {
            return b.wallpaper;
        }
        return null;
    }

    public final void k() {
        g(0, 0);
        g(0, 1);
    }

    public final boolean l() {
        if (!this.a && !this.b) {
            return false;
        }
        return true;
    }

    public final void m(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i3 < arrayList.size()) {
                if (arrayList.get(i3) != null) {
                    SparseIntArray g = g(i, i3);
                    ((d24) arrayList.get(i3)).h = f(g, p0c.la);
                    ((d24) arrayList.get(i3)).i = f(g, p0c.lb);
                    ((d24) arrayList.get(i3)).j = f(g, p0c.xi);
                    ((d24) arrayList.get(i3)).k = g.get(p0c.ye, 0);
                    ((d24) arrayList.get(i3)).l = g.get(p0c.ze, 0);
                    ((d24) arrayList.get(i3)).m = g.get(p0c.Ae, 0);
                    ((d24) arrayList.get(i3)).n = g.get(p0c.Be, 0);
                    g.get(p0c.Ce, 0);
                    ((d24) arrayList.get(i3)).getClass();
                    if (((d24) arrayList.get(i3)).a != null && ((d24) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((d24) arrayList.get(i3)).e >= 0) {
                            i2 = ((d24) arrayList.get(i3)).e;
                        } else {
                            i2 = ((d24) arrayList.get(i3)).a.Z;
                        }
                        if (i2 == 99) {
                            ((d24) arrayList.get(i3)).k = -2368069;
                            ((d24) arrayList.get(i3)).l = -9722489;
                            ((d24) arrayList.get(i3)).m = -2762611;
                            ((d24) arrayList.get(i3)).n = -7817084;
                        }
                    }
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void n(int i, ResultCallback resultCallback) {
        TLRPC.WallPaper j = j(i);
        if (j == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long h2 = h(i);
        o(this.g, j.id, new c24(resultCallback, h2, (byte) 0), j);
    }

    public final void p(int i, ResultCallback resultCallback) {
        TLRPC.WallPaper j = j(i);
        if (j == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long h2 = h(i);
        if (h2 == 0) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        Bitmap bitmap = (Bitmap) hh2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = qhf.b("thumb_" + h2);
        }
        if (bitmap != null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(h2), bitmap));
                return;
            }
            return;
        }
        TLRPC.Document document = j.document;
        if (document == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(h2), null));
                return;
            }
            return;
        }
        gu5 c = gu5.c(uf4.y(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.z1 = false;
        imageReceiver.b0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new f12(resultCallback, h2, (byte) 5);
        fu5.z().J(imageReceiver, null);
    }

    public e24(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public e24(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = w1c.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        d24 d24Var = new d24();
        d24Var.c = tL_chatThemeUniqueGift;
        d24Var.d = 0;
        arrayList.add(d24Var);
        d24 d24Var2 = new d24();
        d24Var2.c = tL_chatThemeUniqueGift;
        d24Var2.d = 1;
        arrayList.add(d24Var2);
    }
}
