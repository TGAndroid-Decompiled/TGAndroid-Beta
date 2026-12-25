package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_bots_createBot;
public final class n53 implements Runnable {
    public final boolean[] H;
    public final cxc I;
    public final h01 J;
    public final l53 K;
    public final z6c L;
    public final m4c M;
    public final Context N;
    public final boolean[] a;
    public final int[] b;
    public final t04 c;
    public final TreeSet d;
    public final String[] e;
    public final m53 f;
    public final t04 h;
    public final int[] n;
    public final g27 r;
    public final d81 s;
    public final boolean w;
    public final int x;
    public final TLRPC.User y;

    public n53(boolean[] zArr, int[] iArr, t04 t04Var, TreeSet treeSet, String[] strArr, m53 m53Var, t04 t04Var2, int[] iArr2, g27 g27Var, d81 d81Var, boolean z, int i, TLRPC.User user, boolean[] zArr2, cxc cxcVar, h01 h01Var, l53 l53Var, z6c z6cVar, m4c m4cVar, Context context) {
        this.a = zArr;
        this.b = iArr;
        this.c = t04Var;
        this.d = treeSet;
        this.e = strArr;
        this.f = m53Var;
        this.h = t04Var2;
        this.n = iArr2;
        this.r = g27Var;
        this.s = d81Var;
        this.w = z;
        this.x = i;
        this.y = user;
        this.H = zArr2;
        this.I = cxcVar;
        this.J = h01Var;
        this.K = l53Var;
        this.L = z6cVar;
        this.M = m4cVar;
        this.N = context;
    }

