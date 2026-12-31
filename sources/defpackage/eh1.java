package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class eh1 implements View.OnClickListener {
    public final byte a = 1;
    public final k61 b;
    public final long c;
    public final s8d d;
    public final int e;
    public final sy0 f;
    public final boolean h;
    public final wue n;
    public final Object r;
    public final Object s;
    public final Object w;

    public eh1(k61 k61Var, sqe sqeVar, gg7 gg7Var, long j, s8d s8dVar, String[] strArr, int i, sy0 sy0Var, boolean z, wue wueVar) {
        this.b = k61Var;
        this.r = sqeVar;
        this.s = gg7Var;
        this.c = j;
        this.d = s8dVar;
        this.w = strArr;
        this.e = i;
        this.f = sy0Var;
        this.h = z;
        this.n = wueVar;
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
                final wxc wxcVar = (wxc) obj2;
                final Context context = (Context) obj;
                final k61 k61Var = this.b;
                if (!k61Var.U) {
                    k61Var.setLoading(true);
                    final long j = jArr[0];
                    ?? tLMethod = new TLMethod();
                    final int i = this.e;
                    tLMethod.bot = gg7.w1(i).s1(wxcVar.bot_id);
                    tLMethod.peer = gg7.w1(i).n1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final sy0 sy0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final wue wueVar = this.n;
                    final s8d s8dVar = this.d;
                    connectionsManager.sendRequest(tLMethod, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, jxb jxbVar) {
                            pm.h3(new ah1(k61.this, tLObject, i, j, sy0Var, wxcVar, j2, z, context, wueVar, s8dVar, jxbVar));
                        }
                    });
                    return;
                }
                return;
            default:
                sqe sqeVar = (sqe) obj3;
                in8 in8Var = sqeVar.f;
                final gg7 gg7Var = (gg7) obj2;
                String[] strArr = (String[]) obj;
                final k61 k61Var2 = this.b;
                if (!k61Var2.U) {
                    EditTextBoldCursor textView = in8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        k61Var2.setLoading(true);
                        pm.x1(in8Var);
                        final ?? tLMethod2 = new TLMethod();
                        final long j3 = this.c;
                        tLMethod2.peer = gg7Var.n1(j3);
                        final s8d s8dVar2 = this.d;
                        tLMethod2.participant = gg7.q1(s8dVar2);
                        tLMethod2.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        mc mcVar = new mc((byte) 0);
                        final sy0 sy0Var2 = this.f;
                        final boolean z2 = this.h;
                        final wue wueVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tLMethod2, mcVar, new rjf() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                g8d g8dVar = (g8d) obj4;
                                jxb jxbVar = (jxb) obj5;
                                sy0 sy0Var3 = sy0Var2;
                                if (g8dVar != null) {
                                    long j4 = s8dVar2.id;
                                    s8e s8eVar = tLMethod2;
                                    String str = s8eVar.rank;
                                    gg7 gg7Var2 = gg7.this;
                                    gg7Var2.I5(-j3, j4, str);
                                    gg7Var2.d4(g8dVar, false);
                                    sy0Var3.dismiss();
                                    e T = LaunchActivity.T();
                                    if (!TextUtils.isEmpty(s8eVar.rank) && T != null) {
                                        j41 b0 = j41.b0(T);
                                        if (z2) {
                                            i2 = 2131743701;
                                        } else {
                                            i2 = 2131743700;
                                        }
                                        c41 I = b0.I(2131623990, rf6.M0(i2, null), s8eVar.rank);
                                        h31 h31Var = I.e;
                                        if (h31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) h31Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) h31Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (jxbVar != null) {
                                    qp8.v(sy0Var3.H, wueVar2, jxbVar, false);
                                    k61Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -sqeVar.y;
                    sqeVar.y = f;
                    pm.F3(f, textView, null);
                    dy0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public eh1(k61 k61Var, long[] jArr, int i, wxc wxcVar, sy0 sy0Var, long j, boolean z, Context context, wue wueVar, s8d s8dVar) {
        this.b = k61Var;
        this.r = jArr;
        this.e = i;
        this.s = wxcVar;
        this.f = sy0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = wueVar;
        this.d = s8dVar;
    }
}
