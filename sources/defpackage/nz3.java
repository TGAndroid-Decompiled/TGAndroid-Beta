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
public final class nz3 {
    public static final int[] h = {pqb.ra, pqb.rb, pqb.Fi, pqb.Ee, pqb.Fe, pqb.Ge, pqb.He, pqb.Ie};
    public boolean a;
    public boolean b;
    public srb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public nz3(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new srb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        mz3 mz3Var = new mz3();
        mz3Var.b = tL_theme;
        mz3Var.d = 0;
        arrayList.add(mz3Var);
        mz3 mz3Var2 = new mz3();
        mz3Var2.b = tL_theme;
        mz3Var2.d = 1;
        arrayList.add(mz3Var2);
    }

    public static nz3 a(int i) {
        nz3 nz3Var = new nz3(i);
        nz3Var.e = "❌";
        nz3Var.c = srb.d("❌");
        nz3Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        nz3Var.b = true;
        mz3 mz3Var = new mz3();
        mz3Var.a = d(true);
        ArrayList arrayList = nz3Var.f;
        arrayList.add(mz3Var);
        mz3 mz3Var2 = new mz3();
        mz3Var2.a = d(false);
        arrayList.add(mz3Var2);
        return nz3Var;
    }

    public static nz3 b(int i) {
        nz3 nz3Var = new nz3(i);
        nz3Var.e = "🏠";
        nz3Var.c = srb.d("🏠");
        nz3Var.d = TLRPC.ChatTheme.ofEmoticon(nz3Var.e);
        mz3 mz3Var = new mz3();
        mz3Var.a = pqb.O0("Blue");
        mz3Var.e = 99;
        ArrayList arrayList = nz3Var.f;
        arrayList.add(mz3Var);
        mz3 mz3Var2 = new mz3();
        mz3Var2.a = pqb.O0("Day");
        mz3Var2.e = 9;
        arrayList.add(mz3Var2);
        mz3 mz3Var3 = new mz3();
        mz3Var3.a = pqb.O0("Night");
        mz3Var3.e = 0;
        arrayList.add(mz3Var3);
        mz3 mz3Var4 = new mz3();
        mz3Var4.a = pqb.O0("Dark Blue");
        mz3Var4.e = 0;
        arrayList.add(mz3Var4);
        return nz3Var;
    }

