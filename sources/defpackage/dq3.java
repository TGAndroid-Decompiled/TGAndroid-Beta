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
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
public final class dq3 {
    public static final int[] L = {1000, 2000, 5000, 10000};
    public static final String[][] M = {new String[]{"hey guys how are you", "Hey guys, how are you?"}, new String[]{"what do you think about this new feature | I recorded it this morning on my way to the office", "!I recorded it this morning on my way to the office."}, new String[]{"~", ""}, new String[]{"I think dictation looks really nice now and the text keeps every word even when I pause for a while", "I think dictation looks really nice now, and the text keeps every word even when I pause for a while."}, new String[]{"let's test it a bit more | then ship it to everyone this week if nobody finds a problem", "!Then ship it to everyone this week if nobody finds a problem."}};
    public so3 A;
    public String B;
    public int C;
    public int D;
    public long E;
    public float[] F;
    public final bq3 G;
    public long H;
    public final bq3 I;
    public long J;
    public long K;
    public final Context a;
    public final long b;
    public final cq3 c;
    public final boolean d;
    public final Handler e = new Handler(Looper.getMainLooper());
    public final jq3 f;
    public boolean g;
    public boolean h;
    public int i;
    public ArrayList j;
    public so3 k;
    public no3 l;
    public boolean m;
    public qo3 n;
    public String o;
    public final HashMap p;
    public String q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public boolean z;

    public dq3(Context context, int i, long j, boolean z, cq3 cq3Var) {
        jq3 jq3Var = new jq3();
        this.f = jq3Var;
        this.j = new ArrayList();
        this.p = new HashMap();
        this.q = "";
        this.G = new bq3(this, (byte) 0);
        this.I = new bq3(this, (byte) 1);
        this.a = context.getApplicationContext();
        this.b = j;
        this.d = z;
        this.c = cq3Var;
        jq3Var.g = new cc3((byte) 23);
    }

    public final String a() {
        String[] strArr = DictationLid.d;
        no3 no3Var = this.l;
        lo3[] lo3VarArr = DictationAsr.a;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = (ArrayList) no3Var.d;
        if (arrayList != null) {
            linkedHashSet.addAll(arrayList);
        }
        if (strArr != null) {
            for (String str : strArr) {
                if (!linkedHashSet.contains(str) && DictationAsr.Q(str, no3Var, false, false) != null) {
                    linkedHashSet.add(str);
                }
            }
        }
        return TextUtils.join(",", linkedHashSet);
    }

    public final void b(Runnable runnable, long j) {
        this.K += j;
        this.e.postAtTime(new ui3(this, runnable, (byte) 20), SystemClock.uptimeMillis() + this.K);
    }

    public final void c() {
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        qo3 qo3Var = this.n;
        if (qo3Var != null) {
            qo3Var.n = true;
        }
        so3 so3Var = this.k;
        if (so3Var != null) {
            so3Var.d();
            this.k = null;
        }
    }

    public final void d(String str) {
        String m;
        if (this.h) {
            return;
        }
        this.h = true;
        this.e.removeCallbacksAndMessages(null);
        qo3 qo3Var = this.n;
        if (qo3Var != null) {
            qo3Var.n = true;
        }
        so3 so3Var = this.k;
        if (so3Var != null) {
            so3Var.d();
            this.k = null;
        }
        if (this.m) {
            m = this.q;
        } else {
            m = this.f.m();
        }
        StringBuilder p = op8.p("Dictation: finish error=", str, " sessions=");
        p.append(this.i);
        p.append(" chars=");
        p.append(m.length());
        ve4.b(p.toString());
        this.c.a(m, str);
    }

    public final void e() {
        qo3 qo3Var = this.n;
        if (qo3Var == null) {
            so3 so3Var = this.k;
            if (so3Var != null) {
                so3Var.d();
            }
            if (!this.t) {
                d(null);
                return;
            }
            return;
        }
        qo3Var.q = new vp3(this, (byte) 1);
        qo3Var.m = true;
    }

