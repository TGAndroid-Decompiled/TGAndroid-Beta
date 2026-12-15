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
public final class cr3 {
    public static final int[] N = {1000, 2000, 5000, 10000};
    public static final String[][] O = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public boolean A;
    public qp3 B;
    public String C;
    public int D;
    public int E;
    public long F;
    public float[] G;
    public String H;
    public final ar3 I;
    public long J;
    public final ar3 K;
    public long L;
    public long M;
    public final Context a;
    public final int b;
    public final long c;
    public final br3 d;
    public final boolean e;
    public final Handler f = new Handler(Looper.getMainLooper());
    public final ir3 g;
    public boolean h;
    public boolean i;
    public int j;
    public ArrayList k;
    public qp3 l;
    public lp3 m;
    public boolean n;
    public op3 o;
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

    public cr3(Context context, int i, long j, boolean z, br3 br3Var) {
        ir3 ir3Var = new ir3();
        this.g = ir3Var;
        this.k = new ArrayList();
        this.q = new HashMap();
        this.r = "";
        this.I = new ar3(this, (byte) 0);
        this.K = new ar3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = i;
        this.c = j;
        this.e = z;
        this.d = br3Var;
        ir3Var.g = new yc3((byte) 23);
    }

    public final String a() {
        if (!this.u && DictationAsr.C()) {
            String[] S = DictationAsr.S();
            if (S.length == 0) {
                return null;
            }
            return TextUtils.join(",", S);
        }
        return DictationAsr.T(DictationLid.d, this.m);
    }

    public final void b(Runnable runnable, long j) {
        this.M += j;
        this.f.postAtTime(new vj3(this, runnable, (byte) 19), SystemClock.uptimeMillis() + this.M);
    }

    public final void c() {
        this.i = true;
        this.f.removeCallbacksAndMessages(null);
        op3 op3Var = this.o;
        if (op3Var != null) {
            op3Var.p = true;
        }
        qp3 qp3Var = this.l;
        if (qp3Var != null) {
            qp3Var.d();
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
        op3 op3Var = this.o;
        if (op3Var != null) {
            op3Var.p = true;
        }
        qp3 qp3Var = this.l;
        if (qp3Var != null) {
            qp3Var.d();
            this.l = null;
        }
        if (this.n) {
            m = this.r;
        } else {
            m = this.g.m();
        }
        StringBuilder p = dt8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.j);
        p.append(" chars=");
        p.append(m.length());
        cg4.b(p.toString());
        this.d.a(m, str);
    }

    public final void e() {
        op3 op3Var = this.o;
        if (op3Var == null) {
            qp3 qp3Var = this.l;
            if (qp3Var != null) {
                qp3Var.d();
            }
            if (!this.u) {
                d(null);
                return;
            }
            return;
        }
        op3Var.s = new tq3(this, (byte) 1);
        op3Var.o = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.i) {
            ir3 ir3Var = this.g;
            boolean g = ir3Var.g(i);
            StringBuilder l = qs9.l(i, "Dictation: session ", " final ");
            l.append(ir3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            qs9.r(str2, l);
            if (g) {
                if (!ir3Var.g(i)) {
                    StringBuilder l2 = qs9.l(i, "session ", " STALE final ignored (current ");
                    l2.append(ir3Var.e);
                    l2.append(", open ");
                    l2.append(ir3Var.f);
                    l2.append("): ");
                    l2.append(ir3.b(str));
                    ir3Var.i(l2.toString());
                    z = false;
                } else {
                    String m = ir3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = ir3.n(trim);
                        ArrayList n2 = ir3.n(ir3Var.b);
                        if (!n2.isEmpty() && ir3.l(n, n2, Math.min(3, n2.size()))) {
                            ir3Var.b = "";
                            ir3Var.c = trim;
                        } else {
                            ir3Var.a(trim, ir3Var.d);
                        }
                    }
                    ir3Var.c("final");
                    z = !m.equals(ir3Var.m());
                }
                if (z) {
                    this.d.h(ir3Var.m());
                }
                if (this.h) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.i) {
            ir3 ir3Var = this.g;
            boolean z = false;
            if (!ir3Var.g(i)) {
                StringBuilder l = qs9.l(i, "session ", " STALE partial ignored (current ");
                l.append(ir3Var.e);
                l.append(", open ");
                l.append(ir3Var.f);
                l.append("): ");
                l.append(ir3.b(str));
                ir3Var.i(l.toString());
            } else {
                String m = ir3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                ir3Var.a(trim, z);
                z = !m.equals(ir3Var.m());
            }
            if (z && !this.h) {
                this.d.h(ir3Var.m());
            }
        }
    }

