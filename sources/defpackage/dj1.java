package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class dj1 implements View.OnClickListener {
    public final byte a = 1;
    public final z71 b;
    public final long c;
    public final TLRPC.User d;
    public final int e;
    public final d01 f;
    public final boolean h;
    public final krd n;
    public final Object r;
    public final Object s;
    public final Object w;

    public dj1(z71 z71Var, gnd gndVar, kq7 kq7Var, long j, TLRPC.User user, String[] strArr, int i, d01 d01Var, boolean z, krd krdVar) {
        this.b = z71Var;
        this.r = gndVar;
        this.s = kq7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = d01Var;
        this.h = z;
        this.n = krdVar;
    }

    @Override
    public final void onClick(View view) {
        byte b = this.a;
        Object obj = this.w;
        Object obj2 = this.s;
        Object obj3 = this.r;
        switch (b) {
            case 0:
                long[] jArr = (long[]) obj3;
                final TL_payments.starRefProgram starrefprogram = (TL_payments.starRefProgram) obj2;
                final Context context = (Context) obj;
                final z71 z71Var = this.b;
                if (!z71Var.U) {
                    z71Var.setLoading(true);
                    final long j = jArr[0];
                    ?? tLMethod = new TLMethod();
                    final int i = this.e;
                    tLMethod.bot = kq7.w1(i).s1(starrefprogram.bot_id);
                    tLMethod.peer = kq7.w1(i).n1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final d01 d01Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final krd krdVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(tLMethod, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            an.h3(new bj1(z71.this, tLObject, i, j, d01Var, starrefprogram, j2, z, context, krdVar, user, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                gnd gndVar = (gnd) obj3;
                vy8 vy8Var = gndVar.f;
                final kq7 kq7Var = (kq7) obj2;
                String[] strArr = (String[]) obj;
                final z71 z71Var2 = this.b;
                if (!z71Var2.U) {
                    EditTextBoldCursor textView = vy8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        z71Var2.setLoading(true);
                        an.x1(vy8Var);
                        final ?? tLMethod2 = new TLMethod();
                        final long j3 = this.c;
                        tLMethod2.peer = kq7Var.n1(j3);
                        final TLRPC.User user2 = this.d;
                        tLMethod2.participant = kq7.r1(user2);
                        tLMethod2.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        oc ocVar = new oc((byte) 0);
                        final d01 d01Var2 = this.f;
                        final boolean z2 = this.h;
                        final krd krdVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tLMethod2, ocVar, new jhe() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                d01 d01Var3 = d01Var2;
                                if (updates != null) {
                                    long j4 = user2.id;
                                    u4d u4dVar = tLMethod2;
                                    String str = u4dVar.rank;
                                    kq7 kq7Var2 = kq7.this;
                                    kq7Var2.K5(-j3, j4, str);
                                    kq7Var2.f4(updates, false);
                                    d01Var3.dismiss();
                                    e T = LaunchActivity.T();
                                    if (!TextUtils.isEmpty(u4dVar.rank) && T != null) {
                                        x51 b0 = x51.b0(T);
                                        if (z2) {
                                            i2 = 2131743737;
                                        } else {
                                            i2 = 2131743736;
                                        }
                                        q51 I = b0.I(2131623990, qo6.M0(i2, null), u4dVar.rank);
                                        u41 u41Var = I.e;
                                        if (u41Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) u41Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) u41Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    g19.v(d01Var3.H, krdVar2, tL_error, false);
                                    z71Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -gndVar.y;
                    gndVar.y = f;
                    an.F3(f, textView, null);
                    oz0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public dj1(z71 z71Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, d01 d01Var, long j, boolean z, Context context, krd krdVar, TLRPC.User user) {
        this.b = z71Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = d01Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = krdVar;
        this.d = user;
    }
}
