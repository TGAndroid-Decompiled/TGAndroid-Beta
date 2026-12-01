package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class s13 implements Runnable {
    public final int E;
    public final yd F;
    public final yx0 G;
    public final boolean[] a;
    public final int[] b;
    public final ls6 c;
    public final String[] d;
    public final o51 e;
    public final iv3 f;
    public final TreeSet h;
    public final kw2 n;
    public final lqb r;
    public final ysb s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public s13(boolean[] zArr, int[] iArr, ls6 ls6Var, String[] strArr, o51 o51Var, iv3 iv3Var, TreeSet treeSet, kw2 kw2Var, lqb lqbVar, ysb ysbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, yd ydVar, yx0 yx0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = ls6Var;
        this.d = strArr;
        this.e = o51Var;
        this.f = iv3Var;
        this.h = treeSet;
        this.n = kw2Var;
        this.r = lqbVar;
        this.s = ysbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = ydVar;
        this.G = yx0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final o51 o51Var = this.e;
            o51Var.setLoading(false);
            o51Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder s = of4.s(charSequence);
            String str = "bot";
            boolean a = w13.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            s.append((a || w13.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = s.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final kw2 kw2Var = this.n;
            if (isEmpty) {
                kw2Var.run();
                return;
            }
            int length = sb.length();
            final lqb lqbVar = this.r;
            final ysb ysbVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                lqbVar.setText(ve6.M0(2131743313, null));
                aub.X(lqbVar.getTextView(), ctb.B6, ysbVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final yd ydVar = this.F;
                final yx0 yx0Var = this.G;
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
                                hc hcVar = new hc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final o51 o51Var2 = o51Var;
                                final kw2 kw2Var2 = kw2Var;
                                final TreeSet treeSet2 = treeSet;
                                final yd ydVar2 = ydVar;
                                final ysb ysbVar2 = ysbVar;
                                final lqb lqbVar2 = lqbVar;
                                final yx0 yx0Var2 = yx0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, hcVar, new lhc() {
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
                                                o51 o51Var3 = o51Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    o51Var3.setEnabled(true);
                                                    kw2Var2.run();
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
                                                yd ydVar3 = ydVar2;
                                                ysb ysbVar3 = ysbVar2;
                                                CharSequence d = w13.d(i7, str4, treeSet3, str5, ydVar3, ysbVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = ve6.M0(2131751684, null);
                                                }
                                                lqb lqbVar3 = lqbVar2;
                                                lqbVar3.setText(M0);
                                                aub.X(lqbVar3.getTextView(), ctb.q7, ysbVar3);
                                                if (d == null && tL_error != null) {
                                                    o51Var3.setEnabled(true);
                                                    yo8.u(yx0Var2.E, ysbVar3, tL_error, false);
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
                gl.e3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743301;
            } else {
                i = 2131743302;
            }
            lqbVar.setText(ve6.M0(i, null));
            aub.X(lqbVar.getTextView(), ctb.q7, ysbVar);
        }
    }
}
