package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class u13 implements Runnable {
    public final int E;
    public final ze F;
    public final my0 G;
    public final boolean[] a;
    public final int[] b;
    public final er6 c;
    public final String[] d;
    public final c61 e;
    public final iv3 f;
    public final TreeSet h;
    public final iw2 n;
    public final job r;
    public final wqb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public u13(boolean[] zArr, int[] iArr, er6 er6Var, String[] strArr, c61 c61Var, iv3 iv3Var, TreeSet treeSet, iw2 iw2Var, job jobVar, wqb wqbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, ze zeVar, my0 my0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = er6Var;
        this.d = strArr;
        this.e = c61Var;
        this.f = iv3Var;
        this.h = treeSet;
        this.n = iw2Var;
        this.r = jobVar;
        this.s = wqbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = zeVar;
        this.G = my0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final c61 c61Var = this.e;
            c61Var.setLoading(false);
            c61Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder r = te4.r(charSequence);
            String str = "bot";
            boolean a = y13.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            r.append((a || y13.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = r.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final iw2 iw2Var = this.n;
            if (isEmpty) {
                iw2Var.run();
                return;
            }
            int length = sb.length();
            final job jobVar = this.r;
            final wqb wqbVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                jobVar.setText(nd6.M0(2131743289, null));
                asb.X(jobVar.getTextView(), brb.B6, wqbVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final ze zeVar = this.F;
                final my0 my0Var = this.G;
                Runnable runnable = new Runnable() {
                    @Override
                    public final void run() {
                        runnableArr[0] = null;
                        final boolean[] zArr2 = zArr;
                        if (!zArr2[0]) {
                            final int[] iArr3 = iArr;
                            int i4 = iArr3[0];
                            final int i5 = i2;
                            if (i5 == i4) {
                                TL_bots.checkUsername checkusername = new TL_bots.checkUsername();
                                final String str2 = sb;
                                checkusername.username = str2;
                                final int i6 = i3;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                                lc lcVar = new lc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final c61 c61Var2 = c61Var;
                                final iw2 iw2Var2 = iw2Var;
                                final TreeSet treeSet2 = treeSet;
                                final ze zeVar2 = zeVar;
                                final wqb wqbVar2 = wqbVar;
                                final job jobVar2 = jobVar;
                                final my0 my0Var2 = my0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, lcVar, new kfc() {
                                    @Override
                                    public final void a(Object obj, Object obj2) {
                                        String str3;
                                        CharSequence M0;
                                        TLRPC.Bool bool = (TLRPC.Bool) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (!zArr2[0]) {
                                            if (i5 == iArr3[0]) {
                                                iArr4[0] = -1;
                                                boolean z = bool instanceof TLRPC.TL_boolTrue;
                                                String str4 = str2;
                                                c61 c61Var3 = c61Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    c61Var3.setEnabled(true);
                                                    iw2Var2.run();
                                                    return;
                                                }
                                                if (tL_error == null) {
                                                    str3 = "USERNAME_OCCUPIED";
                                                } else {
                                                    str3 = tL_error.text;
                                                }
                                                String str5 = str3;
                                                int i7 = i6;
                                                TreeSet treeSet3 = treeSet2;
                                                ze zeVar3 = zeVar2;
                                                wqb wqbVar3 = wqbVar2;
                                                CharSequence d = y13.d(i7, str4, treeSet3, str5, zeVar3, wqbVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = nd6.M0(2131751660, null);
                                                }
                                                job jobVar3 = jobVar2;
                                                jobVar3.setText(M0);
                                                asb.X(jobVar3.getTextView(), brb.q7, wqbVar3);
                                                if (d == null && tL_error != null) {
                                                    c61Var3.setEnabled(true);
                                                    um8.u(my0Var2.F, wqbVar3, tL_error, false);
                                                }
                                            }
                                        }
                                    }
                                });
                            }
                        }
                    }
                };
                runnableArr[0] = runnable;
                hm.d3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743277;
            } else {
                i = 2131743278;
            }
            jobVar.setText(nd6.M0(i, null));
            asb.X(jobVar.getTextView(), brb.q7, wqbVar);
        }
    }
}
