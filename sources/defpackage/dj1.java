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
public final class dj1 implements View.OnClickListener {
    public final byte a = 1;
    public final f81 b;
    public final long c;
    public final TLRPC.User d;
    public final int e;
    public final i01 f;
    public final boolean h;
    public final h8c n;
    public final Object r;
    public final Object s;
    public final Object w;

    public dj1(f81 f81Var, b4c b4cVar, pq7 pq7Var, long j, TLRPC.User user, String[] strArr, int i, i01 i01Var, boolean z, h8c h8cVar) {
        this.b = f81Var;
        this.r = b4cVar;
        this.s = pq7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = i01Var;
        this.h = z;
        this.n = h8cVar;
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
                final f81 f81Var = this.b;
                if (!f81Var.U) {
                    f81Var.setLoading(true);
                    final long j = jArr[0];
                    TLMethod_payments_connectStarRefBot tLMethod_payments_connectStarRefBot = new TLMethod_payments_connectStarRefBot();
                    final int i = this.e;
                    tLMethod_payments_connectStarRefBot.bot = pq7.v1(i).r1(starrefprogram.bot_id);
                    tLMethod_payments_connectStarRefBot.peer = pq7.v1(i).m1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final i01 i01Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final h8c h8cVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(tLMethod_payments_connectStarRefBot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            cn.g3(new ij1(f81.this, tLObject, i, j, i01Var, starrefprogram, j2, z, context, h8cVar, user, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                b4c b4cVar = (b4c) obj3;
                az8 az8Var = b4cVar.f;
                final pq7 pq7Var = (pq7) obj2;
                String[] strArr = (String[]) obj;
                final f81 f81Var2 = this.b;
                if (!f81Var2.U) {
                    EditTextBoldCursor textView = az8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        f81Var2.setLoading(true);
                        cn.x1(az8Var);
                        final TLMethod_messages_editChatParticipantRank tLMethod_messages_editChatParticipantRank = new TLMethod_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tLMethod_messages_editChatParticipantRank.peer = pq7Var.m1(j3);
                        final TLRPC.User user2 = this.d;
                        tLMethod_messages_editChatParticipantRank.participant = pq7.q1(user2);
                        tLMethod_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        oc ocVar = new oc((byte) 0);
                        final i01 i01Var2 = this.f;
                        final boolean z2 = this.h;
                        final h8c h8cVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tLMethod_messages_editChatParticipantRank, ocVar, new dyc() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                i01 i01Var3 = i01Var2;
                                if (updates != null) {
                                    long j4 = user2.id;
                                    TLMethod_messages_editChatParticipantRank tLMethod_messages_editChatParticipantRank2 = tLMethod_messages_editChatParticipantRank;
                                    String str = tLMethod_messages_editChatParticipantRank2.rank;
                                    pq7 pq7Var2 = pq7.this;
                                    pq7Var2.I5(-j3, j4, str);
                                    pq7Var2.d4(updates, false);
                                    i01Var3.dismiss();
                                    e T = LaunchActivity.T();
                                    if (!TextUtils.isEmpty(tLMethod_messages_editChatParticipantRank2.rank) && T != null) {
                                        d61 b0 = d61.b0(T);
                                        if (z2) {
                                            i2 = 2131743734;
                                        } else {
                                            i2 = 2131743733;
                                        }
                                        w51 I = b0.I(2131623990, xo6.M0(i2, null), tLMethod_messages_editChatParticipantRank2.rank);
                                        a51 a51Var = I.e;
                                        if (a51Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) a51Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) a51Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    j19.v(i01Var3.H, h8cVar2, tL_error, false);
                                    f81Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -b4cVar.y;
                    b4cVar.y = f;
                    cn.E3(f, textView, null);
                    tz0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public dj1(f81 f81Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, i01 i01Var, long j, boolean z, Context context, h8c h8cVar, TLRPC.User user) {
        this.b = f81Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = i01Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = h8cVar;
        this.d = user;
    }
}
