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
public final class qz3 {
    public static final int[] h = {xrb.ra, xrb.rb, xrb.Fi, xrb.Ee, xrb.Fe, xrb.Ge, xrb.He, xrb.Ie};
    public boolean a;
    public boolean b;
    public atb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public qz3(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new atb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        pz3 pz3Var = new pz3();
        pz3Var.b = tL_theme;
        pz3Var.d = 0;
        arrayList.add(pz3Var);
        pz3 pz3Var2 = new pz3();
        pz3Var2.b = tL_theme;
        pz3Var2.d = 1;
        arrayList.add(pz3Var2);
    }

    public static qz3 a(int i) {
        qz3 qz3Var = new qz3(i);
        qz3Var.e = "❌";
        qz3Var.c = atb.d("❌");
        qz3Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        qz3Var.b = true;
        pz3 pz3Var = new pz3();
        pz3Var.a = d(true);
        ArrayList arrayList = qz3Var.f;
        arrayList.add(pz3Var);
        pz3 pz3Var2 = new pz3();
        pz3Var2.a = d(false);
        arrayList.add(pz3Var2);
        return qz3Var;
    }

    public static qz3 b(int i) {
        qz3 qz3Var = new qz3(i);
        qz3Var.e = "🏠";
        qz3Var.c = atb.d("🏠");
        qz3Var.d = TLRPC.ChatTheme.ofEmoticon(qz3Var.e);
        pz3 pz3Var = new pz3();
        pz3Var.a = xrb.O0("Blue");
        pz3Var.e = 99;
        ArrayList arrayList = qz3Var.f;
        arrayList.add(pz3Var);
        pz3 pz3Var2 = new pz3();
        pz3Var2.a = xrb.O0("Day");
        pz3Var2.e = 9;
        arrayList.add(pz3Var2);
        pz3 pz3Var3 = new pz3();
        pz3Var3.a = xrb.O0("Night");
        pz3Var3.e = 0;
        arrayList.add(pz3Var3);
        pz3 pz3Var4 = new pz3();
        pz3Var4.a = xrb.O0("Dark Blue");
        pz3Var4.e = 0;
        arrayList.add(pz3Var4);
        return qz3Var;
    }

