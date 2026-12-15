package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class rk9 extends vy0 {
    public static final int r1 = 0;
    public final rs1 h1;
    public final Paint i1;
    public int j1;
    public final boolean k1;
    public final boolean l1;
    public final boolean m1;
    public final ArrayList n1;
    public final byte[] o1;
    public final long p1;
    public nk9 q1;

    public rk9(boolean z, Context context, cyb cybVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, cybVar, context, true);
        Paint paint = new Paint(1);
        this.i1 = paint;
        this.k1 = z;
        this.n1 = arrayList;
        this.l1 = z2;
        this.m1 = z3;
        this.o1 = bArr;
        this.p1 = j;
        int i = gyb.b5;
        paint.setColor(gyb.u0(i, cybVar));
        I(i);
        this.j1 = this.F0;
        this.O0 = true;
        this.P0 = true;
        this.b = new mk9(this, context);
        rs1 rs1Var = new rs1((byte) 7, context, this);
        this.h1 = rs1Var;
        int i2 = this.s0;
        rs1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(rs1Var, l3f.e(-1, -1, 119));
        rs1Var.setAdapter(new ko0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                D0(null);
            } else {
                E0(null);
            }
        }
    }

    public static void A0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        y0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void B0(gw1 gw1Var, db7 db7Var) {
        int f1;
        int currentAccount = gw1Var.getCurrentAccount();
        Activity parentActivity = gw1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (db7.e3(db7Var.k)) {
            f1 = db7Var.Q0();
        } else {
            f1 = db7Var.f1();
        }
        y0(currentAccount, parentActivity, db7.B0(db7Var.k), false, db7.e3(db7Var.k), new ArrayList(Collections.singleton(Integer.valueOf(f1))), m41.b0(gw1Var), gw1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void C0(gw1 gw1Var, db7 db7Var, cyb cybVar) {
        if (gw1Var != null) {
            int currentAccount = gw1Var.getCurrentAccount();
            Activity parentActivity = gw1Var.getParentActivity();
            long a = gw1Var.a();
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = db7Var.R0;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new gt0(parentActivity, cybVar, a, bArr, gw1Var, db7Var, currentAccount));
        }
    }

    public static void y0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final m41 m41Var, final cyb cybVar, byte[] bArr, String str, final cnc cncVar) {
        TLRPC.TL_messages_report tL_messages_report;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = oj7.s1(i).j1(j);
                tL_stories_report.id.addAll(arrayList);
                tL_stories_report.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_messages_report = tL_stories_report;
            } else if (z2) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = oj7.s1(i).j1(j);
                if (!arrayList.isEmpty()) {
                    tL_reportMessage.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_reportMessage.message = str2;
                tL_reportMessage.option = bArr;
                tL_messages_report = tL_reportMessage;
            } else {
                TLRPC.TL_messages_report tL_messages_report2 = new TLRPC.TL_messages_report();
                tL_messages_report2.peer = oj7.s1(i).j1(j);
                tL_messages_report2.id.addAll(arrayList);
                tL_messages_report2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_messages_report2.message = str2;
                tL_messages_report = tL_messages_report2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_report, new tc((byte) 0), new vmc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TLRPC.ReportResult reportResult = (TLRPC.ReportResult) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = reportResult instanceof TLRPC.TL_reportResultChooseOption;
                    boolean[] zArr2 = zArr;
                    cnc cncVar2 = cncVar;
                    if (!z3 && !(reportResult instanceof TLRPC.TL_reportResultAddComment)) {
                        bm.g3(new fk9((byte) 1, cncVar2, zArr2), 200L);
                        return;
                    }
                    rk9 rk9Var = new rk9(false, context, cybVar, j, z, z2, arrayList, null);
                    if (z3) {
                        rk9Var.E0((TLRPC.TL_reportResultChooseOption) reportResult);
                    } else if (reportResult instanceof TLRPC.TL_reportResultAddComment) {
                        TLRPC.TL_reportResultAddComment tL_reportResultAddComment = (TLRPC.TL_reportResultAddComment) reportResult;
                        View[] viewPages = rk9Var.h1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof qk9) {
                            ((qk9) view).a(0);
                            rk9Var.b.post(new gk9(viewPages, tL_reportResultAddComment, (byte) 1));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof qk9) {
                            ((qk9) view2).a(1);
                        }
                    }
                    rk9Var.q1 = new lp3(zArr2, cncVar2, m41Var, (byte) 28);
                    rk9Var.n(new fk9((byte) 0, cncVar2, zArr2));
                    rk9Var.show();
                }
            });
        }
    }

    public static void z0(int i, Context context, m41 m41Var, long j) {
        y0(i, context, j, false, false, new ArrayList(), m41Var, null, new byte[0], null, null);
    }

    @Override
    public final boolean A() {
        View currentView = this.h1.getCurrentView();
        if (!(currentView instanceof qk9)) {
            return true;
        }
        return !((qk9) currentView).f.canScrollVertically(-1);
    }

    public final void D0(TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption) {
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof qk9) {
            ((qk9) view).a(0);
            this.b.post(new gk9(viewPages, tL_channels_sponsoredMessageReportResultChooseOption, (byte) 0));
        }
        View view2 = viewPages[1];
        if (view2 instanceof qk9) {
            ((qk9) view2).a(1);
        }
    }

    public final void E0(TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption) {
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof qk9) {
            ((qk9) view).a(0);
            this.b.post(new zz8(viewPages, tL_reportResultChooseOption, (byte) 29));
        }
        View view2 = viewPages[1];
        if (view2 instanceof qk9) {
            ((qk9) view2).a(1);
        }
    }

    public final void F0(CharSequence charSequence, byte[] bArr, String str) {
        TLRPC.TL_messages_report tL_messages_report;
        if (this.k1) {
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            tL_messages_reportSponsoredMessage.random_id = this.o1;
            tL_messages_reportSponsoredMessage.option = bArr;
            tL_messages_report = tL_messages_reportSponsoredMessage;
        } else {
            boolean z = this.l1;
            String str2 = "";
            long j = this.p1;
            ArrayList arrayList = this.n1;
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = oj7.s1(this.a).j1(j);
                if (arrayList != null) {
                    tL_stories_report.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_stories_report.option = bArr;
                tL_messages_report = tL_stories_report;
            } else if (this.m1) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = oj7.s1(this.a).j1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    tL_reportMessage.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (str != null) {
                    str2 = str;
                }
                tL_reportMessage.message = str2;
                tL_reportMessage.option = bArr;
                tL_messages_report = tL_reportMessage;
            } else {
                TLRPC.TL_messages_report tL_messages_report2 = new TLRPC.TL_messages_report();
                tL_messages_report2.peer = oj7.s1(this.a).j1(j);
                if (arrayList != null) {
                    tL_messages_report2.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                tL_messages_report2.message = str2;
                tL_messages_report2.option = bArr;
                tL_messages_report = tL_messages_report2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_report, new jv0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override
    public final void l0() {
        int i;
        Paint paint = this.i1;
        super.l0();
        try {
            int u0 = gyb.u0(gyb.b5, this.H0);
            if (paint.getColor() != u0) {
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.E0 < 0 && (i = this.F0) == this.j1 && u0 != i) {
                this.F0 = u0;
                this.j1 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        pk9 pk9Var;
        rs1 rs1Var = this.h1;
        if ((rs1Var.getCurrentView() instanceof qk9) && (pk9Var = ((qk9) rs1Var.getCurrentView()).n) != null) {
            bm.w1(pk9Var);
        }
        if (rs1Var.getCurrentPosition() > 0) {
            rs1Var.E(rs1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    public rk9(Context context, cyb cybVar, long j, byte[] bArr) {
        this(true, context, cybVar, j, false, false, null, bArr);
    }
}
