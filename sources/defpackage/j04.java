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
public final class j04 {
    public static final int[] h = {brb.ra, brb.rb, brb.Fi, brb.Ee, brb.Fe, brb.Ge, brb.He, brb.Ie};
    public boolean a;
    public boolean b;
    public fsb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public j04(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new fsb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        i04 i04Var = new i04();
        i04Var.b = tL_theme;
        i04Var.d = 0;
        arrayList.add(i04Var);
        i04 i04Var2 = new i04();
        i04Var2.b = tL_theme;
        i04Var2.d = 1;
        arrayList.add(i04Var2);
    }

    public static j04 a(int i) {
        j04 j04Var = new j04(i);
        j04Var.e = "❌";
        j04Var.c = fsb.d("❌");
        j04Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        j04Var.b = true;
        i04 i04Var = new i04();
        i04Var.a = d(true);
        ArrayList arrayList = j04Var.f;
        arrayList.add(i04Var);
        i04 i04Var2 = new i04();
        i04Var2.a = d(false);
        arrayList.add(i04Var2);
        return j04Var;
    }

    public static j04 b(int i) {
        j04 j04Var = new j04(i);
        j04Var.e = "🏠";
        j04Var.c = fsb.d("🏠");
        j04Var.d = TLRPC.ChatTheme.ofEmoticon(j04Var.e);
        i04 i04Var = new i04();
        i04Var.a = brb.O0("Blue");
        i04Var.e = 99;
        ArrayList arrayList = j04Var.f;
        arrayList.add(i04Var);
        i04 i04Var2 = new i04();
        i04Var2.a = brb.O0("Day");
        i04Var2.e = 9;
        arrayList.add(i04Var2);
        i04 i04Var3 = new i04();
        i04Var3.a = brb.O0("Night");
        i04Var3.e = 0;
        arrayList.add(i04Var3);
        i04 i04Var4 = new i04();
        i04Var4.a = brb.O0("Dark Blue");
        i04Var4.e = 0;
        arrayList.add(i04Var4);
        return j04Var;
    }

    public static j04 c(int i, TLRPC.TL_theme tL_theme) {
        j04 j04Var = new j04(i);
        String str = tL_theme.emoticon;
        j04Var.e = str;
        j04Var.c = new fsb(str, null);
        j04Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            i04 i04Var = new i04();
            i04Var.b = tL_theme;
            i04Var.d = i2;
            j04Var.f.add(i04Var);
        }
        return j04Var;
    }

    public static arb d(boolean z) {
        arb B0;
        String string;
        if (z) {
            B0 = brb.J;
        } else {
            B0 = brb.B0();
        }
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            B0 = brb.O0(string);
            if (B0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                B0 = brb.O0(str);
            }
        }
        return new arb(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return brb.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
        return brb.D0(i);
    }

    public static void o(int i, long j, rfc rfcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            hm.c3(new nl3(i, qyc.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new p72(rfcVar, (byte) 1)));
            return;
        }
        gg2.e(i);
        gg2.s.c(new ju(j, new qu0(i, j, rfcVar, wallPaper), (byte) 9));
    }

    public static void q(arb arbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        zqb zqbVar;
        if (arbVar != null) {
            if (i < 0 || (sparseArray = arbVar.b0) == null || ((zqbVar = (zqb) sparseArray.get(i)) != null && !zqbVar.z)) {
                if (!arbVar.k().equals("Blue") || i != 99) {
                    if (!arbVar.k().equals("Day") || i != 9) {
                        if (!arbVar.k().equals("Night") || i != 0) {
                            if (arbVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (arbVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, arbVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return cwb.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return iu6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        zqb zqbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        arb arbVar;
        arb O0;
        zqb zqbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((i04) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        arb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((i04) arrayList.get(i2)).d;
            bn5 bn5Var = (bn5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((i04) arrayList.get(i2)).b;
            if (bn5Var != null) {
                O0 = brb.O0(brb.q0(((i04) bn5Var).b(i4)));
            } else {
                O0 = brb.O0("Blue");
            }
            if (O0 != null) {
                arb arbVar2 = new arb(O0);
                if (bn5Var != null) {
                    i04 i04Var = (i04) bn5Var;
                    zqbVar2 = arbVar2.c(i04Var.a(), i04Var.b(i4), tL_theme, i, true);
                } else {
                    zqbVar2 = null;
                }
                if (zqbVar2 != null) {
                    arbVar2.u(zqbVar2.a);
                }
                zqbVar = zqbVar2;
                i3 = arbVar2;
            }
            zqbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                zqbVar = (zqb) sparseArray.get(((i04) arrayList.get(i2)).e);
            }
            zqbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = brb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = brb.R0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((i04) arrayList.get(i2)).g = strArr[0];
        if (zqbVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            zqbVar.d(sparseIntArray, clone);
            fsb fsbVar = this.c;
            if (fsbVar != null && !TextUtils.isEmpty(fsbVar.b) && (arbVar = zqbVar.b) != null && arbVar.b == null && !arbVar.o()) {
                zqb.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = brb.im;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((i04) arrayList.get(i2)).f = sparseIntArray4;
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
                fd4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((i04) this.f.get(i)).a();
    }

    public final arb i(int i) {
        return ((i04) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        i04 i04Var = (i04) this.f.get(i);
        TLRPC.ThemeSettings b = i04Var.b(i04Var.d);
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
                    ((i04) arrayList.get(i3)).h = f(g, brb.ra);
                    ((i04) arrayList.get(i3)).i = f(g, brb.rb);
                    ((i04) arrayList.get(i3)).j = f(g, brb.Fi);
                    ((i04) arrayList.get(i3)).k = g.get(brb.Ee, 0);
                    ((i04) arrayList.get(i3)).l = g.get(brb.Fe, 0);
                    ((i04) arrayList.get(i3)).m = g.get(brb.Ge, 0);
                    ((i04) arrayList.get(i3)).n = g.get(brb.He, 0);
                    g.get(brb.Ie, 0);
                    ((i04) arrayList.get(i3)).getClass();
                    if (((i04) arrayList.get(i3)).a != null && ((i04) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((i04) arrayList.get(i3)).e >= 0) {
                            i2 = ((i04) arrayList.get(i3)).e;
                        } else {
                            i2 = ((i04) arrayList.get(i3)).a.Z;
                        }
                        if (i2 == 99) {
                            ((i04) arrayList.get(i3)).k = -2368069;
                            ((i04) arrayList.get(i3)).l = -9722489;
                            ((i04) arrayList.get(i3)).m = -2762611;
                            ((i04) arrayList.get(i3)).n = -7817084;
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
        o(this.g, j.id, new h04(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) gg2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = g6f.b("thumb_" + h2);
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
        ep5 c = ep5.c(ad4.w(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.A1 = false;
        imageReceiver.d0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new h12(resultCallback, h2, (byte) 5);
        dp5.z().I(imageReceiver, null);
    }

    public j04(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public j04(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = fsb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        i04 i04Var = new i04();
        i04Var.c = tL_chatThemeUniqueGift;
        i04Var.d = 0;
        arrayList.add(i04Var);
        i04 i04Var2 = new i04();
        i04Var2.c = tL_chatThemeUniqueGift;
        i04Var2.d = 1;
        arrayList.add(i04Var2);
    }
}
