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
public final class he9 extends my0 {
    public static final int v1 = 0;
    public final is1 l1;
    public final Paint m1;
    public int n1;
    public final boolean o1;
    public final boolean p1;
    public final boolean q1;
    public final ArrayList r1;
    public final byte[] s1;
    public final long t1;
    public de9 u1;

    public he9(boolean z, Context context, wqb wqbVar, long j, boolean z2, boolean z3, ArrayList arrayList, byte[] bArr) {
        super(1, wqbVar, context, true);
        Paint paint = new Paint(1);
        this.m1 = paint;
        this.o1 = z;
        this.r1 = arrayList;
        this.p1 = z2;
        this.q1 = z3;
        this.s1 = bArr;
        this.t1 = j;
        int i = brb.h5;
        paint.setColor(brb.v0(i, wqbVar));
        L(i);
        this.n1 = this.H0;
        this.Q0 = true;
        this.R0 = true;
        this.b = new ce9(this, context);
        is1 is1Var = new is1((byte) 7, context, this);
        this.l1 = is1Var;
        int i2 = this.u0;
        is1Var.setPadding(i2, 0, i2, 0);
        this.b.addView(is1Var, dve.e(-1, -1, 119));
        is1Var.setAdapter(new bo0((byte) 5, context, this));
        if (arrayList == null && bArr == null) {
            if (z) {
                J0(null);
            } else {
                K0(null);
            }
        }
    }

