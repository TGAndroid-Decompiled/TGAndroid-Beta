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
public final class r14 {
    public static final int[] h = {nwb.ra, nwb.rb, nwb.Di, nwb.Ee, nwb.Fe, nwb.Ge, nwb.He, nwb.Ie};
    public boolean a;
    public boolean b;
    public qxb c;
    public TLRPC.ChatTheme d;
    public String e;
    public final ArrayList f;
    public final int g;

    public r14(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new qxb(str, null);
        this.d = TLRPC.ChatTheme.ofEmoticon(str);
        q14 q14Var = new q14();
        q14Var.b = tL_theme;
        q14Var.d = 0;
        arrayList.add(q14Var);
        q14 q14Var2 = new q14();
        q14Var2.b = tL_theme;
        q14Var2.d = 1;
        arrayList.add(q14Var2);
    }

    public static r14 a(int i) {
        r14 r14Var = new r14(i);
        r14Var.e = "❌";
        r14Var.c = qxb.d("❌");
        r14Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
        r14Var.b = true;
        q14 q14Var = new q14();
        q14Var.a = d(true);
        ArrayList arrayList = r14Var.f;
        arrayList.add(q14Var);
        q14 q14Var2 = new q14();
        q14Var2.a = d(false);
        arrayList.add(q14Var2);
        return r14Var;
    }

    public static r14 b(int i) {
        r14 r14Var = new r14(i);
        r14Var.e = "🏠";
        r14Var.c = qxb.d("🏠");
        r14Var.d = TLRPC.ChatTheme.ofEmoticon(r14Var.e);
        q14 q14Var = new q14();
        q14Var.a = nwb.P0("Blue");
        q14Var.e = 99;
        ArrayList arrayList = r14Var.f;
        arrayList.add(q14Var);
        q14 q14Var2 = new q14();
        q14Var2.a = nwb.P0("Day");
        q14Var2.e = 9;
        arrayList.add(q14Var2);
        q14 q14Var3 = new q14();
        q14Var3.a = nwb.P0("Night");
        q14Var3.e = 0;
        arrayList.add(q14Var3);
        q14 q14Var4 = new q14();
        q14Var4.a = nwb.P0("Dark Blue");
        q14Var4.e = 0;
        arrayList.add(q14Var4);
        return r14Var;
    }

    public static r14 c(int i, TLRPC.TL_theme tL_theme) {
        r14 r14Var = new r14(i);
        String str = tL_theme.emoticon;
        r14Var.e = str;
        r14Var.c = new qxb(str, null);
        r14Var.d = TLRPC.ChatTheme.ofEmoticon(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            q14 q14Var = new q14();
            q14Var.b = tL_theme;
            q14Var.d = i2;
            r14Var.f.add(q14Var);
        }
        return r14Var;
    }

