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
public final class lh1 implements View.OnClickListener {
    public final byte a = 1;
    public final o61 b;
    public final long c;
    public final TLRPC.User d;
    public final int e;
    public final vy0 f;
    public final boolean h;
    public final ayb n;
    public final Object r;
    public final Object s;
    public final Object w;

    public lh1(o61 o61Var, wtb wtbVar, mj7 mj7Var, long j, TLRPC.User user, String[] strArr, int i, vy0 vy0Var, boolean z, ayb aybVar) {
        this.b = o61Var;
        this.r = wtbVar;
        this.s = mj7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = vy0Var;
        this.h = z;
        this.n = aybVar;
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
                final o61 o61Var = this.b;
                if (!o61Var.R) {
                    o61Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = mj7.s1(i).o1(starrefprogram.bot_id);
                    connectstarrefbot.peer = mj7.s1(i).j1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final vy0 vy0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final ayb aybVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            bm.f3(new qh1(o61.this, tLObject, i, j, vy0Var, starrefprogram, j2, z, context, aybVar, user, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                wtb wtbVar = (wtb) obj3;
                uq8 uq8Var = wtbVar.f;
                final mj7 mj7Var = (mj7) obj2;
                String[] strArr = (String[]) obj;
                final o61 o61Var2 = this.b;
                if (!o61Var2.R) {
                    EditTextBoldCursor textView = uq8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        o61Var2.setLoading(true);
                        bm.w1(uq8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = mj7Var.j1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = mj7.n1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        tc tcVar = new tc((byte) 0);
                        final vy0 vy0Var2 = this.f;
                        final boolean z2 = this.h;
                        final ayb aybVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, tcVar, new smc() {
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
                                    mj7 mj7Var2 = mj7.this;
                                    mj7Var2.E5(-j3, j4, str);
                                    mj7Var2.Z3(updates, false);
                                    vy0Var3.dismiss();
                                    e S = LaunchActivity.S();
                                    if (!TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) && S != null) {
                                        m41 b0 = m41.b0(S);
                                        if (z2) {
                                            i2 = 2131743844;
                                        } else {
                                            i2 = 2131743843;
                                        }
                                        e41 I = b0.I(2131623990, ii6.M0(i2, null), tL_messages_editChatParticipantRank2.rank);
                                        i31 i31Var = I.e;
                                        if (i31Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) i31Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) i31Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    dt8.v(vy0Var3.E, aybVar2, tL_error, false);
                                    o61Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -wtbVar.y;
                    wtbVar.y = f;
                    bm.D3(f, textView, null);
                    gy0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public lh1(o61 o61Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, vy0 vy0Var, long j, boolean z, Context context, ayb aybVar, TLRPC.User user) {
        this.b = o61Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = vy0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = aybVar;
        this.d = user;
    }
}
