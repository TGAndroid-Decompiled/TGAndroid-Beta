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
public final class n04 {
    public static final int[] h = {ctb.ra, ctb.rb, ctb.Fi, ctb.Ee, ctb.Fe, ctb.Ge, ctb.He, ctb.Ie};
    public boolean a;
    public boolean b;
    public fub c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public n04(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new fub(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        m04 m04Var = new m04();
        m04Var.b = tL_theme;
        m04Var.d = 0;
        arrayList.add(m04Var);
        m04 m04Var2 = new m04();
        m04Var2.b = tL_theme;
        m04Var2.d = 1;
        arrayList.add(m04Var2);
    }

    public static n04 a(int i) {
        n04 n04Var = new n04(i);
        n04Var.e = "❌";
        n04Var.c = fub.d("❌");
        n04Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        n04Var.b = true;
        m04 m04Var = new m04();
        m04Var.a = d(true);
        ArrayList arrayList = n04Var.f;
        arrayList.add(m04Var);
        m04 m04Var2 = new m04();
        m04Var2.a = d(false);
        arrayList.add(m04Var2);
        return n04Var;
    }

    public static n04 b(int i) {
        n04 n04Var = new n04(i);
        n04Var.e = "🏠";
        n04Var.c = fub.d("🏠");
        n04Var.d = TLRPC.ChatTheme.ofEmoticon(n04Var.e);
        m04 m04Var = new m04();
        m04Var.a = ctb.O0("Blue");
        m04Var.e = 99;
        ArrayList arrayList = n04Var.f;
        arrayList.add(m04Var);
        m04 m04Var2 = new m04();
        m04Var2.a = ctb.O0("Day");
        m04Var2.e = 9;
        arrayList.add(m04Var2);
        m04 m04Var3 = new m04();
        m04Var3.a = ctb.O0("Night");
        m04Var3.e = 0;
        arrayList.add(m04Var3);
        m04 m04Var4 = new m04();
        m04Var4.a = ctb.O0("Dark Blue");
        m04Var4.e = 0;
        arrayList.add(m04Var4);
        return n04Var;
    }

    public static n04 c(int i, TLRPC.TL_theme tL_theme) {
        n04 n04Var = new n04(i);
        String str = tL_theme.emoticon;
        n04Var.e = str;
        n04Var.c = new fub(str, null);
        n04Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            m04 m04Var = new m04();
            m04Var.b = tL_theme;
            m04Var.d = i2;
            n04Var.f.add(m04Var);
        }
        return n04Var;
    }

    public static btb d(boolean z) {
        btb B0;
        String string;
        if (z) {
            B0 = ctb.J;
        } else {
            B0 = ctb.B0();
        }
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            B0 = ctb.O0(string);
            if (B0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                B0 = ctb.O0(str);
            }
        }
        return new btb(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return ctb.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        return ctb.D0(i);
    }

    public static void o(int i, long j, shc shcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            gl.d3(new kl3(i, b1d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new n72(shcVar, (byte) 1)));
            return;
        }
        dg2.e(i);
        dg2.s.c(new ht(j, new cu0(i, j, shcVar, wallPaper), (byte) 9));
    }

    public static void q(btb btbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        atb atbVar;
        if (btbVar != null) {
            if (i < 0 || (sparseArray = btbVar.b0) == null || ((atbVar = (atb) sparseArray.get(i)) != null && !atbVar.z)) {
                if (!btbVar.k().equals("Blue") || i != 99) {
                    if (!btbVar.k().equals("Day") || i != 9) {
                        if (!btbVar.k().equals("Night") || i != 0) {
                            if (btbVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (btbVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, btbVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return eyb.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return ov6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        atb atbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        btb btbVar;
        btb O0;
        atb atbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((m04) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        btb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((m04) arrayList.get(i2)).d;
            io5 io5Var = (io5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((m04) arrayList.get(i2)).b;
            if (io5Var != null) {
                O0 = ctb.O0(ctb.q0(((m04) io5Var).b(i4)));
            } else {
                O0 = ctb.O0("Blue");
            }
            if (O0 != null) {
                btb btbVar2 = new btb(O0);
                if (io5Var != null) {
                    m04 m04Var = (m04) io5Var;
                    atbVar2 = btbVar2.c(m04Var.a(), m04Var.b(i4), tL_theme, i, true);
                } else {
                    atbVar2 = null;
                }
                if (atbVar2 != null) {
                    btbVar2.u(atbVar2.a);
                }
                atbVar = atbVar2;
                i3 = btbVar2;
            }
            atbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                atbVar = (atb) sparseArray.get(((m04) arrayList.get(i2)).e);
            }
            atbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = ctb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = ctb.R0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((m04) arrayList.get(i2)).g = strArr[0];
        if (atbVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            atbVar.d(sparseIntArray, clone);
            fub fubVar = this.c;
            if (fubVar != null && !TextUtils.isEmpty(fubVar.b) && (btbVar = atbVar.b) != null && btbVar.b == null && !btbVar.o()) {
                atb.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = ctb.im;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((m04) arrayList.get(i2)).f = sparseIntArray4;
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
                ae4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((m04) this.f.get(i)).a();
    }

    public final btb i(int i) {
        return ((m04) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        m04 m04Var = (m04) this.f.get(i);
        TLRPC.ThemeSettings b = m04Var.b(m04Var.d);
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
                    ((m04) arrayList.get(i3)).h = f(g, ctb.ra);
                    ((m04) arrayList.get(i3)).i = f(g, ctb.rb);
                    ((m04) arrayList.get(i3)).j = f(g, ctb.Fi);
                    ((m04) arrayList.get(i3)).k = g.get(ctb.Ee, 0);
                    ((m04) arrayList.get(i3)).l = g.get(ctb.Fe, 0);
                    ((m04) arrayList.get(i3)).m = g.get(ctb.Ge, 0);
                    ((m04) arrayList.get(i3)).n = g.get(ctb.He, 0);
                    g.get(ctb.Ie, 0);
                    ((m04) arrayList.get(i3)).getClass();
                    if (((m04) arrayList.get(i3)).a != null && ((m04) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((m04) arrayList.get(i3)).e >= 0) {
                            i2 = ((m04) arrayList.get(i3)).e;
                        } else {
                            i2 = ((m04) arrayList.get(i3)).a.Z;
                        }
                        if (i2 == 99) {
                            ((m04) arrayList.get(i3)).k = -2368069;
                            ((m04) arrayList.get(i3)).l = -9722489;
                            ((m04) arrayList.get(i3)).m = -2762611;
                            ((m04) arrayList.get(i3)).n = -7817084;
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
        o(this.g, j.id, new l04(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) dg2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = s8f.b("thumb_" + h2);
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
        jq5 c = jq5.c(vd4.x(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.A1 = false;
        imageReceiver.d0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new u02(resultCallback, h2, (byte) 5);
        iq5.z().I(imageReceiver, null);
    }

    public n04(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public n04(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = fub.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        m04 m04Var = new m04();
        m04Var.c = tL_chatThemeUniqueGift;
        m04Var.d = 0;
        arrayList.add(m04Var);
        m04 m04Var2 = new m04();
        m04Var2.c = tL_chatThemeUniqueGift;
        m04Var2.d = 1;
        arrayList.add(m04Var2);
    }
}
