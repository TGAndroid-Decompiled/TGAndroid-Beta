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
public final class b64 {
    public static final int[] h = {ord.la, ord.lb, ord.xi, ord.ye, ord.ze, ord.Ae, ord.Be, ord.Ce};
    public boolean a;
    public boolean b;
    public vsd c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public b64(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new vsd(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        a64 a64Var = new a64();
        a64Var.b = tL_theme;
        a64Var.d = 0;
        arrayList.add(a64Var);
        a64 a64Var2 = new a64();
        a64Var2.b = tL_theme;
        a64Var2.d = 1;
        arrayList.add(a64Var2);
    }

    public static b64 a(int i) {
        b64 b64Var = new b64(i);
        b64Var.e = "❌";
        b64Var.c = vsd.d("❌");
        b64Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        b64Var.b = true;
        a64 a64Var = new a64();
        a64Var.a = d(true);
        ArrayList arrayList = b64Var.f;
        arrayList.add(a64Var);
        a64 a64Var2 = new a64();
        a64Var2.a = d(false);
        arrayList.add(a64Var2);
        return b64Var;
    }

    public static b64 b(int i) {
        b64 b64Var = new b64(i);
        b64Var.e = "🏠";
        b64Var.c = vsd.d("🏠");
        b64Var.d = TLRPC.ChatTheme.ofEmoticon(b64Var.e);
        a64 a64Var = new a64();
        a64Var.a = ord.Q0("Blue");
        a64Var.e = 99;
        ArrayList arrayList = b64Var.f;
        arrayList.add(a64Var);
        a64 a64Var2 = new a64();
        a64Var2.a = ord.Q0("Day");
        a64Var2.e = 9;
        arrayList.add(a64Var2);
        a64 a64Var3 = new a64();
        a64Var3.a = ord.Q0("Night");
        a64Var3.e = 0;
        arrayList.add(a64Var3);
        a64 a64Var4 = new a64();
        a64Var4.a = ord.Q0("Dark Blue");
        a64Var4.e = 0;
        arrayList.add(a64Var4);
        return b64Var;
    }

    public static b64 c(int i, TLRPC.TL_theme tL_theme) {
        b64 b64Var = new b64(i);
        String str = tL_theme.emoticon;
        b64Var.e = str;
        b64Var.c = new vsd(str, null);
        b64Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            a64 a64Var = new a64();
            a64Var.b = tL_theme;
            a64Var.d = i2;
            b64Var.f.add(a64Var);
        }
        return b64Var;
    }

    public static nrd d(boolean z) {
        nrd B0;
        String string;
        if (z) {
            B0 = ord.J;
        } else {
            B0 = ord.B0();
        }
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            B0 = ord.Q0(string);
            if (B0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                B0 = ord.Q0(str);
            }
        }
        return new nrd(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return ord.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
        return ord.D0(i);
    }

