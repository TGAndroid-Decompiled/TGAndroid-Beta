package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_createBot;
public final class f33 implements Runnable {
    public final boolean[] E;
    public final cqc F;
    public final ry0 G;
    public final d33 H;
    public final k0c I;
    public final wxb J;
    public final Context K;
    public final boolean[] a;
    public final int[] b;
    public final bx3 c;
    public final TreeSet d;
    public final String[] e;
    public final e33 f;
    public final bx3 h;
    public final int[] n;
    public final rw6 r;
    public final l61 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public f33(boolean[] zArr, int[] iArr, bx3 bx3Var, TreeSet treeSet, String[] strArr, e33 e33Var, bx3 bx3Var2, int[] iArr2, rw6 rw6Var, l61 l61Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, cqc cqcVar, ry0 ry0Var, d33 d33Var, k0c k0cVar, wxb wxbVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = bx3Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = e33Var;
        this.h = bx3Var2;
        this.n = iArr2;
        this.r = rw6Var;
        this.s = l61Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.E = zArr2;
        this.F = cqcVar;
        this.G = ry0Var;
        this.H = d33Var;
        this.I = k0cVar;
        this.J = wxbVar;
        this.K = context;
    }

    @Override
    public final void run() {
        final bx3 bx3Var = this.h;
        ax3 ax3Var = bx3Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final bx3 bx3Var2 = this.c;
                String charSequence = bx3Var2.getText().toString();
                StringBuilder r = ho4.r(charSequence);
                String str = "bot";
                boolean a = i33.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                r.append((a || i33.c(charSequence, treeSet) != null) ? "" : "");
                String sb = r.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = ax3Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    bm.E3(i, bx3Var, null);
                    return;
                }
                this.r.run();
                final l61 l61Var = this.s;
                l61Var.setLoading(true);
                l61Var.setEnabled(false);
                ax3Var.setEnabled(false);
                bx3Var2.d.setEnabled(false);
                final TLMethod_bots_createBot tLMethod_bots_createBot = new TLMethod_bots_createBot();
                tLMethod_bots_createBot.via_deeplink = this.w;
                tLMethod_bots_createBot.username = strArr[0];
                tLMethod_bots_createBot.name = trim;
                final int i2 = this.x;
                pk7 u1 = pk7.u1(i2);
                final TLRPC.User user = this.y;
                tLMethod_bots_createBot.manager_id = u1.s1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                tc tcVar = new tc((byte) 0);
                final boolean[] zArr2 = this.E;
                final cqc cqcVar = this.F;
                final ry0 ry0Var = this.G;
                final d33 d33Var = this.H;
                final k0c k0cVar = this.I;
                final wxb wxbVar = this.J;
                final Context context = this.K;
                iArr[0] = connectionsManager.sendRequestTyped(tLMethod_bots_createBot, tcVar, new vpc() {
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
                            bx3Var.d.setEnabled(true);
                            bx3Var2.d.setEnabled(true);
                            int i3 = i2;
                            ry0 ry0Var2 = ry0Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                pk7.u1(i3).l4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                en7.a0(i3).q1(arrayList, null, false, false);
                                cqcVar.a(user2);
                                ry0Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = tLMethod_bots_createBot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                d33 d33Var2 = d33Var;
                                k0c k0cVar2 = k0cVar;
                                CharSequence d = i33.d(i3, str2, treeSet2, str3, d33Var2, k0cVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    l61Var2.setEnabled(false);
                                    wxb wxbVar2 = wxbVar;
                                    wxbVar2.setText(d);
                                    r1c.X(wxbVar2.getTextView(), p0c.k7, k0cVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    bm.E3(i4, wxbVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    gs gsVar = pk7.u1(i3).n4;
                                    boolean p = znc.h(i3).p();
                                    j41 j41Var = new j41(ry0Var2.E, k0cVar2);
                                    String M0 = wi6.M0(2131751691, null);
                                    if (p) {
                                        a0 = wi6.a0(null, null, 2131751694, Integer.valueOf(gsVar.e0.f()));
                                    } else {
                                        a0 = wi6.a0(null, null, 2131751693, Integer.valueOf(gsVar.e0.f()), Integer.valueOf(gsVar.d0.f()));
                                    }
                                    SpannableStringBuilder O2 = bm.O2(a0, p0c.u0(p0c.pj, k0cVar2), new ey0(ry0Var2, (byte) 3));
                                    qy2 qy2Var = new qy2(ry0Var2, context, (byte) 6);
                                    int t = bm.t(O2, "@BotFather");
                                    if (t >= 0) {
                                        O2.setSpan(new r1((Object) k0cVar2, (Runnable) qy2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    b41 I = j41Var.I(2131624012, M0, O2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new j41(ry0Var2.E, k0cVar2).I(2131624012, wi6.M0(2131751691, null), wi6.a0(null, null, 2131751692, wi6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(moc.p(user3))) {
                                            r2 = "@" + moc.p(user3);
                                        } else {
                                            r2 = moc.r(user3);
                                        }
                                        new j41(ry0Var2.E, k0cVar2).Q(2131624012, 36, bm.P2(p0c.u0(p0c.pj, k0cVar2), wi6.a0(null, null, 2131751686, r2))).j();
                                    } else {
                                        vu8.v(ry0Var2.E, k0cVar2, tL_error, false);
                                    }
                                }
                                bm.x1(ry0Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
