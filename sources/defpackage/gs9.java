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
import org.telegram.tlgen.TLMethod_ephemeral_reportMessage;
import org.telegram.tlgen.TLMethod_messages_report;
import org.telegram.tlgen.TLMethod_messages_reportSponsoredMessage;
import org.telegram.tlgen.TLMethod_stories_report;
import org.telegram.ui.ActionBar.e;
public final class gs9 extends h01 {
    public static final int u1 = 0;
    public final eu1 k1;
    public final Paint l1;
    public int m1;
    public final boolean n1;
    public final boolean o1;
    public final boolean p1;
    public final ArrayList q1;
    public final byte[] r1;
    public final long s1;
    public cs9 t1;

    public gs9(boolean z, Context context, z6c z6cVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, z6cVar, context, true);
        Paint paint = new Paint(1);
        this.l1 = paint;
        this.n1 = z;
        this.q1 = arrayList;
        this.o1 = z2;
        this.p1 = z3;
        this.r1 = bArr;
        this.s1 = j;
        int i = d7c.b5;
        paint.setColor(d7c.u0(i, z6cVar));
        H(i);
        this.m1 = this.I0;
        this.R0 = true;
        this.S0 = true;
        this.b = new bs9(this, context);
        eu1 eu1Var = new eu1((byte) 7, context, this);
        this.k1 = eu1Var;
        int i2 = this.v0;
        eu1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(eu1Var, eff.e(-1, -1, 119));
        eu1Var.setAdapter(new zp0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                E0(null);
            } else {
                F0(null);
            }
        }
    }

    public static void A0(int i, Context context, b61 b61Var, long j) {
        z0(i, context, j, false, false, new ArrayList(), b61Var, null, new byte[0], null, null);
    }

    public static void B0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        z0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void C0(wx1 wx1Var, qh7 qh7Var) {
        int i1;
        int currentAccount = wx1Var.getCurrentAccount();
        Activity parentActivity = wx1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (qh7.o3(qh7Var.k)) {
            i1 = qh7Var.T0();
        } else {
            i1 = qh7Var.i1();
        }
        z0(currentAccount, parentActivity, qh7.E0(qh7Var.k), false, qh7.o3(qh7Var.k), new ArrayList(Collections.singleton(Integer.valueOf(i1))), b61.b0(wx1Var), wx1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void D0(wx1 wx1Var, qh7 qh7Var, z6c z6cVar) {
        if (wx1Var != null) {
            int currentAccount = wx1Var.getCurrentAccount();
            Activity parentActivity = wx1Var.getParentActivity();
            long a = wx1Var.a();
            if (parentActivity == null) {
                return;
            }
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            byte[] bArr = qh7Var.R0;
            tLMethod_messages_reportSponsoredMessage.random_id = bArr;
            tLMethod_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_messages_reportSponsoredMessage, new tu0(parentActivity, z6cVar, a, bArr, wx1Var, qh7Var, currentAccount));
        }
    }

    public static void z0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final b61 b61Var, final z6c z6cVar, byte[] bArr, String str, final cxc cxcVar) {
        TLMethod_messages_report tLMethod_messages_report;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                TLMethod_stories_report tLMethod_stories_report = new TLMethod_stories_report();
                tLMethod_stories_report.peer = cq7.w1(i).n1(j);
                tLMethod_stories_report.id.addAll(arrayList);
                tLMethod_stories_report.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod_stories_report.message = str2;
                tLMethod_messages_report = tLMethod_stories_report;
            } else if (z2) {
                TLMethod_ephemeral_reportMessage tLMethod_ephemeral_reportMessage = new TLMethod_ephemeral_reportMessage();
                tLMethod_ephemeral_reportMessage.peer = cq7.w1(i).n1(j);
                if (!arrayList.isEmpty()) {
                    tLMethod_ephemeral_reportMessage.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod_ephemeral_reportMessage.message = str2;
                tLMethod_ephemeral_reportMessage.option = bArr;
                tLMethod_messages_report = tLMethod_ephemeral_reportMessage;
            } else {
                TLMethod_messages_report tLMethod_messages_report2 = new TLMethod_messages_report();
                tLMethod_messages_report2.peer = cq7.w1(i).n1(j);
                tLMethod_messages_report2.id.addAll(arrayList);
                tLMethod_messages_report2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod_messages_report2.message = str2;
                tLMethod_messages_report = tLMethod_messages_report2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_messages_report, new oc((byte) 0), new vwc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TLRPC.ReportResult reportResult = (TLRPC.ReportResult) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = reportResult instanceof TLRPC.TL_reportResultChooseOption;
                    boolean[] zArr2 = zArr;
                    cxc cxcVar2 = cxcVar;
                    if (!z3 && !(reportResult instanceof TLRPC.TL_reportResultAddComment)) {
                        cn.h3(new vr9((byte) 1, cxcVar2, zArr2), 200L);
                        return;
                    }
                    gs9 gs9Var = new gs9(false, context, z6cVar, j, z, z2, arrayList, null);
                    if (z3) {
                        gs9Var.F0((TLRPC.TL_reportResultChooseOption) reportResult);
                    } else if (reportResult instanceof TLRPC.TL_reportResultAddComment) {
                        TLRPC.TL_reportResultAddComment tL_reportResultAddComment = (TLRPC.TL_reportResultAddComment) reportResult;
                        View[] viewPages = gs9Var.k1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof fs9) {
                            ((fs9) view).a(0);
                            gs9Var.b.post(new jg9(viewPages, tL_reportResultAddComment, (byte) 15));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof fs9) {
                            ((fs9) view2).a(1);
                        }
                    }
                    gs9Var.t1 = new xg8(zArr2, cxcVar2, b61Var, false, (byte) 3);
                    gs9Var.m(new vr9((byte) 0, cxcVar2, zArr2));
                    gs9Var.show();
                }
            });
        }
    }

    @Override
    public final boolean A() {
        View currentView = this.k1.getCurrentView();
        if (!(currentView instanceof fs9)) {
            return true;
        }
        return !((fs9) currentView).f.canScrollVertically(-1);
    }

    public final void E0(TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof fs9) {
            ((fs9) view).a(0);
            this.b.post(new jg9(viewPages, tL_channels_sponsoredMessageReportResultChooseOption, (byte) 14));
        }
        View view2 = viewPages[1];
        if (view2 instanceof fs9) {
            ((fs9) view2).a(1);
        }
    }

    public final void F0(TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof fs9) {
            ((fs9) view).a(0);
            this.b.post(new jg9(viewPages, tL_reportResultChooseOption, (byte) 13));
        }
        View view2 = viewPages[1];
        if (view2 instanceof fs9) {
            ((fs9) view2).a(1);
        }
    }

    public final void G0(CharSequence charSequence, byte[] bArr, String str) {
        TLMethod_messages_report tLMethod_messages_report;
        if (this.n1) {
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            tLMethod_messages_reportSponsoredMessage.random_id = this.r1;
            tLMethod_messages_reportSponsoredMessage.option = bArr;
            tLMethod_messages_report = tLMethod_messages_reportSponsoredMessage;
        } else {
            boolean z = this.o1;
            String str2 = "";
            long j = this.s1;
            ArrayList arrayList = this.q1;
            if (z) {
                TLMethod_stories_report tLMethod_stories_report = new TLMethod_stories_report();
                tLMethod_stories_report.peer = cq7.w1(this.a).n1(j);
                if (arrayList != null) {
                    tLMethod_stories_report.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                tLMethod_stories_report.message = str2;
                tLMethod_stories_report.option = bArr;
                tLMethod_messages_report = tLMethod_stories_report;
            } else if (this.p1) {
                TLMethod_ephemeral_reportMessage tLMethod_ephemeral_reportMessage = new TLMethod_ephemeral_reportMessage();
                tLMethod_ephemeral_reportMessage.peer = cq7.w1(this.a).n1(j);
                if (arrayList != null && !arrayList.isEmpty()) {
                    tLMethod_ephemeral_reportMessage.id = ((Integer) arrayList.get(0)).intValue();
                }
                if (str != null) {
                    str2 = str;
                }
                tLMethod_ephemeral_reportMessage.message = str2;
                tLMethod_ephemeral_reportMessage.option = bArr;
                tLMethod_messages_report = tLMethod_ephemeral_reportMessage;
            } else {
                TLMethod_messages_report tLMethod_messages_report2 = new TLMethod_messages_report();
                tLMethod_messages_report2.peer = cq7.w1(this.a).n1(j);
                if (arrayList != null) {
                    tLMethod_messages_report2.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                tLMethod_messages_report2.message = str2;
                tLMethod_messages_report2.option = bArr;
                tLMethod_messages_report = tLMethod_messages_report2;
            }
        }
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_report, new vw0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override
    public final void l0() {
        int i;
        Paint paint = this.l1;
        super.l0();
        try {
            int u0 = d7c.u0(d7c.b5, this.K0);
            if (paint.getColor() != u0) {
                paint.setColor(u0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.H0 < 0 && (i = this.I0) == this.m1 && u0 != i) {
                this.I0 = u0;
                this.m1 = u0;
                t0(u0);
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        es9 es9Var;
        eu1 eu1Var = this.k1;
        if ((eu1Var.getCurrentView() instanceof fs9) && (es9Var = ((fs9) eu1Var.getCurrentView()).n) != null) {
            cn.x1(es9Var);
        }
        if (eu1Var.getCurrentPosition() > 0) {
            eu1Var.E(eu1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    public gs9(Context context, z6c z6cVar, long j, byte[] bArr) {
        this(true, context, z6cVar, j, false, false, null, bArr);
    }
}
