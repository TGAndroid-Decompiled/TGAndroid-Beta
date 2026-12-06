package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class q23 implements Runnable {
    public final int E;
    public final ne F;
    public final qy0 G;
    public final boolean[] a;
    public final int[] b;
    public final vt6 c;
    public final String[] d;
    public final g61 e;
    public final hw3 f;
    public final TreeSet h;
    public final ix2 n;
    public final atb r;
    public final nvb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public q23(boolean[] zArr, int[] iArr, vt6 vt6Var, String[] strArr, g61 g61Var, hw3 hw3Var, TreeSet treeSet, ix2 ix2Var, atb atbVar, nvb nvbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, ne neVar, qy0 qy0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = vt6Var;
        this.d = strArr;
        this.e = g61Var;
        this.f = hw3Var;
        this.h = treeSet;
        this.n = ix2Var;
        this.r = atbVar;
        this.s = nvbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = neVar;
        this.G = qy0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final g61 g61Var = this.e;
            g61Var.setLoading(false);
            g61Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder r = xg4.r(charSequence);
            String str = "bot";
            boolean a = u23.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            r.append((a || u23.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = r.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final ix2 ix2Var = this.n;
            if (isEmpty) {
                ix2Var.run();
                return;
            }
            int length = sb.length();
            final atb atbVar = this.r;
            final nvb nvbVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                atbVar.setText(fg6.M0(2131743263, null));
                qwb.X(atbVar.getTextView(), svb.B6, nvbVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final ne neVar = this.F;
                final qy0 qy0Var = this.G;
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
                                sc scVar = new sc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final g61 g61Var2 = g61Var;
                                final ix2 ix2Var2 = ix2Var;
                                final TreeSet treeSet2 = treeSet;
                                final ne neVar2 = neVar;
                                final nvb nvbVar2 = nvbVar;
                                final atb atbVar2 = atbVar;
                                final qy0 qy0Var2 = qy0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, scVar, new fkc() {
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
                                                g61 g61Var3 = g61Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    g61Var3.setEnabled(true);
                                                    ix2Var2.run();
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
                                                ne neVar3 = neVar2;
                                                nvb nvbVar3 = nvbVar2;
                                                CharSequence d = u23.d(i7, str4, treeSet3, str5, neVar3, nvbVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = fg6.M0(2131751685, null);
                                                }
                                                atb atbVar3 = atbVar2;
                                                atbVar3.setText(M0);
                                                qwb.X(atbVar3.getTextView(), svb.q7, nvbVar3);
                                                if (d == null && tL_error != null) {
                                                    g61Var3.setEnabled(true);
                                                    er8.u(qy0Var2.E, nvbVar3, tL_error, false);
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
                ul.f3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743251;
            } else {
                i = 2131743252;
            }
            atbVar.setText(fg6.M0(i, null));
            qwb.X(atbVar.getTextView(), svb.q7, nvbVar);
        }
    }
}
