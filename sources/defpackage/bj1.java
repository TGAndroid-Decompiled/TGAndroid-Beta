package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tlgen.TLMethod_messages_editChatParticipantRank;
import org.telegram.tlgen.TLMethod_payments_connectStarRefBot;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class bj1 implements View.OnClickListener {
    public final byte a = 1;
    public final d81 b;
    public final long c;
    public final TLRPC.User d;
    public final int e;
    public final h01 f;
    public final boolean h;
    public final z6c n;
    public final Object r;
    public final Object s;
    public final Object w;

    public bj1(d81 d81Var, v2c v2cVar, cq7 cq7Var, long j, TLRPC.User user, String[] strArr, int i, h01 h01Var, boolean z, z6c z6cVar) {
        this.b = d81Var;
        this.r = v2cVar;
        this.s = cq7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = h01Var;
        this.h = z;
        this.n = z6cVar;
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
                final d81 d81Var = this.b;
                if (!d81Var.U) {
                    d81Var.setLoading(true);
                    final long j = jArr[0];
                    TLMethod_payments_connectStarRefBot tLMethod_payments_connectStarRefBot = new TLMethod_payments_connectStarRefBot();
                    final int i = this.e;
                    tLMethod_payments_connectStarRefBot.bot = cq7.w1(i).s1(starrefprogram.bot_id);
                    tLMethod_payments_connectStarRefBot.peer = cq7.w1(i).n1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final h01 h01Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final z6c z6cVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(tLMethod_payments_connectStarRefBot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            cn.g3(new gj1(d81.this, tLObject, i, j, h01Var, starrefprogram, j2, z, context, z6cVar, user, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                v2c v2cVar = (v2c) obj3;
                ay8 ay8Var = v2cVar.f;
                final cq7 cq7Var = (cq7) obj2;
                String[] strArr = (String[]) obj;
                final d81 d81Var2 = this.b;
                if (!d81Var2.U) {
                    EditTextBoldCursor textView = ay8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        d81Var2.setLoading(true);
                        cn.x1(ay8Var);
                        final TLMethod_messages_editChatParticipantRank tLMethod_messages_editChatParticipantRank = new TLMethod_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tLMethod_messages_editChatParticipantRank.peer = cq7Var.n1(j3);
                        final TLRPC.User user2 = this.d;
                        tLMethod_messages_editChatParticipantRank.participant = cq7.r1(user2);
                        tLMethod_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        oc ocVar = new oc((byte) 0);
                        final h01 h01Var2 = this.f;
                        final boolean z2 = this.h;
                        final z6c z6cVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tLMethod_messages_editChatParticipantRank, ocVar, new vwc() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                h01 h01Var3 = h01Var2;
                                if (updates != null) {
                                    long j4 = user2.id;
                                    TLMethod_messages_editChatParticipantRank tLMethod_messages_editChatParticipantRank2 = tLMethod_messages_editChatParticipantRank;
                                    String str = tLMethod_messages_editChatParticipantRank2.rank;
                                    cq7 cq7Var2 = cq7.this;
                                    cq7Var2.J5(-j3, j4, str);
                                    cq7Var2.e4(updates, false);
                                    h01Var3.dismiss();
                                    e T = LaunchActivity.T();
                                    if (!TextUtils.isEmpty(tLMethod_messages_editChatParticipantRank2.rank) && T != null) {
                                        b61 b0 = b61.b0(T);
                                        if (z2) {
                                            i2 = 2131743737;
                                        } else {
                                            i2 = 2131743736;
                                        }
                                        u51 I = b0.I(2131623990, uo6.M0(i2, null), tLMethod_messages_editChatParticipantRank2.rank);
                                        y41 y41Var = I.e;
                                        if (y41Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) y41Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) y41Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    k09.v(h01Var3.H, z6cVar2, tL_error, false);
                                    d81Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -v2cVar.y;
                    v2cVar.y = f;
                    cn.E3(f, textView, null);
                    sz0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public bj1(d81 d81Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, h01 h01Var, long j, boolean z, Context context, z6c z6cVar, TLRPC.User user) {
        this.b = d81Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = h01Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = z6cVar;
        this.d = user;
    }
}
