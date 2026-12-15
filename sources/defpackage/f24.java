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
public final class f24 {
    public static final int[] h = {gyb.la, gyb.lb, gyb.xi, gyb.ye, gyb.ze, gyb.Ae, gyb.Be, gyb.Ce};
    public boolean a;
    public boolean b;
    public nzb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public f24(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new nzb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        e24 e24Var = new e24();
        e24Var.b = tL_theme;
        e24Var.d = 0;
        arrayList.add(e24Var);
        e24 e24Var2 = new e24();
        e24Var2.b = tL_theme;
        e24Var2.d = 1;
        arrayList.add(e24Var2);
    }

    public static f24 a(int i) {
        f24 f24Var = new f24(i);
        f24Var.e = "❌";
        f24Var.c = nzb.d("❌");
        f24Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        f24Var.b = true;
        e24 e24Var = new e24();
        e24Var.a = d(true);
        ArrayList arrayList = f24Var.f;
        arrayList.add(e24Var);
        e24 e24Var2 = new e24();
        e24Var2.a = d(false);
        arrayList.add(e24Var2);
        return f24Var;
    }

    public static f24 b(int i) {
        f24 f24Var = new f24(i);
        f24Var.e = "🏠";
        f24Var.c = nzb.d("🏠");
        f24Var.d = TLRPC.ChatTheme.ofEmoticon(f24Var.e);
        e24 e24Var = new e24();
        e24Var.a = gyb.O0("Blue");
        e24Var.e = 99;
        ArrayList arrayList = f24Var.f;
        arrayList.add(e24Var);
        e24 e24Var2 = new e24();
        e24Var2.a = gyb.O0("Day");
        e24Var2.e = 9;
        arrayList.add(e24Var2);
        e24 e24Var3 = new e24();
        e24Var3.a = gyb.O0("Night");
        e24Var3.e = 0;
        arrayList.add(e24Var3);
        e24 e24Var4 = new e24();
        e24Var4.a = gyb.O0("Dark Blue");
        e24Var4.e = 0;
        arrayList.add(e24Var4);
        return f24Var;
    }

    public static f24 c(int i, TLRPC.TL_theme tL_theme) {
        f24 f24Var = new f24(i);
        String str = tL_theme.emoticon;
        f24Var.e = str;
        f24Var.c = new nzb(str, null);
        f24Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            e24 e24Var = new e24();
            e24Var.b = tL_theme;
            e24Var.d = i2;
            f24Var.f.add(e24Var);
        }
        return f24Var;
    }

    public static fyb d(boolean z) {
        fyb A0;
        String string;
        if (z) {
            A0 = gyb.J;
        } else {
            A0 = gyb.A0();
        }
        if (z != A0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            A0 = gyb.O0(string);
            if (A0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                A0 = gyb.O0(str);
            }
        }
        return new fyb(A0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return gyb.C0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
        return gyb.C0(i);
    }

    public static void o(int i, long j, cnc cncVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            bm.f3(new zm3(i, n6d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new g82(cncVar, (byte) 1)));
            return;
        }
        hh2.e(i);
        hh2.s.b(new hu(j, new zu0(i, j, cncVar, wallPaper), (byte) 9));
    }

    public static void q(fyb fybVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        eyb eybVar;
        if (fybVar != null) {
            if (i < 0 || (sparseArray = fybVar.b0) == null || ((eybVar = (eyb) sparseArray.get(i)) != null && !eybVar.z)) {
                if (!fybVar.k().equals("Blue") || i != 99) {
                    if (!fybVar.k().equals("Day") || i != 9) {
                        if (!fybVar.k().equals("Night") || i != 0) {
                            if (fybVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (fybVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, fybVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return n3c.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return sy6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        eyb eybVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        fyb fybVar;
        fyb O0;
        eyb eybVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((e24) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        fyb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((e24) arrayList.get(i2)).d;
            tr5 tr5Var = (tr5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((e24) arrayList.get(i2)).b;
            if (tr5Var != null) {
                O0 = gyb.O0(gyb.o0(((e24) tr5Var).b(i4)));
            } else {
                O0 = gyb.O0("Blue");
            }
            if (O0 != null) {
                fyb fybVar2 = new fyb(O0);
                if (tr5Var != null) {
                    e24 e24Var = (e24) tr5Var;
                    eybVar2 = fybVar2.c(e24Var.a(), e24Var.b(i4), tL_theme, i, true);
                } else {
                    eybVar2 = null;
                }
                if (eybVar2 != null) {
                    fybVar2.u(eybVar2.a);
                }
                eybVar = eybVar2;
                i3 = fybVar2;
            }
            eybVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                eybVar = (eyb) sparseArray.get(((e24) arrayList.get(i2)).e);
            }
            eybVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = gyb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = gyb.R0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((e24) arrayList.get(i2)).g = strArr[0];
        if (eybVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            eybVar.d(sparseIntArray, clone);
            nzb nzbVar = this.c;
            if (nzbVar != null && !TextUtils.isEmpty(nzbVar.b) && (fybVar = eybVar.b) != null && fybVar.b == null && !fybVar.o()) {
                eyb.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = gyb.am;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((e24) arrayList.get(i2)).f = sparseIntArray4;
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
                cg4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((e24) this.f.get(i)).a();
    }

    public final fyb i(int i) {
        return ((e24) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        e24 e24Var = (e24) this.f.get(i);
        TLRPC.ThemeSettings b = e24Var.b(e24Var.d);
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
                    ((e24) arrayList.get(i3)).h = f(g, gyb.la);
                    ((e24) arrayList.get(i3)).i = f(g, gyb.lb);
                    ((e24) arrayList.get(i3)).j = f(g, gyb.xi);
                    ((e24) arrayList.get(i3)).k = g.get(gyb.ye, 0);
                    ((e24) arrayList.get(i3)).l = g.get(gyb.ze, 0);
                    ((e24) arrayList.get(i3)).m = g.get(gyb.Ae, 0);
                    ((e24) arrayList.get(i3)).n = g.get(gyb.Be, 0);
                    g.get(gyb.Ce, 0);
                    ((e24) arrayList.get(i3)).getClass();
                    if (((e24) arrayList.get(i3)).a != null && ((e24) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((e24) arrayList.get(i3)).e >= 0) {
                            i2 = ((e24) arrayList.get(i3)).e;
                        } else {
                            i2 = ((e24) arrayList.get(i3)).a.Z;
                        }
                        if (i2 == 99) {
                            ((e24) arrayList.get(i3)).k = -2368069;
                            ((e24) arrayList.get(i3)).l = -9722489;
                            ((e24) arrayList.get(i3)).m = -2762611;
                            ((e24) arrayList.get(i3)).n = -7817084;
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
        o(this.g, j.id, new d24(resultCallback, h2, (byte) 0), j);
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
            bitmap = kef.b("thumb_" + h2);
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
        vt5 c = vt5.c(xf4.x(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.A1 = false;
        imageReceiver.d0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new m12(resultCallback, h2, (byte) 5);
        ut5.z().J(imageReceiver, null);
    }

    public f24(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public f24(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = nzb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        e24 e24Var = new e24();
        e24Var.c = tL_chatThemeUniqueGift;
        e24Var.d = 0;
        arrayList.add(e24Var);
        e24 e24Var2 = new e24();
        e24Var2.c = tL_chatThemeUniqueGift;
        e24Var2.d = 1;
        arrayList.add(e24Var2);
    }
}