    @Override
    public final void run() {
        final t04 t04Var = this.h;
        s04 s04Var = t04Var.d;
        final boolean[] zArr = this.a;
        if (!zArr[0]) {
            final int[] iArr = this.b;
            if (iArr[0] < 0) {
                final t04 t04Var2 = this.c;
                String charSequence = t04Var2.getText().toString();
                StringBuilder s = pl4.s(charSequence);
                String str = "bot";
                boolean a = q53.a(charSequence, "bot");
                final TreeSet treeSet = this.d;
                s.append((a || q53.c(charSequence, treeSet) != null) ? "" : "");
                String sb = s.toString();
                final String[] strArr = this.e;
                if (!TextUtils.equals(strArr[0], sb)) {
                    this.f.run();
                    return;
                }
                String trim = s04Var.getText().toString().trim();
                boolean isEmpty = TextUtils.isEmpty(trim);
                final int[] iArr2 = this.n;
                if (isEmpty) {
                    int i = -iArr2[0];
                    iArr2[0] = i;
                    cn.E3(i, t04Var, null);
                    return;
                }
                this.r.run();
                final d81 d81Var = this.s;
                d81Var.setLoading(true);
                d81Var.setEnabled(false);
                s04Var.setEnabled(false);
                t04Var2.d.setEnabled(false);
                final TLMethod_bots_createBot tLMethod_bots_createBot = new TLMethod_bots_createBot();
                tLMethod_bots_createBot.via_deeplink = this.w;
                tLMethod_bots_createBot.username = strArr[0];
                tLMethod_bots_createBot.name = trim;
                final int i2 = this.x;
                cq7 w1 = cq7.w1(i2);
                final TLRPC.User user = this.y;
                tLMethod_bots_createBot.manager_id = w1.u1(user);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i2);
                oc ocVar = new oc((byte) 0);
                final boolean[] zArr2 = this.H;
                final cxc cxcVar = this.I;
                final h01 h01Var = this.J;
                final l53 l53Var = this.K;
                final z6c z6cVar = this.L;
                final m4c m4cVar = this.M;
                final Context context = this.N;
                iArr[0] = connectionsManager.sendRequestTyped(tLMethod_bots_createBot, ocVar, new vwc() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        String r;
                        String a0;
                        TLRPC.User user2 = (TLRPC.User) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        if (!zArr[0]) {
                            iArr[0] = -1;
                            d81 d81Var2 = d81Var;
                            d81Var2.setLoading(false);
                            d81Var2.setEnabled(true);
                            t04Var.d.setEnabled(true);
                            t04Var2.d.setEnabled(true);
                            int i3 = i2;
                            h01 h01Var2 = h01Var;
                            if (user2 != null) {
                                zArr2[0] = true;
                                cq7.w1(i3).o4(user2, false, false);
                                ArrayList arrayList = new ArrayList();
                                arrayList.add(user2);
                                qs7.a0(i3).q1(arrayList, null, false, false);
                                cxcVar.a(user2);
                                h01Var2.dismiss();
                            } else if (tL_error != null) {
                                String str2 = tLMethod_bots_createBot.username;
                                String str3 = tL_error.text;
                                TreeSet treeSet2 = treeSet;
                                l53 l53Var2 = l53Var;
                                z6c z6cVar2 = z6cVar;
                                CharSequence d = q53.d(i3, str2, treeSet2, str3, l53Var2, z6cVar2);
                                if (d != null) {
                                    strArr[0] = null;
                                    d81Var2.setEnabled(false);
                                    m4c m4cVar2 = m4cVar;
                                    m4cVar2.setText(d);
                                    f8c.X(m4cVar2.getTextView(), d7c.k7, z6cVar2);
                                    int[] iArr3 = iArr2;
                                    int i4 = -iArr3[0];
                                    iArr3[0] = i4;
                                    cn.E3(i4, m4cVar2, null);
                                } else if ("BOT_CREATE_LIMIT_EXCEEDED".equalsIgnoreCase(tL_error.text)) {
                                    ht htVar = cq7.w1(i3).r4;
                                    boolean p = yuc.h(i3).p();
                                    b61 b61Var = new b61(h01Var2.H, z6cVar2);
                                    String M0 = uo6.M0(2131751658, null);
                                    if (p) {
                                        a0 = uo6.a0(null, null, 2131751661, Integer.valueOf(htVar.e0.f()));
                                    } else {
                                        a0 = uo6.a0(null, null, 2131751660, Integer.valueOf(htVar.e0.f()), Integer.valueOf(htVar.d0.f()));
                                    }
                                    SpannableStringBuilder O2 = cn.O2(a0, d7c.u0(d7c.pj, z6cVar2), new uz0(h01Var2, (byte) 3));
                                    yz2 yz2Var = new yz2(h01Var2, context, (byte) 8);
                                    int t = cn.t(O2, "@BotFather");
                                    if (t >= 0) {
                                        O2.setSpan(new q1((Object) z6cVar2, (Runnable) yz2Var, (byte) 6), t, t + 10, 33);
                                    }
                                    u51 I = b61Var.I(2131624012, M0, O2);
                                    I.j = 8000;
                                    I.j();
                                } else {
                                    String str4 = tL_error.text;
                                    if (str4 != null && str4.startsWith("FLOOD_WAIT_")) {
                                        new b61(h01Var2.H, z6cVar2).I(2131624012, uo6.M0(2131751658, null), uo6.a0(null, null, 2131751659, uo6.z(Integer.parseInt(tL_error.text.substring(11))))).j();
                                    } else if ("MANAGER_PERMISSION_MISSING".equalsIgnoreCase(tL_error.text)) {
                                        TLRPC.User user3 = user;
                                        if (!TextUtils.isEmpty(lvc.p(user3))) {
                                            r = "@" + lvc.p(user3);
                                        } else {
                                            r = lvc.r(user3);
                                        }
                                        new b61(h01Var2.H, z6cVar2).Q(2131624012, 36, cn.P2(d7c.u0(d7c.pj, z6cVar2), uo6.a0(null, null, 2131751653, r))).j();
                                    } else {
                                        k09.v(h01Var2.H, z6cVar2, tL_error, false);
                                    }
                                }
                                cn.x1(h01Var2.getCurrentFocus());
                            }
                        }
                    }
                }, 1024);
            }
        }
    }
}
