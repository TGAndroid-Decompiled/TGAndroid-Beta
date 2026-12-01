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
public final class fg9 extends yx0 {
    public static final int r1 = 0;
    public final vr1 h1;
    public final Paint i1;
    public int j1;
    public final boolean k1;
    public final boolean l1;
    public final boolean m1;
    public final ArrayList n1;
    public final byte[] o1;
    public final long p1;
    public ag9 q1;

    public fg9(boolean z, Context context, vsb vsbVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, vsbVar, context, true);
        Paint paint = new Paint(1);
        this.i1 = paint;
        this.k1 = z;
        this.n1 = arrayList;
        this.l1 = z2;
        this.m1 = z3;
        this.o1 = bArr;
        this.p1 = j;
        int i = zsb.h5;
        paint.setColor(zsb.v0(i, vsbVar));
        I(i);
        this.j1 = this.F0;
        this.O0 = true;
        this.P0 = true;
        this.b = new zf9(this, context);
        vr1 vr1Var = new vr1((byte) 7, context, this);
        this.h1 = vr1Var;
        int i2 = this.s0;
        vr1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(vr1Var, rxe.e(-1, -1, 119));
        vr1Var.setAdapter(new mn0((byte) 5, context, this));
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

    public static void B0(ov1 ov1Var, z77 z77Var) {
        int e1;
        int currentAccount = ov1Var.getCurrentAccount();
        Activity parentActivity = ov1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (z77.c3(z77Var.k)) {
            e1 = z77Var.P0();
        } else {
            e1 = z77Var.e1();
        }
        y0(currentAccount, parentActivity, z77.B0(z77Var.k), false, z77.c3(z77Var.k), new ArrayList(Collections.singleton(Integer.valueOf(e1))), p31.b0(ov1Var), ov1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void C0(ov1 ov1Var, z77 z77Var, vsb vsbVar) {
        if (ov1Var != null) {
            int currentAccount = ov1Var.getCurrentAccount();
            Activity parentActivity = ov1Var.getParentActivity();
            long a = ov1Var.a();
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = z77Var.R0;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new js0(parentActivity, vsbVar, a, bArr, ov1Var, z77Var, currentAccount));
        }
    }

    public static void y0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final p31 p31Var, final vsb vsbVar, byte[] bArr, String str, final phc phcVar) {
        TLRPC.TL_messages_report tL_messages_report;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = fg7.s1(i).j1(j);
                tL_stories_report.id.addAll(arrayList);
                tL_stories_report.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_messages_report = tL_stories_report;
            } else if (z2) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = fg7.s1(i).j1(j);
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
                tL_messages_report2.peer = fg7.s1(i).j1(j);
                tL_messages_report2.id.addAll(arrayList);
                tL_messages_report2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_messages_report2.message = str2;
                tL_messages_report = tL_messages_report2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_report, new hc((byte) 0), new ihc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TLRPC.ReportResult reportResult = (TLRPC.ReportResult) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = reportResult instanceof TLRPC.TL_reportResultChooseOption;
                    boolean[] zArr2 = zArr;
                    phc phcVar2 = phcVar;
                    if (!z3 && !(reportResult instanceof TLRPC.TL_reportResultAddComment)) {
                        gl.e3(new tf9((byte) 1, phcVar2, zArr2), 200L);
                        return;
                    }
                    fg9 fg9Var = new fg9(false, context, vsbVar, j, z, z2, arrayList, null);
                    if (z3) {
                        fg9Var.E0((TLRPC.TL_reportResultChooseOption) reportResult);
                    } else if (reportResult instanceof TLRPC.TL_reportResultAddComment) {
                        TLRPC.TL_reportResultAddComment tL_reportResultAddComment = (TLRPC.TL_reportResultAddComment) reportResult;
                        View[] viewPages = fg9Var.h1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof eg9) {
                            ((eg9) view).a(0);
                            fg9Var.b.post(new c49(viewPages, tL_reportResultAddComment, (byte) 16));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof eg9) {
                            ((eg9) view2).a(1);
                        }
                    }
                    fg9Var.q1 = new un3(zArr2, phcVar2, p31Var, (byte) 27);
                    fg9Var.n(new tf9((byte) 0, phcVar2, zArr2));
                    fg9Var.show();
                }
            });
        }
    }

    public static void z0(int i, Context context, p31 p31Var, long j) {
        y0(i, context, j, false, false, new ArrayList(), p31Var, null, new byte[0], null, null);
    }

    @Override
    public final boolean A() {
        View currentView = this.h1.getCurrentView();
        if (!(currentView instanceof eg9)) {
            return true;
        }
        return !((eg9) currentView).f.canScrollVertically(-1);
    }

    public final void D0(TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption) {
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof eg9) {
            ((eg9) view).a(0);
            this.b.post(new c49(viewPages, tL_channels_sponsoredMessageReportResultChooseOption, (byte) 15));
        }
        View view2 = viewPages[1];
        if (view2 instanceof eg9) {
            ((eg9) view2).a(1);
        }
    }

    public final void E0(TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption) {
        View[] viewPages = this.h1.getViewPages();
        View view = viewPages[0];
        if (view instanceof eg9) {
            ((eg9) view).a(0);
            this.b.post(new c49(viewPages, tL_reportResultChooseOption, (byte) 14));
        }
        View view2 = viewPages[1];
        if (view2 instanceof eg9) {
            ((eg9) view2).a(1);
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
                tL_stories_report.peer = fg7.s1(this.a).j1(j);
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
                tL_reportMessage.peer = fg7.s1(this.a).j1(j);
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
                tL_messages_report2.peer = fg7.s1(this.a).j1(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_report, new mu0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 16));
    }

    @Override
    public final void l0() {
        int i;
        Paint paint = this.i1;
        super.l0();
        try {
            int v0 = zsb.v0(zsb.h5, this.H0);
            if (paint.getColor() != v0) {
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.E0 < 0 && (i = this.F0) == this.j1 && v0 != i) {
                this.F0 = v0;
                this.j1 = v0;
                t0(v0);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void onBackPressed() {
        dg9 dg9Var;
        vr1 vr1Var = this.h1;
        if ((vr1Var.getCurrentView() instanceof eg9) && (dg9Var = ((eg9) vr1Var.getCurrentView()).n) != null) {
            gl.u1(dg9Var);
        }
        if (vr1Var.getCurrentPosition() > 0) {
            vr1Var.E(vr1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    public fg9(Context context, vsb vsbVar, long j, byte[] bArr) {
        this(true, context, vsbVar, j, false, false, null, bArr);
    }
}
