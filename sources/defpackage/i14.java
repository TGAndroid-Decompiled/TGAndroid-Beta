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
public final class i14 {
    public static final int[] h = {wtb.ra, wtb.rb, wtb.Fi, wtb.Ee, wtb.Fe, wtb.Ge, wtb.He, wtb.Ie};
    public boolean a;
    public boolean b;
    public zub c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public i14(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new zub(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        h14 h14Var = new h14();
        h14Var.b = tL_theme;
        h14Var.d = 0;
        arrayList.add(h14Var);
        h14 h14Var2 = new h14();
        h14Var2.b = tL_theme;
        h14Var2.d = 1;
        arrayList.add(h14Var2);
    }

    public static i14 a(int i) {
        i14 i14Var = new i14(i);
        i14Var.e = "❌";
        i14Var.c = zub.d("❌");
        i14Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        i14Var.b = true;
        h14 h14Var = new h14();
        h14Var.a = d(true);
        ArrayList arrayList = i14Var.f;
        arrayList.add(h14Var);
        h14 h14Var2 = new h14();
        h14Var2.a = d(false);
        arrayList.add(h14Var2);
        return i14Var;
    }

    public static i14 b(int i) {
        i14 i14Var = new i14(i);
        i14Var.e = "🏠";
        i14Var.c = zub.d("🏠");
        i14Var.d = TLRPC.ChatTheme.ofEmoticon(i14Var.e);
        h14 h14Var = new h14();
        h14Var.a = wtb.O0("Blue");
        h14Var.e = 99;
        ArrayList arrayList = i14Var.f;
        arrayList.add(h14Var);
        h14 h14Var2 = new h14();
        h14Var2.a = wtb.O0("Day");
        h14Var2.e = 9;
        arrayList.add(h14Var2);
        h14 h14Var3 = new h14();
        h14Var3.a = wtb.O0("Night");
        h14Var3.e = 0;
        arrayList.add(h14Var3);
        h14 h14Var4 = new h14();
        h14Var4.a = wtb.O0("Dark Blue");
        h14Var4.e = 0;
        arrayList.add(h14Var4);
        return i14Var;
    }

    public static i14 c(int i, TLRPC.TL_theme tL_theme) {
        i14 i14Var = new i14(i);
        String str = tL_theme.emoticon;
        i14Var.e = str;
        i14Var.c = new zub(str, null);
        i14Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            h14 h14Var = new h14();
            h14Var.b = tL_theme;
            h14Var.d = i2;
            i14Var.f.add(h14Var);
        }
        return i14Var;
    }

    public static vtb d(boolean z) {
        vtb B0;
        String string;
        if (z) {
            B0 = wtb.J;
        } else {
            B0 = wtb.B0();
        }
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            B0 = wtb.O0(string);
            if (B0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                B0 = wtb.O0(str);
            }
        }
        return new vtb(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return wtb.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
        return wtb.D0(i);
    }

    public static void o(int i, long j, qic qicVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            pl.e3(new em3(i, y1d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new b82(qicVar, (byte) 1)));
            return;
        }
        rg2.e(i);
        rg2.s.b(new wt(j, new pu0(i, j, qicVar, wallPaper), (byte) 9));
    }

    public static void q(vtb vtbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        utb utbVar;
        if (vtbVar != null) {
            if (i < 0 || (sparseArray = vtbVar.b0) == null || ((utbVar = (utb) sparseArray.get(i)) != null && !utbVar.z)) {
                if (!vtbVar.k().equals("Blue") || i != 99) {
                    if (!vtbVar.k().equals("Day") || i != 9) {
                        if (!vtbVar.k().equals("Night") || i != 0) {
                            if (vtbVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (vtbVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, vtbVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return yyb.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return iw6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        utb utbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        vtb vtbVar;
        vtb O0;
        utb utbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((h14) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        vtb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((h14) arrayList.get(i2)).d;
            dp5 dp5Var = (dp5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((h14) arrayList.get(i2)).b;
            if (dp5Var != null) {
                O0 = wtb.O0(wtb.q0(((h14) dp5Var).b(i4)));
            } else {
                O0 = wtb.O0("Blue");
            }
            if (O0 != null) {
                vtb vtbVar2 = new vtb(O0);
                if (dp5Var != null) {
                    h14 h14Var = (h14) dp5Var;
                    utbVar2 = vtbVar2.c(h14Var.a(), h14Var.b(i4), tL_theme, i, true);
                } else {
                    utbVar2 = null;
                }
                if (utbVar2 != null) {
                    vtbVar2.u(utbVar2.a);
                }
                utbVar = utbVar2;
                i3 = vtbVar2;
            }
            utbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                utbVar = (utb) sparseArray.get(((h14) arrayList.get(i2)).e);
            }
            utbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = wtb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = wtb.R0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((h14) arrayList.get(i2)).g = strArr[0];
        if (utbVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            utbVar.d(sparseIntArray, clone);
            zub zubVar = this.c;
            if (zubVar != null && !TextUtils.isEmpty(zubVar.b) && (vtbVar = utbVar.b) != null && vtbVar.b == null && !vtbVar.o()) {
                utb.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = wtb.im;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((h14) arrayList.get(i2)).f = sparseIntArray4;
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
                ve4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((h14) this.f.get(i)).a();
    }

    public final vtb i(int i) {
        return ((h14) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        h14 h14Var = (h14) this.f.get(i);
        TLRPC.ThemeSettings b = h14Var.b(h14Var.d);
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
                    ((h14) arrayList.get(i3)).h = f(g, wtb.ra);
                    ((h14) arrayList.get(i3)).i = f(g, wtb.rb);
                    ((h14) arrayList.get(i3)).j = f(g, wtb.Fi);
                    ((h14) arrayList.get(i3)).k = g.get(wtb.Ee, 0);
                    ((h14) arrayList.get(i3)).l = g.get(wtb.Fe, 0);
                    ((h14) arrayList.get(i3)).m = g.get(wtb.Ge, 0);
                    ((h14) arrayList.get(i3)).n = g.get(wtb.He, 0);
                    g.get(wtb.Ie, 0);
                    ((h14) arrayList.get(i3)).getClass();
                    if (((h14) arrayList.get(i3)).a != null && ((h14) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((h14) arrayList.get(i3)).e >= 0) {
                            i2 = ((h14) arrayList.get(i3)).e;
                        } else {
                            i2 = ((h14) arrayList.get(i3)).a.Z;
                        }
                        if (i2 == 99) {
                            ((h14) arrayList.get(i3)).k = -2368069;
                            ((h14) arrayList.get(i3)).l = -9722489;
                            ((h14) arrayList.get(i3)).m = -2762611;
                            ((h14) arrayList.get(i3)).n = -7817084;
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
        o(this.g, j.id, new g14(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) rg2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = s9f.b("thumb_" + h2);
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
        er5 c = er5.c(qe4.x(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.A1 = false;
        imageReceiver.d0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new i12(resultCallback, h2, (byte) 5);
        dr5.z().J(imageReceiver, null);
    }

    public i14(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public i14(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = zub.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        h14 h14Var = new h14();
        h14Var.c = tL_chatThemeUniqueGift;
        h14Var.d = 0;
        arrayList.add(h14Var);
        h14 h14Var2 = new h14();
        h14Var2.c = tL_chatThemeUniqueGift;
        h14Var2.d = 1;
        arrayList.add(h14Var2);
    }
}
