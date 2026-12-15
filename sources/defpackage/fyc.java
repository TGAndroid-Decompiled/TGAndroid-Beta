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
public final class fyc implements ar3 {
    public static boolean s0;
    public static final HashMap t0 = new HashMap();
    public volatile char E;
    public volatile byte F;
    public volatile boolean G;
    public br3 H;
    public ah2 I;
    public String K;
    public String[] M;
    public boolean N;
    public vxc O;
    public long R;
    public long S;
    public boolean X;
    public br3 Y;
    public final Context a;
    public final c b;
    public n7 b0;
    public int c0;
    public qp3 d;
    public int d0;
    public iub e;
    public float e0;
    public br3 f;
    public int g0;
    public iyc h;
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
    public final wxc J = new wxc(this, (byte) 0);
    public final ayc L = new ayc(this, (byte) 0);
    public final ArrayList P = new ArrayList();
    public final ArrayList Q = new ArrayList();
    public float T = 0.0f;
    public float U = 1.0f;
    public float V = 0.0f;
    public float W = 1.0f;
    public final float[] Z = new float[3];
    public final ayc a0 = new ayc(this, (byte) 1);
    public String f0 = "";
    public final int[] h0 = new int[2];
    public final int[] i0 = new int[2];
    public final wxc o0 = new wxc(this, (byte) 1);
    public final ayc p0 = new ayc(this, (byte) 2);
    public final wxc r0 = new wxc(this, (byte) 2);

