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
public final class k59 extends FrameLayout {
    public final pl4 a;
    public final TextView b;
    public final jc0 c;
    public final ImageView d;
    public final de0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final y57 s;
    public int w;
    public yt2 x;

    public k59(Context context, int i, y57 y57Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = y57Var;
        pl4 pl4Var = new pl4(context, null);
        this.a = pl4Var;
        pl4Var.e(pqb.G8, pqb.i6, -1);
        pl4Var.setViewType(13);
        pl4Var.setIsSingleCell(false);
        addView(pl4Var, que.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        nrb.X(textView, pqb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, que.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        jc0 jc0Var = new jc0(context, false);
        this.c = jc0Var;
        jc0Var.setStyle(11);
        jc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(jc0Var, que.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, que.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232331).mutate();
        nrb.x(this, mutate, pqb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        de0 de0Var = new de0(context);
        this.e = de0Var;
        addView(de0Var, que.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        jc0Var.setAlpha(0.0f);
        setBackground(pqb.L0(false));
    }

    public final void a() {
        int i = this.f;
        ce7 s1 = ce7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        y57 y57Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(y57.B0(y57Var.k));
        tL_messages_getMessageReactionsList.id = y57Var.e1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new t25(this, (byte) 24), 64);
    }

    public List<j59> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        ce7 s1 = ce7.s1(i);
        y57 y57Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(y57Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(y57Var.x0());
        if (M0 != null && y57Var.O3() && y57Var.p4() && !y57Var.Y2() && !y57Var.n4() && !y57Var.m4() && !y57Var.k.media_unread && !y57Var.E4() && ConnectionsManager.getInstance(i).getCurrentTime() - y57Var.k.date < 604800 && ((fd2.n0(M0) || !fd2.T(M0)) && N0 != null && N0.participants_count <= ce7.s1(i).l4.V0.f() && !(y57Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = y57Var.e1();
            tL_messages_getMessageReadParticipants.peer = ce7.s1(i).j1(y57.B0(y57Var.k));
            TLRPC.Peer peer = y57Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new w97(this, j, M0, (byte) 14), 64);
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
        pl4 pl4Var = this.a;
        if (pl4Var.getVisibility() == 0) {
            this.h = true;
            pl4Var.setVisibility(8);
            super.onMeasure(i, i2);
            pl4Var.getLayoutParams().width = getMeasuredWidth();
            pl4Var.setVisibility(0);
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
