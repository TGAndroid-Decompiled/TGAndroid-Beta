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
public final class dwc implements kq3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public String[] J;
    public boolean K;
    public uvc L;
    public long O;
    public long P;
    public boolean U;
    public lq3 V;
    public n7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public bp3 d;
    public int d0;
    public nsb e;
    public lq3 f;
    public String g0;
    public gwc h;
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
    public final zvc I = new zvc(this, (byte) 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public float Q = 0.0f;
    public float R = 1.0f;
    public float S = 0.0f;
    public float T = 1.0f;
    public final float[] W = new float[3];
    public final zvc X = new zvc(this, (byte) 1);
    public String c0 = "";
    public final int[] e0 = new int[2];
    public final int[] f0 = new int[2];
    public final vvc l0 = new vvc(this, (byte) 0);
    public final zvc m0 = new zvc(this, (byte) 2);
    public final vvc o0 = new vvc(this, (byte) 1);

    public dwc(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList w(String[] strArr, boolean z, xkc xkcVar) {
        String[] strArr2;
        xkc xkcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            uo3 V = DictationAsr.V(str);
            if (V != null) {
                strArr2 = V.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                xkcVar2 = xkcVar;
            } else {
                String v0 = DictationAsr.v0(V, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(kp3.R(strArr3[i4]));
                    if (!z && DictationAsr.E(str) && strArr3[i4].equals(v0)) {
                        i3 = i4;
                    }
                }
                xkcVar2 = xkcVar;
                arrayList.add(new awc(kp3.S(v0), arrayList2, i3, new yq2(str, strArr3, xkcVar2, i2, (byte) 8)));
            }
            xkcVar = xkcVar2;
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
            StringBuilder p = zr8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            lf4.b(p.toString());
            this.f = null;
            if (ybf.a == this) {
                ybf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            gwc gwcVar = this.h;
            if (isEmpty) {
                if (gwcVar != null) {
                    gwcVar.m();
                }
            } else if (gwcVar != null) {
                gwcVar.setText(this.n);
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
            String L = kp3.L(q02);
            gwc gwcVar = this.h;
            if (gwcVar != null) {
                gwcVar.setLanguage(L);
            }
            uvc uvcVar = this.L;
            if (uvcVar != null && this.K) {
                this.n0 = L;
                uvcVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                uvc uvcVar = this.L;
                if (uvcVar != null) {
                    uvcVar.setLevel(f);
                    return;
                }
                return;
            }
            gwc gwcVar = this.h;
            if (gwcVar != null) {
                gwcVar.setLevel(f);
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    @Override
    public final void g(String str) {
        j(-1, str);
    }

    public final boolean[] h(ArrayList arrayList, float f, float f2) {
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
                    long j5 = ((cwc) arrayList.get(i)).b;
                    if (((cwc) arrayList.get(i)).c >= 0) {
                        max = ((cwc) arrayList.get(i)).c;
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

    public final void i(String str, boolean z) {
        boolean z2;
        gwc gwcVar;
        uvc uvcVar;
        uvc uvcVar2;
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
                StringBuilder p = zr8.p("VoiceLive: dispose (", str, ") state=");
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
                j10.q(this.y, p);
            }
            this.c = (byte) 0;
            this.H = null;
            am.r(this.X);
            lq3 lq3Var = this.V;
            if (lq3Var != null) {
                lq3Var.c();
                this.V = null;
            }
            l(true);
            if (z2) {
                if (this.V == null) {
                    f();
                }
                bwc bwcVar = new bwc();
                ArrayList arrayList = bwcVar.a;
                ArrayList arrayList2 = this.M;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    cwc cwcVar = (cwc) obj;
                    cwc cwcVar2 = new cwc(cwcVar.a, cwcVar.b);
                    cwcVar2.c = cwcVar.c;
                    arrayList.add(cwcVar2);
                }
                ArrayList arrayList3 = this.N;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    cwc cwcVar3 = (cwc) obj2;
                    cwc cwcVar4 = new cwc(cwcVar3.a, cwcVar3.b);
                    cwcVar4.c = cwcVar3.c;
                    arrayList.add(cwcVar4);
                }
                bwcVar.b = this.P;
                bwcVar.c = this.Q;
                bwcVar.d = this.R;
                bwcVar.e = this.g0;
                bwcVar.g = this.h0;
                bwcVar.f = this.i0;
                bwcVar.h = this.j0;
                bwcVar.i = this.n0;
                q0.put(r(), bwcVar);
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
                lf4.b(sb.toString());
            }
            this.g0 = null;
            this.i0 = null;
            this.k0 = false;
            if (!z || (uvcVar2 = this.L) == null || !uvcVar2.R) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (uvcVar = this.L) != null && uvcVar.R) {
                uvcVar.R = false;
                uvcVar.f0 = -1;
                uvcVar.invalidate();
            }
            am.r(this.I);
            DictationAsr.e0(this.o0);
            am.r(this.m0);
            am.r(this.l0);
            if (ybf.a == this) {
                ybf.a = null;
            }
            lq3 lq3Var2 = this.f;
            if (lq3Var2 != null) {
                lq3Var2.c();
                this.f = null;
            }
            bp3 bp3Var = this.d;
            if (bp3Var != null) {
                bp3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (gwcVar = this.h) != null) {
                gwcVar.m();
            }
        }
    }

    @Override
    public final void j(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            gwc gwcVar = this.h;
            if (gwcVar != null) {
                gwcVar.t(i, str);
            }
        }
    }

    @Override
    public final void k(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = kp3.L(str);
        }
        gwc gwcVar = this.h;
        if (gwcVar != null && this.c == 2) {
            gwcVar.setLanguage(L);
        }
        uvc uvcVar = this.L;
        if (uvcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            uvcVar.setLanguage(L);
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
            am.w1(n7Var);
        }
        am.E2(n7Var);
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
                if (obj instanceof ho3) {
                    str = ((ho3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                lf4.b(sb.toString());
                cVar.f(obj, str2, new n14(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    public final void n(int i, ByteBuffer byteBuffer) {
        bp3 bp3Var = this.d;
        nsb nsbVar = this.e;
        if (bp3Var != null && nsbVar != null) {
            this.E = (char) 48000;
            this.F = (byte) 2;
            this.y++;
            this.w += i;
            int c = nsbVar.c(i, byteBuffer);
            if (nsbVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    lf4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) nsbVar.g;
                if (c > 0) {
                    synchronized (bp3Var.a) {
                        if (bp3Var.d) {
                            return;
                        }
                        bp3Var.a(c, bArr);
                        int i2 = c / 2;
                        for (int i3 = 0; i3 < i2; i3++) {
                            int i4 = i3 << 1;
                            double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                            bp3Var.h = (d * d) + bp3Var.h;
                        }
                        int i5 = bp3Var.i + i2;
                        bp3Var.i = i5;
                        if (i5 >= 1600) {
                            double sqrt = Math.sqrt(bp3Var.h / Math.max(1, i5));
                            bp3Var.h = 0.0d;
                            bp3Var.i = 0;
                            gq3 gq3Var = bp3Var.g;
                            if (gq3Var != null) {
                                gq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void o(lq3 lq3Var, String str, int i) {
        if (lq3Var == this.f || lq3Var == this.V) {
            if (!this.K) {
                j(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            v(lq3Var, str);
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
                    sb.append(((cwc) b.get(i4)).a);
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
                arrayList.add(((cwc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((cwc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            uvc uvcVar = this.L;
            if (uvcVar != null) {
                uvcVar.D(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] h = h(b, this.Q, this.R);
        if (this.U) {
            zArr = h(b, this.S, this.T);
        }
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr2 = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (zArr == null || !zArr[i2] || !h[i2]) {
                arrayList2.add(((cwc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = h[i2];
                if (!h[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((cwc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        uvc uvcVar2 = this.L;
        if (uvcVar2 != null) {
            uvcVar2.D(arrayList2, Arrays.copyOf(zArr2, i6), this.U);
        }
    }

    public final void q() {
        int i;
        c cVar = this.b;
        bva bvaVar = cVar.a.b2;
        if (bvaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new uvc(this.a, cVar.a.K4, new mga(this, bvaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != bvaVar) {
            am.E2(this.L);
            if (a != null && a.getParent() == bvaVar) {
                i = bvaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            uvc uvcVar = this.L;
            if (i >= 0) {
                bvaVar.addView(uvcVar, i, b1f.c(-1.0f, -1));
            } else {
                bvaVar.addView(uvcVar, b1f.c(-1.0f, -1));
            }
        }
        this.L.K();
        this.L.setPaused(false);
        this.L.setListening(true);
        p();
        this.L.F();
        lf4.b("VoiceLive: field shown");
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
            strArr = kp3.K0;
        } else {
            strArr = null;
        }
        this.J = strArr;
        gwc gwcVar = this.h;
        if (gwcVar != null) {
            gwcVar.setDetected(strArr);
        }
        uvc uvcVar = this.L;
        if (uvcVar != null) {
            uvcVar.setDetected(this.J);
        }
        qec qecVar = new qec(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        lq3 lq3Var = new lq3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, qecVar);
        qecVar.b = lq3Var;
        this.f = lq3Var;
        lq3Var.B = this.d;
        lq3Var.n();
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
            if (b2 == 0 && li7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                bwc bwcVar = (bwc) q0.get(r());
                if (bwcVar != null) {
                    zvc zvcVar = this.m0;
                    zvc zvcVar2 = this.X;
                    float[] fArr = this.W;
                    this.K = true;
                    ArrayList arrayList = this.M;
                    arrayList.clear();
                    ArrayList arrayList2 = bwcVar.a;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        boolean z5 = z4;
                        cwc cwcVar = (cwc) obj;
                        cwc cwcVar2 = new cwc(cwcVar.a, cwcVar.b);
                        cwcVar2.c = cwcVar.c;
                        arrayList.add(cwcVar2);
                        z4 = z5;
                    }
                    boolean z6 = z4;
                    long j4 = 0;
                    this.N.clear();
                    this.P = bwcVar.b;
                    this.g0 = bwcVar.e;
                    this.h0 = Math.min(bwcVar.g, arrayList.size());
                    this.i0 = bwcVar.f;
                    this.j0 = bwcVar.h;
                    this.n0 = bwcVar.i;
                    this.c = (byte) 4;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    if (bwcVar.c <= 0.001f && bwcVar.d >= 0.999f) {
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
                        float f6 = bwcVar.c;
                        this.Q = f6;
                        float f7 = bwcVar.d;
                        this.R = f7;
                        boolean[] h = h(arrayList, f6, f7);
                        float f8 = this.Q;
                        float f9 = (float) this.P;
                        long j5 = f8 * f9;
                        long j6 = this.R * f9;
                        ArrayList arrayList3 = new ArrayList();
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            if (h[i5]) {
                                j3 = j6;
                            } else {
                                cwc cwcVar3 = (cwc) arrayList.get(i5);
                                j3 = j6;
                                long j7 = j4;
                                cwcVar3.b = Math.max(j7, cwcVar3.b - j5);
                                long j8 = cwcVar3.c;
                                if (j8 >= j7) {
                                    cwcVar3.c = Math.max(j7, j8 - j5);
                                }
                                arrayList3.add(cwcVar3);
                            }
                            i5++;
                            j6 = j3;
                            j4 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.P = Math.max(0L, j6 - j5);
                        this.Q = 0.0f;
                        this.R = 1.0f;
                    } else if (objArr2 != null) {
                        this.Q = fArr[0];
                        this.R = fArr[z6 ? 1 : 0];
                    }
                    lf4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                    q();
                    uvc uvcVar = this.L;
                    if (uvcVar != null) {
                        uvcVar.setListening(false);
                        this.L.setPaused(z6);
                        uvc uvcVar2 = this.L;
                        if (this.i0 != null) {
                            z3 = true;
                        }
                        uvcVar2.setRevertShown(z3);
                        uvc uvcVar3 = this.L;
                        uvcVar3.F();
                        uvcVar3.W = 1.0f;
                        boolean z7 = uvcVar3.T;
                        if (z7) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        uvcVar3.a0 = f4;
                        if (z7) {
                            f5 = 1.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        uvcVar3.U0 = f5;
                        uvcVar3.b0 = 0.0f;
                        uvcVar3.F0 = -1.0f;
                        uvcVar3.invalidate();
                        this.L.setLanguage(this.n0);
                        c();
                    }
                    p();
                    am.r(zvcVar2);
                    am.g3(zvcVar2, 50L);
                    am.r(zvcVar);
                    am.g3(zvcVar, 250L);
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
                    am.r(this.X);
                    lq3 lq3Var = this.V;
                    if (lq3Var != null) {
                        this.V = null;
                        lq3Var.c();
                        f();
                    }
                    f();
                    float f10 = this.Q;
                    long j9 = this.P;
                    float f11 = (float) j9;
                    long j10 = f10 * f11;
                    float f12 = this.R;
                    long j11 = f11 * f12;
                    if (j9 > 0 && (f10 > 0.001f || f12 < f)) {
                        boolean[] h2 = h(this.M, f10, f12);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = 0;
                        while (i6 < this.M.size()) {
                            if (h2[i6]) {
                                j2 = j11;
                            } else {
                                cwc cwcVar4 = (cwc) this.M.get(i6);
                                j2 = j11;
                                cwcVar4.b = Math.max(0L, cwcVar4.b - j10);
                                long j12 = cwcVar4.c;
                                if (j12 >= 0) {
                                    cwcVar4.c = Math.max(0L, j12 - j10);
                                }
                                arrayList4.add(cwcVar4);
                            }
                            i6++;
                            j11 = j2;
                        }
                        long j13 = j11;
                        this.M.clear();
                        this.M.addAll(arrayList4);
                        this.O = Math.max(0L, j13 - j10);
                        StringBuilder o = zr8.o(j10, "VoiceLive: field: resumed after a trim ", "..");
                        o.append(j13);
                        o.append(" ms, ");
                        o.append(this.M.size());
                        o.append(" words kept");
                        lf4.b(o.toString());
                    } else {
                        this.O = j9;
                        lf4.b("VoiceLive: field: resumed at " + this.O + " ms");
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
                    this.d = new bp3();
                    this.e = new nsb((byte) 1);
                    ybf.a = this;
                    this.c = (byte) 2;
                    s();
                    uvc uvcVar4 = this.L;
                    if (uvcVar4 != null) {
                        uvcVar4.setPaused(false);
                        this.L.setListening(true);
                    }
                    c();
                    DictationAsr.e0(this.o0);
                    DictationAsr.j(this.o0);
                    u();
                    p();
                    am.r(this.m0);
                    am.g3(this.m0, 250L);
                    return;
                } else if (!this.b.c()) {
                    i("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!vbf.a()) {
                if (this.c != 0) {
                    i("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.y().K() || cVar2.a.Q3 != null) && this.b.c()) {
                        zvc zvcVar3 = this.X;
                        this.c = (byte) 4;
                        am.r(this.l0);
                        bp3 bp3Var = this.d;
                        if (bp3Var != null) {
                            j = bp3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.P = this.O + j;
                        if (ybf.a == this) {
                            ybf.a = null;
                        }
                        lq3 lq3Var2 = this.f;
                        if (lq3Var2 != null) {
                            this.V = lq3Var2;
                            this.f = null;
                            bp3 bp3Var2 = this.d;
                            if (bp3Var2 != null) {
                                bp3Var2.d();
                            }
                            this.V.o();
                        } else {
                            f();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        lf4.b("VoiceLive: field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        uvc uvcVar5 = this.L;
                        if (uvcVar5 != null) {
                            uvcVar5.setListening(false);
                            this.L.setPaused(true);
                        }
                        p();
                        am.r(zvcVar3);
                        am.g3(zvcVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    i("not recording", true);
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
                            nsb nsbVar = new nsb((byte) 1);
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
                            int c = nsbVar.c(19200, allocate);
                            byte[] bArr = (byte[]) nsbVar.g;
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
                        lf4.b(sb.toString());
                    } else {
                        b = 2;
                    }
                    this.d = new bp3();
                    this.e = new nsb((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.E = (char) 0;
                    this.F = (byte) 0;
                    this.G = false;
                    this.n = "";
                    this.K = li7.e1().getBoolean("design_voice_live_field", true);
                    this.M.clear();
                    this.N.clear();
                    this.O = 0L;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    this.r = SystemClock.elapsedRealtime();
                    b5 = 1;
                    this.c = (byte) 1;
                    ybf.a = this;
                    am.r(this.m0);
                    am.g3(this.m0, 250L);
                    lf4.b("VoiceLive: buffering: recorder tap on");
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
                    if (this.F == 2) {
                        str = "AudioRecorderV2";
                    } else {
                        str = "none";
                    }
                    sb3.append(str);
                    sb3.append(" (");
                    sb3.append(this.s - this.r);
                    sb3.append(" ms since start)");
                    lf4.b(sb3.toString());
                    s();
                    if (this.K) {
                        q();
                    } else {
                        c cVar3 = this.b;
                        bva bvaVar = cVar3.a.b2;
                        if (bvaVar != null) {
                            if (this.h == null) {
                                this.h = new gwc(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == bvaVar) {
                                i = bvaVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != bvaVar || (i >= 0 && bvaVar.indexOfChild(this.h) != i - 1)) {
                                am.E2(this.h);
                                if (a != null && a.getParent() == bvaVar) {
                                    i2 = bvaVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                gwc gwcVar = this.h;
                                if (i2 >= 0) {
                                    bvaVar.addView(gwcVar, i2, b1f.e(-1, -1, 80));
                                } else {
                                    bvaVar.addView(gwcVar, b1f.e(-1, -1, 80));
                                    lf4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            gwc gwcVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i14 = jwb.Pe;
                            int i15 = ChatActivityEnterView.W7;
                            gwcVar2.setAccent(chatActivityEnterView2.I0(i14) | (-16777216));
                            gwc gwcVar3 = this.h;
                            TextPaint textPaint = gwcVar3.d;
                            TextPaint textPaint2 = gwcVar3.c;
                            int i16 = jwb.d6;
                            ewb ewbVar = gwcVar3.b;
                            if (am.B(jwb.w0(i16, ewbVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            gwcVar3.j0 = z;
                            int w0 = jwb.w0(jwb.G6, ewbVar) | (-16777216);
                            gwcVar3.k0 = w0;
                            textPaint2.setColor(w0);
                            int i17 = gwcVar3.k0;
                            gwc.b2 = i17;
                            boolean z8 = gwcVar3.j0;
                            int i18 = gwcVar3.l0;
                            if (z8) {
                                f2 = vo2.f(0.12f, i18, -1);
                            } else {
                                f2 = vo2.f(0.32f, i18, i17);
                            }
                            gwc.a2 = f2;
                            gwc.c2 = am.M(7.0f);
                            int i19 = gwcVar3.k0;
                            if (gwcVar3.j0) {
                                f3 = 0.42f;
                            } else {
                                f3 = 0.36f;
                            }
                            textPaint.setColor(jwb.r1(f3, i19));
                            if (Build.VERSION.SDK_INT >= 31 && uma.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            gwcVar3.m0 = z2;
                            gwcVar3.r = 0;
                            Paint paint = gwcVar3.s;
                            if (gwcVar3.j0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            gwcVar3.n0 = "";
                            gwcVar3.B1 = -1;
                            gwcVar3.o0 = null;
                            gwcVar3.r0.clear();
                            gwcVar3.X0 = true;
                            gwcVar3.G0 = 0.0f;
                            gwcVar3.F0 = 0.0f;
                            gwcVar3.H0 = 0.0f;
                            gwcVar3.I0 = 0.0f;
                            gwcVar3.K0 = -1.0f;
                            gwcVar3.J0 = -1.0f;
                            gwcVar3.M0 = -1.0f;
                            gwcVar3.O0 = false;
                            gwcVar3.setStyleIcon(null);
                            gwcVar3.P0 = false;
                            gwcVar3.S0 = false;
                            gwcVar3.A1 = null;
                            gwcVar3.S1 = false;
                            gwcVar3.C1 = false;
                            gwcVar3.G1 = null;
                            gwcVar3.H1.clear();
                            textPaint2.setShader(null);
                            gwcVar3.V0 = 0L;
                            gwcVar3.W0 = 0.0f;
                            gwcVar3.D0 = true;
                            gwcVar3.a1 = 0.0f;
                            gwcVar3.b1 = 0.0f;
                            gwcVar3.c1 = true;
                            gwcVar3.d1 = 1.0f;
                            gwcVar3.e1 = 0.0f;
                            gwcVar3.o1 = -1;
                            Arrays.fill(gwcVar3.p1, 0.0f);
                            gwcVar3.Q = null;
                            gwcVar3.R = 0.0f;
                            gwcVar3.S = 0.0f;
                            gwcVar3.b0 = false;
                            gwcVar3.T.setEmpty();
                            gwcVar3.N = null;
                            ny nyVar = gwcVar3.O;
                            if (nyVar == null) {
                                nyVar = new ny(gwcVar3, textPaint.getTextSize());
                                gwcVar3.O = nyVar;
                            }
                            nyVar.i(gwcVar3.L, false);
                            gwcVar3.s0 = true;
                            gwcVar3.u0 = SystemClock.uptimeMillis();
                            gwcVar3.w0 = 0L;
                            gwcVar3.i0 = 0L;
                            gwcVar3.setVisibility(0);
                            gwcVar3.invalidate();
                            lf4.b("VoiceLive: overlay shown at index " + bvaVar.indexOfChild(this.h) + "/" + bvaVar.getChildCount());
                        }
                    }
                    gwc gwcVar4 = this.h;
                    if (gwcVar4 != null) {
                        gwcVar4.setDetected(this.J);
                    }
                    uvc uvcVar6 = this.L;
                    if (uvcVar6 != null) {
                        uvcVar6.setDetected(this.J);
                    }
                    uvc uvcVar7 = this.L;
                    if (uvcVar7 != null && this.K && (str2 = this.n0) != null) {
                        uvcVar7.setLanguage(str2);
                    }
                    c();
                    DictationAsr.e0(this.o0);
                    DictationAsr.j(this.o0);
                    u();
                    am.g3(this.l0, 1500L);
                }
            }
        }
    }

    public final void u() {
        long[] jArr = new long[2];
        String str = null;
        if (DictationAsr.T(jArr)) {
            str = jh6.a0(null, null, 2131744902, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        gwc gwcVar = this.h;
        if (gwcVar != null) {
            gwcVar.setPlaceholder(str);
        }
        uvc uvcVar = this.L;
        if (uvcVar != null && this.K) {
            uvcVar.setPlaceholder(str);
        }
    }

    public final void v(defpackage.lq3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dwc.v(lq3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
