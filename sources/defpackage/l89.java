package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class l89 extends FrameLayout {
    public final mn4 a;
    public final TextView b;
    public final hd0 c;
    public final ImageView d;
    public final bf0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final u87 s;
    public int w;
    public mv2 x;

    public l89(Context context, int i, u87 u87Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = u87Var;
        mn4 mn4Var = new mn4(context, null);
        this.a = mn4Var;
        mn4Var.e(wtb.G8, wtb.i6, -1);
        mn4Var.setViewType(13);
        mn4Var.setIsSingleCell(false);
        addView(mn4Var, sye.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        uub.X(textView, wtb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, sye.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        hd0 hd0Var = new hd0(context, false);
        this.c = hd0Var;
        hd0Var.setStyle(11);
        hd0Var.setAvatarsTextSize(pl.M(22.0f));
        addView(hd0Var, sye.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, sye.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232331).mutate();
        uub.x(this, mutate, wtb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        bf0 bf0Var = new bf0(context);
        this.e = bf0Var;
        addView(bf0Var, sye.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        hd0Var.setAlpha(0.0f);
        setBackground(wtb.L0(false));
    }

    public final void a() {
        int i = this.f;
        ah7 s1 = ah7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        u87 u87Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(u87.B0(u87Var.k));
        tL_messages_getMessageReactionsList.id = u87Var.f1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new h55(this, (byte) 24), 64);
    }

    public List<k89> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        ah7 s1 = ah7.s1(i);
        u87 u87Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(u87Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(u87Var.x0());
        if (M0 != null && u87Var.P3() && u87Var.q4() && !u87Var.Z2() && !u87Var.o4() && !u87Var.n4() && !u87Var.k.media_unread && !u87Var.F4() && ConnectionsManager.getInstance(i).getCurrentTime() - u87Var.k.date < 604800 && ((oe2.n0(M0) || !oe2.T(M0)) && N0 != null && N0.participants_count <= ah7.s1(i).n4.X0.f() && !(u87Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = u87Var.f1();
            tL_messages_getMessageReadParticipants.peer = ah7.s1(i).j1(u87.B0(u87Var.k));
            TLRPC.Peer peer = u87Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new qc7(this, j, M0, (byte) 14), 64);
            return;
        }
        a();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = this.w;
        if (i3 > 0) {
            i = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        }
        mn4 mn4Var = this.a;
        if (mn4Var.getVisibility() == 0) {
            this.h = true;
            mn4Var.setVisibility(8);
            super.onMeasure(i, i2);
            mn4Var.getLayoutParams().width = getMeasuredWidth();
            mn4Var.setVisibility(0);
            this.h = false;
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setSeenCallback(mv2 mv2Var) {
        this.x = mv2Var;
    }
}
