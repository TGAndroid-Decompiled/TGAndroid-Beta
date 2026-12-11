package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class mga implements dc9, fj9, u49 {
    public static mga f;
    public static final String[] h = {"Connection", "Upgrade"};
    public static final String[] n = {"Upgrade", "websocket"};
    public static final String[] r = {"Sec-WebSocket-Version", "13"};
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public mga(File file) {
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
        ko6 ko6Var = (ko6) hashMap.get("content-type");
        if (ko6Var == null) {
            str = null;
        } else {
            str = (String) ko6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            jo6 jo6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (jo6Var != null) {
                        jo6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(jo6Var);
                        ko6 ko6Var2 = (ko6) jo6Var.a.get("content-location");
                        if (ko6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = ko6Var2.a;
                        }
                        hashMap2.put(str2, jo6Var);
                    }
                    jo6Var = new jo6();
                    jo6Var.b = (File) this.b;
                    jo6Var.a.putAll(X(bufferedReader));
                    jo6Var.c = jArr[0];
                }
            }
            if (jo6Var != null && jo6Var.c != 0 && jo6Var.d != 0) {
                arrayList.add(jo6Var);
                ko6 ko6Var3 = (ko6) jo6Var.a.get("content-location");
                hashMap2.put(ko6Var3 != null ? ko6Var3.a : null, jo6Var);
            }
        }
        bufferedReader.close();
    }

    public static synchronized mga E() {
        mga mgaVar;
        synchronized (mga.class) {
            mgaVar = f;
            if (mgaVar == null) {
                mgaVar = new mga((byte) 0);
                f = mgaVar;
            }
        }
        return mgaVar;
    }

    public static void Y(long j, HashMap hashMap) {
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

    public static void c(String str, String str2, HashMap hashMap) {
        ko6 ko6Var = new ko6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = ku2.m(1, 1, trim3);
                    }
                    ko6Var.b.put(trim2, trim3);
                } else {
                    ko6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), ko6Var);
    }

    public final float A() {
        n7 n7Var = ((dwc) this.e).Y;
        if (n7Var == null) {
            return -1.0f;
        }
        if (n7Var.getLayout() != null) {
            return n7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final wx3 B() {
        ChatActivityEnterView chatActivityEnterView = ((dwc) this.e).b.a;
        long j = chatActivityEnterView.n7;
        wx3 wx3Var = null;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.P6 != j) {
            chatActivityEnterView.P6 = j;
            TLRPC.TL_availableEffect Z0 = li7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.n7);
            if (Z0 != null) {
                wx3Var = ay3.g(Z0.emoticon);
            }
            chatActivityEnterView.Q6 = wx3Var;
        }
        return chatActivityEnterView.Q6;
    }

    public final boolean C(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        dwc dwcVar = (dwc) this.e;
        if (dwcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = dwcVar.b.a;
            bva bvaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (bvaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                bvaVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > am.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - am.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - am.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= am.M(80.0f)) {
                        return false;
                    }
                }
                dwcVar.L.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    public final List D() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    public final float F() {
        float f2;
        hw1 hw1Var = ((dwc) this.e).b.a.E3;
        if (hw1Var != null) {
            if (hw1Var.T8 != null) {
                return hw1Var.d9 * 0.2f;
            }
            float f3 = hw1Var.Z8;
            if (hw1Var.b9 != null) {
                f2 = hw1Var.c9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final float G() {
        az1 az1Var = ((dwc) this.e).b.a.F0;
        if (az1Var != null) {
            return az1Var.getTextSize();
        }
        return am.M(18.0f);
    }

    public final boolean H(Context context) {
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

    public final boolean I() {
        hw1 hw1Var = ((dwc) this.e).b.a.E3;
        if (hw1Var != null && hw1Var.z()) {
            return false;
        }
        return true;
    }

    public final boolean J() {
        if (DictationAsr.N() && DictationAsr.P().length > 0) {
            return true;
        }
        return false;
    }

    public final boolean K(Context context) {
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

    public final void L(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = g7d.A0.matcher(trim);
                int i2 = 0;
                while (true) {
                    if (!matcher.find()) {
                        break;
                    } else if (matcher.group(0).indexOf(48) == 40) {
                        i2++;
                    } else {
                        i2--;
                        if (i2 == 0) {
                            L(i, trim.substring(1, matcher.start()), hashMap);
                            trim = trim.substring(matcher.end()).trim();
                            if (TextUtils.isEmpty(trim)) {
                                return;
                            }
                        }
                    }
                }
                if (i2 != 0) {
                    throw new Exception(j10.i("Premature end of parens in ", trim));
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
                        L(i - 1, matcher2.group(3), hashMap);
                        String group = matcher2.group(2);
                        if (!TextUtils.isEmpty(group)) {
                            L(i, group, hashMap);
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
                                        L(i - 1, matcher3.group(2), hashMap);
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
                                                        L(i, str4, hashMap);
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
                                        L(i - 1, matcher7.group(2), hashMap);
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
                                                M(matcher8.group(1), hashMap, zArr, i5);
                                                if (!zArr[0]) {
                                                    M(matcher8.group(2), hashMap, zArr, i5);
                                                    if (zArr[0]) {
                                                        throw new Exception(ah4.q("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(ah4.q("Premature left-side return of ", str5, " in ", trim));
                                                }
                                            }
                                            i4++;
                                        } else {
                                            Locale locale5 = Locale.US;
                                            Matcher matcher9 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                            if (matcher9.find()) {
                                                u(matcher9.group(1));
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

    public final void M(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i >= 0) {
            zArr[0] = false;
            String trim = str.trim();
            Matcher matcher = g7d.y0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = g7d.z0.matcher(trim);
                if (matcher2.find()) {
                    trim = trim.substring(matcher2.group(0).length());
                    zArr[0] = true;
                }
            }
            L(i, trim, hashMap);
            return;
        }
        throw new Exception("recursion limit reached");
    }

    public final boolean N() {
        hw1 hw1Var = ((dwc) this.e).b.a.E3;
        if (hw1Var != null) {
            if (hw1Var.i9 == null) {
                Dialog visibleDialog = hw1Var.getVisibleDialog();
                if (visibleDialog != null && visibleDialog.isShowing()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void O(fu4 fu4Var) {
        os4 os4Var = fu4Var.c;
        String str = os4Var.e;
        HashMap hashMap = (HashMap) this.c;
        if (hashMap.get(str) != null) {
            return;
        }
        hashMap.put(os4Var.e, fu4Var);
        if (st4.K(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + os4Var);
        }
    }

    public final void P(fu4 fu4Var) {
        HashMap hashMap = (HashMap) this.c;
        os4 os4Var = fu4Var.c;
        if (os4Var.T) {
            ((vt4) this.e).f(os4Var);
        }
        if (hashMap.get(os4Var.e) == fu4Var && ((fu4) hashMap.put(os4Var.e, null)) != null && st4.K(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + os4Var);
        }
    }

    public final void Q() {
        long uptimeMillis = SystemClock.uptimeMillis();
        for (long[] jArr : ((LinkedHashMap) this.e).values()) {
            q(jArr, uptimeMillis);
        }
        this.e = new LinkedHashMap();
    }

    public final void T(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((dwc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.e6 - f2) >= 0.002f) {
            chatActivityEnterView.e6 = f2;
            if (chatActivityEnterView.D2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.D2.setAlpha(chatActivityEnterView.g6 * chatActivityEnterView.e6);
            }
        }
    }

    public final void U(float f2, float f3) {
        boolean z;
        uvc uvcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        dwc dwcVar = (dwc) this.e;
        c cVar = dwcVar.b;
        uvc uvcVar2 = dwcVar.L;
        if (uvcVar2 != null && !uvcVar2.R) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (uvcVar = dwcVar.L) != null && (dwcVar.c != 0 || z)) {
            uvcVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void V() {
        dwc dwcVar = (dwc) this.e;
        String trim = dwcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        lf4.b("VoiceLive: field: send " + trim.length() + " chars as text");
        dwcVar.i("field send", true);
        ChatActivityEnterView chatActivityEnterView = dwcVar.b.a;
        int i = ChatActivityEnterView.W7;
        chatActivityEnterView.L2(trim, new uw1(chatActivityEnterView, (byte) 21));
    }

    public final void W(float f2, float f3, float f4, float f5) {
        dwc dwcVar = (dwc) this.e;
        int[] iArr = dwcVar.f0;
        int[] iArr2 = dwcVar.e0;
        n7 n7Var = dwcVar.Y;
        if (n7Var != null && dwcVar.L != null) {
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
            dwcVar.L.getLocationInWindow(iArr2);
            n7Var.getLocationInWindow(iArr);
            float translationX = iArr[0] - n7Var.getTranslationX();
            float translationY = iArr[1] - n7Var.getTranslationY();
            n7Var.setTranslationX((iArr2[0] + f2) - translationX);
            n7Var.setTranslationY((iArr2[1] + f3) - translationY);
        }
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
                            sb = ah4.r(trim3);
                            str = trim2;
                        } else {
                            c(trim2, trim3, hashMap);
                        }
                    }
                }
            }
            c(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            c(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    public final java.lang.Object Z(defpackage.ez2 r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mga.Z(ez2):java.lang.Object");
    }

    public final void a(tu7 tu7Var) {
        ((ArrayList) this.c).add(tu7Var);
    }

    public final gi0 a0(List list) {
        gi0 gi0Var;
        HashMap hashMap = (HashMap) this.d;
        ArrayList e = e(list);
        if (e.size() < 2) {
            return (gi0) eze.a(e, null);
        }
        Collections.sort(e, new va((byte) 8));
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = ((gi0) e.get(0)).c;
        int i3 = 0;
        while (true) {
            if (i3 >= e.size()) {
                break;
            }
            gi0 gi0Var2 = (gi0) e.get(i3);
            if (i2 != gi0Var2.c) {
                if (arrayList.size() == 1) {
                    return (gi0) e.get(0);
                }
            } else {
                arrayList.add(new Pair(gi0Var2.b, Integer.valueOf(gi0Var2.d)));
                i3++;
            }
        }
        gi0 gi0Var3 = (gi0) hashMap.get(arrayList);
        if (gi0Var3 == null) {
            List subList = e.subList(0, arrayList.size());
            int i4 = 0;
            for (int i5 = 0; i5 < subList.size(); i5++) {
                i4 += ((gi0) subList.get(i5)).d;
            }
            int nextInt = ((Random) this.e).nextInt(i4);
            int i6 = 0;
            while (true) {
                if (i < subList.size()) {
                    gi0Var = (gi0) subList.get(i);
                    i6 += gi0Var.d;
                    if (nextInt < i6) {
                        break;
                    }
                    i++;
                } else {
                    gi0Var = (gi0) eze.b(subList);
                    break;
                }
            }
            hashMap.put(arrayList, gi0Var);
            return gi0Var;
        }
        return gi0Var3;
    }

    public final void b(os4 os4Var) {
        if (!((ArrayList) this.b).contains(os4Var)) {
            synchronized (((ArrayList) this.b)) {
                ((ArrayList) this.b).add(os4Var);
            }
            os4Var.w = true;
            return;
        }
        ul4.h(os4Var, "Fragment already added: ");
    }

    public final Bundle b0(String str, Bundle bundle) {
        HashMap hashMap = (HashMap) this.d;
        if (bundle != null) {
            return (Bundle) hashMap.put(str, bundle);
        }
        return (Bundle) hashMap.remove(str);
    }

    public final Object clone() {
        switch (this.a) {
            case 11:
                mga mgaVar = new mga((byte) 11);
                mgaVar.c = new ArrayList((ArrayList) this.c);
                mgaVar.d = new ArrayList((ArrayList) this.d);
                mgaVar.b = (String) this.b;
                mgaVar.e = (String) this.e;
                return mgaVar;
            default:
                return super.clone();
        }
    }

    @Override
    public final void d() {
        am.g3(new zi9((hw1) this.b, (Activity) this.c, (ewb) this.d, (ca7) this.e, (byte) 2), 200L);
    }

    public final ArrayList e(List list) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        HashMap hashMap = (HashMap) this.b;
        Y(elapsedRealtime, hashMap);
        HashMap hashMap2 = (HashMap) this.c;
        Y(elapsedRealtime, hashMap2);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            gi0 gi0Var = (gi0) list.get(i);
            if (!hashMap.containsKey(gi0Var.b) && !hashMap2.containsKey(Integer.valueOf(gi0Var.c))) {
                arrayList.add(gi0Var);
            }
        }
        return arrayList;
    }

    @Override
    public final void f() {
        am.g3(new on1((hw1) this.b, (ca7) this.e, (byte) 8), 200L);
    }

    public final z40 g() {
        b57 b57Var;
        boolean z;
        if (!((j0c) this.d).p() && (b57Var = (b57) this.e) != null) {
            if (((j0c) this.d).b(b57Var.a) != -1) {
                z = true;
            } else {
                z = false;
            }
            g5f.f(z);
        }
        return new z40(this);
    }

    @Override
    public final Object mo8get() {
        return new k7d((Executor) ((u49) this.b).mo8get(), (rz9) ((u49) this.c).mo8get(), (wo3) ((op9) this.d).mo8get(), (rz9) ((u49) this.e).mo8get());
    }

    public final void h(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            M(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    public final rm0 i(uvc uvcVar) {
        rm0 rm0Var;
        jm0 jm0Var;
        ChatActivityEnterView chatActivityEnterView = ((dwc) this.e).b.a;
        int i = ChatActivityEnterView.W7;
        wb2 F0 = chatActivityEnterView.F0();
        tm0 tm0Var = chatActivityEnterView.K1;
        if (tm0Var != null && F0 != null && (rm0Var = F0.r) != null && (jm0Var = rm0Var.w) != null) {
            return tm0Var.c(uvcVar, jm0Var, false);
        }
        return null;
    }

    @Override
    public final void j() {
        hw1 hw1Var = (hw1) this.b;
        hw1Var.showDialog(new os8((e) hw1Var, 3, true));
    }

    public final java.lang.Object k(defpackage.ez2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mga.k(ez2):java.lang.Object");
    }

    @Override
    public final void l(android.view.View r14, defpackage.sc9 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mga.l(android.view.View, sc9, boolean, boolean):void");
    }

    @Override
    public final boolean n() {
        byte b = this.a;
        return true;
    }

    @Override
    public final boolean o() {
        byte b = this.a;
        return false;
    }

    public final void q(long[] jArr, long j) {
        long j2;
        if (j - jArr[3] >= 2000) {
            if (((HashSet) this.c).add(jArr[0] + ":" + jArr[1])) {
                long j3 = jArr[0];
                int i = (int) jArr[1];
                long j4 = jArr[3];
                int i2 = ((se) this.d).b;
                TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-j3));
                if (M0 != null && !M0.min) {
                    j2 = M0.access_hash;
                } else {
                    j2 = 0;
                }
                qd4 qd4Var = new qd4(j3, j2, i, "list_view", null, "chat_list", null, nd4.g(i2) - ((int) ((SystemClock.uptimeMillis() - j4) / 1000)), Utilities.b.nextLong());
                qd4Var.i = Integer.valueOf((int) (j - j4));
                String i3 = nd4.i(i2);
                if (i3 != null) {
                    nd4.e.postRunnable(new gd4(i3, qd4Var, (byte) 0));
                }
            }
        }
    }

    @Override
    public final void r(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final void s(ev7 ev7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.c).size());
            ArrayList arrayList2 = (ArrayList) this.c;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                tu7 tu7Var = (tu7) obj;
                IconCompat a = tu7Var.a();
                boolean z = tu7Var.d;
                Bundle bundle2 = tu7Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = pye.a(a, null);
                }
                Notification.Action.Builder a2 = pv7.a(icon, tu7Var.h, tu7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    qv7.a(a2, z);
                }
                if (i2 >= 31) {
                    rv7.a(a2, false);
                }
                ov7.a(a2, bundle3);
                nh9[] nh9VarArr = tu7Var.c;
                if (nh9VarArr != null) {
                    for (RemoteInput remoteInput : nh9.a(nh9VarArr)) {
                        ov7.b(a2, remoteInput);
                    }
                }
                arrayList.add(ov7.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.d).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.d;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.b;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = ev7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            ev7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    @Override
    public final void t() {
        byte b = this.a;
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return ((fj4) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final String u(String str) {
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
            lf4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final os4 v(String str) {
        fu4 fu4Var = (fu4) ((HashMap) this.c).get(str);
        if (fu4Var != null) {
            return fu4Var.c;
        }
        return null;
    }

    public final os4 w(String str) {
        for (fu4 fu4Var : ((HashMap) this.c).values()) {
            if (fu4Var != null) {
                os4 os4Var = fu4Var.c;
                if (!str.equals(os4Var.e)) {
                    os4Var = os4Var.M.c.w(str);
                }
                if (os4Var != null) {
                    return os4Var;
                }
            }
        }
        return null;
    }

    public final ArrayList x() {
        ArrayList arrayList = new ArrayList();
        for (fu4 fu4Var : ((HashMap) this.c).values()) {
            if (fu4Var != null) {
                arrayList.add(fu4Var);
            }
        }
        return arrayList;
    }

    @Override
    public final boolean y() {
        byte b = this.a;
        return false;
    }

    public final ArrayList z() {
        ArrayList arrayList = new ArrayList();
        for (fu4 fu4Var : ((HashMap) this.c).values()) {
            if (fu4Var != null) {
                arrayList.add(fu4Var.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    private final void R() {
    }

    private final void S() {
    }

    public mga(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public mga(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public mga(yz2 yz2Var, sa3 sa3Var, rj1 rj1Var) {
        this.a = (byte) 15;
        this.b = yz2Var;
        this.c = rj1Var;
        this.d = t4e.a(Integer.MAX_VALUE, null, 6);
        this.e = new xhd((byte) 7);
        t06 t06Var = (t06) yz2Var.c().get(cl5.c);
        if (t06Var != null) {
            t06Var.invokeOnCompletion(new po7(sa3Var, this, (byte) 1));
        }
    }

    public mga(byte b, boolean z) {
        this.a = b;
    }

    public mga(String str, String str2, String str3, boolean z) {
        this.a = (byte) 1;
        this.b = str;
        this.c = str2;
        this.d = str3;
        URI.create((z ? "wss" : "ws") + "://" + str2 + str3);
    }

    public mga(o93 o93Var, u93 u93Var, s58 s58Var) {
        this.a = (byte) 12;
        this.c = o93Var;
        this.d = u93Var;
        this.e = s58Var;
    }

    public mga(byte b) {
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
            case 11:
                this.c = new ArrayList();
                this.d = new ArrayList();
                return;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                return;
        }
    }

    public mga(String str) {
        this.a = (byte) 19;
        this.c = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.b = str;
    }

    public mga(sr4 sr4Var) {
        this.a = (byte) 2;
        this.b = sr4Var;
        this.c = null;
        this.d = j0c.a;
        this.e = null;
    }

    public mga(dh9 dh9Var, op7 op7Var, it4 it4Var, op7 op7Var2) {
        Object obj;
        this.a = (byte) 10;
        if (dh9Var != null) {
            obj = bu5.q(dh9Var);
        } else {
            zt5 zt5Var = bu5.b;
            obj = dh9.e;
        }
        this.b = obj;
        this.c = op7Var;
        this.d = it4Var;
        this.e = op7Var2;
    }

    public mga(fu3 fu3Var, HashSet hashSet, se seVar) {
        this.a = (byte) 5;
        this.e = new LinkedHashMap();
        this.b = fu3Var;
        this.c = hashSet;
        this.d = seVar;
    }

    public mga(va3 va3Var, List list) {
        this.a = (byte) 4;
        this.e = va3Var;
        this.b = new kp7();
        this.c = m7e.a();
        this.d = sn2.k(list);
    }

    public mga(dwc dwcVar, ViewGroup viewGroup) {
        this.a = (byte) 18;
        this.e = dwcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void m(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
