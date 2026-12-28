package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.ViewGroup;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Inflater;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class fha implements l59, vv7, xmb, rj9, uc9, m59 {
    public static fha f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public fha(File file) {
        String str;
        String str2;
        this.a = (byte) 9;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(K(bufferedReader));
        mp6 mp6Var = (mp6) hashMap.get("content-type");
        if (mp6Var == null) {
            str = null;
        } else {
            str = (String) mp6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            lp6 lp6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (lp6Var != null) {
                        lp6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(lp6Var);
                        mp6 mp6Var2 = (mp6) lp6Var.a.get("content-location");
                        if (mp6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = mp6Var2.a;
                        }
                        hashMap2.put(str2, lp6Var);
                    }
                    lp6Var = new lp6();
                    lp6Var.b = (File) this.b;
                    lp6Var.a.putAll(K(bufferedReader));
                    lp6Var.c = jArr[0];
                }
            }
            if (lp6Var != null && lp6Var.c != 0 && lp6Var.d != 0) {
                arrayList.add(lp6Var);
                mp6 mp6Var3 = (mp6) lp6Var.a.get("content-location");
                hashMap2.put(mp6Var3 != null ? mp6Var3.a : null, lp6Var);
            }
        }
        bufferedReader.close();
    }

    public static boolean D() {
        return gj7.g1().getBoolean("voice_field_save_text", true);
    }

    public static void M(long j, HashMap hashMap) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (((Long) entry.getValue()).longValue() <= j) {
                arrayList.add(entry.getKey());
            }
        }
        for (int i = 0; i < arrayList.size(); i++) {
            hashMap.remove(arrayList.get(i));
        }
    }

    public static void e(String str, String str2, HashMap hashMap) {
        mp6 mp6Var = new mp6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = du2.n(1, 1, trim3);
                    }
                    mp6Var.b.put(trim2, trim3);
                } else {
                    mp6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), mp6Var);
    }

    public static synchronized fha r() {
        fha fhaVar;
        synchronized (fha.class) {
            fhaVar = f;
            if (fhaVar == null) {
                fhaVar = new fha((byte) 0);
                f = fhaVar;
            }
        }
        return fhaVar;
    }

    public final boolean A() {
        yv1 yv1Var = ((ykf) this.e).b.a.H3;
        if (yv1Var != null) {
            if (yv1Var.p9 == null) {
                Dialog visibleDialog = yv1Var.getVisibleDialog();
                if (visibleDialog != null && visibleDialog.isShowing()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final void B(android.view.View r14, defpackage.id9 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fha.B(android.view.View, id9, boolean, boolean):void");
    }

    public final boolean C() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final void E(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((ykf) this.e).b.a;
        if (Math.abs(chatActivityEnterView.h6 - f2) >= 0.002f) {
            chatActivityEnterView.h6 = f2;
            if (chatActivityEnterView.G2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.G2.setAlpha(chatActivityEnterView.j6 * chatActivityEnterView.h6);
            }
        }
    }

    public final void F(float f2, float f3) {
        boolean z;
        nkf nkfVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        ykf ykfVar = (ykf) this.e;
        c cVar = ykfVar.b;
        nkf nkfVar2 = ykfVar.R;
        if (nkfVar2 != null && !nkfVar2.T) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (nkfVar = ykfVar.R) != null && (ykfVar.c != 0 || z)) {
            nkfVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void G(float f2) {
        ykf ykfVar = (ykf) this.e;
        l7 l7Var = ykfVar.e0;
        if (l7Var != null && Math.abs(l7Var.getAlpha() - f2) > 0.002f) {
            ykfVar.e0.setAlpha(f2);
        }
    }

    public final void H(float f2, float f3, float f4, float f5) {
        ykf ykfVar = (ykf) this.e;
        int[] iArr = ykfVar.l0;
        int[] iArr2 = ykfVar.k0;
        l7 l7Var = ykfVar.e0;
        if (l7Var != null && ykfVar.R != null) {
            int max = Math.max(1, Math.round(f4 - f2));
            int max2 = Math.max(1, Math.round(f5 - f3));
            ViewGroup.LayoutParams layoutParams = l7Var.getLayoutParams();
            if (layoutParams != null && (layoutParams.width != max || layoutParams.height != max2)) {
                layoutParams.width = max;
                layoutParams.height = max2;
                l7Var.setLayoutParams(layoutParams);
            }
            Rect clipBounds = l7Var.getClipBounds();
            if (clipBounds == null || clipBounds.width() != max || clipBounds.height() != max2 || clipBounds.left != 0 || clipBounds.top != 0) {
                l7Var.setClipBounds(new Rect(0, 0, max, max2));
            }
            ykfVar.R.getLocationInWindow(iArr2);
            l7Var.getLocationInWindow(iArr);
            float translationX = iArr[0] - l7Var.getTranslationX();
            float translationY = iArr[1] - l7Var.getTranslationY();
            l7Var.setTranslationX((iArr2[0] + f2) - translationX);
            l7Var.setTranslationY((iArr2[1] + f3) - translationY);
        }
    }

    public final xs3 I(String str) {
        if (str != null) {
            bt3 bt3Var = new bt3((ArrayList) this.b, (kw5) this.d, (ArrayList) this.c);
            int i = 0;
            while (true) {
                int length = str.length();
                int i2 = i;
                while (true) {
                    if (i2 < length) {
                        char charAt = str.charAt(i2);
                        if (charAt == '\n' || charAt == '\r') {
                            break;
                        }
                        i2++;
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                if (i2 == -1) {
                    break;
                }
                bt3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                bt3Var.i(str.substring(i));
            }
            bt3Var.f(bt3Var.n);
            jw5 h2 = bt3Var.j.h(new dy3(bt3Var.k, bt3Var.m, (byte) 12));
            for (x1 x1Var : bt3Var.o) {
                x1Var.g(h2);
            }
            xs3 xs3Var = (xs3) bt3Var.l.b;
            Iterator it = ((ArrayList) this.e).iterator();
            if (!it.hasNext()) {
                return xs3Var;
            }
            throw ss6.l(it);
        }
        i1g.h("input must not be null");
        return null;
    }

    @Override
    public final boolean J() {
        return true;
    }

    public final HashMap K(BufferedReader bufferedReader) {
        String str;
        StringBuilder sb;
        HashMap hashMap = new HashMap();
        loop0: while (true) {
            str = null;
            sb = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break loop0;
                }
                long[] jArr = (long[]) this.e;
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                String trim = readLine.trim();
                if (trim.isEmpty()) {
                    break loop0;
                } else if (str != null && sb != null) {
                    sb.append(trim);
                    if (!trim.endsWith(";")) {
                        break;
                    }
                } else {
                    int indexOf = trim.indexOf(58);
                    if (indexOf >= 0) {
                        String trim2 = trim.substring(0, indexOf).trim();
                        String trim3 = trim.substring(indexOf + 1).trim();
                        if (trim3.endsWith(";")) {
                            sb = rh4.s(trim3);
                            str = trim2;
                        } else {
                            e(trim2, trim3, hashMap);
                        }
                    }
                }
            }
            e(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            e(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    @Override
    public final boolean L() {
        return false;
    }

    public final wi0 N(List list) {
        wi0 wi0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList f2 = f(list);
        if (f2.size() < 2) {
            return (wi0) pph.b(f2, null);
        }
        Collections.sort(f2, new ua((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((wi0) f2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= f2.size()) {
                break;
            }
            wi0 wi0Var2 = (wi0) f2.get(i3);
            if (i2 != wi0Var2.c) {
                if (arrayList.size() == 1) {
                    return (wi0) f2.get(0);
                }
            } else {
                arrayList.add(new Pair(wi0Var2.b, Integer.valueOf(wi0Var2.d)));
                i3++;
            }
        }
        wi0 wi0Var3 = (wi0) hashMap.get(arrayList);
        if (wi0Var3 == null) {
            List subList = f2.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((wi0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.e).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    wi0Var = (wi0) subList.get(i);
                    i6 += wi0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    wi0Var = (wi0) pph.c(subList);
                    break;
                }
            }
            hashMap.put(arrayList, wi0Var);
            return wi0Var;
        }
        return wi0Var3;
    }

    @Override
    public final void a() {
        gq7 gq7Var = (gq7) this.d;
        if (((uv7) this.c) == null) {
            return;
        }
        fha fhaVar = (fha) this.e;
        if (fhaVar != null) {
            fhaVar.a();
            this.e = null;
        }
        int i = gq7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            yv7 yv7Var = (yv7) this.b;
            uv7 uv7Var = (uv7) this.c;
            if (i2 >= 0 && i2 < gq7Var.b) {
                yv7Var.n(uv7Var, gq7Var.a[i2]);
            } else {
                ji6.i(gq7Var.b - 1, emb.m(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        gq7Var.b = 0;
        this.b = null;
        this.c = null;
    }

    public final fha b(int i) {
        if (((uv7) this.c) == null) {
            return this;
        }
        gq7 gq7Var = (gq7) this.d;
        int i2 = gq7Var.b + 1;
        int[] iArr = gq7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            gq7Var.a = iArr;
        }
        int i3 = gq7Var.b;
        iArr[i3] = i;
        gq7Var.b = i3 + 1;
        ((yv7) this.b).a((uv7) this.c, i);
        return this;
    }

    @Override
    public final void c() {
        nm.i3(new nj9((e) this.b, (Context) this.c, (wie) this.d, (or9) this.e, (byte) 2), 200L);
    }

    public final fha d(int i) {
        if (((uv7) this.c) == null) {
            return this;
        }
        fha fhaVar = (fha) this.e;
        if (fhaVar == null) {
            fhaVar = new fha(yv7.e(), (uv7) this.c);
            this.e = fhaVar;
        }
        fhaVar.b(i);
        return this;
    }

    public final ArrayList f(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        M(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        M(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            wi0 wi0Var = (wi0) list.get(i);
            if (!hashMap.containsKey(wi0Var.b) && !hashMap2.containsKey(Integer.valueOf(wi0Var.c))) {
                arrayList.add(wi0Var);
            }
        }
        return arrayList;
    }

    public final u50 g() {
        a67 a67Var;
        boolean z;
        if (!((cne) this.d).p() && (a67Var = (a67) this.e) != null) {
            if (((cne) this.d).b(a67Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            evh.f(z);
        }
        return new u50(this);
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 6:
                return new ao4((dn4) ((yd3) this.b).b, (hja) ((l59) this.c).mo6get(), (hz2) ((yd3) this.d).b, (fja) ((l59) this.e).mo6get());
            default:
                return new ewf((Executor) ((m59) this.b).mo6get(), (h0a) ((m59) this.c).mo6get(), (bl2) ((wa7) this.d).mo6get(), (h0a) ((m59) this.e).mo6get(), false, (byte) 22);
        }
    }

    public final void h(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            z(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    public final boolean i() {
        ChatActivityEnterView chatActivityEnterView = ((ykf) this.e).b.a;
        if (!chatActivityEnterView.S && !fj3.B(chatActivityEnterView.I3)) {
            return true;
        }
        return false;
    }

    @Override
    public final void j() {
        nm.i3(new e89((e) this.b, (or9) this.e, (byte) 17), 200L);
    }

    @Override
    public final void k() {
        e eVar = (e) this.b;
        eVar.showDialog(new lt8(eVar, 3, true));
    }

    public final in0 l(nkf nkfVar) {
        in0 in0Var;
        an0 an0Var;
        ChatActivityEnterView chatActivityEnterView = ((ykf) this.e).b.a;
        float f2 = ChatActivityEnterView.s9;
        tb2 I0 = chatActivityEnterView.I0();
        kn0 kn0Var = chatActivityEnterView.N1;
        if (kn0Var != null && I0 != null && (in0Var = I0.r) != null && (an0Var = in0Var.w) != null) {
            return kn0Var.c(nkfVar, an0Var, false);
        }
        return null;
    }

    @Override
    public final void l0(byte[] bArr, int i, int i2, wmb wmbVar, nv2 nv2Var) {
        j63 j63Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        rf8 rf8Var = (rf8) this.d;
        int[] iArr = rf8Var.b;
        z68 z68Var = rf8Var.a;
        z68 z68Var2 = (z68) this.c;
        z68 z68Var3 = (z68) this.b;
        z68Var3.L(i + i2, bArr);
        z68Var3.N(i);
        Inflater inflater = (Inflater) this.e;
        if (inflater == null) {
            inflater = new Inflater();
            this.e = inflater;
        }
        if (t7f.V(z68Var3, z68Var2, inflater)) {
            z68Var3.L(z68Var2.c, z68Var2.a);
        }
        int i8 = 0;
        rf8Var.d = 0;
        rf8Var.e = 0;
        rf8Var.f = 0;
        rf8Var.g = 0;
        rf8Var.h = 0;
        rf8Var.i = 0;
        z68Var.K(0);
        rf8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (z68Var3.a() >= 3) {
            int i9 = z68Var3.c;
            int A2 = z68Var3.A();
            int H = z68Var3.H();
            int i10 = z68Var3.b + H;
            if (i10 > i9) {
                z68Var3.N(i9);
                i3 = i8;
                j63Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                z68Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = z68Var3.A();
                                    char c2 = c;
                                    double A4 = z68Var3.A();
                                    double A5 = z68Var3.A() - 128;
                                    double A6 = z68Var3.A() - 128;
                                    iArr[A3] = (z68Var3.A() << 24) | (t7f.j((int) ((1.402d * A5) + A4), 0, 255) << 16) | (t7f.j((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | t7f.j((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    rf8Var = rf8Var;
                                }
                                rf8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                z68Var3.O(3);
                                if ((z68Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = z68Var3.D()) >= 4) {
                                        rf8Var.h = z68Var3.H();
                                        rf8Var.i = z68Var3.H();
                                        z68Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = z68Var.b;
                                int i15 = z68Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    z68Var3.k(i14, min, z68Var.a);
                                    z68Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                rf8Var.d = z68Var3.H();
                                rf8Var.e = z68Var3.H();
                                z68Var3.O(11);
                                rf8Var.f = z68Var3.H();
                                rf8Var.g = z68Var3.H();
                                break;
                            }
                            break;
                    }
                    j63Var = null;
                    i3 = 0;
                } else {
                    if (rf8Var.d != 0 && rf8Var.e != 0 && rf8Var.h != 0 && rf8Var.i != 0 && (i4 = z68Var.c) != 0 && z68Var.b == i4 && rf8Var.c) {
                        z68Var.N(0);
                        int i16 = rf8Var.h * rf8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = z68Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = z68Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | z68Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[z68Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, rf8Var.h, rf8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = rf8Var.d;
                        float f3 = rf8Var.e;
                        j63Var = new j63(null, null, null, createBitmap, rf8Var.g / f3, 0, 0, rf8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, rf8Var.h / f2, rf8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        j63Var = null;
                    }
                    i3 = 0;
                    rf8Var.d = 0;
                    rf8Var.e = 0;
                    rf8Var.f = 0;
                    rf8Var.g = 0;
                    rf8Var.h = 0;
                    rf8Var.i = 0;
                    z68Var.K(0);
                    rf8Var.c = false;
                }
                z68Var3.N(i10);
            }
            if (j63Var != null) {
                arrayList.add(j63Var);
            }
            i8 = i3;
        }
        nv2Var.accept(new m63(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    public final void m(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, nm.M(14.66f));
        RectF rectF = nm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, nm.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (ki6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - nm.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            yi3 yi3Var = (yi3) arrayList.get(i2);
            M = vs8.C(4.0f, yi3Var.g, M);
            if (M < 0) {
                break;
            }
            if (ki6.a0) {
                canvas.translate(-yi3Var.g, 0.0f);
                yi3Var.a(canvas);
                canvas.translate(-nm.M(4.0f), 0.0f);
            } else {
                yi3Var.a(canvas);
                canvas.translate(nm.M(4.0f) + yi3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            yi3 yi3Var2 = (yi3) this.e;
            if (yi3Var2 == null || yi3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                qfe qfeVar = new qfe(emb.j(size, "+"), 10.0f, nm.o());
                qfeVar.q((xi3) this.b);
                obj.c = qfeVar;
                int M2 = nm.M(9.32f);
                qfe qfeVar2 = obj.c;
                obj.g = M2 + ((int) qfeVar2.c);
                qfeVar2.h();
                int i3 = aje.h8;
                obj.f = i3;
                obj.e = true;
                obj.d = aje.v0(null, i3, false);
                this.e = obj;
                yi3Var2 = obj;
            }
            if (ki6.a0) {
                canvas.translate(-yi3Var2.g, 0.0f);
                ((yi3) this.e).a(canvas);
                canvas.translate(-nm.M(4.0f), 0.0f);
            } else {
                yi3Var2.a(canvas);
                canvas.translate(nm.M(4.0f) + ((yi3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    public final String n(String str) {
        ArrayList arrayList = (ArrayList) this.c;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.b);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                h(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            tg4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    @Override
    public final boolean n0() {
        return false;
    }

    public final float o() {
        l7 l7Var = ((ykf) this.e).e0;
        if (l7Var == null) {
            return -1.0f;
        }
        if (l7Var.getLayout() != null) {
            return l7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final boolean p(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        ykf ykfVar = (ykf) this.e;
        if (ykfVar.R != null) {
            ChatActivityEnterView chatActivityEnterView = ykfVar.b.a;
            zua zuaVar = chatActivityEnterView.e2;
            RectF rectF2 = chatActivityEnterView.J4;
            if (zuaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                zuaVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > nm.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - nm.M(64.0f);
                    if (chatActivityEnterView.G2 != null && !rectF2.isEmpty() && chatActivityEnterView.G2.getVisibility() == 0) {
                        chatActivityEnterView.G2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - nm.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= nm.M(80.0f)) {
                        return false;
                    }
                }
                ykfVar.R.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    @Override
    public final nmb q(int i, int i2, byte[] bArr) {
        return emb.e(this, bArr, i2);
    }

    @Override
    public final int r0() {
        return 2;
    }

    public final float s() {
        float f2;
        yv1 yv1Var = ((ykf) this.e).b.a.H3;
        if (yv1Var != null) {
            if (yv1Var.a9 != null) {
                return yv1Var.k9 * 0.2f;
            }
            float f3 = yv1Var.g9;
            if (yv1Var.i9 != null) {
                f2 = yv1Var.j9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final float t() {
        uy1 uy1Var = ((ykf) this.e).b.a.I0;
        if (uy1Var != null) {
            return uy1Var.getTextSize();
        }
        return nm.M(18.0f);
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((ae3) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final boolean u(Context context) {
        boolean z;
        if (((Boolean) this.d) == null) {
            if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                z = true;
            } else {
                z = false;
            }
            this.d = Boolean.valueOf(z);
        }
        if (!((Boolean) this.c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.d).booleanValue();
    }

    public final boolean v() {
        yv1 yv1Var = ((ykf) this.e).b.a.H3;
        if (yv1Var != null && yv1Var.C()) {
            return false;
        }
        return true;
    }

    public final boolean w() {
        if (DictationAsr.a0() && DictationAsr.c0().length > 0) {
            return true;
        }
        return false;
    }

    public final boolean x(Context context) {
        boolean z;
        Boolean bool = (Boolean) this.c;
        if (bool == null) {
            if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                z = true;
            } else {
                z = false;
            }
            bool = Boolean.valueOf(z);
            this.c = bool;
        }
        if (!bool.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public final void y(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = awf.D0.matcher(trim);
                int i2 = 0;
                while (true) {
                    if (!matcher.find()) {
                        break;
                    } else if (matcher.group(0).indexOf(48) == 40) {
                        i2++;
                    } else {
                        i2--;
                        if (i2 == 0) {
                            y(i, trim.substring(1, matcher.start()), hashMap);
                            trim = trim.substring(matcher.end()).trim();
                            if (TextUtils.isEmpty(trim)) {
                                return;
                            }
                        }
                    }
                }
                if (i2 != 0) {
                    throw new Exception(h50.i("Premature end of parens in ", trim));
                }
            }
            int i3 = 0;
            while (true) {
                String[] strArr = (String[]) this.e;
                if (i3 < strArr.length) {
                    String str2 = strArr[i3];
                    Locale locale = Locale.US;
                    Matcher matcher2 = Pattern.compile("(?x)([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\[([^\\]]+?)\\])?\\s*" + Pattern.quote(str2) + "(.*)$").matcher(trim);
                    if (!matcher2.find()) {
                        i3++;
                    } else {
                        y(i - 1, matcher2.group(3), hashMap);
                        String group = matcher2.group(2);
                        if (!TextUtils.isEmpty(group)) {
                            y(i, group, hashMap);
                            return;
                        } else {
                            hashMap.put(matcher2.group(1), "");
                            return;
                        }
                    }
                } else {
                    try {
                        Integer.parseInt(trim);
                        return;
                    } catch (Exception unused) {
                        Locale locale2 = Locale.US;
                        if (!Pattern.compile("(?!if|return|true|false)([a-zA-Z_$][a-zA-Z_$0-9]*)$").matcher(trim).find()) {
                            if (trim.charAt(0) != '\"' || trim.charAt(trim.length() - 1) != '\"') {
                                try {
                                    twh.c(trim).toString();
                                    return;
                                } catch (Exception unused2) {
                                    Locale locale3 = Locale.US;
                                    Matcher matcher3 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                                    if (matcher3.find()) {
                                        matcher3.group(1);
                                        y(i - 1, matcher3.group(2), hashMap);
                                        return;
                                    }
                                    Matcher matcher4 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\.([^(]+)|\\[([^]]+)\\])\\s*(?:\\(+([^()]*)\\))?$").matcher(trim);
                                    if (matcher4.find()) {
                                        String group2 = matcher4.group(1);
                                        String group3 = matcher4.group(2);
                                        String group4 = matcher4.group(3);
                                        if (TextUtils.isEmpty(group3)) {
                                            group3 = group4;
                                        }
                                        group3.replace("\"", "");
                                        String group5 = matcher4.group(4);
                                        if (hashMap.get(group2) == null) {
                                            ArrayList arrayList = (ArrayList) this.c;
                                            Matcher matcher5 = Pattern.compile("(?:var\\s+)?" + Pattern.quote(group2) + "\\s*=\\s*\\{\\s*(((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+')\\s*:\\s*function\\(.*?\\)\\s*\\{.*?\\}(?:,\\s*)?)*)\\}\\s*;").matcher((String) this.b);
                                            String str3 = null;
                                            while (true) {
                                                if (!matcher5.find()) {
                                                    break;
                                                }
                                                String group6 = matcher5.group();
                                                String group7 = matcher5.group(2);
                                                if (TextUtils.isEmpty(group7)) {
                                                    str3 = group7;
                                                } else {
                                                    if (!arrayList.contains(group6)) {
                                                        arrayList.add(matcher5.group());
                                                    }
                                                    str3 = group7;
                                                }
                                            }
                                            Matcher matcher6 = Pattern.compile("((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+'))\\s*:\\s*function\\(([a-z,]+)\\)\\{([^}]+)\\}").matcher(str3);
                                            while (matcher6.find()) {
                                                h(matcher6.group(3), matcher6.group(2).split(","));
                                            }
                                        }
                                        if (group5 != null) {
                                            if (trim.charAt(trim.length() - 1) == ')') {
                                                if (group5.length() != 0) {
                                                    for (String str4 : group5.split(",")) {
                                                        y(i, str4, hashMap);
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            throw new Exception("last char not ')'");
                                        }
                                        return;
                                    }
                                    Matcher matcher7 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                                    if (matcher7.find()) {
                                        hashMap.get(matcher7.group(1));
                                        y(i - 1, matcher7.group(2), hashMap);
                                        return;
                                    }
                                    int i4 = 0;
                                    while (true) {
                                        String[] strArr2 = (String[]) this.d;
                                        if (i4 < strArr2.length) {
                                            String str5 = strArr2[i4];
                                            Locale locale4 = Locale.US;
                                            Matcher matcher8 = Pattern.compile("(.+?)" + Pattern.quote(str5) + "(.+)").matcher(trim);
                                            if (matcher8.find()) {
                                                boolean[] zArr = new boolean[1];
                                                int i5 = i - 1;
                                                z(matcher8.group(1), hashMap, zArr, i5);
                                                if (!zArr[0]) {
                                                    z(matcher8.group(2), hashMap, zArr, i5);
                                                    if (zArr[0]) {
                                                        throw new Exception(ss6.p("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(ss6.p("Premature left-side return of ", str5, " in ", trim));
                                                }
                                            }
                                            i4++;
                                        } else {
                                            Locale locale5 = Locale.US;
                                            Matcher matcher9 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                            if (matcher9.find()) {
                                                n(matcher9.group(1));
                                            }
                                            throw new Exception("Unsupported JS expression ".concat(trim));
                                        }
                                    }
                                }
                            } else {
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    public final void z(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i >= 0) {
            zArr[0] = false;
            String trim = str.trim();
            Matcher matcher = awf.B0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = awf.C0.matcher(trim);
                if (matcher2.find()) {
                    trim = trim.substring(matcher2.group(0).length());
                    zArr[0] = true;
                }
            }
            y(i, trim, hashMap);
            return;
        }
        throw new Exception("recursion limit reached");
    }

    @Override
    public final void b0() {
    }

    @Override
    public final void reset() {
    }

    public fha(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public fha(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public fha(pz2 pz2Var, la3 la3Var, wj1 wj1Var) {
        this.a = (byte) 17;
        this.b = pz2Var;
        this.c = wj1Var;
        this.d = vvg.a(Integer.MAX_VALUE, null, 6);
        this.e = new yu9((byte) 7);
        h26 h26Var = (h26) pz2Var.c().get(gn7.b);
        if (h26Var != null) {
            h26Var.invokeOnCompletion(new pp7(la3Var, this, (byte) 1));
        }
    }

    public fha(byte b, boolean z) {
        this.a = b;
    }

    public fha(un2 un2Var) {
        this.a = (byte) 13;
        LinkedHashSet linkedHashSet = bt3.p;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) un2Var.d);
        for (Class cls : (LinkedHashSet) un2Var.e) {
            arrayList.add(bt3.q.get(cls));
        }
        this.b = arrayList;
        dy3 dy3Var = (dy3) un2Var.f;
        dy3 obj = dy3Var == null ? new Object() : dy3Var;
        this.d = obj;
        this.e = (ArrayList) un2Var.c;
        ArrayList arrayList2 = (ArrayList) un2Var.b;
        this.c = arrayList2;
        obj.h(new dy3(arrayList2, Collections.EMPTY_MAP, (byte) 12));
    }

    public fha(xi3 xi3Var) {
        this.a = (byte) 5;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = xi3Var;
    }

    public fha(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public fha(Typeface typeface, nm7 nm7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = (byte) 11;
        this.e = typeface;
        this.b = nm7Var;
        this.d = new pm7(1024);
        int a = nm7Var.a(6);
        if (a != 0) {
            int i5 = a + nm7Var.a;
            i = nm7Var.b.getInt(nm7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i << 1];
        int a2 = nm7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + nm7Var.a;
            i2 = nm7Var.b.getInt(nm7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            l14 l14Var = new l14(this, i7);
            mm7 b = l14Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.c, i7 << 1);
            mm7 b2 = l14Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                pm7 pm7Var = (pm7) this.d;
                mm7 b3 = l14Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i9 = a5 + b3.a;
                    i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                pm7Var.a(l14Var, 0, i4 - 1);
            } else {
                ji6.l("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public fha(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 10:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 14:
                this.b = new z68();
                this.c = new z68();
                this.d = new rf8();
                return;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                return;
        }
    }

    public fha(String str) {
        this.a = (byte) 22;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public fha(dt4 dt4Var) {
        this.a = (byte) 2;
        this.b = dt4Var;
        this.c = null;
        this.d = cne.a;
        this.e = null;
    }

    public fha(ykf ykfVar, ViewGroup viewGroup) {
        this.a = (byte) 21;
        this.e = ykfVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    public fha(yv7 yv7Var, uv7 uv7Var) {
        this.a = (byte) 12;
        ?? obj = new Object();
        obj.a = new int[16];
        this.d = obj;
        this.b = yv7Var;
        this.c = uv7Var;
    }

    public fha(xwe xweVar, boolean[] zArr) {
        this.a = (byte) 15;
        this.b = xweVar;
        this.c = zArr;
        int i = xweVar.a;
        this.d = new boolean[i];
        this.e = new boolean[i];
    }

    @Override
    public final void Z(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
