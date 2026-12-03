package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Dictation.DictationAsr;
public final class ro3 {
    public final to3 a;
    public final mo3 b;
    public final String c;
    public final kf d;
    public final StringBuilder e;
    public final ArrayList f;
    public volatile int[] g;
    public qo3 h;
    public int i;
    public String j;
    public int k;
    public boolean l;
    public volatile boolean m;
    public volatile boolean n;
    public volatile int o;
    public volatile String p;
    public wp3 q;

    public ro3(to3 to3Var, oo3 oo3Var, qo3 qo3Var, kf kfVar) {
        StringBuilder sb = new StringBuilder();
        this.e = sb;
        this.f = new ArrayList();
        this.j = "";
        this.o = -1;
        this.a = to3Var;
        this.b = (mo3) oo3Var.b;
        this.c = (String) oo3Var.c;
        this.d = kfVar;
        if (qo3Var != null && !TextUtils.isEmpty(qo3Var.a)) {
            sb.append(qo3Var.a);
            int[] iArr = qo3Var.b;
            int length = iArr.length;
            int i = 0;
            while (i < length) {
                i = en4.g(iArr[i], i, 1, this.f);
            }
            this.g = qo3Var.b;
            this.h = qo3Var;
            this.o = qo3Var.c;
        }
    }

    public final void a(java.lang.String r13) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro3.a(java.lang.String):void");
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
        pl.e3(new Runnable() {
            @Override
            public final void run() {
                int length;
                String str2;
                ro3 ro3Var = ro3.this;
                int[] iArr2 = iArr;
                int i3 = max;
                String str3 = p;
                String str4 = sb;
                String str5 = str;
                boolean z2 = z;
                int i4 = i;
                Runnable runnable2 = runnable;
                if (!ro3Var.n) {
                    ro3Var.g = iArr2;
                    if (i3 > 0 && !str3.isEmpty()) {
                        ro3Var.h = new qo3(i3, str3, iArr2);
                    }
                    kf kfVar = ro3Var.d;
                    eq3 eq3Var = (eq3) kfVar.c;
                    int i5 = kfVar.b;
                    oo3 oo3Var = (oo3) kfVar.d;
                    if (!eq3Var.i && i5 == eq3Var.s) {
                        String p2 = DictationAsr.p(str4, str5, z2);
                        eq3Var.r = p2;
                        if (!p2.trim().isEmpty()) {
                            ro3 ro3Var2 = eq3Var.o;
                            if (ro3Var2 != null) {
                                str2 = ro3Var2.p;
                            } else {
                                str2 = null;
                            }
                            if (str2 == null) {
                                str2 = oo3Var.t();
                            }
                            eq3Var.m(str2);
                        }
                        if (i4 <= 0) {
                            length = str4.length();
                        } else {
                            length = DictationAsr.p(str4, str5.substring(0, i4), z2).length();
                        }
                        if (!eq3Var.h) {
                            eq3Var.d.h(length, eq3Var.r);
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
