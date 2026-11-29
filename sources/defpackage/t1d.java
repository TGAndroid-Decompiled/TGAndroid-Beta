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
public final class t1d implements iz8, w69, de9, jz8 {
    public static volatile t1d f;
    public static final c08 h = new Object();
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public t1d(File file) {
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
        ok6 ok6Var = (ok6) hashMap.get("content-type");
        if (ok6Var == null) {
            str = null;
        } else {
            str = (String) ok6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            nk6 nk6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (nk6Var != null) {
                        nk6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(nk6Var);
                        ok6 ok6Var2 = (ok6) nk6Var.a.get("content-location");
                        if (ok6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = ok6Var2.a;
                        }
                        hashMap2.put(str2, nk6Var);
                    }
                    nk6Var = new nk6();
                    nk6Var.b = (File) this.b;
                    nk6Var.a.putAll(K(bufferedReader));
                    nk6Var.c = jArr[0];
                }
            }
            if (nk6Var != null && nk6Var.c != 0 && nk6Var.d != 0) {
                arrayList.add(nk6Var);
                ok6 ok6Var3 = (ok6) nk6Var.a.get("content-location");
                hashMap2.put(ok6Var3 != null ? ok6Var3.a : null, nk6Var);
            }
        }
        bufferedReader.close();
    }

    public static void g(String str, String str2, HashMap hashMap) {
        ok6 ok6Var = new ok6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = ht2.n(1, 1, trim3);
                    }
                    ok6Var.b.put(trim2, trim3);
                } else {
                    ok6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), ok6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = p1d.A0.matcher(trim);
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
                    throw new Exception(b10.i("Premature end of parens in ", trim));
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
                                                h(matcher6.group(3), matcher6.group(2).split(","));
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
                                                        throw new Exception(te4.q("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(te4.q("Premature left-side return of ", str5, " in ", trim));
                                                }
                                            }
                                            i4++;
                                        } else {
                                            Locale locale5 = Locale.US;
                                            Matcher matcher9 = Pattern.compile("^([a-zA-Z_$][a-zA-Z_$0-9]*)\\(([a-zA-Z0-9_$,]*)\\)$").matcher(trim);
                                            if (matcher9.find()) {
                                                r(matcher9.group(1));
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
            Matcher matcher = p1d.y0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = p1d.z0.matcher(trim);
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
        zv1 zv1Var = ((wqc) this.e).b.a.E3;
        if (zv1Var != null) {
            if (zv1Var.h9 == null) {
                Dialog visibleDialog = zv1Var.getVisibleDialog();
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
        ChatActivityEnterView chatActivityEnterView = ((wqc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.d6 - f2) >= 0.002f) {
            chatActivityEnterView.d6 = f2;
            if (chatActivityEnterView.D2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.D2.setAlpha(chatActivityEnterView.f6 * chatActivityEnterView.d6);
            }
        }
    }

    public final void H(float f2, float f3) {
        boolean z;
        oqc oqcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        wqc wqcVar = (wqc) this.e;
        c cVar = wqcVar.b;
        oqc oqcVar2 = wqcVar.L;
        if (oqcVar2 != null && !oqcVar2.R) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (oqcVar = wqcVar.L) != null && (wqcVar.c != 0 || z)) {
            oqcVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void I() {
        wqc wqcVar = (wqc) this.e;
        String trim = wqcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        Log.d("VoiceLive", "field: send " + trim.length() + " chars as text");
        wqcVar.n("field send");
        ChatActivityEnterView chatActivityEnterView = wqcVar.b.a;
        int i = ChatActivityEnterView.f8;
        chatActivityEnterView.R2(trim, new ow1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        wqc wqcVar = (wqc) this.e;
        int[] iArr = wqcVar.f0;
        int[] iArr2 = wqcVar.e0;
        l7 l7Var = wqcVar.Y;
        if (l7Var != null && wqcVar.L != null) {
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
            wqcVar.L.getLocationInWindow(iArr2);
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
                            sb = te4.r(trim3);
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

    public final void L() {
        boolean z;
        if (((s1d) this.c) == null) {
            s1d s1dVar = (s1d) ((ArrayDeque) this.b).pollFirst();
            this.c = s1dVar;
            if (s1dVar != null) {
                int i = 0;
                q1d q1dVar = new q1d(this, s1dVar, (byte) 0);
                this.d = q1dVar;
                hm.d3(q1dVar, 10000L);
                yz8 yz8Var = s1dVar.b;
                String str = yz8Var.b;
                String str2 = yz8Var.f;
                r1d r1dVar = new r1d(this, s1dVar);
                gq9 k = x1d.k(str);
                byte[] f2 = x1d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = j2d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        fd4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (x1d.y) {
                            x1d x1dVar = x1d.A;
                            if (x1dVar != null) {
                                x1dVar.q();
                                x1d.A = null;
                            }
                            try {
                                x1d x1dVar2 = new x1d(k, str2, f2);
                                x1d.A = x1dVar2;
                                x1dVar2.x = r1dVar;
                                us usVar = us.f;
                                if (usVar != null) {
                                    usVar.d.add(x1dVar2);
                                }
                                x1dVar2.j.execute(new u1d(x1dVar2, (byte) 1));
                                hm.c3(new u1d(x1dVar2, (byte) 2));
                                i = x1d.A.i.getLocalPort();
                            } catch (Exception e) {
                                fd4.g(e, true);
                                x1d x1dVar3 = x1d.A;
                                if (x1dVar3 != null) {
                                    x1dVar3.q();
                                    x1d.A = null;
                                }
                            }
                        }
                    }
                }
                s1dVar.d = i;
                if (i == 0) {
                    s(s1dVar);
                }
            }
        }
    }

    @Override
    public final void a(android.view.View r14, defpackage.l79 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1d.a(android.view.View, l79, boolean, boolean):void");
    }

    @Override
    public final boolean b() {
        byte b = this.a;
        return true;
    }

    @Override
    public final boolean c() {
        byte b = this.a;
        return false;
    }

    public final Object clone() {
        switch (this.a) {
            case 10:
                t1d t1dVar = new t1d((byte) 10);
                t1dVar.b = new ArrayList((ArrayList) this.b);
                t1dVar.c = new ArrayList((ArrayList) this.c);
                t1dVar.d = (String) this.d;
                t1dVar.e = (String) this.e;
                return t1dVar;
            default:
                return super.clone();
        }
    }

    @Override
    public final void d() {
        hm.d3(new xd9((zv1) this.b, (Activity) this.c, (wqb) this.d, (s67) this.e, (byte) 2), 200L);
    }

    public final void e(qp7 qp7Var) {
        ((ArrayList) this.b).add(qp7Var);
    }

    @Override
    public final void f() {
        hm.d3(new fn1((zv1) this.b, (s67) this.e, (byte) 8), 200L);
    }

    @Override
    public final Object mo4get() {
        switch (this.a) {
            case 5:
                return new lk4((oj4) ((a54) this.b).b, (uda) ((iz8) this.c).mo4get(), (sy2) ((a54) this.d).b, (sda) ((iz8) this.e).mo4get());
            default:
                return new nba((Executor) ((jz8) this.b).mo4get(), (wu9) ((jz8) this.c).mo4get(), (wn3) ((gq9) this.d).mo4get(), (wu9) ((jz8) this.e).mo4get());
        }
    }

    public final void h(String str, String[] strArr) {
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

    @Override
    public final void i() {
        zv1 zv1Var = (zv1) this.b;
        zv1Var.showDialog(new jn8((e) zv1Var, 3, true));
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final jm0 k(oqc oqcVar) {
        jm0 jm0Var;
        bm0 bm0Var;
        ChatActivityEnterView chatActivityEnterView = ((wqc) this.e).b.a;
        int i = ChatActivityEnterView.f8;
        db2 G0 = chatActivityEnterView.G0();
        lm0 lm0Var = chatActivityEnterView.K1;
        if (lm0Var != null && G0 != null && (jm0Var = G0.r) != null && (bm0Var = jm0Var.w) != null) {
            return lm0Var.c(oqcVar, bm0Var, false);
        }
        return null;
    }

    public final void l(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, hm.L(14.66f));
        RectF rectF = hm.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, hm.L(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (nd6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int L = i - hm.L(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            yg3 yg3Var = (yg3) arrayList.get(i2);
            L = um8.B(4.0f, yg3Var.g, L);
            if (L < 0) {
                break;
            }
            if (nd6.a0) {
                canvas.translate(-yg3Var.g, 0.0f);
                yg3Var.a(canvas);
                canvas.translate(-hm.L(4.0f), 0.0f);
            } else {
                yg3Var.a(canvas);
                canvas.translate(hm.L(4.0f) + yg3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            yg3 yg3Var2 = (yg3) this.e;
            if (yg3Var2 == null || yg3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                qnb qnbVar = new qnb(mk9.k(size, "+"), 10.0f, hm.o());
                qnbVar.q((xg3) this.b);
                obj.c = qnbVar;
                int L2 = hm.L(9.32f);
                qnb qnbVar2 = obj.c;
                obj.g = L2 + ((int) qnbVar2.c);
                qnbVar2.h();
                int i3 = brb.n8;
                obj.f = i3;
                obj.e = true;
                obj.d = brb.w0(null, i3, false);
                this.e = obj;
                yg3Var2 = obj;
            }
            if (nd6.a0) {
                canvas.translate(-yg3Var2.g, 0.0f);
                ((yg3) this.e).a(canvas);
                canvas.translate(-hm.L(4.0f), 0.0f);
            } else {
                yg3Var2.a(canvas);
                canvas.translate(hm.L(4.0f) + ((yg3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override
    public final void m() {
        byte b = this.a;
    }

    @Override
    public final boolean n() {
        byte b = this.a;
        return false;
    }

    public final void q(bq7 bq7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                qp7 qp7Var = (qp7) obj;
                IconCompat a = qp7Var.a();
                boolean z = qp7Var.d;
                Bundle bundle2 = qp7Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = tse.a(a, null);
                }
                Notification.Action.Builder a2 = mq7.a(icon, qp7Var.h, qp7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    nq7.a(a2, z);
                }
                if (i2 >= 31) {
                    oq7.a(a2, false);
                }
                lq7.a(a2, bundle3);
                lc9[] lc9VarArr = qp7Var.c;
                if (lc9VarArr != null) {
                    for (RemoteInput remoteInput : lc9.a(lc9VarArr)) {
                        lq7.b(a2, remoteInput);
                    }
                }
                arrayList.add(lq7.c(a2));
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
        Bundle bundle4 = bq7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            bq7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    public final String r(String str) {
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
                h(matcher.group(2), matcher.group(1).split(","));
            }
        } catch (Exception e) {
            arrayList.clear();
            fd4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void s(s1d s1dVar) {
        if (((s1d) this.c) != s1dVar) {
            return;
        }
        q1d q1dVar = (q1d) this.d;
        if (q1dVar != null) {
            hm.r(q1dVar);
            this.d = null;
        }
        q1d q1dVar2 = (q1d) this.e;
        if (q1dVar2 != null) {
            hm.r(q1dVar2);
            this.e = null;
        }
        synchronized (x1d.y) {
            x1d x1dVar = x1d.A;
            if (x1dVar != null) {
                x1dVar.q();
                x1d.A = null;
            }
        }
        this.c = null;
        s1dVar.c.run(-1L);
        L();
    }

    public final float t() {
        l7 l7Var = ((wqc) this.e).Y;
        if (l7Var == null) {
            return -1.0f;
        }
        if (l7Var.getLayout() != null) {
            return l7Var.getLayout().getHeight();
        }
        return 0.0f;
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((tk3) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final qw3 u() {
        ChatActivityEnterView chatActivityEnterView = ((wqc) this.e).b.a;
        long j = chatActivityEnterView.w7;
        qw3 qw3Var = null;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.Q6 != j) {
            chatActivityEnterView.Q6 = j;
            TLRPC.TL_availableEffect a1 = ye7.t1(chatActivityEnterView.R).a1(chatActivityEnterView.w7);
            if (a1 != null) {
                qw3Var = uw3.g(a1.emoticon);
            }
            chatActivityEnterView.R6 = qw3Var;
        }
        return chatActivityEnterView.R6;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        wqc wqcVar = (wqc) this.e;
        if (wqcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = wqcVar.b.a;
            rpa rpaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (rpaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                rpaVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > hm.L(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - hm.L(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - hm.L(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= hm.L(80.0f)) {
                        return false;
                    }
                }
                wqcVar.L.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        float f2;
        zv1 zv1Var = ((wqc) this.e).b.a.E3;
        if (zv1Var != null) {
            if (zv1Var.S8 != null) {
                return zv1Var.c9 * 0.2f;
            }
            float f3 = zv1Var.Y8;
            if (zv1Var.a9 != null) {
                f2 = zv1Var.b9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final float x() {
        ty1 ty1Var = ((wqc) this.e).b.a.F0;
        if (ty1Var != null) {
            return ty1Var.getTextSize();
        }
        return hm.L(18.0f);
    }

    public final boolean y() {
        zv1 zv1Var = ((wqc) this.e).b.a.E3;
        if (zv1Var != null && zv1Var.x()) {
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

    public t1d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public t1d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public t1d(az2 az2Var, t93 t93Var, ij1 ij1Var) {
        this.a = (byte) 14;
        this.b = az2Var;
        this.c = ij1Var;
        this.d = xyd.a(Integer.MAX_VALUE, null, 6);
        this.e = new jcd((byte) 7);
        ax5 ax5Var = (ax5) az2Var.c().get(jh5.c);
        if (ax5Var != null) {
            ax5Var.invokeOnCompletion(new hl7(t93Var, this, (byte) 1));
        }
    }

    public t1d(byte b, boolean z) {
        this.a = b;
    }

    public t1d(xg3 xg3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = xg3Var;
    }

    public t1d(byte b) {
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

    public t1d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = vi7.b;
        if (context == null) {
            this.e = r00.f;
        }
    }

    public t1d(p83 p83Var, v83 v83Var, r08 r08Var) {
        this.a = (byte) 11;
        this.b = p83Var;
        this.c = v83Var;
        this.d = r08Var;
    }

    public t1d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new poa(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        e08 e08Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            e08 e08Var2 = (e08) arrayList.get(i2);
            int i3 = e08Var2.e;
            if (i3 > i) {
                e08Var = e08Var2;
                i = i3;
            }
        }
        this.e = e08Var;
    }

    public t1d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public t1d(bc9 bc9Var, gm7 gm7Var, do4 do4Var, gm7 gm7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (bc9Var != null) {
            obj = kq5.q(bc9Var);
        } else {
            iq5 iq5Var = kq5.b;
            obj = bc9.e;
        }
        this.b = obj;
        this.c = gm7Var;
        this.d = do4Var;
        this.e = gm7Var2;
    }

    public t1d(wqc wqcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = wqcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void o(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
