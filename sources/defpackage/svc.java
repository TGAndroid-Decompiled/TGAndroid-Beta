package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.messenger.MediaController;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;
import org.telegram.ui.Dictation.DictationAsr;
public final class svc implements iq3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public String[] J;
    public boolean K;
    public kvc L;
    public long O;
    public long P;
    public boolean U;
    public jq3 V;
    public n7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public zo3 d;
    public int d0;
    public wrb e;
    public jq3 f;
    public String g0;
    public vvc h;
    public int h0;
    public String i0;
    public boolean j0;
    public boolean k0;
    public String n0;
    public long r;
    public long s;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public byte c = 0;
    public String n = "";
    public final ovc I = new ovc(this, (byte) 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public float Q = 0.0f;
    public float R = 1.0f;
    public float S = 0.0f;
    public float T = 1.0f;
    public final float[] W = new float[3];
    public final ovc X = new ovc(this, (byte) 1);
    public String c0 = "";
    public final int[] e0 = new int[2];
    public final int[] f0 = new int[2];
    public final lvc l0 = new lvc(this, (byte) 0);
    public final ovc m0 = new ovc(this, (byte) 2);
    public final lvc o0 = new lvc(this, (byte) 1);

    public svc(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList w(String[] strArr, boolean z, mkc mkcVar) {
        String[] strArr2;
        mkc mkcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            so3 V = DictationAsr.V(str);
            if (V != null) {
                strArr2 = V.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                mkcVar2 = mkcVar;
            } else {
                String v0 = DictationAsr.v0(V, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(ip3.R(strArr3[i4]));
                    if (!z && DictationAsr.E(str) && strArr3[i4].equals(v0)) {
                        i3 = i4;
                    }
                }
                mkcVar2 = mkcVar;
                arrayList.add(new pvc(ip3.S(v0), arrayList2, i3, new uq2(str, strArr3, mkcVar2, i2, (byte) 8)));
            }
            mkcVar = mkcVar2;
            i = i2;
        }
        return arrayList;
    }

    @Override
    public final void a(String str, String str2) {
        if (this.c == 2) {
            if (!str.isEmpty()) {
                this.n = str;
            }
            StringBuilder p = er8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            if4.b(p.toString());
            this.f = null;
            if (kbf.a == this) {
                kbf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            vvc vvcVar = this.h;
            if (isEmpty) {
                if (vvcVar != null) {
                    vvcVar.m();
                }
            } else if (vvcVar != null) {
                vvcVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = this.M;
        int size = arrayList.size();
        ArrayList arrayList2 = this.N;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    public final void c() {
        String q02 = DictationAsr.q0();
        if (q02 != null) {
            String L = ip3.L(q02);
            vvc vvcVar = this.h;
            if (vvcVar != null) {
                vvcVar.setLanguage(L);
            }
            kvc kvcVar = this.L;
            if (kvcVar != null && this.K) {
                this.n0 = L;
                kvcVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                kvc kvcVar = this.L;
                if (kvcVar != null) {
                    kvcVar.setLevel(f);
                    return;
                }
                return;
            }
            vvc vvcVar = this.h;
            if (vvcVar != null) {
                vvcVar.setLevel(f);
            }
        }
    }

    @Override
    public final void f(String str) {
        g(-1, str);
    }

    @Override
    public final void g(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            vvc vvcVar = this.h;
            if (vvcVar != null) {
                vvcVar.t(i, str);
            }
        }
    }

    public final void h() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    @Override
    public final void i(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = ip3.L(str);
        }
        vvc vvcVar = this.h;
        if (vvcVar != null && this.c == 2) {
            vvcVar.setLanguage(L);
        }
        kvc kvcVar = this.L;
        if (kvcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            kvcVar.setLanguage(L);
        }
    }

    public final boolean[] j(ArrayList arrayList, float f, float f2) {
        long max;
        boolean z;
        boolean[] zArr = new boolean[arrayList.size()];
        if (this.c == 4) {
            long j = this.P;
            if (j > 0 && (f > 0.001f || f2 < 0.999f)) {
                float f3 = (float) j;
                long j2 = f * f3;
                long j3 = f2 * f3;
                int i = 0;
                long j4 = 0;
                while (i < arrayList.size()) {
                    long j5 = ((rvc) arrayList.get(i)).b;
                    if (((rvc) arrayList.get(i)).c >= 0) {
                        max = ((rvc) arrayList.get(i)).c;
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

    public final void k(String str, boolean z) {
        boolean z2;
        vvc vvcVar;
        kvc kvcVar;
        kvc kvcVar2;
        String str2;
        String str3;
        byte b = this.c;
        if (b != 0 || this.h != null || this.L != null) {
            if (this.K && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.K && this.c != 0 && !z2) {
                q0.remove(r());
            }
            if (this.c != 0) {
                StringBuilder p = er8.p("VoiceLive: dispose (", str, ") state=");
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
                f10.q(this.y, p);
            }
            this.c = (byte) 0;
            this.H = null;
            ul.r(this.X);
            jq3 jq3Var = this.V;
            if (jq3Var != null) {
                jq3Var.c();
                this.V = null;
            }
            l(true);
            if (z2) {
                if (this.V == null) {
                    h();
                }
                qvc qvcVar = new qvc();
                ArrayList arrayList = qvcVar.a;
                ArrayList arrayList2 = this.M;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    rvc rvcVar = (rvc) obj;
                    rvc rvcVar2 = new rvc(rvcVar.a, rvcVar.b);
                    rvcVar2.c = rvcVar.c;
                    arrayList.add(rvcVar2);
                }
                ArrayList arrayList3 = this.N;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    rvc rvcVar3 = (rvc) obj2;
                    rvc rvcVar4 = new rvc(rvcVar3.a, rvcVar3.b);
                    rvcVar4.c = rvcVar3.c;
                    arrayList.add(rvcVar4);
                }
                qvcVar.b = this.P;
                qvcVar.c = this.Q;
                qvcVar.d = this.R;
                qvcVar.e = this.g0;
                qvcVar.g = this.h0;
                qvcVar.f = this.i0;
                qvcVar.h = this.j0;
                qvcVar.i = this.n0;
                q0.put(r(), qvcVar);
                StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
                sb.append(arrayList.size());
                sb.append(" words");
                if (this.g0 != null) {
                    str2 = ", styled / edited";
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(")");
                if4.b(sb.toString());
            }
            this.g0 = null;
            this.i0 = null;
            this.k0 = false;
            if (!z || (kvcVar2 = this.L) == null || !kvcVar2.R) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (kvcVar = this.L) != null && kvcVar.R) {
                kvcVar.R = false;
                kvcVar.f0 = -1;
                kvcVar.invalidate();
            }
            ul.r(this.I);
            DictationAsr.e0(this.o0);
            ul.r(this.m0);
            ul.r(this.l0);
            if (kbf.a == this) {
                kbf.a = null;
            }
            jq3 jq3Var2 = this.f;
            if (jq3Var2 != null) {
                jq3Var2.c();
                this.f = null;
            }
            zo3 zo3Var = this.d;
            if (zo3Var != null) {
                zo3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (vvcVar = this.h) != null) {
                vvcVar.m();
            }
        }
    }

    public final void l(boolean z) {
        String obj;
        n7 n7Var = this.Y;
        if (n7Var == null) {
            return;
        }
        this.Y = null;
        if (n7Var.getText() == null) {
            obj = this.n;
        } else {
            obj = n7Var.getText().toString();
        }
        this.n = obj;
        this.g0 = obj.trim();
        this.h0 = b().size();
        if (z && this.L != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.L.D(arrayList, null, false);
        }
        if (n7Var.hasFocus()) {
            ul.v1(n7Var);
        }
        ul.D2(n7Var);
    }

    public final void m(Object obj) {
        String str;
        if (obj != null && !this.k0 && this.L != null) {
            boolean z = false;
            if (this.Y != null) {
                l(false);
            }
            String str2 = this.i0;
            if (str2 == null) {
                str2 = this.n.trim();
                this.i0 = str2;
                if (this.g0 != null) {
                    z = true;
                }
                this.j0 = z;
            }
            if (!str2.isEmpty()) {
                this.k0 = true;
                this.L.setBusy(true);
                StringBuilder sb = new StringBuilder("VoiceLive: field: style ");
                c cVar = this.b;
                cVar.getClass();
                if (obj instanceof fo3) {
                    str = ((fo3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                if4.b(sb.toString());
                cVar.f(obj, str2, new k14(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    public final void n(ByteBuffer byteBuffer, int i, int i2, int i3) {
        zo3 zo3Var = this.d;
        wrb wrbVar = this.e;
        if (zo3Var != null && wrbVar != null) {
            this.E = i2;
            this.F = i3;
            this.y++;
            this.w += i;
            int c = wrbVar.c(byteBuffer, i, i2);
            if (wrbVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    if4.l("VoiceLive: recorder rate " + i2 + " Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) wrbVar.g;
                if (c > 0) {
                    synchronized (zo3Var.a) {
                        if (zo3Var.d) {
                            return;
                        }
                        zo3Var.a(c, bArr);
                        int i4 = c / 2;
                        for (int i5 = 0; i5 < i4; i5++) {
                            int i6 = i5 << 1;
                            double d = (short) ((bArr[i6] & 255) | (bArr[i6 + 1] << 8));
                            zo3Var.h = (d * d) + zo3Var.h;
                        }
                        int i7 = zo3Var.i + i4;
                        zo3Var.i = i7;
                        if (i7 >= 1600) {
                            double sqrt = Math.sqrt(zo3Var.h / Math.max(1, i7));
                            zo3Var.h = 0.0d;
                            zo3Var.i = 0;
                            eq3 eq3Var = zo3Var.g;
                            if (eq3Var != null) {
                                eq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void o(jq3 jq3Var, String str, int i) {
        if (jq3Var == this.f || jq3Var == this.V) {
            if (!this.K) {
                g(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            v(jq3Var, str);
            p();
        }
    }

    public final void p() {
        int i;
        ArrayList b = b();
        n7 n7Var = this.Y;
        int i2 = 0;
        if (n7Var != null) {
            Editable text = n7Var.getText();
            if (text != null) {
                int i3 = this.a0;
                String str = "";
                if (i3 < 0 || this.c0.length() + i3 != text.length() || !text.toString().substring(this.a0).equals(this.c0)) {
                    this.Z = Math.min(this.d0, b.size());
                    this.a0 = text.length();
                    this.c0 = "";
                }
                if (this.Z > b.size()) {
                    this.Z = b.size();
                }
                this.d0 = b.size();
                StringBuilder sb = new StringBuilder();
                for (int i4 = this.Z; i4 < b.size(); i4++) {
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(((rvc) b.get(i4)).a);
                }
                if (sb.length() != 0 || !this.c0.isEmpty()) {
                    if (sb.length() > 0 && (i = this.a0) > 0 && !Character.isWhitespace(text.charAt(i - 1))) {
                        i2 = 1;
                    }
                    if (sb.length() != 0) {
                        if (i2 != 0) {
                            str = " ";
                        }
                        str = str + ((Object) sb);
                    }
                    if (!str.equals(this.c0)) {
                        text.replace(this.a0, text.length(), str);
                        this.c0 = str;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = null;
        if (this.g0 != null) {
            if (this.h0 > b.size()) {
                this.h0 = b.size();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.g0);
            StringBuilder sb2 = new StringBuilder(this.g0);
            for (int i5 = this.h0; i5 < b.size(); i5++) {
                arrayList.add(((rvc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((rvc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            kvc kvcVar = this.L;
            if (kvcVar != null) {
                kvcVar.D(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] j = j(b, this.Q, this.R);
        if (this.U) {
            zArr = j(b, this.S, this.T);
        }
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr2 = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (zArr == null || !zArr[i2] || !j[i2]) {
                arrayList2.add(((rvc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = j[i2];
                if (!j[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((rvc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        kvc kvcVar2 = this.L;
        if (kvcVar2 != null) {
            kvcVar2.D(arrayList2, Arrays.copyOf(zArr2, i6), this.U);
        }
    }

    public final void q() {
        int i;
        c cVar = this.b;
        kua kuaVar = cVar.a.b2;
        if (kuaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new kvc(this.a, cVar.a.K4, new z6d(this, kuaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != kuaVar) {
            ul.D2(this.L);
            if (a != null && a.getParent() == kuaVar) {
                i = kuaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            kvc kvcVar = this.L;
            if (i >= 0) {
                kuaVar.addView(kvcVar, i, n0f.c(-1.0f, -1));
            } else {
                kuaVar.addView(kvcVar, n0f.c(-1.0f, -1));
            }
        }
        this.L.K();
        this.L.setPaused(false);
        this.L.setListening(true);
        p();
        this.L.F();
        if4.b("VoiceLive: field shown");
    }

    public final String r() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.R);
        sb.append(":");
        sb.append(cVar.a.F3);
        return sb.toString();
    }

    public final void s() {
        String[] strArr;
        if (DictationAsr.L()) {
            strArr = ip3.K0;
        } else {
            strArr = null;
        }
        this.J = strArr;
        vvc vvcVar = this.h;
        if (vvcVar != null) {
            vvcVar.setDetected(strArr);
        }
        kvc kvcVar = this.L;
        if (kvcVar != null) {
            kvcVar.setDetected(this.J);
        }
        bec becVar = new bec(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        jq3 jq3Var = new jq3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, becVar);
        becVar.b = jq3Var;
        this.f = jq3Var;
        jq3Var.B = this.d;
        jq3Var.n();
    }

    public final void t() {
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
        long j3;
        byte b2 = this.c;
        if (b2 != 3) {
            boolean z3 = false;
            boolean z4 = true;
            if (b2 == 0 && qh7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                qvc qvcVar = (qvc) q0.get(r());
                if (qvcVar != null) {
                    ovc ovcVar = this.m0;
                    ovc ovcVar2 = this.X;
                    float[] fArr = this.W;
                    this.K = true;
                    ArrayList arrayList = this.M;
                    arrayList.clear();
                    ArrayList arrayList2 = qvcVar.a;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        boolean z5 = z4;
                        rvc rvcVar = (rvc) obj;
                        rvc rvcVar2 = new rvc(rvcVar.a, rvcVar.b);
                        rvcVar2.c = rvcVar.c;
                        arrayList.add(rvcVar2);
                        z4 = z5;
                    }
                    boolean z6 = z4;
                    long j4 = 0;
                    this.N.clear();
                    this.P = qvcVar.b;
                    this.g0 = qvcVar.e;
                    this.h0 = Math.min(qvcVar.g, arrayList.size());
                    this.i0 = qvcVar.f;
                    this.j0 = qvcVar.h;
                    this.n0 = qvcVar.i;
                    this.c = (byte) 4;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    if (qvcVar.c <= 0.001f && qvcVar.d >= 0.999f) {
                        objArr = null;
                    } else {
                        objArr = z6 ? 1 : 0;
                    }
                    if (this.b.b(fArr) && (fArr[0] > 0.001f || fArr[z6 ? 1 : 0] < 0.999f)) {
                        objArr2 = z6 ? 1 : 0;
                    } else {
                        objArr2 = null;
                    }
                    if (objArr != null && objArr2 == null && this.P > 0) {
                        float f6 = qvcVar.c;
                        this.Q = f6;
                        float f7 = qvcVar.d;
                        this.R = f7;
                        boolean[] j5 = j(arrayList, f6, f7);
                        float f8 = this.Q;
                        float f9 = (float) this.P;
                        long j6 = f8 * f9;
                        long j7 = this.R * f9;
                        ArrayList arrayList3 = new ArrayList();
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            if (j5[i5]) {
                                j3 = j7;
                            } else {
                                rvc rvcVar3 = (rvc) arrayList.get(i5);
                                j3 = j7;
                                long j8 = j4;
                                rvcVar3.b = Math.max(j8, rvcVar3.b - j6);
                                long j9 = rvcVar3.c;
                                if (j9 >= j8) {
                                    rvcVar3.c = Math.max(j8, j9 - j6);
                                }
                                arrayList3.add(rvcVar3);
                            }
                            i5++;
                            j7 = j3;
                            j4 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.P = Math.max(0L, j7 - j6);
                        this.Q = 0.0f;
                        this.R = 1.0f;
                    } else if (objArr2 != null) {
                        this.Q = fArr[0];
                        this.R = fArr[z6 ? 1 : 0];
                    }
                    if4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                    q();
                    kvc kvcVar = this.L;
                    if (kvcVar != null) {
                        kvcVar.setListening(false);
                        this.L.setPaused(z6);
                        kvc kvcVar2 = this.L;
                        if (this.i0 != null) {
                            z3 = true;
                        }
                        kvcVar2.setRevertShown(z3);
                        kvc kvcVar3 = this.L;
                        kvcVar3.F();
                        kvcVar3.W = 1.0f;
                        boolean z7 = kvcVar3.T;
                        if (z7) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        kvcVar3.a0 = f4;
                        if (z7) {
                            f5 = 1.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        kvcVar3.U0 = f5;
                        kvcVar3.b0 = 0.0f;
                        kvcVar3.F0 = -1.0f;
                        kvcVar3.invalidate();
                        this.L.setLanguage(this.n0);
                        c();
                    }
                    p();
                    ul.r(ovcVar2);
                    ul.f3(ovcVar2, 50L);
                    ul.r(ovcVar);
                    ul.f3(ovcVar, 250L);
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
                    ul.r(this.X);
                    jq3 jq3Var = this.V;
                    if (jq3Var != null) {
                        this.V = null;
                        jq3Var.c();
                        h();
                    }
                    h();
                    float f10 = this.Q;
                    long j10 = this.P;
                    float f11 = (float) j10;
                    long j11 = f10 * f11;
                    float f12 = this.R;
                    long j12 = f11 * f12;
                    if (j10 > 0 && (f10 > 0.001f || f12 < f)) {
                        boolean[] j13 = j(this.M, f10, f12);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = 0;
                        while (i6 < this.M.size()) {
                            if (j13[i6]) {
                                j2 = j12;
                            } else {
                                rvc rvcVar4 = (rvc) this.M.get(i6);
                                j2 = j12;
                                rvcVar4.b = Math.max(0L, rvcVar4.b - j11);
                                long j14 = rvcVar4.c;
                                if (j14 >= 0) {
                                    rvcVar4.c = Math.max(0L, j14 - j11);
                                }
                                arrayList4.add(rvcVar4);
                            }
                            i6++;
                            j12 = j2;
                        }
                        long j15 = j12;
                        this.M.clear();
                        this.M.addAll(arrayList4);
                        this.O = Math.max(0L, j15 - j11);
                        StringBuilder o = er8.o(j11, "VoiceLive: field: resumed after a trim ", "..");
                        o.append(j15);
                        o.append(" ms, ");
                        o.append(this.M.size());
                        o.append(" words kept");
                        if4.b(o.toString());
                    } else {
                        this.O = j10;
                        if4.b("VoiceLive: field: resumed at " + this.O + " ms");
                    }
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    if (this.g0 != null) {
                        this.h0 = this.M.size();
                    }
                    if (this.Y != null) {
                        int size2 = this.M.size();
                        this.d0 = size2;
                        this.Z = size2;
                        this.a0 = this.Y.length();
                        this.c0 = "";
                    }
                    this.d = new zo3();
                    this.e = new wrb((byte) 1);
                    kbf.a = this;
                    this.c = (byte) 2;
                    s();
                    kvc kvcVar4 = this.L;
                    if (kvcVar4 != null) {
                        kvcVar4.setPaused(false);
                        this.L.setListening(true);
                    }
                    c();
                    DictationAsr.e0(this.o0);
                    DictationAsr.j(this.o0);
                    u();
                    p();
                    ul.r(this.m0);
                    ul.f3(this.m0, 250L);
                    return;
                } else if (!this.b.c()) {
                    k("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!jbf.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.z().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        ovc ovcVar3 = this.X;
                        this.c = (byte) 4;
                        ul.r(this.l0);
                        zo3 zo3Var = this.d;
                        if (zo3Var != null) {
                            j = zo3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.P = this.O + j;
                        if (kbf.a == this) {
                            kbf.a = null;
                        }
                        jq3 jq3Var2 = this.f;
                        if (jq3Var2 != null) {
                            this.V = jq3Var2;
                            this.f = null;
                            zo3 zo3Var2 = this.d;
                            if (zo3Var2 != null) {
                                zo3Var2.d();
                            }
                            this.V.o();
                        } else {
                            h();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        if4.b("VoiceLive: field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        kvc kvcVar5 = this.L;
                        if (kvcVar5 != null) {
                            kvcVar5.setListening(false);
                            this.L.setPaused(true);
                        }
                        p();
                        ul.r(ovcVar3);
                        ul.f3(ovcVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    k("not recording", true);
                }
            } else {
                byte b5 = 1;
                if (this.c == 0) {
                    if (!p0) {
                        p0 = true;
                        StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                        StringBuilder sb2 = new StringBuilder();
                        int[] iArr = {1000, 12000};
                        int i7 = 0;
                        while (i7 < b4) {
                            int i8 = iArr[i7];
                            wrb wrbVar = new wrb((byte) 1);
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
                            int c = wrbVar.c(allocate, 19200, 48000);
                            byte[] bArr = (byte[]) wrbVar.g;
                            double d = 0.0d;
                            int i11 = 0;
                            for (int i12 = 200; i12 < c / 2; i12++) {
                                int i13 = i12 << 1;
                                double d2 = (short) ((bArr[i13] & 255) | (bArr[i13 + 1] << 8));
                                d += d2 * d2;
                                i11++;
                            }
                            sb2.append(i8);
                            sb2.append("Hz=");
                            sb2.append(String.format(Locale.US, "%.1f", Double.valueOf(Math.log10(Math.max(1.0E-9d, Math.sqrt(d / Math.max(1, i11)) / 11313.708498984759d)) * 20.0d)));
                            sb2.append("dB ");
                            i7++;
                            b4 = b7;
                        }
                        b = b4;
                        sb.append(sb2.toString().trim());
                        if4.b(sb.toString());
                    } else {
                        b = 2;
                    }
                    this.d = new zo3();
                    this.e = new wrb((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.E = (char) 0;
                    this.F = (byte) 0;
                    this.G = false;
                    this.n = "";
                    this.K = qh7.e1().getBoolean("design_voice_live_field", true);
                    this.M.clear();
                    this.N.clear();
                    this.O = 0L;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    this.r = SystemClock.elapsedRealtime();
                    b5 = 1;
                    this.c = (byte) 1;
                    kbf.a = this;
                    ul.r(this.m0);
                    ul.f3(this.m0, 250L);
                    if4.b("VoiceLive: buffering: recorder tap on");
                } else {
                    b = 2;
                }
                if (this.c == b5 && this.b.a.V0()) {
                    this.c = b;
                    this.n0 = null;
                    this.s = SystemClock.elapsedRealtime();
                    StringBuilder sb3 = new StringBuilder("VoiceLive: locked → live: buffered ");
                    sb3.append((this.d.c() * 1000) / 32000);
                    sb3.append(" ms, chunks=");
                    sb3.append(this.y);
                    sb3.append(" rate=");
                    sb3.append((int) this.E);
                    sb3.append(" source=");
                    byte b8 = this.F;
                    if (b8 == 1) {
                        str = "MediaController";
                    } else if (b8 == 2) {
                        str = "AudioRecorderV2";
                    } else {
                        str = "none";
                    }
                    sb3.append(str);
                    sb3.append(" (");
                    sb3.append(this.s - this.r);
                    sb3.append(" ms since start)");
                    if4.b(sb3.toString());
                    s();
                    if (this.K) {
                        q();
                    } else {
                        c cVar3 = this.b;
                        kua kuaVar = cVar3.a.b2;
                        if (kuaVar != null) {
                            if (this.h == null) {
                                this.h = new vvc(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == kuaVar) {
                                i = kuaVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != kuaVar || (i >= 0 && kuaVar.indexOfChild(this.h) != i - 1)) {
                                ul.D2(this.h);
                                if (a != null && a.getParent() == kuaVar) {
                                    i2 = kuaVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                vvc vvcVar = this.h;
                                if (i2 >= 0) {
                                    kuaVar.addView(vvcVar, i2, n0f.e(-1, -1, 80));
                                } else {
                                    kuaVar.addView(vvcVar, n0f.e(-1, -1, 80));
                                    if4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            vvc vvcVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i14 = svb.Pe;
                            int i15 = ChatActivityEnterView.W7;
                            vvcVar2.setAccent(chatActivityEnterView2.I0(i14) | (-16777216));
                            vvc vvcVar3 = this.h;
                            TextPaint textPaint = vvcVar3.d;
                            TextPaint textPaint2 = vvcVar3.c;
                            int i16 = svb.d6;
                            nvb nvbVar = vvcVar3.b;
                            if (ul.B(svb.w0(i16, nvbVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            vvcVar3.j0 = z;
                            int w0 = svb.w0(svb.G6, nvbVar) | (-16777216);
                            vvcVar3.k0 = w0;
                            textPaint2.setColor(w0);
                            int i17 = vvcVar3.k0;
                            vvc.b2 = i17;
                            boolean z8 = vvcVar3.j0;
                            int i18 = vvcVar3.l0;
                            if (z8) {
                                f2 = qo2.f(0.12f, i18, -1);
                            } else {
                                f2 = qo2.f(0.32f, i18, i17);
                            }
                            vvc.a2 = f2;
                            vvc.c2 = ul.M(7.0f);
                            int i19 = vvcVar3.k0;
                            if (vvcVar3.j0) {
                                f3 = 0.42f;
                            } else {
                                f3 = 0.36f;
                            }
                            textPaint.setColor(svb.r1(f3, i19));
                            if (Build.VERSION.SDK_INT >= 31 && fma.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            vvcVar3.m0 = z2;
                            vvcVar3.r = 0;
                            Paint paint = vvcVar3.s;
                            if (vvcVar3.j0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            vvcVar3.n0 = "";
                            vvcVar3.B1 = -1;
                            vvcVar3.o0 = null;
                            vvcVar3.r0.clear();
                            vvcVar3.X0 = true;
                            vvcVar3.G0 = 0.0f;
                            vvcVar3.F0 = 0.0f;
                            vvcVar3.H0 = 0.0f;
                            vvcVar3.I0 = 0.0f;
                            vvcVar3.K0 = -1.0f;
                            vvcVar3.J0 = -1.0f;
                            vvcVar3.M0 = -1.0f;
                            vvcVar3.O0 = false;
                            vvcVar3.setStyleIcon(null);
                            vvcVar3.P0 = false;
                            vvcVar3.S0 = false;
                            vvcVar3.A1 = null;
                            vvcVar3.S1 = false;
                            vvcVar3.C1 = false;
                            vvcVar3.G1 = null;
                            vvcVar3.H1.clear();
                            textPaint2.setShader(null);
                            vvcVar3.V0 = 0L;
                            vvcVar3.W0 = 0.0f;
                            vvcVar3.D0 = true;
                            vvcVar3.a1 = 0.0f;
                            vvcVar3.b1 = 0.0f;
                            vvcVar3.c1 = true;
                            vvcVar3.d1 = 1.0f;
                            vvcVar3.e1 = 0.0f;
                            vvcVar3.o1 = -1;
                            Arrays.fill(vvcVar3.p1, 0.0f);
                            vvcVar3.Q = null;
                            vvcVar3.R = 0.0f;
                            vvcVar3.S = 0.0f;
                            vvcVar3.b0 = false;
                            vvcVar3.T.setEmpty();
                            vvcVar3.N = null;
                            jy jyVar = vvcVar3.O;
                            if (jyVar == null) {
                                jyVar = new jy(vvcVar3, textPaint.getTextSize());
                                vvcVar3.O = jyVar;
                            }
                            jyVar.i(vvcVar3.L, false);
                            vvcVar3.s0 = true;
                            vvcVar3.u0 = SystemClock.uptimeMillis();
                            vvcVar3.w0 = 0L;
                            vvcVar3.i0 = 0L;
                            vvcVar3.setVisibility(0);
                            vvcVar3.invalidate();
                            if4.b("VoiceLive: overlay shown at index " + kuaVar.indexOfChild(this.h) + "/" + kuaVar.getChildCount());
                        }
                    }
                    vvc vvcVar4 = this.h;
                    if (vvcVar4 != null) {
                        vvcVar4.setDetected(this.J);
                    }
                    kvc kvcVar6 = this.L;
                    if (kvcVar6 != null) {
                        kvcVar6.setDetected(this.J);
                    }
                    kvc kvcVar7 = this.L;
                    if (kvcVar7 != null && this.K && (str2 = this.n0) != null) {
                        kvcVar7.setLanguage(str2);
                    }
                    c();
                    DictationAsr.e0(this.o0);
                    DictationAsr.j(this.o0);
                    u();
                    ul.f3(this.l0, 1500L);
                }
            }
        }
    }

    public final void u() {
        long[] jArr = new long[2];
        String str = null;
        if (DictationAsr.T(jArr)) {
            str = fg6.a0(null, null, 2131744925, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        vvc vvcVar = this.h;
        if (vvcVar != null) {
            vvcVar.setPlaceholder(str);
        }
        kvc kvcVar = this.L;
        if (kvcVar != null && this.K) {
            kvcVar.setPlaceholder(str);
        }
    }

    public final void v(defpackage.jq3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.svc.v(jq3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
