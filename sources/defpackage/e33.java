package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_checkUsername;
public final class e33 implements Runnable {
    public final int E;
    public final d33 F;
    public final ry0 G;
    public final boolean[] a;
    public final int[] b;
    public final rw6 c;
    public final String[] d;
    public final l61 e;
    public final bx3 f;
    public final TreeSet h;
    public final n13 n;
    public final wxb r;
    public final k0c s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public e33(boolean[] zArr, int[] iArr, rw6 rw6Var, String[] strArr, l61 l61Var, bx3 bx3Var, TreeSet treeSet, n13 n13Var, wxb wxbVar, k0c k0cVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, d33 d33Var, ry0 ry0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = rw6Var;
        this.d = strArr;
        this.e = l61Var;
        this.f = bx3Var;
        this.h = treeSet;
        this.n = n13Var;
        this.r = wxbVar;
        this.s = k0cVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = d33Var;
        this.G = ry0Var;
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
            StringBuilder r = ho4.r(charSequence);
            String str = "bot";
            boolean a = i33.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            r.append((a || i33.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = r.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final n13 n13Var = this.n;
            if (isEmpty) {
                n13Var.run();
                return;
            }
            int length = sb.length();
            final wxb wxbVar = this.r;
            final k0c k0cVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                wxbVar.setText(wi6.M0(2131743143, null));
                r1c.X(wxbVar.getTextView(), p0c.v6, k0cVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.E;
                final d33 d33Var = this.F;
                final ry0 ry0Var = this.G;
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
                                TLMethod_bots_checkUsername tLMethod_bots_checkUsername = new TLMethod_bots_checkUsername();
                                final String str2 = sb;
                                tLMethod_bots_checkUsername.username = str2;
                                final int i6 = i3;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                                tc tcVar = new tc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final l61 l61Var2 = l61Var;
                                final n13 n13Var2 = n13Var;
                                final TreeSet treeSet2 = treeSet;
                                final d33 d33Var2 = d33Var;
                                final k0c k0cVar2 = k0cVar;
                                final wxb wxbVar2 = wxbVar;
                                final ry0 ry0Var2 = ry0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(tLMethod_bots_checkUsername, tcVar, new vpc() {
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
                                                    n13Var2.run();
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
                                                d33 d33Var3 = d33Var2;
                                                k0c k0cVar3 = k0cVar2;
                                                CharSequence d = i33.d(i7, str4, treeSet3, str5, d33Var3, k0cVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = wi6.M0(2131751683, null);
                                                }
                                                wxb wxbVar3 = wxbVar2;
                                                wxbVar3.setText(M0);
                                                r1c.X(wxbVar3.getTextView(), p0c.k7, k0cVar3);
                                                if (d == null && tL_error != null) {
                                                    l61Var3.setEnabled(true);
                                                    vu8.v(ry0Var2.E, k0cVar3, tL_error, false);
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
                bm.h3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743131;
            } else {
                i = 2131743132;
            }
            wxbVar.setText(wi6.M0(i, null));
            r1c.X(wxbVar.getTextView(), p0c.k7, k0cVar);
        }
    }
}
