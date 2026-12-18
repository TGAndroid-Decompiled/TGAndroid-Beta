package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class m43 implements Runnable {
    public final int H;
    public final k43 I;
    public final jz0 J;
    public final boolean[] a;
    public final int[] b;
    public final i17 c;
    public final String[] d;
    public final f71 e;
    public final nz3 f;
    public final TreeSet h;
    public final l43 n;
    public final r3c r;
    public final f6c s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public m43(boolean[] zArr, int[] iArr, i17 i17Var, String[] strArr, f71 f71Var, nz3 nz3Var, TreeSet treeSet, l43 l43Var, r3c r3cVar, f6c f6cVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, k43 k43Var, jz0 jz0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = i17Var;
        this.d = strArr;
        this.e = f71Var;
        this.f = nz3Var;
        this.h = treeSet;
        this.n = l43Var;
        this.r = r3cVar;
        this.s = f6cVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = k43Var;
        this.J = jz0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final f71 f71Var = this.e;
            f71Var.setLoading(false);
            f71Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder s = nk4.s(charSequence);
            String str = "bot";
            boolean a = q43.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            s.append((a || q43.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = s.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final l43 l43Var = this.n;
            if (isEmpty) {
                l43Var.run();
                return;
            }
            int length = sb.length();
            final r3c r3cVar = this.r;
            final f6c f6cVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                r3cVar.setText(on6.M0(2131743188, null));
                m7c.X(r3cVar.getTextView(), j6c.v6, f6cVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.H;
                final k43 k43Var = this.I;
                final jz0 jz0Var = this.J;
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
                                final f71 f71Var2 = f71Var;
                                final l43 l43Var2 = l43Var;
                                final TreeSet treeSet2 = treeSet;
                                final k43 k43Var2 = k43Var;
                                final f6c f6cVar2 = f6cVar;
                                final r3c r3cVar2 = r3cVar;
                                final jz0 jz0Var2 = jz0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(checkusername, tcVar, new rvc() {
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
                                                f71 f71Var3 = f71Var2;
                                                if (z) {
                                                    strArr2[0] = str4;
                                                    f71Var3.setEnabled(true);
                                                    l43Var2.run();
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
                                                k43 k43Var3 = k43Var2;
                                                f6c f6cVar3 = f6cVar2;
                                                CharSequence d = q43.d(i7, str4, treeSet3, str5, k43Var3, f6cVar3);
                                                if (d != null) {
                                                    M0 = d;
                                                } else {
                                                    M0 = on6.M0(2131751686, null);
                                                }
                                                r3c r3cVar3 = r3cVar2;
                                                r3cVar3.setText(M0);
                                                m7c.X(r3cVar3.getTextView(), j6c.k7, f6cVar3);
                                                if (d == null && tL_error != null) {
                                                    f71Var3.setEnabled(true);
                                                    wz8.v(jz0Var2.H, f6cVar3, tL_error, false);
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
                cm.g3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743176;
            } else {
                i = 2131743177;
            }
            r3cVar.setText(on6.M0(i, null));
            m7c.X(r3cVar.getTextView(), j6c.k7, f6cVar);
        }
    }
}
