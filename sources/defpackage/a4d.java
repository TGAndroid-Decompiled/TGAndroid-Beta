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
public final class a4d implements i19, v89, ag9, j19 {
    public static volatile a4d f;
    public static final y18 h = new Object();
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public a4d(File file) {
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
                Matcher matcher = w3d.A0.matcher(trim);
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
            Matcher matcher = w3d.y0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = w3d.z0.matcher(trim);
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
        ov1 ov1Var = ((wsc) this.e).b.a.E3;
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
        ChatActivityEnterView chatActivityEnterView = ((wsc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.d6 - f2) >= 0.002f) {
            chatActivityEnterView.d6 = f2;
            if (chatActivityEnterView.D2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.D2.setAlpha(chatActivityEnterView.f6 * chatActivityEnterView.d6);
            }
        }
    }

    public final void H(float f2, float f3) {
        boolean z;
        osc oscVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        wsc wscVar = (wsc) this.e;
        c cVar = wscVar.b;
        osc oscVar2 = wscVar.L;
        if (oscVar2 != null && !oscVar2.R) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (oscVar = wscVar.L) != null && (wscVar.c != 0 || z)) {
            oscVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void I() {
        wsc wscVar = (wsc) this.e;
        String trim = wscVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        Log.d("VoiceLive", "field: send " + trim.length() + " chars as text");
        wscVar.n("field send");
        ChatActivityEnterView chatActivityEnterView = wscVar.b.a;
        int i = ChatActivityEnterView.X7;
        chatActivityEnterView.M2(trim, new bw1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        wsc wscVar = (wsc) this.e;
        int[] iArr = wscVar.f0;
        int[] iArr2 = wscVar.e0;
        l7 l7Var = wscVar.Y;
        if (l7Var != null && wscVar.L != null) {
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
            wscVar.L.getLocationInWindow(iArr2);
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
        if (((z3d) this.c) == null) {
            z3d z3dVar = (z3d) ((ArrayDeque) this.b).pollFirst();
            this.c = z3dVar;
            if (z3dVar != null) {
                int i = 0;
                x3d x3dVar = new x3d(this, z3dVar, (byte) 0);
                this.d = x3dVar;
                gl.e3(x3dVar, 10000L);
                y19 y19Var = z3dVar.b;
                String str = y19Var.b;
                String str2 = y19Var.f;
                y3d y3dVar = new y3d(this, z3dVar);
                ds9 k = e4d.k(str);
                byte[] f2 = e4d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = q4d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        zd4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (e4d.y) {
                            e4d e4dVar = e4d.A;
                            if (e4dVar != null) {
                                e4dVar.q();
                                e4d.A = null;
                            }
                            try {
                                e4d e4dVar2 = new e4d(k, str2, f2);
                                e4d.A = e4dVar2;
                                e4dVar2.x = y3dVar;
                                tr trVar = tr.f;
                                if (trVar != null) {
                                    trVar.d.add(e4dVar2);
                                }
                                e4dVar2.j.execute(new b4d(e4dVar2, (byte) 1));
                                gl.d3(new b4d(e4dVar2, (byte) 2));
                                i = e4d.A.i.getLocalPort();
                            } catch (Exception e) {
                                zd4.g(e, true);
                                e4d e4dVar3 = e4d.A;
                                if (e4dVar3 != null) {
                                    e4dVar3.q();
                                    e4d.A = null;
                                }
                            }
                        }
                    }
                }
                z3dVar.d = i;
                if (i == 0) {
                    p(z3dVar);
                }
            }
        }
    }

    public final void a(mr7 mr7Var) {
        ((ArrayList) this.b).add(mr7Var);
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
                a4d a4dVar = new a4d((byte) 10);
                a4dVar.b = new ArrayList((ArrayList) this.b);
                a4dVar.c = new ArrayList((ArrayList) this.c);
                a4dVar.d = (String) this.d;
                a4dVar.e = (String) this.e;
                return a4dVar;
            default:
                return super.clone();
        }
    }

    public final ul0 d(osc oscVar) {
        ul0 ul0Var;
        ml0 ml0Var;
        ChatActivityEnterView chatActivityEnterView = ((wsc) this.e).b.a;
        int i = ChatActivityEnterView.X7;
        bb2 G0 = chatActivityEnterView.G0();
        wl0 wl0Var = chatActivityEnterView.K1;
        if (wl0Var != null && G0 != null && (ul0Var = G0.r) != null && (ml0Var = ul0Var.w) != null) {
            return wl0Var.c(oscVar, ml0Var, false);
        }
        return null;
    }

