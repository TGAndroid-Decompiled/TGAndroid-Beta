package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.ViewGroup;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.Inflater;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class qra implements g38, azb, ct9, me9 {
    public static qra f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public qra(File file) {
        String str;
        String str2;
        this.a = (byte) 8;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        HashMap hashMap2 = new HashMap();
        this.d = hashMap2;
        long[] jArr = new long[1];
        this.e = jArr;
        this.b = file;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
        hashMap.putAll(X(bufferedReader));
        bw6 bw6Var = (bw6) hashMap.get("content-type");
        if (bw6Var == null) {
            str = null;
        } else {
            str = (String) bw6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            aw6 aw6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (aw6Var != null) {
                        aw6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(aw6Var);
                        bw6 bw6Var2 = (bw6) aw6Var.a.get("content-location");
                        if (bw6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = bw6Var2.a;
                        }
                        hashMap2.put(str2, aw6Var);
                    }
                    aw6Var = new aw6();
                    aw6Var.b = (File) this.b;
                    aw6Var.a.putAll(X(bufferedReader));
                    aw6Var.c = jArr[0];
                }
            }
            if (aw6Var != null && aw6Var.c != 0 && aw6Var.d != 0) {
                arrayList.add(aw6Var);
                bw6 bw6Var3 = (bw6) aw6Var.a.get("content-location");
                hashMap2.put(bw6Var3 != null ? bw6Var3.a : null, aw6Var);
            }
        }
        bufferedReader.close();
    }

    public static synchronized qra B() {
        qra qraVar;
        synchronized (qra.class) {
            qraVar = f;
            if (qraVar == null) {
                qraVar = new qra((byte) 0);
                f = qraVar;
            }
        }
        return qraVar;
    }

    public static boolean M() {
        return pq7.f1().getBoolean("voice_field_save_text", true);
    }

    public static void Z(long j, HashMap hashMap) {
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

    public static void g(String str, String str2, HashMap hashMap) {
        bw6 bw6Var = new bw6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = ax2.n(1, 1, trim3);
                    }
                    bw6Var.b.put(trim2, trim3);
                } else {
                    bw6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), bw6Var);
    }

    public final List A() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    public final float C() {
        float f2;
        yx1 yx1Var = ((ebd) this.e).b.a.H3;
        if (yx1Var != null) {
            if (yx1Var.Z8 != null) {
                return yx1Var.j9 * 0.2f;
            }
            float f3 = yx1Var.f9;
            if (yx1Var.h9 != null) {
                f2 = yx1Var.i9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final float D() {
        w02 w02Var = ((ebd) this.e).b.a.I0;
        if (w02Var != null) {
            return w02Var.getTextSize();
        }
        return cn.M(18.0f);
    }

    public final boolean E(Context context) {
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

    public final boolean F() {
        yx1 yx1Var = ((ebd) this.e).b.a.H3;
        if (yx1Var != null && yx1Var.B()) {
            return false;
        }
        return true;
    }

    public final boolean G() {
        if (DictationAsr.a0() && DictationAsr.c0().length > 0) {
            return true;
        }
        return false;
    }

    public final boolean H() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qra.H():boolean");
    }

    public final boolean I(Context context) {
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

    public final void J(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = kmd.D0.matcher(trim);
                int i2 = 0;
                while (true) {
                    if (!matcher.find()) {
                        break;
                    } else if (matcher.group(0).indexOf(48) == 40) {
                        i2++;
                    } else {
                        i2--;
                        if (i2 == 0) {
                            J(i, trim.substring(1, matcher.start()), hashMap);
                            trim = trim.substring(matcher.end()).trim();
                            if (TextUtils.isEmpty(trim)) {
                                return;
                            }
                        }
                    }
                }
                if (i2 != 0) {
                    throw new Exception(y50.i("Premature end of parens in ", trim));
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
                        J(i - 1, matcher2.group(3), hashMap);
                        String group = matcher2.group(2);
                        if (!TextUtils.isEmpty(group)) {
                            J(i, group, hashMap);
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
                                    new JSONObject(trim).toString();
                                    return;
                                } catch (Exception unused2) {
                                    Locale locale3 = Locale.US;
                                    Matcher matcher3 = Pattern.compile("([a-zA-Z_$][a-zA-Z_$0-9]*)\\[(.+)\\]$").matcher(trim);
                                    if (matcher3.find()) {
                                        matcher3.group(1);
                                        J(i - 1, matcher3.group(2), hashMap);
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
                                                k(matcher6.group(3), matcher6.group(2).split(","));
                                            }
                                        }
                                        if (group5 != null) {
                                            if (trim.charAt(trim.length() - 1) == ')') {
                                                if (group5.length() != 0) {
                                                    for (String str4 : group5.split(",")) {
                                                        J(i, str4, hashMap);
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
                                        J(i - 1, matcher7.group(2), hashMap);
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
                                                K(matcher8.group(1), hashMap, zArr, i5);
                                                if (!zArr[0]) {
                                                    K(matcher8.group(2), hashMap, zArr, i5);
                                                    if (zArr[0]) {
                                                        throw new Exception(yz6.n("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(yz6.n("Premature left-side return of ", str5, " in ", trim));
                                                }
                                            }
                                            i4++;
                                        } else {
                                            Locale locale5 = Locale.US;
                                            Matcher matcher9 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                            if (matcher9.find()) {
                                                q(matcher9.group(1));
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

    public final void K(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i >= 0) {
            zArr[0] = false;
            String trim = str.trim();
            Matcher matcher = kmd.B0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = kmd.C0.matcher(trim);
                if (matcher2.find()) {
                    trim = trim.substring(matcher2.group(0).length());
                    zArr[0] = true;
                }
            }
            J(i, trim, hashMap);
            return;
        }
        throw new Exception("recursion limit reached");
    }

    public final boolean L() {
        yx1 yx1Var = ((ebd) this.e).b.a.H3;
        if (yx1Var != null) {
            if (yx1Var.o9 == null) {
                Dialog visibleDialog = yx1Var.getVisibleDialog();
                if (visibleDialog != null && visibleDialog.isShowing()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void N(uz4 uz4Var) {
        ey4 ey4Var = uz4Var.c;
        String str = ey4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(ey4Var.e, uz4Var);
        if (hz4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + ey4Var);
        }
    }

    public final void O(uz4 uz4Var) {
        HashMap hashMap = (HashMap) this.c;
        ey4 ey4Var = uz4Var.c;
        if (ey4Var.W) {
            ((kz4) this.e).f(ey4Var);
        }
        if (hashMap.get(ey4Var.e) == uz4Var && ((uz4) hashMap.put(ey4Var.e, null)) != null && hz4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + ey4Var);
        }
    }

    public final void P() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.e).values()) {
            p(uptimeMillis, jArr);
        }
        this.e = new LinkedHashMap();
    }

    public final boolean Q(i9 i9Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(v(i9Var), new yf7((Context) this.c, (d0c) menuItem));
    }

    public final boolean R(i9 i9Var, qf7 qf7Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        yzb v = v(i9Var);
        f5b f5bVar = (f5b) this.e;
        Menu menu = (Menu) f5bVar.get(qf7Var);
        if (menu == null) {
            menu = new og7((Context) this.c, qf7Var);
            f5bVar.put(qf7Var, menu);
        }
        return callback.onCreateActionMode(v, menu);
    }

    public final void S(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((ebd) this.e).b.a;
        if (Math.abs(chatActivityEnterView.h6 - f2) >= 0.002f) {
            chatActivityEnterView.h6 = f2;
            if (chatActivityEnterView.G2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.G2.setAlpha(chatActivityEnterView.j6 * chatActivityEnterView.h6);
            }
        }
    }

    public final void T(float f2, float f3) {
        boolean z;
        vad vadVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        ebd ebdVar = (ebd) this.e;
        c cVar = ebdVar.b;
        vad vadVar2 = ebdVar.R;
        if (vadVar2 != null && !vadVar2.T) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (vadVar = ebdVar.R) != null && (ebdVar.c != 0 || z)) {
            vadVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void U(float f2) {
        ebd ebdVar = (ebd) this.e;
        n7 n7Var = ebdVar.e0;
        if (n7Var != null && Math.abs(n7Var.getAlpha() - f2) > 0.002f) {
            ebdVar.e0.setAlpha(f2);
        }
    }

    public final void V(float f2, float f3, float f4, float f5) {
        ebd ebdVar = (ebd) this.e;
        int[] iArr = ebdVar.l0;
        int[] iArr2 = ebdVar.k0;
        n7 n7Var = ebdVar.e0;
        if (n7Var != null && ebdVar.R != null) {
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
            ebdVar.R.getLocationInWindow(iArr2);
            n7Var.getLocationInWindow(iArr);
            float translationX = iArr[0] - n7Var.getTranslationX();
            float translationY = iArr[1] - n7Var.getTranslationY();
            n7Var.setTranslationX((iArr2[0] + f2) - translationX);
            n7Var.setTranslationY((iArr2[1] + f3) - translationY);
        }
    }

    public final ew3 W(String str) {
        if (str != null) {
            iw3 iw3Var = new iw3((ArrayList) this.b, (i26) this.d, (ArrayList) this.c);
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
                iw3Var.i(str.substring(i, i2));
                i = i2 + 1;
                if (i < str.length() && str.charAt(i2) == '\r' && str.charAt(i) == '\n') {
                    i = i2 + 2;
                }
            }
            if (str.length() > 0 && (i == 0 || i < str.length())) {
                iw3Var.i(str.substring(i));
            }
            iw3Var.f(iw3Var.n);
            h26 d = iw3Var.j.d(new aj4(iw3Var.k, iw3Var.m, (byte) 8));
            for (x1 x1Var : iw3Var.o) {
                x1Var.g(d);
            }
            ew3 ew3Var = (ew3) iw3Var.l.b;
            Iterator it = ((ArrayList) this.e).iterator();
            if (!it.hasNext()) {
                return ew3Var;
            }
            throw yz6.j(it);
        }
        uod.j("input must not be null");
        return null;
    }

    public final HashMap X(BufferedReader bufferedReader) {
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
                            sb = rl4.s(trim3);
                            str = trim2;
                        } else {
                            g(trim2, trim3, hashMap);
                        }
                    }
                }
            }
            g(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            g(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    public final void Y(int i, xaa xaaVar) {
        boolean z;
        SparseArray sparseArray = (SparseArray) this.c;
        String str = ayc.a;
        if (sparseArray.indexOfKey(i) >= 0) {
            z = true;
        } else {
            z = false;
        }
        alf.p("Exactly one SampleExporter can be added for each track type.", !z);
        sparseArray.put(i, xaaVar);
    }

    @Override
    public final void a() {
        ox7 ox7Var = (ox7) this.d;
        if (((f38) this.c) == null) {
            return;
        }
        qra qraVar = (qra) this.e;
        if (qraVar != null) {
            qraVar.a();
            this.e = null;
        }
        int i = ox7Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            j38 j38Var = (j38) this.b;
            f38 f38Var = (f38) this.c;
            if (i2 >= 0 && i2 < ox7Var.b) {
                j38Var.n(f38Var, ox7Var.a[i2]);
            } else {
                wo6.h(ox7Var.b - 1, xyb.k(i2, "Index ", " must be in 0.."));
                return;
            }
        }
        ox7Var.b = 0;
        this.b = null;
        this.c = null;
    }

    public final java.lang.Object a0(defpackage.y13 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qra.a0(y13):java.lang.Object");
    }

    public final qra b(int i) {
        if (((f38) this.c) == null) {
            return this;
        }
        ox7 ox7Var = (ox7) this.d;
        int i2 = ox7Var.b + 1;
        int[] iArr = ox7Var.a;
        if (iArr.length < i2) {
            iArr = Arrays.copyOf(iArr, Math.max(i2, (iArr.length * 3) / 2));
            ox7Var.a = iArr;
        }
        int i3 = ox7Var.b;
        iArr[i3] = i;
        ox7Var.b = i3 + 1;
        ((j38) this.b).a((f38) this.c, i);
        return this;
    }

    public final sj0 b0(List list) {
        sj0 sj0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList h2 = h(list);
        if (h2.size() < 2) {
            return (sj0) xef.b(h2, null);
        }
        Collections.sort(h2, new wa((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((sj0) h2.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= h2.size()) {
                break;
            }
            sj0 sj0Var2 = (sj0) h2.get(i3);
            if (i2 != sj0Var2.c) {
                if (arrayList.size() == 1) {
                    return (sj0) h2.get(0);
                }
            } else {
                arrayList.add(new Pair(sj0Var2.b, Integer.valueOf(sj0Var2.d)));
                i3++;
            }
        }
        sj0 sj0Var3 = (sj0) hashMap.get(arrayList);
        if (sj0Var3 == null) {
            List subList = h2.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((sj0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.e).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    sj0Var = (sj0) subList.get(i);
                    i6 += sj0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    sj0Var = (sj0) xef.c(subList);
                    break;
                }
            }
            hashMap.put(arrayList, sj0Var);
            return sj0Var;
        }
        return sj0Var3;
    }

    public final void c(ey4 ey4Var) {
        if (!((ArrayList) this.b).contains(ey4Var)) {
            synchronized (((ArrayList) this.b)) {
                ((ArrayList) this.b).add(ey4Var);
            }
            ey4Var.w = true;
            return;
        }
        jr4.g(ey4Var, "Fragment already added: ");
    }

    public final synchronized void c0(Exception exc) {
        CountDownLatch countDownLatch = (CountDownLatch) this.b;
        if (countDownLatch != null && ((ArrayList) this.c) != null) {
            if (((Exception) this.e) == null) {
                this.e = exc;
            }
            countDownLatch.countDown();
        } else {
            throw new IllegalStateException("Cannot set exception before awaiting!");
        }
    }

    public final qra d(int i) {
        if (((f38) this.c) == null) {
            return this;
        }
        qra qraVar = (qra) this.e;
        if (qraVar == null) {
            qraVar = new qra(j38.e(), (f38) this.c);
            this.e = qraVar;
        }
        qraVar.b(i);
        return this;
    }

    public final Bundle d0(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    @Override
    public final void e() {
        cn.h3(new xs9((e) this.b, (Context) this.c, (h8c) this.d, (hw9) this.e, (byte) 2), 200L);
    }

    public final synchronized void e0(j7b j7bVar, Socket socket) {
        ArrayList arrayList;
        if (((CountDownLatch) this.b) != null && (arrayList = (ArrayList) this.c) != null) {
            if (((Socket) this.d) == null) {
                this.d = socket;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    j7b j7bVar2 = (j7b) obj;
                    if (j7bVar2 != j7bVar) {
                        j7bVar2.a(new InterruptedException());
                        j7bVar2.interrupt();
                    }
                }
            } else {
                try {
                    socket.close();
                } catch (IOException unused) {
                }
            }
            ((CountDownLatch) this.b).countDown();
        } else {
            throw new IllegalStateException("Cannot set socket before awaiting!");
        }
    }

    @Override
    public final void f() {
        cn.h3(new bh9((e) this.b, (hw9) this.e, (byte) 20), 200L);
    }

    @Override
    public final Object mo24get() {
        return new omd((Executor) ((me9) this.b).mo24get(), (daa) ((me9) this.c).mo24get(), (b73) ((xh8) this.d).mo24get(), (daa) ((me9) this.e).mo24get(), (byte) 20);
    }

    public final ArrayList h(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        Z(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        Z(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            sj0 sj0Var = (sj0) list.get(i);
            if (!hashMap.containsKey(sj0Var.b) && !hashMap2.containsKey(Integer.valueOf(sj0Var.c))) {
                arrayList.add(sj0Var);
            }
        }
        return arrayList;
    }

    public final l60 i() {
        fd7 fd7Var;
        boolean z;
        if (!((wcc) this.d).p() && (fd7Var = (fd7) this.e) != null) {
            if (((wcc) this.d).b(fd7Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            alf.f(z);
        }
        return new l60(this);
    }

    @Override
    public final pyb j(int i, int i2, byte[] bArr) {
        return xyb.d(this, bArr, i2);
    }

    public final void k(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            K(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    @Override
    public final void l() {
        e eVar = (e) this.b;
        eVar.showDialog(new z19(eVar, 3, true));
    }

    public final boolean m() {
        ChatActivityEnterView chatActivityEnterView = ((ebd) this.e).b.a;
        if (!chatActivityEnterView.S && !km3.B(chatActivityEnterView.I3)) {
            return true;
        }
        return false;
    }

    public final io0 n(vad vadVar) {
        io0 io0Var;
        ao0 ao0Var;
        ChatActivityEnterView chatActivityEnterView = ((ebd) this.e).b.a;
        float f2 = ChatActivityEnterView.s9;
        ee2 I0 = chatActivityEnterView.I0();
        ko0 ko0Var = chatActivityEnterView.N1;
        if (ko0Var != null && I0 != null && (io0Var = I0.r) != null && (ao0Var = io0Var.w) != null) {
            return ko0Var.c(vadVar, ao0Var, false);
        }
        return null;
    }

    public final java.lang.Object o(defpackage.y13 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qra.o(y13):java.lang.Object");
    }

    public final void p(long j, long[] jArr) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.c).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((vf) this.d).b;
                TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-j3));
                if (N0 != null && !N0.min) {
                    j2 = N0.access_hash;
                } else {
                    j2 = 0;
                }
                xi4 xi4Var = new xi4(j3, j2, i, "list_view", null, "chat_list", null, ui4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                xi4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = ui4.i(i2);
                if (i3 != null) {
                    ui4.e.postRunnable(new oi4(i3, xi4Var, (byte) 0));
                }
            }
        }
    }

    public final String q(String str) {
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
                k(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            tk4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final ey4 r(String str) {
        uz4 uz4Var = (uz4) ((HashMap) this.c).get(str);
        if (uz4Var != null) {
            return uz4Var.c;
        }
        return null;
    }

    @Override
    public final void s(byte[] bArr, int i, int i2, zyb zybVar, ny2 ny2Var) {
        o93 o93Var;
        int i3;
        int i4;
        int i5;
        int A;
        int i6;
        int i7;
        int D;
        zn8 zn8Var = (zn8) this.d;
        int[] iArr = zn8Var.b;
        ye8 ye8Var = zn8Var.a;
        ye8 ye8Var2 = (ye8) this.c;
        ye8 ye8Var3 = (ye8) this.b;
        ye8Var3.L(i + i2, bArr);
        ye8Var3.N(i);
        Inflater inflater = (Inflater) this.e;
        if (inflater == null) {
            inflater = new Inflater();
            this.e = inflater;
        }
        if (ayc.V(ye8Var3, ye8Var2, inflater)) {
            ye8Var3.L(ye8Var2.c, ye8Var2.a);
        }
        int i8 = 0;
        zn8Var.d = 0;
        zn8Var.e = 0;
        zn8Var.f = 0;
        zn8Var.g = 0;
        zn8Var.h = 0;
        zn8Var.i = 0;
        ye8Var.K(0);
        zn8Var.c = false;
        ArrayList arrayList = new ArrayList();
        while (ye8Var3.a() >= 3) {
            int i9 = ye8Var3.c;
            int A2 = ye8Var3.A();
            int H = ye8Var3.H();
            int i10 = ye8Var3.b + H;
            if (i10 > i9) {
                ye8Var3.N(i9);
                i3 = i8;
                o93Var = null;
            } else {
                char c = 128;
                if (A2 != 128) {
                    switch (A2) {
                        case 20:
                            if (H % 5 == 2) {
                                ye8Var3.O(2);
                                Arrays.fill(iArr, i8);
                                int i11 = H / 5;
                                int i12 = i8;
                                while (i12 < i11) {
                                    int A3 = ye8Var3.A();
                                    char c2 = c;
                                    double A4 = ye8Var3.A();
                                    double A5 = ye8Var3.A() - 128;
                                    double A6 = ye8Var3.A() - 128;
                                    iArr[A3] = (ye8Var3.A() << 24) | (ayc.j((int) ((1.402d * A5) + A4), 0, 255) << 16) | (ayc.j((int) ((A4 - (0.34414d * A6)) - (A5 * 0.71414d)), 0, 255) << 8) | ayc.j((int) ((A6 * 1.772d) + A4), 0, 255);
                                    i12++;
                                    c = c2;
                                    zn8Var = zn8Var;
                                }
                                zn8Var.c = true;
                                break;
                            }
                            break;
                        case 21:
                            if (H >= 4) {
                                ye8Var3.O(3);
                                if ((ye8Var3.A() & 128) != 0) {
                                    i7 = 1;
                                } else {
                                    i7 = i8;
                                }
                                int i13 = H - 4;
                                if (i7 != 0) {
                                    if (i13 >= 7 && (D = ye8Var3.D()) >= 4) {
                                        zn8Var.h = ye8Var3.H();
                                        zn8Var.i = ye8Var3.H();
                                        ye8Var.K(D - 4);
                                        i13 = H - 11;
                                    }
                                }
                                int i14 = ye8Var.b;
                                int i15 = ye8Var.c;
                                if (i14 < i15 && i13 > 0) {
                                    int min = Math.min(i13, i15 - i14);
                                    ye8Var3.k(i14, min, ye8Var.a);
                                    ye8Var.N(i14 + min);
                                    break;
                                }
                            }
                            break;
                        case 22:
                            if (H >= 19) {
                                zn8Var.d = ye8Var3.H();
                                zn8Var.e = ye8Var3.H();
                                ye8Var3.O(11);
                                zn8Var.f = ye8Var3.H();
                                zn8Var.g = ye8Var3.H();
                                break;
                            }
                            break;
                    }
                    o93Var = null;
                    i3 = 0;
                } else {
                    if (zn8Var.d != 0 && zn8Var.e != 0 && zn8Var.h != 0 && zn8Var.i != 0 && (i4 = ye8Var.c) != 0 && ye8Var.b == i4 && zn8Var.c) {
                        ye8Var.N(0);
                        int i16 = zn8Var.h * zn8Var.i;
                        int[] iArr2 = new int[i16];
                        int i17 = 0;
                        while (i17 < i16) {
                            int A7 = ye8Var.A();
                            if (A7 != 0) {
                                i5 = i17 + 1;
                                iArr2[i17] = iArr[A7];
                            } else {
                                int A8 = ye8Var.A();
                                if (A8 != 0) {
                                    if ((A8 & 64) == 0) {
                                        A = A8 & 63;
                                    } else {
                                        A = ((A8 & 63) << 8) | ye8Var.A();
                                    }
                                    if ((A8 & 128) == 0) {
                                        i6 = iArr[0];
                                    } else {
                                        i6 = iArr[ye8Var.A()];
                                    }
                                    i5 = A + i17;
                                    Arrays.fill(iArr2, i17, i5, i6);
                                }
                            }
                            i17 = i5;
                        }
                        Bitmap createBitmap = Bitmap.createBitmap(iArr2, zn8Var.h, zn8Var.i, Bitmap.Config.ARGB_8888);
                        float f2 = zn8Var.d;
                        float f3 = zn8Var.e;
                        o93Var = new o93(null, null, null, createBitmap, zn8Var.g / f3, 0, 0, zn8Var.f / f2, 0, Integer.MIN_VALUE, -3.4028235E38f, zn8Var.h / f2, zn8Var.i / f3, false, -16777216, Integer.MIN_VALUE, 0.0f, 0);
                    } else {
                        o93Var = null;
                    }
                    i3 = 0;
                    zn8Var.d = 0;
                    zn8Var.e = 0;
                    zn8Var.f = 0;
                    zn8Var.g = 0;
                    zn8Var.h = 0;
                    zn8Var.i = 0;
                    ye8Var.K(0);
                    zn8Var.c = false;
                }
                ye8Var3.N(i10);
            }
            if (o93Var != null) {
                arrayList.add(o93Var);
            }
            i8 = i3;
        }
        ny2Var.accept(new r93(-9223372036854775807L, -9223372036854775807L, arrayList));
    }

    @Override
    public final int t() {
        return 2;
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return ((up4) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final ey4 u(String str) {
        for (uz4 uz4Var : ((HashMap) this.c).values()) {
            if (uz4Var != null) {
                ey4 ey4Var = uz4Var.c;
                if (!str.equals(ey4Var.e)) {
                    ey4Var = ey4Var.P.c.u(str);
                }
                if (ey4Var != null) {
                    return ey4Var;
                }
            }
        }
        return null;
    }

    public final yzb v(i9 i9Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            yzb yzbVar = (yzb) arrayList.get(i);
            if (yzbVar != null && yzbVar.b == i9Var) {
                return yzbVar;
            }
        }
        yzb yzbVar2 = new yzb((Context) this.c, i9Var);
        arrayList.add(yzbVar2);
        return yzbVar2;
    }

    public final ArrayList w() {
        ArrayList arrayList = new ArrayList();
        for (uz4 uz4Var : ((HashMap) this.c).values()) {
            if (uz4Var != null) {
                arrayList.add(uz4Var);
            }
        }
        return arrayList;
    }

    public final ArrayList x() {
        ArrayList arrayList = new ArrayList();
        for (uz4 uz4Var : ((HashMap) this.c).values()) {
            if (uz4Var != null) {
                arrayList.add(uz4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final float y() {
        n7 n7Var = ((ebd) this.e).e0;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final boolean z(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        ebd ebdVar = (ebd) this.e;
        if (ebdVar.R != null) {
            ChatActivityEnterView chatActivityEnterView = ebdVar.b.a;
            i6b i6bVar = chatActivityEnterView.e2;
            RectF rectF2 = chatActivityEnterView.J4;
            if (i6bVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                i6bVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > cn.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - cn.M(64.0f);
                    if (chatActivityEnterView.G2 != null && !rectF2.isEmpty() && chatActivityEnterView.G2.getVisibility() == 0) {
                        chatActivityEnterView.G2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - cn.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= cn.M(80.0f)) {
                        return false;
                    }
                }
                ebdVar.R.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void reset() {
    }

    public qra(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public qra(byte b, boolean z) {
        this.a = b;
    }

    public qra(rq2 rq2Var) {
        this.a = (byte) 12;
        LinkedHashSet linkedHashSet = iw3.p;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll((ArrayList) rq2Var.d);
        for (Class cls : (LinkedHashSet) rq2Var.e) {
            arrayList.add(iw3.q.get(cls));
        }
        this.b = arrayList;
        i26 i26Var = (ct4) rq2Var.f;
        i26Var = i26Var == null ? new o7g((byte) 23) : i26Var;
        this.d = i26Var;
        this.e = (ArrayList) rq2Var.c;
        ArrayList arrayList2 = (ArrayList) rq2Var.b;
        this.c = arrayList2;
        i26Var.d(new aj4(arrayList2, Collections.EMPTY_MAP, (byte) 8));
    }

    public qra(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public qra(Typeface typeface, ut7 ut7Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = (byte) 10;
        this.e = typeface;
        this.b = ut7Var;
        this.d = new wt7(1024);
        int a = ut7Var.a(6);
        if (a != 0) {
            int i5 = a + ut7Var.a;
            i = ut7Var.b.getInt(ut7Var.b.getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i << 1];
        int a2 = ut7Var.a(6);
        if (a2 != 0) {
            int i6 = a2 + ut7Var.a;
            i2 = ut7Var.b.getInt(ut7Var.b.getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            t44 t44Var = new t44(this, i7);
            tt7 b = t44Var.b();
            int a3 = b.a(4);
            Character.toChars(a3 != 0 ? b.b.getInt(a3 + b.a) : 0, (char[]) this.c, i7 << 1);
            tt7 b2 = t44Var.b();
            int a4 = b2.a(16);
            if (a4 != 0) {
                int i8 = a4 + b2.a;
                i3 = b2.b.getInt(b2.b.getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                wt7 wt7Var = (wt7) this.d;
                tt7 b3 = t44Var.b();
                int a5 = b3.a(16);
                if (a5 != 0) {
                    int i9 = a5 + b3.a;
                    i4 = b3.b.getInt(b3.b.getInt(i9) + i9);
                } else {
                    i4 = 0;
                }
                wt7Var.a(t44Var, 0, i4 - 1);
            } else {
                wo6.j("invalid metadata codepoint length");
                throw null;
            }
        }
    }

    public qra(up4 up4Var, Object obj, Object obj2, Object[] objArr) {
        this.a = (byte) 7;
        this.e = up4Var;
        this.b = obj;
        this.c = obj2;
        this.d = objArr;
    }

    public qra(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                Random random = new Random();
                this.d = new HashMap();
                this.e = random;
                this.b = new HashMap();
                this.c = new HashMap();
                return;
            case 6:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                return;
            case 9:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 13:
                this.b = new ye8();
                this.c = new ye8();
                this.d = new zn8();
                return;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                return;
        }
    }

    public qra(Context context, ActionMode.Callback callback) {
        this.a = (byte) 17;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new f5b(0);
    }

    public qra(String str) {
        this.a = (byte) 20;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public qra(ix4 ix4Var) {
        this.a = (byte) 2;
        this.b = ix4Var;
        this.c = null;
        this.d = wcc.a;
        this.e = null;
    }

    public qra(hv3 hv3Var, HashSet hashSet, vf vfVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = hv3Var;
        this.c = hashSet;
        this.d = vfVar;
    }

    public qra(td3 td3Var, List list) {
        this.a = (byte) 4;
        this.e = td3Var;
        this.b = new wx7();
        this.c = q1f.a();
        this.d = jq2.k(list);
    }

    public qra(ebd ebdVar, ViewGroup viewGroup) {
        this.a = (byte) 19;
        this.e = ebdVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    public qra(j38 j38Var, f38 f38Var) {
        this.a = (byte) 11;
        ?? obj = new Object();
        obj.a = new int[16];
        this.d = obj;
        this.b = j38Var;
        this.c = f38Var;
    }

    public qra(dw2 dw2Var) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        for (int i = 0; i < dw2Var.b.size(); i++) {
            ((ArrayList) this.b).add(new znc());
        }
        this.c = new SparseArray();
        this.d = new SparseBooleanArray();
        this.e = new SparseIntArray();
    }

    public qra(smc smcVar, boolean[] zArr) {
        this.a = (byte) 14;
        this.b = smcVar;
        this.c = zArr;
        int i = smcVar.a;
        this.d = new boolean[i];
        this.e = new boolean[i];
    }
}