    public fyc(Context context, c cVar) {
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

    public static ArrayList z(String[] strArr, boolean z, xmc xmcVar) {
        String[] strArr2;
        xmc xmcVar2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(null);
        int i = 0;
        while (i < strArr.length) {
            String str = strArr[i];
            int i2 = i + 1;
            jp3 Y = DictationAsr.Y(str);
            if (Y != null) {
                strArr2 = Y.d(str);
            } else {
                strArr2 = new String[0];
            }
            String[] strArr3 = strArr2;
            if (strArr3.length < 2) {
                arrayList.add(null);
                xmcVar2 = xmcVar;
            } else {
                String z0 = DictationAsr.z0(Y, str);
                ArrayList arrayList2 = new ArrayList();
                int i3 = -1;
                for (int i4 = 0; i4 < strArr3.length; i4++) {
                    arrayList2.add(zp3.R(strArr3[i4]));
                    if (!z && DictationAsr.F(str) && strArr3[i4].equals(z0)) {
                        i3 = i4;
                    }
                }
                xmcVar2 = xmcVar;
                arrayList.add(new byc(zp3.S(z0), arrayList2, i3, new kr2(str, strArr3, xmcVar2, i2, (byte) 8)));
            }
            xmcVar = xmcVar2;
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
            StringBuilder p = ct8.p("VoiceLive: recogniser ended error=", str2, " chars=");
            p.append(this.n.length());
            p.append(" (the voice recording goes on)");
            bg4.b(p.toString());
            this.f = null;
            if (bef.a == this) {
                bef.a = null;
            }
            this.d = null;
            this.e = null;
            boolean isEmpty = TextUtils.isEmpty(this.n.trim());
            iyc iycVar = this.h;
            if (isEmpty) {
                if (iycVar != null) {
                    iycVar.m();
                }
            } else if (iycVar != null) {
                iycVar.setText(this.n);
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
        String u0 = DictationAsr.u0();
        if (u0 != null) {
            String L = zp3.L(u0);
            iyc iycVar = this.h;
            if (iycVar != null) {
                iycVar.setLanguage(L);
            }
            vxc vxcVar = this.O;
            if (vxcVar != null && this.N) {
                this.q0 = L;
                vxcVar.setLanguage(L);
            }
        }
    }

    @Override
    public final void e(float f) {
        if (this.c == 2) {
            if (this.N) {
                vxc vxcVar = this.O;
                if (vxcVar != null) {
                    vxcVar.setLevel(f);
                    return;
                }
                return;
            }
            iyc iycVar = this.h;
            if (iycVar != null) {
                iycVar.setLevel(f);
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
                    long j5 = ((eyc) arrayList.get(i)).b;
                    if (((eyc) arrayList.get(i)).c >= 0) {
                        max = ((eyc) arrayList.get(i)).c;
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
        br3 br3Var = this.H;
        this.I = null;
        this.H = null;
        if (ah2Var == null) {
            return;
        }
        if (z && br3Var != null) {
            bg4.b("VoiceLive: field: the last words didn't come in time, sent with what was heard");
            br3Var.c();
        }
        f();
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.P;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            eyc eycVar = (eyc) obj;
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(eycVar.a);
        }
        ah2Var.a(o(0L, -1L, sb.toString()));
    }

    public final void j(String str, boolean z) {
        boolean z2;
        iyc iycVar;
        vxc vxcVar;
        vxc vxcVar2;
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
                StringBuilder p = ct8.p("VoiceLive: dispose (", str, ") state=");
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
            br3 br3Var = this.Y;
            if (br3Var != null) {
                br3Var.c();
                this.Y = null;
            }
            m(true);
            if (z2) {
                if (this.Y == null) {
                    f();
                }
                cyc cycVar = new cyc();
                ArrayList arrayList = cycVar.a;
                ArrayList arrayList2 = this.P;
                int size = arrayList2.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    eyc eycVar = (eyc) obj;
                    eyc eycVar2 = new eyc(eycVar.a, eycVar.b);
                    eycVar2.c = eycVar.c;
                    arrayList.add(eycVar2);
                }
                ArrayList arrayList3 = this.Q;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    eyc eycVar3 = (eyc) obj2;
                    eyc eycVar4 = new eyc(eycVar3.a, eycVar3.b);
                    eycVar4.c = eycVar3.c;
                    arrayList.add(eycVar4);
                }
                cycVar.b = this.S;
                cycVar.c = this.T;
                cycVar.d = this.U;
                cycVar.e = this.j0;
                cycVar.g = this.k0;
                cycVar.f = this.l0;
                cycVar.h = this.m0;
                cycVar.i = this.q0;
                t0.put(t(), cycVar);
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
                bg4.b(sb.toString());
            }
            this.j0 = null;
            this.l0 = null;
            this.n0 = false;
            if (!z || (vxcVar2 = this.O) == null || !vxcVar2.Q) {
                this.b.g(Float.NaN, 0.0f);
            }
            if (z && (vxcVar = this.O) != null && vxcVar.Q) {
                vxcVar.Q = false;
                vxcVar.e0 = -1;
                vxcVar.invalidate();
            }
            bm.r(this.L);
            DictationAsr.h0(this.r0);
            bm.r(this.p0);
            bm.r(this.o0);
            if (bef.a == this) {
                bef.a = null;
            }
            br3 br3Var2 = this.f;
            if (br3Var2 != null) {
                br3Var2.c();
                this.f = null;
            }
            qp3 qp3Var = this.d;
            if (qp3Var != null) {
                qp3Var.d();
                this.d = null;
            }
            this.e = null;
            if (z && (iycVar = this.h) != null) {
                iycVar.m();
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
            iyc iycVar = this.h;
            if (iycVar != null) {
                iycVar.t(i, str);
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
        iyc iycVar = this.h;
        if (iycVar != null && this.c == 2) {
            iycVar.setLanguage(L);
        }
        vxc vxcVar = this.O;
        if (vxcVar != null && this.N && this.c == 2) {
            this.q0 = L;
            vxcVar.setLanguage(L);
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
                bg4.b(sb.toString());
                cVar.f(obj, str2, new c24(this, SystemClock.uptimeMillis(), (byte) 3));
            }
        }
    }

    public final dyc o(long j, long j2, String str) {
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
            bg4.g(e, true);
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
        bg4.b(sb.toString());
        return new dyc(str2, iArr);
    }

    public final void p(int i, ByteBuffer byteBuffer) {
        qp3 qp3Var = this.d;
        iub iubVar = this.e;
        if (qp3Var != null && iubVar != null) {
            this.E = (char) 48000;
            this.F = (byte) 2;
            this.y++;
            this.w += i;
            int c = iubVar.c(i, byteBuffer);
            if (iubVar.b <= 0) {
                if (!this.G) {
                    this.G = true;
                    bg4.l("VoiceLive: recorder rate 48000 Hz isn't a multiple of 16 kHz: no transcript");
                }
            } else if (c > 0) {
                this.x += c;
                byte[] bArr = (byte[]) iubVar.g;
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
                            wq3 wq3Var = qp3Var.g;
                            if (wq3Var != null) {
                                wq3Var.a((float) Math.max(0.0d, Math.min(1.0d, ((Math.log10(Math.max(1.0d, sqrt)) * 20.0d) - 42.0d) / 30.0d)));
                            }
                        }
                    }
                }
            }
        }
    }

    public final void q(br3 br3Var, String str, int i) {
        if (br3Var != null && br3Var == this.H) {
            y(br3Var, str);
        } else if (br3Var == this.f || br3Var == this.Y) {
            if (!this.N) {
                k(i, str);
                return;
            }
            byte b = this.c;
            if (b != 2 && b != 4) {
                return;
            }
            y(br3Var, str);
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
                    sb.append(((eyc) b.get(i4)).a);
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
                arrayList.add(((eyc) b.get(i5)).a);
                sb2.append(' ');
                sb2.append(((eyc) b.get(i5)).a);
            }
            this.n = sb2.toString();
            vxc vxcVar = this.O;
            if (vxcVar != null) {
                vxcVar.E(arrayList, null, false);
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
                arrayList2.add(((eyc) b.get(i2)).a);
                int i7 = i6 + 1;
                zArr2[i6] = g[i2];
                if (!g[i2]) {
                    if (sb3.length() > 0) {
                        sb3.append(' ');
                    }
                    sb3.append(((eyc) b.get(i2)).a);
                }
                i6 = i7;
            }
            i2++;
        }
        this.n = sb3.toString();
        vxc vxcVar2 = this.O;
        if (vxcVar2 != null) {
            vxcVar2.E(arrayList2, Arrays.copyOf(zArr2, i6), this.X);
        }
    }

