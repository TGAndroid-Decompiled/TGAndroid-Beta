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
public final class ih1 implements View.OnClickListener {
    public final byte a = 1;
    public final l61 b;
    public final long c;
    public final TLRPC.User d;
    public final int e;
    public final ry0 f;
    public final boolean h;
    public final k0c n;
    public final Object r;
    public final Object s;
    public final Object w;

    public ih1(l61 l61Var, gwb gwbVar, pk7 pk7Var, long j, TLRPC.User user, String[] strArr, int i, ry0 ry0Var, boolean z, k0c k0cVar) {
        this.b = l61Var;
        this.r = gwbVar;
        this.s = pk7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = ry0Var;
        this.h = z;
        this.n = k0cVar;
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
                    TLMethod_payments_connectStarRefBot tLMethod_payments_connectStarRefBot = new TLMethod_payments_connectStarRefBot();
                    final int i = this.e;
                    tLMethod_payments_connectStarRefBot.bot = pk7.u1(i).q1(starrefprogram.bot_id);
                    tLMethod_payments_connectStarRefBot.peer = pk7.u1(i).l1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final ry0 ry0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final k0c k0cVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(tLMethod_payments_connectStarRefBot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            bm.g3(new nh1(l61.this, tLObject, i, j, ry0Var, starrefprogram, j2, z, context, k0cVar, user, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                gwb gwbVar = (gwb) obj3;
                ms8 ms8Var = gwbVar.f;
                final pk7 pk7Var = (pk7) obj2;
                String[] strArr = (String[]) obj;
                final l61 l61Var2 = this.b;
                if (!l61Var2.R) {
                    EditTextBoldCursor textView = ms8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        l61Var2.setLoading(true);
                        bm.x1(ms8Var);
                        final TLMethod_messages_editChatParticipantRank tLMethod_messages_editChatParticipantRank = new TLMethod_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tLMethod_messages_editChatParticipantRank.peer = pk7Var.l1(j3);
                        final TLRPC.User user2 = this.d;
                        tLMethod_messages_editChatParticipantRank.participant = pk7.p1(user2);
                        tLMethod_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        tc tcVar = new tc((byte) 0);
                        final ry0 ry0Var2 = this.f;
                        final boolean z2 = this.h;
                        final k0c k0cVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tLMethod_messages_editChatParticipantRank, tcVar, new vpc() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                ry0 ry0Var3 = ry0Var2;
                                if (updates != null) {
                                    long j4 = user2.id;
                                    TLMethod_messages_editChatParticipantRank tLMethod_messages_editChatParticipantRank2 = tLMethod_messages_editChatParticipantRank;
                                    String str = tLMethod_messages_editChatParticipantRank2.rank;
                                    pk7 pk7Var2 = pk7.this;
                                    pk7Var2.G5(-j3, j4, str);
                                    pk7Var2.b4(updates, false);
                                    ry0Var3.dismiss();
                                    e T = LaunchActivity.T();
                                    if (!TextUtils.isEmpty(tLMethod_messages_editChatParticipantRank2.rank) && T != null) {
                                        j41 b0 = j41.b0(T);
                                        if (z2) {
                                            i2 = 2131743765;
                                        } else {
                                            i2 = 2131743764;
                                        }
                                        b41 I = b0.I(2131623990, wi6.M0(i2, null), tLMethod_messages_editChatParticipantRank2.rank);
                                        f31 f31Var = I.e;
                                        if (f31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) f31Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) f31Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    vu8.v(ry0Var3.E, k0cVar2, tL_error, false);
                                    l61Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -gwbVar.y;
                    gwbVar.y = f;
                    bm.E3(f, textView, null);
                    cy0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public ih1(l61 l61Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, ry0 ry0Var, long j, boolean z, Context context, k0c k0cVar, TLRPC.User user) {
        this.b = l61Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = ry0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = k0cVar;
        this.d = user;
    }
}
