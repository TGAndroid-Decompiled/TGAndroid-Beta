package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Build;
import android.os.SystemClock;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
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
public final class mqc implements lo3 {
    public static boolean p0;
    public static final HashMap q0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public String H;
    public String[] J;
    public boolean K;
    public eqc L;
    public long O;
    public long P;
    public boolean U;
    public mo3 V;
    public l7 Y;
    public int Z;
    public final Context a;
    public int a0;
    public final c b;
    public float b0;
    public cn3 d;
    public int d0;
    public tmb e;
    public mo3 f;
    public String g0;
    public pqc h;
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
    public final iqc I = new iqc(this, (byte) 0);
    public final ArrayList M = new ArrayList();
    public final ArrayList N = new ArrayList();
    public float Q = 0.0f;
    public float R = 1.0f;
    public float S = 0.0f;
    public float T = 1.0f;
    public final float[] W = new float[3];
    public final iqc X = new iqc(this, (byte) 1);
    public String c0 = "";
    public final int[] e0 = new int[2];
    public final int[] f0 = new int[2];
    public final fqc l0 = new fqc(this, (byte) 0);
    public final iqc m0 = new iqc(this, (byte) 2);
    public final fqc o0 = new fqc(this, (byte) 2);

    public mqc(Context context, c cVar) {
        this.a = context;
        this.b = cVar;
    }

    public static ArrayList x(String[] strArr, boolean z, gfc gfcVar) {
        String[] strArr2;
        gfc gfcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            xm3 N = DictationAsr.N(str);
            if (N != null) {
                strArr2 = N.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                gfcVar2 = gfcVar;
            } else {
                String i0 = DictationAsr.i0(N, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(ln3.R(strArr3[i4]));
                    if (!z && DictationAsr.A(str) && strArr3[i4].equals(i0)) {
                        i3 = i4;
                    }
                }
                gfcVar2 = gfcVar;
                arrayList.add(new jqc(ln3.S(i0), arrayList2, i3, new ip2(str, strArr3, gfcVar2, i2, (byte) 8)));
            }
            gfcVar = gfcVar2;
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
            StringBuilder p = km8.p("recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            Log.d("VoiceLive", p.toString());
            this.f = null;
            if (p5f.a == this) {
                p5f.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            pqc pqcVar = this.h;
            if (isEmpty) {
                if (pqcVar != null) {
                    pqcVar.m();
                }
            } else if (pqcVar != null) {
                pqcVar.setText(this.n);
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
        String e0 = DictationAsr.e0();
        if (e0 != null) {
            String L = ln3.L(e0);
            pqc pqcVar = this.h;
            if (pqcVar != null) {
                pqcVar.setLanguage(L);
            }
            eqc eqcVar = this.L;
            if (eqcVar != null && this.K) {
                this.n0 = L;
                eqcVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.K) {
                eqc eqcVar = this.L;
                if (eqcVar != null) {
                    eqcVar.setLevel(f);
                    return;
                }
                return;
            }
            pqc pqcVar = this.h;
            if (pqcVar != null) {
                pqcVar.setLevel(f);
            }
        }
    }

    @Override
    public final void f(String str) {
        h(-1, str);
    }

    public final void g() {
        ArrayList arrayList = this.M;
        ArrayList arrayList2 = this.N;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    @Override
    public final void h(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            pqc pqcVar = this.h;
            if (pqcVar != null) {
                pqcVar.t(i, str);
            }
        }
    }

    @Override
    public final void i(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = ln3.L(str);
        }
        pqc pqcVar = this.h;
        if (pqcVar != null && this.c == 2) {
            pqcVar.setLanguage(L);
        }
        eqc eqcVar = this.L;
        if (eqcVar != null && this.K && this.c == 2) {
            this.n0 = L;
            eqcVar.setLanguage(L);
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
                    long j5 = ((lqc) arrayList.get(i)).b;
                    if (((lqc) arrayList.get(i)).c >= 0) {
                        max = ((lqc) arrayList.get(i)).c;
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
        pqc pqcVar;
        eqc eqcVar;
        eqc eqcVar2;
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
                q0.remove(s());
            }
            if (this.c != 0) {
                StringBuilder p = km8.p("dispose (", str, ") state=");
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
                p.append(this.y);
                Log.d("VoiceLive", p.toString());
            }
            this.c = (byte) 0;
            this.H = null;
            gl.r(this.X);
            mo3 mo3Var = this.V;
            if (mo3Var != null) {
                mo3Var.c();
                this.V = null;
            }
            l(true);
            if (z2) {
                if (this.V == null) {
                    g();
                }
                kqc kqcVar = new kqc();
                ArrayList arrayList = kqcVar.a;
                ArrayList arrayList2 = this.M;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    lqc lqcVar = (lqc) obj;
                    lqc lqcVar2 = new lqc(lqcVar.a, lqcVar.b);
                    lqcVar2.c = lqcVar.c;
                    arrayList.add(lqcVar2);
                }
                ArrayList arrayList3 = this.N;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    lqc lqcVar3 = (lqc) obj2;
                    lqc lqcVar4 = new lqc(lqcVar3.a, lqcVar3.b);
                    lqcVar4.c = lqcVar3.c;
                    arrayList.add(lqcVar4);
                }
                kqcVar.b = this.P;
                kqcVar.c = this.Q;
                kqcVar.d = this.R;
                kqcVar.e = this.g0;
                kqcVar.g = this.h0;
                kqcVar.f = this.i0;
                kqcVar.h = this.j0;
                kqcVar.i = this.n0;
                q0.put(s(), kqcVar);
                StringBuilder sb = new StringBuilder("field: kept for the chat (");
                sb.append(arrayList.size());
                sb.append(" words");
                if (this.g0 != null) {
                    str2 = ", styled / edited";
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(")");
                Log.d("VoiceLive", sb.toString());
            }
            this.g0 = null;
            this.i0 = null;
            this.k0 = false;
            if (!z || (eqcVar2 = this.L) == null || !eqcVar2.R) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (eqcVar = this.L) != null && eqcVar.R) {
                eqcVar.R = false;
                eqcVar.f0 = -1;
                eqcVar.invalidate();
            }
            gl.r(this.I);
            DictationAsr.V(this.o0);
            gl.r(this.m0);
            gl.r(this.l0);
            if (p5f.a == this) {
                p5f.a = null;
            }
            mo3 mo3Var2 = this.f;
            if (mo3Var2 != null) {
                mo3Var2.c();
                this.f = null;
            }
            cn3 cn3Var = this.d;
            if (cn3Var != null) {
                cn3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (pqcVar = this.h) != null) {
                pqcVar.m();
            }
        }
    }

