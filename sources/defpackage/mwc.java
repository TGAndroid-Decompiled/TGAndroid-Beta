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
public final class mwc implements lq3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public String[] J;
    public boolean K;
    public dwc L;
    public long O;
    public long P;
    public boolean U;
    public mq3 V;
    public n7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public cp3 d;
    public int d0;
    public ssb e;
    public mq3 f;
    public String g0;
    public pwc h;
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
    public final iwc I = new iwc(this, (byte) 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public float Q = 0.0f;
    public float R = 1.0f;
    public float S = 0.0f;
    public float T = 1.0f;
    public final float[] W = new float[3];
    public final iwc X = new iwc(this, (byte) 1);
    public String c0 = "";
    public final int[] e0 = new int[2];
    public final int[] f0 = new int[2];
    public final ewc l0 = new ewc(this, (byte) 0);
    public final iwc m0 = new iwc(this, (byte) 2);
    public final ewc o0 = new ewc(this, (byte) 1);

    public mwc(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList w(String[] strArr, boolean z, glc glcVar) {
        String[] strArr2;
        glc glcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            vo3 V = DictationAsr.V(str);
            if (V != null) {
                strArr2 = V.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                glcVar2 = glcVar;
            } else {
                String v0 = DictationAsr.v0(V, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(lp3.R(strArr3[i4]));
                    if (!z && DictationAsr.E(str) && strArr3[i4].equals(v0)) {
                        i3 = i4;
                    }
                }
                glcVar2 = glcVar;
                arrayList.add(new jwc(lp3.S(v0), arrayList2, i3, new zq2(str, strArr3, glcVar2, i2, (byte) 8)));
            }
            glcVar = glcVar2;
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
            StringBuilder p = js8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            mf4.b(p.toString());
            this.f = null;
            if (gcf.a == this) {
                gcf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            pwc pwcVar = this.h;
            if (isEmpty) {
                if (pwcVar != null) {
                    pwcVar.m();
                }
            } else if (pwcVar != null) {
                pwcVar.setText(this.n);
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
            String L = lp3.L(q02);
            pwc pwcVar = this.h;
            if (pwcVar != null) {
                pwcVar.setLanguage(L);
            }
            dwc dwcVar = this.L;
            if (dwcVar != null && this.K) {
                this.n0 = L;
                dwcVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                dwc dwcVar = this.L;
                if (dwcVar != null) {
                    dwcVar.setLevel(f);
                    return;
                }
                return;
            }
            pwc pwcVar = this.h;
            if (pwcVar != null) {
                pwcVar.setLevel(f);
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
        i(-1, str);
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
                    long j5 = ((lwc) arrayList.get(i)).b;
                    if (((lwc) arrayList.get(i)).c >= 0) {
                        max = ((lwc) arrayList.get(i)).c;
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
    public final void i(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            pwc pwcVar = this.h;
            if (pwcVar != null) {
                pwcVar.t(i, str);
            }
        }
    }

    @Override
    public final void j(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = lp3.L(str);
        }
        pwc pwcVar = this.h;
        if (pwcVar != null && this.c == 2) {
            pwcVar.setLanguage(L);
        }
        dwc dwcVar = this.L;
        if (dwcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            dwcVar.setLanguage(L);
        }
    }

    public final void k(String str, boolean z) {
        boolean z2;
        pwc pwcVar;
        dwc dwcVar;
        dwc dwcVar2;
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
                StringBuilder p = js8.p("VoiceLive: dispose (", str, ") state=");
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
                k10.q(this.y, p);
            }
            this.c = (byte) 0;
            this.H = null;
            bm.r(this.X);
            mq3 mq3Var = this.V;
            if (mq3Var != null) {
                mq3Var.c();
                this.V = null;
            }
            l(true);
            if (z2) {
                if (this.V == null) {
                    f();
                }
                kwc kwcVar = new kwc();
                ArrayList arrayList = kwcVar.a;
                ArrayList arrayList2 = this.M;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    lwc lwcVar = (lwc) obj;
                    lwc lwcVar2 = new lwc(lwcVar.a, lwcVar.b);
                    lwcVar2.c = lwcVar.c;
                    arrayList.add(lwcVar2);
                }
                ArrayList arrayList3 = this.N;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    lwc lwcVar3 = (lwc) obj2;
                    lwc lwcVar4 = new lwc(lwcVar3.a, lwcVar3.b);
                    lwcVar4.c = lwcVar3.c;
                    arrayList.add(lwcVar4);
                }
                kwcVar.b = this.P;
                kwcVar.c = this.Q;
                kwcVar.d = this.R;
                kwcVar.e = this.g0;
                kwcVar.g = this.h0;
                kwcVar.f = this.i0;
                kwcVar.h = this.j0;
                kwcVar.i = this.n0;
                q0.put(r(), kwcVar);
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
                mf4.b(sb.toString());
            }
            this.g0 = null;
            this.i0 = null;
            this.k0 = false;
            if (!z || (dwcVar2 = this.L) == null || !dwcVar2.R) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (dwcVar = this.L) != null && dwcVar.R) {
                dwcVar.R = false;
                dwcVar.f0 = -1;
                dwcVar.invalidate();
            }
            bm.r(this.I);
            DictationAsr.e0(this.o0);
            bm.r(this.m0);
            bm.r(this.l0);
            if (gcf.a == this) {
                gcf.a = null;
            }
            mq3 mq3Var2 = this.f;
            if (mq3Var2 != null) {
                mq3Var2.c();
                this.f = null;
            }
            cp3 cp3Var = this.d;
            if (cp3Var != null) {
                cp3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (pwcVar = this.h) != null) {
                pwcVar.m();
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
            bm.w1(n7Var);
        }
        bm.E2(n7Var);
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
                if (obj instanceof io3) {
                    str = ((io3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                mf4.b(sb.toString());
                cVar.f(obj, str2, new p14(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    public final void n(ByteBuffer byteBuffer, int i, int i2, int i3) {
        cp3 cp3Var = this.d;
        ssb ssbVar = this.e;
        if (cp3Var != null && ssbVar != null) {
            this.E = i2;
            this.F = i3;
            this.y++;
            this.w += i;
            int c = ssbVar.c(byteBuffer, i, i2);
            if (ssbVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    mf4.l("VoiceLive: recorder rate " + i2 + " Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) ssbVar.g;
                if (c > 0) {
                    synchronized (cp3Var.a) {
                        if (cp3Var.d) {
                            return;
                        }
                        cp3Var.a(c, bArr);
                        int i4 = c / 2;
                        for (int i5 = 0; i5 < i4; i5++) {
                            int i6 = i5 << 1;
                            double d = (short) ((bArr[i6] & 255) | (bArr[i6 + 1] << 8));
                            cp3Var.h = (d * d) + cp3Var.h;
                        }
                        int i7 = cp3Var.i + i4;
                        cp3Var.i = i7;
                        if (i7 >= 1600) {
                            double sqrt = Math.sqrt(cp3Var.h / Math.max(1, i7));
                            cp3Var.h = 0.0d;
                            cp3Var.i = 0;
                            hq3 hq3Var = cp3Var.g;
                            if (hq3Var != null) {
                                hq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void o(mq3 mq3Var, String str, int i) {
        if (mq3Var == this.f || mq3Var == this.V) {
            if (!this.K) {
                i(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            v(mq3Var, str);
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
                    sb.append(((lwc) b.get(i4)).a);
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
                arrayList.add(((lwc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((lwc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            dwc dwcVar = this.L;
            if (dwcVar != null) {
                dwcVar.D(arrayList, null, false);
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
                arrayList2.add(((lwc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = h[i2];
                if (!h[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((lwc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        dwc dwcVar2 = this.L;
        if (dwcVar2 != null) {
            dwcVar2.D(arrayList2, Arrays.copyOf(zArr2, i6), this.U);
        }
    }

    public final void q() {
        int i;
        c cVar = this.b;
        hva hvaVar = cVar.a.b2;
        if (hvaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new dwc(this.a, cVar.a.K4, new uga(this, hvaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != hvaVar) {
            bm.E2(this.L);
            if (a != null && a.getParent() == hvaVar) {
                i = hvaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            dwc dwcVar = this.L;
            if (i >= 0) {
                hvaVar.addView(dwcVar, i, k1f.c(-1.0f, -1));
            } else {
                hvaVar.addView(dwcVar, k1f.c(-1.0f, -1));
            }
        }
        this.L.K();
        this.L.setPaused(false);
        this.L.setListening(true);
        p();
        this.L.F();
        mf4.b("VoiceLive: field shown");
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
            strArr = lp3.K0;
        } else {
            strArr = null;
        }
        this.J = strArr;
        pwc pwcVar = this.h;
        if (pwcVar != null) {
            pwcVar.setDetected(strArr);
        }
        dwc dwcVar = this.L;
        if (dwcVar != null) {
            dwcVar.setDetected(this.J);
        }
        vec vecVar = new vec(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        mq3 mq3Var = new mq3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, vecVar);
        vecVar.b = mq3Var;
        this.f = mq3Var;
        mq3Var.B = this.d;
        mq3Var.n();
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
            if (b2 == 0 && xi7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                kwc kwcVar = (kwc) q0.get(r());
                if (kwcVar != null) {
                    iwc iwcVar = this.m0;
                    iwc iwcVar2 = this.X;
                    float[] fArr = this.W;
                    this.K = true;
                    ArrayList arrayList = this.M;
                    arrayList.clear();
                    ArrayList arrayList2 = kwcVar.a;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        boolean z5 = z4;
                        lwc lwcVar = (lwc) obj;
                        lwc lwcVar2 = new lwc(lwcVar.a, lwcVar.b);
                        lwcVar2.c = lwcVar.c;
                        arrayList.add(lwcVar2);
                        z4 = z5;
                    }
                    boolean z6 = z4;
                    long j4 = 0;
                    this.N.clear();
                    this.P = kwcVar.b;
                    this.g0 = kwcVar.e;
                    this.h0 = Math.min(kwcVar.g, arrayList.size());
                    this.i0 = kwcVar.f;
                    this.j0 = kwcVar.h;
                    this.n0 = kwcVar.i;
                    this.c = (byte) 4;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    if (kwcVar.c <= 0.001f && kwcVar.d >= 0.999f) {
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
                        float f6 = kwcVar.c;
                        this.Q = f6;
                        float f7 = kwcVar.d;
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
                                lwc lwcVar3 = (lwc) arrayList.get(i5);
                                j3 = j6;
                                long j7 = j4;
                                lwcVar3.b = Math.max(j7, lwcVar3.b - j5);
                                long j8 = lwcVar3.c;
                                if (j8 >= j7) {
                                    lwcVar3.c = Math.max(j7, j8 - j5);
                                }
                                arrayList3.add(lwcVar3);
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
                    mf4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                    q();
                    dwc dwcVar = this.L;
                    if (dwcVar != null) {
                        dwcVar.setListening(false);
                        this.L.setPaused(z6);
                        dwc dwcVar2 = this.L;
                        if (this.i0 != null) {
                            z3 = true;
                        }
                        dwcVar2.setRevertShown(z3);
                        dwc dwcVar3 = this.L;
                        dwcVar3.F();
                        dwcVar3.W = 1.0f;
                        boolean z7 = dwcVar3.T;
                        if (z7) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        dwcVar3.a0 = f4;
                        if (z7) {
                            f5 = 1.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        dwcVar3.U0 = f5;
                        dwcVar3.b0 = 0.0f;
                        dwcVar3.F0 = -1.0f;
                        dwcVar3.invalidate();
                        this.L.setLanguage(this.n0);
                        c();
                    }
                    p();
                    bm.r(iwcVar2);
                    bm.g3(iwcVar2, 50L);
                    bm.r(iwcVar);
                    bm.g3(iwcVar, 250L);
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
                    bm.r(this.X);
                    mq3 mq3Var = this.V;
                    if (mq3Var != null) {
                        this.V = null;
                        mq3Var.c();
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
                                lwc lwcVar4 = (lwc) this.M.get(i6);
                                j2 = j11;
                                lwcVar4.b = Math.max(0L, lwcVar4.b - j10);
                                long j12 = lwcVar4.c;
                                if (j12 >= 0) {
                                    lwcVar4.c = Math.max(0L, j12 - j10);
                                }
                                arrayList4.add(lwcVar4);
                            }
                            i6++;
                            j11 = j2;
                        }
                        long j13 = j11;
                        this.M.clear();
                        this.M.addAll(arrayList4);
                        this.O = Math.max(0L, j13 - j10);
                        StringBuilder o = js8.o(j10, "VoiceLive: field: resumed after a trim ", "..");
                        o.append(j13);
                        o.append(" ms, ");
                        o.append(this.M.size());
                        o.append(" words kept");
                        mf4.b(o.toString());
                    } else {
                        this.O = j9;
                        mf4.b("VoiceLive: field: resumed at " + this.O + " ms");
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
                    this.d = new cp3();
                    this.e = new ssb((byte) 1);
                    gcf.a = this;
                    this.c = (byte) 2;
                    s();
                    dwc dwcVar4 = this.L;
                    if (dwcVar4 != null) {
                        dwcVar4.setPaused(false);
                        this.L.setListening(true);
                    }
                    c();
                    DictationAsr.e0(this.o0);
                    DictationAsr.j(this.o0);
                    u();
                    p();
                    bm.r(this.m0);
                    bm.g3(this.m0, 250L);
                    return;
                } else if (!this.b.c()) {
                    k("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!dcf.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.z().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        iwc iwcVar3 = this.X;
                        this.c = (byte) 4;
                        bm.r(this.l0);
                        cp3 cp3Var = this.d;
                        if (cp3Var != null) {
                            j = cp3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.P = this.O + j;
                        if (gcf.a == this) {
                            gcf.a = null;
                        }
                        mq3 mq3Var2 = this.f;
                        if (mq3Var2 != null) {
                            this.V = mq3Var2;
                            this.f = null;
                            cp3 cp3Var2 = this.d;
                            if (cp3Var2 != null) {
                                cp3Var2.d();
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
                        mf4.b("VoiceLive: field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        dwc dwcVar5 = this.L;
                        if (dwcVar5 != null) {
                            dwcVar5.setListening(false);
                            this.L.setPaused(true);
                        }
                        p();
                        bm.r(iwcVar3);
                        bm.g3(iwcVar3, 50L);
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
                            ssb ssbVar = new ssb((byte) 1);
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
                            int c = ssbVar.c(allocate, 19200, 48000);
                            byte[] bArr = (byte[]) ssbVar.g;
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
                        mf4.b(sb.toString());
                    } else {
                        b = 2;
                    }
                    this.d = new cp3();
                    this.e = new ssb((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.E = (char) 0;
                    this.F = (byte) 0;
                    this.G = false;
                    this.n = "";
                    this.K = xi7.e1().getBoolean("design_voice_live_field", true);
                    this.M.clear();
                    this.N.clear();
                    this.O = 0L;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    this.r = SystemClock.elapsedRealtime();
                    b5 = 1;
                    this.c = (byte) 1;
                    gcf.a = this;
                    bm.r(this.m0);
                    bm.g3(this.m0, 250L);
                    mf4.b("VoiceLive: buffering: recorder tap on");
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
                    mf4.b(sb3.toString());
                    s();
                    if (this.K) {
                        q();
                    } else {
                        c cVar3 = this.b;
                        hva hvaVar = cVar3.a.b2;
                        if (hvaVar != null) {
                            if (this.h == null) {
                                this.h = new pwc(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == hvaVar) {
                                i = hvaVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != hvaVar || (i >= 0 && hvaVar.indexOfChild(this.h) != i - 1)) {
                                bm.E2(this.h);
                                if (a != null && a.getParent() == hvaVar) {
                                    i2 = hvaVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                pwc pwcVar = this.h;
                                if (i2 >= 0) {
                                    hvaVar.addView(pwcVar, i2, k1f.e(-1, -1, 80));
                                } else {
                                    hvaVar.addView(pwcVar, k1f.e(-1, -1, 80));
                                    mf4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            pwc pwcVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i14 = nwb.Pe;
                            int i15 = ChatActivityEnterView.W7;
                            pwcVar2.setAccent(chatActivityEnterView2.I0(i14) | (-16777216));
                            pwc pwcVar3 = this.h;
                            TextPaint textPaint = pwcVar3.d;
                            TextPaint textPaint2 = pwcVar3.c;
                            int i16 = nwb.d6;
                            iwb iwbVar = pwcVar3.b;
                            if (bm.B(nwb.w0(i16, iwbVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            pwcVar3.j0 = z;
                            int w0 = nwb.w0(nwb.G6, iwbVar) | (-16777216);
                            pwcVar3.k0 = w0;
                            textPaint2.setColor(w0);
                            int i17 = pwcVar3.k0;
                            pwc.b2 = i17;
                            boolean z8 = pwcVar3.j0;
                            int i18 = pwcVar3.l0;
                            if (z8) {
                                f2 = vo2.f(0.12f, i18, -1);
                            } else {
                                f2 = vo2.f(0.32f, i18, i17);
                            }
                            pwc.a2 = f2;
                            pwc.c2 = bm.M(7.0f);
                            int i19 = pwcVar3.k0;
                            if (pwcVar3.j0) {
                                f3 = 0.42f;
                            } else {
                                f3 = 0.36f;
                            }
                            textPaint.setColor(nwb.r1(f3, i19));
                            if (Build.VERSION.SDK_INT >= 31 && bna.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            pwcVar3.m0 = z2;
                            pwcVar3.r = 0;
                            Paint paint = pwcVar3.s;
                            if (pwcVar3.j0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            pwcVar3.n0 = "";
                            pwcVar3.B1 = -1;
                            pwcVar3.o0 = null;
                            pwcVar3.r0.clear();
                            pwcVar3.X0 = true;
                            pwcVar3.G0 = 0.0f;
                            pwcVar3.F0 = 0.0f;
                            pwcVar3.H0 = 0.0f;
                            pwcVar3.I0 = 0.0f;
                            pwcVar3.K0 = -1.0f;
                            pwcVar3.J0 = -1.0f;
                            pwcVar3.M0 = -1.0f;
                            pwcVar3.O0 = false;
                            pwcVar3.setStyleIcon(null);
                            pwcVar3.P0 = false;
                            pwcVar3.S0 = false;
                            pwcVar3.A1 = null;
                            pwcVar3.S1 = false;
                            pwcVar3.C1 = false;
                            pwcVar3.G1 = null;
                            pwcVar3.H1.clear();
                            textPaint2.setShader(null);
                            pwcVar3.V0 = 0L;
                            pwcVar3.W0 = 0.0f;
                            pwcVar3.D0 = true;
                            pwcVar3.a1 = 0.0f;
                            pwcVar3.b1 = 0.0f;
                            pwcVar3.c1 = true;
                            pwcVar3.d1 = 1.0f;
                            pwcVar3.e1 = 0.0f;
                            pwcVar3.o1 = -1;
                            Arrays.fill(pwcVar3.p1, 0.0f);
                            pwcVar3.Q = null;
                            pwcVar3.R = 0.0f;
                            pwcVar3.S = 0.0f;
                            pwcVar3.b0 = false;
                            pwcVar3.T.setEmpty();
                            pwcVar3.N = null;
                            oy oyVar = pwcVar3.O;
                            if (oyVar == null) {
                                oyVar = new oy(pwcVar3, textPaint.getTextSize());
                                pwcVar3.O = oyVar;
                            }
                            oyVar.i(pwcVar3.L, false);
                            pwcVar3.s0 = true;
                            pwcVar3.u0 = SystemClock.uptimeMillis();
                            pwcVar3.w0 = 0L;
                            pwcVar3.i0 = 0L;
                            pwcVar3.setVisibility(0);
                            pwcVar3.invalidate();
                            mf4.b("VoiceLive: overlay shown at index " + hvaVar.indexOfChild(this.h) + "/" + hvaVar.getChildCount());
                        }
                    }
                    pwc pwcVar4 = this.h;
                    if (pwcVar4 != null) {
                        pwcVar4.setDetected(this.J);
                    }
                    dwc dwcVar6 = this.L;
                    if (dwcVar6 != null) {
                        dwcVar6.setDetected(this.J);
                    }
                    dwc dwcVar7 = this.L;
                    if (dwcVar7 != null && this.K && (str2 = this.n0) != null) {
                        dwcVar7.setLanguage(str2);
                    }
                    c();
                    DictationAsr.e0(this.o0);
                    DictationAsr.j(this.o0);
                    u();
                    bm.g3(this.l0, 1500L);
                }
            }
        }
    }

    public final void u() {
        long[] jArr = new long[2];
        String str = null;
        if (DictationAsr.T(jArr)) {
            str = kh6.a0(null, null, 2131744916, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        pwc pwcVar = this.h;
        if (pwcVar != null) {
            pwcVar.setPlaceholder(str);
        }
        dwc dwcVar = this.L;
        if (dwcVar != null && this.K) {
            dwcVar.setPlaceholder(str);
        }
    }

    public final void v(defpackage.mq3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mwc.v(mq3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
