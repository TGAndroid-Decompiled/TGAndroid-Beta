package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class s8d implements pt3 {
    public static boolean v0;
    public static final HashMap w0 = new HashMap();
    public volatile char H;
    public volatile byte I;
    public volatile boolean J;
    public qt3 K;
    public di2 L;
    public String N;
    public String[] P;
    public boolean Q;
    public j8d R;
    public long U;
    public long V;
    public final Context a;
    public boolean a0;
    public final c b;
    public qt3 b0;
    public es3 d;
    public l2c e;
    public n7 e0;
    public qt3 f;
    public int f0;
    public int g0;
    public v8d h;
    public float h0;
    public int j0;
    public String m0;
    public int n0;
    public String o0;
    public boolean p0;
    public boolean q0;
    public long r;
    public long s;
    public String t0;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public byte c = 0;
    public String n = "";
    public final k8d M = new k8d(this, (byte) 0);
    public final n8d O = new n8d(this, (byte) 0);
    public final ArrayList S = new ArrayList();
    public final ArrayList T = new ArrayList();
    public float W = 0.0f;
    public float X = 1.0f;
    public float Y = 0.0f;
    public float Z = 1.0f;
    public final float[] c0 = new float[3];
    public final n8d d0 = new n8d(this, (byte) 1);
    public String i0 = "";
    public final int[] k0 = new int[2];
    public final int[] l0 = new int[2];
    public final k8d r0 = new k8d(this, (byte) 1);
    public final n8d s0 = new n8d(this, (byte) 2);
    public final k8d u0 = new k8d(this, (byte) 2);

    public s8d(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public static String A(String str) {
        StringBuilder sb = new StringBuilder(str.length());
        int i = 0;
        while (i < str.length()) {
            int codePointAt = str.codePointAt(i);
            if (Character.isLetterOrDigit(codePointAt)) {
                sb.appendCodePoint(Character.toLowerCase(codePointAt));
            }
            i += Character.charCount(codePointAt);
        }
        if (sb.length() == 0) {
            return str;
        }
        return sb.toString();
    }

    public static ArrayList z(String[] strArr, boolean z, yvc yvcVar) {
        String[] strArr2;
        yvc yvcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            yr3 Z = DictationAsr.Z(str);
            if (Z != null) {
                strArr2 = Z.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                yvcVar2 = yvcVar;
            } else {
                String A0 = DictationAsr.A0(Z, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(ns3.R(strArr3[i4]));
                    if (!z && DictationAsr.G(str) && strArr3[i4].equals(A0)) {
                        i3 = i4;
                    }
                }
                yvcVar2 = yvcVar;
                arrayList.add(new o8d(ns3.S(A0), arrayList2, i3, new ps2(str, strArr3, yvcVar2, i2, (byte) 8)));
            }
            yvcVar = yvcVar2;
            i = i2;
        }
        return arrayList;
    }

    public final ArrayList a() {
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        ArrayList arrayList2 = this.T;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    public final void b() {
        String v02 = DictationAsr.v0();
        if (v02 != null) {
            String L = ns3.L(v02);
            v8d v8dVar = this.h;
            if (v8dVar != null) {
                v8dVar.setLanguage(L);
            }
            j8d j8dVar = this.R;
            if (j8dVar != null && this.Q) {
                this.t0 = L;
                j8dVar.setLanguage(L);
            }
        }
    }

    public final void c() {
        ArrayList arrayList = this.S;
        ArrayList arrayList2 = this.T;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    public final boolean[] d(ArrayList arrayList, float f, float f2) {
        long max;
        boolean z;
        boolean[] zArr = new boolean[arrayList.size()];
        if (this.c == 4) {
            long j = this.V;
            if (j > 0 && (f > 0.001f || f2 < 0.999f)) {
                float f3 = (float) j;
                long j2 = f * f3;
                long j3 = f2 * f3;
                int i = 0;
                long j4 = 0;
                while (i < arrayList.size()) {
                    long j5 = ((r8d) arrayList.get(i)).b;
                    if (((r8d) arrayList.get(i)).c >= 0) {
                        max = ((r8d) arrayList.get(i)).c;
                    } else {
                        max = Math.max(j4, j5 - 900);
                    }
                    long j6 = (max + j5) / 2;
                    if (j6 >= j2 && j6 <= j3) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zArr[i] = z;
                    i++;
                    j4 = j5;
                }
            }
        }
        return zArr;
    }

    @Override
    public final void e(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = wz8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            pj4.b(p.toString());
            this.f = null;
            if (bpf.a == this) {
                bpf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            v8d v8dVar = this.h;
            if (isEmpty) {
                if (v8dVar != null) {
                    v8dVar.m();
                }
            } else if (v8dVar != null) {
                v8dVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    @Override
    public final void g(float f) {
        if (this.c == 2) {
            if (this.Q) {
                j8d j8dVar = this.R;
                if (j8dVar != null) {
                    j8dVar.setLevel(f);
                    return;
                }
                return;
            }
            v8d v8dVar = this.h;
            if (v8dVar != null) {
                v8dVar.setLevel(f);
            }
        }
    }

    public final void h(boolean z) {
        cm.r(this.M);
        di2 di2Var = this.L;
        qt3 qt3Var = this.K;
        this.L = null;
        this.K = null;
        if (di2Var == null) {
            return;
        }
        if (z && qt3Var != null) {
            pj4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            qt3Var.c();
        }
        c();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            r8d r8dVar = (r8d) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(r8dVar.a);
        }
        di2Var.a(o(0L, -1L, sb.toString()));
    }

    @Override
    public final void i(String str) {
        m(-1, str);
    }

    public final void j(String str, boolean z) {
        boolean z2;
        v8d v8dVar;
        j8d j8dVar;
        j8d j8dVar2;
        String str2;
        String str3;
        byte b = this.c;
        if (b != 0 || this.h != null || this.R != null) {
            if (this.Q && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.Q && this.c != 0 && !z2) {
                w0.remove(t());
            }
            if (this.c != 0) {
                StringBuilder p = wz8.p("VoiceLive: dispose (", str, ") state=");
                byte b2 = this.c;
                if (b2 == 2) {
                    str3 = "live";
                } else if (b2 == 3) {
                    str3 = "review";
                } else if (b2 == 4) {
                    str3 = "paused";
                } else {
                    str3 = "buffering";
                }
                p.append(str3);
                p.append(" chars=");
                p.append(this.n.length());
                p.append(" chunks=");
                y40.q(this.y, p);
            }
            this.c = (byte) 0;
            this.N = null;
            cm.r(this.d0);
            qt3 qt3Var = this.b0;
            if (qt3Var != null) {
                qt3Var.c();
                this.b0 = null;
            }
            k(true);
            if (z2) {
                if (this.b0 == null) {
                    c();
                }
                p8d p8dVar = new p8d();
                ArrayList arrayList = p8dVar.a;
                ArrayList arrayList2 = this.S;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    r8d r8dVar = (r8d) obj;
                    r8d r8dVar2 = new r8d(r8dVar.a, r8dVar.b);
                    r8dVar2.c = r8dVar.c;
                    arrayList.add(r8dVar2);
                }
                ArrayList arrayList3 = this.T;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    r8d r8dVar3 = (r8d) obj2;
                    r8d r8dVar4 = new r8d(r8dVar3.a, r8dVar3.b);
                    r8dVar4.c = r8dVar3.c;
                    arrayList.add(r8dVar4);
                }
                p8dVar.b = this.V;
                p8dVar.c = this.W;
                p8dVar.d = this.X;
                p8dVar.e = this.m0;
                p8dVar.g = this.n0;
                p8dVar.f = this.o0;
                p8dVar.h = this.p0;
                p8dVar.i = this.t0;
                w0.put(t(), p8dVar);
                StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
                sb.append(arrayList.size());
                sb.append(" words");
                if (this.m0 != null) {
                    str2 = ", styled / edited";
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(")");
                pj4.b(sb.toString());
            }
            this.m0 = null;
            this.o0 = null;
            this.q0 = false;
            if (!z || (j8dVar2 = this.R) == null || !j8dVar2.T) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (j8dVar = this.R) != null && j8dVar.T) {
                j8dVar.T = false;
                j8dVar.h0 = -1;
                j8dVar.invalidate();
            }
            cm.r(this.O);
            DictationAsr.i0(this.u0);
            cm.r(this.s0);
            cm.r(this.r0);
            if (bpf.a == this) {
                bpf.a = null;
            }
            qt3 qt3Var2 = this.f;
            if (qt3Var2 != null) {
                qt3Var2.c();
                this.f = null;
            }
            es3 es3Var = this.d;
            if (es3Var != null) {
                es3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (v8dVar = this.h) != null) {
                v8dVar.m();
            }
        }
    }

    public final void k(boolean z) {
        String obj;
        n7 n7Var = this.e0;
        if (n7Var == null) {
            return;
        }
        this.e0 = null;
        if (n7Var.getText() == null) {
            obj = this.n;
        } else {
            obj = n7Var.getText().toString();
        }
        this.n = obj;
        this.m0 = obj.trim();
        this.n0 = a().size();
        if (z && this.R != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.R.E(arrayList, null, false);
        }
        if (n7Var.hasFocus()) {
            cm.w1(n7Var);
        }
        cm.E2(n7Var);
    }

    public final void l(Object obj) {
        String str;
        if (obj != null && !this.q0 && this.R != null) {
            boolean z = false;
            if (this.e0 != null) {
                k(false);
            }
            String str2 = this.o0;
            if (str2 == null) {
                str2 = this.n.trim();
                this.o0 = str2;
                if (this.m0 != null) {
                    z = true;
                }
                this.p0 = z;
            }
            if (!str2.isEmpty()) {
                this.q0 = true;
                this.R.setBusy(true);
                StringBuilder sb = new StringBuilder("VoiceLive: field: style ");
                c cVar = this.b;
                cVar.getClass();
                if (obj instanceof jr3) {
                    str = ((jr3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                pj4.b(sb.toString());
                cVar.f(obj, str2, new y44(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    @Override
    public final void m(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            v8d v8dVar = this.h;
            if (v8dVar != null) {
                v8dVar.t(i, str);
            }
        }
    }

    @Override
    public final void n(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = ns3.L(str);
        }
        v8d v8dVar = this.h;
        if (v8dVar != null && this.c == 2) {
            v8dVar.setLanguage(L);
        }
        j8d j8dVar = this.R;
        if (j8dVar != null && this.Q && this.c == 2) {
            this.t0 = L;
            j8dVar.setLanguage(L);
        }
    }

    public final q8d o(long j, long j2, String str) {
        String trim;
        int length;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        String str2 = trim;
        int[] iArr = null;
        if (str2.isEmpty() || str2.length() > 8192) {
            return null;
        }
        try {
            iArr = w(Math.max(0L, j), j2, str2);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("VoiceLive: field: the voice goes with its text (");
        sb.append(str2.length());
        sb.append(" chars, ");
        if (iArr == null) {
            length = 0;
        } else {
            length = iArr.length / 2;
        }
        sb.append(length);
        sb.append(" timestamps)");
        pj4.b(sb.toString());
        return new q8d(str2, iArr);
    }

    public final void p(int i, ByteBuffer byteBuffer) {
        es3 es3Var = this.d;
        l2c l2cVar = this.e;
        if (es3Var != null && l2cVar != null) {
            this.H = (char) 48000;
            this.I = (byte) 2;
            this.y++;
            this.w += i;
            int c = l2cVar.c(i, byteBuffer);
            if (l2cVar.b <= 0) {
                if (!this.J) {
                    this.J = true;
                    pj4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) l2cVar.g;
                if (c > 0) {
                    synchronized (es3Var.a) {
                        if (es3Var.d) {
                            return;
                        }
                        es3Var.a(c, bArr);
                        int i2 = c / 2;
                        for (int i3 = 0; i3 < i2; i3++) {
                            int i4 = i3 << 1;
                            double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                            es3Var.h = (d * d) + es3Var.h;
                        }
                        int i5 = es3Var.i + i2;
                        es3Var.i = i5;
                        if (i5 >= 1600) {
                            double sqrt = Math.sqrt(es3Var.h / Math.max(1, i5));
                            es3Var.h = 0.0d;
                            es3Var.i = 0;
                            lt3 lt3Var = es3Var.g;
                            if (lt3Var != null) {
                                lt3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void q(qt3 qt3Var, String str, int i) {
        if (qt3Var != null && qt3Var == this.K) {
            y(qt3Var, str);
        } else if (qt3Var == this.f || qt3Var == this.b0) {
            if (!this.Q) {
                m(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            y(qt3Var, str);
            r();
        }
    }

    public final void r() {
        int i;
        ArrayList a = a();
        n7 n7Var = this.e0;
        int i2 = 0;
        if (n7Var != null) {
            Editable text = n7Var.getText();
            if (text != null) {
                int i3 = this.g0;
                String str = "";
                if (i3 < 0 || this.i0.length() + i3 != text.length() || !text.toString().substring(this.g0).equals(this.i0)) {
                    this.f0 = Math.min(this.j0, a.size());
                    this.g0 = text.length();
                    this.i0 = "";
                }
                if (this.f0 > a.size()) {
                    this.f0 = a.size();
                }
                this.j0 = a.size();
                StringBuilder sb = new StringBuilder();
                for (int i4 = this.f0; i4 < a.size(); i4++) {
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(((r8d) a.get(i4)).a);
                }
                if (sb.length() != 0 || !this.i0.isEmpty()) {
                    if (sb.length() > 0 && (i = this.g0) > 0 && !Character.isWhitespace(text.charAt(i - 1))) {
                        i2 = 1;
                    }
                    if (sb.length() != 0) {
                        if (i2 != 0) {
                            str = " ";
                        }
                        str = str + ((Object) sb);
                    }
                    if (!str.equals(this.i0)) {
                        text.replace(this.g0, text.length(), str);
                        this.i0 = str;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = null;
        if (this.m0 != null) {
            if (this.n0 > a.size()) {
                this.n0 = a.size();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.m0);
            StringBuilder sb2 = new StringBuilder(this.m0);
            for (int i5 = this.n0; i5 < a.size(); i5++) {
                arrayList.add(((r8d) a.get(i5)).a);
                sb2.append(' ');
                sb2.append(((r8d) a.get(i5)).a);
            }
            this.n = sb2.toString();
            j8d j8dVar = this.R;
            if (j8dVar != null) {
                j8dVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] d = d(a, this.W, this.X);
        if (this.a0) {
            zArr = d(a, this.Y, this.Z);
        }
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(a.size());
        boolean[] zArr2 = new boolean[a.size()];
        int i6 = 0;
        while (i2 < a.size()) {
            if (zArr == null || !zArr[i2] || !d[i2]) {
                arrayList2.add(((r8d) a.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = d[i2];
                if (!d[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((r8d) a.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        j8d j8dVar2 = this.R;
        if (j8dVar2 != null) {
            j8dVar2.E(arrayList2, Arrays.copyOf(zArr2, i6), this.a0);
        }
    }

    public final void s() {
        int i;
        c cVar = this.b;
        l4b l4bVar = cVar.a.e2;
        if (l4bVar == null) {
            return;
        }
        if (this.R == null) {
            this.R = new j8d(this.a, cVar.a.N4, new zpa(this, l4bVar));
        }
        View a = cVar.a();
        if (this.R.getParent() != l4bVar) {
            cm.E2(this.R);
            if (a != null && a.getParent() == l4bVar) {
                i = l4bVar.indexOfChild(a);
            } else {
                i = -1;
            }
            j8d j8dVar = this.R;
            if (i >= 0) {
                l4bVar.addView(j8dVar, i, zdf.c(-1.0f, -1));
            } else {
                l4bVar.addView(j8dVar, zdf.c(-1.0f, -1));
            }
        }
        this.R.L();
        this.R.setPaused(false);
        this.R.setListening(true);
        r();
        this.R.G();
        pj4.b("VoiceLive: field shown");
    }

    public final String t() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.U);
        sb.append(":");
        sb.append(cVar.a.I3);
        return sb.toString();
    }

    public final void u() {
        String[] strArr;
        if (DictationAsr.O()) {
            strArr = ns3.O0;
        } else {
            strArr = null;
        }
        this.P = strArr;
        v8d v8dVar = this.h;
        if (v8dVar != null) {
            v8dVar.setDetected(strArr);
        }
        j8d j8dVar = this.R;
        if (j8dVar != null) {
            j8dVar.setDetected(this.P);
        }
        iga igaVar = new iga(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        qt3 qt3Var = new qt3(this.a, chatActivityEnterView.U, chatActivityEnterView.I3, false, igaVar);
        igaVar.b = qt3Var;
        this.f = qt3Var;
        qt3Var.B = this.d;
        qt3Var.o();
    }

    public final void v() {
        float f;
        byte b;
        String str;
        int i;
        int i2;
        boolean z;
        int f2;
        float f3;
        boolean z2;
        int i3;
        String str2;
        long j;
        long j2;
        Object[] objArr;
        Object[] objArr2;
        float f4;
        float f5;
        float f6;
        long j3;
        byte b2 = this.c;
        if (b2 != 3) {
            boolean z3 = false;
            boolean z4 = true;
            if (b2 == 0 && ep7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                p8d p8dVar = (p8d) w0.get(t());
                if (p8dVar != null) {
                    n8d n8dVar = this.s0;
                    n8d n8dVar2 = this.d0;
                    float[] fArr = this.c0;
                    this.Q = true;
                    ArrayList arrayList = this.S;
                    arrayList.clear();
                    ArrayList arrayList2 = p8dVar.a;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        boolean z5 = z4;
                        r8d r8dVar = (r8d) obj;
                        r8d r8dVar2 = new r8d(r8dVar.a, r8dVar.b);
                        r8dVar2.c = r8dVar.c;
                        arrayList.add(r8dVar2);
                        z4 = z5;
                    }
                    boolean z6 = z4;
                    long j4 = 0;
                    this.T.clear();
                    this.V = p8dVar.b;
                    this.m0 = p8dVar.e;
                    this.n0 = Math.min(p8dVar.g, arrayList.size());
                    this.o0 = p8dVar.f;
                    this.p0 = p8dVar.h;
                    this.t0 = p8dVar.i;
                    this.c = (byte) 4;
                    this.W = 0.0f;
                    this.X = 1.0f;
                    this.a0 = false;
                    if (p8dVar.c <= 0.001f && p8dVar.d >= 0.999f) {
                        objArr = null;
                    } else {
                        objArr = z6 ? 1 : 0;
                    }
                    if (this.b.b(fArr) && (fArr[0] > 0.001f || fArr[z6 ? 1 : 0] < 0.999f)) {
                        objArr2 = z6 ? 1 : 0;
                    } else {
                        objArr2 = null;
                    }
                    if (objArr != null && objArr2 == null && this.V > 0) {
                        float f7 = p8dVar.c;
                        this.W = f7;
                        float f8 = p8dVar.d;
                        this.X = f8;
                        boolean[] d = d(arrayList, f7, f8);
                        float f9 = this.W;
                        float f10 = (float) this.V;
                        long j5 = f9 * f10;
                        long j6 = this.X * f10;
                        ArrayList arrayList3 = new ArrayList();
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            if (d[i5]) {
                                j3 = j6;
                            } else {
                                r8d r8dVar3 = (r8d) arrayList.get(i5);
                                j3 = j6;
                                long j7 = j4;
                                r8dVar3.b = Math.max(j7, r8dVar3.b - j5);
                                long j8 = r8dVar3.c;
                                if (j8 >= j7) {
                                    r8dVar3.c = Math.max(j7, j8 - j5);
                                }
                                arrayList3.add(r8dVar3);
                            }
                            i5++;
                            j6 = j3;
                            j4 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.V = Math.max(0L, j6 - j5);
                        this.W = 0.0f;
                        this.X = 1.0f;
                    } else if (objArr2 != null) {
                        this.W = fArr[0];
                        this.X = fArr[z6 ? 1 : 0];
                    }
                    pj4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.V + " ms)");
                    s();
                    j8d j8dVar = this.R;
                    if (j8dVar != null) {
                        j8dVar.setListening(false);
                        this.R.setPaused(z6);
                        j8d j8dVar2 = this.R;
                        if (this.o0 != null) {
                            z3 = true;
                        }
                        j8dVar2.setRevertShown(z3);
                        j8d j8dVar3 = this.R;
                        zpa zpaVar = j8dVar3.a;
                        j8dVar3.G();
                        j8dVar3.b0 = 1.0f;
                        boolean z7 = j8dVar3.V;
                        if (z7) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        j8dVar3.c0 = f4;
                        if (z7 && zpaVar.l()) {
                            f5 = 1.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        j8dVar3.W0 = f5;
                        zpaVar.getClass();
                        if (ep7.e1().getBoolean("voice_field_save_text", true)) {
                            f6 = 1.0f;
                        } else {
                            f6 = 0.0f;
                        }
                        j8dVar3.X0 = f6;
                        j8dVar3.d0 = 0.0f;
                        j8dVar3.H0 = -1.0f;
                        j8dVar3.invalidate();
                        this.R.setLanguage(this.t0);
                        b();
                    }
                    r();
                    cm.r(n8dVar2);
                    cm.g3(n8dVar2, 50L);
                    cm.r(n8dVar);
                    cm.g3(n8dVar, 250L);
                    return;
                }
            } else {
                f = 0.999f;
            }
            byte b3 = this.c;
            c cVar = this.b;
            byte b4 = 2;
            if (b3 == 4) {
                if (cVar.d()) {
                    cm.r(this.d0);
                    qt3 qt3Var = this.b0;
                    if (qt3Var != null) {
                        this.b0 = null;
                        qt3Var.c();
                        c();
                    }
                    c();
                    float f11 = this.W;
                    long j9 = this.V;
                    float f12 = (float) j9;
                    long j10 = f11 * f12;
                    float f13 = this.X;
                    long j11 = f12 * f13;
                    if (j9 > 0 && (f11 > 0.001f || f13 < f)) {
                        boolean[] d2 = d(this.S, f11, f13);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = 0;
                        while (i6 < this.S.size()) {
                            if (d2[i6]) {
                                j2 = j11;
                            } else {
                                r8d r8dVar4 = (r8d) this.S.get(i6);
                                j2 = j11;
                                r8dVar4.b = Math.max(0L, r8dVar4.b - j10);
                                long j12 = r8dVar4.c;
                                if (j12 >= 0) {
                                    r8dVar4.c = Math.max(0L, j12 - j10);
                                }
                                arrayList4.add(r8dVar4);
                            }
                            i6++;
                            j11 = j2;
                        }
                        long j13 = j11;
                        this.S.clear();
                        this.S.addAll(arrayList4);
                        this.U = Math.max(0L, j13 - j10);
                        StringBuilder o = wz8.o(j10, "VoiceLive: field: resumed after a trim ", "..");
                        o.append(j13);
                        o.append(" ms, ");
                        o.append(this.S.size());
                        o.append(" words kept");
                        pj4.b(o.toString());
                    } else {
                        this.U = j9;
                        pj4.b("VoiceLive: field: resumed at " + this.U + " ms");
                    }
                    this.W = 0.0f;
                    this.X = 1.0f;
                    this.a0 = false;
                    if (this.m0 != null) {
                        this.n0 = this.S.size();
                    }
                    if (this.e0 != null) {
                        int size2 = this.S.size();
                        this.j0 = size2;
                        this.f0 = size2;
                        this.g0 = this.e0.length();
                        this.i0 = "";
                    }
                    this.d = new es3();
                    this.e = new l2c((byte) 1);
                    bpf.a = this;
                    this.c = (byte) 2;
                    u();
                    j8d j8dVar4 = this.R;
                    if (j8dVar4 != null) {
                        j8dVar4.setPaused(false);
                        this.R.setListening(true);
                    }
                    b();
                    DictationAsr.i0(this.u0);
                    DictationAsr.j(this.u0);
                    x();
                    r();
                    cm.r(this.s0);
                    cm.g3(this.s0, 250L);
                    return;
                } else if (!this.b.c()) {
                    j("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!zof.a()) {
                if (this.c != 0) {
                    j("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.Q && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.x().J() || cVar2.a.T3 != null) && this.b.c()) {
                        n8d n8dVar3 = this.d0;
                        this.c = (byte) 4;
                        cm.r(this.r0);
                        es3 es3Var = this.d;
                        if (es3Var != null) {
                            j = es3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.V = this.U + j;
                        if (bpf.a == this) {
                            bpf.a = null;
                        }
                        qt3 qt3Var2 = this.f;
                        if (qt3Var2 != null) {
                            this.b0 = qt3Var2;
                            this.f = null;
                            es3 es3Var2 = this.d;
                            if (es3Var2 != null) {
                                es3Var2.d();
                            }
                            this.b0.p();
                        } else {
                            c();
                        }
                        this.d = null;
                        this.e = null;
                        this.W = 0.0f;
                        this.X = 1.0f;
                        this.a0 = false;
                        pj4.b("VoiceLive: field: paused at " + this.V + " ms, " + (this.T.size() + this.S.size()) + " words");
                        j8d j8dVar5 = this.R;
                        if (j8dVar5 != null) {
                            j8dVar5.setListening(false);
                            this.R.setPaused(true);
                        }
                        r();
                        cm.r(n8dVar3);
                        cm.g3(n8dVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    j("not recording", true);
                }
            } else {
                byte b5 = 1;
                if (this.c == 0) {
                    if (!v0) {
                        v0 = true;
                        StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                        StringBuilder sb2 = new StringBuilder();
                        int[] iArr = {1000, 12000};
                        int i7 = 0;
                        while (i7 < b4) {
                            int i8 = iArr[i7];
                            l2c l2cVar = new l2c((byte) 1);
                            ByteBuffer allocate = ByteBuffer.allocate(19200);
                            int i9 = 0;
                            while (i9 < 9600) {
                                byte b6 = b4;
                                short sin = (short) (Math.sin(((i8 * 6.283185307179586d) * i9) / 48000.0d) * 16000.0d);
                                int i10 = i9 << 1;
                                allocate.put(i10, (byte) sin);
                                allocate.put(i10 + 1, (byte) (sin >> 8));
                                i9++;
                                b4 = b6;
                            }
                            byte b7 = b4;
                            int c = l2cVar.c(19200, allocate);
                            byte[] bArr = (byte[]) l2cVar.g;
                            double d3 = 0.0d;
                            int i11 = 0;
                            for (int i12 = 200; i12 < c / 2; i12++) {
                                int i13 = i12 << 1;
                                double d4 = (short) ((bArr[i13] & 255) | (bArr[i13 + 1] << 8));
                                d3 += d4 * d4;
                                i11++;
                            }
                            sb2.append(i8);
                            sb2.append("Hz=");
                            sb2.append(String.format(Locale.US, "%.1f", Double.valueOf(Math.log10(Math.max(1.0E-9d, Math.sqrt(d3 / Math.max(1, i11)) / 11313.708498984759d)) * 20.0d)));
                            sb2.append("dB ");
                            i7++;
                            b4 = b7;
                        }
                        b = b4;
                        sb.append(sb2.toString().trim());
                        pj4.b(sb.toString());
                    } else {
                        b = 2;
                    }
                    this.d = new es3();
                    this.e = new l2c((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.H = (char) 0;
                    this.I = (byte) 0;
                    this.J = false;
                    this.n = "";
                    if (this.L != null) {
                        h(true);
                    }
                    this.Q = ep7.e1().getBoolean("design_voice_live_field", true);
                    this.S.clear();
                    this.T.clear();
                    this.U = 0L;
                    this.W = 0.0f;
                    this.X = 1.0f;
                    this.a0 = false;
                    this.r = SystemClock.elapsedRealtime();
                    b5 = 1;
                    this.c = (byte) 1;
                    bpf.a = this;
                    cm.r(this.s0);
                    cm.g3(this.s0, 250L);
                    pj4.b("VoiceLive: buffering: recorder tap on");
                } else {
                    b = 2;
                }
                if (this.c == b5 && this.b.a.Y0()) {
                    this.c = b;
                    this.t0 = null;
                    this.s = SystemClock.elapsedRealtime();
                    StringBuilder sb3 = new StringBuilder("VoiceLive: locked → live: buffered ");
                    sb3.append((this.d.c() * 1000) / 32000);
                    sb3.append(" ms, chunks=");
                    sb3.append(this.y);
                    sb3.append(" rate=");
                    sb3.append((int) this.H);
                    sb3.append(" source=");
                    if (this.I == 2) {
                        str = "AudioRecorderV2";
                    } else {
                        str = "none";
                    }
                    sb3.append(str);
                    sb3.append(" (");
                    sb3.append(this.s - this.r);
                    sb3.append(" ms since start)");
                    pj4.b(sb3.toString());
                    u();
                    if (this.Q) {
                        s();
                    } else {
                        c cVar3 = this.b;
                        l4b l4bVar = cVar3.a.e2;
                        if (l4bVar != null) {
                            if (this.h == null) {
                                this.h = new v8d(this.a, cVar3.a.N4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == l4bVar) {
                                i = l4bVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != l4bVar || (i >= 0 && l4bVar.indexOfChild(this.h) != i - 1)) {
                                cm.E2(this.h);
                                if (a != null && a.getParent() == l4bVar) {
                                    i2 = l4bVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                v8d v8dVar = this.h;
                                if (i2 >= 0) {
                                    l4bVar.addView(v8dVar, i2, zdf.e(-1, -1, 80));
                                } else {
                                    l4bVar.addView(v8dVar, zdf.e(-1, -1, 80));
                                    pj4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            v8d v8dVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i14 = j6c.Je;
                            float f14 = ChatActivityEnterView.j9;
                            v8dVar2.setAccent(chatActivityEnterView2.L0(i14) | (-16777216));
                            v8d v8dVar3 = this.h;
                            TextPaint textPaint = v8dVar3.d;
                            TextPaint textPaint2 = v8dVar3.c;
                            int i15 = j6c.X5;
                            f6c f6cVar = v8dVar3.b;
                            if (cm.B(j6c.u0(i15, f6cVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            v8dVar3.m0 = z;
                            int u0 = j6c.u0(j6c.A6, f6cVar) | (-16777216);
                            v8dVar3.n0 = u0;
                            textPaint2.setColor(u0);
                            int i16 = v8dVar3.n0;
                            v8d.e2 = i16;
                            boolean z8 = v8dVar3.m0;
                            int i17 = v8dVar3.o0;
                            if (z8) {
                                f2 = lq2.f(0.12f, i17, -1);
                            } else {
                                f2 = lq2.f(0.32f, i17, i16);
                            }
                            v8d.d2 = f2;
                            v8d.f2 = cm.M(7.0f);
                            int i18 = v8dVar3.n0;
                            if (v8dVar3.m0) {
                                f3 = 0.42f;
                            } else {
                                f3 = 0.36f;
                            }
                            textPaint.setColor(j6c.p1(f3, i18));
                            if (Build.VERSION.SDK_INT >= 31 && hwa.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            v8dVar3.p0 = z2;
                            v8dVar3.r = 0;
                            Paint paint = v8dVar3.s;
                            if (v8dVar3.m0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            v8dVar3.q0 = "";
                            v8dVar3.E1 = -1;
                            v8dVar3.r0 = null;
                            v8dVar3.u0.clear();
                            v8dVar3.a1 = true;
                            v8dVar3.J0 = 0.0f;
                            v8dVar3.I0 = 0.0f;
                            v8dVar3.K0 = 0.0f;
                            v8dVar3.L0 = 0.0f;
                            v8dVar3.N0 = -1.0f;
                            v8dVar3.M0 = -1.0f;
                            v8dVar3.P0 = -1.0f;
                            v8dVar3.R0 = false;
                            v8dVar3.setStyleIcon(null);
                            v8dVar3.S0 = false;
                            v8dVar3.V0 = false;
                            v8dVar3.D1 = null;
                            v8dVar3.V1 = false;
                            v8dVar3.F1 = false;
                            v8dVar3.J1 = null;
                            v8dVar3.K1.clear();
                            textPaint2.setShader(null);
                            v8dVar3.Y0 = 0L;
                            v8dVar3.Z0 = 0.0f;
                            v8dVar3.G0 = true;
                            v8dVar3.d1 = 0.0f;
                            v8dVar3.e1 = 0.0f;
                            v8dVar3.f1 = true;
                            v8dVar3.g1 = 1.0f;
                            v8dVar3.h1 = 0.0f;
                            v8dVar3.r1 = -1;
                            Arrays.fill(v8dVar3.s1, 0.0f);
                            v8dVar3.T = null;
                            v8dVar3.U = 0.0f;
                            v8dVar3.V = 0.0f;
                            v8dVar3.e0 = false;
                            v8dVar3.W.setEmpty();
                            v8dVar3.Q = null;
                            ty tyVar = v8dVar3.R;
                            if (tyVar == null) {
                                tyVar = new ty(v8dVar3, textPaint.getTextSize());
                                v8dVar3.R = tyVar;
                            }
                            tyVar.i(v8dVar3.O, false);
                            v8dVar3.v0 = true;
                            v8dVar3.x0 = SystemClock.uptimeMillis();
                            v8dVar3.z0 = 0L;
                            v8dVar3.l0 = 0L;
                            v8dVar3.setVisibility(0);
                            v8dVar3.invalidate();
                            pj4.b("VoiceLive: overlay shown at index " + l4bVar.indexOfChild(this.h) + "/" + l4bVar.getChildCount());
                        }
                    }
                    v8d v8dVar4 = this.h;
                    if (v8dVar4 != null) {
                        v8dVar4.setDetected(this.P);
                    }
                    j8d j8dVar6 = this.R;
                    if (j8dVar6 != null) {
                        j8dVar6.setDetected(this.P);
                    }
                    j8d j8dVar7 = this.R;
                    if (j8dVar7 != null && this.Q && (str2 = this.t0) != null) {
                        j8dVar7.setLanguage(str2);
                    }
                    b();
                    DictationAsr.i0(this.u0);
                    DictationAsr.j(this.u0);
                    x();
                    cm.g3(this.r0, 1500L);
                }
            }
        }
    }

    public final int[] w(long j, long j2, String str) {
        int max;
        ArrayList a = a();
        boolean[] d = d(a, this.W, this.X);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (int i = 0; i < a.size(); i++) {
            r8d r8dVar = (r8d) a.get(i);
            long j4 = r8dVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, r8dVar.b - 900);
            }
            j3 = r8dVar.b;
            if (!d[i]) {
                arrayList.add(A(r8dVar.a));
                arrayList2.add(Long.valueOf(j4));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        while (i2 < str.length()) {
            while (i2 < str.length() && Character.isWhitespace(str.charAt(i2))) {
                i2++;
            }
            int i3 = i2;
            while (i3 < str.length() && !Character.isWhitespace(str.charAt(i3))) {
                i3++;
            }
            if (i3 > i2) {
                arrayList3.add(A(str.substring(i2, i3)));
                arrayList4.add(Integer.valueOf(i2));
            }
            i2 = i3;
        }
        int size = arrayList3.size();
        int size2 = arrayList.size();
        if (size != 0 && size2 != 0 && size * size2 <= 4000000) {
            int[] iArr = new int[size];
            Arrays.fill(iArr, -1);
            char c = 2;
            short[][] sArr = (short[][]) Array.newInstance(Short.TYPE, size + 1, size2 + 1);
            for (int i4 = size - 1; i4 >= 0; i4--) {
                int i5 = size2 - 1;
                while (i5 >= 0) {
                    short[] sArr2 = sArr[i4];
                    char c2 = c;
                    if (((String) arrayList3.get(i4)).equals(arrayList.get(i5))) {
                        max = sArr[i4 + 1][i5 + 1] + 1;
                    } else {
                        max = Math.max((int) sArr[i4 + 1][i5], (int) sArr[i4][i5 + 1]);
                    }
                    sArr2[i5] = (short) max;
                    i5--;
                    c = c2;
                }
            }
            int i6 = 0;
            int i7 = 0;
            while (i6 < size && i7 < size2) {
                if (((String) arrayList3.get(i6)).equals(arrayList.get(i7))) {
                    iArr[i6] = i7;
                    i6++;
                    i7++;
                } else {
                    int i8 = i6 + 1;
                    int i9 = i7 + 1;
                    if (sArr[i8][i7] >= sArr[i6][i9]) {
                        i6 = i8;
                    } else {
                        i7 = i9;
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList();
            long j5 = -1;
            for (int i10 = 0; i10 < size; i10++) {
                int i11 = iArr[i10];
                if (i11 >= 0) {
                    long longValue = ((Long) arrayList2.get(i11)).longValue() - j;
                    if (j2 > j) {
                        longValue = Math.min(longValue, j2 - j);
                    }
                    long max2 = Math.max(0L, longValue);
                    if (max2 >= j5) {
                        arrayList5.add((Integer) arrayList4.get(i10));
                        arrayList5.add(Integer.valueOf((int) max2));
                        j5 = max2;
                    }
                }
            }
            if (!arrayList5.isEmpty()) {
                int size3 = arrayList5.size() / 2;
                int i12 = (size3 + 2047) / 2048;
                int[] iArr2 = new int[(((size3 + i12) - 1) / i12) << 1];
                int i13 = 0;
                for (int i14 = 0; i14 < size3; i14 += i12) {
                    int i15 = i13 + 1;
                    int i16 = i14 << 1;
                    iArr2[i13] = ((Integer) arrayList5.get(i16)).intValue();
                    i13 += 2;
                    iArr2[i15] = ((Integer) arrayList5.get(i16 + 1)).intValue();
                }
                return iArr2;
            }
            return null;
        }
        return null;
    }

    public final void x() {
        long[] jArr = new long[2];
        String str = null;
        if (DictationAsr.X(jArr)) {
            str = on6.a0(null, null, 2131744850, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        v8d v8dVar = this.h;
        if (v8dVar != null) {
            v8dVar.setPlaceholder(str);
        }
        j8d j8dVar = this.R;
        if (j8dVar != null && this.Q) {
            j8dVar.setPlaceholder(str);
        }
    }

    public final void y(defpackage.qt3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8d.y(qt3, java.lang.String):void");
    }

    @Override
    public final void f(String[] strArr, float[] fArr, int i) {
    }
}