    public final void f(int i, String str) {
        String str2;
        boolean z;
        if (!this.h) {
            jq3 jq3Var = this.f;
            boolean g = jq3Var.g(i);
            StringBuilder m = dn9.m(i, "Dictation: session ", " final ");
            m.append(jq3.b(str));
            if (g) {
                str2 = "";
            } else {
                str2 = " (stale)";
            }
            dn9.s(str2, m);
            if (g) {
                if (!jq3Var.g(i)) {
                    StringBuilder m2 = dn9.m(i, "session ", " STALE final ignored (current ");
                    m2.append(jq3Var.e);
                    m2.append(", open ");
                    m2.append(jq3Var.f);
                    m2.append("): ");
                    m2.append(jq3.b(str));
                    jq3Var.i(m2.toString());
                    z = false;
                } else {
                    String m3 = jq3Var.m();
                    String trim = str.trim();
                    if (!trim.isEmpty()) {
                        ArrayList n = jq3.n(trim);
                        ArrayList n2 = jq3.n(jq3Var.b);
                        if (!n2.isEmpty() && jq3.l(n, n2, Math.min(3, n2.size()))) {
                            jq3Var.b = "";
                            jq3Var.c = trim;
                        } else {
                            jq3Var.a(trim, jq3Var.d);
                        }
                    }
                    jq3Var.c("final");
                    z = !m3.equals(jq3Var.m());
                }
                if (z) {
                    this.c.f(jq3Var.m());
                }
                if (this.g) {
                    d(null);
                }
            }
        }
    }

    public final void g(int i, String str) {
        if (!this.h) {
            jq3 jq3Var = this.f;
            boolean z = false;
            if (!jq3Var.g(i)) {
                StringBuilder m = dn9.m(i, "session ", " STALE partial ignored (current ");
                m.append(jq3Var.e);
                m.append(", open ");
                m.append(jq3Var.f);
                m.append("): ");
                m.append(jq3.b(str));
                jq3Var.i(m.toString());
            } else {
                String m2 = jq3Var.m();
                String trim = str.trim();
                if (!str.isEmpty() && Character.isWhitespace(str.charAt(0))) {
                    z = true;
                }
                jq3Var.a(trim, z);
                z = !m2.equals(jq3Var.m());
            }
            if (z && !this.g) {
                this.c.f(jq3Var.m());
            }
        }
    }

    public final no3 h() {
        lo3 R;
        ArrayList e = ip3.e(this.a);
        int size = e.size();
        int i = 0;
        while (i < size) {
            Object obj = e.get(i);
            i++;
            String language = Locale.forLanguageTag((String) obj).getLanguage();
            if (!TextUtils.isEmpty(language) && (R = DictationAsr.R(language)) != null) {
                return new no3(R, language, this.j, (byte) 0);
            }
        }
        return null;
    }