    public final void l(boolean z) {
        String obj;
        l7 l7Var = this.Y;
        if (l7Var == null) {
            return;
        }
        this.Y = null;
        if (l7Var.getText() == null) {
            obj = this.n;
        } else {
            obj = l7Var.getText().toString();
        }
        this.n = obj;
        this.g0 = obj.trim();
        this.h0 = b().size();
        if (z && this.L != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.L.D(arrayList, null, false);
        }
        if (l7Var.hasFocus()) {
            gl.u1(l7Var);
        }
        gl.C2(l7Var);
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
                StringBuilder sb = new StringBuilder("field: style ");
                c cVar = this.b;
                cVar.getClass();
                if (obj instanceof mm3) {
                    str = ((mm3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                Log.d("VoiceLive", sb.toString());
                cVar.f(obj, str2, new lz3(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    public final void n(String str) {
        boolean z;
        long j;
        if (this.c == 4) {
            z = true;
        } else {
            z = false;
        }
        k(str, false);
        eqc eqcVar = this.L;
        if (eqcVar == null) {
            return;
        }
        fmc fmcVar = new fmc(this, eqcVar, (byte) 7);
        if (z) {
            j = 470;
        } else {
            j = 60;
        }
        gl.e3(fmcVar, j);
    }

    public final void o(ByteBuffer byteBuffer, int i, int i2, int i3) {
        cn3 cn3Var = this.d;
        tmb tmbVar = this.e;
        if (cn3Var != null && tmbVar != null) {
            this.E = i2;
            this.F = i3;
            this.y++;
            this.w += i;
            int c = tmbVar.c(byteBuffer, i, i2);
            if (tmbVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    Log.w("VoiceLive", "recorder rate " + i2 + " Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) tmbVar.g;
                if (c > 0) {
                    synchronized (cn3Var.a) {
                        if (cn3Var.d) {
                            return;
                        }
                        cn3Var.a(c, bArr);
                        int i4 = c / 2;
                        for (int i5 = 0; i5 < i4; i5++) {
                            int i6 = i5 << 1;
                            double d = (short) ((bArr[i6] & 255) | (bArr[i6 + 1] << 8));
                            cn3Var.h = (d * d) + cn3Var.h;
                        }
                        int i7 = cn3Var.i + i4;
                        cn3Var.i = i7;
                        if (i7 >= 1600) {
                            double sqrt = Math.sqrt(cn3Var.h / Math.max(1, i7));
                            cn3Var.h = 0.0d;
                            cn3Var.i = 0;
                            ho3 ho3Var = cn3Var.g;
                            if (ho3Var != null) {
                                ho3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void p(mo3 mo3Var, String str, int i) {
        if (mo3Var == this.f || mo3Var == this.V) {
            if (!this.K) {
                h(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            w(mo3Var, str);
            q();
        }
    }

    public final void q() {
        int i;
        ArrayList b = b();
        l7 l7Var = this.Y;
        int i2 = 0;
        if (l7Var != null) {
            Editable text = l7Var.getText();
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
                    sb.append(((lqc) b.get(i4)).a);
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
                arrayList.add(((lqc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((lqc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            eqc eqcVar = this.L;
            if (eqcVar != null) {
                eqcVar.D(arrayList, null, false);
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
                arrayList2.add(((lqc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = j[i2];
                if (!j[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((lqc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        eqc eqcVar2 = this.L;
        if (eqcVar2 != null) {
            eqcVar2.D(arrayList2, Arrays.copyOf(zArr2, i6), this.U);
        }
    }

    public final void r() {
        int i;
        c cVar = this.b;
        jpa jpaVar = cVar.a.b2;
        if (jpaVar == null) {
            return;
        }
        if (this.L == null) {
            this.L = new eqc(this.a, cVar.a.K4, new i1d(this, jpaVar));
        }
        View a = cVar.a();
        if (this.L.getParent() != jpaVar) {
            gl.C2(this.L);
            if (a != null && a.getParent() == jpaVar) {
                i = jpaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            eqc eqcVar = this.L;
            if (i >= 0) {
                jpaVar.addView(eqcVar, i, que.c(-1.0f, -1));
            } else {
                jpaVar.addView(eqcVar, que.c(-1.0f, -1));
            }
        }
        this.L.K();
        this.L.setPaused(false);
        this.L.setListening(true);
        q();
        this.L.F();
        Log.d("VoiceLive", "field shown");
    }

    public final String s() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.R);
        sb.append(":");
        sb.append(cVar.a.F3);
        return sb.toString();
    }

    public final void t() {
        String[] strArr;
        if (DictationAsr.E()) {
            strArr = ln3.K0;
        } else {
            strArr = null;
        }
        this.J = strArr;
        pqc pqcVar = this.h;
        if (pqcVar != null) {
            pqcVar.setDetected(strArr);
        }
        eqc eqcVar = this.L;
        if (eqcVar != null) {
            eqcVar.setDetected(this.J);
        }
        z9b z9bVar = new z9b(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        mo3 mo3Var = new mo3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, z9bVar);
        z9bVar.b = mo3Var;
        this.f = mo3Var;
        mo3Var.w = this.d;
        mo3Var.l();
    }

    public final void u() {
        byte b;
        String str;
        String str2;
        int i;
        int i2;
        boolean z;
        int f;
        float f2;
        boolean z2;
        int i3;
        String str3;
        long j;
        long j2;
        kqc kqcVar;
        boolean z3;
        boolean z4;
        boolean z5;
        float f3;
        float f4;
        long j3;
        byte b2 = this.c;
        if (b2 != 3) {
            String str4 = "VoiceLive";
            if (b2 == 0 && ce7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c() && (kqcVar = (kqc) q0.get(s())) != null) {
                iqc iqcVar = this.m0;
                iqc iqcVar2 = this.X;
                float[] fArr = this.W;
                this.K = true;
                ArrayList arrayList = this.M;
                arrayList.clear();
                ArrayList arrayList2 = kqcVar.a;
                int size = arrayList2.size();
                for (int i4 = 0; i4 < size; i4++) {
                    lqc lqcVar = (lqc) arrayList2.get(i4);
                    lqc lqcVar2 = new lqc(lqcVar.a, lqcVar.b);
                    lqcVar2.c = lqcVar.c;
                    arrayList.add(lqcVar2);
                }
                long j4 = 0;
                this.N.clear();
                this.P = kqcVar.b;
                this.g0 = kqcVar.e;
                this.h0 = Math.min(kqcVar.g, arrayList.size());
                this.i0 = kqcVar.f;
                this.j0 = kqcVar.h;
                this.n0 = kqcVar.i;
                this.c = (byte) 4;
                this.Q = 0.0f;
                this.R = 1.0f;
                this.U = false;
                if (kqcVar.c <= 0.001f && kqcVar.d >= 0.999f) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (this.b.b(fArr) && (fArr[0] > 0.001f || fArr[1] < 0.999f)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z3 && !z4 && this.P > 0) {
                    float f5 = kqcVar.c;
                    this.Q = f5;
                    float f6 = kqcVar.d;
                    this.R = f6;
                    boolean[] j5 = j(arrayList, f5, f6);
                    float f7 = this.Q;
                    float f8 = (float) this.P;
                    long j6 = f7 * f8;
                    long j7 = this.R * f8;
                    ArrayList arrayList3 = new ArrayList();
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        if (j5[i5]) {
                            j3 = j7;
                        } else {
                            lqc lqcVar3 = (lqc) arrayList.get(i5);
                            j3 = j7;
                            long j8 = j4;
                            lqcVar3.b = Math.max(j8, lqcVar3.b - j6);
                            long j9 = lqcVar3.c;
                            if (j9 >= j8) {
                                lqcVar3.c = Math.max(j8, j9 - j6);
                            }
                            arrayList3.add(lqcVar3);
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
                } else if (z4) {
                    this.Q = fArr[0];
                    this.R = fArr[1];
                }
                Log.d("VoiceLive", "field: back with the chat (" + arrayList.size() + " words, " + this.P + " ms)");
                r();
                eqc eqcVar = this.L;
                if (eqcVar != null) {
                    eqcVar.setListening(false);
                    this.L.setPaused(true);
                    eqc eqcVar2 = this.L;
                    if (this.i0 != null) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    eqcVar2.setRevertShown(z5);
                    eqc eqcVar3 = this.L;
                    eqcVar3.F();
                    eqcVar3.W = 1.0f;
                    boolean z6 = eqcVar3.T;
                    if (z6) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    eqcVar3.a0 = f3;
                    if (z6) {
                        f4 = 1.0f;
                    } else {
                        f4 = 0.0f;
                    }
                    eqcVar3.U0 = f4;
                    eqcVar3.b0 = 0.0f;
                    eqcVar3.F0 = -1.0f;
                    eqcVar3.invalidate();
                    this.L.setLanguage(this.n0);
                    c();
                }
                q();
                gl.r(iqcVar2);
                gl.e3(iqcVar2, 50L);
                gl.r(iqcVar);
                gl.e3(iqcVar, 250L);
                return;
            }
            byte b3 = this.c;
            c cVar = this.b;
            if (b3 == 4) {
                if (cVar.d()) {
                    gl.r(this.X);
                    mo3 mo3Var = this.V;
                    if (mo3Var != null) {
                        this.V = null;
                        mo3Var.c();
                        g();
                    }
                    g();
                    float f9 = this.Q;
                    long j10 = this.P;
                    float f10 = (float) j10;
                    long j11 = f9 * f10;
                    float f11 = this.R;
                    long j12 = f10 * f11;
                    if (j10 > 0 && (f9 > 0.001f || f11 < 0.999f)) {
                        boolean[] j13 = j(this.M, f9, f11);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = 0;
                        while (i6 < this.M.size()) {
                            if (j13[i6]) {
                                j2 = j11;
                            } else {
                                lqc lqcVar4 = (lqc) this.M.get(i6);
                                j2 = j11;
                                lqcVar4.b = Math.max(0L, lqcVar4.b - j2);
                                long j14 = lqcVar4.c;
                                if (j14 >= 0) {
                                    lqcVar4.c = Math.max(0L, j14 - j2);
                                }
                                arrayList4.add(lqcVar4);
                            }
                            i6++;
                            j11 = j2;
                        }
                        long j15 = j11;
                        this.M.clear();
                        this.M.addAll(arrayList4);
                        this.O = Math.max(0L, j12 - j15);
                        StringBuilder o = km8.o(j15, "field: resumed after a trim ", "..");
                        o.append(j12);
                        o.append(" ms, ");
                        o.append(this.M.size());
                        o.append(" words kept");
                        Log.d("VoiceLive", o.toString());
                    } else {
                        this.O = j10;
                        Log.d("VoiceLive", "field: resumed at " + this.O + " ms");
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
                    this.d = new cn3();
                    this.e = new tmb((byte) 1);
                    p5f.a = this;
                    this.c = (byte) 2;
                    t();
                    eqc eqcVar4 = this.L;
                    if (eqcVar4 != null) {
                        eqcVar4.setPaused(false);
                        this.L.setListening(true);
                    }
                    c();
                    DictationAsr.V(this.o0);
                    DictationAsr.i(this.o0);
                    v();
                    q();
                    gl.r(this.m0);
                    gl.e3(this.m0, 250L);
                    return;
                } else if (!this.b.c()) {
                    k("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!o5f.a()) {
                if (this.c != 0) {
                    k("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.K && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.z().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        iqc iqcVar3 = this.X;
                        this.c = (byte) 4;
                        gl.r(this.l0);
                        cn3 cn3Var = this.d;
                        if (cn3Var != null) {
                            j = cn3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.P = this.O + j;
                        if (p5f.a == this) {
                            p5f.a = null;
                        }
                        mo3 mo3Var2 = this.f;
                        if (mo3Var2 != null) {
                            this.V = mo3Var2;
                            this.f = null;
                            cn3 cn3Var2 = this.d;
                            if (cn3Var2 != null) {
                                cn3Var2.d();
                            }
                            this.V.m();
                        } else {
                            g();
                        }
                        this.d = null;
                        this.e = null;
                        this.Q = 0.0f;
                        this.R = 1.0f;
                        this.U = false;
                        Log.d("VoiceLive", "field: paused at " + this.P + " ms, " + (this.N.size() + this.M.size()) + " words");
                        eqc eqcVar5 = this.L;
                        if (eqcVar5 != null) {
                            eqcVar5.setListening(false);
                            this.L.setPaused(true);
                        }
                        q();
                        gl.r(iqcVar3);
                        gl.e3(iqcVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    k("not recording", true);
                }
            } else {
                if (this.c == 0) {
                    if (p0) {
                        str = "VoiceLive";
                    } else {
                        p0 = true;
                        StringBuilder sb = new StringBuilder("resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                        StringBuilder sb2 = new StringBuilder();
                        int[] iArr = {1000, 12000};
                        int i7 = 0;
                        while (i7 < 2) {
                            int i8 = iArr[i7];
                            tmb tmbVar = new tmb((byte) 1);
                            ByteBuffer allocate = ByteBuffer.allocate(19200);
                            int i9 = 0;
                            while (i9 < 9600) {
                                int i10 = i7;
                                short sin = (short) (Math.sin(((i8 * 6.283185307179586d) * i9) / 48000.0d) * 16000.0d);
                                int i11 = i9 << 1;
                                allocate.put(i11, (byte) sin);
                                allocate.put(i11 + 1, (byte) (sin >> 8));
                                i9++;
                                str4 = str4;
                                i7 = i10;
                            }
                            int i12 = i7;
                            String str5 = str4;
                            int c = tmbVar.c(allocate, 19200, 48000);
                            byte[] bArr = (byte[]) tmbVar.g;
                            double d = 0.0d;
                            int i13 = 0;
                            for (int i14 = 200; i14 < c / 2; i14++) {
                                int i15 = i14 << 1;
                                double d2 = (short) ((bArr[i15] & 255) | (bArr[i15 + 1] << 8));
                                d += d2 * d2;
                                i13++;
                            }
                            sb2.append(i8);
                            sb2.append("Hz=");
                            sb2.append(String.format(Locale.US, "%.1f", Double.valueOf(Math.log10(Math.max(1.0E-9d, Math.sqrt(d / Math.max(1, i13)) / 11313.708498984759d)) * 20.0d)));
                            sb2.append("dB ");
                            i7 = i12 + 1;
                            str4 = str5;
                        }
                        sb.append(sb2.toString().trim());
                        str = str4;
                        Log.d(str, sb.toString());
                    }
                    this.d = new cn3();
                    this.e = new tmb((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.E = (char) 0;
                    this.F = (byte) 0;
                    this.G = false;
                    this.n = "";
                    this.K = ce7.e1().getBoolean("design_voice_live_field", true);
                    this.M.clear();
                    this.N.clear();
                    this.O = 0L;
                    this.Q = 0.0f;
                    this.R = 1.0f;
                    this.U = false;
                    this.r = SystemClock.elapsedRealtime();
                    b = 1;
                    this.c = (byte) 1;
                    p5f.a = this;
                    gl.r(this.m0);
                    gl.e3(this.m0, 250L);
                    Log.d(str, "buffering: recorder tap on");
                } else {
                    b = 1;
                    str = "VoiceLive";
                }
                if (this.c == b && this.b.a.W0()) {
                    this.c = (byte) 2;
                    this.n0 = null;
                    this.s = SystemClock.elapsedRealtime();
                    StringBuilder sb3 = new StringBuilder("locked → live: buffered ");
                    sb3.append((this.d.c() * 1000) / 32000);
                    sb3.append(" ms, chunks=");
                    sb3.append(this.y);
                    sb3.append(" rate=");
                    sb3.append((int) this.E);
                    sb3.append(" source=");
                    byte b4 = this.F;
                    if (b4 == 1) {
                        str2 = "MediaController";
                    } else if (b4 == 2) {
                        str2 = "AudioRecorderV2";
                    } else {
                        str2 = "none";
                    }
                    sb3.append(str2);
                    sb3.append(" (");
                    sb3.append(this.s - this.r);
                    sb3.append(" ms since start)");
                    Log.d(str, sb3.toString());
                    t();
                    if (this.K) {
                        r();
                    } else {
                        c cVar3 = this.b;
                        jpa jpaVar = cVar3.a.b2;
                        if (jpaVar != null) {
                            if (this.h == null) {
                                this.h = new pqc(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == jpaVar) {
                                i = jpaVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != jpaVar || (i >= 0 && jpaVar.indexOfChild(this.h) != i - 1)) {
                                gl.C2(this.h);
                                if (a != null && a.getParent() == jpaVar) {
                                    i2 = jpaVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                pqc pqcVar = this.h;
                                if (i2 >= 0) {
                                    jpaVar.addView(pqcVar, i2, que.e(-1, -1, 80));
                                } else {
                                    jpaVar.addView(pqcVar, que.e(-1, -1, 80));
                                    Log.w(str, "composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            pqc pqcVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i16 = pqb.Pe;
                            int i17 = ChatActivityEnterView.X7;
                            pqcVar2.setAccent(chatActivityEnterView2.J0(i16) | (-16777216));
                            pqc pqcVar3 = this.h;
                            TextPaint textPaint = pqcVar3.c;
                            int i18 = pqb.d6;
                            kqb kqbVar = pqcVar3.b;
                            if (gl.B(pqb.v0(i18, kqbVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            pqcVar3.h0 = z;
                            int v0 = pqb.v0(pqb.G6, kqbVar) | (-16777216);
                            pqcVar3.i0 = v0;
                            textPaint.setColor(v0);
                            int i19 = pqcVar3.i0;
                            pqc.Z1 = i19;
                            boolean z7 = pqcVar3.h0;
                            int i20 = pqcVar3.j0;
                            if (z7) {
                                f = en2.f(0.12f, i20, -1);
                            } else {
                                f = en2.f(0.32f, i20, i19);
                            }
                            pqc.Y1 = f;
                            pqc.a2 = gl.M(7.0f);
                            TextPaint textPaint2 = pqcVar3.d;
                            int i21 = pqcVar3.i0;
                            if (pqcVar3.h0) {
                                f2 = 0.42f;
                            } else {
                                f2 = 0.36f;
                            }
                            textPaint2.setColor(pqb.p1(f2, i21));
                            if (Build.VERSION.SDK_INT >= 31 && kha.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            pqcVar3.k0 = z2;
                            pqcVar3.r = 0;
                            Paint paint = pqcVar3.s;
                            if (pqcVar3.h0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            pqcVar3.l0 = "";
                            pqcVar3.z1 = -1;
                            pqcVar3.m0 = null;
                            pqcVar3.p0.clear();
                            pqcVar3.V0 = true;
                            pqcVar3.E0 = 0.0f;
                            pqcVar3.D0 = 0.0f;
                            pqcVar3.F0 = 0.0f;
                            pqcVar3.G0 = 0.0f;
                            pqcVar3.I0 = -1.0f;
                            pqcVar3.H0 = -1.0f;
                            pqcVar3.K0 = -1.0f;
                            pqcVar3.M0 = false;
                            pqcVar3.setStyleIcon(null);
                            pqcVar3.N0 = false;
                            pqcVar3.Q0 = false;
                            pqcVar3.y1 = null;
                            pqcVar3.Q1 = false;
                            pqcVar3.A1 = false;
                            pqcVar3.E1 = null;
                            pqcVar3.F1.clear();
                            textPaint.setShader(null);
                            pqcVar3.T0 = 0L;
                            pqcVar3.U0 = 0.0f;
                            pqcVar3.B0 = true;
                            pqcVar3.Y0 = 0.0f;
                            pqcVar3.Z0 = 0.0f;
                            pqcVar3.a1 = true;
                            pqcVar3.b1 = 1.0f;
                            pqcVar3.c1 = 0.0f;
                            pqcVar3.m1 = -1;
                            Arrays.fill(pqcVar3.n1, 0.0f);
                            pqcVar3.O = null;
                            pqcVar3.P = 0.0f;
                            pqcVar3.Q = 0.0f;
                            pqcVar3.W = false;
                            pqcVar3.R.setEmpty();
                            pqcVar3.setPlaceholder(null);
                            pqcVar3.q0 = true;
                            pqcVar3.s0 = SystemClock.uptimeMillis();
                            pqcVar3.u0 = 0L;
                            pqcVar3.g0 = 0L;
                            pqcVar3.setVisibility(0);
                            pqcVar3.invalidate();
                            Log.d(str, "overlay shown at index " + jpaVar.indexOfChild(this.h) + "/" + jpaVar.getChildCount());
                        }
                    }
                    pqc pqcVar4 = this.h;
                    if (pqcVar4 != null) {
                        pqcVar4.setDetected(this.J);
                    }
                    eqc eqcVar6 = this.L;
                    if (eqcVar6 != null) {
                        eqcVar6.setDetected(this.J);
                    }
                    eqc eqcVar7 = this.L;
                    if (eqcVar7 != null && this.K && (str3 = this.n0) != null) {
                        eqcVar7.setLanguage(str3);
                    }
                    c();
                    DictationAsr.V(this.o0);
                    DictationAsr.i(this.o0);
                    v();
                    gl.e3(this.l0, 1500L);
                }
            }
        }
    }

    public final void v() {
        long[] jArr = new long[2];
        String str = null;
        if (DictationAsr.L(jArr)) {
            str = sc6.a0(null, null, 2131744972, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        pqc pqcVar = this.h;
        if (pqcVar != null) {
            pqcVar.setPlaceholder(str);
        }
        eqc eqcVar = this.L;
        if (eqcVar != null && this.K) {
            eqcVar.setPlaceholder(str);
        }
    }

    public final void w(defpackage.mo3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mqc.w(mo3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
