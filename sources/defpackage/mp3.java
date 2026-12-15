package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class mp3 {
    public final op3 a;
    public final hp3 b;
    public final String c;
    public final wf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public lp3 h;
    public int i;
    public final int j;
    public final int k;
    public String l;
    public int m;
    public boolean n;
    public volatile boolean o;
    public volatile boolean p;
    public volatile int q;
    public volatile String r;
    public qq3 s;

    public mp3(op3 op3Var, jp3 jp3Var, lp3 lp3Var, wf wfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = op3Var;
        this.b = (hp3) jp3Var.b;
        this.c = (String) jp3Var.c;
        this.d = wfVar;
        if (lp3Var != null && !TextUtils.isEmpty(lp3Var.a)) {
            sb.append(lp3Var.a);
            int[] iArr = lp3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = go4.g(iArr[i], i, 1, this.f);
            }
            this.g = lp3Var.b;
            this.h = lp3Var;
            this.q = lp3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp3.a(java.lang.String):void");
    }

    public final void b(final Runnable runnable) {
        final String sb = this.e.toString();
        final String str = this.l;
        final boolean z = this.n;
        final int i = this.m;
        final int max = Math.max(0, this.q);
        final String q = DictationAsr.q(sb, str, z);
        int size = this.f.size();
        final int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) this.f.get(i2)).intValue();
        }
        bm.f3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                mp3 mp3Var = mp3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = q;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!mp3Var.p) {
                    mp3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        mp3Var.h = new lp3(i3, str3, iArr2);
                    }
                    wf wfVar = mp3Var.d;
                    zq3 zq3Var = (zq3) wfVar.c;
                    int i5 = wfVar.b;
                    jp3 jp3Var = (jp3) wfVar.d;
                    if (!zq3Var.i && i5 == zq3Var.s) {
                        String q2 = DictationAsr.q(str4, str5, z2);
                        zq3Var.r = q2;
                        if (!q2.trim().isEmpty()) {
                            mp3 mp3Var2 = zq3Var.o;
                            if (mp3Var2 != null) {
                                str2 = mp3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = jp3Var.s();
                            }
                            zq3Var.n(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.q(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!zq3Var.h) {
                            zq3Var.d.i(length, zq3Var.r);
                        }
                    }
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            }
        });
    }
}
