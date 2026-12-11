package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class v23 implements Runnable {
    public final boolean[] E;
    public final xkc F;
    public final vy0 G;
    public final t23 H;
    public final ewb I;
    public final rtb J;
    public final Context K;
    public final boolean[] a;
    public final int[] b;
    public final jw3 c;
    public final TreeSet d;
    public final String[] e;
    public final u23 f;
    public final jw3 h;
    public final int[] n;
    public final ou6 r;
    public final l61 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public v23(boolean[] zArr, int[] iArr, jw3 jw3Var, TreeSet treeSet, String[] strArr, u23 u23Var, jw3 jw3Var2, int[] iArr2, ou6 ou6Var, l61 l61Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, xkc xkcVar, vy0 vy0Var, t23 t23Var, ewb ewbVar, rtb rtbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = jw3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = u23Var;
        this.h = jw3Var2;
        this.n = iArr2;
        this.r = ou6Var;
        this.s = l61Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = xkcVar;
        this.G = vy0Var;
        this.H = t23Var;
        this.I = ewbVar;
        this.J = rtbVar;
        this.K = context;
    }

    @Override
    public final void run() {
        final jw3 jw3Var = this.h;
        iw3 iw3Var = jw3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final jw3 jw3Var2 = this.c;
                String charSequence = jw3Var2.getText().toString();
                StringBuilder r = ah4.r(charSequence);
                String str = "bot";
                boolean a = y23.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                r.append((a || y23.c(charSequence, treeSet) != null) ? "" : "");
                String sb = r.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = iw3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    am.D3(i, jw3Var, null);
                    return;
                }
                this.r.run();
                final l61 l61Var = this.s;
                l61Var.setLoading(true);
                l61Var.setEnabled(false);
                iw3Var.setEnabled(false);
                jw3Var2.d.setEnabled(false);
                final TL_bots.createBot createbot = new TL_bots.createBot();
                createbot.via_deeplink = this.w;
                createbot.username = strArr[0];
                createbot.name = trim;
                final int i2 = this.x;
                li7 s1 = li7.s1(i2);
                final TLRPC.User user = this.y;
                createbot.manager_id = s1.q1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                sc scVar = new sc((byte) 0);
                final boolean[] zArr2 = this.E;
                final xkc xkcVar = this.F;
                final vy0 vy0Var = this.G;
                final t23 t23Var = this.H;
                final ewb ewbVar = this.I;
                final rtb rtbVar = this.J;
                final Context context = this.K;
                iArr[0] = connectionsManager.sendRequestTyped(createbot, scVar, new qkc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r2;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            l61 l61Var2 = l61Var;
                            l61Var2.setLoading(false);
                            l61Var2.setEnabled(true);
                            jw3Var.d.setEnabled(true);
                            jw3Var2.d.setEnabled(true);
                            int i3 = i2;
                            vy0 vy0Var2 = vy0Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                li7.s1(i3).j4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                zk7.a0(i3).o1(arrayList, null, false, false);
                                xkcVar.a(user2);
                                vy0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = createbot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                t23 t23Var2 = t23Var;
                                ewb ewbVar2 = ewbVar;
                                CharSequence d = y23.d(i3, str2, treeSet2, str3, t23Var2, ewbVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    l61Var2.setEnabled(false);
                                    rtb rtbVar2 = rtbVar;
                                    rtbVar2.setText(d);
                                    hxb.X(rtbVar2.getTextView(), jwb.q7, ewbVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    am.D3(i4, rtbVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    fs fsVar = li7.s1(i3).n4;
                                    boolean p = djc.h(i3).p();
                                    m41 m41Var = new m41(vy0Var2.E, ewbVar2);
                                    String M0 = jh6.M0(2131751694, null);
                                    if (p) {
                                        a0 = jh6.a0(null, null, 2131751697, Integer.valueOf(fsVar.Z.f()));
                                    } else {
                                        a0 = jh6.a0(null, null, 2131751696, Integer.valueOf(fsVar.Z.f()), Integer.valueOf(fsVar.Y.f()));
                                    }
                                    SpannableStringBuilder N2 = am.N2(a0, jwb.w0(jwb.vj, ewbVar2), new iy0(vy0Var2, (byte) 3));
                                    gx2 gx2Var = new gx2(vy0Var2, context, (byte) 8);
                                    int t = am.t(N2, "@BotFather");
                                    if (t >= 0) {
                                        N2.setSpan(new r1((Object) ewbVar2, (Runnable) gx2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    e41 I = m41Var.I(2131624012, M0, N2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new m41(vy0Var2.E, ewbVar2).I(2131624012, jh6.M0(2131751694, null), jh6.a0(null, null, 2131751695, jh6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(rjc.p(user3))) {
                                            r2 = "@" + rjc.p(user3);
                                        } else {
                                            r2 = rjc.r(user3);
                                        }
                                        new m41(vy0Var2.E, ewbVar2).Q(2131624012, 36, am.O2(jwb.w0(jwb.vj, ewbVar2), jh6.a0(null, null, 2131751689, r2))).j();
                                    } else {
                                        zr8.u(vy0Var2.E, ewbVar2, tL_error, false);
                                    }
                                }
                                am.w1(vy0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
