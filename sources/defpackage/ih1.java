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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
public final class ih1 implements View.OnClickListener {
    public final byte a = 1;
    public final l61 b;
    public final long c;
    public final TLRPC.User d;
    public final int e;
    public final vy0 f;
    public final boolean h;
    public final ewb n;
    public final Object r;
    public final Object s;
    public final Object w;

    public ih1(l61 l61Var, asb asbVar, li7 li7Var, long j, TLRPC.User user, String[] strArr, int i, vy0 vy0Var, boolean z, ewb ewbVar) {
        this.b = l61Var;
        this.r = asbVar;
        this.s = li7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = vy0Var;
        this.h = z;
        this.n = ewbVar;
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
                final l61 l61Var = this.b;
                if (!l61Var.R) {
                    l61Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = li7.s1(i).o1(starrefprogram.bot_id);
                    connectstarrefbot.peer = li7.s1(i).j1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final vy0 vy0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final ewb ewbVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            am.f3(new nh1(l61.this, tLObject, i, j, vy0Var, starrefprogram, j2, z, context, ewbVar, user, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                asb asbVar = (asb) obj3;
                qp8 qp8Var = asbVar.f;
                final li7 li7Var = (li7) obj2;
                String[] strArr = (String[]) obj;
                final l61 l61Var2 = this.b;
                if (!l61Var2.R) {
                    EditTextBoldCursor textView = qp8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        l61Var2.setLoading(true);
                        am.w1(qp8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = li7Var.j1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = li7.n1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        sc scVar = new sc((byte) 0);
                        final vy0 vy0Var2 = this.f;
                        final boolean z2 = this.h;
                        final ewb ewbVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, scVar, new qkc() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                vy0 vy0Var3 = vy0Var2;
                                if (updates != null) {
                                    long j4 = user2.id;
                                    TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank2 = tL_messages_editChatParticipantRank;
                                    String str = tL_messages_editChatParticipantRank2.rank;
                                    li7 li7Var2 = li7.this;
                                    li7Var2.E5(-j3, j4, str);
                                    li7Var2.Z3(updates, false);
                                    vy0Var3.dismiss();
                                    e S = LaunchActivity.S();
                                    if (!TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) && S != null) {
                                        m41 b0 = m41.b0(S);
                                        if (z2) {
                                            i2 = 2131743860;
                                        } else {
                                            i2 = 2131743859;
                                        }
                                        e41 I = b0.I(2131623990, jh6.M0(i2, null), tL_messages_editChatParticipantRank2.rank);
                                        i31 i31Var = I.e;
                                        if (i31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) i31Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) i31Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    zr8.u(vy0Var3.E, ewbVar2, tL_error, false);
                                    l61Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -asbVar.y;
                    asbVar.y = f;
                    am.D3(f, textView, null);
                    gy0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public ih1(l61 l61Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, vy0 vy0Var, long j, boolean z, Context context, ewb ewbVar, TLRPC.User user) {
        this.b = l61Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = vy0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = ewbVar;
        this.d = user;
    }
}
