package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.Build;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class nz3 {
    public static final HashMap a = new HashMap();
    public static final int b;
    public static final int c;
    public static final Paint d;
    public static final int[] e;
    public static final Bitmap[][] f;
    public static final boolean[][] g;
    public static final HashMap h;
    public static final ArrayList i;
    public static final HashMap j;
    public static boolean k;
    public static final wq3 l;
    public static float m;
    public static boolean n;
    public static final String[] o;

    static {
        float f2;
        String[][] strArr = f14.h;
        e = new int[]{strArr[0].length, strArr[1].length, strArr[2].length, strArr[3].length, strArr[4].length, strArr[5].length, strArr[6].length, strArr[7].length};
        f = new Bitmap[8];
        g = new boolean[8];
        h = new HashMap();
        i = new ArrayList();
        j = new HashMap();
        l = new wq3((byte) 4);
        n = true;
        o = new String[]{"😂", "😘", "❤", "😍", "😊", "😁", "👍", "☺", "😔", "😄", "😭", "💋", "😒", "😳", "😜", "🙈", "😉", "😃", "😢", "😝", "😱", "😡", "😏", "😞", "😅", "😚", "🙊", "😌", "😀", "😋", "😆", "👌", "😐", "😕"};
        b = nm.M(20.0f);
        if (nm.S1()) {
            f2 = 40.0f;
        } else {
            f2 = 34.0f;
        }
        c = nm.M(f2);
        int i2 = 0;
        while (true) {
            Bitmap[][] bitmapArr = f;
            if (i2 >= bitmapArr.length) {
                break;
            }
            int i3 = e[i2];
            bitmapArr[i2] = new Bitmap[i3];
            g[i2] = new boolean[i3];
            i2++;
        }
        int i4 = 0;
        while (true) {
            char[] cArr = f14.a;
            if (i4 < 8) {
                int i5 = 0;
                while (true) {
                    String[] strArr2 = f14.h[i4];
                    if (i5 < strArr2.length) {
                        HashMap hashMap = a;
                        String str = strArr2[i5];
                        ?? obj = new Object();
                        obj.a = (byte) i4;
                        obj.b = (short) i5;
                        hashMap.put(str, obj);
                        i5++;
                    }
                }
                i4++;
            } else {
                Paint paint = new Paint();
                d = paint;
                paint.setColor(0);
                return;
            }
        }
    }

    public static void a(String str) {
        HashMap hashMap = h;
        Integer num = (Integer) hashMap.get(str);
        if (num == null) {
            num = 0;
        }
        if (num.intValue() == 0 && hashMap.size() >= 48) {
            ArrayList arrayList = i;
            hashMap.remove((String) h50.g(1, arrayList));
            arrayList.set(arrayList.size() - 1, str);
        }
        hashMap.put(str, Integer.valueOf(num.intValue() + 1));
    }

    public static boolean b(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() > 2 && charSequence.charAt(charSequence.length() - 2) == 8205 && charSequence.charAt(charSequence.length() - 1) == 10145) {
            return true;
        }
        return false;
    }

    public static String c(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt >= 55356 && charAt <= 55358) {
                if (charAt == 55356 && i2 < length - 1) {
                    int i3 = i2 + 1;
                    char charAt2 = str.charAt(i3);
                    if (charAt2 != 56879 && charAt2 != 56324 && charAt2 != 56858 && charAt2 != 56703) {
                        i2 = i3;
                    } else {
                        i2 += 2;
                        str = str.substring(0, i2) + "️" + str.substring(i2);
                        length++;
                    }
                } else {
                    i2++;
                }
            } else if (charAt == 8419) {
                break;
            } else if (charAt >= 8252 && charAt <= 12953 && f14.i.containsKey(Character.valueOf(charAt))) {
                i2++;
                str = str.substring(0, i2) + "️" + str.substring(i2);
                length++;
            }
            i2++;
        }
        return str;
    }

    public static boolean d(CharSequence charSequence) {
        int[] iArr = new int[1];
        j(charSequence, iArr);
        if (iArr[0] > 0) {
            return true;
        }
        return false;
    }

    public static iz3 e(CharSequence charSequence) {
        CharSequence charSequence2;
        if (b(charSequence)) {
            charSequence = charSequence.subSequence(0, charSequence.length() - 2);
        }
        HashMap hashMap = a;
        iz3 iz3Var = (iz3) hashMap.get(charSequence);
        if (iz3Var == null && (charSequence2 = (CharSequence) f14.m.get(charSequence)) != null) {
            return (iz3) hashMap.get(charSequence2);
        }
        return iz3Var;
    }

    public static jz3 f(String str) {
        CharSequence charSequence;
        jz3 a2 = lt2.a(str, null, null);
        if (a2 != null) {
            int i2 = b;
            a2.setBounds(0, 0, i2, i2);
        } else {
            a2 = null;
        }
        if (a2 == null) {
            a2 = g(str);
        }
        if (a2 == null && (charSequence = (CharSequence) f14.m.get(str)) != null) {
            a2 = g(charSequence);
        }
        if (a2 == null) {
            return null;
        }
        int i3 = c;
        a2.setBounds(0, 0, i3, i3);
        a2.a = true;
        return a2;
    }

    public static jz3 g(CharSequence charSequence) {
        jt2 a2;
        iz3 e2 = e(charSequence);
        int i2 = b;
        if (e2 == null) {
            if (charSequence == null || (a2 = lt2.a(charSequence.toString(), null, null)) == null) {
                return null;
            }
            a2.setBounds(0, 0, i2, i2);
            return a2;
        }
        boolean b2 = b(charSequence);
        ?? jz3Var = new jz3();
        jz3Var.c = e2;
        jz3Var.d = b2;
        jz3Var.setBounds(0, 0, i2, i2);
        return jz3Var;
    }

    public static boolean h(CharSequence charSequence) {
        CharSequence charSequence2;
        if (TextUtils.isEmpty(charSequence)) {
            return false;
        }
        HashMap hashMap = a;
        iz3 iz3Var = (iz3) hashMap.get(charSequence);
        if (iz3Var == null && (charSequence2 = (CharSequence) f14.m.get(charSequence)) != null) {
            iz3Var = (iz3) hashMap.get(charSequence2);
        }
        if (iz3Var == null) {
            return false;
        }
        return true;
    }

    public static void i(final byte b2, final short s) {
        if (f[b2][s] == null) {
            boolean[] zArr = g[b2];
            if (!zArr[s]) {
                zArr[s] = true;
                Utilities.e.b(new Runnable() {
                    @Override
                    public final void run() {
                        Bitmap bitmap;
                        byte b3 = b2;
                        short s2 = s;
                        try {
                            bitmap = m14.a.h(b3, s2);
                        } catch (Exception e2) {
                            tg4.g(e2, true);
                            bitmap = null;
                        }
                        if (bitmap != null) {
                            nz3.f[b3][s2] = bitmap;
                            wq3 wq3Var = nz3.l;
                            nm.r(wq3Var);
                            nm.h3(wq3Var);
                        }
                        nz3.g[b3][s2] = false;
                    }
                });
            }
        }
    }

    public static java.util.ArrayList j(java.lang.CharSequence r27, int[] r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nz3.j(java.lang.CharSequence, int[]):java.util.ArrayList");
    }

    public static void k(CharSequence charSequence) {
        iz3 e2 = e(charSequence);
        if (e2 != null) {
            i(e2.a, e2.b);
        }
    }

    public static CharSequence l(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt, boolean z) {
        return m(charSequence, fontMetricsInt, z, null, 0);
    }

    public static CharSequence m(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt, boolean z, int[] iArr, int i2) {
        return n(charSequence, fontMetricsInt, z, iArr, i2, 1.0f, 0);
    }

    public static CharSequence n(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt, boolean z, int[] iArr, int i2, float f2, int i3) {
        Spannable newSpannable;
        int i4;
        String charSequence2;
        if (!fna.Q0 && charSequence != null && charSequence.length() != 0) {
            if (!z && (charSequence instanceof Spannable)) {
                newSpannable = (Spannable) charSequence;
            } else {
                newSpannable = Spannable.Factory.getInstance().newSpannable(charSequence);
            }
            ArrayList j2 = j(newSpannable, iArr);
            if (j2.isEmpty()) {
                return charSequence;
            }
            nn[] nnVarArr = (nn[]) newSpannable.getSpans(0, newSpannable.length(), nn.class);
            so2[] so2VarArr = (so2[]) newSpannable.getSpans(0, newSpannable.length(), so2.class);
            if (fna.o() >= 2) {
                i4 = 100;
            } else {
                i4 = 50;
            }
            int i5 = i4 - i3;
            for (int i6 = 0; i6 < j2.size(); i6++) {
                try {
                    lz3 lz3Var = (lz3) j2.get(i6);
                    if (nnVarArr != null && nnVarArr.length > 0) {
                        for (nn nnVar : nnVarArr) {
                            if (nnVar == null || newSpannable.getSpanStart(nnVar) != lz3Var.a || newSpannable.getSpanEnd(nnVar) != lz3Var.b) {
                            }
                        }
                    }
                    if (so2VarArr != null && so2VarArr.length > 0) {
                        for (so2 so2Var : so2VarArr) {
                            if (so2Var == null || newSpannable.getSpanStart(so2Var) != lz3Var.a || newSpannable.getSpanEnd(so2Var) != lz3Var.b) {
                            }
                        }
                    }
                    jz3 g2 = g(lz3Var.c);
                    if (g2 != null) {
                        ?? imageSpan = new ImageSpan(g2, i2);
                        imageSpan.b = 1.0f;
                        imageSpan.c = nm.M(20.0f);
                        imageSpan.a = fontMetricsInt;
                        if (fontMetricsInt != null) {
                            int abs = Math.abs(imageSpan.a.ascent) + Math.abs(fontMetricsInt.descent);
                            imageSpan.c = abs;
                            if (abs == 0) {
                                imageSpan.c = nm.M(20.0f);
                            }
                        }
                        CharSequence charSequence3 = lz3Var.c;
                        if (charSequence3 == null) {
                            charSequence2 = null;
                        } else {
                            charSequence2 = charSequence3.toString();
                        }
                        imageSpan.d = charSequence2;
                        imageSpan.b = f2;
                        newSpannable.setSpan(imageSpan, lz3Var.a, lz3Var.b, 33);
                    }
                } catch (Exception e2) {
                    tg4.g(e2, true);
                }
                if (Build.VERSION.SDK_INT >= 29 && i6 + 1 >= i5) {
                    break;
                }
            }
            return newSpannable;
        }
        return charSequence;
    }

    public static CharSequence o(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt, int[] iArr) {
        return m(charSequence, fontMetricsInt, false, iArr, 0);
    }

    public static CharSequence p(CharSequence charSequence, Paint.FontMetricsInt fontMetricsInt, int i2, Runnable runnable) {
        en3 en3Var;
        Spannable newSpannable;
        int i3;
        TLRPC.Document document;
        nn nnVar;
        if (fna.Q0 || charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        int i4 = b6f.w0;
        ?? tLObject = new TLObject();
        tLObject.short_name = "RestrictedEmoji";
        sy6 e0 = sy6.e0(i4);
        if (runnable == null) {
            en3Var = null;
        } else {
            en3Var = new en3(runnable, (byte) 5);
        }
        TLRPC.TL_messages_stickerSet n0 = e0.n0(tLObject, 0, false, true, en3Var);
        if (charSequence instanceof Spannable) {
            newSpannable = (Spannable) charSequence;
        } else {
            newSpannable = Spannable.Factory.getInstance().newSpannable(charSequence.toString());
        }
        ArrayList j2 = j(newSpannable, null);
        if (j2.isEmpty()) {
            return charSequence;
        }
        nn[] nnVarArr = (nn[]) newSpannable.getSpans(0, newSpannable.length(), nn.class);
        if (fna.o() >= 2) {
            i3 = 100;
        } else {
            i3 = 50;
        }
        int i5 = i3;
        for (int i6 = 0; i6 < j2.size(); i6++) {
            try {
                lz3 lz3Var = (lz3) j2.get(i6);
                if (nnVarArr != null) {
                    for (nn nnVar2 : nnVarArr) {
                        if (nnVar2 == null || newSpannable.getSpanStart(nnVar2) != lz3Var.a || newSpannable.getSpanEnd(nnVar2) != lz3Var.b) {
                        }
                    }
                }
                if (n0 != null) {
                    ArrayList<TLRPC.Document> arrayList = n0.documents;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        TLRPC.Document document2 = arrayList.get(i7);
                        i7++;
                        document = document2;
                        if (xa7.W(document, null, null).contains(lz3Var.c)) {
                            break;
                        }
                    }
                }
                document = null;
                if (document != null) {
                    nnVar = new nn(document, fontMetricsInt);
                } else {
                    nnVar = new nn(0L, fontMetricsInt);
                }
                nnVar.emoji = lz3Var.c.toString();
                nnVar.cacheType = i2;
                newSpannable.setSpan(nnVar, lz3Var.a, lz3Var.b, 33);
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            if (Build.VERSION.SDK_INT >= 29 && i6 + 1 >= i5) {
                break;
            }
        }
        return newSpannable;
    }

    public static CharSequence q(CharSequence charSequence, TextView textView, Runnable runnable) {
        return p(charSequence, textView.getPaint().getFontMetricsInt(), 20, runnable);
    }

    public static void r() {
        SharedPreferences f1 = gj7.f1();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : j.entrySet()) {
            if (sb.length() != 0) {
                sb.append(",");
            }
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append((String) entry.getValue());
        }
        f1.edit().putString("color", sb.toString()).commit();
    }

    public static void s() {
        SharedPreferences f1 = gj7.f1();
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : h.entrySet()) {
            if (sb.length() != 0) {
                sb.append(",");
            }
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
        }
        f1.edit().putString("emojis2", sb.toString()).commit();
    }

    public static void t() {
        ArrayList arrayList = i;
        arrayList.clear();
        for (Map.Entry entry : h.entrySet()) {
            arrayList.add((String) entry.getKey());
        }
        Collections.sort(arrayList, new a23((byte) 14));
        while (arrayList.size() > 48) {
            rh4.v(1, arrayList);
        }
    }
}
