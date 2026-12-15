package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
public final class i33 implements Runnable {
    public final boolean[] E;
    public final xmc F;
    public final vy0 G;
    public final f33 H;
    public final yxb I;
    public final mvb J;
    public final Context K;
    public final boolean[] a;
    public final int[] b;
    public final zw3 c;
    public final TreeSet d;
    public final String[] e;
    public final h33 f;
    public final zw3 h;
    public final int[] n;
    public final mv6 r;
    public final o61 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public i33(boolean[] zArr, int[] iArr, zw3 zw3Var, TreeSet treeSet, String[] strArr, h33 h33Var, zw3 zw3Var2, int[] iArr2, mv6 mv6Var, o61 o61Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, xmc xmcVar, vy0 vy0Var, f33 f33Var, yxb yxbVar, mvb mvbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = zw3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = h33Var;
        this.h = zw3Var2;
        this.n = iArr2;
        this.r = mv6Var;
        this.s = o61Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = xmcVar;
        this.G = vy0Var;
        this.H = f33Var;
        this.I = yxbVar;
        this.J = mvbVar;
        this.K = context;
    }

    @Override
    public final void run() {
        final zw3 zw3Var = this.h;
        yw3 yw3Var = zw3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final zw3 zw3Var2 = this.c;
                String charSequence = zw3Var2.getText().toString();
                StringBuilder r = io4.r(charSequence);
                String str = "bot";
                boolean a = l33.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                r.append((a || l33.c(charSequence, treeSet) != null) ? "" : "");
                String sb = r.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = yw3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    bm.D3(i, zw3Var, null);
                    return;
                }
                this.r.run();
                final o61 o61Var = this.s;
                o61Var.setLoading(true);
                o61Var.setEnabled(false);
                yw3Var.setEnabled(false);
                zw3Var2.d.setEnabled(false);
                final TL_bots.createBot createbot = new TL_bots.createBot();
                createbot.via_deeplink = this.w;
                createbot.username = strArr[0];
                createbot.name = trim;
                final int i2 = this.x;
                lj7 s1 = lj7.s1(i2);
                final TLRPC.User user = this.y;
                createbot.manager_id = s1.q1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                tc tcVar = new tc((byte) 0);
                final boolean[] zArr2 = this.E;
                final xmc xmcVar = this.F;
                final vy0 vy0Var = this.G;
                final f33 f33Var = this.H;
                final yxb yxbVar = this.I;
                final mvb mvbVar = this.J;
                final Context context = this.K;
                iArr[0] = connectionsManager.sendRequestTyped(createbot, tcVar, new qmc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r2;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            o61 o61Var2 = o61Var;
                            o61Var2.setLoading(false);
                            o61Var2.setEnabled(true);
                            zw3Var.d.setEnabled(true);
                            zw3Var2.d.setEnabled(true);
                            int i3 = i2;
                            vy0 vy0Var2 = vy0Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                lj7.s1(i3).j4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                zl7.a0(i3).q1(arrayList, null, false, false);
                                xmcVar.a(user2);
                                vy0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = createbot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                f33 f33Var2 = f33Var;
                                yxb yxbVar2 = yxbVar;
                                CharSequence d = l33.d(i3, str2, treeSet2, str3, f33Var2, yxbVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    o61Var2.setEnabled(false);
                                    mvb mvbVar2 = mvbVar;
                                    mvbVar2.setText(d);
                                    ezb.X(mvbVar2.getTextView(), cyb.k7, yxbVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    bm.D3(i4, mvbVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    gs gsVar = lj7.s1(i3).n4;
                                    boolean p = dlc.h(i3).p();
                                    m41 m41Var = new m41(vy0Var2.E, yxbVar2);
                                    String M0 = hi6.M0(2131751694, null);
                                    if (p) {
                                        a0 = hi6.a0(null, null, 2131751697, Integer.valueOf(gsVar.Z.f()));
                                    } else {
                                        a0 = hi6.a0(null, null, 2131751696, Integer.valueOf(gsVar.Z.f()), Integer.valueOf(gsVar.Y.f()));
                                    }
                                    SpannableStringBuilder N2 = bm.N2(a0, cyb.u0(cyb.pj, yxbVar2), new iy0(vy0Var2, (byte) 3));
                                    ty2 ty2Var = new ty2(vy0Var2, context, (byte) 6);
                                    int t = bm.t(N2, "@BotFather");
                                    if (t >= 0) {
                                        N2.setSpan(new r1((Object) yxbVar2, (Runnable) ty2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    e41 I = m41Var.I(2131624012, M0, N2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new m41(vy0Var2.E, yxbVar2).I(2131624012, hi6.M0(2131751694, null), hi6.a0(null, null, 2131751695, hi6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(rlc.p(user3))) {
                                            r2 = "@" + rlc.p(user3);
                                        } else {
                                            r2 = rlc.r(user3);
                                        }
                                        new m41(vy0Var2.E, yxbVar2).Q(2131624012, 36, bm.O2(cyb.u0(cyb.pj, yxbVar2), hi6.a0(null, null, 2131751689, r2))).j();
                                    } else {
                                        ct8.v(vy0Var2.E, yxbVar2, tL_error, false);
                                    }
                                }
                                bm.w1(vy0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
