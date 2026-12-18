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
public final class or9 extends jz0 {
    public static final int u1 = 0;
    public final jt1 k1;
    public final Paint l1;
    public int m1;
    public final boolean n1;
    public final boolean o1;
    public final boolean p1;
    public final ArrayList q1;
    public final byte[] r1;
    public final long s1;
    public kr9 t1;

    public or9(boolean z, Context context, f6c f6cVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, f6cVar, context, true);
        Paint paint = new Paint(1);
        this.l1 = paint;
        this.n1 = z;
        this.q1 = arrayList;
        this.o1 = z2;
        this.p1 = z3;
        this.r1 = bArr;
        this.s1 = j;
        int i = j6c.b5;
        paint.setColor(j6c.u0(i, f6cVar));
        G(i);
        this.m1 = this.I0;
        this.R0 = true;
        this.S0 = true;
        this.b = new jr9(this, context);
        jt1 jt1Var = new jt1((byte) 7, context, this);
        this.k1 = jt1Var;
        int i2 = this.v0;
        jt1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(jt1Var, zdf.e(-1, -1, 119));
        jt1Var.setAdapter(new ap0((byte) 5, context, this));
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
        x0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void B0(zw1 zw1Var, ug7 ug7Var) {
        int f1;
        int currentAccount = zw1Var.getCurrentAccount();
        Activity parentActivity = zw1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (ug7.h3(ug7Var.k)) {
            f1 = ug7Var.Q0();
        } else {
            f1 = ug7Var.f1();
        }
        x0(currentAccount, parentActivity, ug7.B0(ug7Var.k), false, ug7.h3(ug7Var.k), new ArrayList(Collections.singleton(Integer.valueOf(f1))), d51.b0(zw1Var), zw1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void C0(zw1 zw1Var, ug7 ug7Var, f6c f6cVar) {
        if (zw1Var != null) {
            int currentAccount = zw1Var.getCurrentAccount();
            Activity parentActivity = zw1Var.getParentActivity();
            long a = zw1Var.a();
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = ug7Var.R0;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new ut0(parentActivity, f6cVar, a, bArr, zw1Var, ug7Var, currentAccount));
        }
    }

    public static void x0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final d51 d51Var, final f6c f6cVar, byte[] bArr, String str, final yvc yvcVar) {
        TLRPC.TL_messages_report tL_messages_report;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = ep7.s1(i).j1(j);
                tL_stories_report.id.addAll(arrayList);
                tL_stories_report.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_messages_report = tL_stories_report;
            } else if (z2) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = ep7.s1(i).j1(j);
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
                tL_messages_report2.peer = ep7.s1(i).j1(j);
                tL_messages_report2.id.addAll(arrayList);
                tL_messages_report2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_messages_report2.message = str2;
                tL_messages_report = tL_messages_report2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_report, new tc((byte) 0), new rvc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TLRPC.ReportResult reportResult = (TLRPC.ReportResult) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = reportResult instanceof TLRPC.TL_reportResultChooseOption;
                    boolean[] zArr2 = zArr;
                    yvc yvcVar2 = yvcVar;
                    if (!z3 && !(reportResult instanceof TLRPC.TL_reportResultAddComment)) {
                        cm.g3(new dr9((byte) 1, yvcVar2, zArr2), 200L);
                        return;
                    }
                    or9 or9Var = new or9(false, context, f6cVar, j, z, z2, arrayList, null);
                    if (z3) {
                        or9Var.E0((TLRPC.TL_reportResultChooseOption) reportResult);
                    } else if (reportResult instanceof TLRPC.TL_reportResultAddComment) {
                        TLRPC.TL_reportResultAddComment tL_reportResultAddComment = (TLRPC.TL_reportResultAddComment) reportResult;
                        View[] viewPages = or9Var.k1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof nr9) {
                            ((nr9) view).a(0);
                            or9Var.b.post(new of9(viewPages, tL_reportResultAddComment, (byte) 14));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof nr9) {
                            ((nr9) view2).a(1);
                        }
                    }
                    or9Var.t1 = new e29(zArr2, yvcVar2, d51Var, false, (byte) 2);
                    or9Var.m(new dr9((byte) 0, yvcVar2, zArr2));
                    or9Var.show();
                }
            });
        }
    }

    public static void y0(int i, Context context, d51 d51Var, long j) {
        x0(i, context, j, false, false, new ArrayList(), d51Var, null, new byte[0], null, null);
    }

    public final void D0(TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof nr9) {
            ((nr9) view).a(0);
            this.b.post(new of9(viewPages, tL_channels_sponsoredMessageReportResultChooseOption, (byte) 13));
        }
        View view2 = viewPages[1];
        if (view2 instanceof nr9) {
            ((nr9) view2).a(1);
        }
    }

    public final void E0(TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption) {
        View[] viewPages = this.k1.getViewPages();
        View view = viewPages[0];
        if (view instanceof nr9) {
            ((nr9) view).a(0);
            this.b.post(new of9(viewPages, tL_reportResultChooseOption, (byte) 12));
        }
        View view2 = viewPages[1];
        if (view2 instanceof nr9) {
            ((nr9) view2).a(1);
        }
    }

    public final void F0(CharSequence charSequence, byte[] bArr, String str) {
        TLRPC.TL_messages_report tL_messages_report;
        if (this.n1) {
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            tL_messages_reportSponsoredMessage.random_id = this.r1;
            tL_messages_reportSponsoredMessage.option = bArr;
            tL_messages_report = tL_messages_reportSponsoredMessage;
        } else {
            boolean z = this.o1;
            String str2 = "";
            long j = this.s1;
            ArrayList arrayList = this.q1;
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = ep7.s1(this.a).j1(j);
                if (arrayList != null) {
                    tL_stories_report.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_stories_report.option = bArr;
                tL_messages_report = tL_stories_report;
            } else if (this.p1) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = ep7.s1(this.a).j1(j);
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
                tL_messages_report2.peer = ep7.s1(this.a).j1(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_report, new xv0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 17));
    }

    @Override
    public final void k0() {
        int i;
        Paint paint = this.l1;
        super.k0();
        try {
            int u0 = j6c.u0(j6c.b5, this.K0);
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
                s0(u0);
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        mr9 mr9Var;
        jt1 jt1Var = this.k1;
        if ((jt1Var.getCurrentView() instanceof nr9) && (mr9Var = ((nr9) jt1Var.getCurrentView()).n) != null) {
            cm.w1(mr9Var);
        }
        if (jt1Var.getCurrentPosition() > 0) {
            jt1Var.E(jt1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final boolean z() {
        View currentView = this.k1.getCurrentView();
        if (!(currentView instanceof nr9)) {
            return true;
        }
        return !((nr9) currentView).f.canScrollVertically(-1);
    }

    public or9(Context context, f6c f6cVar, long j, byte[] bArr) {
        this(true, context, f6cVar, j, false, false, null, bArr);
    }
}
