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
public final class q1d implements er3 {
    public static boolean s0;
    public static final HashMap t0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public fr3 H;
    public ah2 I;
    public String K;
    public String[] M;
    public boolean N;
    public h1d O;
    public long R;
    public long S;
    public boolean X;
    public fr3 Y;
    public final Context a;
    public final c b;
    public n7 b0;
    public int c0;
    public tp3 d;
    public int d0;
    public swb e;
    public float e0;
    public fr3 f;
    public int g0;
    public t1d h;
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
    public final i1d J = new i1d(this, (byte) 0);
    public final l1d L = new l1d(this, (byte) 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public float T = 0.0f;
    public float U = 1.0f;
    public float V = 0.0f;
    public float W = 1.0f;
    public final float[] Z = new float[3];
    public final l1d a0 = new l1d(this, (byte) 1);
    public String f0 = "";
    public final int[] h0 = new int[2];
    public final int[] i0 = new int[2];
    public final i1d o0 = new i1d(this, (byte) 1);
    public final l1d p0 = new l1d(this, (byte) 2);
    public final i1d r0 = new i1d(this, (byte) 2);

    public q1d(Context context, c cVar) {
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

    public static ArrayList z(String[] strArr, boolean z, cqc cqcVar) {
        String[] strArr2;
        cqc cqcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            np3 j0 = DictationAsr.j0(str);
            if (j0 != null) {
                strArr2 = j0.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                cqcVar2 = cqcVar;
            } else {
                String M0 = DictationAsr.M0(j0, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(cq3.R(strArr3[i4]));
                    if (!z && DictationAsr.Q(str) && strArr3[i4].equals(M0)) {
                        i3 = i4;
                    }
                }
                cqcVar2 = cqcVar;
                arrayList.add(new m1d(cq3.S(M0), arrayList2, i3, new ir2(str, strArr3, cqcVar2, i2, (byte) 11)));
            }
            cqcVar = cqcVar2;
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
            StringBuilder p = vu8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            zf4.b(p.toString());
            this.f = null;
            if (khf.a == this) {
                khf.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            t1d t1dVar = this.h;
            if (isEmpty) {
                if (t1dVar != null) {
                    t1dVar.m();
                }
            } else if (t1dVar != null) {
                t1dVar.setText(this.n);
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
        String G0 = DictationAsr.G0();
        if (G0 != null) {
            String L = cq3.L(G0);
            t1d t1dVar = this.h;
            if (t1dVar != null) {
                t1dVar.setLanguage(L);
            }
            h1d h1dVar = this.O;
            if (h1dVar != null && this.N) {
                this.q0 = L;
                h1dVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.N) {
                h1d h1dVar = this.O;
                if (h1dVar != null) {
                    h1dVar.setLevel(f);
                    return;
                }
                return;
            }
            t1d t1dVar = this.h;
            if (t1dVar != null) {
                t1dVar.setLevel(f);
            }
        }
    }

    @Override
    public final void f(String str) {
        h(-1, str);
    }

    public final void g() {
        ArrayList arrayList = this.P;
        ArrayList arrayList2 = this.Q;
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
            t1d t1dVar = this.h;
            if (t1dVar != null) {
                t1dVar.t(i, str);
            }
        }
    }

    @Override
    public final void i(String str) {
        String L;
        if (str == null) {
            L = null;
        } else {
            L = cq3.L(str);
        }
        t1d t1dVar = this.h;
        if (t1dVar != null && this.c == 2) {
            t1dVar.setLanguage(L);
        }
        h1d h1dVar = this.O;
        if (h1dVar != null && this.N && this.c == 2) {
            this.q0 = L;
            h1dVar.setLanguage(L);
        }
    }

    public final boolean[] j(ArrayList arrayList, float f, float f2) {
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
                    long j5 = ((p1d) arrayList.get(i)).b;
                    if (((p1d) arrayList.get(i)).c >= 0) {
                        max = ((p1d) arrayList.get(i)).c;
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

    public final void k(boolean z) {
        bm.r(this.J);
        ah2 ah2Var = this.I;
        fr3 fr3Var = this.H;
        this.I = null;
        this.H = null;
        if (ah2Var == null) {
            return;
        }
        if (z && fr3Var != null) {
            zf4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            fr3Var.c();
        }
        g();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            p1d p1dVar = (p1d) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(p1dVar.a);
        }
        ah2Var.a(o(0L, -1L, sb.toString()));
    }

    public final void l(String str, boolean z) {
        boolean z2;
        t1d t1dVar;
        h1d h1dVar;
        h1d h1dVar2;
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
                StringBuilder p = vu8.p("VoiceLive: dispose (", str, ") state=");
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
            fr3 fr3Var = this.Y;
            if (fr3Var != null) {
                fr3Var.c();
                this.Y = null;
            }
            m(true);
            if (z2) {
                if (this.Y == null) {
                    g();
                }
                n1d n1dVar = new n1d();
                ArrayList arrayList = n1dVar.a;
                ArrayList arrayList2 = this.P;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    p1d p1dVar = (p1d) obj;
                    p1d p1dVar2 = new p1d(p1dVar.a, p1dVar.b);
                    p1dVar2.c = p1dVar.c;
                    arrayList.add(p1dVar2);
                }
                ArrayList arrayList3 = this.Q;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    p1d p1dVar3 = (p1d) obj2;
                    p1d p1dVar4 = new p1d(p1dVar3.a, p1dVar3.b);
                    p1dVar4.c = p1dVar3.c;
                    arrayList.add(p1dVar4);
                }
                n1dVar.b = this.S;
                n1dVar.c = this.T;
                n1dVar.d = this.U;
                n1dVar.e = this.j0;
                n1dVar.g = this.k0;
                n1dVar.f = this.l0;
                n1dVar.h = this.m0;
                n1dVar.i = this.q0;
                t0.put(t(), n1dVar);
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
                zf4.b(sb.toString());
            }
            this.j0 = null;
            this.l0 = null;
            this.n0 = false;
            if (!z || (h1dVar2 = this.O) == null || !h1dVar2.Q) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (h1dVar = this.O) != null && h1dVar.Q) {
                h1dVar.Q = false;
                h1dVar.e0 = -1;
                h1dVar.invalidate();
            }
            bm.r(this.L);
            DictationAsr.t0(this.r0);
            bm.r(this.p0);
            bm.r(this.o0);
            if (khf.a == this) {
                khf.a = null;
            }
            fr3 fr3Var2 = this.f;
            if (fr3Var2 != null) {
                fr3Var2.c();
                this.f = null;
            }
            tp3 tp3Var = this.d;
            if (tp3Var != null) {
                tp3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (t1dVar = this.h) != null) {
                t1dVar.m();
            }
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
            bm.x1(n7Var);
        }
        bm.F2(n7Var);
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
                if (obj instanceof vo3) {
                    str = ((vo3) obj).a();
                } else {
                    str = null;
                }
                sb.append(str);
                sb.append(" in place on ");
                sb.append(str2.length());
                sb.append(" chars");
                zf4.b(sb.toString());
                cVar.f(obj, str2, new c24(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    public final o1d o(long j, long j2, String str) {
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
            zf4.g(e, true);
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
        zf4.b(sb.toString());
        return new o1d(str2, iArr);
    }

    public final void p(int i, ByteBuffer byteBuffer) {
        tp3 tp3Var = this.d;
        swb swbVar = this.e;
        if (tp3Var != null && swbVar != null) {
            this.E = (char) 48000;
            this.F = (byte) 2;
            this.y++;
            this.w += i;
            int c = swbVar.c(i, byteBuffer);
            if (swbVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    zf4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) swbVar.g;
                if (c > 0) {
                    synchronized (tp3Var.a) {
                        if (tp3Var.d) {
                            return;
                        }
                        tp3Var.a(c, bArr);
                        int i2 = c / 2;
                        for (int i3 = 0; i3 < i2; i3++) {
                            int i4 = i3 << 1;
                            double d = (short) ((bArr[i4] & 255) | (bArr[i4 + 1] << 8));
                            tp3Var.h = (d * d) + tp3Var.h;
                        }
                        int i5 = tp3Var.i + i2;
                        tp3Var.i = i5;
                        if (i5 >= 1600) {
                            double sqrt = Math.sqrt(tp3Var.h / Math.max(1, i5));
                            tp3Var.h = 0.0d;
                            tp3Var.i = 0;
                            ar3 ar3Var = tp3Var.g;
                            if (ar3Var != null) {
                                ar3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void q(fr3 fr3Var, String str, int i) {
        if (fr3Var != null && fr3Var == this.H) {
            y(fr3Var, str);
        } else if (fr3Var == this.f || fr3Var == this.Y) {
            if (!this.N) {
                h(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            y(fr3Var, str);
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
                    sb.append(((p1d) b.get(i4)).a);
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
                arrayList.add(((p1d) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((p1d) b.get(i5)).a);
            }
            this.n = sb2.toString();
            h1d h1dVar = this.O;
            if (h1dVar != null) {
                h1dVar.E(arrayList, null, false);
                return;
            }
            return;
        }
        boolean[] j = j(b, this.T, this.U);
        if (this.X) {
            zArr = j(b, this.V, this.W);
        }
        StringBuilder sb3 = new StringBuilder();
        ArrayList arrayList2 = new ArrayList(b.size());
        boolean[] zArr2 = new boolean[b.size()];
        int i6 = 0;
        while (i2 < b.size()) {
            if (zArr == null || !zArr[i2] || !j[i2]) {
                arrayList2.add(((p1d) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = j[i2];
                if (!j[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((p1d) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        h1d h1dVar2 = this.O;
        if (h1dVar2 != null) {
            h1dVar2.E(arrayList2, Arrays.copyOf(zArr2, i6), this.X);
        }
    }

    public final void s() {
        int i;
        c cVar = this.b;
        oya oyaVar = cVar.a.b2;
        if (oyaVar == null) {
            return;
        }
        if (this.O == null) {
            this.O = new h1d(this.a, cVar.a.K4, new yja(this, oyaVar));
        }
        View a = cVar.a();
        if (this.O.getParent() != oyaVar) {
            bm.F2(this.O);
            if (a != null && a.getParent() == oyaVar) {
                i = oyaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            h1d h1dVar = this.O;
            if (i >= 0) {
                oyaVar.addView(h1dVar, i, o6f.c(-1.0f, -1));
            } else {
                oyaVar.addView(h1dVar, o6f.c(-1.0f, -1));
            }
        }
        this.O.L();
        this.O.setPaused(false);
        this.O.setListening(true);
        r();
        this.O.G();
        zf4.b("VoiceLive: field shown");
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
        if (DictationAsr.Y()) {
            strArr = cq3.L0;
        } else {
            strArr = null;
        }
        this.M = strArr;
        t1d t1dVar = this.h;
        if (t1dVar != null) {
            t1dVar.setDetected(strArr);
        }
        h1d h1dVar = this.O;
        if (h1dVar != null) {
            h1dVar.setDetected(this.M);
        }
        zob zobVar = new zob(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        fr3 fr3Var = new fr3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, zobVar);
        zobVar.b = fr3Var;
        this.f = fr3Var;
        fr3Var.B = this.d;
        fr3Var.o();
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
            if (b2 == 0 && pk7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                n1d n1dVar = (n1d) t0.get(t());
                if (n1dVar != null) {
                    l1d l1dVar = this.p0;
                    l1d l1dVar2 = this.a0;
                    float[] fArr = this.Z;
                    this.N = true;
                    ArrayList arrayList = this.P;
                    arrayList.clear();
                    ArrayList arrayList2 = n1dVar.a;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        boolean z5 = z4;
                        p1d p1dVar = (p1d) obj;
                        p1d p1dVar2 = new p1d(p1dVar.a, p1dVar.b);
                        p1dVar2.c = p1dVar.c;
                        arrayList.add(p1dVar2);
                        z4 = z5;
                    }
                    boolean z6 = z4;
                    long j4 = 0;
                    this.Q.clear();
                    this.S = n1dVar.b;
                    this.j0 = n1dVar.e;
                    this.k0 = Math.min(n1dVar.g, arrayList.size());
                    this.l0 = n1dVar.f;
                    this.m0 = n1dVar.h;
                    this.q0 = n1dVar.i;
                    this.c = (byte) 4;
                    this.T = 0.0f;
                    this.U = 1.0f;
                    this.X = false;
                    if (n1dVar.c <= 0.001f && n1dVar.d >= 0.999f) {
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
                        float f7 = n1dVar.c;
                        this.T = f7;
                        float f8 = n1dVar.d;
                        this.U = f8;
                        boolean[] j5 = j(arrayList, f7, f8);
                        float f9 = this.T;
                        float f10 = (float) this.S;
                        long j6 = f9 * f10;
                        long j7 = this.U * f10;
                        ArrayList arrayList3 = new ArrayList();
                        int i5 = 0;
                        while (i5 < arrayList.size()) {
                            if (j5[i5]) {
                                j3 = j7;
                            } else {
                                p1d p1dVar3 = (p1d) arrayList.get(i5);
                                j3 = j7;
                                long j8 = j4;
                                p1dVar3.b = Math.max(j8, p1dVar3.b - j6);
                                long j9 = p1dVar3.c;
                                if (j9 >= j8) {
                                    p1dVar3.c = Math.max(j8, j9 - j6);
                                }
                                arrayList3.add(p1dVar3);
                            }
                            i5++;
                            j7 = j3;
                            j4 = 0;
                        }
                        arrayList.clear();
                        arrayList.addAll(arrayList3);
                        this.S = Math.max(0L, j7 - j6);
                        this.T = 0.0f;
                        this.U = 1.0f;
                    } else if (objArr2 != null) {
                        this.T = fArr[0];
                        this.U = fArr[z6 ? 1 : 0];
                    }
                    zf4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.S + " ms)");
                    s();
                    h1d h1dVar = this.O;
                    if (h1dVar != null) {
                        h1dVar.setListening(false);
                        this.O.setPaused(z6);
                        h1d h1dVar2 = this.O;
                        if (this.l0 != null) {
                            z3 = true;
                        }
                        h1dVar2.setRevertShown(z3);
                        h1d h1dVar3 = this.O;
                        yja yjaVar = h1dVar3.a;
                        h1dVar3.G();
                        h1dVar3.V = 1.0f;
                        boolean z7 = h1dVar3.S;
                        if (z7) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        h1dVar3.W = f4;
                        if (z7 && yjaVar.k()) {
                            f5 = 1.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        h1dVar3.T0 = f5;
                        yjaVar.getClass();
                        if (pk7.e1().getBoolean("voice_field_save_text", true)) {
                            f6 = 1.0f;
                        } else {
                            f6 = 0.0f;
                        }
                        h1dVar3.U0 = f6;
                        h1dVar3.a0 = 0.0f;
                        h1dVar3.E0 = -1.0f;
                        h1dVar3.invalidate();
                        this.O.setLanguage(this.q0);
                        c();
                    }
                    r();
                    bm.r(l1dVar2);
                    bm.h3(l1dVar2, 50L);
                    bm.r(l1dVar);
                    bm.h3(l1dVar, 250L);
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
                    fr3 fr3Var = this.Y;
                    if (fr3Var != null) {
                        this.Y = null;
                        fr3Var.c();
                        g();
                    }
                    g();
                    float f11 = this.T;
                    long j10 = this.S;
                    float f12 = (float) j10;
                    long j11 = f11 * f12;
                    float f13 = this.U;
                    long j12 = f12 * f13;
                    if (j10 > 0 && (f11 > 0.001f || f13 < f)) {
                        boolean[] j13 = j(this.P, f11, f13);
                        ArrayList arrayList4 = new ArrayList();
                        int i6 = 0;
                        while (i6 < this.P.size()) {
                            if (j13[i6]) {
                                j2 = j12;
                            } else {
                                p1d p1dVar4 = (p1d) this.P.get(i6);
                                j2 = j12;
                                p1dVar4.b = Math.max(0L, p1dVar4.b - j11);
                                long j14 = p1dVar4.c;
                                if (j14 >= 0) {
                                    p1dVar4.c = Math.max(0L, j14 - j11);
                                }
                                arrayList4.add(p1dVar4);
                            }
                            i6++;
                            j12 = j2;
                        }
                        long j15 = j12;
                        this.P.clear();
                        this.P.addAll(arrayList4);
                        this.R = Math.max(0L, j15 - j11);
                        StringBuilder o = vu8.o(j11, "VoiceLive: field: resumed after a trim ", "..");
                        o.append(j15);
                        o.append(" ms, ");
                        o.append(this.P.size());
                        o.append(" words kept");
                        zf4.b(o.toString());
                    } else {
                        this.R = j10;
                        zf4.b("VoiceLive: field: resumed at " + this.R + " ms");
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
                    this.d = new tp3();
                    this.e = new swb((byte) 1);
                    khf.a = this;
                    this.c = (byte) 2;
                    u();
                    h1d h1dVar4 = this.O;
                    if (h1dVar4 != null) {
                        h1dVar4.setPaused(false);
                        this.O.setListening(true);
                    }
                    c();
                    DictationAsr.t0(this.r0);
                    DictationAsr.p(this.r0);
                    x();
                    r();
                    bm.r(this.p0);
                    bm.h3(this.p0, 250L);
                    return;
                } else if (!this.b.c()) {
                    l("draft gone", true);
                    return;
                } else {
                    return;
                }
            }
            ChatActivityEnterView chatActivityEnterView = cVar.a;
            if (!jhf.a()) {
                if (this.c != 0) {
                    l("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.N && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.y().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        l1d l1dVar3 = this.a0;
                        this.c = (byte) 4;
                        bm.r(this.o0);
                        tp3 tp3Var = this.d;
                        if (tp3Var != null) {
                            j = tp3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.S = this.R + j;
                        if (khf.a == this) {
                            khf.a = null;
                        }
                        fr3 fr3Var2 = this.f;
                        if (fr3Var2 != null) {
                            this.Y = fr3Var2;
                            this.f = null;
                            tp3 tp3Var2 = this.d;
                            if (tp3Var2 != null) {
                                tp3Var2.d();
                            }
                            this.Y.p();
                        } else {
                            g();
                        }
                        this.d = null;
                        this.e = null;
                        this.T = 0.0f;
                        this.U = 1.0f;
                        this.X = false;
                        zf4.b("VoiceLive: field: paused at " + this.S + " ms, " + (this.Q.size() + this.P.size()) + " words");
                        h1d h1dVar5 = this.O;
                        if (h1dVar5 != null) {
                            h1dVar5.setListening(false);
                            this.O.setPaused(true);
                        }
                        r();
                        bm.r(l1dVar3);
                        bm.h3(l1dVar3, 50L);
                        return;
                    }
                }
                if (this.c != 0) {
                    l("not recording", true);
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
                            swb swbVar = new swb((byte) 1);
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
                            int c = swbVar.c(19200, allocate);
                            byte[] bArr = (byte[]) swbVar.g;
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
                        zf4.b(sb.toString());
                    } else {
                        b = 2;
                    }
                    this.d = new tp3();
                    this.e = new swb((byte) 1);
                    this.x = 0L;
                    this.w = 0L;
                    this.y = 0;
                    this.E = (char) 0;
                    this.F = (byte) 0;
                    this.G = false;
                    this.n = "";
                    if (this.I != null) {
                        k(true);
                    }
                    this.N = pk7.e1().getBoolean("design_voice_live_field", true);
                    this.P.clear();
                    this.Q.clear();
                    this.R = 0L;
                    this.T = 0.0f;
                    this.U = 1.0f;
                    this.X = false;
                    this.r = SystemClock.elapsedRealtime();
                    b5 = 1;
                    this.c = (byte) 1;
                    khf.a = this;
                    bm.r(this.p0);
                    bm.h3(this.p0, 250L);
                    zf4.b("VoiceLive: buffering: recorder tap on");
                } else {
                    b = 2;
                }
                if (this.c == b5 && this.b.a.W0()) {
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
                    zf4.b(sb3.toString());
                    u();
                    if (this.N) {
                        s();
                    } else {
                        c cVar3 = this.b;
                        oya oyaVar = cVar3.a.b2;
                        if (oyaVar != null) {
                            if (this.h == null) {
                                this.h = new t1d(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == oyaVar) {
                                i = oyaVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != oyaVar || (i >= 0 && oyaVar.indexOfChild(this.h) != i - 1)) {
                                bm.F2(this.h);
                                if (a != null && a.getParent() == oyaVar) {
                                    i2 = oyaVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                t1d t1dVar = this.h;
                                if (i2 >= 0) {
                                    oyaVar.addView(t1dVar, i2, o6f.e(-1, -1, 80));
                                } else {
                                    oyaVar.addView(t1dVar, o6f.e(-1, -1, 80));
                                    zf4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            t1d t1dVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i14 = p0c.Je;
                            int i15 = ChatActivityEnterView.V7;
                            t1dVar2.setAccent(chatActivityEnterView2.J0(i14) | (-16777216));
                            t1d t1dVar3 = this.h;
                            TextPaint textPaint = t1dVar3.d;
                            TextPaint textPaint2 = t1dVar3.c;
                            int i16 = p0c.X5;
                            k0c k0cVar = t1dVar3.b;
                            if (bm.B(p0c.u0(i16, k0cVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            t1dVar3.j0 = z;
                            int u0 = p0c.u0(p0c.A6, k0cVar) | (-16777216);
                            t1dVar3.k0 = u0;
                            textPaint2.setColor(u0);
                            int i17 = t1dVar3.k0;
                            t1d.b2 = i17;
                            boolean z8 = t1dVar3.j0;
                            int i18 = t1dVar3.l0;
                            if (z8) {
                                f2 = fp2.f(0.12f, i18, -1);
                            } else {
                                f2 = fp2.f(0.32f, i18, i17);
                            }
                            t1d.a2 = f2;
                            t1d.c2 = bm.M(7.0f);
                            int i19 = t1dVar3.k0;
                            if (t1dVar3.j0) {
                                f3 = 0.42f;
                            } else {
                                f3 = 0.36f;
                            }
                            textPaint.setColor(p0c.p1(f3, i19));
                            if (Build.VERSION.SDK_INT >= 31 && hqa.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            t1dVar3.m0 = z2;
                            t1dVar3.r = 0;
                            Paint paint = t1dVar3.s;
                            if (t1dVar3.j0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            t1dVar3.n0 = "";
                            t1dVar3.B1 = -1;
                            t1dVar3.o0 = null;
                            t1dVar3.r0.clear();
                            t1dVar3.X0 = true;
                            t1dVar3.G0 = 0.0f;
                            t1dVar3.F0 = 0.0f;
                            t1dVar3.H0 = 0.0f;
                            t1dVar3.I0 = 0.0f;
                            t1dVar3.K0 = -1.0f;
                            t1dVar3.J0 = -1.0f;
                            t1dVar3.M0 = -1.0f;
                            t1dVar3.O0 = false;
                            t1dVar3.setStyleIcon(null);
                            t1dVar3.P0 = false;
                            t1dVar3.S0 = false;
                            t1dVar3.A1 = null;
                            t1dVar3.S1 = false;
                            t1dVar3.C1 = false;
                            t1dVar3.G1 = null;
                            t1dVar3.H1.clear();
                            textPaint2.setShader(null);
                            t1dVar3.V0 = 0L;
                            t1dVar3.W0 = 0.0f;
                            t1dVar3.D0 = true;
                            t1dVar3.a1 = 0.0f;
                            t1dVar3.b1 = 0.0f;
                            t1dVar3.c1 = true;
                            t1dVar3.d1 = 1.0f;
                            t1dVar3.e1 = 0.0f;
                            t1dVar3.o1 = -1;
                            Arrays.fill(t1dVar3.p1, 0.0f);
                            t1dVar3.Q = null;
                            t1dVar3.R = 0.0f;
                            t1dVar3.S = 0.0f;
                            t1dVar3.b0 = false;
                            t1dVar3.T.setEmpty();
                            t1dVar3.N = null;
                            oy oyVar = t1dVar3.O;
                            if (oyVar == null) {
                                oyVar = new oy(t1dVar3, textPaint.getTextSize());
                                t1dVar3.O = oyVar;
                            }
                            oyVar.i(t1dVar3.L, false);
                            t1dVar3.s0 = true;
                            t1dVar3.u0 = SystemClock.uptimeMillis();
                            t1dVar3.w0 = 0L;
                            t1dVar3.i0 = 0L;
                            t1dVar3.setVisibility(0);
                            t1dVar3.invalidate();
                            zf4.b("VoiceLive: overlay shown at index " + oyaVar.indexOfChild(this.h) + "/" + oyaVar.getChildCount());
                        }
                    }
                    t1d t1dVar4 = this.h;
                    if (t1dVar4 != null) {
                        t1dVar4.setDetected(this.M);
                    }
                    h1d h1dVar6 = this.O;
                    if (h1dVar6 != null) {
                        h1dVar6.setDetected(this.M);
                    }
                    h1d h1dVar7 = this.O;
                    if (h1dVar7 != null && this.N && (str2 = this.q0) != null) {
                        h1dVar7.setLanguage(str2);
                    }
                    c();
                    DictationAsr.t0(this.r0);
                    DictationAsr.p(this.r0);
                    x();
                    bm.h3(this.o0, 1500L);
                }
            }
        }
    }

    public final int[] w(long j, long j2, String str) {
        int max;
        ArrayList b = b();
        boolean[] j3 = j(b, this.T, this.U);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long j4 = 0;
        for (int i = 0; i < b.size(); i++) {
            p1d p1dVar = (p1d) b.get(i);
            long j5 = p1dVar.c;
            if (j5 < 0) {
                j5 = Math.max(j4, p1dVar.b - 900);
            }
            j4 = p1dVar.b;
            if (!j3[i]) {
                arrayList.add(A(p1dVar.a));
                arrayList2.add(Long.valueOf(j5));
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
            long j6 = -1;
            for (int i10 = 0; i10 < size; i10++) {
                int i11 = iArr[i10];
                if (i11 >= 0) {
                    long longValue = ((Long) arrayList2.get(i11)).longValue() - j;
                    if (j2 > j) {
                        longValue = Math.min(longValue, j2 - j);
                    }
                    long max2 = Math.max(0L, longValue);
                    if (max2 >= j6) {
                        arrayList5.add((Integer) arrayList4.get(i10));
                        arrayList5.add(Integer.valueOf((int) max2));
                        j6 = max2;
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
        if (DictationAsr.h0(jArr)) {
            str = wi6.a0(null, null, 2131744807, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        t1d t1dVar = this.h;
        if (t1dVar != null) {
            t1dVar.setPlaceholder(str);
        }
        h1d h1dVar = this.O;
        if (h1dVar != null && this.N) {
            h1dVar.setPlaceholder(str);
        }
    }

    public final void y(defpackage.fr3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q1d.y(fr3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
