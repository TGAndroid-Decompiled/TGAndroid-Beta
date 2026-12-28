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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class sh1 implements View.OnClickListener {
    public final byte a = 1;
    public final v61 b;
    public final long c;
    public final qzc d;
    public final int e;
    public final dz0 f;
    public final boolean h;
    public final wie n;
    public final Object r;
    public final Object s;
    public final Object w;

    public sh1(v61 v61Var, tee teeVar, gj7 gj7Var, long j, qzc qzcVar, String[] strArr, int i, dz0 dz0Var, boolean z, wie wieVar) {
        this.b = v61Var;
        this.r = teeVar;
        this.s = gj7Var;
        this.c = j;
        this.d = qzcVar;
        this.w = strArr;
        this.e = i;
        this.f = dz0Var;
        this.h = z;
        this.n = wieVar;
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
                final kqc kqcVar = (kqc) obj2;
                final Context context = (Context) obj;
                final v61 v61Var = this.b;
                if (!v61Var.U) {
                    v61Var.setLoading(true);
                    final long j = jArr[0];
                    ?? tLMethod = new TLMethod();
                    final int i = this.e;
                    tLMethod.bot = gj7.w1(i).s1(kqcVar.bot_id);
                    tLMethod.peer = gj7.w1(i).n1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final dz0 dz0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final wie wieVar = this.n;
                    final qzc qzcVar = this.d;
                    connectionsManager.sendRequest(tLMethod, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            nm.h3(new oh1(v61.this, tLObject, i, j, dz0Var, kqcVar, j2, z, context, wieVar, qzcVar, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                tee teeVar = (tee) obj3;
                lq8 lq8Var = teeVar.f;
                final gj7 gj7Var = (gj7) obj2;
                String[] strArr = (String[]) obj;
                final v61 v61Var2 = this.b;
                if (!v61Var2.U) {
                    EditTextBoldCursor textView = lq8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        v61Var2.setLoading(true);
                        nm.x1(lq8Var);
                        final ?? tLMethod2 = new TLMethod();
                        final long j3 = this.c;
                        tLMethod2.peer = gj7Var.n1(j3);
                        final qzc qzcVar2 = this.d;
                        tLMethod2.participant = gj7.q1(qzcVar2);
                        tLMethod2.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        lc lcVar = new lc((byte) 0);
                        final dz0 dz0Var2 = this.f;
                        final boolean z2 = this.h;
                        final wie wieVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tLMethod2, lcVar, new w7f() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                ezc ezcVar = (ezc) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                dz0 dz0Var3 = dz0Var2;
                                if (ezcVar != null) {
                                    long j4 = qzcVar2.id;
                                    wwd wwdVar = tLMethod2;
                                    String str = wwdVar.rank;
                                    gj7 gj7Var2 = gj7.this;
                                    gj7Var2.K5(-j3, j4, str);
                                    gj7Var2.f4(ezcVar, false);
                                    dz0Var3.dismiss();
                                    e T = LaunchActivity.T();
                                    if (!TextUtils.isEmpty(wwdVar.rank) && T != null) {
                                        u41 b0 = u41.b0(T);
                                        if (z2) {
                                            i2 = 2131743737;
                                        } else {
                                            i2 = 2131743736;
                                        }
                                        n41 I = b0.I(2131623990, ki6.M0(i2, null), wwdVar.rank);
                                        s31 s31Var = I.e;
                                        if (s31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) s31Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) s31Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    vs8.v(dz0Var3.H, wieVar2, tL_error, false);
                                    v61Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -teeVar.y;
                    teeVar.y = f;
                    nm.F3(f, textView, null);
                    oy0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public sh1(v61 v61Var, long[] jArr, int i, kqc kqcVar, dz0 dz0Var, long j, boolean z, Context context, wie wieVar, qzc qzcVar) {
        this.b = v61Var;
        this.r = jArr;
        this.e = i;
        this.s = kqcVar;
        this.f = dz0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = wieVar;
        this.d = qzcVar;
    }
}
