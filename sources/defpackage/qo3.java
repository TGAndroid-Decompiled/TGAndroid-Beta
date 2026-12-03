package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class qo3 {
    public final so3 a;
    public final lo3 b;
    public final String c;
    public final jf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public po3 h;
    public int i;
    public String j;
    public int k;
    public boolean l;
    public volatile boolean m;
    public volatile boolean n;
    public volatile int o;
    public volatile String p;
    public vp3 q;

    public qo3(so3 so3Var, no3 no3Var, po3 po3Var, jf jfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.j = "";
        this.o = -1;
        this.a = so3Var;
        this.b = (lo3) no3Var.b;
        this.c = (String) no3Var.c;
        this.d = jfVar;
        if (po3Var != null && !TextUtils.isEmpty(po3Var.a)) {
            sb.append(po3Var.a);
            int[] iArr = po3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = ig4.g(iArr[i], i, 1, this.f);
            }
            this.g = po3Var.b;
            this.h = po3Var;
            this.o = po3Var.c;
        }
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qo3.a(java.lang.String):void");
    }

    public final void b(final Runnable runnable) {
        final String sb = this.e.toString();
        final String str = this.j;
        final boolean z = this.l;
        final int i = this.k;
        final int max = Math.max(0, this.o);
        final String p = DictationAsr.p(sb, str, z);
        int size = this.f.size();
        final int[] iArr = new int[size];
        for (int i2 = 0; i2 < size; i2++) {
            iArr[i2] = ((Integer) this.f.get(i2)).intValue();
        }
        ol.d3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                qo3 qo3Var = qo3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = p;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!qo3Var.n) {
                    qo3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        qo3Var.h = new po3(i3, str3, iArr2);
                    }
                    jf jfVar = qo3Var.d;
                    dq3 dq3Var = (dq3) jfVar.c;
                    int i5 = jfVar.b;
                    no3 no3Var = (no3) jfVar.d;
                    if (!dq3Var.i && i5 == dq3Var.s) {
                        String p2 = DictationAsr.p(str4, str5, z2);
                        dq3Var.r = p2;
                        if (!p2.trim().isEmpty()) {
                            qo3 qo3Var2 = dq3Var.o;
                            if (qo3Var2 != null) {
                                str2 = qo3Var2.p;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = no3Var.t();
                            }
                            dq3Var.m(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.p(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!dq3Var.h) {
                            dq3Var.d.h(length, dq3Var.r);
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
