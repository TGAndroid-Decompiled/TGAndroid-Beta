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
public final class th1 implements View.OnClickListener {
    public final byte a = 1;
    public final w61 b;
    public final long c;
    public final k2d d;
    public final int e;
    public final dz0 f;
    public final boolean h;
    public final ule n;
    public final Object r;
    public final Object s;
    public final Object w;

    public th1(w61 w61Var, phe pheVar, mk7 mk7Var, long j, k2d k2dVar, String[] strArr, int i, dz0 dz0Var, boolean z, ule uleVar) {
        this.b = w61Var;
        this.r = pheVar;
        this.s = mk7Var;
        this.c = j;
        this.d = k2dVar;
        this.w = strArr;
        this.e = i;
        this.f = dz0Var;
        this.h = z;
        this.n = uleVar;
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
                final ctc ctcVar = (ctc) obj2;
                final Context context = (Context) obj;
                final w61 w61Var = this.b;
                if (!w61Var.U) {
                    w61Var.setLoading(true);
                    final long j = jArr[0];
                    ?? tLMethod = new TLMethod();
                    final int i = this.e;
                    tLMethod.bot = mk7.w1(i).s1(ctcVar.bot_id);
                    tLMethod.peer = mk7.w1(i).n1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final dz0 dz0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final ule uleVar = this.n;
                    final k2d k2dVar = this.d;
                    connectionsManager.sendRequest(tLMethod, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            nm.h3(new ph1(w61.this, tLObject, i, j, dz0Var, ctcVar, j2, z, context, uleVar, k2dVar, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                phe pheVar = (phe) obj3;
                ds8 ds8Var = pheVar.f;
                final mk7 mk7Var = (mk7) obj2;
                String[] strArr = (String[]) obj;
                final w61 w61Var2 = this.b;
                if (!w61Var2.U) {
                    EditTextBoldCursor textView = ds8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        w61Var2.setLoading(true);
                        nm.x1(ds8Var);
                        final ?? tLMethod2 = new TLMethod();
                        final long j3 = this.c;
                        tLMethod2.peer = mk7Var.n1(j3);
                        final k2d k2dVar2 = this.d;
                        tLMethod2.participant = mk7.q1(k2dVar2);
                        tLMethod2.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        lc lcVar = new lc((byte) 0);
                        final dz0 dz0Var2 = this.f;
                        final boolean z2 = this.h;
                        final ule uleVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tLMethod2, lcVar, new nbf() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                y1d y1dVar = (y1d) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                dz0 dz0Var3 = dz0Var2;
                                if (y1dVar != null) {
                                    long j4 = k2dVar2.id;
                                    rzd rzdVar = tLMethod2;
                                    String str = rzdVar.rank;
                                    mk7 mk7Var2 = mk7.this;
                                    mk7Var2.I5(-j3, j4, str);
                                    mk7Var2.d4(y1dVar, false);
                                    dz0Var3.dismiss();
                                    e T = LaunchActivity.T();
                                    if (!TextUtils.isEmpty(rzdVar.rank) && T != null) {
                                        v41 b0 = v41.b0(T);
                                        if (z2) {
                                            i2 = 2131743703;
                                        } else {
                                            i2 = 2131743702;
                                        }
                                        o41 I = b0.I(2131623990, fj6.M0(i2, null), rzdVar.rank);
                                        t31 t31Var = I.e;
                                        if (t31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) t31Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) t31Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    nu8.v(dz0Var3.H, uleVar2, tL_error, false);
                                    w61Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -pheVar.y;
                    pheVar.y = f;
                    nm.F3(f, textView, null);
                    oy0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public th1(w61 w61Var, long[] jArr, int i, ctc ctcVar, dz0 dz0Var, long j, boolean z, Context context, ule uleVar, k2d k2dVar) {
        this.b = w61Var;
        this.r = jArr;
        this.e = i;
        this.s = ctcVar;
        this.f = dz0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = uleVar;
        this.d = k2dVar;
    }
}
