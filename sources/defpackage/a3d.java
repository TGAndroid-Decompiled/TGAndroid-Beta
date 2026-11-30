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
public final class a3d implements i09, v79, af9, j09 {
    public static volatile a3d f;
    public static final x08 h = new Object();
    public final byte a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public a3d(File file) {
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
        xk6 xk6Var = (xk6) hashMap.get("content-type");
        if (xk6Var == null) {
            str = null;
        } else {
            str = (String) xk6Var.b.get("boundary");
        }
        if (str != null) {
            int length = str.length() + 2;
            wk6 wk6Var = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                jArr[0] = jArr[0] + readLine.getBytes().length + 2;
                if (readLine.length() == length && readLine.substring(2).equals(str)) {
                    if (wk6Var != null) {
                        wk6Var.d = (jArr[0] - length) - 2;
                        arrayList.add(wk6Var);
                        xk6 xk6Var2 = (xk6) wk6Var.a.get("content-location");
                        if (xk6Var2 == null) {
                            str2 = null;
                        } else {
                            str2 = xk6Var2.a;
                        }
                        hashMap2.put(str2, wk6Var);
                    }
                    wk6Var = new wk6();
                    wk6Var.b = (File) this.b;
                    wk6Var.a.putAll(K(bufferedReader));
                    wk6Var.c = jArr[0];
                }
            }
            if (wk6Var != null && wk6Var.c != 0 && wk6Var.d != 0) {
                arrayList.add(wk6Var);
                xk6 xk6Var3 = (xk6) wk6Var.a.get("content-location");
                hashMap2.put(xk6Var3 != null ? xk6Var3.a : null, wk6Var);
            }
        }
        bufferedReader.close();
    }

    public static void g(String str, String str2, HashMap hashMap) {
        xk6 xk6Var = new xk6();
        String[] split = str2.split(";(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        for (int i = 0; i < split.length; i++) {
            String trim = split[i].trim();
            if (!trim.isEmpty()) {
                int indexOf = trim.indexOf(61);
                if (i != 0 && indexOf >= 0) {
                    String trim2 = trim.substring(0, indexOf).trim();
                    String trim3 = trim.substring(indexOf + 1).trim();
                    if (trim3.length() >= 2 && trim3.charAt(0) == '\"' && trim3.charAt(trim3.length() - 1) == '\"') {
                        trim3 = ls2.m(1, 1, trim3);
                    }
                    xk6Var.b.put(trim2, trim3);
                } else {
                    xk6Var.a = trim;
                }
            }
        }
        hashMap.put(str.trim().toLowerCase(), xk6Var);
    }

    public final void A(int i, String str, HashMap hashMap) {
        String trim = str.trim();
        if (!TextUtils.isEmpty(trim)) {
            if (trim.charAt(0) == '(') {
                Matcher matcher = w2d.A0.matcher(trim);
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
                                                        throw new Exception(se4.r("Premature right-side return of ", str5, " in ", trim));
                                                    }
                                                } else {
                                                    throw new Exception(se4.r("Premature left-side return of ", str5, " in ", trim));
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
            Matcher matcher = w2d.y0.matcher(trim);
            if (matcher.find()) {
                trim = trim.substring(matcher.group(0).length());
            } else {
                Matcher matcher2 = w2d.z0.matcher(trim);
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
        cv1 cv1Var = ((wrc) this.e).b.a.E3;
        if (cv1Var != null) {
            if (cv1Var.i9 == null) {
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
        ChatActivityEnterView chatActivityEnterView = ((wrc) this.e).b.a;
        if (Math.abs(chatActivityEnterView.d6 - f2) >= 0.002f) {
            chatActivityEnterView.d6 = f2;
            if (chatActivityEnterView.D2 != null && !Float.isNaN(f2)) {
                chatActivityEnterView.D2.setAlpha(chatActivityEnterView.f6 * chatActivityEnterView.d6);
            }
        }
    }

    public final void H(float f2, float f3) {
        boolean z;
        orc orcVar;
        int[] iArr = (int[]) this.c;
        int[] iArr2 = (int[]) this.b;
        wrc wrcVar = (wrc) this.e;
        c cVar = wrcVar.b;
        orc orcVar2 = wrcVar.L;
        if (orcVar2 != null && !orcVar2.R) {
            z = true;
        } else {
            z = false;
        }
        if (!Float.isNaN(f2) && (orcVar = wrcVar.L) != null && (wrcVar.c != 0 || z)) {
            orcVar.getLocationInWindow(iArr2);
            ((ViewGroup) this.d).getLocationInWindow(iArr);
            cVar.g((f2 + iArr2[1]) - iArr[1], f3);
            return;
        }
        cVar.g(Float.NaN, 0.0f);
    }

    public final void I() {
        wrc wrcVar = (wrc) this.e;
        String trim = wrcVar.n.trim();
        if (trim.isEmpty()) {
            return;
        }
        Log.d("VoiceLive", "field: send " + trim.length() + " chars as text");
        wrcVar.n("field send");
        ChatActivityEnterView chatActivityEnterView = wrcVar.b.a;
        int i = ChatActivityEnterView.X7;
        chatActivityEnterView.N2(trim, new pv1(chatActivityEnterView, (byte) 21));
    }

    public final void J(float f2, float f3, float f4, float f5) {
        wrc wrcVar = (wrc) this.e;
        int[] iArr = wrcVar.f0;
        int[] iArr2 = wrcVar.e0;
        l7 l7Var = wrcVar.Y;
        if (l7Var != null && wrcVar.L != null) {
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
            wrcVar.L.getLocationInWindow(iArr2);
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
                            sb = se4.s(trim3);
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
        if (((z2d) this.c) == null) {
            z2d z2dVar = (z2d) ((ArrayDeque) this.b).pollFirst();
            this.c = z2dVar;
            if (z2dVar != null) {
                int i = 0;
                x2d x2dVar = new x2d(this, z2dVar, (byte) 0);
                this.d = x2dVar;
                hl.e3(x2dVar, 10000L);
                y09 y09Var = z2dVar.b;
                String str = y09Var.b;
                String str2 = y09Var.f;
                y2d y2dVar = new y2d(this, z2dVar);
                er9 k = e3d.k(str);
                byte[] f2 = e3d.f(str2);
                if (k != null && f2 != null) {
                    try {
                        z = q3d.a("WEB_MESSAGE_LISTENER");
                    } catch (Throwable th) {
                        ed4.g(th, true);
                        z = false;
                    }
                    if (z) {
                        synchronized (e3d.y) {
                            e3d e3dVar = e3d.A;
                            if (e3dVar != null) {
                                e3dVar.q();
                                e3d.A = null;
                            }
                            try {
                                e3d e3dVar2 = new e3d(k, str2, f2);
                                e3d.A = e3dVar2;
                                e3dVar2.x = y2dVar;
                                ur urVar = ur.f;
                                if (urVar != null) {
                                    urVar.d.add(e3dVar2);
                                }
                                e3dVar2.j.execute(new b3d(e3dVar2, (byte) 1));
                                hl.d3(new b3d(e3dVar2, (byte) 2));
                                i = e3d.A.i.getLocalPort();
                            } catch (Exception e) {
                                ed4.g(e, true);
                                e3d e3dVar3 = e3d.A;
                                if (e3dVar3 != null) {
                                    e3dVar3.q();
                                    e3d.A = null;
                                }
                            }
                        }
                    }
                }
                z2dVar.d = i;
                if (i == 0) {
                    s(z2dVar);
                }
            }
        }
    }

    @Override
    public final void a(android.view.View r14, defpackage.k89 r15, boolean r16, boolean r17) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a3d.a(android.view.View, k89, boolean, boolean):void");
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
                a3d a3dVar = new a3d((byte) 10);
                a3dVar.b = new ArrayList((ArrayList) this.b);
                a3dVar.c = new ArrayList((ArrayList) this.c);
                a3dVar.d = (String) this.d;
                a3dVar.e = (String) this.e;
                return a3dVar;
            default:
                return super.clone();
        }
    }

    @Override
    public final void d() {
        hl.e3(new ue9((cv1) this.b, (Activity) this.c, (trb) this.d, (a77) this.e, (byte) 2), 200L);
    }

    public final void e(nq7 nq7Var) {
        ((ArrayList) this.b).add(nq7Var);
    }

    @Override
    public final void f() {
        hl.e3(new hm1((cv1) this.b, (a77) this.e, (byte) 8), 200L);
    }

    @Override
    public final Object mo8get() {
        switch (this.a) {
            case 5:
                return new jk4((mj4) ((h44) this.b).b, (uea) ((i09) this.c).mo8get(), (xx2) ((h44) this.d).b, (sea) ((i09) this.e).mo8get());
            default:
                return new nca((Executor) ((j09) this.b).mo8get(), (uv9) ((j09) this.c).mo8get(), (cn3) ((er9) this.d).mo8get(), (uv9) ((j09) this.e).mo8get());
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
        cv1Var.showDialog(new io8((e) cv1Var, 3, true));
    }

    @Override
    public final void j(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
        byte b = this.a;
    }

    public final jl0 k(orc orcVar) {
        jl0 jl0Var;
        bl0 bl0Var;
        ChatActivityEnterView chatActivityEnterView = ((wrc) this.e).b.a;
        int i = ChatActivityEnterView.X7;
        ha2 G0 = chatActivityEnterView.G0();
        ll0 ll0Var = chatActivityEnterView.K1;
        if (ll0Var != null && G0 != null && (jl0Var = G0.r) != null && (bl0Var = jl0Var.w) != null) {
            return ll0Var.c(orcVar, bl0Var, false);
        }
        return null;
    }

    public final void l(Canvas canvas, int i) {
        ArrayList arrayList = (ArrayList) this.d;
        canvas.clipRect(0, 0, i, hl.M(14.66f));
        RectF rectF = hl.P;
        float f2 = i;
        rectF.set(0.0f, 0.0f, f2, hl.M(14.66f));
        canvas.saveLayerAlpha(rectF, 255, 31);
        if (xd6.a0) {
            canvas.translate(f2, 0.0f);
        }
        int M = i - hl.M(25.0f);
        int i2 = 0;
        while (i2 < arrayList.size()) {
            bg3 bg3Var = (bg3) arrayList.get(i2);
            M = tn8.B(4.0f, bg3Var.g, M);
            if (M < 0) {
                break;
            }
            if (xd6.a0) {
                canvas.translate(-bg3Var.g, 0.0f);
                bg3Var.a(canvas);
                canvas.translate(-hl.M(4.0f), 0.0f);
            } else {
                bg3Var.a(canvas);
                canvas.translate(hl.M(4.0f) + bg3Var.g, 0.0f);
            }
            i2++;
        }
        if (i2 < arrayList.size()) {
            int size = arrayList.size() - i2;
            bg3 bg3Var2 = (bg3) this.e;
            if (bg3Var2 == null || bg3Var2.a != size) {
                ?? obj = new Object();
                obj.a = size;
                mob mobVar = new mob(jl9.j(size, "+"), 10.0f, hl.o());
                mobVar.q((ag3) this.b);
                obj.c = mobVar;
                int M2 = hl.M(9.32f);
                mob mobVar2 = obj.c;
                obj.g = M2 + ((int) mobVar2.c);
                mobVar2.h();
                int i3 = xrb.n8;
                obj.f = i3;
                obj.e = true;
                obj.d = xrb.w0(null, i3, false);
                this.e = obj;
                bg3Var2 = obj;
            }
            if (xd6.a0) {
                canvas.translate(-bg3Var2.g, 0.0f);
                ((bg3) this.e).a(canvas);
                canvas.translate(-hl.M(4.0f), 0.0f);
            } else {
                bg3Var2.a(canvas);
                canvas.translate(hl.M(4.0f) + ((bg3) this.e).g, 0.0f);
            }
        }
        canvas.restore();
    }

    @Override
    public final void n() {
        byte b = this.a;
    }

    public final void p(yq7 yq7Var) {
        Bundle bundle = new Bundle();
        if (!((ArrayList) this.b).isEmpty()) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(((ArrayList) this.b).size());
            ArrayList arrayList2 = (ArrayList) this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                nq7 nq7Var = (nq7) obj;
                IconCompat a = nq7Var.a();
                boolean z = nq7Var.d;
                Bundle bundle2 = nq7Var.a;
                Icon icon = null;
                if (a != null) {
                    icon = fue.a(a, null);
                }
                Notification.Action.Builder a2 = jr7.a(icon, nq7Var.h, nq7Var.i);
                Bundle bundle3 = new Bundle(bundle2);
                bundle3.putBoolean("android.support.allowGeneratedReplies", z);
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 24) {
                    kr7.a(a2, z);
                }
                if (i2 >= 31) {
                    lr7.a(a2, false);
                }
                ir7.a(a2, bundle3);
                id9[] id9VarArr = nq7Var.c;
                if (id9VarArr != null) {
                    for (RemoteInput remoteInput : id9.a(id9VarArr)) {
                        ir7.b(a2, remoteInput);
                    }
                }
                arrayList.add(ir7.c(a2));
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
        Bundle bundle4 = yq7Var.v;
        if (bundle4 == null) {
            bundle4 = new Bundle();
            yq7Var.v = bundle4;
        }
        bundle4.putBundle("android.wearable.EXTENSIONS", bundle);
    }

    @Override
    public final boolean q() {
        byte b = this.a;
        return false;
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
            ed4.g(e, true);
        }
        return TextUtils.join("", arrayList);
    }

    public final void s(z2d z2dVar) {
        if (((z2d) this.c) != z2dVar) {
            return;
        }
        x2d x2dVar = (x2d) this.d;
        if (x2dVar != null) {
            hl.r(x2dVar);
            this.d = null;
        }
        x2d x2dVar2 = (x2d) this.e;
        if (x2dVar2 != null) {
            hl.r(x2dVar2);
            this.e = null;
        }
        synchronized (e3d.y) {
            e3d e3dVar = e3d.A;
            if (e3dVar != null) {
                e3dVar.q();
                e3d.A = null;
            }
        }
        this.c = null;
        z2dVar.c.run(-1L);
        L();
    }

    public final float t() {
        l7 l7Var = ((wrc) this.e).Y;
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
                return ((yj3) this.e).toString();
            default:
                return super.toString();
        }
    }

    public final xv3 u() {
        ChatActivityEnterView chatActivityEnterView = ((wrc) this.e).b.a;
        long j = chatActivityEnterView.o7;
        xv3 xv3Var = null;
        if (j == 0) {
            return null;
        }
        if (chatActivityEnterView.Q6 != j) {
            chatActivityEnterView.Q6 = j;
            TLRPC.TL_availableEffect Z0 = ef7.s1(chatActivityEnterView.R).Z0(chatActivityEnterView.o7);
            if (Z0 != null) {
                xv3Var = bw3.g(Z0.emoticon);
            }
            chatActivityEnterView.R6 = xv3Var;
        }
        return chatActivityEnterView.R6;
    }

    public final boolean v(RectF rectF, boolean z) {
        char c;
        int[] iArr;
        int[] iArr2 = (int[]) this.c;
        int[] iArr3 = (int[]) this.b;
        wrc wrcVar = (wrc) this.e;
        if (wrcVar.L != null) {
            ChatActivityEnterView chatActivityEnterView = wrcVar.b.a;
            rqa rqaVar = chatActivityEnterView.b2;
            RectF rectF2 = chatActivityEnterView.G4;
            if (rqaVar != null && chatActivityEnterView.getWidth() > 0) {
                int[] iArr4 = new int[2];
                int[] iArr5 = new int[2];
                chatActivityEnterView.getLocationInWindow(iArr4);
                rqaVar.getLocationInWindow(iArr5);
                float f2 = iArr4[0] - iArr5[0];
                float f3 = iArr4[1] - iArr5[1];
                if (z) {
                    rectF.set(f2 + 0.0f, 0.0f, (f2 + chatActivityEnterView.getWidth()) - 0.0f, f3);
                    if (rectF.width() > hl.M(80.0f)) {
                        c = 0;
                    }
                } else {
                    c = 0;
                    float width = (chatActivityEnterView.getWidth() + f2) - hl.M(64.0f);
                    if (chatActivityEnterView.D2 != null && !rectF2.isEmpty() && chatActivityEnterView.D2.getVisibility() == 0) {
                        chatActivityEnterView.D2.getLocationInWindow(new int[2]);
                        width = ((iArr[0] - iArr5[0]) + rectF2.left) - hl.M(8.0f);
                    }
                    rectF.set(f2, 0.0f, width, f3);
                    if (rectF.width() <= hl.M(80.0f)) {
                        return false;
                    }
                }
                wrcVar.L.getLocationInWindow(iArr3);
                ((ViewGroup) this.d).getLocationInWindow(iArr2);
                rectF.offset(iArr2[c] - iArr3[c], iArr2[1] - iArr3[1]);
                return true;
            }
        }
        return false;
    }

    public final float w() {
        float f2;
        cv1 cv1Var = ((wrc) this.e).b.a.E3;
        if (cv1Var != null) {
            if (cv1Var.T8 != null) {
                return cv1Var.d9 * 0.2f;
            }
            float f3 = cv1Var.Z8;
            if (cv1Var.b9 != null) {
                f2 = cv1Var.c9;
            } else {
                f2 = 1.0f;
            }
            return f3 * f2;
        }
        return 0.0f;
    }

    public final float x() {
        wx1 wx1Var = ((wrc) this.e).b.a.F0;
        if (wx1Var != null) {
            return wx1Var.getTextSize();
        }
        return hl.M(18.0f);
    }

    public final boolean y() {
        cv1 cv1Var = ((wrc) this.e).b.a.E3;
        if (cv1Var != null && cv1Var.x()) {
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

    public a3d(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public a3d(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.a = b;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    public a3d(fy2 fy2Var, x83 x83Var, ki1 ki1Var) {
        this.a = (byte) 14;
        this.b = fy2Var;
        this.c = ki1Var;
        this.d = j0e.a(Integer.MAX_VALUE, null, 6);
        this.e = new pdd((byte) 7);
        ix5 ix5Var = (ix5) fy2Var.c().get(sh5.c);
        if (ix5Var != null) {
            ix5Var.invokeOnCompletion(new ol7(x83Var, this, (byte) 1));
        }
    }

    public a3d(byte b, boolean z) {
        this.a = b;
    }

    public a3d(ag3 ag3Var) {
        this.a = (byte) 4;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = null;
        this.b = ag3Var;
    }

    public a3d(byte b) {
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

    public a3d(Context context) {
        this.a = (byte) 2;
        this.b = context != null ? context.getApplicationContext() : null;
        this.d = cj7.b;
        if (context == null) {
            this.e = rz.f;
        }
    }

    public a3d(t73 t73Var, z73 z73Var, m18 m18Var) {
        this.a = (byte) 11;
        this.b = t73Var;
        this.c = z73Var;
        this.d = m18Var;
    }

    public a3d(ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 1;
        this.b = arrayList;
        this.d = new SparseBooleanArray();
        this.c = new npa(0);
        int size = arrayList.size();
        int i = Integer.MIN_VALUE;
        z08 z08Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            z08 z08Var2 = (z08) arrayList.get(i2);
            int i3 = z08Var2.e;
            if (i3 > i) {
                z08Var = z08Var2;
                i = i3;
            }
        }
        this.e = z08Var;
    }

    public a3d(String str) {
        this.a = (byte) 18;
        this.b = new ArrayList();
        this.d = new String[]{"|", "^", "&", ">>", "<<", "-", "+", "%", "/", "*"};
        this.e = new String[]{"|=", "^=", "&=", ">>=", "<<=", "-=", "+=", "%=", "/=", "*=", "="};
        this.c = str;
    }

    public a3d(yc9 yc9Var, nm7 nm7Var, wn4 wn4Var, nm7 nm7Var2) {
        Object obj;
        this.a = (byte) 9;
        if (yc9Var != null) {
            obj = sq5.q(yc9Var);
        } else {
            qq5 qq5Var = sq5.b;
            obj = yc9.e;
        }
        this.b = obj;
        this.c = nm7Var;
        this.d = wn4Var;
        this.e = nm7Var2;
    }

    public a3d(wrc wrcVar, ViewGroup viewGroup) {
        this.a = (byte) 17;
        this.e = wrcVar;
        this.d = viewGroup;
        this.b = new int[2];
        this.c = new int[2];
    }

    private final void m(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }

    private final void o(Canvas canvas, RectF rectF, float f2, float f3, float f4, int i, boolean z) {
    }
}
