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
public final class jyc implements br3 {
    public static boolean s0;
    public static final HashMap t0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public cr3 H;
    public ah2 I;
    public String K;
    public String[] M;
    public boolean N;
    public ayc O;
    public long R;
    public long S;
    public boolean X;
    public cr3 Y;
    public final Context a;
    public final c b;
    public n7 b0;
    public int c0;
    public qp3 d;
    public int d0;
    public mub e;
    public float e0;
    public cr3 f;
    public int g0;
    public myc h;
    public String j0;
    public int k0;
    public String l0;
    public boolean m0;
    public boolean n0;
    public String q0;
    public long r;
    public long s;
    public volatile long w;
    public volatile long x;
    public volatile int y;
    public byte c = 0;
    public String n = "";
    public final byc J = new byc(this, (byte) 0);
    public final eyc L = new eyc(this, (byte) 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public float T = 0.0f;
    public float U = 1.0f;
    public float V = 0.0f;
    public float W = 1.0f;
    public final float[] Z = new float[3];
    public final eyc a0 = new eyc(this, (byte) 1);
    public String f0 = "";
    public final int[] h0 = new int[2];
    public final int[] i0 = new int[2];
    public final byc o0 = new byc(this, (byte) 1);
    public final eyc p0 = new eyc(this, (byte) 2);
    public final byc r0 = new byc(this, (byte) 2);

    public jyc(Context context, c cVar) {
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

    public static ArrayList z(String[] strArr, boolean z, cnc cncVar) {
        String[] strArr2;
        cnc cncVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            jp3 Z = DictationAsr.Z(str);
            if (Z != null) {
                strArr2 = Z.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                cncVar2 = cncVar;
            } else {
                String A0 = DictationAsr.A0(Z, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(zp3.R(strArr3[i4]));
                    if (!z && DictationAsr.G(str) && strArr3[i4].equals(A0)) {
                        i3 = i4;
                    }
                }
                cncVar2 = cncVar;
                arrayList.add(new fyc(zp3.S(A0), arrayList2, i3, new kr2(str, strArr3, cncVar2, i2, (byte) 8)));
            }
            cncVar = cncVar2;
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
            StringBuilder p = ft8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            cg4.b(p.toString());
            this.f = null;
            if (fef.a == this) {
                fef.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            myc mycVar = this.h;
            if (isEmpty) {
                if (mycVar != null) {
                    mycVar.m();
                }
            } else if (mycVar != null) {
                mycVar.setText(this.n);
                this.h.setListening(false);
            }
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        ArrayList arrayList2 = this.Q;
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + size);
        arrayList3.addAll(arrayList);
        arrayList3.addAll(arrayList2);
        return arrayList3;
    }

    public final void c() {
        String v0 = DictationAsr.v0();
        if (v0 != null) {
            String L = zp3.L(v0);
            myc mycVar = this.h;
            if (mycVar != null) {
                mycVar.setLanguage(L);
            }
            ayc aycVar = this.O;
            if (aycVar != null && this.N) {
                this.q0 = L;
                aycVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.N) {
                ayc aycVar = this.O;
                if (aycVar != null) {
                    aycVar.setLevel(f);
                    return;
                }
                return;
            }
            myc mycVar = this.h;
            if (mycVar != null) {
                mycVar.setLevel(f);
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.P;
        ArrayList arrayList2 = this.Q;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
    }

    public final boolean[] g(ArrayList arrayList, float f, float f2) {
        long max;
        boolean z;
        boolean[] zArr = new boolean[arrayList.size()];
        if (this.c == 4) {
            long j = this.S;
            if (j > 0 && (f > 0.001f || f2 < 0.999f)) {
                float f3 = (float) j;
                long j2 = f * f3;
                long j3 = f2 * f3;
                int i = 0;
                long j4 = 0;
                while (i < arrayList.size()) {
                    long j5 = ((iyc) arrayList.get(i)).b;
                    if (((iyc) arrayList.get(i)).c >= 0) {
                        max = ((iyc) arrayList.get(i)).c;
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
    public final void h(String str) {
        k(-1, str);
    }

    public final void i(boolean z) {
        bm.r(this.J);
        ah2 ah2Var = this.I;
        cr3 cr3Var = this.H;
        this.I = null;
        this.H = null;
        if (ah2Var == null) {
            return;
        }
        if (z && cr3Var != null) {
            cg4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            cr3Var.c();
        }
        f();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            iyc iycVar = (iyc) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(iycVar.a);
        }
        ah2Var.a(o(0L, -1L, sb.toString()));
    }

    public final void j(String str, boolean z) {
        boolean z2;
        myc mycVar;
        ayc aycVar;
        ayc aycVar2;
        String str2;
        String str3;
        byte b = this.c;
        if (b != 0 || this.h != null || this.O != null) {
            if (this.N && b == 4 && this.b.c() && ("chat paused".equals(str) || "destroy".equals(str))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.N && this.c != 0 && !z2) {
                t0.remove(t());
            }
            if (this.c != 0) {
                StringBuilder p = ft8.p("VoiceLive: dispose (", str, ") state=");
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
                o40.q(this.y, p);
            }
            this.c = (byte) 0;
            this.K = null;
            bm.r(this.a0);
            cr3 cr3Var = this.Y;
            if (cr3Var != null) {
                cr3Var.c();
                this.Y = null;
            }
            m(true);
            if (z2) {
                if (this.Y == null) {
                    f();
                }
                gyc gycVar = new gyc();
                ArrayList arrayList = gycVar.a;
                ArrayList arrayList2 = this.P;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    iyc iycVar = (iyc) obj;
                    iyc iycVar2 = new iyc(iycVar.a, iycVar.b);
                    iycVar2.c = iycVar.c;
                    arrayList.add(iycVar2);
                }
                ArrayList arrayList3 = this.Q;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    iyc iycVar3 = (iyc) obj2;
                    iyc iycVar4 = new iyc(iycVar3.a, iycVar3.b);
                    iycVar4.c = iycVar3.c;
                    arrayList.add(iycVar4);
                }
                gycVar.b = this.S;
                gycVar.c = this.T;
                gycVar.d = this.U;
                gycVar.e = this.j0;
                gycVar.g = this.k0;
                gycVar.f = this.l0;
                gycVar.h = this.m0;
                gycVar.i = this.q0;
                t0.put(t(), gycVar);
                StringBuilder sb = new StringBuilder("VoiceLive: field: kept for the chat (");
                sb.append(arrayList.size());
                sb.append(" words");
                if (this.j0 != null) {
                    str2 = ", styled / edited";
                } else {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(")");
                cg4.b(sb.toString());
            }
            this.j0 = null;
            this.l0 = null;
            this.n0 = false;
            if (!z || (aycVar2 = this.O) == null || !aycVar2.Q) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (aycVar = this.O) != null && aycVar.Q) {
                aycVar.Q = false;
                aycVar.e0 = -1;
                aycVar.invalidate();
            }
            bm.r(this.L);
            DictationAsr.i0(this.r0);
            bm.r(this.p0);
            bm.r(this.o0);
            if (fef.a == this) {
                fef.a = null;
            }
            cr3 cr3Var2 = this.f;
            if (cr3Var2 != null) {
                cr3Var2.c();
                this.f = null;
            }
            qp3 qp3Var = this.d;
            if (qp3Var != null) {
                qp3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (mycVar = this.h) != null) {
                mycVar.m();
            }
        }
    }

    @Override
    public final void k(int i, String str) {
        if (this.c == 2) {
            if (str == null) {
                str = "";
            }
            this.n = str;
            myc mycVar = this.h;
            if (mycVar != null) {
                mycVar.t(i, str);
            }
        }
    }

    @Override
    public final void l(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = zp3.L(str);
        }
        myc mycVar = this.h;
        if (mycVar != null && this.c == 2) {
            mycVar.setLanguage(L);
        }
        ayc aycVar = this.O;
        if (aycVar != null && this.N && this.c == 2) {
            this.q0 = L;
            aycVar.setLanguage(L);
        }
    }

    public final void m(boolean z) {
        String obj;
        n7 n7Var = this.b0;
        if (n7Var == null) {
            return;
        }
        this.b0 = null;
        if (n7Var.getText() == null) {
            obj = this.n;
        } else {
            obj = n7Var.getText().toString();
        }
        this.n = obj;
        this.j0 = obj.trim();
        this.k0 = b().size();
        if (z && this.O != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.n);
            this.O.E(arrayList, null, false);
        }
        if (n7Var.hasFocus()) {
            bm.w1(n7Var);
        }
        bm.E2(n7Var);
    }

    public final void n(Object obj) {
        String str;
        if (obj != null && !this.n0 && this.O != null) {
            boolean z = false;
            if (this.b0 != null) {
                m(false);
            }
            String str2 = this.l0;
            if (str2 == null) {
                str2 = this.n.trim();
                this.l0 = str2;
                if (this.j0 != null) {
                    z = true;
                }
                this.m0 = z;
            }
            if (!str2.isEmpty()) {
                this.n0 = true;
                this.O.setBusy(true);
                StringBuilder sb = new StringBuilder("VoiceLive: field: style ");
                c cVar = this.b;
                cVar.getClass();
                if (obj instanceof uo3) {
                    str = ((uo3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                cg4.b(sb.toString());
                cVar.f(obj, str2, new d24(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    public final hyc o(long j, long j2, String str) {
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
            cg4.g(e, true);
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
        cg4.b(sb.toString());
        return new hyc(str2, iArr);
    }

    public final void p(int i, ByteBuffer byteBuffer) {
        qp3 qp3Var = this.d;
        mub mubVar = this.e;
        if (qp3Var != null && mubVar != null) {
            this.E = (char) 48000;
            this.F = (byte) 2;
            this.y++;
            this.w += i;
            int c = mubVar.c(i, byteBuffer);
            if (mubVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    cg4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) mubVar.g;
                if (c > 0) {
                    synchronized (qp3Var.a) {
                        if (qp3Var.d) {
                            return;
                        }
                        qp3Var.a(c, bArr);
                        int i2 = c / 2;
                        for (int i3 = 0; i3 < i2; i3++) {
                            int i4 = i3 << 1;
                            double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                            qp3Var.h = (d * d) + qp3Var.h;
                        }
                        int i5 = qp3Var.i + i2;
                        qp3Var.i = i5;
                        if (i5 >= 1600) {
                            double sqrt = Math.sqrt(qp3Var.h / Math.max(1, i5));
                            qp3Var.h = 0.0d;
                            qp3Var.i = 0;
                            xq3 xq3Var = qp3Var.g;
                            if (xq3Var != null) {
                                xq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void q(cr3 cr3Var, String str, int i) {
        if (cr3Var != null && cr3Var == this.H) {
            y(cr3Var, str);
        } else if (cr3Var == this.f || cr3Var == this.Y) {
            if (!this.N) {
                k(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            y(cr3Var, str);
            r();
        }
    }

    public final void r() {
        int i;
        ArrayList b = b();
        n7 n7Var = this.b0;
        int i2 = 0;
        if (n7Var != null) {
            Editable text = n7Var.getText();
            if (text != null) {
                int i3 = this.d0;
                String str = "";
                if (i3 < 0 || this.f0.length() + i3 != text.length() || !text.toString().substring(this.d0).equals(this.f0)) {
                    this.c0 = Math.min(this.g0, b.size());
                    this.d0 = text.length();
                    this.f0 = "";
                }
                if (this.c0 > b.size()) {
                    this.c0 = b.size();
                }
                this.g0 = b.size();
                StringBuilder sb = new StringBuilder();
                for (int i4 = this.c0; i4 < b.size(); i4++) {
                    if (sb.length() > 0) {
                        sb.append(' ');
                    }
                    sb.append(((iyc) b.get(i4)).a);
                }
                if (sb.length() != 0 || !this.f0.isEmpty()) {
                    if (sb.length() > 0 && (i = this.d0) > 0 && !Character.isWhitespace(text.charAt(i - 1))) {
                        i2 = 1;
                    }
                    if (sb.length() != 0) {
                        if (i2 != 0) {
                            str = " ";
                        }
                        str = str + ((Object) sb);
                    }
                    if (!str.equals(this.f0)) {
                        text.replace(this.d0, text.length(), str);
                        this.f0 = str;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        boolean[] zArr = null;
        if (this.j0 != null) {
            if (this.k0 > b.size()) {
                this.k0 = b.size();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.j0);
            StringBuilder sb2 = new StringBuilder(this.j0);
            for (int i5 = this.k0; i5 < b.size(); i5++) {
                arrayList.add(((iyc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((iyc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            ayc aycVar = this.O;
            if (aycVar != null) {
                aycVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] g = g(b, this.T, this.U);
        if (this.X) {
            zArr = g(b, this.V, this.W);
        }
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr2 = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (zArr == null || !zArr[i2] || !g[i2]) {
                arrayList2.add(((iyc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = g[i2];
                if (!g[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((iyc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        ayc aycVar2 = this.O;
        if (aycVar2 != null) {
            aycVar2.E(arrayList2, Arrays.copyOf(zArr2, i6), this.X);
        }
    }

    public final void s() {
        int i;
        c cVar = this.b;
        pwa pwaVar = cVar.a.b2;
        if (pwaVar == null) {
            return;
        }
        if (this.O == null) {
            this.O = new ayc(this.a, cVar.a.K4, new cia(this, pwaVar));
        }
        View a = cVar.a();
        if (this.O.getParent() != pwaVar) {
            bm.E2(this.O);
            if (a != null && a.getParent() == pwaVar) {
                i = pwaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            ayc aycVar = this.O;
            if (i >= 0) {
                pwaVar.addView(aycVar, i, l3f.c(-1.0f, -1));
            } else {
                pwaVar.addView(aycVar, l3f.c(-1.0f, -1));
            }
        }
        this.O.L();
        this.O.setPaused(false);
        this.O.setListening(true);
        r();
        this.O.G();
        cg4.b("VoiceLive: field shown");
    }

    public final String t() {
        StringBuilder sb = new StringBuilder();
        c cVar = this.b;
        sb.append(cVar.a.R);
        sb.append(":");
        sb.append(cVar.a.F3);
        return sb.toString();
    }

    public final void u() {
        String[] strArr;
        if (DictationAsr.O()) {
            strArr = zp3.L0;
        } else {
            strArr = null;
        }
        this.M = strArr;
        myc mycVar = this.h;
        if (mycVar != null) {
            mycVar.setDetected(strArr);
        }
        ayc aycVar = this.O;
        if (aycVar != null) {
            aycVar.setDetected(this.M);
        }
        ugc ugcVar = new ugc(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        cr3 cr3Var = new cr3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, ugcVar);
        ugcVar.b = cr3Var;
        this.f = cr3Var;
        cr3Var.B = this.d;
        cr3Var.o();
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
            if (b2 == 0 && oj7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                gyc gycVar = (gyc) t0.get(t());
                if (gycVar != null) {
                    eyc eycVar = this.p0;
                    eyc eycVar2 = this.a0;
                    float[] fArr = this.Z;
                    this.N = true;
                    ArrayList arrayList = this.P;
                    arrayList.clear();
                    ArrayList arrayList2 = gycVar.a;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        boolean z5 = z4;
                        iyc iycVar = (iyc) obj;
                        iyc iycVar2 = new iyc(iycVar.a, iycVar.b);
                        iycVar2.c = iycVar.c;
                        arrayList.add(iycVar2);
                        z4 = z5;
                    }
                    boolean z6 = z4;
                    long j4 = 0;
                    this.Q.clear();
                    this.S = gycVar.b;
                    this.j0 = gycVar.e;
                    this.k0 = Math.min(gycVar.g, arrayList.size());
                    this.l0 = gycVar.f;
                    this.m0 = gycVar.h;
                    this.q0 = gycVar.i;
                    this.c = (byte) 4;
                    this.T = 0.0f;
                    this.U = 1.0f;
                    this.X = false;
                    if (gycVar.c <= 0.001f && gycVar.d >= 0.999f) {
                        objArr = null;
                    } else {
                        objArr = z6 ? 1 : 0;
                    }
                    if (this.b.b(fArr) && (fArr[0] > 0.001f || fArr[z6 ? 1 : 0] < 0.999f)) {
                        objArr2 = z6 ? 1 : 0;
                    } else {
                        objArr2 = null;
                    }
                    if (objArr != null && objArr2 == null && this.S > 0) {
                        float f7 = gycVar.c;
                        this.T = f7;
                        float f8 = gycVar.d;
                        this.U = f8;
                        boolean[] g = g(arrayList, f7, f8);
                        float f9 = this.T;
                        float f10 = (float) this.S;
                        long j5 = f9 * f10;
                        long j6 = this.U * f10;
                        ArrayList arrayList3 = new ArrayList();
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            if (g[i5]) {
                                j3 = j6;
                            } else {
                                iyc iycVar3 = (iyc) arrayList.get(i5);
                                j3 = j6;
                                long j7 = j4;
                                iycVar3.b = Math.max(j7, iycVar3.b - j5);
                                long j8 = iycVar3.c;
                                if (j8 >= j7) {
                                    iycVar3.c = Math.max(j7, j8 - j5);
                                }
                                arrayList3.add(iycVar3);
                            }
                            i5++;
                            j6 = j3;
                            j4 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.S = Math.max(0L, j6 - j5);
                        this.T = 0.0f;
                        this.U = 1.0f;
                    } else if (objArr2 != null) {
                        this.T = fArr[0];
                        this.U = fArr[z6 ? 1 : 0];
                    }
                    cg4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.S + " ms)");
                    s();
                    ayc aycVar = this.O;
                    if (aycVar != null) {
                        aycVar.setListening(false);
                        this.O.setPaused(z6);
                        ayc aycVar2 = this.O;
                        if (this.l0 != null) {
                            z3 = true;
                        }
                        aycVar2.setRevertShown(z3);
                        ayc aycVar3 = this.O;
                        cia ciaVar = aycVar3.a;
                        aycVar3.G();
                        aycVar3.V = 1.0f;
                        boolean z7 = aycVar3.S;
                        if (z7) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        aycVar3.W = f4;
                        if (z7 && ciaVar.i()) {
                            f5 = 1.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        aycVar3.T0 = f5;
                        ciaVar.getClass();
                        if (oj7.e1().getBoolean("voice_field_save_text", true)) {
                            f6 = 1.0f;
                        } else {
                            f6 = 0.0f;
                        }
                        aycVar3.U0 = f6;
                        aycVar3.a0 = 0.0f;
                        aycVar3.E0 = -1.0f;
                        aycVar3.invalidate();
                        this.O.setLanguage(this.q0);
                        c();
                    }
                    r();
                    bm.r(eycVar2);
                    bm.g3(eycVar2, 50L);
                    bm.r(eycVar);
                    bm.g3(eycVar, 250L);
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
                    bm.r(this.a0);
                    cr3 cr3Var = this.Y;
                    if (cr3Var != null) {
                        this.Y = null;
                        cr3Var.c();
                        f();
                    }
                    f();
                    float f11 = this.T;
                    long j9 = this.S;
                    float f12 = (float) j9;
                    long j10 = f11 * f12;
                    float f13 = this.U;
                    long j11 = f12 * f13;
                    if (j9 > 0 && (f11 > 0.001f || f13 < f)) {
                        boolean[] g2 = g(this.P, f11, f13);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = 0;
                        while (i6 < this.P.size()) {
                            if (g2[i6]) {
                                j2 = j11;
                            } else {
                                iyc iycVar4 = (iyc) this.P.get(i6);
                                j2 = j11;
                                iycVar4.b = Math.max(0L, iycVar4.b - j10);
                                long j12 = iycVar4.c;
                                if (j12 >= 0) {
                                    iycVar4.c = Math.max(0L, j12 - j10);
                                }
                                arrayList4.add(iycVar4);
                            }
                            i6++;
                            j11 = j2;
                        }
                        long j13 = j11;
                        this.P.clear();
                        this.P.addAll(arrayList4);
                        this.R = Math.max(0L, j13 - j10);
                        StringBuilder o = ft8.o(j10, "VoiceLive: field: resumed after a trim ", "..");
                        o.append(j13);
                        o.append(" ms, ");
                        o.append(this.P.size());
                        o.append(" words kept");
                        cg4.b(o.toString());
                    } else {
                        this.R = j9;
                        cg4.b("VoiceLive: field: resumed at " + this.R + " ms");
                    }
                    this.T = 0.0f;
                    this.U = 1.0f;
                    this.X = false;
                    if (this.j0 != null) {
                        this.k0 = this.P.size();
                    }
                    if (this.b0 != null) {
                        int size2 = this.P.size();
                        this.g0 = size2;
                        this.c0 = size2;
                        this.d0 = this.b0.length();
                        this.f0 = "";
                    }
                    this.d = new qp3();
                    this.e = new mub((byte) 1);
                    fef.a = this;
                    this.c = (byte) 2;
                    u();
                    ayc aycVar4 = this.O;
                    if (aycVar4 != null) {
                        aycVar4.setPaused(false);
                        this.O.setListening(true);
                    }
                    c();
                    DictationAsr.i0(this.r0);
                    DictationAsr.j(this.r0);
                    x();
                    r();
                    bm.r(this.p0);
                    bm.g3(this.p0, 250L);
                    return;
                } else if (!this.b.c()) {
                    j("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!eef.a()) {
                if (this.c != 0) {
                    j("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.N && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.y().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        eyc eycVar3 = this.a0;
                        this.c = (byte) 4;
                        bm.r(this.o0);
                        qp3 qp3Var = this.d;
                        if (qp3Var != null) {
                            j = qp3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.S = this.R + j;
                        if (fef.a == this) {
                            fef.a = null;
                        }
                        cr3 cr3Var2 = this.f;
                        if (cr3Var2 != null) {
                            this.Y = cr3Var2;
                            this.f = null;
                            qp3 qp3Var2 = this.d;
                            if (qp3Var2 != null) {
                                qp3Var2.d();
                            }
                            this.Y.p();
                        } else {
                            f();
                        }
                        this.d = null;
                        this.e = null;
                        this.T = 0.0f;
                        this.U = 1.0f;
                        this.X = false;
                        cg4.b("VoiceLive: field: paused at " + this.S + " ms, " + (this.Q.size() + this.P.size()) + " words");
                        ayc aycVar5 = this.O;
                        if (aycVar5 != null) {
                            aycVar5.setListening(false);
                            this.O.setPaused(true);
                        }
                        r();
                        bm.r(eycVar3);
                        bm.g3(eycVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    j("not recording", true);
                }
            } else {
                byte b5 = 1;
                if (this.c == 0) {
                    if (!s0) {
                        s0 = true;
                        StringBuilder sb = new StringBuilder("VoiceLive: resampler self-test (expect 1000Hz≈0dB, 12000Hz<-50dB): ");
                        StringBuilder sb2 = new StringBuilder();
                        int[] iArr = {1000, 12000};
                        int i7 = 0;
                        while (i7 < b4) {
                            int i8 = iArr[i7];
                            mub mubVar = new mub((byte) 1);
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
                            int c = mubVar.c(19200, allocate);
                            byte[] bArr = (byte[]) mubVar.g;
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
                        cg4.b(sb.toString());
                    } else {
                        b = 2;
                    }
                    this.d = new qp3();
                    this.e = new mub((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.E = (char) 0;
                    this.F = (byte) 0;
                    this.G = false;
                    this.n = "";
                    if (this.I != null) {
                        i(true);
                    }
                    this.N = oj7.e1().getBoolean("design_voice_live_field", true);
                    this.P.clear();
                    this.Q.clear();
                    this.R = 0L;
                    this.T = 0.0f;
                    this.U = 1.0f;
                    this.X = false;
                    this.r = SystemClock.elapsedRealtime();
                    b5 = 1;
                    this.c = (byte) 1;
                    fef.a = this;
                    bm.r(this.p0);
                    bm.g3(this.p0, 250L);
                    cg4.b("VoiceLive: buffering: recorder tap on");
                } else {
                    b = 2;
                }
                if (this.c == b5 && this.b.a.V0()) {
                    this.c = b;
                    this.q0 = null;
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
                    cg4.b(sb3.toString());
                    u();
                    if (this.N) {
                        s();
                    } else {
                        c cVar3 = this.b;
                        pwa pwaVar = cVar3.a.b2;
                        if (pwaVar != null) {
                            if (this.h == null) {
                                this.h = new myc(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == pwaVar) {
                                i = pwaVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != pwaVar || (i >= 0 && pwaVar.indexOfChild(this.h) != i - 1)) {
                                bm.E2(this.h);
                                if (a != null && a.getParent() == pwaVar) {
                                    i2 = pwaVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                myc mycVar = this.h;
                                if (i2 >= 0) {
                                    pwaVar.addView(mycVar, i2, l3f.e(-1, -1, 80));
                                } else {
                                    pwaVar.addView(mycVar, l3f.e(-1, -1, 80));
                                    cg4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            myc mycVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i14 = gyb.Je;
                            int i15 = ChatActivityEnterView.U7;
                            mycVar2.setAccent(chatActivityEnterView2.I0(i14) | (-16777216));
                            myc mycVar3 = this.h;
                            TextPaint textPaint = mycVar3.d;
                            TextPaint textPaint2 = mycVar3.c;
                            int i16 = gyb.X5;
                            cyb cybVar = mycVar3.b;
                            if (bm.B(gyb.u0(i16, cybVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            mycVar3.j0 = z;
                            int u0 = gyb.u0(gyb.A6, cybVar) | (-16777216);
                            mycVar3.k0 = u0;
                            textPaint2.setColor(u0);
                            int i17 = mycVar3.k0;
                            myc.b2 = i17;
                            boolean z8 = mycVar3.j0;
                            int i18 = mycVar3.l0;
                            if (z8) {
                                f2 = hp2.f(0.12f, i18, -1);
                            } else {
                                f2 = hp2.f(0.32f, i18, i17);
                            }
                            myc.a2 = f2;
                            myc.c2 = bm.M(7.0f);
                            int i19 = mycVar3.k0;
                            if (mycVar3.j0) {
                                f3 = 0.42f;
                            } else {
                                f3 = 0.36f;
                            }
                            textPaint.setColor(gyb.p1(f3, i19));
                            if (Build.VERSION.SDK_INT >= 31 && joa.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            mycVar3.m0 = z2;
                            mycVar3.r = 0;
                            Paint paint = mycVar3.s;
                            if (mycVar3.j0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            mycVar3.n0 = "";
                            mycVar3.B1 = -1;
                            mycVar3.o0 = null;
                            mycVar3.r0.clear();
                            mycVar3.X0 = true;
                            mycVar3.G0 = 0.0f;
                            mycVar3.F0 = 0.0f;
                            mycVar3.H0 = 0.0f;
                            mycVar3.I0 = 0.0f;
                            mycVar3.K0 = -1.0f;
                            mycVar3.J0 = -1.0f;
                            mycVar3.M0 = -1.0f;
                            mycVar3.O0 = false;
                            mycVar3.setStyleIcon(null);
                            mycVar3.P0 = false;
                            mycVar3.S0 = false;
                            mycVar3.A1 = null;
                            mycVar3.S1 = false;
                            mycVar3.C1 = false;
                            mycVar3.G1 = null;
                            mycVar3.H1.clear();
                            textPaint2.setShader(null);
                            mycVar3.V0 = 0L;
                            mycVar3.W0 = 0.0f;
                            mycVar3.D0 = true;
                            mycVar3.a1 = 0.0f;
                            mycVar3.b1 = 0.0f;
                            mycVar3.c1 = true;
                            mycVar3.d1 = 1.0f;
                            mycVar3.e1 = 0.0f;
                            mycVar3.o1 = -1;
                            Arrays.fill(mycVar3.p1, 0.0f);
                            mycVar3.Q = null;
                            mycVar3.R = 0.0f;
                            mycVar3.S = 0.0f;
                            mycVar3.b0 = false;
                            mycVar3.T.setEmpty();
                            mycVar3.N = null;
                            oy oyVar = mycVar3.O;
                            if (oyVar == null) {
                                oyVar = new oy(mycVar3, textPaint.getTextSize());
                                mycVar3.O = oyVar;
                            }
                            oyVar.i(mycVar3.L, false);
                            mycVar3.s0 = true;
                            mycVar3.u0 = SystemClock.uptimeMillis();
                            mycVar3.w0 = 0L;
                            mycVar3.i0 = 0L;
                            mycVar3.setVisibility(0);
                            mycVar3.invalidate();
                            cg4.b("VoiceLive: overlay shown at index " + pwaVar.indexOfChild(this.h) + "/" + pwaVar.getChildCount());
                        }
                    }
                    myc mycVar4 = this.h;
                    if (mycVar4 != null) {
                        mycVar4.setDetected(this.M);
                    }
                    ayc aycVar6 = this.O;
                    if (aycVar6 != null) {
                        aycVar6.setDetected(this.M);
                    }
                    ayc aycVar7 = this.O;
                    if (aycVar7 != null && this.N && (str2 = this.q0) != null) {
                        aycVar7.setLanguage(str2);
                    }
                    c();
                    DictationAsr.i0(this.r0);
                    DictationAsr.j(this.r0);
                    x();
                    bm.g3(this.o0, 1500L);
                }
            }
        }
    }

    public final int[] w(long j, long j2, String str) {
        int max;
        ArrayList b = b();
        boolean[] g = g(b, this.T, this.U);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j3 = 0;
        for (int i = 0; i < b.size(); i++) {
            iyc iycVar = (iyc) b.get(i);
            long j4 = iycVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, iycVar.b - 900);
            }
            j3 = iycVar.b;
            if (!g[i]) {
                arrayList.add(A(iycVar.a));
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
            str = ki6.a0(null, null, 2131744886, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        myc mycVar = this.h;
        if (mycVar != null) {
            mycVar.setPlaceholder(str);
        }
        ayc aycVar = this.O;
        if (aycVar != null && this.N) {
            aycVar.setPlaceholder(str);
        }
    }

    public final void y(defpackage.cr3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jyc.y(cr3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
