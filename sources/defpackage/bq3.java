package defpackage;

import android.content.Context;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class bq3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public oo3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final zp3 I;
    public long J;
    public final zp3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final aq3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final hq3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public oo3 l;
    public oh2 m;
    public boolean n;
    public mo3 o;
    public String p;
    public final HashMap q;
    public String r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;
    public int z;

    public bq3(Context context, int i, long j, boolean z, aq3 aq3Var) {
        hq3 hq3Var = new hq3();
        this.g = hq3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new zp3(this, (byte) 0);
        this.K = new zp3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = aq3Var;
        hq3Var.g = new ta3((byte) 28);
    }

    public final String a() {
        if (!this.u && DictationAsr.M()) {
            String[] c0 = DictationAsr.c0();
            if (c0.length == 0) {
                return null;
            }
            return TextUtils.join(",", c0);
        }
        return DictationAsr.d0(DictationLid.d, this.m);
    }

    public final void b(Runnable runnable, long j) {
        this.M += j;
        this.f.postAtTime(new jf3(this, runnable, (byte) 22), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        mo3 mo3Var = this.o;
        if (mo3Var != null) {
            mo3Var.p = true;
        }
        oo3 oo3Var = this.l;
        if (oo3Var != null) {
            oo3Var.d();
            this.l = null;
        }
    }

    public final void d(String str) {
        String m;
        if (this.i) {
            return;
        }
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        mo3 mo3Var = this.o;
        if (mo3Var != null) {
            mo3Var.p = true;
        }
        oo3 oo3Var = this.l;
        if (oo3Var != null) {
            oo3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = qp8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        qe4.b(p.toString());
        this.d.b(m, str);
    }

    public final void e() {
        mo3 mo3Var = this.o;
        if (mo3Var == null) {
            oo3 oo3Var = this.l;
            if (oo3Var != null) {
                oo3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        mo3Var.s = new sp3(this, (byte) 1);
        mo3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            hq3 hq3Var = this.g;
            boolean g = hq3Var.g(i);
            StringBuilder n = loa.n(i, "Dictation: session ", " final ");
            n.append(hq3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            dd8.q(str2, n);
            if (g) {
                if (!hq3Var.g(i)) {
                    StringBuilder n2 = loa.n(i, "session ", " STALE final ignored (current ");
                    n2.append(hq3Var.e);
                    n2.append(", open ");
                    n2.append(hq3Var.f);
                    n2.append("): ");
                    n2.append(hq3.b(str));
                    hq3Var.i(n2.toString());
                    z = false;
                } else {
                    String m = hq3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n3 = hq3.n(trim);
                        ArrayList n4 = hq3.n(hq3Var.b);
                        if (!n4.isEmpty() && hq3.l(n3, n4, Math.min(3, n4.size()))) {
                            hq3Var.b = "";
                            hq3Var.c = trim;
                        } else {
                            hq3Var.a(trim, hq3Var.d);
                        }
                    }
                    hq3Var.c("final");
                    z = !m.equals(hq3Var.m());
                }
                if (z) {
                    this.d.i(hq3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            hq3 hq3Var = this.g;
            boolean z = false;
            if (!hq3Var.g(i)) {
                StringBuilder n = loa.n(i, "session ", " STALE partial ignored (current ");
                n.append(hq3Var.e);
                n.append(", open ");
                n.append(hq3Var.f);
                n.append("): ");
                n.append(hq3.b(str));
                hq3Var.i(n.toString());
            } else {
                String m = hq3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                hq3Var.a(trim, z);
                z = !m.equals(hq3Var.m());
            }
            if (z && !this.h) {
                this.d.i(hq3Var.m());
            }
        }
    }

    public final oh2 h() {
        io3 j0;
        ArrayList h = dp3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (j0 = DictationAsr.j0(language)) != null) {
                return new oh2(j0, language, this.k, (byte) 10);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            oo3 oo3Var = this.B;
            if (oo3Var != null) {
                this.l = oo3Var;
                oo3Var.g = new wp3(this, (byte) 0);
                this.m = DictationAsr.w0(dp3.f(this.a, this.b, this.c));
                return;
            }
            oh2 w0 = DictationAsr.w0(dp3.f(this.a, this.b, this.c));
            this.m = w0;
            if (w0 != null) {
                oo3 oo3Var2 = new oo3();
                this.l = oo3Var2;
                wp3 wp3Var = new wp3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    oo3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = oo3Var2.e;
                } catch (Exception e) {
                    qe4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = oo3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    oo3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    oo3Var2.e = null;
                    qe4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new jf3(oo3Var2, wp3Var, (byte) 17), "DictationAudio");
                oo3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(oh2 oh2Var) {
        k(oh2Var, this.A);
    }

    public final void k(final oh2 oh2Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = oh2Var;
        final String str = ((io3) oh2Var.b).a + ":" + ((String) oh2Var.c);
        DictationAsr.O0((io3) oh2Var.b, z, new jo3() {
            @Override
            public final void a(boolean z2) {
                lo3 lo3Var;
                int i2;
                String str2;
                lo3 lo3Var2;
                lo3 lo3Var3;
                bq3 bq3Var = bq3.this;
                int i3 = i;
                String str3 = str;
                oh2 oh2Var2 = oh2Var;
                if (!bq3Var.i && i3 == bq3Var.s) {
                    if (!z2) {
                        bq3Var.d("speech model download failed");
                        return;
                    }
                    if (bq3Var.o != null) {
                        if (!DictationAsr.P() && (str2 = bq3Var.p) != null && (lo3Var2 = bq3Var.o.h) != null && ((lo3Var3 = (lo3) bq3Var.q.get(str2)) == null || lo3Var2.c >= lo3Var3.c)) {
                            bq3Var.q.put(bq3Var.p, lo3Var2);
                        }
                        bq3Var.o.p = true;
                    }
                    if (!DictationAsr.P()) {
                        lo3Var = (lo3) bq3Var.q.get(str3);
                    } else {
                        lo3Var = null;
                    }
                    bq3Var.p = str3;
                    mo3 mo3Var = new mo3(bq3Var.l, oh2Var2, lo3Var, new ug(bq3Var, i3, oh2Var2, (byte) 4));
                    bq3Var.o = mo3Var;
                    mo3Var.t = DictationAsr.z(bq3Var.b, bq3Var.c, null);
                    if (lo3Var != null) {
                        StringBuilder p = qp8.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(lo3Var.a.length());
                        p.append(" chars) from ");
                        p.append(lo3Var.c / 32);
                        p.append(" ms");
                        qe4.b(p.toString());
                    }
                    mo3 mo3Var2 = bq3Var.o;
                    if (lo3Var != null) {
                        i2 = lo3Var.c;
                    } else {
                        i2 = 0;
                    }
                    mo3Var2.getClass();
                    new Thread(new w03(mo3Var2, i2, (byte) 2), "DictationAsr").start();
                    if (bq3Var.h) {
                        bq3Var.e();
                    }
                }
            }
        });
    }

    public final void l(jp3 jp3Var) {
        String str = this.H;
        if (str != null && jp3Var != null && str.equals(jp3Var.a) && jp3Var.b >= 0.6f) {
            String str2 = this.H;
            ExecutorService executorService = DictationLid.a;
            if (str2 != null && !str2.equals(gg7.g1().getString("tinylid_lang", null))) {
                gg7.g1().edit().putString("tinylid_lang", str2).apply();
            }
        }
    }

    public final void m(String str) {
        io3 j0;
        if (!this.i && this.n && this.l != null && (j0 = DictationAsr.j0(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.I);
            n(str);
            k(new oh2(j0, str, this.k, (byte) 10), true);
        }
    }

    public final void n(String str) {
        if (str != null && !dp3.i(str, this.C)) {
            this.C = str;
            this.d.o(str);
        }
    }

    public final void o() {
        String str;
        String str2;
        boolean z;
        oh2 oh2Var;
        long j;
        final byte b;
        int i;
        long j2;
        String str3;
        int i2;
        int i3;
        StringBuilder sb = new StringBuilder("Dictation: start ");
        boolean z2 = this.e;
        if (z2) {
            str = "SIMULATED";
        } else {
            str = "real";
        }
        sb.append(str);
        sb.append(" sdk=");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(" locale=");
        sb.append(Locale.getDefault());
        char c = ' ';
        if (this.l != null) {
            str2 = " (captured " + (this.l.c() / 32) + " ms already)";
        } else {
            str2 = "";
        }
        dd8.q(str2, sb);
        int i4 = 0;
        final byte b2 = 0;
        Handler handler = this.f;
        final byte b3 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new ud((byte) 10), 500L);
            int i5 = 0;
            while (i5 < 5) {
                final int i6 = i5 + 1;
                String[] strArr = O[i5];
                String str4 = strArr[b2];
                final String str5 = strArr[b3];
                if (i5 == 0) {
                    j = j3;
                } else {
                    j = 140;
                }
                b(new Runnable(this) {
                    public final bq3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b4 = b2;
                        String str6 = "";
                        boolean z3 = true;
                        int i7 = i6;
                        bq3 bq3Var = this.b;
                        switch (b4) {
                            case 0:
                                bq3Var.j = i7;
                                hq3 hq3Var = bq3Var.g;
                                if (hq3Var.f) {
                                    hq3Var.c("superseded");
                                }
                                hq3Var.e = i7;
                                hq3Var.f = true;
                                hq3Var.b = "";
                                hq3Var.c = "";
                                hq3Var.d = false;
                                hq3Var.i("session " + i7 + " begin");
                                qe4.b("Dictation: session " + i7 + " start (simulated)");
                                return;
                            default:
                                hq3 hq3Var2 = bq3Var.g;
                                if (!bq3Var.i) {
                                    if (!hq3Var2.g(i7) && i7 != bq3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder n = loa.n(i7, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    dd8.q(str6, n);
                                    if (z3) {
                                        hq3Var2.f(i7, "no match");
                                        bq3Var.d.i(hq3Var2.m());
                                        if (bq3Var.h) {
                                            bq3Var.d(null);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                }, j);
                int i7 = 3;
                if (i5 == 2) {
                    b(new sp3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final bq3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b4 = b3;
                            String str6 = "";
                            boolean z3 = true;
                            int i72 = i6;
                            bq3 bq3Var = this.b;
                            switch (b4) {
                                case 0:
                                    bq3Var.j = i72;
                                    hq3 hq3Var = bq3Var.g;
                                    if (hq3Var.f) {
                                        hq3Var.c("superseded");
                                    }
                                    hq3Var.e = i72;
                                    hq3Var.f = true;
                                    hq3Var.b = "";
                                    hq3Var.c = "";
                                    hq3Var.d = false;
                                    hq3Var.i("session " + i72 + " begin");
                                    qe4.b("Dictation: session " + i72 + " start (simulated)");
                                    return;
                                default:
                                    hq3 hq3Var2 = bq3Var.g;
                                    if (!bq3Var.i) {
                                        if (!hq3Var2.g(i72) && i72 != bq3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder n = loa.n(i72, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        dd8.q(str6, n);
                                        if (z3) {
                                            hq3Var2.f(i72, "no match");
                                            bq3Var.d.i(hq3Var2.m());
                                            if (bq3Var.h) {
                                                bq3Var.d(null);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                            }
                        }
                    }, 5000L);
                } else {
                    String[] split = str4.split(" \\| ");
                    int length = split.length;
                    int i8 = b2;
                    while (i8 < length) {
                        String[] split2 = split[i8].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i9 = b2;
                        while (i9 < split2.length) {
                            if (i9 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i9]);
                            final String sb3 = sb2.toString();
                            if (i5 == i7) {
                                if (split2[i9].equals("now")) {
                                    i3 = 300;
                                } else if (split2[i9].equals("text")) {
                                    i3 = 800;
                                } else if (split2[i9].equals("word")) {
                                    i3 = 1100;
                                } else if (split2[i9].equals("pause")) {
                                    i3 = 1500;
                                } else {
                                    i3 = b2;
                                }
                                i = length;
                                j2 = i3;
                            } else {
                                i = length;
                                j2 = 0;
                            }
                            long length2 = (split2[i9].length() * 24) + j2 + 170 + ((long) (Math.random() * 60.0d));
                            if (!split2[i9].equals("feature") && !split2[i9].equals("office")) {
                                b(new Runnable(this) {
                                    public final bq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b4 = r4;
                                        String str6 = sb3;
                                        int i10 = i6;
                                        bq3 bq3Var = this.b;
                                        switch (b4) {
                                            case 0:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i10, str6);
                                                return;
                                            case 1:
                                                bq3Var.f(i10, str6);
                                                return;
                                            case 2:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i10, str6);
                                                return;
                                            default:
                                                bq3Var.g(i10, str6);
                                                return;
                                        }
                                    }
                                }, length2);
                                i2 = 3;
                            } else {
                                String substring = sb3.substring(0, sb3.length() - split2[i9].length());
                                if (split2[i9].equals("feature")) {
                                    str3 = "feet";
                                } else {
                                    str3 = "offers";
                                }
                                final String concat = substring.concat(str3);
                                b(new Runnable(this) {
                                    public final bq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b4 = r4;
                                        String str6 = concat;
                                        int i10 = i6;
                                        bq3 bq3Var = this.b;
                                        switch (b4) {
                                            case 0:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i10, str6);
                                                return;
                                            case 1:
                                                bq3Var.f(i10, str6);
                                                return;
                                            case 2:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i10, str6);
                                                return;
                                            default:
                                                bq3Var.g(i10, str6);
                                                return;
                                        }
                                    }
                                }, length2);
                                i2 = 3;
                                b(new Runnable(this) {
                                    public final bq3 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override
                                    public final void run() {
                                        byte b4 = r4;
                                        String str6 = sb3;
                                        int i10 = i6;
                                        bq3 bq3Var = this.b;
                                        switch (b4) {
                                            case 0:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i10, str6);
                                                return;
                                            case 1:
                                                bq3Var.f(i10, str6);
                                                return;
                                            case 2:
                                                bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                                bq3Var.g(i10, str6);
                                                return;
                                            default:
                                                bq3Var.g(i10, str6);
                                                return;
                                        }
                                    }
                                }, 180L);
                            }
                            i9++;
                            i7 = i2;
                            length = i;
                            b2 = 0;
                            c = ' ';
                        }
                        b(new ud((byte) 10), 650L);
                        i8++;
                        length = length;
                        b2 = 0;
                        c = ' ';
                    }
                    if (str5.startsWith("!")) {
                        b = 1;
                        str5 = str5.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) {
                        public final bq3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b4 = b;
                            String str6 = str5;
                            int i10 = i6;
                            bq3 bq3Var = this.b;
                            switch (b4) {
                                case 0:
                                    bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                    bq3Var.g(i10, str6);
                                    return;
                                case 1:
                                    bq3Var.f(i10, str6);
                                    return;
                                case 2:
                                    bq3Var.J = SystemClock.elapsedRealtime() + 400;
                                    bq3Var.g(i10, str6);
                                    return;
                                default:
                                    bq3Var.g(i10, str6);
                                    return;
                            }
                        }
                    }, 900L);
                }
                i5 = i6;
                b2 = 0;
                c = ' ';
                b3 = 1;
                j3 = 0;
            }
            b(new sp3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i10 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = dp3.f(context, i10, j4);
        if (this.m == null) {
            d("speech recognition unavailable");
        } else if (this.l == null) {
            d("microphone error");
        } else {
            this.n = true;
            boolean M = DictationAsr.M();
            boolean R = DictationAsr.R();
            this.t = R;
            if (R) {
                if (this.A) {
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                } else {
                    ExecutorService executorService2 = DictationLid.a;
                    if (DictationAsr.R()) {
                        io3[] k0 = DictationAsr.k0();
                        int length3 = k0.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 < length3) {
                                io3 io3Var = k0[i11];
                                if (DictationAsr.N(io3Var) && DictationAsr.V(io3Var)) {
                                    z = true;
                                    break;
                                }
                                i11++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        DictationLid.a(context, z, true);
                    }
                }
                if (M && DictationAsr.P()) {
                    String string = gg7.g1().getString("tinylid_lang", null);
                    if (string != null) {
                        oh2Var = DictationAsr.z0(string, this.m);
                    } else {
                        oh2Var = null;
                    }
                    if (oh2Var != null) {
                        this.m = oh2Var;
                    }
                } else {
                    ArrayList h = dp3.h(context);
                    int size = h.size();
                    oh2 oh2Var2 = null;
                    while (i4 < size) {
                        Object obj = h.get(i4);
                        i4++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (oh2Var2 = DictationAsr.z0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (oh2Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = gg7.g1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            oh2Var2 = DictationAsr.z0(string2, this.m);
                        }
                    }
                    if (oh2Var2 == null) {
                        oh2 oh2Var3 = this.m;
                        oh2Var2 = new oh2((io3) oh2Var3.b, oh2Var3.o(), (List) this.m.d, (byte) 10);
                    }
                    this.m = oh2Var2;
                }
                handler.postDelayed(this.I, 700L);
            } else {
                n(this.m.o());
            }
            StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
            sb4.append(this.m);
            sb4.append(" (candidates ");
            sb4.append(this.k);
            sb4.append(", last sure ");
            ExecutorService executorService4 = DictationLid.a;
            sb4.append(gg7.g1().getString("tinylid_lang", null));
            sb4.append(")");
            qe4.b(sb4.toString());
            if (this.t && M && !DictationAsr.S((io3) this.m.b) && !DictationAsr.N((io3) this.m.b)) {
                dd8.q(((io3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void p() {
        boolean z;
        oh2 h;
        oo3 oo3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        qe4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.i(this.g.m());
            handler.postDelayed(new sp3(this, (byte) 2), 350L);
        } else if (this.n) {
            final boolean z2 = this.w;
            final jp3 n = DictationLid.n(0.0f, this.G);
            if (z2 && (n == null || n.b >= 0.8f)) {
                z = false;
            } else {
                z = true;
            }
            if (this.t && z && !this.x && DictationLid.c != 0 && (oo3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                oo3Var.d();
                oo3 oo3Var2 = this.l;
                final byte[] b = oo3Var2.b(0, oo3Var2.c());
                final tp3 tp3Var = new tp3(i2, this, z2);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new jf3(b, new yjf() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            bq3 bq3Var = bq3.this;
                            if (!bq3Var.i) {
                                if (i2 == bq3Var.s) {
                                    if (z2 && num.intValue() - bq3Var.E < 1000) {
                                        bq3Var.l(n);
                                        bq3Var.e();
                                        return;
                                    }
                                    int intValue = num.intValue();
                                    int i4 = bq3Var.E;
                                    tp3 tp3Var2 = tp3Var;
                                    if (intValue <= i4) {
                                        tp3Var2.d(i4, 0L, bq3Var.G);
                                        return;
                                    }
                                    DictationLid.j(i3, tp3Var2, bq3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 21));
                    return;
                } else {
                    DictationLid.j(i3, tp3Var, a(), b);
                    return;
                }
            }
            if (z2) {
                l(n);
            }
            if (!this.u && (h = h()) != null) {
                oo3 oo3Var3 = this.l;
                if (oo3Var3 != null) {
                    oo3Var3.d();
                }
                n(h.o());
                j(h);
                return;
            }
            e();
        } else {
            d(null);
        }
    }
}
