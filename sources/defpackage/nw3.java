package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.session.MediaController;
import android.net.Uri;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.a;
import android.support.v4.media.session.c;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import j$.util.DesugarCollections;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PremiumPreviewFragment;
public final class nw3 implements ib9, l48, to4, m12, v86, rta, m25, b45, gk0 {
    public final byte a;
    public Object b;
    public Object c;

    public nw3(EditText editText) {
        this.a = (byte) 1;
        this.b = editText;
        b14 b14Var = new b14(editText);
        this.c = b14Var;
        editText.addTextChangedListener(b14Var);
        if (qz3.b == null) {
            synchronized (qz3.a) {
                if (qz3.b == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        qz3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, qz3.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    qz3.b = factory;
                }
            }
        }
        editText.setEditableFactory(qz3.b);
    }

    public static boolean Q(defpackage.rz3 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nw3.Q(rz3, android.text.Editable, int, int, boolean):boolean");
    }

    public static xk2 n(xk2 xk2Var, List list) {
        xk2Var.getClass();
        Map map = xk2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new xk2(hashMap);
    }

    public static boolean p(Editable editable, KeyEvent keyEvent, boolean z) {
        wef[] wefVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (wefVarArr = (wef[]) editable.getSpans(selectionStart, selectionEnd, wef.class)) != null && wefVarArr.length > 0) {
                for (wef wefVar : wefVarArr) {
                    int spanStart = editable.getSpanStart(wefVar);
                    int spanEnd = editable.getSpanEnd(wefVar);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void B(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.B(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    @Override
    public final EGLSurface C(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return wng.i(eGLContext, eGLDisplay);
    }

    public final void D(mr4 mr4Var, boolean z) {
        os4 os4Var = (os4) this.b;
        Context context = os4Var.w.b;
        mr4 mr4Var2 = os4Var.y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.D(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    public final void E(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.E(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    public final void F(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.F(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    public final void G(mr4 mr4Var, Bundle bundle, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.G(mr4Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    @Override
    public final boolean G1() {
        System.currentTimeMillis();
        return true;
    }

    public final void H(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.H(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    public final void I(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.I(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    public final void J(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.J(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    public final void K(String str, PrintWriter printWriter) {
        boolean z;
        ee6 ee6Var = (ee6) this.c;
        if (ee6Var.b.c > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            String concat = str.concat("    ");
            int i = 0;
            while (true) {
                pra praVar = ee6Var.b;
                if (i < praVar.c) {
                    de6 de6Var = (de6) praVar.b[i];
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(ee6Var.b.a[i]);
                    printWriter.print(": ");
                    printWriter.println(de6Var.toString());
                    printWriter.print(concat);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mArgs=");
                    Object obj = null;
                    printWriter.println((Object) null);
                    printWriter.print(concat);
                    printWriter.print("mLoader=");
                    printWriter.println(de6Var.l);
                    qhg qhgVar = de6Var.l;
                    String concat2 = concat.concat("  ");
                    qhgVar.getClass();
                    printWriter.print(concat2);
                    printWriter.print("mId=");
                    printWriter.print(0);
                    printWriter.print(" mListener=");
                    printWriter.println(qhgVar.a);
                    if (qhgVar.b || qhgVar.e) {
                        printWriter.print(concat2);
                        printWriter.print("mStarted=");
                        printWriter.print(qhgVar.b);
                        printWriter.print(" mContentChanged=");
                        printWriter.print(qhgVar.e);
                        printWriter.print(" mProcessingChange=");
                        printWriter.println(false);
                    }
                    if (qhgVar.c || qhgVar.d) {
                        printWriter.print(concat2);
                        printWriter.print("mAbandoned=");
                        printWriter.print(qhgVar.c);
                        printWriter.print(" mReset=");
                        printWriter.println(qhgVar.d);
                    }
                    if (qhgVar.g != null) {
                        printWriter.print(concat2);
                        printWriter.print("mTask=");
                        printWriter.print(qhgVar.g);
                        printWriter.print(" waiting=");
                        qhgVar.g.getClass();
                        printWriter.println(false);
                    }
                    if (qhgVar.h != null) {
                        printWriter.print(concat2);
                        printWriter.print("mCancellingTask=");
                        printWriter.print(qhgVar.h);
                        printWriter.print(" waiting=");
                        qhgVar.h.getClass();
                        printWriter.println(false);
                    }
                    if (de6Var.n != null) {
                        printWriter.print(concat);
                        printWriter.print("mCallbacks=");
                        printWriter.println(de6Var.n);
                        t41 t41Var = de6Var.n;
                        String concat3 = concat.concat("  ");
                        t41Var.getClass();
                        printWriter.print(concat3);
                        printWriter.print("mDeliveredData=");
                        printWriter.println(t41Var.b);
                    }
                    printWriter.print(concat);
                    printWriter.print("mData=");
                    qhg qhgVar2 = de6Var.l;
                    Object obj2 = de6Var.e;
                    if (obj2 != hn7.k) {
                        obj = obj2;
                    }
                    qhgVar2.getClass();
                    StringBuilder sb = new StringBuilder(64);
                    if (obj == null) {
                        sb.append("null");
                    } else {
                        Class<?> cls = obj.getClass();
                        sb.append(cls.getSimpleName());
                        sb.append("{");
                        sb.append(Integer.toHexString(System.identityHashCode(cls)));
                        sb.append("}");
                    }
                    printWriter.println(sb.toString());
                    printWriter.print(concat);
                    printWriter.print("mStarted=");
                    if (de6Var.c > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    printWriter.println(z);
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final com.google.android.datatransport.cct.CctBackendFactory L(java.lang.String r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nw3.L(java.lang.String):com.google.android.datatransport.cct.CctBackendFactory");
    }

    @Override
    public final void M(EGLDisplay eGLDisplay) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext != null) {
            wng.k(eGLContext, eGLDisplay);
        }
    }

    public final File N() {
        if (((File) this.b) == null) {
            synchronized (this) {
                if (((File) this.b) == null) {
                    String str = "PersistedInstallation." + ((rk4) this.c).d() + ".json";
                    rk4 rk4Var = (rk4) this.c;
                    rk4Var.a();
                    File file = new File(rk4Var.a.getNoBackupFilesDir(), str);
                    this.b = file;
                    if (file.exists()) {
                        return (File) this.b;
                    }
                    rk4 rk4Var2 = (rk4) this.c;
                    rk4Var2.a();
                    File file2 = new File(rk4Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.b)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.b;
    }

    public final synchronized Map O() {
        Map map;
        map = (Map) this.c;
        if (map == null) {
            map = DesugarCollections.unmodifiableMap(new HashMap((HashMap) this.b));
            this.c = map;
        }
        return map;
    }

    public final ss6 P() {
        MediaController.TransportControls transportControls = ((a) this.b).a.getTransportControls();
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            return new c(transportControls);
        }
        if (i >= 24) {
            return new c(transportControls);
        }
        return new c(transportControls);
    }

    public final boolean R(CharSequence charSequence, int i, int i2, vz3 vz3Var) {
        byte b;
        if (vz3Var.c == 0) {
            gc3 gc3Var = (gc3) this.c;
            lj7 b2 = vz3Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            gc3Var.getClass();
            ThreadLocal threadLocal = gc3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = gc3Var.a;
            String sb2 = sb.toString();
            int i3 = j18.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            vz3Var.c = b;
        }
        if (vz3Var.c != 2) {
            return false;
        }
        return true;
    }

    public final void S(fc0 fc0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", fc0Var.a);
            jSONObject.put("Status", qp8.F(fc0Var.b));
            jSONObject.put("AuthToken", fc0Var.c);
            jSONObject.put("RefreshToken", fc0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", fc0Var.f);
            jSONObject.put("ExpiresInSecs", fc0Var.e);
            jSONObject.put("FisError", fc0Var.g);
            rk4 rk4Var = (rk4) this.c;
            rk4Var.a();
            File createTempFile = File.createTempFile("PersistedInstallation", "tmp", rk4Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(createTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (!createTempFile.renameTo(N())) {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final void T(boolean z) {
        l57 l57Var = (l57) this.c;
        d57 d57Var = l57Var.f;
        boolean z2 = false;
        if (l57Var.getNeededLayoutManager() != l57Var.getCurrentLayoutManager() && l57Var.a()) {
            if (d57Var.Q0 > 0) {
                l57Var.S = true;
                l57Var.o(false);
                return;
            }
            l57Var.b.setLayoutManager(l57Var.getNeededLayoutManager());
        }
        if (z && !l57Var.a()) {
            z = false;
        }
        if (!z || d57Var.K() > 0) {
            z2 = z;
        }
        l57Var.o(z2);
    }

    public final void U(boolean z) {
        ((l57) this.c).l(z);
    }

    public final void W(String str, String str2) {
        boolean equals = "PHONE_VERIFICATION_NEEDED".equals(str);
        x68 x68Var = (x68) ((uv5) this.c).b;
        if (equals) {
            x68Var.Z1(true, str2, (sr7) this.b, this, x68Var.F1);
        } else {
            x68Var.Y1(true, false);
        }
    }

    public final void X() {
        long j;
        l57 l57Var = (l57) this.c;
        pt6 pt6Var = l57Var.O;
        if (l57Var.b.getLayoutManager() != l57Var.d && l57Var.N) {
            pm.r(pt6Var);
            if (((e) this.b).getFragmentBeginToShow()) {
                j = 0;
            } else {
                j = 100;
            }
            pm.i3(pt6Var, j);
        }
    }

    public final void Y(xk2 xk2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!n(xk2Var, list).equals(n((xk2) this.c, list))) {
                    throw null;
                }
            } else {
                v8f.e();
                return;
            }
        }
        this.c = xk2Var;
    }

    @Override
    public final boolean Z() {
        return false;
    }

    public final fc0 a0() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(N());
            while (true) {
                int read = fileInputStream.read(bArr, 0, 16384);
                if (read < 0) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String optString = jSONObject.optString("Fid", null);
        int optInt = jSONObject.optInt("Status", 0);
        String optString2 = jSONObject.optString("AuthToken", null);
        String optString3 = jSONObject.optString("RefreshToken", null);
        long optLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long optLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String optString4 = jSONObject.optString("FisError", null);
        int i = fc0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i2 = qp8.G(5)[optInt];
        if (i2 != 0) {
            byte b2 = (byte) (((byte) (b | 2)) | 1);
            if (b2 == 3 && i2 != 0) {
                return new fc0(optString, i2, optString2, optString3, optLong2, optLong, optString4);
            }
            StringBuilder sb = new StringBuilder();
            if (i2 == 0) {
                sb.append(" registrationStatus");
            }
            if ((b2 & 1) == 0) {
                sb.append(" expiresInSecs");
            }
            if ((b2 & 2) == 0) {
                sb.append(" tokenCreationEpochInSecs");
            }
            une.b(os2.o("Missing required properties:", sb));
            return null;
        }
        scg.i("Null registrationStatus");
        return null;
    }

    @Override
    public final fk0 b(ec3 ec3Var, long j) {
        long j2 = ec3Var.d;
        int min = (int) Math.min(20000L, ec3Var.c - j2);
        h48 h48Var = (h48) this.c;
        h48Var.K(min);
        ec3Var.f(h48Var.a, 0, min, false);
        int i = -1;
        int i2 = -1;
        long j3 = -9223372036854775807L;
        while (h48Var.a() >= 4) {
            if (jm4.b(h48Var.b, h48Var.a) != 442) {
                h48Var.O(1);
            } else {
                h48Var.O(4);
                long c = o29.c(h48Var);
                if (c != -9223372036854775807L) {
                    long b = ((yze) this.b).b(c);
                    if (b > j) {
                        if (j3 == -9223372036854775807L) {
                            return new fk0(b, -1, j2);
                        }
                        return new fk0(-9223372036854775807L, 0, j2 + i2);
                    }
                    int i3 = ((b + 100000) > j ? 1 : ((b + 100000) == j ? 0 : -1));
                    int i4 = h48Var.b;
                    if (i3 > 0) {
                        return new fk0(-9223372036854775807L, 0, j2 + i4);
                    }
                    i2 = i4;
                    j3 = b;
                }
                int i5 = h48Var.c;
                if (h48Var.a() < 10) {
                    h48Var.N(i5);
                } else {
                    h48Var.O(9);
                    int A = h48Var.A() & 7;
                    if (h48Var.a() < A) {
                        h48Var.N(i5);
                    } else {
                        h48Var.O(A);
                        if (h48Var.a() < 4) {
                            h48Var.N(i5);
                        } else {
                            if (jm4.b(h48Var.b, h48Var.a) == 443) {
                                h48Var.O(4);
                                int H = h48Var.H();
                                if (h48Var.a() < H) {
                                    h48Var.N(i5);
                                } else {
                                    h48Var.O(H);
                                }
                            }
                            while (true) {
                                if (h48Var.a() < 4) {
                                    break;
                                }
                                int b2 = jm4.b(h48Var.b, h48Var.a);
                                if (b2 == 442 || b2 == 441 || (b2 >>> 8) != 1) {
                                    break;
                                }
                                h48Var.O(4);
                                if (h48Var.a() < 2) {
                                    h48Var.N(i5);
                                    break;
                                }
                                h48Var.N(Math.min(h48Var.c, h48Var.b + h48Var.H()));
                            }
                        }
                    }
                }
                i = h48Var.b;
            }
        }
        if (j3 != -9223372036854775807L) {
            return new fk0(j3, -2, j2 + i);
        }
        return fk0.d;
    }

    public final void b0(ny6 ny6Var) {
        if (ny6Var != null) {
            if (!((Set) this.c).add(ny6Var)) {
                Log.w("MediaControllerCompat", "the callback has already been registered");
                return;
            }
            Handler handler = new Handler();
            ny6Var.f(handler);
            a aVar = (a) this.b;
            aVar.a.registerCallback(ny6Var.a, handler);
            synchronized (aVar.b) {
                if (aVar.e.a() != null) {
                    ns6 ns6Var = new ns6(ny6Var);
                    aVar.d.put(ny6Var, ns6Var);
                    ny6Var.c = ns6Var;
                    try {
                        aVar.e.a().F(ns6Var);
                        ny6Var.e(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                } else {
                    ny6Var.c = null;
                    aVar.c.add(ny6Var);
                }
            }
            return;
        }
        qf6.j("callback must not be null");
    }

    @Override
    public final void c() {
        byte[] bArr = pjf.b;
        ((h48) this.c).L(bArr.length, bArr);
    }

    public final void c0(int i) {
        try {
            mjh mjhVar = (mjh) this.b;
            Parcel R = mjhVar.R();
            R.writeInt(i);
            mjhVar.V(R, 16);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void d0(ny6 ny6Var) {
        if (ny6Var != null) {
            if (!((Set) this.c).remove(ny6Var)) {
                Log.w("MediaControllerCompat", "the callback has never been registered");
                return;
            }
            try {
                ((a) this.b).b(ny6Var);
                return;
            } finally {
                ny6Var.f(null);
            }
        }
        qf6.j("callback must not be null");
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        Rect rect = (Rect) this.b;
        rw3 rw3Var = (rw3) this.c;
        if (rw3Var.getParentActivity() != null && (view instanceof tg5)) {
            ((ImageView) view.getTag(2131296587)).getHitRect(rect);
            if (!rect.contains((int) f, (int) f2)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(rw3Var.getParentActivity());
                alertDialog$Builder.e(new CharSequence[]{rf6.M0(2131751521, null)}, new mw3(this, i, (byte) 0));
                rw3Var.showDialog(alertDialog$Builder.a);
                return true;
            }
        }
        return false;
    }

    @Override
    public final void f(float f, float f2, float f3, float f4, Canvas canvas) {
        Paint paint = (Paint) this.b;
        PremiumPreviewFragment premiumPreviewFragment = (PremiumPreviewFragment) this.c;
        jq8 jq8Var = premiumPreviewFragment.q0;
        if (premiumPreviewFragment.l0) {
            paint.setColor(premiumPreviewFragment.getThemedColor(ave.U6));
            canvas.drawRect(f, f2, f3, f4, paint);
            return;
        }
        jq8Var.d(0, (-premiumPreviewFragment.h0.getMeasuredWidth()) * 0.1f * premiumPreviewFragment.f0, 0, premiumPreviewFragment.h0.getMeasuredWidth(), 0.0f, premiumPreviewFragment.h0.getMeasuredHeight());
        canvas.drawRect(f, f2, f3, f4, jq8Var.f);
    }

    @Override
    public final void i() {
        ((zn6) ((st) this.c).e).r0();
    }

    public final void j(Object obj, String str) {
        int length = str.length();
        String valueOf = String.valueOf(obj);
        ((ArrayList) this.b).add(zo6.q(str, "=", valueOf, new StringBuilder(length + 1 + valueOf.length())));
    }

    @Override
    public final Object k(Uri uri, x73 x73Var) {
        ri4 ri4Var = (ri4) ((l48) this.b).k(uri, x73Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (ri4) ri4Var.a(list);
        }
        return ri4Var;
    }

    @Override
    public final void l() {
        zn6 zn6Var = (zn6) ((st) this.c).e;
        zn6Var.p0 = new qw5(((w86) this.b).getContext(), zn6Var.e, zn6Var.d, zn6Var.o0, zn6Var, zn6Var.n, true, zn6Var.h);
        zn6Var.p0.show();
    }

    @Override
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = (s12) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = s12Var.s1.getSelectedPhotos();
            if (!selectedPhotos.isEmpty()) {
                ds6 ds6Var = (ds6) selectedPhotos.values().iterator().next();
                String str = ds6Var.h;
                if (str == null) {
                    str = ds6Var.I;
                }
                j26 j26Var = (j26) this.c;
                j26Var.U(j26Var.X(str, true));
                s12Var.dismiss();
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override
    public final EGLContext m(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext eGLContext = (EGLContext) this.c;
        if (eGLContext == null) {
            EGLContext m = ((uh2) this.b).m(eGLDisplay, i, iArr);
            this.c = m;
            return m;
        }
        return eGLContext;
    }

    @Override
    public final java.lang.Object o(defpackage.uo4 r10, defpackage.hx2 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nw3.o(uo4, hx2):java.lang.Object");
    }

    @Override
    public final EGLSurface q(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        return ((uh2) this.b).q(eGLDisplay, obj, i, z);
    }

    @Override
    public final StackTraceElement[] r(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        rta[] rtaVarArr = (rta[]) this.b;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            rta rtaVar = rtaVarArr[i];
            if (stackTraceElementArr2.length <= 1024) {
                break;
            }
            stackTraceElementArr2 = rtaVar.r(stackTraceElementArr);
        }
        if (stackTraceElementArr2.length > 1024) {
            return ((rfi) this.c).r(stackTraceElementArr2);
        }
        return stackTraceElementArr2;
    }

    public final void t(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.t(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 14:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((w66) this.b).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            case 23:
                StringBuilder sb2 = new StringBuilder(100);
                sb2.append(this.c.getClass().getSimpleName());
                sb2.append('{');
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb2.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb2.append(", ");
                    }
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public final void u(mr4 mr4Var, boolean z) {
        os4 os4Var = (os4) this.b;
        Context context = os4Var.w.b;
        mr4 mr4Var2 = os4Var.y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.u(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    public final void v(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.v(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    public final void w(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.w(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    @Override
    public final void x(o1 o1Var) {
        o1Var.run();
    }

    public final void y(mr4 mr4Var, boolean z) {
        mr4 mr4Var2 = ((os4) this.b).y;
        if (mr4Var2 != null) {
            mr4Var2.p().o.y(mr4Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.c).iterator();
        if (it.hasNext()) {
            if (it.next() == null) {
                if (z) {
                    throw null;
                }
                throw null;
            }
            v8f.e();
        }
    }

    @Override
    public final t25 z(int i, int i2, int i3) {
        return ((uh2) this.b).z(i, i2, i3);
    }

    @Override
    public final void A0() {
    }

    @Override
    public final void a() {
    }

    @Override
    public final void g() {
    }

    @Override
    public final void n0() {
    }

    @Override
    public final void s() {
    }

    @Override
    public final void I0(Object obj) {
    }

    @Override
    public final void V(s8d s8dVar) {
    }

    @Override
    public final void h(float f) {
    }

    public nw3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public nw3(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public nw3(Object obj) {
        this.a = (byte) 23;
        this.c = obj;
        this.b = new ArrayList();
    }

    public nw3(mjh mjhVar) {
        this.a = (byte) 10;
        z6i.h(mjhVar);
        this.b = mjhVar;
    }

    public nw3(os4 os4Var) {
        this.a = (byte) 9;
        this.b = os4Var;
        this.c = new CopyOnWriteArrayList();
    }

    public nw3(rta[] rtaVarArr) {
        this.a = (byte) 20;
        this.b = rtaVarArr;
        this.c = new Object();
    }

    public nw3(w66 w66Var, rqf rqfVar) {
        this.a = (byte) 14;
        this.b = w66Var;
        this.c = (ee6) new w6b(rqfVar, ee6.d).b(ee6.class);
    }

    public nw3(yze yzeVar) {
        this.a = (byte) 29;
        this.b = yzeVar;
        this.c = new h48();
    }

    public nw3(w18 w18Var) {
        this.a = (byte) 24;
        this.b = w18Var;
    }

    public nw3(rk4 rk4Var) {
        this.a = (byte) 27;
        this.c = rk4Var;
    }

    public nw3(sca scaVar, bj5 bj5Var, gc3 gc3Var) {
        this.a = (byte) 2;
        this.b = scaVar;
        this.c = gc3Var;
    }

    public nw3(Context context, MediaSessionCompat$Token mediaSessionCompat$Token) {
        this.a = (byte) 16;
        if (mediaSessionCompat$Token != null) {
            this.c = DesugarCollections.synchronizedSet(new HashSet());
            if (Build.VERSION.SDK_INT >= 29) {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            } else {
                this.b = new a(context, mediaSessionCompat$Token);
                return;
            }
        }
        qf6.j("sessionToken must not be null");
        throw null;
    }

    public nw3(Object obj, byte b) {
        this.a = b;
        this.c = null;
        this.b = obj;
    }

    public nw3(wd9 wd9Var, int[] iArr) {
        this.a = (byte) 22;
        this.b = vr5.q(wd9Var);
        this.c = iArr;
    }

    public nw3(PremiumPreviewFragment premiumPreviewFragment) {
        this.a = (byte) 28;
        this.c = premiumPreviewFragment;
        this.b = new Paint();
    }

    public nw3(rw3 rw3Var) {
        this.a = (byte) 0;
        this.c = rw3Var;
        this.b = new Rect();
    }

    public nw3(byte b) {
        this.a = b;
        switch (b) {
            case 11:
                this.b = new HashMap();
                return;
            case 21:
                this.b = new uh2((byte) 27);
                return;
            case 26:
                return;
            default:
                this.b = new HashMap();
                this.c = xk2.b;
                return;
        }
    }

    @Override
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
