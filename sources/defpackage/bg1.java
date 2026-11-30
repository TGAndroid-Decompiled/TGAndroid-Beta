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
public final class bg1 implements View.OnClickListener {
    public final byte a = 1;
    public final d51 b;
    public final long c;
    public final TLRPC.User d;
    public final int e;
    public final nx0 f;
    public final boolean h;
    public final kqb n;
    public final Object r;
    public final Object s;
    public final Object w;

    public bg1(d51 d51Var, hmb hmbVar, ce7 ce7Var, long j, TLRPC.User user, String[] strArr, int i, nx0 nx0Var, boolean z, kqb kqbVar) {
        this.b = d51Var;
        this.r = hmbVar;
        this.s = ce7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = nx0Var;
        this.h = z;
        this.n = kqbVar;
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
                final d51 d51Var = this.b;
                if (!d51Var.R) {
                    d51Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = ce7.s1(i).o1(starrefprogram.bot_id);
                    connectstarrefbot.peer = ce7.s1(i).j1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final nx0 nx0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final kqb kqbVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            gl.d3(new gg1(d51.this, tLObject, i, j, nx0Var, starrefprogram, j2, z, context, kqbVar, user, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                hmb hmbVar = (hmb) obj3;
                bk8 bk8Var = hmbVar.h;
                final ce7 ce7Var = (ce7) obj2;
                String[] strArr = (String[]) obj;
                final d51 d51Var2 = this.b;
                if (!d51Var2.R) {
                    EditTextBoldCursor textView = bk8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        d51Var2.setLoading(true);
                        gl.u1(bk8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = ce7Var.j1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = ce7.n1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        hc hcVar = new hc((byte) 0);
                        final nx0 nx0Var2 = this.f;
                        final boolean z2 = this.h;
                        final kqb kqbVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, hcVar, new zec() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                nx0 nx0Var3 = nx0Var2;
                                if (updates != null) {
                                    long j4 = user2.id;
                                    TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank2 = tL_messages_editChatParticipantRank;
                                    String str = tL_messages_editChatParticipantRank2.rank;
                                    ce7 ce7Var2 = ce7.this;
                                    ce7Var2.D5(-j3, j4, str);
                                    ce7Var2.Y3(updates, false);
                                    nx0Var3.dismiss();
                                    e S = LaunchActivity.S();
                                    if (!TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) && S != null) {
                                        e31 b0 = e31.b0(S);
                                        if (z2) {
                                            i2 = 2131743933;
                                        } else {
                                            i2 = 2131743932;
                                        }
                                        w21 I = b0.I(2131623990, sc6.M0(i2, null), tL_messages_editChatParticipantRank2.rank);
                                        a21 a21Var = I.e;
                                        if (a21Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) a21Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) a21Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    km8.u(nx0Var3.F, kqbVar2, tL_error, false);
                                    d51Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -hmbVar.E;
                    hmbVar.E = f;
                    gl.B3(f, textView, null);
                    yw0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public bg1(d51 d51Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, nx0 nx0Var, long j, boolean z, Context context, kqb kqbVar, TLRPC.User user) {
        this.b = d51Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = nx0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = kqbVar;
        this.d = user;
    }
}
