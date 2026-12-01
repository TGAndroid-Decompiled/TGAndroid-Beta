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
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import androidx.core.graphics.drawable.IconCompat;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class e4d implements m19, z89, eg9, n19 {
    public static volatile e4d f;
    public static final c28 h = new Object();
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public e4d(File file) {
        String str;
        String str2;
        this.a = (byte) 7;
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
        ul6 ul6Var = (ul6) hashMap.get("content-type");
        if (ul6Var == null) {
            str = null;
        } else {
            str = (String) ul6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            tl6 tl6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (tl6Var != null) {
                        tl6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(tl6Var);
                        ul6 ul6Var2 = (ul6) tl6Var.a.get("content-location");
                        if (ul6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = ul6Var2.a;
                        }
                        hashMap2.put(str2, tl6Var);
                    }
                    tl6Var = new tl6();
                    tl6Var.b = (File) this.b;
                    tl6Var.a.putAll(K(bufferedReader));
                    tl6Var.c = jArr[0];
                }
            }
            if (tl6Var != null && tl6Var.c != 0 && tl6Var.d != 0) {
                arrayList.add(tl6Var);
                ul6 ul6Var3 = (ul6) tl6Var.a.get("content-location");
                hashMap2.put(ul6Var3 != null ? ul6Var3.a : null, tl6Var);
            }
        }
        bufferedReader.close();
    }

    public static void b(String str, String str2, HashMap hashMap) {
        ul6 ul6Var = new ul6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = et2.m(1, 1, trim3);
                    }
                    ul6Var.b.put(trim2, trim3);
                } else {
                    ul6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), ul6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = a4d.A0.matcher(trim);
                int i2 = 0;
                while (true) {
                    if (!matcher.find()) {
                        break;
                    } else if (matcher.group(0).indexOf(48) == 40) {
                        i2++;
                    } else {
                        i2--;
                        if (i2 == 0) {
                            A(i, trim.substring(1, matcher.start()), hashMap);
                            trim = trim.substring(matcher.end()).trim();
                            if (TextUtils.isEmpty(trim)) {
                                return;
                            }
                        }
                    }
                }
                if (i2 != 0) {
                    throw new Exception(m00.i("Premature end of parens in ", trim));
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
                        A(i - 1, matcher2.group(3), hashMap);
                        String group = matcher2.group(2);
                        if (!TextUtils.isEmpty(group)) {
                            A(i, group, hashMap);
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
                                        A(i - 1, matcher3.group(2), hashMap);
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
                                            ArrayList arrayList = (ArrayList) this.b;
                                            Matcher matcher5 = Pattern.compile("(?:var\\s+)?" + Pattern.quote(group2) + "\\s*=\\s*\\{\\s*(((?:[a-zA-Z$0-9]+|\"[a-zA-Z$0-9]+\"|'[a-zA-Z$0-9]+')\\s*:\\s*function\\(.*?\\)\\s*\\{.*?\\}(?:,\\s*)?)*)\\}\\s*;").matcher((String) this.c);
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
                                                c(matcher6.group(3), matcher6.group(2).split(","));
                                            }
                                        }
                                        if (group5 != null) {
                                            if (trim.charAt(trim.length() - 1) == ')') {
                                                if (group5.length() != 0) {
                                                    for (String str4 : group5.split(",")) {
                                                        A(i, str4, hashMap);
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
                                        A(i - 1, matcher7.group(2), hashMap);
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
                                                B(matcher8.group(1), hashMap, zArr, i5);
                                                if (!zArr[0]) {
                                                    B(matcher8.group(2), hashMap, zArr, i5);
                                                    if (zArr[0]) {
                                                        throw new Exception(nf4.r("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(nf4.r("Premature left-side return of ", str5, " in ", trim));
                                                }
                                            }
                                            i4++;
                                        } else {
                                            Locale locale5 = Locale.US;
                                            Matcher matcher9 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                            if (matcher9.find()) {
                                                o(matcher9.group(1));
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

    public final void B(String str, HashMap hashMap, boolean[] zArr, int i) {
        if (i >= 0) {
            zArr[0] = false;
            String trim = str.trim();
            Matcher matcher = a4d.y0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = a4d.z0.matcher(trim);
                if (matcher2.find()) {
                    trim = trim.substring(matcher2.group(0).length());
                    zArr[0] = true;
                }
            }
            A(i, trim, hashMap);
            return;
        }
        throw new Exception("recursion limit reached");
    }

    public final boolean C() {
        ov1 ov1Var = ((btc) this.e).b.a.E3;
        if (ov1Var != null) {
            if (ov1Var.i9 == null) {
                Dialog visibleDialog = ov1Var.getVisibleDialog();
                if (visibleDialog != null && visibleDialog.isShowing()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final boolean D() {
        return ((ArrayList) this.d).isEmpty();
    }

    public final void G(float f2) {
        ChatActivityEnterView chatActivityEnterView = ((btc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.d6 - f2) >= 0.002f) {
            chatActivityEnterView.d6 = f2;
            if (chatActivityEnterView.D2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.D2.setAlpha(chatActivityEnterView.f6 * chatActivityEnterView.d6);
            }
        }
    }

    public final void H(float f2, float f3) {
        boolean z;
        tsc tscVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        btc btcVar = (btc) this.e;
        c cVar = btcVar.b;
        tsc tscVar2 = btcVar.L;
        if (tscVar2 != null && !tscVar2.R) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (tscVar = btcVar.L) != null && (btcVar.c != 0 || z)) {
            tscVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void I() {
        btc btcVar = (btc) this.e;
        String trim = btcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        Log.d("VoiceLive", "field: send " + trim.length() + " chars as text");
        btcVar.n("field send");
        ChatActivityEnterView chatActivityEnterView = btcVar.b.a;
        int i = ChatActivityEnterView.X7;
        chatActivityEnterView.N2(trim, new bw1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        btc btcVar = (btc) this.e;
        int[] iArr = btcVar.f0;
        int[] iArr2 = btcVar.e0;
        l7 l7Var = btcVar.Y;
        if (l7Var != null && btcVar.L != null) {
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
            btcVar.L.getLocationInWindow(iArr2);
            l7Var.getLocationInWindow(iArr);
            float translationX = iArr[0] - l7Var.getTranslationX();
            float translationY = iArr[1] - l7Var.getTranslationY();
            l7Var.setTranslationX((iArr2[0] + f2) - translationX);
            l7Var.setTranslationY((iArr2[1] + f3) - translationY);
        }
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
                            sb = nf4.s(trim3);
                            str = trim2;
                        } else {
                            b(trim2, trim3, hashMap);
                        }
                    }
                }
            }
            b(str, sb.toString(), hashMap);
        }
        if (str != null && sb != null) {
            b(str, sb.toString(), hashMap);
        }
        return hashMap;
    }

    public final void L() {
        boolean z;
        if (((d4d) this.c) == null) {
            d4d d4dVar = (d4d) ((ArrayDeque) this.b).pollFirst();
            this.c = d4dVar;
            if (d4dVar != null) {
                int i = 0;
                b4d b4dVar = new b4d(this, d4dVar, (byte) 0);
                this.d = b4dVar;
                gl.e3(b4dVar, 10000L);
                c29 c29Var = d4dVar.b;
                String str = c29Var.b;
                String str2 = c29Var.f;
                c4d c4dVar = new c4d(this, d4dVar);
                is9 k = j4d.k(str);
                byte[] f2 = j4d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = v4d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        zd4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (j4d.y) {
                            j4d j4dVar = j4d.A;
                            if (j4dVar != null) {
                                j4dVar.q();
                                j4d.A = null;
                            }
                            try {
                                j4d j4dVar2 = new j4d(k, str2, f2);
                                j4d.A = j4dVar2;
                                j4dVar2.x = c4dVar;
                                tr trVar = tr.f;
                                if (trVar != null) {
                                    trVar.d.add(j4dVar2);
                                }
                                j4dVar2.j.execute(new f4d(j4dVar2, (byte) 1));
                                gl.d3(new f4d(j4dVar2, (byte) 2));
                                i = j4d.A.i.getLocalPort();
                            } catch (Exception e) {
                                zd4.g(e, true);
                                j4d j4dVar3 = j4d.A;
                                if (j4dVar3 != null) {
                                    j4dVar3.q();
                                    j4d.A = null;
                                }
                            }
                        }
                    }
                }
                d4dVar.d = i;
                if (i == 0) {
                    p(d4dVar);
                }
            }
        }
    }

    public final void a(qr7 qr7Var) {
        ((ArrayList) this.b).add(qr7Var);
    }

    public final void c(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        for (String str2 : strArr) {
            hashMap.put(str2, "");
        }
        boolean[] zArr = new boolean[1];
        for (String str3 : str.split(";")) {
            B(str3, hashMap, zArr, 100);
            if (zArr[0]) {
                return;
            }
        }
    }

    public final Object clone() {
        switch (this.a) {
            case 10:
                e4d e4dVar = new e4d((byte) 10);
                e4dVar.b = new ArrayList((ArrayList) this.b);
                e4dVar.c = new ArrayList((ArrayList) this.c);
                e4dVar.d = (String) this.d;
                e4dVar.e = (String) this.e;
                return e4dVar;
            default:
                return super.clone();
        }
    }

    public final ul0 d(tsc tscVar) {
        ul0 ul0Var;
        ml0 ml0Var;
        ChatActivityEnterView chatActivityEnterView = ((btc) this.e).b.a;
        int i = ChatActivityEnterView.X7;
        bb2 G0 = chatActivityEnterView.G0();
        wl0 wl0Var = chatActivityEnterView.K1;
        if (wl0Var != null && G0 != null && (ul0Var = G0.r) != null && (ml0Var = ul0Var.w) != null) {
            return wl0Var.c(tscVar, ml0Var, false);
        }
        return null;
    }

    @Override
    public final void e() {
        gl.e3(new yf9((ov1) this.b, (Activity) this.c, (atb) this.d, (z77) this.e, (byte) 2), 200L);
    }

    public final void f(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, gl.M(14.66f));
        RectF rectF = gl.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, gl.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (ue6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - gl.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            ug3 ug3Var = (ug3) arrayList.get(i2);
            M = zo8.B(4.0f, ug3Var.g, M);
            if (M < 0) {
                break;
            }
            if (ue6.a0) {
                canvas.translate(-ug3Var.g, 0.0f);
                ug3Var.a(canvas);
                canvas.translate(-gl.M(4.0f), 0.0f);
            } else {
                ug3Var.a(canvas);
                canvas.translate(gl.M(4.0f) + ug3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            ug3 ug3Var2 = (ug3) this.e;
            if (ug3Var2 == null || ug3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                upb upbVar = new upb(nm9.j(size, "+"), 10.0f, gl.o());
                upbVar.q((tg3) this.b);
                obj.c = upbVar;
                int M2 = gl.M(9.32f);
                upb upbVar2 = obj.c;
                obj.g = M2 + ((int) upbVar2.c);
                upbVar2.h();
                int i3 = etb.n8;
                obj.f = i3;
                obj.e = true;
                obj.d = etb.w0(null, i3, false);
                this.e = obj;
                ug3Var2 = obj;
            }
            if (ue6.a0) {
                canvas.translate(-ug3Var2.g, 0.0f);
                ((ug3) this.e).a(canvas);
                canvas.translate(-gl.M(4.0f), 0.0f);
            } else {
                ug3Var2.a(canvas);
                canvas.translate(gl.M(4.0f) + ((ug3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override
    public final void g() {
        gl.e3(new tm1((ov1) this.b, (z77) this.e, (byte) 8), 200L);
    }

    @Override
    public final Object mo14get() {
        switch (this.a) {
            case 5:
                return new fl4((ik4) ((eo3) this.b).b, (zfa) ((m19) this.c).mo14get(), (qy2) ((eo3) this.d).b, (xfa) ((m19) this.e).mo14get());
            default:
                return new sda((Executor) ((n19) this.b).mo14get(), (xw9) ((n19) this.c).mo14get(), (un3) ((is9) this.d).mo14get(), (xw9) ((n19) this.e).mo14get());
        }
    }

    @Override
    public final void j(android.view.View r14, defpackage.o99 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e4d.j(android.view.View, o99, boolean, boolean):void");
    }

    @Override
    public final boolean k() {
        byte b = this.a;
        return true;
    }

    @Override
    public final boolean l() {
        byte b = this.a;
        return false;
    }

    @Override
    public final void m() {
        ov1 ov1Var = (ov1) this.b;
        ov1Var.showDialog(new op8((e) ov1Var, 3, true));
    }

    public final void n(bs7 bs7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                qr7 qr7Var = (qr7) obj;
                IconCompat a = qr7Var.a();
                boolean z = qr7Var.d;
                Bundle bundle2 = qr7Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = lve.a(a, null);
                }
                Notification.Action.Builder a2 = ms7.a(icon, qr7Var.h, qr7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    ns7.a(a2, z);
                }
                if (i2 >= 31) {
                    os7.a(a2, false);
                }
                ls7.a(a2, bundle3);
                ne9[] ne9VarArr = qr7Var.c;
                if (ne9VarArr != null) {
                    for (RemoteInput remoteInput : ne9.a(ne9VarArr)) {
                        ls7.b(a2, remoteInput);
                    }
                }
                arrayList.add(ls7.c(a2));
            }
            bundle.putParcelableArrayList("actions", arrayList);
        }
        if (!((ArrayList) this.c).isEmpty()) {
            ArrayList arrayList3 = (ArrayList) this.c;
            bundle.putParcelableArray("pages", (Parcelable[]) arrayList3.toArray(new Notification[arrayList3.size()]));
        }
        String str = (String) this.d;
        if (str != null) {
            bundle.putString("dismissalId", str);
        }
        String str2 = (String) this.e;
        if (str2 != null) {
            bundle.putString("bridgeTag", str2);
        }
        Bundle bundle4 = bs7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            bs7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final String o(String str) {
        ArrayList arrayList = (ArrayList) this.b;
        try {
            String quote = Pattern.quote(str);
            Locale locale = Locale.US;
            Matcher matcher = Pattern.compile("(?x)(?:function\\s+" + quote + "|[{;,]\\s*" + quote + "\\s*=\\s*function|var\\s+" + quote + "\\s*=\\s*function)\\s*\\(([^)]*)\\)\\s*\\{([^}]+)\\}").matcher((String) this.c);
            if (matcher.find()) {
                String group = matcher.group();
                if (!arrayList.contains(group)) {
                    arrayList.add(group + ";");
                }
                c(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            zd4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void p(d4d d4dVar) {
        if (((d4d) this.c) != d4dVar) {
            return;
        }
        b4d b4dVar = (b4d) this.d;
        if (b4dVar != null) {
            gl.r(b4dVar);
            this.d = null;
        }
        b4d b4dVar2 = (b4d) this.e;
        if (b4dVar2 != null) {
            gl.r(b4dVar2);
            this.e = null;
        }
        synchronized (j4d.y) {
            j4d j4dVar = j4d.A;
            if (j4dVar != null) {
                j4dVar.q();
                j4d.A = null;
            }
        }
        this.c = null;
        d4dVar.c.run(-1L);
        L();
    }

    @Override
    public final void q(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void r() {
        byte b = this.a;
    }

    public final float s() {
        l7 l7Var = ((btc) this.e).Y;
        if (l7Var == null) {
            return -1.0f;
        }
        if (l7Var.getLayout() != null) {
            return l7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    @Override
    public final boolean t() {
        byte b = this.a;
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((li4) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final uw3 u() {
        ChatActivityEnterView chatActivityEnterView = ((btc) this.e).b.a;
        long j = chatActivityEnterView.o7;
        uw3 uw3Var = null;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.Q6 != j) {
            chatActivityEnterView.Q6 = j;
            TLRPC.TL_availableEffect Z0 = fg7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.o7);
            if (Z0 != null) {
                uw3Var = yw3.g(Z0.emoticon);
            }
            chatActivityEnterView.R6 = uw3Var;
        }
        return chatActivityEnterView.R6;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        btc btcVar = (btc) this.e;
        if (btcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = btcVar.b.a;
            wra wraVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (wraVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                wraVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > gl.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - gl.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - gl.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= gl.M(80.0f)) {
                        return false;
                    }
                }
                btcVar.L.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        float f2;
        ov1 ov1Var = ((btc) this.e).b.a.E3;
        if (ov1Var != null) {
            if (ov1Var.T8 != null) {
                return ov1Var.d9 * 0.2f;
            }
            float f3 = ov1Var.Z8;
            if (ov1Var.b9 != null) {
                f2 = ov1Var.c9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final float x() {
        iy1 iy1Var = ((btc) this.e).b.a.F0;
        if (iy1Var != null) {
            return iy1Var.getTextSize();
        }
        return gl.M(18.0f);
    }

    public final boolean y() {
        ov1 ov1Var = ((btc) this.e).b.a.E3;
        if (ov1Var != null && ov1Var.y()) {
            return false;
        }
        return true;
    }

    public final boolean z() {
        if (DictationAsr.G() && DictationAsr.I().length > 0) {
            return true;
        }
        return false;
    }

    private final void E() {
    }

    private final void F() {
    }

    public e4d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public e4d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public e4d(yy2 yy2Var, r93 r93Var, wi1 wi1Var) {
        this.a = (byte) 14;
        this.b = yy2Var;
        this.c = wi1Var;
        this.d = n1e.a(Integer.MAX_VALUE, null, 6);
        this.e = new sed((byte) 7);
        gy5 gy5Var = (gy5) yy2Var.c().get(pi5.c);
        if (gy5Var != null) {
            gy5Var.invokeOnCompletion(new om7(r93Var, this, (byte) 1));
        }
    }

    public e4d(byte b, boolean z) {
        this.a = b;
    }

    public e4d(tg3 tg3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = tg3Var;
    }

    public e4d(byte b) {
        this.a = b;
        switch (b) {
            case 8:
                this.b = new ArrayList();
                this.c = new ArrayList();
                this.d = new ArrayList();
                this.e = new ArrayList();
                return;
            case 9:
            default:
                this.b = new ArrayDeque();
                return;
            case 10:
                this.b = new ArrayList();
                this.c = new ArrayList();
                return;
        }
    }

    public e4d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = dk7.b;
        if (context == null) {
            this.e = d00.f;
        }
    }

    public e4d(n83 n83Var, t83 t83Var, r28 r28Var) {
        this.a = (byte) 11;
        this.b = n83Var;
        this.c = t83Var;
        this.d = r28Var;
    }

    public e4d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new vqa(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        e28 e28Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            e28 e28Var2 = (e28) arrayList.get(i2);
            int i3 = e28Var2.e;
            if (i3 > i) {
                e28Var = e28Var2;
                i = i3;
            }
        }
        this.e = e28Var;
    }

    public e4d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public e4d(de9 de9Var, nn7 nn7Var, zo4 zo4Var, nn7 nn7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (de9Var != null) {
            obj = or5.q(de9Var);
        } else {
            mr5 mr5Var = or5.b;
            obj = de9.e;
        }
        this.b = obj;
        this.c = nn7Var;
        this.d = zo4Var;
        this.e = nn7Var2;
    }

    public e4d(btc btcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = btcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void h(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void i(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
