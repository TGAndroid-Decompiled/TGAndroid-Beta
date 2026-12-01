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
public final class s79 extends FrameLayout {
    public final sm4 a;
    public final TextView b;
    public final tc0 c;
    public final ImageView d;
    public final ne0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final a87 s;
    public int w;
    public su2 x;

    public s79(Context context, int i, a87 a87Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = a87Var;
        sm4 sm4Var = new sm4(context, null);
        this.a = sm4Var;
        sm4Var.e(ctb.G8, ctb.i6, -1);
        sm4Var.setViewType(13);
        sm4Var.setIsSingleCell(false);
        addView(sm4Var, uxe.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        aub.X(textView, ctb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, uxe.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        tc0 tc0Var = new tc0(context, false);
        this.c = tc0Var;
        tc0Var.setStyle(11);
        tc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(tc0Var, uxe.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, uxe.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232331).mutate();
        aub.x(this, mutate, ctb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        ne0 ne0Var = new ne0(context);
        this.e = ne0Var;
        addView(ne0Var, uxe.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        tc0Var.setAlpha(0.0f);
        setBackground(ctb.L0(false));
    }

    public final void a() {
        int i = this.f;
        fg7 s1 = fg7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        a87 a87Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(a87.B0(a87Var.k));
        tL_messages_getMessageReactionsList.id = a87Var.e1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new m45(this, (byte) 24), 64);
    }

    public List<r79> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        fg7 s1 = fg7.s1(i);
        a87 a87Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(a87Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(a87Var.x0());
        if (M0 != null && a87Var.O3() && a87Var.p4() && !a87Var.Y2() && !a87Var.n4() && !a87Var.m4() && !a87Var.k.media_unread && !a87Var.E4() && ConnectionsManager.getInstance(i).getCurrentTime() - a87Var.k.date < 604800 && ((ae2.n0(M0) || !ae2.T(M0)) && N0 != null && N0.participants_count <= fg7.s1(i).l4.W0.f() && !(a87Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = a87Var.e1();
            tL_messages_getMessageReadParticipants.peer = fg7.s1(i).j1(a87.B0(a87Var.k));
            TLRPC.Peer peer = a87Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new zb7(this, j, M0, (byte) 14), 64);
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
        sm4 sm4Var = this.a;
        if (sm4Var.getVisibility() == 0) {
            this.h = true;
            sm4Var.setVisibility(8);
            super.onMeasure(i, i2);
            sm4Var.getLayoutParams().width = getMeasuredWidth();
            sm4Var.setVisibility(0);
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

    public void setSeenCallback(su2 su2Var) {
        this.x = su2Var;
    }
}
