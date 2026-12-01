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
public final class t79 extends FrameLayout {
    public final rm4 a;
    public final TextView b;
    public final tc0 c;
    public final ImageView d;
    public final ne0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final z77 s;
    public int w;
    public su2 x;

    public t79(Context context, int i, z77 z77Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = z77Var;
        rm4 rm4Var = new rm4(context, null);
        this.a = rm4Var;
        rm4Var.e(etb.G8, etb.i6, -1);
        rm4Var.setViewType(13);
        rm4Var.setIsSingleCell(false);
        addView(rm4Var, vxe.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        cub.X(textView, etb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, vxe.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        tc0 tc0Var = new tc0(context, false);
        this.c = tc0Var;
        tc0Var.setStyle(11);
        tc0Var.setAvatarsTextSize(gl.M(22.0f));
        addView(tc0Var, vxe.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, vxe.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232331).mutate();
        cub.x(this, mutate, etb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        ne0 ne0Var = new ne0(context);
        this.e = ne0Var;
        addView(ne0Var, vxe.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        tc0Var.setAlpha(0.0f);
        setBackground(etb.L0(false));
    }

    public final void a() {
        int i = this.f;
        fg7 s1 = fg7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        z77 z77Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(z77.B0(z77Var.k));
        tL_messages_getMessageReactionsList.id = z77Var.e1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new l45(this, (byte) 24), 64);
    }

    public List<s79> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        fg7 s1 = fg7.s1(i);
        z77 z77Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(z77Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(z77Var.x0());
        if (M0 != null && z77Var.O3() && z77Var.p4() && !z77Var.Y2() && !z77Var.n4() && !z77Var.m4() && !z77Var.k.media_unread && !z77Var.E4() && ConnectionsManager.getInstance(i).getCurrentTime() - z77Var.k.date < 604800 && ((ae2.n0(M0) || !ae2.T(M0)) && N0 != null && N0.participants_count <= fg7.s1(i).l4.W0.f() && !(z77Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = z77Var.e1();
            tL_messages_getMessageReadParticipants.peer = fg7.s1(i).j1(z77.B0(z77Var.k));
            TLRPC.Peer peer = z77Var.k.from_id;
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
        rm4 rm4Var = this.a;
        if (rm4Var.getVisibility() == 0) {
            this.h = true;
            rm4Var.setVisibility(8);
            super.onMeasure(i, i2);
            rm4Var.getLayoutParams().width = getMeasuredWidth();
            rm4Var.setVisibility(0);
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