    public static qz3 c(int i, TLRPC.TL_theme tL_theme) {
        qz3 qz3Var = new qz3(i);
        String str = tL_theme.emoticon;
        qz3Var.e = str;
        qz3Var.c = new atb(str, null);
        qz3Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            pz3 pz3Var = new pz3();
            pz3Var.b = tL_theme;
            pz3Var.d = i2;
            qz3Var.f.add(pz3Var);
        }
        return qz3Var;
    }

    public static wrb d(boolean z) {
        wrb B0;
        String string;
        if (z) {
            B0 = xrb.J;
        } else {
            B0 = xrb.B0();
        }
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            B0 = xrb.O0(string);
            if (B0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                B0 = xrb.O0(str);
            }
        }
        return new wrb(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return xrb.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
        return xrb.D0(i);
    }

    public static void o(int i, long j, ngc ngcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            hl.d3(new sk3(i, yzc.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new t62(ngcVar, (byte) 1)));
            return;
        }
        kf2.e(i);
        kf2.s.c(new jt(j, new qt0(i, j, ngcVar, wallPaper), (byte) 9));
    }

    public static void q(wrb wrbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        vrb vrbVar;
        if (wrbVar != null) {
            if (i < 0 || (sparseArray = wrbVar.b0) == null || ((vrbVar = (vrb) sparseArray.get(i)) != null && !vrbVar.z)) {
                if (!wrbVar.k().equals("Blue") || i != 99) {
                    if (!wrbVar.k().equals("Day") || i != 9) {
                        if (!wrbVar.k().equals("Night") || i != 0) {
                            if (wrbVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (wrbVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, wrbVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return ywb.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return qu6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        vrb vrbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        wrb wrbVar;
        wrb O0;
        vrb vrbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((pz3) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        wrb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((pz3) arrayList.get(i2)).d;
            kn5 kn5Var = (kn5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((pz3) arrayList.get(i2)).b;
            if (kn5Var != null) {
                O0 = xrb.O0(xrb.q0(((pz3) kn5Var).b(i4)));
            } else {
                O0 = xrb.O0("Blue");
            }
            if (O0 != null) {
                wrb wrbVar2 = new wrb(O0);
                if (kn5Var != null) {
                    pz3 pz3Var = (pz3) kn5Var;
                    vrbVar2 = wrbVar2.c(pz3Var.a(), pz3Var.b(i4), tL_theme, i, true);
                } else {
                    vrbVar2 = null;
                }
                if (vrbVar2 != null) {
                    wrbVar2.u(vrbVar2.a);
                }
                vrbVar = vrbVar2;
                i3 = wrbVar2;
            }
            vrbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                vrbVar = (vrb) sparseArray.get(((pz3) arrayList.get(i2)).e);
            }
            vrbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = xrb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = xrb.R0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((pz3) arrayList.get(i2)).g = strArr[0];
        if (vrbVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            vrbVar.d(sparseIntArray, clone);
            atb atbVar = this.c;
            if (atbVar != null && !TextUtils.isEmpty(atbVar.b) && (wrbVar = vrbVar.b) != null && wrbVar.b == null && !wrbVar.o()) {
                vrb.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = xrb.im;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((pz3) arrayList.get(i2)).f = sparseIntArray4;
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
                ed4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((pz3) this.f.get(i)).a();
    }

    public final wrb i(int i) {
        return ((pz3) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        pz3 pz3Var = (pz3) this.f.get(i);
        TLRPC.ThemeSettings b = pz3Var.b(pz3Var.d);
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
                    ((pz3) arrayList.get(i3)).h = f(g, xrb.ra);
                    ((pz3) arrayList.get(i3)).i = f(g, xrb.rb);
                    ((pz3) arrayList.get(i3)).j = f(g, xrb.Fi);
                    ((pz3) arrayList.get(i3)).k = g.get(xrb.Ee, 0);
                    ((pz3) arrayList.get(i3)).l = g.get(xrb.Fe, 0);
                    ((pz3) arrayList.get(i3)).m = g.get(xrb.Ge, 0);
                    ((pz3) arrayList.get(i3)).n = g.get(xrb.He, 0);
                    g.get(xrb.Ie, 0);
                    ((pz3) arrayList.get(i3)).getClass();
                    if (((pz3) arrayList.get(i3)).a != null && ((pz3) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((pz3) arrayList.get(i3)).e >= 0) {
                            i2 = ((pz3) arrayList.get(i3)).e;
                        } else {
                            i2 = ((pz3) arrayList.get(i3)).a.Z;
                        }
                        if (i2 == 99) {
                            ((pz3) arrayList.get(i3)).k = -2368069;
                            ((pz3) arrayList.get(i3)).l = -9722489;
                            ((pz3) arrayList.get(i3)).m = -2762611;
                            ((pz3) arrayList.get(i3)).n = -7817084;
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
        o(this.g, j.id, new oz3(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) kf2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = n7f.b("thumb_" + h2);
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
        mp5 c = mp5.c(zc4.x(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.A1 = false;
        imageReceiver.d0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new l02(resultCallback, h2, (byte) 5);
        lp5.z().I(imageReceiver, null);
    }

    public qz3(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public qz3(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = atb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        pz3 pz3Var = new pz3();
        pz3Var.c = tL_chatThemeUniqueGift;
        pz3Var.d = 0;
        arrayList.add(pz3Var);
        pz3 pz3Var2 = new pz3();
        pz3Var2.c = tL_chatThemeUniqueGift;
        pz3Var2.d = 1;
        arrayList.add(pz3Var2);
    }
}
