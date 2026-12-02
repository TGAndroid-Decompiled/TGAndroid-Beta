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
    public final ln4 a;
    public final TextView b;
    public final gd0 c;
    public final ImageView d;
    public final af0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final t87 s;
    public int w;
    public lv2 x;

    public l89(Context context, int i, t87 t87Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = t87Var;
        ln4 ln4Var = new ln4(context, null);
        this.a = ln4Var;
        ln4Var.e(xtb.G8, xtb.i6, -1);
        ln4Var.setViewType(13);
        ln4Var.setIsSingleCell(false);
        addView(ln4Var, tye.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        vub.X(textView, xtb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, tye.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        gd0 gd0Var = new gd0(context, false);
        this.c = gd0Var;
        gd0Var.setStyle(11);
        gd0Var.setAvatarsTextSize(ol.M(22.0f));
        addView(gd0Var, tye.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, tye.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232331).mutate();
        vub.x(this, mutate, xtb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        af0 af0Var = new af0(context);
        this.e = af0Var;
        addView(af0Var, tye.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        gd0Var.setAlpha(0.0f);
        setBackground(xtb.L0(false));
    }

    public final void a() {
        int i = this.f;
        zg7 s1 = zg7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        t87 t87Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(t87.B0(t87Var.k));
        tL_messages_getMessageReactionsList.id = t87Var.e1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new g55(this, (byte) 24), 64);
    }

    public List<k89> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        zg7 s1 = zg7.s1(i);
        t87 t87Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(t87Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(t87Var.x0());
        if (M0 != null && t87Var.O3() && t87Var.p4() && !t87Var.Y2() && !t87Var.n4() && !t87Var.m4() && !t87Var.k.media_unread && !t87Var.E4() && ConnectionsManager.getInstance(i).getCurrentTime() - t87Var.k.date < 604800 && ((ne2.n0(M0) || !ne2.T(M0)) && N0 != null && N0.participants_count <= zg7.s1(i).l4.W0.f() && !(t87Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = t87Var.e1();
            tL_messages_getMessageReadParticipants.peer = zg7.s1(i).j1(t87.B0(t87Var.k));
            TLRPC.Peer peer = t87Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new sc7(this, j, M0, (byte) 14), 64);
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
        ln4 ln4Var = this.a;
        if (ln4Var.getVisibility() == 0) {
            this.h = true;
            ln4Var.setVisibility(8);
            super.onMeasure(i, i2);
            ln4Var.getLayoutParams().width = getMeasuredWidth();
            ln4Var.setVisibility(0);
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

    public void setSeenCallback(lv2 lv2Var) {
        this.x = lv2Var;
    }
}