    @Override
    public final void e() {
        gl.e3(new uf9((ov1) this.b, (Activity) this.c, (vsb) this.d, (z77) this.e, (byte) 2), 200L);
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
            M = vo8.B(4.0f, ug3Var.g, M);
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
                ppb ppbVar = new ppb(jm9.j(size, "+"), 10.0f, gl.o());
                ppbVar.q((tg3) this.b);
                obj.c = ppbVar;
                int M2 = gl.M(9.32f);
                ppb ppbVar2 = obj.c;
                obj.g = M2 + ((int) ppbVar2.c);
                ppbVar2.h();
                int i3 = zsb.n8;
                obj.f = i3;
                obj.e = true;
                obj.d = zsb.w0(null, i3, false);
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
                return new fl4((ik4) ((eo3) this.b).b, (vfa) ((i19) this.c).mo14get(), (qy2) ((eo3) this.d).b, (tfa) ((i19) this.e).mo14get());
            default:
                return new oda((Executor) ((j19) this.b).mo14get(), (tw9) ((j19) this.c).mo14get(), (un3) ((ds9) this.d).mo14get(), (tw9) ((j19) this.e).mo14get());
        }
    }

    @Override
    public final void j(android.view.View r14, defpackage.k99 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a4d.j(android.view.View, k99, boolean, boolean):void");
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
        ov1Var.showDialog(new kp8((e) ov1Var, 3, true));
    }

    public final void n(xr7 xr7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                mr7 mr7Var = (mr7) obj;
                IconCompat a = mr7Var.a();
                boolean z = mr7Var.d;
                Bundle bundle2 = mr7Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = hve.a(a, null);
                }
                Notification.Action.Builder a2 = is7.a(icon, mr7Var.h, mr7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    js7.a(a2, z);
                }
                if (i2 >= 31) {
                    ks7.a(a2, false);
                }
                hs7.a(a2, bundle3);
                je9[] je9VarArr = mr7Var.c;
                if (je9VarArr != null) {
                    for (RemoteInput remoteInput : je9.a(je9VarArr)) {
                        hs7.b(a2, remoteInput);
                    }
                }
                arrayList.add(hs7.c(a2));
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
        Bundle bundle4 = xr7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            xr7Var.v = bundle4;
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

    public final void p(z3d z3dVar) {
        if (((z3d) this.c) != z3dVar) {
            return;
        }
        x3d x3dVar = (x3d) this.d;
        if (x3dVar != null) {
            gl.r(x3dVar);
            this.d = null;
        }
        x3d x3dVar2 = (x3d) this.e;
        if (x3dVar2 != null) {
            gl.r(x3dVar2);
            this.e = null;
        }
        synchronized (e4d.y) {
            e4d e4dVar = e4d.A;
            if (e4dVar != null) {
                e4dVar.q();
                e4d.A = null;
            }
        }
        this.c = null;
        z3dVar.c.run(-1L);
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
        l7 l7Var = ((wsc) this.e).Y;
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
        ChatActivityEnterView chatActivityEnterView = ((wsc) this.e).b.a;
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
        wsc wscVar = (wsc) this.e;
        if (wscVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = wscVar.b.a;
            sra sraVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (sraVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                sraVar.getLocationInWindow(iArr5);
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
                wscVar.L.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        float f2;
        ov1 ov1Var = ((wsc) this.e).b.a.E3;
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
        iy1 iy1Var = ((wsc) this.e).b.a.F0;
        if (iy1Var != null) {
            return iy1Var.getTextSize();
        }
        return gl.M(18.0f);
    }

    public final boolean y() {
        ov1 ov1Var = ((wsc) this.e).b.a.E3;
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

    public a4d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public a4d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public a4d(yy2 yy2Var, r93 r93Var, wi1 wi1Var) {
        this.a = (byte) 14;
        this.b = yy2Var;
        this.c = wi1Var;
        this.d = j1e.a(Integer.MAX_VALUE, null, 6);
        this.e = new oed((byte) 7);
        gy5 gy5Var = (gy5) yy2Var.c().get(pi5.c);
        if (gy5Var != null) {
            gy5Var.invokeOnCompletion(new nm7(r93Var, this, (byte) 1));
        }
    }

    public a4d(byte b, boolean z) {
        this.a = b;
    }

    public a4d(tg3 tg3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = tg3Var;
    }

    public a4d(byte b) {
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

    public a4d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = ck7.b;
        if (context == null) {
            this.e = d00.f;
        }
    }

    public a4d(n83 n83Var, t83 t83Var, n28 n28Var) {
        this.a = (byte) 11;
        this.b = n83Var;
        this.c = t83Var;
        this.d = n28Var;
    }

    public a4d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new rqa(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        a28 a28Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            a28 a28Var2 = (a28) arrayList.get(i2);
            int i3 = a28Var2.e;
            if (i3 > i) {
                a28Var = a28Var2;
                i = i3;
            }
        }
        this.e = a28Var;
    }

    public a4d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public a4d(zd9 zd9Var, mn7 mn7Var, zo4 zo4Var, mn7 mn7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (zd9Var != null) {
            obj = or5.q(zd9Var);
        } else {
            mr5 mr5Var = or5.b;
            obj = zd9.e;
        }
        this.b = obj;
        this.c = mn7Var;
        this.d = zo4Var;
        this.e = mn7Var2;
    }

    public a4d(wsc wscVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = wscVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void h(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void i(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