    public static nz3 c(int i, TLRPC.TL_theme tL_theme) {
        nz3 nz3Var = new nz3(i);
        String str = tL_theme.emoticon;
        nz3Var.e = str;
        nz3Var.c = new srb(str, null);
        nz3Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            mz3 mz3Var = new mz3();
            mz3Var.b = tL_theme;
            mz3Var.d = i2;
            nz3Var.f.add(mz3Var);
        }
        return nz3Var;
    }

    public static oqb d(boolean z) {
        oqb B0;
        String string;
        if (z) {
            B0 = pqb.J;
        } else {
            B0 = pqb.B0();
        }
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            B0 = pqb.O0(string);
            if (B0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                B0 = pqb.O0(str);
            }
        }
        return new oqb(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return pqb.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
        return pqb.D0(i);
    }

    public static void o(int i, long j, gfc gfcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            gl.d3(new qk3(i, gyc.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new s62(gfcVar, (byte) 1)));
            return;
        }
        jf2.e(i);
        jf2.s.c(new jt(j, new qt0(i, j, gfcVar, wallPaper), (byte) 9));
    }

    public static void q(oqb oqbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        nqb nqbVar;
        if (oqbVar != null) {
            if (i < 0 || (sparseArray = oqbVar.b0) == null || ((nqbVar = (nqb) sparseArray.get(i)) != null && !nqbVar.z)) {
                if (!oqbVar.k().equals("Blue") || i != 99) {
                    if (!oqbVar.k().equals("Day") || i != 9) {
                        if (!oqbVar.k().equals("Night") || i != 0) {
                            if (oqbVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (oqbVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, oqbVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return svb.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return ot6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        nqb nqbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        oqb oqbVar;
        oqb O0;
        nqb nqbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((mz3) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        oqb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((mz3) arrayList.get(i2)).d;
            gm5 gm5Var = (gm5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((mz3) arrayList.get(i2)).b;
            if (gm5Var != null) {
                O0 = pqb.O0(pqb.q0(((mz3) gm5Var).b(i4)));
            } else {
                O0 = pqb.O0("Blue");
            }
            if (O0 != null) {
                oqb oqbVar2 = new oqb(O0);
                if (gm5Var != null) {
                    mz3 mz3Var = (mz3) gm5Var;
                    nqbVar2 = oqbVar2.c(mz3Var.a(), mz3Var.b(i4), tL_theme, i, true);
                } else {
                    nqbVar2 = null;
                }
                if (nqbVar2 != null) {
                    oqbVar2.u(nqbVar2.a);
                }
                nqbVar = nqbVar2;
                i3 = oqbVar2;
            }
            nqbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                nqbVar = (nqb) sparseArray.get(((mz3) arrayList.get(i2)).e);
            }
            nqbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = pqb.R0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = pqb.R0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((mz3) arrayList.get(i2)).g = strArr[0];
        if (nqbVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            nqbVar.d(sparseIntArray, clone);
            srb srbVar = this.c;
            if (srbVar != null && !TextUtils.isEmpty(srbVar.b) && (oqbVar = nqbVar.b) != null && oqbVar.b == null && !oqbVar.o()) {
                nqb.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = pqb.im;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((mz3) arrayList.get(i2)).f = sparseIntArray4;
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
                yc4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((mz3) this.f.get(i)).a();
    }

    public final oqb i(int i) {
        return ((mz3) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        mz3 mz3Var = (mz3) this.f.get(i);
        TLRPC.ThemeSettings b = mz3Var.b(mz3Var.d);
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
                    ((mz3) arrayList.get(i3)).h = f(g, pqb.ra);
                    ((mz3) arrayList.get(i3)).i = f(g, pqb.rb);
                    ((mz3) arrayList.get(i3)).j = f(g, pqb.Fi);
                    ((mz3) arrayList.get(i3)).k = g.get(pqb.Ee, 0);
                    ((mz3) arrayList.get(i3)).l = g.get(pqb.Fe, 0);
                    ((mz3) arrayList.get(i3)).m = g.get(pqb.Ge, 0);
                    ((mz3) arrayList.get(i3)).n = g.get(pqb.He, 0);
                    g.get(pqb.Ie, 0);
                    ((mz3) arrayList.get(i3)).getClass();
                    if (((mz3) arrayList.get(i3)).a != null && ((mz3) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((mz3) arrayList.get(i3)).e >= 0) {
                            i2 = ((mz3) arrayList.get(i3)).e;
                        } else {
                            i2 = ((mz3) arrayList.get(i3)).a.Z;
                        }
                        if (i2 == 99) {
                            ((mz3) arrayList.get(i3)).k = -2368069;
                            ((mz3) arrayList.get(i3)).l = -9722489;
                            ((mz3) arrayList.get(i3)).m = -2762611;
                            ((mz3) arrayList.get(i3)).n = -7817084;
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
        o(this.g, j.id, new lz3(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) jf2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = u5f.b("thumb_" + h2);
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
        io5 c = io5.c(tc4.x(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.A1 = false;
        imageReceiver.d0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new l02(resultCallback, h2, (byte) 5);
        ho5.z().I(imageReceiver, null);
    }

    public nz3(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public nz3(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = srb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        mz3 mz3Var = new mz3();
        mz3Var.c = tL_chatThemeUniqueGift;
        mz3Var.d = 0;
        arrayList.add(mz3Var);
        mz3 mz3Var2 = new mz3();
        mz3Var2.c = tL_chatThemeUniqueGift;
        mz3Var2.d = 1;
        arrayList.add(mz3Var2);
    }
}