    public static void p(int i, long j, qhe qheVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            an.h3(new mq3(i, r2f.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new z92(qheVar, (byte) 1)));
            return;
        }
        fj2.e(i);
        fj2.s.b(new hv(j, new hw0(i, j, qheVar, wallPaper), (byte) 9));
    }

    public static void r(nrd nrdVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        mrd mrdVar;
        if (nrdVar != null) {
            if (i < 0 || (sparseArray = nrdVar.e0) == null || ((mrdVar = (mrd) sparseArray.get(i)) != null && !mrdVar.z)) {
                if (!nrdVar.k().equals("Blue") || i != 99) {
                    if (!nrdVar.k().equals("Day") || i != 9) {
                        if (!nrdVar.k().equals("Night") || i != 0) {
                            if (nrdVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (nrdVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, nrdVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return fxd.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return q57.e0(this.g).W(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        mrd mrdVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        nrd nrdVar;
        nrd Q0;
        mrd mrdVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((a64) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        nrd j = j(i2);
        if (j == null) {
            int i3 = ((a64) arrayList.get(i2)).d;
            jx5 jx5Var = (jx5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((a64) arrayList.get(i2)).b;
            if (jx5Var != null) {
                Q0 = ord.Q0(ord.p0(((a64) jx5Var).b(i3)));
            } else {
                Q0 = ord.Q0("Blue");
            }
            if (Q0 != null) {
                nrd nrdVar2 = new nrd(Q0);
                if (jx5Var != null) {
                    a64 a64Var = (a64) jx5Var;
                    mrdVar2 = nrdVar2.c(a64Var.a(), a64Var.b(i3), tL_theme, i, true);
                } else {
                    mrdVar2 = null;
                }
                if (mrdVar2 != null) {
                    nrdVar2.u(mrdVar2.a);
                }
                mrdVar = mrdVar2;
                j = nrdVar2;
            }
            mrdVar = null;
        } else {
            SparseArray sparseArray = j.e0;
            if (sparseArray != null) {
                mrdVar = (mrd) sparseArray.get(((a64) arrayList.get(i2)).e);
            }
            mrdVar = null;
        }
        if (j == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (j.b != null) {
            sparseIntArray = ord.T0(new File(j.b), null, strArr);
        } else {
            String str = j.d;
            if (str != null) {
                sparseIntArray = ord.T0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i4 = 0;
        ((a64) arrayList.get(i2)).g = strArr[0];
        if (mrdVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            mrdVar.d(sparseIntArray, clone);
            vsd vsdVar = this.c;
            if (vsdVar != null && !TextUtils.isEmpty(vsdVar.b) && (nrdVar = mrdVar.b) != null && nrdVar.b == null && !nrdVar.o()) {
                mrd.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = ord.am;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((a64) arrayList.get(i2)).f = sparseIntArray4;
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
                mk4.g(e, true);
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
        return ((a64) this.f.get(i)).a();
    }

    public final nrd j(int i) {
        return ((a64) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper k(int i) {
        a64 a64Var = (a64) this.f.get(i);
        TLRPC.ThemeSettings b = a64Var.b(a64Var.d);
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
                    ((a64) arrayList.get(i3)).h = f(g, ord.la);
                    ((a64) arrayList.get(i3)).i = f(g, ord.lb);
                    ((a64) arrayList.get(i3)).j = f(g, ord.xi);
                    ((a64) arrayList.get(i3)).k = g.get(ord.ye, 0);
                    ((a64) arrayList.get(i3)).l = g.get(ord.ze, 0);
                    ((a64) arrayList.get(i3)).m = g.get(ord.Ae, 0);
                    ((a64) arrayList.get(i3)).n = g.get(ord.Be, 0);
                    g.get(ord.Ce, 0);
                    ((a64) arrayList.get(i3)).getClass();
                    if (((a64) arrayList.get(i3)).a != null && ((a64) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((a64) arrayList.get(i3)).e >= 0) {
                            i2 = ((a64) arrayList.get(i3)).e;
                        } else {
                            i2 = ((a64) arrayList.get(i3)).a.c0;
                        }
                        if (i2 == 99) {
                            ((a64) arrayList.get(i3)).k = -2368069;
                            ((a64) arrayList.get(i3)).l = -9722489;
                            ((a64) arrayList.get(i3)).m = -2762611;
                            ((a64) arrayList.get(i3)).n = -7817084;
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
        p(this.g, k.id, new z54(resultCallback, i2, (byte) 0), k);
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
        Bitmap bitmap = (Bitmap) fj2.e(this.g).a.get(Long.valueOf(i2));
        if (bitmap == null) {
            bitmap = hbh.b("thumb_" + i2);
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
        oz5 c = oz5.c(hk4.y(document.thumbs, 140, false, null, false), k.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.C1 = false;
        imageReceiver.c0(c, "120_140", null, null, null, 1);
        imageReceiver.k1 = new e32(resultCallback, i2, (byte) 5);
        nz5.z().J(imageReceiver, null);
    }

    public b64(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public b64(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = vsd.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        a64 a64Var = new a64();
        a64Var.c = tL_chatThemeUniqueGift;
        a64Var.d = 0;
        arrayList.add(a64Var);
        a64 a64Var2 = new a64();
        a64Var2.c = tL_chatThemeUniqueGift;
        a64Var2.d = 1;
        arrayList.add(a64Var2);
    }
}
