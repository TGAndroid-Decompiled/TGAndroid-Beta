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
public final class fi1 implements View.OnClickListener {
    public final byte a = 1;
    public final f71 b;
    public final long c;
    public final TLRPC.User d;
    public final int e;
    public final jz0 f;
    public final boolean h;
    public final f6c n;
    public final Object r;
    public final Object s;
    public final Object w;

    public fi1(f71 f71Var, a2c a2cVar, ep7 ep7Var, long j, TLRPC.User user, String[] strArr, int i, jz0 jz0Var, boolean z, f6c f6cVar) {
        this.b = f71Var;
        this.r = a2cVar;
        this.s = ep7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = jz0Var;
        this.h = z;
        this.n = f6cVar;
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
                final f71 f71Var = this.b;
                if (!f71Var.U) {
                    f71Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = ep7.s1(i).o1(starrefprogram.bot_id);
                    connectstarrefbot.peer = ep7.s1(i).j1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final jz0 jz0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final f6c f6cVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            cm.f3(new ki1(f71.this, tLObject, i, j, jz0Var, starrefprogram, j2, z, context, f6cVar, user, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                a2c a2cVar = (a2c) obj3;
                nx8 nx8Var = a2cVar.f;
                final ep7 ep7Var = (ep7) obj2;
                String[] strArr = (String[]) obj;
                final f71 f71Var2 = this.b;
                if (!f71Var2.U) {
                    EditTextBoldCursor textView = nx8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        f71Var2.setLoading(true);
                        cm.w1(nx8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = ep7Var.j1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = ep7.n1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        tc tcVar = new tc((byte) 0);
                        final jz0 jz0Var2 = this.f;
                        final boolean z2 = this.h;
                        final f6c f6cVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, tcVar, new rvc() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                jz0 jz0Var3 = jz0Var2;
                                if (updates != null) {
                                    long j4 = user2.id;
                                    TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank2 = tL_messages_editChatParticipantRank;
                                    String str = tL_messages_editChatParticipantRank2.rank;
                                    ep7 ep7Var2 = ep7.this;
                                    ep7Var2.E5(-j3, j4, str);
                                    ep7Var2.Z3(updates, false);
                                    jz0Var3.dismiss();
                                    e S = LaunchActivity.S();
                                    if (!TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) && S != null) {
                                        d51 b0 = d51.b0(S);
                                        if (z2) {
                                            i2 = 2131743808;
                                        } else {
                                            i2 = 2131743807;
                                        }
                                        w41 I = b0.I(2131623990, on6.M0(i2, null), tL_messages_editChatParticipantRank2.rank);
                                        a41 a41Var = I.e;
                                        if (a41Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) a41Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) a41Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    wz8.v(jz0Var3.H, f6cVar2, tL_error, false);
                                    f71Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -a2cVar.y;
                    a2cVar.y = f;
                    cm.D3(f, textView, null);
                    uy0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public fi1(f71 f71Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, jz0 jz0Var, long j, boolean z, Context context, f6c f6cVar, TLRPC.User user) {
        this.b = f71Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = jz0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = f6cVar;
        this.d = user;
    }
}
