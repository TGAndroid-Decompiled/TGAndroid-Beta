package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Inflater;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class r7g implements jv4, ts7, uhb, yf9, b99, w19 {
    public static volatile r7g e;
    public static final w38 f = new Object();
    public Object a;
    public Object b;
    public Object c;
    public Object d;

    public r7g(byte b) {
        switch (b) {
            case 6:
                this.a = new ArrayList();
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 10:
                this.a = new ml7(0);
                this.c = new HashSet();
                long currentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.d = new nl7(currentTimeMillis, currentTimeMillis);
                return;
            case 14:
                this.a = new h48();
                this.b = new h48();
                this.c = new nc8();
                return;
            default:
                this.a = new ArrayDeque();
                return;
        }
    }

    public static boolean G() {
        return gg7.g1().getBoolean("voice_field_save_text", true);
    }

    public static r7g t(bid bidVar) {
        ArrayList arrayList;
        r7g r7gVar;
        int i;
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(5);
        int i3 = calendar.get(2) + 1;
        int i4 = calendar.get(1);
        calendar.add(5, -1);
        int i5 = calendar.get(5);
        int i6 = calendar.get(2) + 1;
        calendar.get(1);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, 1);
        int i7 = calendar2.get(5);
        int i8 = calendar2.get(2) + 1;
        calendar2.get(1);
        r7g r7gVar2 = new r7g(i2 + "_" + i3 + "_" + i4, (byte) 3);
        ArrayList<kub> arrayList2 = bidVar.contacts;
        int size = arrayList2.size();
        int i9 = 0;
        while (i9 < size) {
            kub kubVar = arrayList2.get(i9);
            i9++;
            kub kubVar2 = kubVar;
            elb elbVar = kubVar2.birthday;
            int i10 = elbVar.day;
            s8d s8dVar = null;
            if (i10 == i2 && elbVar.month == i3) {
                arrayList = (ArrayList) r7gVar2.c;
            } else if (i10 == i5 && elbVar.month == i6) {
                arrayList = (ArrayList) r7gVar2.b;
            } else if (i10 == i7 && elbVar.month == i8) {
                arrayList = (ArrayList) r7gVar2.d;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                int i11 = 0;
                while (true) {
                    if (i11 < bidVar.users.size()) {
                        r7gVar = r7gVar2;
                        i = i7;
                        if (bidVar.users.get(i11).id == kubVar2.contact_id) {
                            s8dVar = bidVar.users.get(i11);
                            break;
                        }
                        i11++;
                        i7 = i;
                        r7gVar2 = r7gVar;
                    } else {
                        r7gVar = r7gVar2;
                        i = i7;
                        break;
                    }
                }
                if (s8dVar != null && !iif.D(s8dVar)) {
                    arrayList.add(s8dVar);
                }
            } else {
                r7gVar = r7gVar2;
                i = i7;
            }
            i7 = i;
            r7gVar2 = r7gVar;
        }
        return r7gVar2;
    }

    public final float A() {
        ux1 ux1Var = ((vwf) this.d).b.a.I0;
        if (ux1Var != null) {
            return ux1Var.getTextSize();
        }
        return pm.M(18.0f);
    }

    public final boolean B() {
        wu1 wu1Var = ((vwf) this.d).b.a.H3;
        if (wu1Var != null && wu1Var.B()) {
            return false;
        }
        return true;
    }

    public final boolean C() {
        if (DictationAsr.a0() && DictationAsr.c0().length > 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean C0() {
        return false;
    }

    public final void D(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = n7g.D0.matcher(trim);
                int i2 = 0;
                while (true) {
                    if (!matcher.find()) {
                        break;
                    } else if (matcher.group(0).indexOf(48) == 40) {
                        i2++;
                    } else {
                        i2--;
                        if (i2 == 0) {
                            D(i, trim.substring(1, matcher.start()), hashMap);
                            trim = trim.substring(matcher.end()).trim();
                            if (TextUtils.isEmpty(trim)) {
                                return;
                            }
                        }
                    }
                }
                if (i2 != 0) {
                    throw new Exception(c50.i("Premature end of parens in ", trim));
                }
            }
            int i3 = 0;
            while (true) {
                String[] strArr = (String[]) this.d;
                if (i3 < strArr.length) {
                    String str2 = strArr[i3];
                    Locale locale = Locale.US;
                    Matcher matcher2 = Pattern.compile("(?x)([a-zA-Z_$][a-zA-Z_$0-9]*)(?:\\[([^\\]]+?)\\])?\\s*" + Pattern.quote(str2) + "(.*)$").matcher(trim);
                    if (!matcher2.find()) {
                        i3++;
                    } else {
                        D(i - 1, matcher2.group(3), hashMap);
                        String group = matcher2.group(2);
                        if (!TextUtils.isEmpty(group)) {
                            D(i, group, hashMap);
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
                                    l8i.c(trim).toString();
                                    return;
                                } catch (Exception unused2) {
                                    Locale locale3 = Locale.US;
                                    Matcher matcher3 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                                    if (matcher3.find()) {
                                        matcher3.group(1);
                                        D(i - 1, matcher3.group(2), hashMap);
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
                                            ArrayList arrayList = (ArrayList) this.a;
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
                                                g(matcher6.group(3), matcher6.group(2).split(","));
                                            }
                                        }
                                        if (group5 != null) {
                                            if (trim.charAt(trim.length() - 1) == ')') {
                                                if (group5.length() != 0) {
                                                    for (String str4 : group5.split(",")) {
                                                        D(i, str4, hashMap);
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
                                        D(i - 1, matcher7.group(2), hashMap);
                                        return;
                                    }
                                    int i4 = 0;
                                    while (true) {
                                        String[] strArr2 = (String[]) this.c;
                                        if (i4 < strArr2.length) {
                                            String str5 = strArr2[i4];
                                            Locale locale4 = Locale.US;
                                            Matcher matcher8 = Pattern.compile("(.+?)" + Pattern.quote(str5) + "(.+)").matcher(trim);
                                            if (matcher8.find()) {
                                                boolean[] zArr = new boolean[1];
                                                int i5 = i - 1;
                                                E(matcher8.group(1), hashMap, zArr, i5);
                                                if (!zArr[0]) {
                                                    E(matcher8.group(2), hashMap, zArr, i5);
                                                    if (zArr[0]) {
                                                        throw new Exception(zo6.p("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(zo6.p("Premature left-side return of ", str5, " in ", trim));
                                                }
                                            }
                                            i4++;
                                        } else {
                                            Locale locale5 = Locale.US;
                                            Matcher matcher9 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                            if (matcher9.find()) {
                                                p(matcher9.group(1));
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

    public final void E(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i >= 0) {
            zArr[0] = false;
            String trim = str.trim();
            Matcher matcher = n7g.B0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = n7g.C0.matcher(trim);
                if (matcher2.find()) {
                    trim = trim.substring(matcher2.group(0).length());
                    zArr[0] = true;
                }
            }
            D(i, trim, hashMap);
            return;
        }
        throw new Exception("recursion limit reached");
    }

    public final boolean F() {
        wu1 wu1Var = ((vwf) this.d).b.a.H3;
        if (wu1Var != null) {
            if (wu1Var.p9 == null) {
                Dialog visibleDialog = wu1Var.getVisibleDialog();
                if (visibleDialog != null && visibleDialog.isShowing()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void H(bt4 bt4Var) {
        mr4 mr4Var = bt4Var.c;
        String str = mr4Var.e;
        HashMap hashMap = (HashMap) this.b;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(mr4Var.e, bt4Var);
        if (os4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + mr4Var);
        }
    }

    public final void I(bt4 bt4Var) {
        HashMap hashMap = (HashMap) this.b;
        mr4 mr4Var = bt4Var.c;
        if (mr4Var.W) {
            ((rs4) this.d).f(mr4Var);
        }
        if (hashMap.get(mr4Var.e) == bt4Var && ((bt4) hashMap.put(mr4Var.e, null)) != null && os4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + mr4Var);
        }
    }

    public final void J() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.d).values()) {
            n(uptimeMillis, jArr);
        }
        this.d = new LinkedHashMap();
    }

    public final void K(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((vwf) this.d).b.a;
        if (Math.abs(chatActivityEnterView.h6 - f2) >= 0.002f) {
            chatActivityEnterView.h6 = f2;
            if (chatActivityEnterView.G2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.G2.setAlpha(chatActivityEnterView.j6 * chatActivityEnterView.h6);
            }
        }
    }

    public final void L(float f2, float f3) {
        boolean z;
        lwf lwfVar;
        int[] iArr = (int[]) this.b;
        int[] iArr2 = (int[]) this.a;
        vwf vwfVar = (vwf) this.d;
        c cVar = vwfVar.b;
        lwf lwfVar2 = vwfVar.R;
        if (lwfVar2 != null && !lwfVar2.T) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (lwfVar = vwfVar.R) != null && (vwfVar.c != 0 || z)) {
            lwfVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.c).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void M(float f2) {
        vwf vwfVar = (vwf) this.d;
        n7 n7Var = vwfVar.e0;
        if (n7Var != null && Math.abs(n7Var.getAlpha() - f2) > 0.002f) {
            vwfVar.e0.setAlpha(f2);
        }
    }

    public final void N(float f2, float f3, float f4, float f5) {
        vwf vwfVar = (vwf) this.d;
        int[] iArr = vwfVar.l0;
        int[] iArr2 = vwfVar.k0;
        n7 n7Var = vwfVar.e0;
        if (n7Var != null && vwfVar.R != null) {
            int max = Math.max(1, Math.round(f4 - f2));
            int max2 = Math.max(1, Math.round(f5 - f3));
            ViewGroup.LayoutParams layoutParams = n7Var.getLayoutParams();
            if (layoutParams != null && (layoutParams.width != max || layoutParams.height != max2)) {
                layoutParams.width = max;
                layoutParams.height = max2;
                n7Var.setLayoutParams(layoutParams);
            }
            Rect clipBounds = n7Var.getClipBounds();
            if (clipBounds == null || clipBounds.width() != max || clipBounds.height() != max2 || clipBounds.left != 0 || clipBounds.top != 0) {
                n7Var.setClipBounds(new Rect(0, 0, max, max2));
            }
            vwfVar.R.getLocationInWindow(iArr2);
            n7Var.getLocationInWindow(iArr);
            float translationX = iArr[0] - n7Var.getTranslationX();
            float translationY = iArr[1] - n7Var.getTranslationY();
            n7Var.setTranslationX((iArr2[0] + f2) - translationX);
            n7Var.setTranslationY((iArr2[1] + f3) - translationY);
        }
    }

    public final ir3 O(String str) {
        if (str != null) {
            mr3 mr3Var = new mr3((ArrayList) this.a, (ct5) this.c, (ArrayList) this.b);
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
                mr3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                mr3Var.i(str.substring(i));
            }
            mr3Var.f(mr3Var.n);
            bt5 d = mr3Var.j.d(new oj3(mr3Var.k, mr3Var.m, false, (byte) 14));
            for (x1 x1Var : mr3Var.o) {
                x1Var.g(d);
            }
            ir3 ir3Var = (ir3) mr3Var.l.b;
            Iterator it = ((ArrayList) this.d).iterator();
            if (!it.hasNext()) {
                return ir3Var;
            }
            throw zo6.l(it);
        }
        scg.i("input must not be null");
        return null;
    }

    @Override
    public final void O0(byte[] bArr, int i, int i2, thb thbVar, zt2 zt2Var) {
        v43 v43Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        nc8 nc8Var = (nc8) this.c;
        int[] iArr = nc8Var.b;
        h48 h48Var = nc8Var.a;
        h48 h48Var2 = (h48) this.b;
        h48 h48Var3 = (h48) this.a;
        h48Var3.L(i + i2, bArr);
        h48Var3.N(i);
        Inflater inflater = (Inflater) this.d;
        if (inflater == null) {
            inflater = new Inflater();
            this.d = inflater;
        }
        if (pjf.V(h48Var3, h48Var2, inflater)) {
            h48Var3.L(h48Var2.c, h48Var2.a);
        }
        int i8 = 0;
        nc8Var.d = 0;
        nc8Var.e = 0;
        nc8Var.f = 0;
        nc8Var.g = 0;
        nc8Var.h = 0;
        nc8Var.i = 0;
        h48Var.K(0);
        nc8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (h48Var3.a() >= 3) {
            int i9 = h48Var3.c;
            int A2 = h48Var3.A();
            int H = h48Var3.H();
            int i10 = h48Var3.b + H;
            if (i10 > i9) {
                h48Var3.N(i9);
                i3 = i8;
                v43Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                h48Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = h48Var3.A();
                                    char c2 = c;
                                    double A4 = h48Var3.A();
                                    double A5 = h48Var3.A() - 128;
                                    double A6 = h48Var3.A() - 128;
                                    iArr[A3] = (h48Var3.A() << 24) | (pjf.j((int) ((1.402d * A5) + A4), 0, 255) << 16) | (pjf.j((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | pjf.j((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    nc8Var = nc8Var;
                                }
                                nc8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                h48Var3.O(3);
                                if ((h48Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = h48Var3.D()) >= 4) {
                                        nc8Var.h = h48Var3.H();
                                        nc8Var.i = h48Var3.H();
                                        h48Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = h48Var.b;
                                int i15 = h48Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    h48Var3.k(i14, min, h48Var.a);
                                    h48Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                nc8Var.d = h48Var3.H();
                                nc8Var.e = h48Var3.H();
                                h48Var3.O(11);
                                nc8Var.f = h48Var3.H();
                                nc8Var.g = h48Var3.H();
                                break;
                            }
                            break;
                    }
                    v43Var = null;
                    i3 = 0;
                } else {
                    if (nc8Var.d != 0 && nc8Var.e != 0 && nc8Var.h != 0 && nc8Var.i != 0 && (i4 = h48Var.c) != 0 && h48Var.b == i4 && nc8Var.c) {
                        h48Var.N(0);
                        int i16 = nc8Var.h * nc8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = h48Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = h48Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | h48Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[h48Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, nc8Var.h, nc8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = nc8Var.d;
                        float f3 = nc8Var.e;
                        v43Var = new v43(null, null, null, createBitmap, nc8Var.g / f3, 0, 0, nc8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, nc8Var.h / f2, nc8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        v43Var = null;
                    }
                    i3 = 0;
                    nc8Var.d = 0;
                    nc8Var.e = 0;
                    nc8Var.f = 0;
                    nc8Var.g = 0;
                    nc8Var.h = 0;
                    nc8Var.i = 0;
                    h48Var.K(0);
                    nc8Var.c = false;
                }
                h48Var3.N(i10);
            }
            if (v43Var != null) {
                arrayList.add(v43Var);
            }
            i8 = i3;
        }
        zt2Var.accept(new y43(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final boolean O1() {
        return false;
    }

    public final void P() {
        boolean z;
        if (((q7g) this.b) == null) {
            q7g q7gVar = (q7g) ((ArrayDeque) this.a).pollFirst();
            this.b = q7gVar;
            if (q7gVar != null) {
                int i = 0;
                o7g o7gVar = new o7g(this, q7gVar, (byte) 0);
                this.c = o7gVar;
                pm.i3(o7gVar, 10000L);
                i29 i29Var = q7gVar.b;
                String str = i29Var.b;
                String str2 = i29Var.f;
                p7g p7gVar = new p7g(this, q7gVar);
                go3 k = v7g.k(str);
                byte[] f2 = v7g.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = i8g.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        qe4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (v7g.y) {
                            v7g v7gVar = v7g.A;
                            if (v7gVar != null) {
                                v7gVar.q();
                                v7g.A = null;
                            }
                            try {
                                v7g v7gVar2 = new v7g(k, str2, f2);
                                v7g.A = v7gVar2;
                                v7gVar2.x = p7gVar;
                                ht htVar = ht.f;
                                if (htVar != null) {
                                    htVar.d.add(v7gVar2);
                                }
                                v7gVar2.j.execute(new s7g(v7gVar2, (byte) 1));
                                pm.h3(new s7g(v7gVar2, (byte) 2));
                                i = v7g.A.i.getLocalPort();
                            } catch (Exception e2) {
                                qe4.g(e2, true);
                                v7g v7gVar3 = v7g.A;
                                if (v7gVar3 != null) {
                                    v7gVar3.q();
                                    v7g.A = null;
                                }
                            }
                        }
                    }
                }
                q7gVar.d = i;
                if (i == 0) {
                    q(q7gVar);
                }
            }
        }
    }

    public final java.lang.Object Q(defpackage.ix2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7g.Q(ix2):java.lang.Object");
    }

    public final Bundle R(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.c;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    @Override
    public final void a() {
        gn7 gn7Var = (gn7) this.c;
        if (((ss7) this.b) == null) {
            return;
        }
        r7g r7gVar = (r7g) this.d;
        if (r7gVar != null) {
            r7gVar.a();
            this.d = null;
        }
        int i = gn7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            ws7 ws7Var = (ws7) this.a;
            ss7 ss7Var = (ss7) this.b;
            if (i2 >= 0 && i2 < gn7Var.b) {
                ws7Var.n(ss7Var, gn7Var.a[i2]);
            } else {
                qf6.h(gn7Var.b - 1, loa.n(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        gn7Var.b = 0;
        this.a = null;
        this.b = null;
    }

    public final r7g b(int i) {
        if (((ss7) this.b) == null) {
            return this;
        }
        gn7 gn7Var = (gn7) this.c;
        int i2 = gn7Var.b + 1;
        int[] iArr = gn7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            gn7Var.a = iArr;
        }
        int i3 = gn7Var.b;
        iArr[i3] = i;
        gn7Var.b = i3 + 1;
        ((ws7) this.a).a((ss7) this.b, i);
        return this;
    }

    @Override
    public final int b1() {
        return 2;
    }

    public final void c(mr4 mr4Var) {
        if (!((ArrayList) this.a).contains(mr4Var)) {
            synchronized (((ArrayList) this.a)) {
                ((ArrayList) this.a).add(mr4Var);
            }
            mr4Var.w = true;
            return;
        }
        tk4.g(mr4Var, "Fragment already added: ");
    }

    public final r7g d(int i) {
        if (((ss7) this.b) == null) {
            return this;
        }
        r7g r7gVar = (r7g) this.d;
        if (r7gVar == null) {
            r7gVar = new r7g(ws7.e(), (ss7) this.b);
            this.d = r7gVar;
        }
        r7gVar.b(i);
        return this;
    }

    public final void e(gj7 gj7Var) {
        if (gj7Var instanceof ml7) {
            this.a = (ml7) gj7Var;
        } else if (gj7Var instanceof kl7) {
            this.b = (kl7) gj7Var;
        } else if (gj7Var instanceof nl7) {
            this.d = (nl7) gj7Var;
        } else if (gj7Var instanceof eq6) {
            ((HashSet) this.c).add((eq6) gj7Var);
        } else {
            qf6.j("Unsupported metadata");
        }
    }

    @Override
    public final void f() {
        pm.i3(new uf9((e) this.a, (Context) this.b, (wue) this.c, (cj9) this.d, (byte) 2), 200L);
    }

    public final void g(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            E(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    @Override
    public final khb g0(int i, int i2, byte[] bArr) {
        return loa.e(this, bArr, i2);
    }

    @Override
    public final Object mo4get() {
        return new sca((Executor) ((w19) this.a).mo4get(), (cw9) ((w19) this.b).mo4get(), (oh2) ((c27) this.c).mo4get(), (cw9) ((w19) this.d).mo4get(), (byte) 23);
    }

    public final boolean h() {
        ChatActivityEnterView chatActivityEnterView = ((vwf) this.d).b.a;
        if (!chatActivityEnterView.S && !nth.B(chatActivityEnterView.I3)) {
            return true;
        }
        return false;
    }

    @Override
    public final void i() {
        pm.i3(new e49((e) this.a, (cj9) this.d, (byte) 22), 200L);
    }

    public final boolean j(long j) {
        ArrayList arrayList = (ArrayList) this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((s8d) obj).id == j) {
                return true;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.c;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            if (((s8d) obj2).id == j) {
                return true;
            }
        }
        ArrayList arrayList3 = (ArrayList) this.d;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            if (((s8d) obj3).id == j) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final void k() {
        e eVar = (e) this.a;
        eVar.showDialog(new gq8(eVar, 3, true));
    }

    public final cn0 l(lwf lwfVar) {
        cn0 cn0Var;
        um0 um0Var;
        ChatActivityEnterView chatActivityEnterView = ((vwf) this.d).b.a;
        float f2 = ChatActivityEnterView.s9;
        ma2 I0 = chatActivityEnterView.I0();
        en0 en0Var = chatActivityEnterView.N1;
        if (en0Var != null && I0 != null && (cn0Var = I0.r) != null && (um0Var = cn0Var.w) != null) {
            return en0Var.c(lwfVar, um0Var, false);
        }
        return null;
    }

    public final java.lang.Object m(defpackage.ix2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7g.m(ix2):java.lang.Object");
    }

    public final void n(long j, long[] jArr) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.b).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((zf) this.c).b;
                iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j3));
                if (O0 != null && !O0.min) {
                    j2 = O0.access_hash;
                } else {
                    j2 = 0;
                }
                vc4 vc4Var = new vc4(j3, j2, i, "list_view", null, "chat_list", null, sc4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                vc4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = sc4.i(i2);
                if (i3 != null) {
                    sc4.e.postRunnable(new oc4(i3, vc4Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void o(Throwable th) {
        ((i37) this.d).c.remove((l07) this.a);
        a9i.a((pn5) this.c);
    }

    @Override
    public final void o0(android.view.View r14, defpackage.p99 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r7g.o0(android.view.View, p99, boolean, boolean):void");
    }

    @Override
    public final void onSuccess(Object obj) {
        j07 j07Var = (j07) obj;
        pn5 pn5Var = (pn5) this.c;
        n17 n17Var = (n17) this.b;
        i37 i37Var = (i37) this.d;
        CopyOnWriteArraySet copyOnWriteArraySet = i37Var.c;
        oh2 oh2Var = i37Var.b;
        l07 l07Var = (l07) this.a;
        copyOnWriteArraySet.remove(l07Var);
        boolean z = false;
        try {
            if (!n17Var.i()) {
                b37 b37Var = (b37) l07Var.e;
                b37Var.getClass();
                IBinder asBinder = b37Var.a.asBinder();
                j07Var.getClass();
                if (oh2Var.B(l07Var)) {
                    log.g("MediaSessionStub", "Controller " + l07Var + " has sent connection request multiple times");
                }
                oh2Var.f(asBinder, l07Var, j07Var.a, j07Var.b);
                a01 x = oh2Var.x(l07Var);
                if (x == null) {
                    log.g("MediaSessionStub", "Ignoring connection request from unknown controller info");
                } else {
                    n17Var.t();
                    yl8 yl8Var = n17Var.t;
                    ul8 ul8Var = n17Var.s;
                    n17Var.t();
                    jl8 jl8Var = j07Var.b;
                    ul8 a0 = i37Var.a0(i37Var.b0(ul8Var));
                    if (oh2Var.B(l07Var)) {
                        zye zyeVar = a0.j;
                        t8f t8fVar = a0.F;
                        oh2Var.O();
                        et2 et2Var = (et2) ((cu) oh2Var.c).get(l07Var);
                        if (et2Var != null) {
                            et2Var.h = zyeVar;
                            et2Var.i = t8fVar;
                        }
                    }
                    MediaSession.Token token = ((u07) n17Var.h.p.b).c.b;
                    n17Var.t();
                    vr5 vr5Var = j07Var.c;
                    if (vr5Var == null) {
                        n17Var.t();
                        vr5Var = n17Var.y;
                    }
                    vr5 vr5Var2 = j07Var.d;
                    if (vr5Var2 == null) {
                        n17Var.t();
                        vr5Var2 = n17Var.z;
                    }
                    n17Var.t();
                    vr5 vr5Var3 = vr5Var;
                    wd9 wd9Var = n17Var.r;
                    vr5 vr5Var4 = vr5Var2;
                    ada adaVar = j07Var.a;
                    jl8 q = yl8Var.q();
                    Bundle bundle = new Bundle(n17Var.j.a.d);
                    Bundle bundle2 = j07Var.e;
                    if (bundle2 == null) {
                        n17Var.t();
                        bundle2 = n17Var.A;
                    }
                    ht2 ht2Var = new ht2(i37Var, vr5Var3, vr5Var4, wd9Var, adaVar, jl8Var, q, bundle, bundle2, a0, token);
                    if (!n17Var.i()) {
                        try {
                            ((on5) pn5Var).a(x.l(), ht2Var.a(l07Var.c));
                            z = true;
                        } catch (RemoteException unused) {
                        }
                        if (z) {
                            if (!n17Var.x || !n17.j(l07Var)) {
                                n17Var.e.getClass();
                                return;
                            }
                            return;
                        }
                        a9i.a(pn5Var);
                        return;
                    }
                }
            }
            a9i.a(pn5Var);
        } catch (Throwable th) {
            if (0 == 0) {
                a9i.a(pn5Var);
            }
            throw th;
        }
    }

    public final String p(String str) {
        ArrayList arrayList = (ArrayList) this.a;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.b);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                g(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e2) {
            arrayList.clear();
            qe4.g(e2, true);
        }
        return TextUtils.join("", arrayList);
    }

    @Override
    public final boolean p0() {
        return true;
    }

    public final void q(q7g q7gVar) {
        if (((q7g) this.b) != q7gVar) {
            return;
        }
        o7g o7gVar = (o7g) this.c;
        if (o7gVar != null) {
            pm.r(o7gVar);
            this.c = null;
        }
        o7g o7gVar2 = (o7g) this.d;
        if (o7gVar2 != null) {
            pm.r(o7gVar2);
            this.d = null;
        }
        synchronized (v7g.y) {
            v7g v7gVar = v7g.A;
            if (v7gVar != null) {
                v7gVar.q();
                v7g.A = null;
            }
        }
        this.b = null;
        q7gVar.c.run(-1L);
        P();
    }

    public final mr4 r(String str) {
        bt4 bt4Var = (bt4) ((HashMap) this.b).get(str);
        if (bt4Var != null) {
            return bt4Var.c;
        }
        return null;
    }

    public final mr4 s(String str) {
        for (bt4 bt4Var : ((HashMap) this.b).values()) {
            if (bt4Var != null) {
                mr4 mr4Var = bt4Var.c;
                if (!str.equals(mr4Var.e)) {
                    mr4Var = mr4Var.P.c.s(str);
                }
                if (mr4Var != null) {
                    return mr4Var;
                }
            }
        }
        return null;
    }

    public final ArrayList u() {
        ArrayList arrayList = new ArrayList();
        for (bt4 bt4Var : ((HashMap) this.b).values()) {
            if (bt4Var != null) {
                arrayList.add(bt4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList v() {
        ArrayList arrayList = new ArrayList();
        for (bt4 bt4Var : ((HashMap) this.b).values()) {
            if (bt4Var != null) {
                arrayList.add(bt4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final float w() {
        n7 n7Var = ((vwf) this.d).e0;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final boolean x(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.b;
        int[] iArr3 = (int[]) this.a;
        vwf vwfVar = (vwf) this.d;
        if (vwfVar.R != null) {
            ChatActivityEnterView chatActivityEnterView = vwfVar.b.a;
            cqa cqaVar = chatActivityEnterView.e2;
            RectF rectF2 = chatActivityEnterView.J4;
            if (cqaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                cqaVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > pm.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - pm.M(64.0f);
                    if (chatActivityEnterView.G2 != null && !rectF2.isEmpty() && chatActivityEnterView.G2.getVisibility() == 0) {
                        chatActivityEnterView.G2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - pm.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= pm.M(80.0f)) {
                        return false;
                    }
                }
                vwfVar.R.getLocationInWindow(iArr3);
                ((ViewGroup) this.c).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    public final List y() {
        ArrayList arrayList;
        if (((ArrayList) this.a).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.a)) {
            arrayList = new ArrayList((ArrayList) this.a);
        }
        return arrayList;
    }

    public final float z() {
        float f2;
        wu1 wu1Var = ((vwf) this.d).b.a.H3;
        if (wu1Var != null) {
            if (wu1Var.a9 != null) {
                return wu1Var.k9 * 0.2f;
            }
            float f3 = wu1Var.g9;
            if (wu1Var.i9 != null) {
                f2 = wu1Var.j9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    @Override
    public final void p1() {
    }

    @Override
    public final void reset() {
    }

    public r7g(Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.a = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public r7g(Object obj, Object obj2, Object obj3, Object obj4) {
        this.d = obj;
        this.a = obj2;
        this.b = obj3;
        this.c = obj4;
    }

    public r7g(String str, byte b) {
        switch (b) {
            case 22:
                this.a = new ArrayList();
                this.c = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
                this.d = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
                this.b = str;
                return;
            default:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.a = str;
                return;
        }
    }

    public r7g(wd9 wd9Var, xn7 xn7Var, nw3 nw3Var, xn7 xn7Var2) {
        Object obj;
        if (wd9Var != null) {
            obj = vr5.q(wd9Var);
        } else {
            mp4 mp4Var = vr5.b;
            obj = wd9.e;
        }
        this.a = obj;
        this.b = xn7Var;
        this.c = nw3Var;
        this.d = xn7Var2;
    }

    public r7g(JSONObject jSONObject) {
        this.a = jSONObject.getString("clientId");
        this.b = jSONObject.has("challengeAnswer") ? Base64.decode(jSONObject.getString("challengeAnswer"), 2) : null;
        this.c = jSONObject.has("body") ? Base64.decode(jSONObject.getString("body"), 2) : null;
    }

    public r7g(ws7 ws7Var, ss7 ss7Var) {
        ?? obj = new Object();
        obj.a = new int[16];
        this.c = obj;
        this.a = ws7Var;
        this.b = ss7Var;
    }

    @Override
    public final void o1(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