    public static mwb d(boolean z) {
        mwb C0;
        String string;
        if (z) {
            C0 = nwb.J;
        } else {
            C0 = nwb.C0();
        }
        if (z != C0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            C0 = nwb.P0(string);
            if (C0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                C0 = nwb.P0(str);
            }
        }
        return new mwb(C0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return nwb.E0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
        return nwb.E0(i);
    }

    public static void o(int i, long j, glc glcVar, TLRPC.WallPaper wallPaper) {
        if (wallPaper.pattern) {
            bm.f3(new nm3(i, q4d.b(wallPaper), !TextUtils.isEmpty(wallPaper.slug), wallPaper, new j82(glcVar, (byte) 1)));
            return;
        }
        zg2.e(i);
        zg2.s.b(new gu(j, new zu0(i, j, glcVar, wallPaper), (byte) 9));
    }

    public static void q(mwb mwbVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        lwb lwbVar;
        if (mwbVar != null) {
            if (i < 0 || (sparseArray = mwbVar.b0) == null || ((lwbVar = (lwb) sparseArray.get(i)) != null && !lwbVar.z)) {
                if (!mwbVar.k().equals("Blue") || i != 99) {
                    if (!mwbVar.k().equals("Day") || i != 9) {
                        if (!mwbVar.k().equals("Night") || i != 0) {
                            if (mwbVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (mwbVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, mwbVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        TLRPC.ChatTheme chatTheme = this.d;
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            return p1c.e(((TLRPC.TL_chatThemeUniqueGift) chatTheme).gift);
        }
        if (chatTheme instanceof TLRPC.TL_chatTheme) {
            return dy6.d0(this.g).V(((TLRPC.TL_chatTheme) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        lwb lwbVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        mwb mwbVar;
        mwb P0;
        lwb lwbVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((q14) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        mwb i3 = i(i2);
        if (i3 == null) {
            int i4 = ((q14) arrayList.get(i2)).d;
            uq5 uq5Var = (uq5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((q14) arrayList.get(i2)).b;
            if (uq5Var != null) {
                P0 = nwb.P0(nwb.q0(((q14) uq5Var).b(i4)));
            } else {
                P0 = nwb.P0("Blue");
            }
            if (P0 != null) {
                mwb mwbVar2 = new mwb(P0);
                if (uq5Var != null) {
                    q14 q14Var = (q14) uq5Var;
                    lwbVar2 = mwbVar2.c(q14Var.a(), q14Var.b(i4), tL_theme, i, true);
                } else {
                    lwbVar2 = null;
                }
                if (lwbVar2 != null) {
                    mwbVar2.u(lwbVar2.a);
                }
                lwbVar = lwbVar2;
                i3 = mwbVar2;
            }
            lwbVar = null;
        } else {
            SparseArray sparseArray = i3.b0;
            if (sparseArray != null) {
                lwbVar = (lwb) sparseArray.get(((q14) arrayList.get(i2)).e);
            }
            lwbVar = null;
        }
        if (i3 == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (i3.b != null) {
            sparseIntArray = nwb.S0(new File(i3.b), null, strArr);
        } else {
            String str = i3.d;
            if (str != null) {
                sparseIntArray = nwb.S0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i5 = 0;
        ((q14) arrayList.get(i2)).g = strArr[0];
        if (lwbVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            lwbVar.d(sparseIntArray, clone);
            qxb qxbVar = this.c;
            if (qxbVar != null && !TextUtils.isEmpty(qxbVar.b) && (mwbVar = lwbVar.b) != null && mwbVar.b == null && !mwbVar.o()) {
                lwb.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = nwb.gm;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((q14) arrayList.get(i2)).f = sparseIntArray4;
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
                mf4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final long h(int i) {
        return ((q14) this.f.get(i)).a();
    }

    public final mwb i(int i) {
        return ((q14) this.f.get(i)).a;
    }

    public final TLRPC.WallPaper j(int i) {
        q14 q14Var = (q14) this.f.get(i);
        TLRPC.ThemeSettings b = q14Var.b(q14Var.d);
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
                    ((q14) arrayList.get(i3)).h = f(g, nwb.ra);
                    ((q14) arrayList.get(i3)).i = f(g, nwb.rb);
                    ((q14) arrayList.get(i3)).j = f(g, nwb.Di);
                    ((q14) arrayList.get(i3)).k = g.get(nwb.Ee, 0);
                    ((q14) arrayList.get(i3)).l = g.get(nwb.Fe, 0);
                    ((q14) arrayList.get(i3)).m = g.get(nwb.Ge, 0);
                    ((q14) arrayList.get(i3)).n = g.get(nwb.He, 0);
                    g.get(nwb.Ie, 0);
                    ((q14) arrayList.get(i3)).getClass();
                    if (((q14) arrayList.get(i3)).a != null && ((q14) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((q14) arrayList.get(i3)).e >= 0) {
                            i2 = ((q14) arrayList.get(i3)).e;
                        } else {
                            i2 = ((q14) arrayList.get(i3)).a.Z;
                        }
                        if (i2 == 99) {
                            ((q14) arrayList.get(i3)).k = -2368069;
                            ((q14) arrayList.get(i3)).l = -9722489;
                            ((q14) arrayList.get(i3)).m = -2762611;
                            ((q14) arrayList.get(i3)).n = -7817084;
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
        o(this.g, j.id, new p14(resultCallback, h2, (byte) 0), j);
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
        Bitmap bitmap = (Bitmap) zg2.e(this.g).a.get(Long.valueOf(h2));
        if (bitmap == null) {
            bitmap = kcf.b("thumb_" + h2);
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
        ws5 c = ws5.c(hf4.x(document.thumbs, 140, false, null, false), j.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.A1 = false;
        imageReceiver.d0(c, "120_140", null, null, null, 1);
        imageReceiver.h1 = new q12(resultCallback, h2, (byte) 5);
        vs5.z().J(imageReceiver, null);
    }

    public r14(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public r14(int i, TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = tL_chatThemeUniqueGift.gift.slug;
        this.c = qxb.c(tL_chatThemeUniqueGift);
        this.d = tL_chatThemeUniqueGift;
        q14 q14Var = new q14();
        q14Var.c = tL_chatThemeUniqueGift;
        q14Var.d = 0;
        arrayList.add(q14Var);
        q14 q14Var2 = new q14();
        q14Var2.c = tL_chatThemeUniqueGift;
        q14Var2.d = 1;
        arrayList.add(q14Var2);
    }
}
