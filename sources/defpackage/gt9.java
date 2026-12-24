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
public final class gt9 extends i01 {
    public static final int u1 = 0;
    public final gu1 k1;
    public final Paint l1;
    public int m1;
    public final boolean n1;
    public final boolean o1;
    public final boolean p1;
    public final ArrayList q1;
    public final byte[] r1;
    public final long s1;
    public ct9 t1;

    public gt9(boolean z, Context context, h8c h8cVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, h8cVar, context, true);
        Paint paint = new Paint(1);
        this.l1 = paint;
        this.n1 = z;
        this.q1 = arrayList;
        this.o1 = z2;
        this.p1 = z3;
        this.r1 = bArr;
        this.s1 = j;
        int i = l8c.b5;
        paint.setColor(l8c.u0(i, h8cVar));
        H(i);
        this.m1 = this.I0;
        this.R0 = true;
        this.S0 = true;
        this.b = new bt9(this, context);
        gu1 gu1Var = new gu1((byte) 7, context, this);
        this.k1 = gu1Var;
        int i2 = this.v0;
        gu1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(gu1Var, mgf.e(-1, -1, 119));
        gu1Var.setAdapter(new aq0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                E0(null);
            } else {
                F0(null);
            }
        }
    }

    public static void A0(int i, Context context, d61 d61Var, long j) {
        z0(i, context, j, false, false, new ArrayList(), d61Var, null, new byte[0], null, null);
    }

    public static void B0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        z0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void C0(yx1 yx1Var, fi7 fi7Var) {
        int i1;
        int currentAccount = yx1Var.getCurrentAccount();
        Activity parentActivity = yx1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (fi7.o3(fi7Var.k)) {
            i1 = fi7Var.T0();
        } else {
            i1 = fi7Var.i1();
        }
        z0(currentAccount, parentActivity, fi7.E0(fi7Var.k), false, fi7.o3(fi7Var.k), new ArrayList(Collections.singleton(Integer.valueOf(i1))), d61.b0(yx1Var), yx1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void D0(yx1 yx1Var, fi7 fi7Var, h8c h8cVar) {
        if (yx1Var != null) {
            int currentAccount = yx1Var.getCurrentAccount();
            Activity parentActivity = yx1Var.getParentActivity();
            long a = yx1Var.a();
            if (parentActivity == null) {
                return;
            }
            TLMethod_messages_reportSponsoredMessage tLMethod_messages_reportSponsoredMessage = new TLMethod_messages_reportSponsoredMessage();
            byte[] bArr = fi7Var.R0;
            tLMethod_messages_reportSponsoredMessage.random_id = bArr;
            tLMethod_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tLMethod_messages_reportSponsoredMessage, new uu0(parentActivity, h8cVar, a, bArr, yx1Var, fi7Var, currentAccount));
        }
    }

    public static void z0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final d61 d61Var, final h8c h8cVar, byte[] bArr, String str, final kyc kycVar) {
        TLMethod_messages_report tLMethod_messages_report;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                TLMethod_stories_report tLMethod_stories_report = new TLMethod_stories_report();
                tLMethod_stories_report.peer = pq7.v1(i).m1(j);
                tLMethod_stories_report.id.addAll(arrayList);
                tLMethod_stories_report.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod_stories_report.message = str2;
                tLMethod_messages_report = tLMethod_stories_report;
            } else if (z2) {
                TLMethod_ephemeral_reportMessage tLMethod_ephemeral_reportMessage = new TLMethod_ephemeral_reportMessage();
                tLMethod_ephemeral_reportMessage.peer = pq7.v1(i).m1(j);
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
                tLMethod_messages_report2.peer = pq7.v1(i).m1(j);
                tLMethod_messages_report2.id.addAll(arrayList);
                tLMethod_messages_report2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tLMethod_messages_report2.message = str2;
                tLMethod_messages_report = tLMethod_messages_report2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_messages_report, new oc((byte) 0), new dyc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TLRPC.ReportResult reportResult = (TLRPC.ReportResult) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = reportResult instanceof TLRPC.TL_reportResultChooseOption;
                    boolean[] zArr2 = zArr;
                    kyc kycVar2 = kycVar;
                    if (!z3 && !(reportResult instanceof TLRPC.TL_reportResultAddComment)) {
                        cn.h3(new vs9((byte) 1, kycVar2, zArr2), 200L);
                        return;
                    }
                    gt9 gt9Var = new gt9(false, context, h8cVar, j, z, z2, arrayList, null);
                    if (z3) {
                        gt9Var.F0((TLRPC.TL_reportResultChooseOption) reportResult);
                    } else if (reportResult instanceof TLRPC.TL_reportResultAddComment) {
                        TLRPC.TL_reportResultAddComment tL_reportResultAddComment = (TLRPC.TL_reportResultAddComment) reportResult;
                        View[] viewPages = gt9Var.k1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof ft9) {
                            ((ft9) view).a(0);
                            gt9Var.b.post(new bh9(viewPages, tL_reportResultAddComment, (byte) 18));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof ft9) {
                            ((ft9) view2).a(1);
                        }
                    }
                    gt9Var.t1 = new xh8(zArr2, kycVar2, d61Var, false, (byte) 3);
                    gt9Var.m(new vs9((byte) 0, kycVar2, zArr2));
                    gt9Var.show();
                }
            });
        }
    }

    @Override
    public final boolean A() {
        View currentView = this.k1.getCurrentView();
        if (!(currentView instanceof ft9)) {
            return true;
        }
        return !((ft9) currentView).f.canScrollVertically(-1);
    }

    public final void E0(TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ft9) {
            ((ft9) view).a(0);
            this.b.post(new bh9(viewPages, tL_channels_sponsoredMessageReportResultChooseOption, (byte) 17));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ft9) {
            ((ft9) view2).a(1);
        }
    }

    public final void F0(TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ft9) {
            ((ft9) view).a(0);
            this.b.post(new bh9(viewPages, tL_reportResultChooseOption, (byte) 16));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ft9) {
            ((ft9) view2).a(1);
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
                tLMethod_stories_report.peer = pq7.v1(this.a).m1(j);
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
                tLMethod_ephemeral_reportMessage.peer = pq7.v1(this.a).m1(j);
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
                tLMethod_messages_report2.peer = pq7.v1(this.a).m1(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod_messages_report, new ww0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override
    public final void l0() {
        int i;
        Paint paint = this.l1;
        super.l0();
        try {
            int u0 = l8c.u0(l8c.b5, this.K0);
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
            tk4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        et9 et9Var;
        gu1 gu1Var = this.k1;
        if ((gu1Var.getCurrentView() instanceof ft9) && (et9Var = ((ft9) gu1Var.getCurrentView()).n) != null) {
            cn.x1(et9Var);
        }
        if (gu1Var.getCurrentPosition() > 0) {
            gu1Var.E(gu1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    public gt9(Context context, h8c h8cVar, long j, byte[] bArr) {
        this(true, context, h8cVar, j, false, false, null, bArr);
    }
}
