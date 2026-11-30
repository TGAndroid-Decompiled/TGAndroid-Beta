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
public final class i1d implements zy8, p69, sd9, az8 {
    public static volatile i1d f;
    public static final qz7 h = new Object();
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public i1d(File file) {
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
        tj6 tj6Var = (tj6) hashMap.get("content-type");
        if (tj6Var == null) {
            str = null;
        } else {
            str = (String) tj6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            sj6 sj6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (sj6Var != null) {
                        sj6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(sj6Var);
                        tj6 tj6Var2 = (tj6) sj6Var.a.get("content-location");
                        if (tj6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = tj6Var2.a;
                        }
                        hashMap2.put(str2, sj6Var);
                    }
                    sj6Var = new sj6();
                    sj6Var.b = (File) this.b;
                    sj6Var.a.putAll(K(bufferedReader));
                    sj6Var.c = jArr[0];
                }
            }
            if (sj6Var != null && sj6Var.c != 0 && sj6Var.d != 0) {
                arrayList.add(sj6Var);
                tj6 tj6Var3 = (tj6) sj6Var.a.get("content-location");
                hashMap2.put(tj6Var3 != null ? tj6Var3.a : null, sj6Var);
            }
        }
        bufferedReader.close();
    }

    public static void g(String str, String str2, HashMap hashMap) {
        tj6 tj6Var = new tj6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = ks2.n(1, 1, trim3);
                    }
                    tj6Var.b.put(trim2, trim3);
                } else {
                    tj6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), tj6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = e1d.A0.matcher(trim);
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
                    throw new Exception(b00.i("Premature end of parens in ", trim));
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
                                                        throw new Exception(me4.q("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(me4.q("Premature left-side return of ", str5, " in ", trim));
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
            Matcher matcher = e1d.y0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = e1d.z0.matcher(trim);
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
        cv1 cv1Var = ((mqc) this.e).b.a.E3;
        if (cv1Var != null) {
            if (cv1Var.h9 == null) {
                Dialog visibleDialog = cv1Var.getVisibleDialog();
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
        ChatActivityEnterView chatActivityEnterView = ((mqc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.d6 - f2) >= 0.002f) {
            chatActivityEnterView.d6 = f2;
            if (chatActivityEnterView.D2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.D2.setAlpha(chatActivityEnterView.f6 * chatActivityEnterView.d6);
            }
        }
    }

    public final void H(float f2, float f3) {
        boolean z;
        eqc eqcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        mqc mqcVar = (mqc) this.e;
        c cVar = mqcVar.b;
        eqc eqcVar2 = mqcVar.L;
        if (eqcVar2 != null && !eqcVar2.R) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (eqcVar = mqcVar.L) != null && (mqcVar.c != 0 || z)) {
            eqcVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void I() {
        mqc mqcVar = (mqc) this.e;
        String trim = mqcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        Log.d("VoiceLive", "field: send " + trim.length() + " chars as text");
        mqcVar.n("field send");
        ChatActivityEnterView chatActivityEnterView = mqcVar.b.a;
        int i = ChatActivityEnterView.X7;
        chatActivityEnterView.N2(trim, new pv1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        mqc mqcVar = (mqc) this.e;
        int[] iArr = mqcVar.f0;
        int[] iArr2 = mqcVar.e0;
        l7 l7Var = mqcVar.Y;
        if (l7Var != null && mqcVar.L != null) {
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
            mqcVar.L.getLocationInWindow(iArr2);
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
                            sb = me4.r(trim3);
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
        if (((h1d) this.c) == null) {
            h1d h1dVar = (h1d) ((ArrayDeque) this.b).pollFirst();
            this.c = h1dVar;
            if (h1dVar != null) {
                int i = 0;
                f1d f1dVar = new f1d(this, h1dVar, (byte) 0);
                this.d = f1dVar;
                gl.e3(f1dVar, 10000L);
                pz8 pz8Var = h1dVar.b;
                String str = pz8Var.b;
                String str2 = pz8Var.f;
                g1d g1dVar = new g1d(this, h1dVar);
                uq9 k = m1d.k(str);
                byte[] f2 = m1d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = z1d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        yc4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (m1d.y) {
                            m1d m1dVar = m1d.A;
                            if (m1dVar != null) {
                                m1dVar.q();
                                m1d.A = null;
                            }
                            try {
                                m1d m1dVar2 = new m1d(k, str2, f2);
                                m1d.A = m1dVar2;
                                m1dVar2.x = g1dVar;
                                ur urVar = ur.f;
                                if (urVar != null) {
                                    urVar.d.add(m1dVar2);
                                }
                                m1dVar2.j.execute(new j1d(m1dVar2, (byte) 1));
                                gl.d3(new j1d(m1dVar2, (byte) 2));
                                i = m1d.A.i.getLocalPort();
                            } catch (Exception e) {
                                yc4.g(e, true);
                                m1d m1dVar3 = m1d.A;
                                if (m1dVar3 != null) {
                                    m1dVar3.q();
                                    m1d.A = null;
                                }
                            }
                        }
                    }
                }
                h1dVar.d = i;
                if (i == 0) {
                    s(h1dVar);
                }
            }
        }
    }

    @Override
    public final void a(android.view.View r14, defpackage.e79 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i1d.a(android.view.View, e79, boolean, boolean):void");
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
                i1d i1dVar = new i1d((byte) 10);
                i1dVar.b = new ArrayList((ArrayList) this.b);
                i1dVar.c = new ArrayList((ArrayList) this.c);
                i1dVar.d = (String) this.d;
                i1dVar.e = (String) this.e;
                return i1dVar;
            default:
                return super.clone();
        }
    }

    @Override
    public final void d() {
        gl.e3(new md9((cv1) this.b, (Activity) this.c, (kqb) this.d, (y57) this.e, (byte) 2), 200L);
    }

    public final void e(gp7 gp7Var) {
        ((ArrayList) this.b).add(gp7Var);
    }

    @Override
    public final void f() {
        gl.e3(new hm1((cv1) this.b, (y57) this.e, (byte) 8), 200L);
    }

    @Override
    public final Object mo24get() {
        switch (this.a) {
            case 5:
                return new dk4((gj4) ((jj3) this.b).b, (oda) ((zy8) this.c).mo24get(), (vx2) ((jj3) this.d).b, (mda) ((zy8) this.e).mo24get());
            default:
                return new hba((Executor) ((az8) this.b).mo24get(), (mu9) ((az8) this.c).mo24get(), (zm3) ((uq9) this.d).mo24get(), (mu9) ((az8) this.e).mo24get());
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
        cv1 cv1Var = (cv1) this.b;
        cv1Var.showDialog(new an8((e) cv1Var, 3, true));
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    @Override
    public final void k() {
        byte b = this.a;
    }

    public final jl0 l(eqc eqcVar) {
        jl0 jl0Var;
        bl0 bl0Var;
        ChatActivityEnterView chatActivityEnterView = ((mqc) this.e).b.a;
        int i = ChatActivityEnterView.X7;
        ga2 G0 = chatActivityEnterView.G0();
        ll0 ll0Var = chatActivityEnterView.K1;
        if (ll0Var != null && G0 != null && (jl0Var = G0.r) != null && (bl0Var = jl0Var.w) != null) {
            return ll0Var.c(eqcVar, bl0Var, false);
        }
        return null;
    }

    public final void m(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, gl.M(14.66f));
        RectF rectF = gl.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, gl.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (sc6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - gl.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            yf3 yf3Var = (yf3) arrayList.get(i2);
            M = km8.B(4.0f, yf3Var.g, M);
            if (M < 0) {
                break;
            }
            if (sc6.a0) {
                canvas.translate(-yf3Var.g, 0.0f);
                yf3Var.a(canvas);
                canvas.translate(-gl.M(4.0f), 0.0f);
            } else {
                yf3Var.a(canvas);
                canvas.translate(gl.M(4.0f) + yf3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            yf3 yf3Var2 = (yf3) this.e;
            if (yf3Var2 == null || yf3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                enb enbVar = new enb(ck9.k(size, "+"), 10.0f, gl.o());
                enbVar.q((xf3) this.b);
                obj.c = enbVar;
                int M2 = gl.M(9.32f);
                enb enbVar2 = obj.c;
                obj.g = M2 + ((int) enbVar2.c);
                enbVar2.h();
                int i3 = pqb.n8;
                obj.f = i3;
                obj.e = true;
                obj.d = pqb.w0(null, i3, false);
                this.e = obj;
                yf3Var2 = obj;
            }
            if (sc6.a0) {
                canvas.translate(-yf3Var2.g, 0.0f);
                ((yf3) this.e).a(canvas);
                canvas.translate(-gl.M(4.0f), 0.0f);
            } else {
                yf3Var2.a(canvas);
                canvas.translate(gl.M(4.0f) + ((yf3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override
    public final boolean n() {
        byte b = this.a;
        return false;
    }

    public final void q(rp7 rp7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                gp7 gp7Var = (gp7) obj;
                IconCompat a = gp7Var.a();
                boolean z = gp7Var.d;
                Bundle bundle2 = gp7Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = gse.a(a, null);
                }
                Notification.Action.Builder a2 = cq7.a(icon, gp7Var.h, gp7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    dq7.a(a2, z);
                }
                if (i2 >= 31) {
                    eq7.a(a2, false);
                }
                bq7.a(a2, bundle3);
                bc9[] bc9VarArr = gp7Var.c;
                if (bc9VarArr != null) {
                    for (RemoteInput remoteInput : bc9.a(bc9VarArr)) {
                        bq7.b(a2, remoteInput);
                    }
                }
                arrayList.add(bq7.c(a2));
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
        Bundle bundle4 = rp7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            rp7Var.v = bundle4;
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
            yc4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void s(h1d h1dVar) {
        if (((h1d) this.c) != h1dVar) {
            return;
        }
        f1d f1dVar = (f1d) this.d;
        if (f1dVar != null) {
            gl.r(f1dVar);
            this.d = null;
        }
        f1d f1dVar2 = (f1d) this.e;
        if (f1dVar2 != null) {
            gl.r(f1dVar2);
            this.e = null;
        }
        synchronized (m1d.y) {
            m1d m1dVar = m1d.A;
            if (m1dVar != null) {
                m1dVar.q();
                m1d.A = null;
            }
        }
        this.c = null;
        h1dVar.c.run(-1L);
        L();
    }

    public final float t() {
        l7 l7Var = ((mqc) this.e).Y;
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
                return ((ui4) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final uv3 u() {
        ChatActivityEnterView chatActivityEnterView = ((mqc) this.e).b.a;
        long j = chatActivityEnterView.o7;
        uv3 uv3Var = null;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.Q6 != j) {
            chatActivityEnterView.Q6 = j;
            TLRPC.TL_availableEffect Z0 = ce7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.o7);
            if (Z0 != null) {
                uv3Var = yv3.g(Z0.emoticon);
            }
            chatActivityEnterView.R6 = uv3Var;
        }
        return chatActivityEnterView.R6;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        mqc mqcVar = (mqc) this.e;
        if (mqcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = mqcVar.b.a;
            jpa jpaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (jpaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                jpaVar.getLocationInWindow(iArr5);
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
                mqcVar.L.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        float f2;
        cv1 cv1Var = ((mqc) this.e).b.a.E3;
        if (cv1Var != null) {
            if (cv1Var.S8 != null) {
                return cv1Var.c9 * 0.2f;
            }
            float f3 = cv1Var.Y8;
            if (cv1Var.a9 != null) {
                f2 = cv1Var.b9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final float x() {
        wx1 wx1Var = ((mqc) this.e).b.a.F0;
        if (wx1Var != null) {
            return wx1Var.getTextSize();
        }
        return gl.M(18.0f);
    }

    public final boolean y() {
        cv1 cv1Var = ((mqc) this.e).b.a.E3;
        if (cv1Var != null && cv1Var.y()) {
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

    public i1d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public i1d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public i1d(dy2 dy2Var, u83 u83Var, ki1 ki1Var) {
        this.a = (byte) 14;
        this.b = dy2Var;
        this.c = ki1Var;
        this.d = jyd.a(Integer.MAX_VALUE, null, 6);
        this.e = new wbd((byte) 7);
        fw5 fw5Var = (fw5) dy2Var.c().get(og5.c);
        if (fw5Var != null) {
            fw5Var.invokeOnCompletion(new mk7(u83Var, this, (byte) 1));
        }
    }

    public i1d(byte b, boolean z) {
        this.a = b;
    }

    public i1d(xf3 xf3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = xf3Var;
    }

    public i1d(byte b) {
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

    public i1d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = zh7.b;
        if (context == null) {
            this.e = rz.f;
        }
    }

    public i1d(q73 q73Var, w73 w73Var, f08 f08Var) {
        this.a = (byte) 11;
        this.b = q73Var;
        this.c = w73Var;
        this.d = f08Var;
    }

    public i1d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new goa(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        sz7 sz7Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            sz7 sz7Var2 = (sz7) arrayList.get(i2);
            int i3 = sz7Var2.e;
            if (i3 > i) {
                sz7Var = sz7Var2;
                i = i3;
            }
        }
        this.e = sz7Var;
    }

    public i1d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public i1d(rb9 rb9Var, ll7 ll7Var, rn4 rn4Var, ll7 ll7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (rb9Var != null) {
            obj = op5.q(rb9Var);
        } else {
            mp5 mp5Var = op5.b;
            obj = rb9.e;
        }
        this.b = obj;
        this.c = ll7Var;
        this.d = rn4Var;
        this.e = ll7Var2;
    }

    public i1d(mqc mqcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = mqcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void o(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void p(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
