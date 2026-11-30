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
public final class q69 extends FrameLayout {
    public final ul4 a;
    public final TextView b;
    public final jc0 c;
    public final ImageView d;
    public final de0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final a77 s;
    public int w;
    public yt2 x;

    public q69(Context context, int i, a77 a77Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = a77Var;
        ul4 ul4Var = new ul4(context, null);
        this.a = ul4Var;
        ul4Var.e(xrb.G8, xrb.i6, -1);
        ul4Var.setViewType(13);
        ul4Var.setIsSingleCell(false);
        addView(ul4Var, rwe.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        vsb.X(textView, xrb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, rwe.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        jc0 jc0Var = new jc0(context, false);
        this.c = jc0Var;
        jc0Var.setStyle(11);
        jc0Var.setAvatarsTextSize(hl.M(22.0f));
        addView(jc0Var, rwe.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, rwe.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232331).mutate();
        vsb.x(this, mutate, xrb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        de0 de0Var = new de0(context);
        this.e = de0Var;
        addView(de0Var, rwe.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        jc0Var.setAlpha(0.0f);
        setBackground(xrb.L0(false));
    }

    public final void a() {
        int i = this.f;
        ef7 s1 = ef7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        a77 a77Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(a77.B0(a77Var.k));
        tL_messages_getMessageReactionsList.id = a77Var.e1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new o35(this, (byte) 24), 64);
    }

    public List<p69> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        ef7 s1 = ef7.s1(i);
        a77 a77Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(a77Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(a77Var.x0());
        if (M0 != null && a77Var.O3() && a77Var.p4() && !a77Var.Y2() && !a77Var.n4() && !a77Var.m4() && !a77Var.k.media_unread && !a77Var.E4() && ConnectionsManager.getInstance(i).getCurrentTime() - a77Var.k.date < 604800 && ((gd2.n0(M0) || !gd2.T(M0)) && N0 != null && N0.participants_count <= ef7.s1(i).l4.W0.f() && !(a77Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = a77Var.e1();
            tL_messages_getMessageReadParticipants.peer = ef7.s1(i).j1(a77.B0(a77Var.k));
            TLRPC.Peer peer = a77Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new za7(this, j, M0, (byte) 14), 64);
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
        ul4 ul4Var = this.a;
        if (ul4Var.getVisibility() == 0) {
            this.h = true;
            ul4Var.setVisibility(8);
            super.onMeasure(i, i2);
            ul4Var.getLayoutParams().width = getMeasuredWidth();
            ul4Var.setVisibility(0);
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

    public void setSeenCallback(yt2 yt2Var) {
        this.x = yt2Var;
    }
}
