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
public final class mm9 extends ry0 {
    public static final int r1 = 0;
    public final ks1 h1;
    public final Paint i1;
    public int j1;
    public final boolean k1;
    public final boolean l1;
    public final boolean m1;
    public final ArrayList n1;
    public final byte[] o1;
    public final long p1;
    public im9 q1;

    public mm9(boolean z, Context context, k0c k0cVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, k0cVar, context, true);
        Paint paint = new Paint(1);
        this.i1 = paint;
        this.k1 = z;
        this.n1 = arrayList;
        this.l1 = z2;
        this.m1 = z3;
        this.o1 = bArr;
        this.p1 = j;
        int i = p0c.b5;
        paint.setColor(p0c.u0(i, k0cVar));
        H(i);
        this.j1 = this.F0;
        this.O0 = true;
        this.P0 = true;
        this.b = new hm9(this, context);
        ks1 ks1Var = new ks1((byte) 7, context, this);
        this.h1 = ks1Var;
        int i2 = this.s0;
        ks1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(ks1Var, n6f.e(-1, -1, 119));
        ks1Var.setAdapter(new io0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                E0(null);
            } else {
                F0(null);
            }
        }
    }

    public static void A0(int i, Context context, j41 j41Var, long j) {
        z0(i, context, j, false, false, new ArrayList(), j41Var, null, new byte[0], null, null);
    }

    public static void B0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        z0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void C0(zv1 zv1Var, fc7 fc7Var) {
        int i1;
        int currentAccount = zv1Var.getCurrentAccount();
        Activity parentActivity = zv1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (fc7.m3(fc7Var.k)) {
            i1 = fc7Var.T0();
        } else {
            i1 = fc7Var.i1();
        }
        z0(currentAccount, parentActivity, fc7.E0(fc7Var.k), false, fc7.m3(fc7Var.k), new ArrayList(Collections.singleton(Integer.valueOf(i1))), j41.b0(zv1Var), zv1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void D0(zv1 zv1Var, fc7 fc7Var, k0c k0cVar) {
        if (zv1Var != null) {
            int currentAccount = zv1Var.getCurrentAccount();
            Activity parentActivity = zv1Var.getParentActivity();
            long a = zv1Var.a();
            if (parentActivity == null) {
                return;
            }
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            byte[] bArr = fc7Var.R0;
            tLMethod_messages_reportSponsoredMessage.random_id = bArr;
            tLMethod_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_messages_reportSponsoredMessage, new ct0(parentActivity, k0cVar, a, bArr, zv1Var, fc7Var, currentAccount));
        }
    }

    public static void z0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final j41 j41Var, final k0c k0cVar, byte[] bArr, String str, final cqc cqcVar) {
        TLMethod_messages_report tLMethod_messages_report;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                TLMethod_stories_report tLMethod_stories_report = new TLMethod_stories_report();
                tLMethod_stories_report.peer = pk7.u1(i).l1(j);
                tLMethod_stories_report.id.addAll(arrayList);
                tLMethod_stories_report.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod_stories_report.message = str2;
                tLMethod_messages_report = tLMethod_stories_report;
            } else if (z2) {
                TLMethod_ephemeral_reportMessage tLMethod_ephemeral_reportMessage = new TLMethod_ephemeral_reportMessage();
                tLMethod_ephemeral_reportMessage.peer = pk7.u1(i).l1(j);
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
                tLMethod_messages_report2.peer = pk7.u1(i).l1(j);
                tLMethod_messages_report2.id.addAll(arrayList);
                tLMethod_messages_report2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod_messages_report2.message = str2;
                tLMethod_messages_report = tLMethod_messages_report2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_messages_report, new tc((byte) 0), new vpc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TLRPC.ReportResult reportResult = (TLRPC.ReportResult) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = reportResult instanceof TLRPC.TL_reportResultChooseOption;
                    boolean[] zArr2 = zArr;
                    cqc cqcVar2 = cqcVar;
                    if (!z3 && !(reportResult instanceof TLRPC.TL_reportResultAddComment)) {
                        bm.h3(new bm9((byte) 1, cqcVar2, zArr2), 200L);
                        return;
                    }
                    mm9 mm9Var = new mm9(false, context, k0cVar, j, z, z2, arrayList, null);
                    if (z3) {
                        mm9Var.F0((TLRPC.TL_reportResultChooseOption) reportResult);
                    } else if (reportResult instanceof TLRPC.TL_reportResultAddComment) {
                        TLRPC.TL_reportResultAddComment tL_reportResultAddComment = (TLRPC.TL_reportResultAddComment) reportResult;
                        View[] viewPages = mm9Var.h1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof lm9) {
                            ((lm9) view).a(0);
                            mm9Var.b.post(new yc9(viewPages, tL_reportResultAddComment, (byte) 6));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof lm9) {
                            ((lm9) view2).a(1);
                        }
                    }
                    mm9Var.q1 = new ue3(zArr2, cqcVar2, j41Var, (byte) 29);
                    mm9Var.n(new bm9((byte) 0, cqcVar2, zArr2));
                    mm9Var.show();
                }
            });
        }
    }

    @Override
    public final boolean A() {
        View currentView = this.h1.getCurrentView();
        if (!(currentView instanceof lm9)) {
            return true;
        }
        return !((lm9) currentView).f.canScrollVertically(-1);
    }

    public final void E0(TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption) {
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof lm9) {
            ((lm9) view).a(0);
            this.b.post(new yc9(viewPages, tL_channels_sponsoredMessageReportResultChooseOption, (byte) 5));
        }
        View view2 = viewPages[1];
        if (view2 instanceof lm9) {
            ((lm9) view2).a(1);
        }
    }

    public final void F0(TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption) {
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof lm9) {
            ((lm9) view).a(0);
            this.b.post(new yc9(viewPages, tL_reportResultChooseOption, (byte) 4));
        }
        View view2 = viewPages[1];
        if (view2 instanceof lm9) {
            ((lm9) view2).a(1);
        }
    }

    public final void G0(CharSequence charSequence, byte[] bArr, String str) {
        TLMethod_messages_report tLMethod_messages_report;
        if (this.k1) {
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            tLMethod_messages_reportSponsoredMessage.random_id = this.o1;
            tLMethod_messages_reportSponsoredMessage.option = bArr;
            tLMethod_messages_report = tLMethod_messages_reportSponsoredMessage;
        } else {
            boolean z = this.l1;
            String str2 = "";
            long j = this.p1;
            ArrayList arrayList = this.n1;
            if (z) {
                TLMethod_stories_report tLMethod_stories_report = new TLMethod_stories_report();
                tLMethod_stories_report.peer = pk7.u1(this.a).l1(j);
                if (arrayList != null) {
                    tLMethod_stories_report.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                tLMethod_stories_report.message = str2;
                tLMethod_stories_report.option = bArr;
                tLMethod_messages_report = tLMethod_stories_report;
            } else if (this.m1) {
                TLMethod_ephemeral_reportMessage tLMethod_ephemeral_reportMessage = new TLMethod_ephemeral_reportMessage();
                tLMethod_ephemeral_reportMessage.peer = pk7.u1(this.a).l1(j);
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
                tLMethod_messages_report2.peer = pk7.u1(this.a).l1(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_report, new fv0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override
    public final void l0() {
        int i;
        Paint paint = this.i1;
        super.l0();
        try {
            int u0 = p0c.u0(p0c.b5, this.H0);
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
                u0(u0);
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        km9 km9Var;
        ks1 ks1Var = this.h1;
        if ((ks1Var.getCurrentView() instanceof lm9) && (km9Var = ((lm9) ks1Var.getCurrentView()).n) != null) {
            bm.x1(km9Var);
        }
        if (ks1Var.getCurrentPosition() > 0) {
            ks1Var.E(ks1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    public mm9(Context context, k0c k0cVar, long j, byte[] bArr) {
        this(true, context, k0cVar, j, false, false, null, bArr);
    }
}
