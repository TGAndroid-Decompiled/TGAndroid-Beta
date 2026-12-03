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
public final class k89 extends FrameLayout {
    public final kn4 a;
    public final TextView b;
    public final gd0 c;
    public final ImageView d;
    public final af0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final s87 s;
    public int w;
    public lv2 x;

    public k89(Context context, int i, s87 s87Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = s87Var;
        kn4 kn4Var = new kn4(context, null);
        this.a = kn4Var;
        kn4Var.e(wtb.G8, wtb.i6, -1);
        kn4Var.setViewType(13);
        kn4Var.setIsSingleCell(false);
        addView(kn4Var, sye.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        uub.X(textView, wtb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, sye.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        gd0 gd0Var = new gd0(context, false);
        this.c = gd0Var;
        gd0Var.setStyle(11);
        gd0Var.setAvatarsTextSize(ol.M(22.0f));
        addView(gd0Var, sye.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, sye.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232331).mutate();
        uub.x(this, mutate, wtb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        af0 af0Var = new af0(context);
        this.e = af0Var;
        addView(af0Var, sye.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        gd0Var.setAlpha(0.0f);
        setBackground(wtb.L0(false));
    }

    public final void a() {
        int i = this.f;
        yg7 s1 = yg7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        s87 s87Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(s87.B0(s87Var.k));
        tL_messages_getMessageReactionsList.id = s87Var.e1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new f55(this, (byte) 24), 64);
    }

    public List<j89> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        yg7 s1 = yg7.s1(i);
        s87 s87Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(s87Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(s87Var.x0());
        if (M0 != null && s87Var.O3() && s87Var.p4() && !s87Var.Y2() && !s87Var.n4() && !s87Var.m4() && !s87Var.k.media_unread && !s87Var.E4() && ConnectionsManager.getInstance(i).getCurrentTime() - s87Var.k.date < 604800 && ((ne2.n0(M0) || !ne2.T(M0)) && N0 != null && N0.participants_count <= yg7.s1(i).l4.X0.f() && !(s87Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = s87Var.e1();
            tL_messages_getMessageReadParticipants.peer = yg7.s1(i).j1(s87.B0(s87Var.k));
            TLRPC.Peer peer = s87Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new rc7(this, j, M0, (byte) 14), 64);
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
        kn4 kn4Var = this.a;
        if (kn4Var.getVisibility() == 0) {
            this.h = true;
            kn4Var.setVisibility(8);
            super.onMeasure(i, i2);
            kn4Var.getLayoutParams().width = getMeasuredWidth();
            kn4Var.setVisibility(0);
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