    public final lp3 h() {
        jp3 Z;
        ArrayList h = fq3.h(this.a);
        int size = h.size();
        int i = 0;
        while (i < size) {
            Object obj = h.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (Z = DictationAsr.Z(language)) != null) {
                return new lp3(Z, language, this.k, (byte) 0);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.e && this.l == null && !this.i) {
            qp3 qp3Var = this.B;
            if (qp3Var != null) {
                this.l = qp3Var;
                qp3Var.g = new xq3(this, (byte) 0);
                this.m = DictationAsr.l0(fq3.f(this.a, this.b, this.c));
                return;
            }
            lp3 l0 = DictationAsr.l0(fq3.f(this.a, this.b, this.c));
            this.m = l0;
            if (l0 != null) {
                qp3 qp3Var2 = new qp3();
                this.l = qp3Var2;
                xq3 xq3Var = new xq3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    qp3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = qp3Var2.e;
                } catch (Exception e) {
                    cg4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = qp3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    qp3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    qp3Var2.e = null;
                    cg4.b("Dictation: own audio capture unavailable");
                    this.l = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new vj3(qp3Var2, xq3Var, (byte) 14), "DictationAudio");
                qp3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(lp3 lp3Var) {
        k(lp3Var, this.A);
    }

    public final void k(final lp3 lp3Var, boolean z) {
        this.u = true;
        final int i = this.s + 1;
        this.s = i;
        this.m = lp3Var;
        final String str = ((jp3) lp3Var.b).a + ":" + ((String) lp3Var.c);
        DictationAsr.C0((jp3) lp3Var.b, z, new kp3() {
            @Override
            public final void a(boolean z2) {
                np3 np3Var;
                int i2;
                String str2;
                np3 np3Var2;
                np3 np3Var3;
                cr3 cr3Var = cr3.this;
                int i3 = i;
                String str3 = str;
                lp3 lp3Var2 = lp3Var;
                if (!cr3Var.i && i3 == cr3Var.s) {
                    if (!z2) {
                        cr3Var.d("speech model download failed");
                        return;
                    }
                    if (cr3Var.o != null) {
                        if (!DictationAsr.F() && (str2 = cr3Var.p) != null && (np3Var2 = cr3Var.o.h) != null && ((np3Var3 = (np3) cr3Var.q.get(str2)) == null || np3Var2.c >= np3Var3.c)) {
                            cr3Var.q.put(cr3Var.p, np3Var2);
                        }
                        cr3Var.o.p = true;
                    }
                    if (!DictationAsr.F()) {
                        np3Var = (np3) cr3Var.q.get(str3);
                    } else {
                        np3Var = null;
                    }
                    cr3Var.p = str3;
                    cr3Var.o = new op3(cr3Var.l, lp3Var2, np3Var, new wf(cr3Var, i3, lp3Var2, (byte) 4));
                    if (np3Var != null) {
                        StringBuilder p = dt8.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(np3Var.a.length());
                        p.append(" chars) from ");
                        p.append(np3Var.c / 32);
                        p.append(" ms");
                        cg4.b(p.toString());
                    }
                    op3 op3Var = cr3Var.o;
                    if (np3Var != null) {
                        i2 = np3Var.c;
                    } else {
                        i2 = 0;
                    }
                    op3Var.getClass();
                    new Thread(new f33(op3Var, i2, (byte) 2), "DictationAsr").start();
                    if (cr3Var.h) {
                        cr3Var.e();
                    }
                }
            }
        });
    }

    public final void l(kq3 kq3Var) {
        String str = this.H;
        if (str != null && kq3Var != null && str.equals(kq3Var.a) && kq3Var.b >= 0.6f) {
            String str2 = this.H;
            ExecutorService executorService = DictationLid.a;
            if (str2 != null && !str2.equals(mj7.e1().getString("tinylid_lang", null))) {
                mj7.e1().edit().putString("tinylid_lang", str2).apply();
            }
        }
    }

    public final void m(String str) {
        jp3 Z;
        if (!this.i && this.n && this.l != null && (Z = DictationAsr.Z(str)) != null) {
            this.t = false;
            this.f.removeCallbacks(this.I);
            n(str);
            k(new lp3(Z, str, this.k, (byte) 0), true);
        }
    }

    public final void n(String str) {
        if (str != null && !fq3.i(str, this.C)) {
            this.C = str;
            this.d.l(str);
        }
    }

    public final void o() {
        String str;
        String str2;
        boolean z;
        lp3 lp3Var;
        long j;
        final byte b;
        long j2;
        byte b2;
        int i;
        String str3;
        byte b3;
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
        qs9.r(str2, sb);
        final byte b4 = 0;
        Handler handler = this.f;
        final byte b5 = 1;
        if (z2) {
            this.L = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.M = 0L;
            handler.post(this.K);
            b(new vc((byte) 10), 500L);
            int i2 = 0;
            while (i2 < 5) {
                final int i3 = i2 + 1;
                String[] strArr = O[i2];
                String str4 = strArr[b4];
                final String str5 = strArr[b5];
                if (i2 == 0) {
                    j = j3;
                } else {
                    j = 140;
                }
                b(new Runnable(this) {
                    public final cr3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i4 = i3;
                        cr3 cr3Var = this.b;
                        switch (b6) {
                            case 0:
                                cr3Var.j = i4;
                                ir3 ir3Var = cr3Var.g;
                                if (ir3Var.f) {
                                    ir3Var.c("superseded");
                                }
                                ir3Var.e = i4;
                                ir3Var.f = true;
                                ir3Var.b = "";
                                ir3Var.c = "";
                                ir3Var.d = false;
                                ir3Var.i("session " + i4 + " begin");
                                cg4.b("Dictation: session " + i4 + " start (simulated)");
                                return;
                            default:
                                ir3 ir3Var2 = cr3Var.g;
                                if (!cr3Var.i) {
                                    if (!ir3Var2.g(i4) && i4 != cr3Var.j) {
                                        z3 = false;
                                    }
                                    StringBuilder l = qs9.l(i4, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    qs9.r(str6, l);
                                    if (z3) {
                                        ir3Var2.f(i4, "no match");
                                        cr3Var.d.h(ir3Var2.m());
                                        if (cr3Var.h) {
                                            cr3Var.d(null);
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
                int i4 = 3;
                if (i2 == 2) {
                    b(new tq3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final cr3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i42 = i3;
                            cr3 cr3Var = this.b;
                            switch (b6) {
                                case 0:
                                    cr3Var.j = i42;
                                    ir3 ir3Var = cr3Var.g;
                                    if (ir3Var.f) {
                                        ir3Var.c("superseded");
                                    }
                                    ir3Var.e = i42;
                                    ir3Var.f = true;
                                    ir3Var.b = "";
                                    ir3Var.c = "";
                                    ir3Var.d = false;
                                    ir3Var.i("session " + i42 + " begin");
                                    cg4.b("Dictation: session " + i42 + " start (simulated)");
                                    return;
                                default:
                                    ir3 ir3Var2 = cr3Var.g;
                                    if (!cr3Var.i) {
                                        if (!ir3Var2.g(i42) && i42 != cr3Var.j) {
                                            z3 = false;
                                        }
                                        StringBuilder l = qs9.l(i42, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        qs9.r(str6, l);
                                        if (z3) {
                                            ir3Var2.f(i42, "no match");
                                            cr3Var.d.h(ir3Var2.m());
                                            if (cr3Var.h) {
                                                cr3Var.d(null);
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
                    int i5 = b4;
                    while (i5 < length) {
                        String[] split2 = split[i5].split(" ");
                        StringBuilder sb2 = new StringBuilder();
                        int i6 = b4;
                        while (i6 < split2.length) {
                            if (i6 > 0) {
                                sb2.append(c);
                            }
                            sb2.append(split2[i6]);
                            final String sb3 = sb2.toString();
                            if (i2 == i4) {
                                if (split2[i6].equals("now")) {
                                    b3 = 300;
                                } else if (split2[i6].equals("text")) {
                                    b3 = 800;
                                } else if (split2[i6].equals("word")) {
                                    b3 = 1100;
                                } else if (split2[i6].equals("pause")) {
                                    b3 = 1500;
                                } else {
                                    b3 = b4;
                                }
                                j2 = b3;
                            } else {
                                j2 = 0;
                            }
                            long length2 = (split2[i6].length() * 24) + j2 + 170 + ((long) (Math.random() * 60.0d));
                            if (!split2[i6].equals("feature")) {
                                if (split2[i6].equals("office")) {
                                    b2 = 0;
                                } else {
                                    b(new Runnable(this) {
                                        public final cr3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i7 = i3;
                                            cr3 cr3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    cr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    cr3Var.g(i7, str6);
                                                    return;
                                                case 1:
                                                    cr3Var.f(i7, str6);
                                                    return;
                                                case 2:
                                                    cr3Var.J = SystemClock.elapsedRealtime() + 400;
                                                    cr3Var.g(i7, str6);
                                                    return;
                                                default:
                                                    cr3Var.g(i7, str6);
                                                    return;
                                            }
                                        }
                                    }, length2);
                                    i = 3;
                                    i6++;
                                    i4 = i;
                                    b4 = 0;
                                    c = ' ';
                                }
                            } else {
                                b2 = b4;
                            }
                            String substring = sb3.substring(b2, sb3.length() - split2[i6].length());
                            if (split2[i6].equals("feature")) {
                                str3 = "feet";
                            } else {
                                str3 = "offers";
                            }
                            final String concat = substring.concat(str3);
                            b(new Runnable(this) {
                                public final cr3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i7 = i3;
                                    cr3 cr3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            cr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            cr3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            cr3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            cr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            cr3Var.g(i7, str6);
                                            return;
                                        default:
                                            cr3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final cr3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i7 = i3;
                                    cr3 cr3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            cr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            cr3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            cr3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            cr3Var.J = SystemClock.elapsedRealtime() + 400;
                                            cr3Var.g(i7, str6);
                                            return;
                                        default:
                                            cr3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, 180L);
                            i6++;
                            i4 = i;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new vc((byte) 10), 650L);
                        i5++;
                        b4 = 0;
                        c = ' ';
                    }
                    if (str5.startsWith("!")) {
                        b = 1;
                        str5 = str5.substring(1);
                    } else {
                        b = 1;
                    }
                    b(new Runnable(this) {
                        public final cr3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i7 = i3;
                            cr3 cr3Var = this.b;
                            switch (b6) {
                                case 0:
                                    cr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    cr3Var.g(i7, str6);
                                    return;
                                case 1:
                                    cr3Var.f(i7, str6);
                                    return;
                                case 2:
                                    cr3Var.J = SystemClock.elapsedRealtime() + 400;
                                    cr3Var.g(i7, str6);
                                    return;
                                default:
                                    cr3Var.g(i7, str6);
                                    return;
                            }
                        }
                    }, 900L);
                }
                i2 = i3;
                b4 = 0;
                c = ' ';
                b5 = 1;
                j3 = 0;
            }
            b(new tq3(this, (byte) 0), 1300L);
            return;
        }
        if (this.l == null) {
            i();
        }
        int i7 = this.b;
        long j4 = this.c;
        Context context = this.a;
        this.k = fq3.f(context, i7, j4);
        if (this.m == null) {
            d("speech recognition unavailable");
        } else if (this.l == null) {
            d("microphone error");
        } else {
            this.n = true;
            boolean C = DictationAsr.C();
            boolean H = DictationAsr.H();
            this.t = H;
            if (H) {
                if (this.A) {
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                } else {
                    ExecutorService executorService2 = DictationLid.a;
                    if (DictationAsr.H()) {
                        jp3[] a0 = DictationAsr.a0();
                        int length3 = a0.length;
                        int i8 = 0;
                        while (true) {
                            if (i8 < length3) {
                                jp3 jp3Var = a0[i8];
                                if (DictationAsr.D(jp3Var) && DictationAsr.L(jp3Var)) {
                                    z = true;
                                    break;
                                }
                                i8++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        DictationLid.a(context, z, true);
                    }
                }
                if (C && DictationAsr.F()) {
                    String string = mj7.e1().getString("tinylid_lang", null);
                    if (string != null) {
                        lp3Var = DictationAsr.o0(string, this.m);
                    } else {
                        lp3Var = null;
                    }
                    if (lp3Var != null) {
                        this.m = lp3Var;
                    }
                } else {
                    ArrayList h = fq3.h(context);
                    int size = h.size();
                    lp3 lp3Var2 = null;
                    int i9 = 0;
                    while (i9 < size) {
                        Object obj = h.get(i9);
                        i9++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (lp3Var2 = DictationAsr.o0(language, this.m)) != null) {
                            break;
                        }
                    }
                    if (lp3Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = mj7.e1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            lp3Var2 = DictationAsr.o0(string2, this.m);
                        }
                    }
                    if (lp3Var2 == null) {
                        lp3 lp3Var3 = this.m;
                        lp3Var2 = new lp3((jp3) lp3Var3.b, lp3Var3.s(), (List) this.m.d, (byte) 0);
                    }
                    this.m = lp3Var2;
                }
                handler.postDelayed(this.I, 700L);
            } else {
                n(this.m.s());
            }
            StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
            sb4.append(this.m);
            sb4.append(" (candidates ");
            sb4.append(this.k);
            sb4.append(", last sure ");
            ExecutorService executorService4 = DictationLid.a;
            sb4.append(mj7.e1().getString("tinylid_lang", null));
            sb4.append(")");
            cg4.b(sb4.toString());
            if (this.t && C && !DictationAsr.I((jp3) this.m.b) && !DictationAsr.D((jp3) this.m.b)) {
                qs9.r(((jp3) this.m.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.m);
            }
        }
    }

    public final void p() {
        boolean z;
        lp3 h;
        qp3 qp3Var;
        int i;
        if (this.i) {
            return;
        }
        this.h = true;
        cg4.b("Dictation: stop requested (session " + this.j + ")");
        if (this.e) {
            Handler handler = this.f;
            handler.removeCallbacksAndMessages(null);
            this.g.f(this.j, "stop");
            this.d.h(this.g.m());
            handler.postDelayed(new tq3(this, (byte) 2), 350L);
        } else if (this.n) {
            final boolean z2 = this.w;
            final kq3 n = DictationLid.n(0.0f, this.G);
            if (z2 && (n == null || n.b >= 0.8f)) {
                z = false;
            } else {
                z = true;
            }
            if (this.t && z && !this.x && DictationLid.c != 0 && (qp3Var = this.l) != null) {
                this.x = true;
                final int i2 = this.s;
                qp3Var.d();
                qp3 qp3Var2 = this.l;
                final byte[] b = qp3Var2.b(0, qp3Var2.c());
                final uq3 uq3Var = new uq3(i2, this, z2);
                if (this.u) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.G != null) {
                    DictationLid.a.execute(new vj3(b, new zmc() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            cr3 cr3Var = cr3.this;
                            if (!cr3Var.i) {
                                if (i2 == cr3Var.s) {
                                    if (z2 && num.intValue() - cr3Var.E < 1000) {
                                        cr3Var.l(n);
                                        cr3Var.e();
                                        return;
                                    }
                                    int intValue = num.intValue();
                                    int i4 = cr3Var.E;
                                    uq3 uq3Var2 = uq3Var;
                                    if (intValue <= i4) {
                                        uq3Var2.a(cr3Var.G, 0L, i4);
                                        return;
                                    }
                                    DictationLid.j(i3, uq3Var2, cr3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 18));
                    return;
                } else {
                    DictationLid.j(i3, uq3Var, a(), b);
                    return;
                }
            }
            if (z2) {
                l(n);
            }
            if (!this.u && (h = h()) != null) {
                qp3 qp3Var3 = this.l;
                if (qp3Var3 != null) {
                    qp3Var3.d();
                }
                n(h.s());
                j(h);
                return;
            }
            e();
        } else {
            d(null);
        }
    }
}
