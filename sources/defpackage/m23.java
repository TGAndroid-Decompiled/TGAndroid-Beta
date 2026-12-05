package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class m23 implements Runnable {
    public final boolean[] E;
    public final fkc F;
    public final ly0 G;
    public final he H;
    public final hvb I;
    public final tsb J;
    public final Context K;
    public final boolean[] a;
    public final int[] b;
    public final dw3 c;
    public final TreeSet d;
    public final String[] e;
    public final l23 f;
    public final dw3 h;
    public final int[] n;
    public final pt6 r;
    public final b61 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public m23(boolean[] zArr, int[] iArr, dw3 dw3Var, TreeSet treeSet, String[] strArr, l23 l23Var, dw3 dw3Var2, int[] iArr2, pt6 pt6Var, b61 b61Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, fkc fkcVar, ly0 ly0Var, he heVar, hvb hvbVar, tsb tsbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = dw3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = l23Var;
        this.h = dw3Var2;
        this.n = iArr2;
        this.r = pt6Var;
        this.s = b61Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = fkcVar;
        this.G = ly0Var;
        this.H = heVar;
        this.I = hvbVar;
        this.J = tsbVar;
        this.K = context;
    }

    @Override
    public final void run() {
        final dw3 dw3Var = this.h;
        cw3 cw3Var = dw3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final dw3 dw3Var2 = this.c;
                String charSequence = dw3Var2.getText().toString();
                StringBuilder s = tg4.s(charSequence);
                String str = "bot";
                boolean a = p23.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                s.append((a || p23.c(charSequence, treeSet) != null) ? "" : "");
                String sb = s.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = cw3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    pl.C3(i, dw3Var, null);
                    return;
                }
                this.r.run();
                final b61 b61Var = this.s;
                b61Var.setLoading(true);
                b61Var.setEnabled(false);
                cw3Var.setEnabled(false);
                dw3Var2.d.setEnabled(false);
                final TL_bots.createBot createbot = new TL_bots.createBot();
                createbot.via_deeplink = this.w;
                createbot.username = strArr[0];
                createbot.name = trim;
                final int i2 = this.x;
                kh7 s1 = kh7.s1(i2);
                final TLRPC.User user = this.y;
                createbot.manager_id = s1.q1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                qc qcVar = new qc((byte) 0);
                final boolean[] zArr2 = this.E;
                final fkc fkcVar = this.F;
                final ly0 ly0Var = this.G;
                final he heVar = this.H;
                final hvb hvbVar = this.I;
                final tsb tsbVar = this.J;
                final Context context = this.K;
                iArr[0] = connectionsManager.sendRequestTyped(createbot, qcVar, new yjc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            b61 b61Var2 = b61Var;
                            b61Var2.setLoading(false);
                            b61Var2.setEnabled(true);
                            dw3Var.d.setEnabled(true);
                            dw3Var2.d.setEnabled(true);
                            int i3 = i2;
                            ly0 ly0Var2 = ly0Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                kh7.s1(i3).j4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                ak7.a0(i3).o1(arrayList, null, false, false);
                                fkcVar.a(user2);
                                ly0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = createbot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                he heVar2 = heVar;
                                hvb hvbVar2 = hvbVar;
                                CharSequence d = p23.d(i3, str2, treeSet2, str3, heVar2, hvbVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    b61Var2.setEnabled(false);
                                    tsb tsbVar2 = tsbVar;
                                    tsbVar2.setText(d);
                                    jwb.X(tsbVar2.getTextView(), lvb.q7, hvbVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    pl.C3(i4, tsbVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    tr trVar = kh7.s1(i3).n4;
                                    boolean p = nic.h(i3).p();
                                    c41 c41Var = new c41(ly0Var2.E, hvbVar2);
                                    String M0 = ag6.M0(2131751692, null);
                                    if (p) {
                                        a0 = ag6.a0(null, null, 2131751695, Integer.valueOf(trVar.Z.f()));
                                    } else {
                                        a0 = ag6.a0(null, null, 2131751694, Integer.valueOf(trVar.Z.f()), Integer.valueOf(trVar.Y.f()));
                                    }
                                    SpannableStringBuilder M2 = pl.M2(a0, lvb.v0(lvb.xj, hvbVar2), new yx0(ly0Var2, (byte) 3));
                                    yw2 yw2Var = new yw2(ly0Var2, context, (byte) 7);
                                    int t = pl.t(M2, "@BotFather");
                                    if (t >= 0) {
                                        M2.setSpan(new r1((Object) hvbVar2, (Runnable) yw2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    u31 I = c41Var.I(2131624012, M0, M2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new c41(ly0Var2.E, hvbVar2).I(2131624012, ag6.M0(2131751692, null), ag6.a0(null, null, 2131751693, ag6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(bjc.p(user3))) {
                                            r = "@" + bjc.p(user3);
                                        } else {
                                            r = bjc.r(user3);
                                        }
                                        new c41(ly0Var2.E, hvbVar2).Q(2131624012, 36, pl.N2(lvb.v0(lvb.xj, hvbVar2), ag6.a0(null, null, 2131751687, r))).j();
                                    } else {
                                        xq8.u(ly0Var2.E, hvbVar2, tL_error, false);
                                    }
                                }
                                pl.v1(ly0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
