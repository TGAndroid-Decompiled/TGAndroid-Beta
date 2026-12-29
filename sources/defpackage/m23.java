package defpackage;

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class m23 implements Runnable {
    public final int H;
    public final l23 I;
    public final dz0 J;
    public final boolean[] a;
    public final int[] b;
    public final ww6 c;
    public final String[] d;
    public final w61 e;
    public final qx3 f;
    public final TreeSet h;
    public final ex2 n;
    public final fje r;
    public final ule s;
    public final int[] w;
    public final Runnable[] x;
    public final int[] y;

    public m23(boolean[] zArr, int[] iArr, ww6 ww6Var, String[] strArr, w61 w61Var, qx3 qx3Var, TreeSet treeSet, ex2 ex2Var, fje fjeVar, ule uleVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, l23 l23Var, dz0 dz0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = ww6Var;
        this.d = strArr;
        this.e = w61Var;
        this.f = qx3Var;
        this.h = treeSet;
        this.n = ex2Var;
        this.r = fjeVar;
        this.s = uleVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = l23Var;
        this.J = dz0Var;
    }

    @Override
    public final void run() {
        int i;
        final boolean[] zArr = this.a;
        if (!zArr[0] && this.b[0] < 0) {
            this.c.run();
            final String[] strArr = this.d;
            strArr[0] = null;
            final w61 w61Var = this.e;
            w61Var.setLoading(false);
            w61Var.setEnabled(false);
            String charSequence = this.f.getText().toString();
            StringBuilder s = sh4.s(charSequence);
            String str = "bot";
            boolean a = q23.a(charSequence, "bot");
            final TreeSet treeSet = this.h;
            s.append((a || q23.c(charSequence, treeSet) != null) ? "" : "");
            final String sb = s.toString();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            final ex2 ex2Var = this.n;
            if (isEmpty) {
                ex2Var.run();
                return;
            }
            int length = sb.length();
            final fje fjeVar = this.r;
            final ule uleVar = this.s;
            if (length >= 4 && sb.length() <= 32) {
                fjeVar.setText(fj6.M0(2131743081, null));
                ane.X(fjeVar.getTextView(), yle.v6, uleVar);
                final int[] iArr = this.w;
                final int i2 = iArr[0];
                final Runnable[] runnableArr = this.x;
                final int[] iArr2 = this.y;
                final int i3 = this.H;
                final l23 l23Var = this.I;
                final dz0 dz0Var = this.J;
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
                                ?? tLMethod = new TLMethod();
                                final String str2 = sb;
                                tLMethod.username = str2;
                                final int i6 = i3;
                                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i6);
                                lc lcVar = new lc((byte) 0);
                                final int[] iArr4 = iArr2;
                                final String[] strArr2 = strArr;
                                final w61 w61Var2 = w61Var;
                                final ex2 ex2Var2 = ex2Var;
                                final TreeSet treeSet2 = treeSet;
                                final l23 l23Var2 = l23Var;
                                final ule uleVar2 = uleVar;
                                final fje fjeVar2 = fjeVar;
                                final dz0 dz0Var2 = dz0Var;
                                iArr4[0] = connectionsManager.sendRequestTyped(tLMethod, lcVar, new nbf() {
                                    @Override
                                    public final void a(Object obj, Object obj2) {
                                        String str3;
                                        CharSequence M0;
                                        TLEnumObject tLEnumObject = (TLEnumObject) obj;
                                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                                        if (!zArr2[0]) {
                                            if (i5 == iArr3[0]) {
                                                iArr4[0] = -1;
                                                boolean d = mob.d(psb.boolTrue, tLEnumObject);
                                                String str4 = str2;
                                                w61 w61Var3 = w61Var2;
                                                if (d) {
                                                    strArr2[0] = str4;
                                                    w61Var3.setEnabled(true);
                                                    ex2Var2.run();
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
                                                l23 l23Var3 = l23Var2;
                                                ule uleVar3 = uleVar2;
                                                CharSequence d2 = q23.d(i7, str4, treeSet3, str5, l23Var3, uleVar3);
                                                if (d2 != null) {
                                                    M0 = d2;
                                                } else {
                                                    M0 = fj6.M0(2131751650, null);
                                                }
                                                fje fjeVar3 = fjeVar2;
                                                fjeVar3.setText(M0);
                                                ane.X(fjeVar3.getTextView(), yle.k7, uleVar3);
                                                if (d2 == null && tL_error != null) {
                                                    w61Var3.setEnabled(true);
                                                    nu8.v(dz0Var2.H, uleVar3, tL_error, false);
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
                nm.i3(runnable, 300L);
                return;
            }
            if (sb.length() < 4) {
                i = 2131743069;
            } else {
                i = 2131743070;
            }
            fjeVar.setText(fj6.M0(i, null));
            ane.X(fjeVar.getTextView(), yle.k7, uleVar);
        }
    }
}
