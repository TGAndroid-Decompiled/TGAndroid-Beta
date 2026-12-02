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
public final class ng1 implements View.OnClickListener {
    public final byte a = 1;
    public final o51 b;
    public final long c;
    public final TLRPC.User d;
    public final int e;
    public final yx0 f;
    public final boolean h;
    public final atb n;
    public final Object r;
    public final Object s;
    public final Object w;

    public ng1(o51 o51Var, wob wobVar, fg7 fg7Var, long j, TLRPC.User user, String[] strArr, int i, yx0 yx0Var, boolean z, atb atbVar) {
        this.b = o51Var;
        this.r = wobVar;
        this.s = fg7Var;
        this.c = j;
        this.d = user;
        this.w = strArr;
        this.e = i;
        this.f = yx0Var;
        this.h = z;
        this.n = atbVar;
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
                final o51 o51Var = this.b;
                if (!o51Var.R) {
                    o51Var.setLoading(true);
                    final long j = jArr[0];
                    TL_payments.connectStarRefBot connectstarrefbot = new TL_payments.connectStarRefBot();
                    final int i = this.e;
                    connectstarrefbot.bot = fg7.s1(i).o1(starrefprogram.bot_id);
                    connectstarrefbot.peer = fg7.s1(i).j1(j);
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i);
                    final yx0 yx0Var = this.f;
                    final long j2 = this.c;
                    final boolean z = this.h;
                    final atb atbVar = this.n;
                    final TLRPC.User user = this.d;
                    connectionsManager.sendRequest(connectstarrefbot, new RequestDelegate() {
                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            gl.d3(new sg1(o51.this, tLObject, i, j, yx0Var, starrefprogram, j2, z, context, atbVar, user, tL_error));
                        }
                    });
                    return;
                }
                return;
            default:
                wob wobVar = (wob) obj3;
                pm8 pm8Var = wobVar.h;
                final fg7 fg7Var = (fg7) obj2;
                String[] strArr = (String[]) obj;
                final o51 o51Var2 = this.b;
                if (!o51Var2.R) {
                    EditTextBoldCursor textView = pm8Var.getTextView();
                    if (textView.getText().toString().trim().length() <= 16) {
                        o51Var2.setLoading(true);
                        gl.u1(pm8Var);
                        final TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank = new TLRPC.TL_messages_editChatParticipantRank();
                        final long j3 = this.c;
                        tL_messages_editChatParticipantRank.peer = fg7Var.j1(j3);
                        final TLRPC.User user2 = this.d;
                        tL_messages_editChatParticipantRank.participant = fg7.n1(user2);
                        tL_messages_editChatParticipantRank.rank = strArr[0];
                        ConnectionsManager connectionsManager2 = ConnectionsManager.getInstance(this.e);
                        hc hcVar = new hc((byte) 0);
                        final yx0 yx0Var2 = this.f;
                        final boolean z2 = this.h;
                        final atb atbVar2 = this.n;
                        connectionsManager2.sendRequestTyped(tL_messages_editChatParticipantRank, hcVar, new ohc() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                int i2;
                                TLRPC.Updates updates = (TLRPC.Updates) obj4;
                                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj5;
                                yx0 yx0Var3 = yx0Var2;
                                if (updates != null) {
                                    long j4 = user2.id;
                                    TLRPC.TL_messages_editChatParticipantRank tL_messages_editChatParticipantRank2 = tL_messages_editChatParticipantRank;
                                    String str = tL_messages_editChatParticipantRank2.rank;
                                    fg7 fg7Var2 = fg7.this;
                                    fg7Var2.D5(-j3, j4, str);
                                    fg7Var2.Y3(updates, false);
                                    yx0Var3.dismiss();
                                    e S = LaunchActivity.S();
                                    if (!TextUtils.isEmpty(tL_messages_editChatParticipantRank2.rank) && S != null) {
                                        p31 b0 = p31.b0(S);
                                        if (z2) {
                                            i2 = 2131743928;
                                        } else {
                                            i2 = 2131743927;
                                        }
                                        h31 I = b0.I(2131623990, ue6.M0(i2, null), tL_messages_editChatParticipantRank2.rank);
                                        l21 l21Var = I.e;
                                        if (l21Var.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                                            ((FrameLayout.LayoutParams) l21Var.getLayoutParams()).width = -2;
                                            ((FrameLayout.LayoutParams) l21Var.getLayoutParams()).gravity |= 1;
                                        }
                                        I.j();
                                    }
                                } else if (tL_error != null) {
                                    zo8.u(yx0Var3.E, atbVar2, tL_error, false);
                                    o51Var2.setLoading(false);
                                }
                            }
                        });
                        return;
                    }
                    float f = -wobVar.E;
                    wobVar.E = f;
                    gl.B3(f, textView, null);
                    jx0.APP_ERROR.a();
                    return;
                }
                return;
        }
    }

    public ng1(o51 o51Var, long[] jArr, int i, TL_payments.starRefProgram starrefprogram, yx0 yx0Var, long j, boolean z, Context context, atb atbVar, TLRPC.User user) {
        this.b = o51Var;
        this.r = jArr;
        this.e = i;
        this.s = starrefprogram;
        this.f = yx0Var;
        this.c = j;
        this.h = z;
        this.w = context;
        this.n = atbVar;
        this.d = user;
    }
}
