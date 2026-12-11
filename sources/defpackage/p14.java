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
public final class p14 {
    public static final int[] h = {jwb.ra, jwb.rb, jwb.Di, jwb.Ee, jwb.Fe, jwb.Ge, jwb.He, jwb.Ie};
    public boolean a;
    public boolean b;
    public mxb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public p14(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new mxb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        o14 o14Var = new o14();
        o14Var.b = tL_theme;
        o14Var.d = 0;
        arrayList.add(o14Var);
        o14 o14Var2 = new o14();
        o14Var2.b = tL_theme;
        o14Var2.d = 1;
        arrayList.add(o14Var2);
    }

    public static p14 a(int i) {
        p14 p14Var = new p14(i);
        p14Var.e = "❌";
        p14Var.c = mxb.d("❌");
        p14Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        p14Var.b = true;
        o14 o14Var = new o14();
        o14Var.a = d(true);
        ArrayList arrayList = p14Var.f;
        arrayList.add(o14Var);
        o14 o14Var2 = new o14();
        o14Var2.a = d(false);
        arrayList.add(o14Var2);
        return p14Var;
    }

    public static p14 b(int i) {
        p14 p14Var = new p14(i);
        p14Var.e = "🏠";
        p14Var.c = mxb.d("🏠");
        p14Var.d = TLRPC.ChatTheme.ofEmoticon(p14Var.e);
        o14 o14Var = new o14();
        o14Var.a = jwb.P0("Blue");
        o14Var.e = 99;
        ArrayList arrayList = p14Var.f;
        arrayList.add(o14Var);
        o14 o14Var2 = new o14();
        o14Var2.a = jwb.P0("Day");
        o14Var2.e = 9;
        arrayList.add(o14Var2);
        o14 o14Var3 = new o14();
        o14Var3.a = jwb.P0("Night");
        o14Var3.e = 0;
        arrayList.add(o14Var3);
        o14 o14Var4 = new o14();
        o14Var4.a = jwb.P0("Dark Blue");
        o14Var4.e = 0;
        arrayList.add(o14Var4);
        return p14Var;
    }

    public static p14 c(int i, TLRPC.TL_theme tL_theme) {
        p14 p14Var = new p14(i);
        String str = tL_theme.emoticon;
        p14Var.e = str;
        p14Var.c = new mxb(str, null);
        p14Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            o14 o14Var = new o14();
            o14Var.b = tL_theme;
            o14Var.d = i2;
            p14Var.f.add(o14Var);
        }
        return p14Var;
    }

    public static iwb d(boolean z) {
        iwb C0;
        String string;
        if (z) {
            C0 = jwb.J;
        } else {
            C0 = jwb.C0();
        }
        if (z != C0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            C0 = jwb.P0(string);
            if (C0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                C0 = jwb.P0(str);
            }
        }
        return new iwb(C0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return jwb.E0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        return jwb.E0(i);
    }

    public static void o(int i, long j, xkc xkcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            am.f3(new mm3(i, g4d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new g82(xkcVar, (byte) 1)));
            return;
        }
        yg2.e(i);
        yg2.s.b(new gu(j, new zu0(i, j, xkcVar, wallPaper), (byte) 9));
    }

    public static void q(iwb iwbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        hwb hwbVar;
        if (iwbVar != null) {
            if (i < 0 || (sparseArray = iwbVar.b0) == null || ((hwbVar = (hwb) sparseArray.get(i)) != null && !hwbVar.z)) {
                if (!iwbVar.k().equals("Blue") || i != 99) {
                    if (!iwbVar.k().equals("Day") || i != 9) {
                        if (!iwbVar.k().equals("Night") || i != 0) {
                            if (iwbVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (iwbVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, iwbVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return j1c.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return rx6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        hwb hwbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        iwb iwbVar;
        iwb P0;
        hwb hwbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((o14) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        iwb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((o14) arrayList.get(i2)).d;
            tq5 tq5Var = (tq5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((o14) arrayList.get(i2)).b;
            if (tq5Var != null) {
                P0 = jwb.P0(jwb.q0(((o14) tq5Var).b(i4)));
            } else {
                P0 = jwb.P0("Blue");
            }
            if (P0 != null) {
                iwb iwbVar2 = new iwb(P0);
                if (tq5Var != null) {
                    o14 o14Var = (o14) tq5Var;
                    hwbVar2 = iwbVar2.c(o14Var.a(), o14Var.b(i4), tL_theme, i, true);
                } else {
                    hwbVar2 = null;
                }
                if (hwbVar2 != null) {
                    iwbVar2.u(hwbVar2.a);
                }
                hwbVar = hwbVar2;
                i3 = iwbVar2;
            }
            hwbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                hwbVar = (hwb) sparseArray.get(((o14) arrayList.get(i2)).e);
            }
            hwbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = jwb.S0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = jwb.S0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((o14) arrayList.get(i2)).g = strArr[0];
        if (hwbVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            hwbVar.d(sparseIntArray, clone);
            mxb mxbVar = this.c;
            if (mxbVar != null && !TextUtils.isEmpty(mxbVar.b) && (iwbVar = hwbVar.b) != null && iwbVar.b == null && !iwbVar.o()) {
                hwb.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = jwb.gm;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((o14) arrayList.get(i2)).f = sparseIntArray4;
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
                lf4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((o14) this.f.get(i)).a();
    }

    public final iwb i(int i) {
        return ((o14) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        o14 o14Var = (o14) this.f.get(i);
        TLRPC.ThemeSettings b = o14Var.b(o14Var.d);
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
                    ((o14) arrayList.get(i3)).h = f(g, jwb.ra);
                    ((o14) arrayList.get(i3)).i = f(g, jwb.rb);
                    ((o14) arrayList.get(i3)).j = f(g, jwb.Di);
                    ((o14) arrayList.get(i3)).k = g.get(jwb.Ee, 0);
                    ((o14) arrayList.get(i3)).l = g.get(jwb.Fe, 0);
                    ((o14) arrayList.get(i3)).m = g.get(jwb.Ge, 0);
                    ((o14) arrayList.get(i3)).n = g.get(jwb.He, 0);
                    g.get(jwb.Ie, 0);
                    ((o14) arrayList.get(i3)).getClass();
                    if (((o14) arrayList.get(i3)).a != null && ((o14) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((o14) arrayList.get(i3)).e >= 0) {
                            i2 = ((o14) arrayList.get(i3)).e;
                        } else {
                            i2 = ((o14) arrayList.get(i3)).a.Z;
                        }
                        if (i2 == 99) {
                            ((o14) arrayList.get(i3)).k = -2368069;
                            ((o14) arrayList.get(i3)).l = -9722489;
                            ((o14) arrayList.get(i3)).m = -2762611;
                            ((o14) arrayList.get(i3)).n = -7817084;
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
        o(this.g, j.id, new n14(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) yg2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = ccf.b("thumb_" + h2);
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
        vs5 c = vs5.c(gf4.x(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.A1 = false;
        imageReceiver.d0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new m12(resultCallback, h2, (byte) 5);
        us5.z().J(imageReceiver, null);
    }

    public p14(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public p14(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = mxb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        o14 o14Var = new o14();
        o14Var.c = tL_chatThemeUniqueGift;
        o14Var.d = 0;
        arrayList.add(o14Var);
        o14 o14Var2 = new o14();
        o14Var2.c = tL_chatThemeUniqueGift;
        o14Var2.d = 1;
        arrayList.add(o14Var2);
    }
}