    public final void i() {
        int state;
        AudioRecord audioRecord;
        if (!this.d && this.k == null && !this.h) {
            so3 so3Var = this.A;
            if (so3Var != null) {
                this.k = so3Var;
                so3Var.g = new yp3(this, (byte) 0);
                this.l = DictationAsr.c0(ip3.c(this.a, this.b));
                return;
            }
            no3 c0 = DictationAsr.c0(ip3.c(this.a, this.b));
            this.l = c0;
            if (c0 != null) {
                so3 so3Var2 = new so3();
                this.k = so3Var2;
                yp3 yp3Var = new yp3(this, (byte) 1);
                try {
                    AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, Math.max(AudioRecord.getMinBufferSize(16000, 16, 2), 12800));
                    so3Var2.e = audioRecord2;
                    state = audioRecord2.getState();
                    audioRecord = so3Var2.e;
                } catch (Exception e) {
                    ve4.e("Dictation: audio capture", e);
                    AudioRecord audioRecord3 = so3Var2.e;
                    if (audioRecord3 != null) {
                        audioRecord3.release();
                    }
                    so3Var2.e = null;
                }
                if (state != 1) {
                    audioRecord.release();
                    so3Var2.e = null;
                    ve4.b("Dictation: own audio capture unavailable");
                    this.k = null;
                    return;
                }
                audioRecord.startRecording();
                Thread thread = new Thread(new ui3(so3Var2, yp3Var, (byte) 15), "DictationAudio");
                so3Var2.f = thread;
                thread.start();
            }
        }
    }

    public final void j(no3 no3Var) {
        k(no3Var, this.z);
    }

    public final void k(final no3 no3Var, boolean z) {
        this.t = true;
        final int i = this.r + 1;
        this.r = i;
        this.l = no3Var;
        final String str = ((lo3) no3Var.b).a + ":" + ((String) no3Var.c);
        DictationAsr.s0((lo3) no3Var.b, z, new mo3() {
            @Override
            public final void a(boolean z2) {
                po3 po3Var;
                int i2;
                String str2;
                po3 po3Var2;
                po3 po3Var3;
                dq3 dq3Var = dq3.this;
                int i3 = i;
                String str3 = str;
                no3 no3Var2 = no3Var;
                if (!dq3Var.h && i3 == dq3Var.r) {
                    if (!z2) {
                        dq3Var.d("speech model download failed");
                        return;
                    }
                    if (dq3Var.n != null) {
                        if (!DictationAsr.B() && (str2 = dq3Var.o) != null && (po3Var2 = dq3Var.n.h) != null && ((po3Var3 = (po3) dq3Var.p.get(str2)) == null || po3Var2.c >= po3Var3.c)) {
                            dq3Var.p.put(dq3Var.o, po3Var2);
                        }
                        dq3Var.n.n = true;
                    }
                    if (!DictationAsr.B()) {
                        po3Var = (po3) dq3Var.p.get(str3);
                    } else {
                        po3Var = null;
                    }
                    dq3Var.o = str3;
                    dq3Var.n = new qo3(dq3Var.k, no3Var2, po3Var, new jf(dq3Var, i3, no3Var2, (byte) 4));
                    if (po3Var != null) {
                        StringBuilder p = op8.p("Dictation: tinyasr: restored ", str3, " (");
                        p.append(po3Var.a.length());
                        p.append(" chars) from ");
                        p.append(po3Var.c / 32);
                        p.append(" ms");
                        ve4.b(p.toString());
                    }
                    qo3 qo3Var = dq3Var.n;
                    if (po3Var != null) {
                        i2 = po3Var.c;
                    } else {
                        i2 = 0;
                    }
                    qo3Var.getClass();
                    new Thread(new en3(qo3Var, i2, (byte) 1), "DictationAsr").start();
                    if (dq3Var.g) {
                        dq3Var.e();
                    }
                }
            }
        });
    }

    public final void l(String str) {
        lo3 R;
        if (!this.h && this.m && this.k != null && (R = DictationAsr.R(str)) != null) {
            this.s = false;
            this.e.removeCallbacks(this.G);
            m(str);
            k(new no3(R, str, this.j, (byte) 0), true);
        }
    }

    public final void m(String str) {
        if (str != null && !ip3.f(str, this.B)) {
            this.B = str;
            this.c.i(str);
        }
    }

    public final void n() {
        String str;
        String str2;
        boolean z;
        no3 no3Var;
        long j;
        final byte b;
        long j2;
        byte b2;
        int i;
        String str3;
        byte b3;
        StringBuilder sb = new StringBuilder("Dictation: start ");
        boolean z2 = this.d;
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
        if (this.k != null) {
            str2 = " (captured " + (this.k.c() / 32) + " ms already)";
        } else {
            str2 = "";
        }
        dn9.s(str2, sb);
        final byte b4 = 0;
        Handler handler = this.e;
        final byte b5 = 1;
        if (z2) {
            this.J = SystemClock.elapsedRealtime();
            long j3 = 0;
            this.K = 0L;
            handler.post(this.I);
            b(new rc((byte) 10), 500L);
            int i2 = 0;
            while (i2 < 5) {
                final int i3 = i2 + 1;
                String[] strArr = M[i2];
                String str4 = strArr[b4];
                final String str5 = strArr[b5];
                if (i2 == 0) {
                    j = j3;
                } else {
                    j = 140;
                }
                b(new Runnable(this) {
                    public final dq3 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b6 = b4;
                        String str6 = "";
                        boolean z3 = true;
                        int i4 = i3;
                        dq3 dq3Var = this.b;
                        switch (b6) {
                            case 0:
                                dq3Var.i = i4;
                                jq3 jq3Var = dq3Var.f;
                                if (jq3Var.f) {
                                    jq3Var.c("superseded");
                                }
                                jq3Var.e = i4;
                                jq3Var.f = true;
                                jq3Var.b = "";
                                jq3Var.c = "";
                                jq3Var.d = false;
                                jq3Var.i("session " + i4 + " begin");
                                ve4.b("Dictation: session " + i4 + " start (simulated)");
                                return;
                            default:
                                jq3 jq3Var2 = dq3Var.f;
                                if (!dq3Var.h) {
                                    if (!jq3Var2.g(i4) && i4 != dq3Var.i) {
                                        z3 = false;
                                    }
                                    StringBuilder m = dn9.m(i4, "Dictation: session ", " no match");
                                    if (!z3) {
                                        str6 = " (stale, ignored)";
                                    }
                                    dn9.s(str6, m);
                                    if (z3) {
                                        jq3Var2.f(i4, "no match");
                                        dq3Var.c.f(jq3Var2.m());
                                        if (dq3Var.g) {
                                            dq3Var.d(null);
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
                    b(new vp3(this, (byte) 3), 60L);
                }
                if (str4.equals("~")) {
                    b(new Runnable(this) {
                        public final dq3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b5;
                            String str6 = "";
                            boolean z3 = true;
                            int i42 = i3;
                            dq3 dq3Var = this.b;
                            switch (b6) {
                                case 0:
                                    dq3Var.i = i42;
                                    jq3 jq3Var = dq3Var.f;
                                    if (jq3Var.f) {
                                        jq3Var.c("superseded");
                                    }
                                    jq3Var.e = i42;
                                    jq3Var.f = true;
                                    jq3Var.b = "";
                                    jq3Var.c = "";
                                    jq3Var.d = false;
                                    jq3Var.i("session " + i42 + " begin");
                                    ve4.b("Dictation: session " + i42 + " start (simulated)");
                                    return;
                                default:
                                    jq3 jq3Var2 = dq3Var.f;
                                    if (!dq3Var.h) {
                                        if (!jq3Var2.g(i42) && i42 != dq3Var.i) {
                                            z3 = false;
                                        }
                                        StringBuilder m = dn9.m(i42, "Dictation: session ", " no match");
                                        if (!z3) {
                                            str6 = " (stale, ignored)";
                                        }
                                        dn9.s(str6, m);
                                        if (z3) {
                                            jq3Var2.f(i42, "no match");
                                            dq3Var.c.f(jq3Var2.m());
                                            if (dq3Var.g) {
                                                dq3Var.d(null);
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
                                        public final dq3 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override
                                        public final void run() {
                                            byte b6 = r4;
                                            String str6 = sb3;
                                            int i7 = i3;
                                            dq3 dq3Var = this.b;
                                            switch (b6) {
                                                case 0:
                                                    dq3Var.H = SystemClock.elapsedRealtime() + 400;
                                                    dq3Var.g(i7, str6);
                                                    return;
                                                case 1:
                                                    dq3Var.f(i7, str6);
                                                    return;
                                                case 2:
                                                    dq3Var.H = SystemClock.elapsedRealtime() + 400;
                                                    dq3Var.g(i7, str6);
                                                    return;
                                                default:
                                                    dq3Var.g(i7, str6);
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
                                public final dq3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = concat;
                                    int i7 = i3;
                                    dq3 dq3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            dq3Var.H = SystemClock.elapsedRealtime() + 400;
                                            dq3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            dq3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            dq3Var.H = SystemClock.elapsedRealtime() + 400;
                                            dq3Var.g(i7, str6);
                                            return;
                                        default:
                                            dq3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, length2);
                            i = 3;
                            b(new Runnable(this) {
                                public final dq3 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void run() {
                                    byte b6 = r4;
                                    String str6 = sb3;
                                    int i7 = i3;
                                    dq3 dq3Var = this.b;
                                    switch (b6) {
                                        case 0:
                                            dq3Var.H = SystemClock.elapsedRealtime() + 400;
                                            dq3Var.g(i7, str6);
                                            return;
                                        case 1:
                                            dq3Var.f(i7, str6);
                                            return;
                                        case 2:
                                            dq3Var.H = SystemClock.elapsedRealtime() + 400;
                                            dq3Var.g(i7, str6);
                                            return;
                                        default:
                                            dq3Var.g(i7, str6);
                                            return;
                                    }
                                }
                            }, 180L);
                            i6++;
                            i4 = i;
                            b4 = 0;
                            c = ' ';
                        }
                        b(new rc((byte) 10), 650L);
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
                        public final dq3 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b6 = b;
                            String str6 = str5;
                            int i7 = i3;
                            dq3 dq3Var = this.b;
                            switch (b6) {
                                case 0:
                                    dq3Var.H = SystemClock.elapsedRealtime() + 400;
                                    dq3Var.g(i7, str6);
                                    return;
                                case 1:
                                    dq3Var.f(i7, str6);
                                    return;
                                case 2:
                                    dq3Var.H = SystemClock.elapsedRealtime() + 400;
                                    dq3Var.g(i7, str6);
                                    return;
                                default:
                                    dq3Var.g(i7, str6);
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
            b(new vp3(this, (byte) 0), 1300L);
            return;
        }
        if (this.k == null) {
            i();
        }
        long j4 = this.b;
        Context context = this.a;
        this.j = ip3.c(context, j4);
        if (this.l == null) {
            d("speech recognition unavailable");
        } else if (this.k == null) {
            d("microphone error");
        } else {
            this.m = true;
            boolean y = DictationAsr.y();
            this.s = y;
            if (y) {
                if (this.z) {
                    if (context == null) {
                        ExecutorService executorService = DictationLid.a;
                    } else {
                        DictationLid.a(context, true, true);
                    }
                } else {
                    ExecutorService executorService2 = DictationLid.a;
                    if (DictationAsr.y()) {
                        lo3[] S = DictationAsr.S();
                        int length3 = S.length;
                        int i7 = 0;
                        while (true) {
                            if (i7 < length3) {
                                lo3 lo3Var = S[i7];
                                if (DictationAsr.z(lo3Var) && DictationAsr.F(lo3Var)) {
                                    z = true;
                                    break;
                                }
                                i7++;
                            } else {
                                z = false;
                                break;
                            }
                        }
                        DictationLid.a(context, z, true);
                    }
                }
                if (DictationAsr.B()) {
                    String string = zg7.e1().getString("tinylid_lang", null);
                    if (string != null) {
                        no3Var = DictationAsr.e0(string, this.l);
                    } else {
                        no3Var = null;
                    }
                    if (no3Var != null) {
                        this.l = no3Var;
                    }
                } else {
                    ArrayList e = ip3.e(context);
                    int size = e.size();
                    no3 no3Var2 = null;
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = e.get(i8);
                        i8++;
                        String language = Locale.forLanguageTag((String) obj).getLanguage();
                        if (!TextUtils.isEmpty(language) && (no3Var2 = DictationAsr.e0(language, this.l)) != null) {
                            break;
                        }
                    }
                    if (no3Var2 == null) {
                        ExecutorService executorService3 = DictationLid.a;
                        String string2 = zg7.e1().getString("tinylid_lang", null);
                        if (string2 != null) {
                            no3Var2 = DictationAsr.e0(string2, this.l);
                        }
                    }
                    if (no3Var2 == null) {
                        no3 no3Var3 = this.l;
                        no3Var2 = new no3((lo3) no3Var3.b, no3Var3.t(), (ArrayList) this.l.d, (byte) 0);
                    }
                    this.l = no3Var2;
                }
                handler.postDelayed(this.G, 700L);
            } else {
                m(this.l.t());
            }
            StringBuilder sb4 = new StringBuilder("Dictation: tinyasr route: ");
            sb4.append(this.l);
            sb4.append(" (candidates ");
            sb4.append(this.j);
            sb4.append(", last sure ");
            ExecutorService executorService4 = DictationLid.a;
            sb4.append(zg7.e1().getString("tinylid_lang", null));
            sb4.append(")");
            ve4.b(sb4.toString());
            if (this.s && !DictationAsr.D((lo3) this.l.b) && !DictationAsr.z((lo3) this.l.b)) {
                dn9.s(((lo3) this.l.b).a, new StringBuilder("Dictation: tinyasr: waiting for tinylid before downloading "));
            } else {
                j(this.l);
            }
        }
    }

    public final void o() {
        no3 h;
        so3 so3Var;
        int i;
        if (this.h) {
            return;
        }
        this.g = true;
        ve4.b("Dictation: stop requested (session " + this.i + ")");
        if (this.d) {
            Handler handler = this.e;
            handler.removeCallbacksAndMessages(null);
            this.f.f(this.i, "stop");
            this.c.f(this.f.m());
            handler.postDelayed(new vp3(this, (byte) 2), 350L);
        } else if (this.m) {
            if (this.s && !this.v && !this.w && DictationLid.c != 0 && (so3Var = this.k) != null) {
                this.w = true;
                final int i2 = this.r;
                so3Var.d();
                so3 so3Var2 = this.k;
                final byte[] b = so3Var2.b(0, so3Var2.c());
                final dh dhVar = new dh(this, i2, (byte) 7);
                if (this.t) {
                    i = 500;
                } else {
                    i = 1000;
                }
                final int i3 = i;
                if (this.F != null) {
                    DictationLid.a.execute(new ui3(b, new qic() {
                        @Override
                        public final void a(Object obj) {
                            Integer num = (Integer) obj;
                            dq3 dq3Var = dq3.this;
                            if (!dq3Var.h) {
                                if (i2 == dq3Var.r) {
                                    int intValue = num.intValue();
                                    int i4 = dq3Var.D;
                                    dh dhVar2 = dhVar;
                                    if (intValue <= i4) {
                                        dhVar2.a(dq3Var.F, 0L, i4);
                                        return;
                                    }
                                    DictationLid.i(i3, dhVar2, dq3Var.a(), b);
                                }
                            }
                        }
                    }, (byte) 19));
                } else {
                    DictationLid.i(i3, dhVar, a(), b);
                }
            } else if (!this.t && (h = h()) != null) {
                so3 so3Var3 = this.k;
                if (so3Var3 != null) {
                    so3Var3.d();
                }
                m(h.t());
                j(h);
            } else {
                e();
            }
        } else {
            d(null);
        }
    }
}
