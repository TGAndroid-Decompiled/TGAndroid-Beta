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
    public static final int[] h = {cyb.la, cyb.lb, cyb.xi, cyb.ye, cyb.ze, cyb.Ae, cyb.Be, cyb.Ce};
    public boolean a;
    public boolean b;
    public jzb c;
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
        this.c = new jzb(str, null);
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
        e24Var.c = jzb.d("❌");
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
        e24Var.c = jzb.d("🏠");
        e24Var.d = TLRPC.ChatTheme.ofEmoticon(e24Var.e);
        d24 d24Var = new d24();
        d24Var.a = cyb.O0("Blue");
        d24Var.e = 99;
        ArrayList arrayList = e24Var.f;
        arrayList.add(d24Var);
        d24 d24Var2 = new d24();
        d24Var2.a = cyb.O0("Day");
        d24Var2.e = 9;
        arrayList.add(d24Var2);
        d24 d24Var3 = new d24();
        d24Var3.a = cyb.O0("Night");
        d24Var3.e = 0;
        arrayList.add(d24Var3);
        d24 d24Var4 = new d24();
        d24Var4.a = cyb.O0("Dark Blue");
        d24Var4.e = 0;
        arrayList.add(d24Var4);
        return e24Var;
    }

    public static e24 c(int i, TLRPC.TL_theme tL_theme) {
        e24 e24Var = new e24(i);
        String str = tL_theme.emoticon;
        e24Var.e = str;
        e24Var.c = new jzb(str, null);
        e24Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            d24 d24Var = new d24();
            d24Var.b = tL_theme;
            d24Var.d = i2;
            e24Var.f.add(d24Var);
        }
        return e24Var;
    }

    public static byb d(boolean z) {
        byb A0;
        String string;
        if (z) {
            A0 = cyb.J;
        } else {
            A0 = cyb.A0();
        }
        if (z != A0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            A0 = cyb.O0(string);
            if (A0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                A0 = cyb.O0(str);
            }
        }
        return new byb(A0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return cyb.C0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
        return cyb.C0(i);
    }

    public static void o(int i, long j, xmc xmcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            bm.f3(new zm3(i, j6d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new g82(xmcVar, (byte) 1)));
            return;
        }
        hh2.e(i);
        hh2.s.b(new hu(j, new zu0(i, j, xmcVar, wallPaper), (byte) 9));
    }

    public static void q(byb bybVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        ayb aybVar;
        if (bybVar != null) {
            if (i < 0 || (sparseArray = bybVar.b0) == null || ((aybVar = (ayb) sparseArray.get(i)) != null && !aybVar.z)) {
                if (!bybVar.k().equals("Blue") || i != 99) {
                    if (!bybVar.k().equals("Day") || i != 9) {
                        if (!bybVar.k().equals("Night") || i != 0) {
                            if (bybVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (bybVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, bybVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return j3c.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return py6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        ayb aybVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        byb bybVar;
        byb O0;
        ayb aybVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((d24) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        byb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((d24) arrayList.get(i2)).d;
            qr5 qr5Var = (qr5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((d24) arrayList.get(i2)).b;
            if (qr5Var != null) {
                O0 = cyb.O0(cyb.o0(((d24) qr5Var).b(i4)));
            } else {
                O0 = cyb.O0("Blue");
            }
            if (O0 != null) {
                byb bybVar2 = new byb(O0);
                if (qr5Var != null) {
                    d24 d24Var = (d24) qr5Var;
                    aybVar2 = bybVar2.c(d24Var.a(), d24Var.b(i4), tL_theme, i, true);
                } else {
                    aybVar2 = null;
                }
                if (aybVar2 != null) {
                    bybVar2.u(aybVar2.a);
                }
                aybVar = aybVar2;
                i3 = bybVar2;
            }
            aybVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                aybVar = (ayb) sparseArray.get(((d24) arrayList.get(i2)).e);
            }
            aybVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = cyb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = cyb.R0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((d24) arrayList.get(i2)).g = strArr[0];
        if (aybVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            aybVar.d(sparseIntArray, clone);
            jzb jzbVar = this.c;
            if (jzbVar != null && !TextUtils.isEmpty(jzbVar.b) && (bybVar = aybVar.b) != null && bybVar.b == null && !bybVar.o()) {
                ayb.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = cyb.am;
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
                bg4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((d24) this.f.get(i)).a();
    }

    public final byb i(int i) {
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
                    ((d24) arrayList.get(i3)).h = f(g, cyb.la);
                    ((d24) arrayList.get(i3)).i = f(g, cyb.lb);
                    ((d24) arrayList.get(i3)).j = f(g, cyb.xi);
                    ((d24) arrayList.get(i3)).k = g.get(cyb.ye, 0);
                    ((d24) arrayList.get(i3)).l = g.get(cyb.ze, 0);
                    ((d24) arrayList.get(i3)).m = g.get(cyb.Ae, 0);
                    ((d24) arrayList.get(i3)).n = g.get(cyb.Be, 0);
                    g.get(cyb.Ce, 0);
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
            bitmap = gef.b("thumb_" + h2);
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
        st5 c = st5.c(wf4.x(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.A1 = false;
        imageReceiver.d0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new m12(resultCallback, h2, (byte) 5);
        rt5.z().J(imageReceiver, null);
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
        this.c = jzb.c(tL_chatThemeUniqueGift);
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
