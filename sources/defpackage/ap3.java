package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class ap3 {
    public final cp3 a;
    public final vo3 b;
    public final String c;
    public final wf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public zo3 h;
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
    public eq3 s;

    public ap3(cp3 cp3Var, xo3 xo3Var, zo3 zo3Var, wf wfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.l = "";
        this.q = -1;
        this.a = cp3Var;
        this.b = (vo3) xo3Var.b;
        this.c = (String) xo3Var.c;
        this.d = wfVar;
        if (zo3Var != null && !TextUtils.isEmpty(zo3Var.a)) {
            sb.append(zo3Var.a);
            int[] iArr = zo3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = bh4.g(iArr[i], i, 1, this.f);
            }
            this.g = zo3Var.b;
            this.h = zo3Var;
            this.q = zo3Var.c;
        }
        this.j = this.e.length();
        this.k = this.f.size();
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap3.a(java.lang.String):void");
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
                ap3 ap3Var = ap3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = q;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!ap3Var.p) {
                    ap3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        ap3Var.h = new zo3(i3, str3, iArr2);
                    }
                    wf wfVar = ap3Var.d;
                    mq3 mq3Var = (mq3) wfVar.c;
                    int i5 = wfVar.b;
                    xo3 xo3Var = (xo3) wfVar.d;
                    if (!mq3Var.i && i5 == mq3Var.s) {
                        String q2 = DictationAsr.q(str4, str5, z2);
                        mq3Var.r = q2;
                        if (!q2.trim().isEmpty()) {
                            ap3 ap3Var2 = mq3Var.o;
                            if (ap3Var2 != null) {
                                str2 = ap3Var2.r;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = xo3Var.t();
                            }
                            mq3Var.m(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.q(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!mq3Var.h) {
                            mq3Var.d.i(length, mq3Var.r);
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