    public static void E0(int i, final Context context, final long j, final boolean z, final boolean z2, final ArrayList arrayList, final d41 d41Var, final wqb wqbVar, byte[] bArr, String str, final rfc rfcVar) {
        TLRPC.TL_messages_report tL_messages_report;
        if (context != null) {
            final boolean[] zArr = {false};
            String str2 = "";
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = ye7.t1(i).k1(j);
                tL_stories_report.id.addAll(arrayList);
                tL_stories_report.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_messages_report = tL_stories_report;
            } else if (z2) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = ye7.t1(i).k1(j);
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
                tL_messages_report2.peer = ye7.t1(i).k1(j);
                tL_messages_report2.id.addAll(arrayList);
                tL_messages_report2.option = bArr;
                if (!TextUtils.isEmpty(str)) {
                    str2 = str;
                }
                tL_messages_report2.message = str2;
                tL_messages_report = tL_messages_report2;
            }
            ConnectionsManager.getInstance(i).sendRequestTyped(tL_messages_report, new lc((byte) 0), new kfc() {
                @Override
                public final void a(Object obj, Object obj2) {
                    TLRPC.ReportResult reportResult = (TLRPC.ReportResult) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    boolean z3 = reportResult instanceof TLRPC.TL_reportResultChooseOption;
                    boolean[] zArr2 = zArr;
                    rfc rfcVar2 = rfcVar;
                    if (!z3 && !(reportResult instanceof TLRPC.TL_reportResultAddComment)) {
                        hm.d3(new wd9((byte) 1, rfcVar2, zArr2), 200L);
                        return;
                    }
                    he9 he9Var = new he9(false, context, wqbVar, j, z, z2, arrayList, null);
                    if (z3) {
                        he9Var.K0((TLRPC.TL_reportResultChooseOption) reportResult);
                    } else if (reportResult instanceof TLRPC.TL_reportResultAddComment) {
                        TLRPC.TL_reportResultAddComment tL_reportResultAddComment = (TLRPC.TL_reportResultAddComment) reportResult;
                        View[] viewPages = he9Var.l1.getViewPages();
                        View view = viewPages[0];
                        if (view instanceof ge9) {
                            ((ge9) view).a(0);
                            he9Var.b.post(new d29(viewPages, tL_reportResultAddComment, (byte) 13));
                        }
                        View view2 = viewPages[1];
                        if (view2 instanceof ge9) {
                            ((ge9) view2).a(1);
                        }
                    }
                    he9Var.u1 = new wn3(zArr2, rfcVar2, d41Var, (byte) 27);
                    he9Var.n(new wd9((byte) 0, rfcVar2, zArr2));
                    he9Var.show();
                }
            });
        }
    }

    public static void F0(int i, Context context, d41 d41Var, long j) {
        E0(i, context, j, false, false, new ArrayList(), d41Var, null, new byte[0], null, null);
    }

    public static void G0(long j, e eVar) {
        int currentAccount = eVar.getCurrentAccount();
        Context context = eVar.getContext();
        if (context == null) {
            return;
        }
        E0(currentAccount, context, j, false, false, new ArrayList(), null, null, new byte[0], null, null);
    }

    public static void H0(zv1 zv1Var, s67 s67Var) {
        int e1;
        int currentAccount = zv1Var.getCurrentAccount();
        Activity parentActivity = zv1Var.getParentActivity();
        if (parentActivity == null) {
            return;
        }
        if (s67.c3(s67Var.k)) {
            e1 = s67Var.P0();
        } else {
            e1 = s67Var.e1();
        }
        E0(currentAccount, parentActivity, s67.B0(s67Var.k), false, s67.c3(s67Var.k), new ArrayList(Collections.singleton(Integer.valueOf(e1))), d41.b0(zv1Var), zv1Var.getResourceProvider(), new byte[0], null, null);
    }

    public static void I0(zv1 zv1Var, s67 s67Var, wqb wqbVar) {
        if (zv1Var != null) {
            int currentAccount = zv1Var.getCurrentAccount();
            Activity parentActivity = zv1Var.getParentActivity();
            long a = zv1Var.a();
            if (parentActivity == null) {
                return;
            }
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            byte[] bArr = s67Var.R0;
            tL_messages_reportSponsoredMessage.random_id = bArr;
            tL_messages_reportSponsoredMessage.option = new byte[0];
            ConnectionsManager.getInstance(currentAccount).sendRequest(tL_messages_reportSponsoredMessage, new ys0(parentActivity, wqbVar, a, bArr, zv1Var, s67Var, currentAccount));
        }
    }

    @Override
    public final boolean D() {
        View currentView = this.l1.getCurrentView();
        if (!(currentView instanceof ge9)) {
            return true;
        }
        return !((ge9) currentView).f.canScrollVertically(-1);
    }

    public final void J0(TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption) {
        View[] viewPages = this.l1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ge9) {
            ((ge9) view).a(0);
            this.b.post(new d29(viewPages, tL_channels_sponsoredMessageReportResultChooseOption, (byte) 12));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ge9) {
            ((ge9) view2).a(1);
        }
    }

    public final void K0(TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption) {
        View[] viewPages = this.l1.getViewPages();
        View view = viewPages[0];
        if (view instanceof ge9) {
            ((ge9) view).a(0);
            this.b.post(new d29(viewPages, tL_reportResultChooseOption, (byte) 11));
        }
        View view2 = viewPages[1];
        if (view2 instanceof ge9) {
            ((ge9) view2).a(1);
        }
    }

    public final void L0(CharSequence charSequence, byte[] bArr, String str) {
        TLRPC.TL_messages_report tL_messages_report;
        if (this.o1) {
            TLRPC.TL_messages_reportSponsoredMessage tL_messages_reportSponsoredMessage = new TLRPC.TL_messages_reportSponsoredMessage();
            tL_messages_reportSponsoredMessage.random_id = this.s1;
            tL_messages_reportSponsoredMessage.option = bArr;
            tL_messages_report = tL_messages_reportSponsoredMessage;
        } else {
            boolean z = this.p1;
            String str2 = "";
            long j = this.t1;
            ArrayList arrayList = this.r1;
            if (z) {
                TL_stories.TL_stories_report tL_stories_report = new TL_stories.TL_stories_report();
                tL_stories_report.peer = ye7.t1(this.a).k1(j);
                if (arrayList != null) {
                    tL_stories_report.id.addAll(arrayList);
                }
                if (str != null) {
                    str2 = str;
                }
                tL_stories_report.message = str2;
                tL_stories_report.option = bArr;
                tL_messages_report = tL_stories_report;
            } else if (this.q1) {
                TL_ephemeral.TL_reportMessage tL_reportMessage = new TL_ephemeral.TL_reportMessage();
                tL_reportMessage.peer = ye7.t1(this.a).k1(j);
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
                tL_messages_report2.peer = ye7.t1(this.a).k1(j);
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
        ConnectionsManager.getInstance(this.a).sendRequest(tL_messages_report, new av0((Object) this, (Object) charSequence, (Object) bArr, str, (byte) 16));
    }

    @Override
    public final void onBackPressed() {
        fe9 fe9Var;
        is1 is1Var = this.l1;
        if ((is1Var.getCurrentView() instanceof ge9) && (fe9Var = ((ge9) is1Var.getCurrentView()).n) != null) {
            hm.t1(fe9Var);
        }
        if (is1Var.getCurrentPosition() > 0) {
            is1Var.F(is1Var.getCurrentPosition() - 1);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public final void q0() {
        int i;
        Paint paint = this.m1;
        super.q0();
        try {
            int v0 = brb.v0(brb.h5, this.J0);
            if (paint.getColor() != v0) {
                paint.setColor(v0);
                ViewGroup viewGroup = this.b;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            if (this.G0 < 0 && (i = this.H0) == this.n1 && v0 != i) {
                this.H0 = v0;
                this.n1 = v0;
                y0(v0);
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    public he9(Context context, wqb wqbVar, long j, byte[] bArr) {
        this(true, context, wqbVar, j, false, false, null, bArr);
    }
}
