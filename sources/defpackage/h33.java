package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class h33 implements Runnable {
    public final int E;
    public final f33 F;
    public final vy0 G;
    public final boolean[] a;
    public final int[] b;
    public final nv6 c;
    public final String[] d;
    public final o61 e;
    public final ax3 f;
    public final TreeSet h;
    public final g33 n;
    public final ovb r;
    public final ayb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public h33(boolean[] zArr, int[] iArr, nv6 nv6Var, String[] strArr, o61 o61Var, ax3 ax3Var, TreeSet treeSet, g33 g33Var, ovb ovbVar, ayb aybVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, f33 f33Var, vy0 vy0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = nv6Var;
        this.d = strArr;
        this.e = o61Var;
        this.f = ax3Var;
        this.h = treeSet;
        this.n = g33Var;
        this.r = ovbVar;
        this.s = aybVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = f33Var;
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
            final o61 o61Var = this.e;
            o61Var.setLoading(false);
            o61Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder r = jo4.r(charSequence);
            String str = "bot";
            boolean a = l33.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            r.append((a || l33.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = r.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final g33 g33Var = this.n;
            if (isEmpty) {
                g33Var.run();
                return;
            }
            int length = sb.length();
            final ovb ovbVar = this.r;
            final ayb aybVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                ovbVar.setText(ii6.M0(2131743224, null));
                gzb.X(ovbVar.getTextView(), eyb.v6, aybVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final f33 f33Var = this.F;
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
                                tc tcVar = new tc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final o61 o61Var2 = o61Var;
                                final g33 g33Var2 = g33Var;
                                final TreeSet treeSet2 = treeSet;
                                final f33 f33Var2 = f33Var;
                                final ayb aybVar2 = aybVar;
                                final ovb ovbVar2 = ovbVar;
                                final vy0 vy0Var2 = vy0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, tcVar, new smc() {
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
                                                o61 o61Var3 = o61Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    o61Var3.setEnabled(true);
                                                    g33Var2.run();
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
                                                f33 f33Var3 = f33Var2;
                                                ayb aybVar3 = aybVar2;
                                                CharSequence d = l33.d(i7, str4, treeSet3, str5, f33Var3, aybVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = ii6.M0(2131751686, null);
                                                }
                                                ovb ovbVar3 = ovbVar2;
                                                ovbVar3.setText(M0);
                                                gzb.X(ovbVar3.getTextView(), eyb.k7, aybVar3);
                                                if (d == null && tL_error != null) {
                                                    o61Var3.setEnabled(true);
                                                    dt8.v(vy0Var2.E, aybVar3, tL_error, false);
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
                bm.g3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743212;
            } else {
                i = 2131743213;
            }
            ovbVar.setText(ii6.M0(i, null));
            gzb.X(ovbVar.getTextView(), eyb.k7, aybVar);
        }
    }
}
