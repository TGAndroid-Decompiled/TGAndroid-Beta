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
public final class m14 {
    public static final int[] h = {svb.ra, svb.rb, svb.Di, svb.Ee, svb.Fe, svb.Ge, svb.He, svb.Ie};
    public boolean a;
    public boolean b;
    public vwb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public m14(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new vwb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        l14 l14Var = new l14();
        l14Var.b = tL_theme;
        l14Var.d = 0;
        arrayList.add(l14Var);
        l14 l14Var2 = new l14();
        l14Var2.b = tL_theme;
        l14Var2.d = 1;
        arrayList.add(l14Var2);
    }

    public static m14 a(int i) {
        m14 m14Var = new m14(i);
        m14Var.e = "❌";
        m14Var.c = vwb.d("❌");
        m14Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        m14Var.b = true;
        l14 l14Var = new l14();
        l14Var.a = d(true);
        ArrayList arrayList = m14Var.f;
        arrayList.add(l14Var);
        l14 l14Var2 = new l14();
        l14Var2.a = d(false);
        arrayList.add(l14Var2);
        return m14Var;
    }

    public static m14 b(int i) {
        m14 m14Var = new m14(i);
        m14Var.e = "🏠";
        m14Var.c = vwb.d("🏠");
        m14Var.d = TLRPC.ChatTheme.ofEmoticon(m14Var.e);
        l14 l14Var = new l14();
        l14Var.a = svb.P0("Blue");
        l14Var.e = 99;
        ArrayList arrayList = m14Var.f;
        arrayList.add(l14Var);
        l14 l14Var2 = new l14();
        l14Var2.a = svb.P0("Day");
        l14Var2.e = 9;
        arrayList.add(l14Var2);
        l14 l14Var3 = new l14();
        l14Var3.a = svb.P0("Night");
        l14Var3.e = 0;
        arrayList.add(l14Var3);
        l14 l14Var4 = new l14();
        l14Var4.a = svb.P0("Dark Blue");
        l14Var4.e = 0;
        arrayList.add(l14Var4);
        return m14Var;
    }

    public static m14 c(int i, TLRPC.TL_theme tL_theme) {
        m14 m14Var = new m14(i);
        String str = tL_theme.emoticon;
        m14Var.e = str;
        m14Var.c = new vwb(str, null);
        m14Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            l14 l14Var = new l14();
            l14Var.b = tL_theme;
            l14Var.d = i2;
            m14Var.f.add(l14Var);
        }
        return m14Var;
    }

    public static rvb d(boolean z) {
        rvb C0;
        String string;
        if (z) {
            C0 = svb.J;
        } else {
            C0 = svb.C0();
        }
        if (z != C0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            C0 = svb.P0(string);
            if (C0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                C0 = svb.P0(str);
            }
        }
        return new rvb(C0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return svb.E0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
        return svb.E0(i);
    }

    public static void o(int i, long j, mkc mkcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            ul.e3(new jm3(i, v3d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new f82(mkcVar, (byte) 1)));
            return;
        }
        vg2.e(i);
        vg2.s.b(new bu(j, new uu0(i, j, mkcVar, wallPaper), (byte) 9));
    }

    public static void q(rvb rvbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        qvb qvbVar;
        if (rvbVar != null) {
            if (i < 0 || (sparseArray = rvbVar.b0) == null || ((qvbVar = (qvb) sparseArray.get(i)) != null && !qvbVar.z)) {
                if (!rvbVar.k().equals("Blue") || i != 99) {
                    if (!rvbVar.k().equals("Day") || i != 9) {
                        if (!rvbVar.k().equals("Night") || i != 0) {
                            if (rvbVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (rvbVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, rvbVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return u0c.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return yw6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        qvb qvbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        rvb rvbVar;
        rvb P0;
        qvb qvbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((l14) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        rvb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((l14) arrayList.get(i2)).d;
            qp5 qp5Var = (qp5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((l14) arrayList.get(i2)).b;
            if (qp5Var != null) {
                P0 = svb.P0(svb.q0(((l14) qp5Var).b(i4)));
            } else {
                P0 = svb.P0("Blue");
            }
            if (P0 != null) {
                rvb rvbVar2 = new rvb(P0);
                if (qp5Var != null) {
                    l14 l14Var = (l14) qp5Var;
                    qvbVar2 = rvbVar2.c(l14Var.a(), l14Var.b(i4), tL_theme, i, true);
                } else {
                    qvbVar2 = null;
                }
                if (qvbVar2 != null) {
                    rvbVar2.u(qvbVar2.a);
                }
                qvbVar = qvbVar2;
                i3 = rvbVar2;
            }
            qvbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                qvbVar = (qvb) sparseArray.get(((l14) arrayList.get(i2)).e);
            }
            qvbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = svb.S0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = svb.S0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((l14) arrayList.get(i2)).g = strArr[0];
        if (qvbVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            qvbVar.d(sparseIntArray, clone);
            vwb vwbVar = this.c;
            if (vwbVar != null && !TextUtils.isEmpty(vwbVar.b) && (rvbVar = qvbVar.b) != null && rvbVar.b == null && !rvbVar.o()) {
                qvb.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = svb.gm;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((l14) arrayList.get(i2)).f = sparseIntArray4;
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
                if4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((l14) this.f.get(i)).a();
    }

    public final rvb i(int i) {
        return ((l14) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        l14 l14Var = (l14) this.f.get(i);
        TLRPC.ThemeSettings b = l14Var.b(l14Var.d);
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
                    ((l14) arrayList.get(i3)).h = f(g, svb.ra);
                    ((l14) arrayList.get(i3)).i = f(g, svb.rb);
                    ((l14) arrayList.get(i3)).j = f(g, svb.Di);
                    ((l14) arrayList.get(i3)).k = g.get(svb.Ee, 0);
                    ((l14) arrayList.get(i3)).l = g.get(svb.Fe, 0);
                    ((l14) arrayList.get(i3)).m = g.get(svb.Ge, 0);
                    ((l14) arrayList.get(i3)).n = g.get(svb.He, 0);
                    g.get(svb.Ie, 0);
                    ((l14) arrayList.get(i3)).getClass();
                    if (((l14) arrayList.get(i3)).a != null && ((l14) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((l14) arrayList.get(i3)).e >= 0) {
                            i2 = ((l14) arrayList.get(i3)).e;
                        } else {
                            i2 = ((l14) arrayList.get(i3)).a.Z;
                        }
                        if (i2 == 99) {
                            ((l14) arrayList.get(i3)).k = -2368069;
                            ((l14) arrayList.get(i3)).l = -9722489;
                            ((l14) arrayList.get(i3)).m = -2762611;
                            ((l14) arrayList.get(i3)).n = -7817084;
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
        o(this.g, j.id, new k14(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) vg2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = qbf.b("thumb_" + h2);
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
        sr5 c = sr5.c(df4.x(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.A1 = false;
        imageReceiver.d0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new m12(resultCallback, h2, (byte) 5);
        rr5.z().J(imageReceiver, null);
    }

    public m14(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public m14(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = vwb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        l14 l14Var = new l14();
        l14Var.c = tL_chatThemeUniqueGift;
        l14Var.d = 0;
        arrayList.add(l14Var);
        l14 l14Var2 = new l14();
        l14Var2.c = tL_chatThemeUniqueGift;
        l14Var2.d = 1;
        arrayList.add(l14Var2);
    }
}
