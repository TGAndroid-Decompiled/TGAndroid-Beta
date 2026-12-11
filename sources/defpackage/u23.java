package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class u23 implements Runnable {
    public final int E;
    public final t23 F;
    public final vy0 G;
    public final boolean[] a;
    public final int[] b;
    public final ou6 c;
    public final String[] d;
    public final l61 e;
    public final jw3 f;
    public final TreeSet h;
    public final d13 n;
    public final rtb r;
    public final ewb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public u23(boolean[] zArr, int[] iArr, ou6 ou6Var, String[] strArr, l61 l61Var, jw3 jw3Var, TreeSet treeSet, d13 d13Var, rtb rtbVar, ewb ewbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, t23 t23Var, vy0 vy0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = ou6Var;
        this.d = strArr;
        this.e = l61Var;
        this.f = jw3Var;
        this.h = treeSet;
        this.n = d13Var;
        this.r = rtbVar;
        this.s = ewbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = t23Var;
        this.G = vy0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final l61 l61Var = this.e;
            l61Var.setLoading(false);
            l61Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder r = ah4.r(charSequence);
            String str = "bot";
            boolean a = y23.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            r.append((a || y23.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = r.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final d13 d13Var = this.n;
            if (isEmpty) {
                d13Var.run();
                return;
            }
            int length = sb.length();
            final rtb rtbVar = this.r;
            final ewb ewbVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                rtbVar.setText(jh6.M0(2131743240, null));
                hxb.X(rtbVar.getTextView(), jwb.B6, ewbVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final t23 t23Var = this.F;
                final vy0 vy0Var = this.G;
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
                                final l61 l61Var2 = l61Var;
                                final d13 d13Var2 = d13Var;
                                final TreeSet treeSet2 = treeSet;
                                final t23 t23Var2 = t23Var;
                                final ewb ewbVar2 = ewbVar;
                                final rtb rtbVar2 = rtbVar;
                                final vy0 vy0Var2 = vy0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, scVar, new qkc() {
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
                                                l61 l61Var3 = l61Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    l61Var3.setEnabled(true);
                                                    d13Var2.run();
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
                                                t23 t23Var3 = t23Var2;
                                                ewb ewbVar3 = ewbVar2;
                                                CharSequence d = y23.d(i7, str4, treeSet3, str5, t23Var3, ewbVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = jh6.M0(2131751686, null);
                                                }
                                                rtb rtbVar3 = rtbVar2;
                                                rtbVar3.setText(M0);
                                                hxb.X(rtbVar3.getTextView(), jwb.q7, ewbVar3);
                                                if (d == null && tL_error != null) {
                                                    l61Var3.setEnabled(true);
                                                    zr8.u(vy0Var2.E, ewbVar3, tL_error, false);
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
                am.g3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743228;
            } else {
                i = 2131743229;
            }
            rtbVar.setText(jh6.M0(i, null));
            hxb.X(rtbVar.getTextView(), jwb.q7, ewbVar);
        }
    }
}