    public final void s() {
        int i;
        c cVar = this.b;
        mwa mwaVar = cVar.a.b2;
        if (mwaVar == null) {
            return;
        }
        if (this.O == null) {
            this.O = new vxc(this.a, cVar.a.K4, new zha(this, mwaVar));
        }
        View a = cVar.a();
        if (this.O.getParent() != mwaVar) {
            bm.E2(this.O);
            if (a != null && a.getParent() == mwaVar) {
                i = mwaVar.indexOfChild(a);
            } else {
                i = -1;
            }
            vxc vxcVar = this.O;
            if (i >= 0) {
                mwaVar.addView(vxcVar, i, h3f.c(-1.0f, -1));
            } else {
                mwaVar.addView(vxcVar, h3f.c(-1.0f, -1));
            }
        }
        this.O.L();
        this.O.setPaused(false);
        this.O.setListening(true);
        r();
        this.O.G();
        bg4.b("VoiceLive: field shown");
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
        if (DictationAsr.N()) {
            strArr = zp3.L0;
        } else {
            strArr = null;
        }
        this.M = strArr;
        iyc iycVar = this.h;
        if (iycVar != null) {
            iycVar.setDetected(strArr);
        }
        vxc vxcVar = this.O;
        if (vxcVar != null) {
            vxcVar.setDetected(this.M);
        }
        qgc qgcVar = new qgc(this);
        ChatActivityEnterView chatActivityEnterView = this.b.a;
        br3 br3Var = new br3(this.a, chatActivityEnterView.R, chatActivityEnterView.F3, false, qgcVar);
        qgcVar.b = br3Var;
        this.f = br3Var;
        br3Var.B = this.d;
        br3Var.o();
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
            if (b2 == 0 && lj7.e1().getBoolean("design_voice_live_field", true) && !this.b.d() && this.b.c()) {
                f = 0.999f;
                cyc cycVar = (cyc) t0.get(t());
                if (cycVar != null) {
                    ayc aycVar = this.p0;
                    ayc aycVar2 = this.a0;
                    float[] fArr = this.Z;
                    this.N = true;
                    ArrayList arrayList = this.P;
                    arrayList.clear();
                    ArrayList arrayList2 = cycVar.a;
                    int size = arrayList2.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList2.get(i4);
                        i4++;
                        boolean z5 = z4;
                        eyc eycVar = (eyc) obj;
                        eyc eycVar2 = new eyc(eycVar.a, eycVar.b);
                        eycVar2.c = eycVar.c;
                        arrayList.add(eycVar2);
                        z4 = z5;
                    }
                    boolean z6 = z4;
                    long j4 = 0;
                    this.Q.clear();
                    this.S = cycVar.b;
                    this.j0 = cycVar.e;
                    this.k0 = Math.min(cycVar.g, arrayList.size());
                    this.l0 = cycVar.f;
                    this.m0 = cycVar.h;
                    this.q0 = cycVar.i;
                    this.c = (byte) 4;
                    this.T = 0.0f;
                    this.U = 1.0f;
                    this.X = false;
                    if (cycVar.c <= 0.001f && cycVar.d >= 0.999f) {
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
                        float f7 = cycVar.c;
                        this.T = f7;
                        float f8 = cycVar.d;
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
                                eyc eycVar3 = (eyc) arrayList.get(i5);
                                j3 = j6;
                                long j7 = j4;
                                eycVar3.b = Math.max(j7, eycVar3.b - j5);
                                long j8 = eycVar3.c;
                                if (j8 >= j7) {
                                    eycVar3.c = Math.max(j7, j8 - j5);
                                }
                                arrayList3.add(eycVar3);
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
                    bg4.b("VoiceLive: field: back with the chat (" + arrayList.size() + " words, " + this.S + " ms)");
                    s();
                    vxc vxcVar = this.O;
                    if (vxcVar != null) {
                        vxcVar.setListening(false);
                        this.O.setPaused(z6);
                        vxc vxcVar2 = this.O;
                        if (this.l0 != null) {
                            z3 = true;
                        }
                        vxcVar2.setRevertShown(z3);
                        vxc vxcVar3 = this.O;
                        zha zhaVar = vxcVar3.a;
                        vxcVar3.G();
                        vxcVar3.V = 1.0f;
                        boolean z7 = vxcVar3.S;
                        if (z7) {
                            f4 = 1.0f;
                        } else {
                            f4 = 0.0f;
                        }
                        vxcVar3.W = f4;
                        if (z7 && zhaVar.i()) {
                            f5 = 1.0f;
                        } else {
                            f5 = 0.0f;
                        }
                        vxcVar3.T0 = f5;
                        zhaVar.getClass();
                        if (lj7.e1().getBoolean("voice_field_save_text", true)) {
                            f6 = 1.0f;
                        } else {
                            f6 = 0.0f;
                        }
                        vxcVar3.U0 = f6;
                        vxcVar3.a0 = 0.0f;
                        vxcVar3.E0 = -1.0f;
                        vxcVar3.invalidate();
                        this.O.setLanguage(this.q0);
                        c();
                    }
                    r();
                    bm.r(aycVar2);
                    bm.g3(aycVar2, 50L);
                    bm.r(aycVar);
                    bm.g3(aycVar, 250L);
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
                    br3 br3Var = this.Y;
                    if (br3Var != null) {
                        this.Y = null;
                        br3Var.c();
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
                                eyc eycVar4 = (eyc) this.P.get(i6);
                                j2 = j11;
                                eycVar4.b = Math.max(0L, eycVar4.b - j10);
                                long j12 = eycVar4.c;
                                if (j12 >= 0) {
                                    eycVar4.c = Math.max(0L, j12 - j10);
                                }
                                arrayList4.add(eycVar4);
                            }
                            i6++;
                            j11 = j2;
                        }
                        long j13 = j11;
                        this.P.clear();
                        this.P.addAll(arrayList4);
                        this.R = Math.max(0L, j13 - j10);
                        StringBuilder o = ct8.o(j10, "VoiceLive: field: resumed after a trim ", "..");
                        o.append(j13);
                        o.append(" ms, ");
                        o.append(this.P.size());
                        o.append(" words kept");
                        bg4.b(o.toString());
                    } else {
                        this.R = j9;
                        bg4.b("VoiceLive: field: resumed at " + this.R + " ms");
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
                    this.e = new iub((byte) 1);
                    bef.a = this;
                    this.c = (byte) 2;
                    u();
                    vxc vxcVar4 = this.O;
                    if (vxcVar4 != null) {
                        vxcVar4.setPaused(false);
                        this.O.setListening(true);
                    }
                    c();
                    DictationAsr.h0(this.r0);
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
            if (!aef.a()) {
                if (this.c != 0) {
                    j("unavailable", true);
                }
            } else if (!this.b.d()) {
                if (this.N && this.c == 2) {
                    c cVar2 = this.b;
                    cVar2.getClass();
                    if ((MediaController.y().J() || cVar2.a.Q3 != null) && this.b.c()) {
                        ayc aycVar3 = this.a0;
                        this.c = (byte) 4;
                        bm.r(this.o0);
                        qp3 qp3Var = this.d;
                        if (qp3Var != null) {
                            j = qp3Var.c() / 32;
                        } else {
                            j = 0;
                        }
                        this.S = this.R + j;
                        if (bef.a == this) {
                            bef.a = null;
                        }
                        br3 br3Var2 = this.f;
                        if (br3Var2 != null) {
                            this.Y = br3Var2;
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
                        bg4.b("VoiceLive: field: paused at " + this.S + " ms, " + (this.Q.size() + this.P.size()) + " words");
                        vxc vxcVar5 = this.O;
                        if (vxcVar5 != null) {
                            vxcVar5.setListening(false);
                            this.O.setPaused(true);
                        }
                        r();
                        bm.r(aycVar3);
                        bm.g3(aycVar3, 50L);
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
                            iub iubVar = new iub((byte) 1);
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
                            int c = iubVar.c(19200, allocate);
                            byte[] bArr = (byte[]) iubVar.g;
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
                        bg4.b(sb.toString());
                    } else {
                        b = 2;
                    }
                    this.d = new qp3();
                    this.e = new iub((byte) 1);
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
                    this.N = lj7.e1().getBoolean("design_voice_live_field", true);
                    this.P.clear();
                    this.Q.clear();
                    this.R = 0L;
                    this.T = 0.0f;
                    this.U = 1.0f;
                    this.X = false;
                    this.r = SystemClock.elapsedRealtime();
                    b5 = 1;
                    this.c = (byte) 1;
                    bef.a = this;
                    bm.r(this.p0);
                    bm.g3(this.p0, 250L);
                    bg4.b("VoiceLive: buffering: recorder tap on");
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
                    bg4.b(sb3.toString());
                    u();
                    if (this.N) {
                        s();
                    } else {
                        c cVar3 = this.b;
                        mwa mwaVar = cVar3.a.b2;
                        if (mwaVar != null) {
                            if (this.h == null) {
                                this.h = new iyc(this.a, cVar3.a.K4, this);
                            }
                            View a = cVar3.a();
                            if (a != null && a.getParent() == mwaVar) {
                                i = mwaVar.indexOfChild(a);
                            } else {
                                i = -1;
                            }
                            if (this.h.getParent() != mwaVar || (i >= 0 && mwaVar.indexOfChild(this.h) != i - 1)) {
                                bm.E2(this.h);
                                if (a != null && a.getParent() == mwaVar) {
                                    i2 = mwaVar.indexOfChild(a);
                                } else {
                                    i2 = -1;
                                }
                                iyc iycVar = this.h;
                                if (i2 >= 0) {
                                    mwaVar.addView(iycVar, i2, h3f.e(-1, -1, 80));
                                } else {
                                    mwaVar.addView(iycVar, h3f.e(-1, -1, 80));
                                    bg4.l("VoiceLive: composer isn't a direct child of the root: overlay on top");
                                }
                            }
                            iyc iycVar2 = this.h;
                            ChatActivityEnterView chatActivityEnterView2 = cVar3.a;
                            int i14 = cyb.Je;
                            int i15 = ChatActivityEnterView.U7;
                            iycVar2.setAccent(chatActivityEnterView2.I0(i14) | (-16777216));
                            iyc iycVar3 = this.h;
                            TextPaint textPaint = iycVar3.d;
                            TextPaint textPaint2 = iycVar3.c;
                            int i16 = cyb.X5;
                            yxb yxbVar = iycVar3.b;
                            if (bm.B(cyb.u0(i16, yxbVar)) < 0.5f) {
                                z = true;
                            } else {
                                z = false;
                            }
                            iycVar3.j0 = z;
                            int u0 = cyb.u0(cyb.A6, yxbVar) | (-16777216);
                            iycVar3.k0 = u0;
                            textPaint2.setColor(u0);
                            int i17 = iycVar3.k0;
                            iyc.b2 = i17;
                            boolean z8 = iycVar3.j0;
                            int i18 = iycVar3.l0;
                            if (z8) {
                                f2 = hp2.f(0.12f, i18, -1);
                            } else {
                                f2 = hp2.f(0.32f, i18, i17);
                            }
                            iyc.a2 = f2;
                            iyc.c2 = bm.M(7.0f);
                            int i19 = iycVar3.k0;
                            if (iycVar3.j0) {
                                f3 = 0.42f;
                            } else {
                                f3 = 0.36f;
                            }
                            textPaint.setColor(cyb.p1(f3, i19));
                            if (Build.VERSION.SDK_INT >= 31 && goa.o() != 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            iycVar3.m0 = z2;
                            iycVar3.r = 0;
                            Paint paint = iycVar3.s;
                            if (iycVar3.j0) {
                                i3 = 0;
                            } else {
                                i3 = 335544320;
                            }
                            paint.setColor(i3);
                            iycVar3.n0 = "";
                            iycVar3.B1 = -1;
                            iycVar3.o0 = null;
                            iycVar3.r0.clear();
                            iycVar3.X0 = true;
                            iycVar3.G0 = 0.0f;
                            iycVar3.F0 = 0.0f;
                            iycVar3.H0 = 0.0f;
                            iycVar3.I0 = 0.0f;
                            iycVar3.K0 = -1.0f;
                            iycVar3.J0 = -1.0f;
                            iycVar3.M0 = -1.0f;
                            iycVar3.O0 = false;
                            iycVar3.setStyleIcon(null);
                            iycVar3.P0 = false;
                            iycVar3.S0 = false;
                            iycVar3.A1 = null;
                            iycVar3.S1 = false;
                            iycVar3.C1 = false;
                            iycVar3.G1 = null;
                            iycVar3.H1.clear();
                            textPaint2.setShader(null);
                            iycVar3.V0 = 0L;
                            iycVar3.W0 = 0.0f;
                            iycVar3.D0 = true;
                            iycVar3.a1 = 0.0f;
                            iycVar3.b1 = 0.0f;
                            iycVar3.c1 = true;
                            iycVar3.d1 = 1.0f;
                            iycVar3.e1 = 0.0f;
                            iycVar3.o1 = -1;
                            Arrays.fill(iycVar3.p1, 0.0f);
                            iycVar3.Q = null;
                            iycVar3.R = 0.0f;
                            iycVar3.S = 0.0f;
                            iycVar3.b0 = false;
                            iycVar3.T.setEmpty();
                            iycVar3.N = null;
                            oy oyVar = iycVar3.O;
                            if (oyVar == null) {
                                oyVar = new oy(iycVar3, textPaint.getTextSize());
                                iycVar3.O = oyVar;
                            }
                            oyVar.i(iycVar3.L, false);
                            iycVar3.s0 = true;
                            iycVar3.u0 = SystemClock.uptimeMillis();
                            iycVar3.w0 = 0L;
                            iycVar3.i0 = 0L;
                            iycVar3.setVisibility(0);
                            iycVar3.invalidate();
                            bg4.b("VoiceLive: overlay shown at index " + mwaVar.indexOfChild(this.h) + "/" + mwaVar.getChildCount());
                        }
                    }
                    iyc iycVar4 = this.h;
                    if (iycVar4 != null) {
                        iycVar4.setDetected(this.M);
                    }
                    vxc vxcVar6 = this.O;
                    if (vxcVar6 != null) {
                        vxcVar6.setDetected(this.M);
                    }
                    vxc vxcVar7 = this.O;
                    if (vxcVar7 != null && this.N && (str2 = this.q0) != null) {
                        vxcVar7.setLanguage(str2);
                    }
                    c();
                    DictationAsr.h0(this.r0);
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
            eyc eycVar = (eyc) b.get(i);
            long j4 = eycVar.c;
            if (j4 < 0) {
                j4 = Math.max(j3, eycVar.b - 900);
            }
            j3 = eycVar.b;
            if (!g[i]) {
                arrayList.add(A(eycVar.a));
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
        if (DictationAsr.W(jArr)) {
            str = hi6.a0(null, null, 2131744886, Long.valueOf(Math.round(jArr[0] / 1048576.0d)), Long.valueOf(Math.max(1L, Math.round(jArr[1] / 1048576.0d))));
        }
        iyc iycVar = this.h;
        if (iycVar != null) {
            iycVar.setPlaceholder(str);
        }
        vxc vxcVar = this.O;
        if (vxcVar != null && this.N) {
            vxcVar.setPlaceholder(str);
        }
    }

    public final void y(defpackage.br3 r24, java.lang.String r25) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fyc.y(br3, java.lang.String):void");
    }

    @Override
    public final void d(String[] strArr, float[] fArr, int i) {
    }
}
