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
public final class cj9 extends FrameLayout {
    public final js4 a;
    public final TextView b;
    public final de0 c;
    public final ImageView d;
    public final xf0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final ug7 s;
    public int w;
    public lx2 x;

    public cj9(Context context, int i, ug7 ug7Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = ug7Var;
        js4 js4Var = new js4(context, null);
        this.a = js4Var;
        js4Var.e(j6c.A8, j6c.c6, -1);
        js4Var.setViewType(13);
        js4Var.setIsSingleCell(false);
        addView(js4Var, zdf.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        m7c.X(textView, j6c.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, zdf.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        de0 de0Var = new de0(context, false);
        this.c = de0Var;
        de0Var.setStyle(11);
        de0Var.setAvatarsTextSize(cm.M(22.0f));
        addView(de0Var, zdf.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, zdf.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232337).mutate();
        m7c.x(this, mutate, j6c.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        xf0 xf0Var = new xf0(context);
        this.e = xf0Var;
        addView(xf0Var, zdf.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        de0Var.setAlpha(0.0f);
        setBackground(j6c.K0(false));
    }

    public final void a() {
        int i = this.f;
        ep7 s1 = ep7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        ug7 ug7Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(ug7.B0(ug7Var.k));
        tL_messages_getMessageReactionsList.id = ug7Var.f1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new ic5(this, (byte) 25), 64);
    }

    public List<bj9> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        ep7 s1 = ep7.s1(i);
        ug7 ug7Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(ug7Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(ug7Var.x0());
        if (M0 != null && ug7Var.T3() && ug7Var.u4() && !ug7Var.d3() && !ug7Var.s4() && !ug7Var.r4() && !ug7Var.k.media_unread && !ug7Var.K4() && ConnectionsManager.getInstance(i).getCurrentTime() - ug7Var.k.date < 604800 && ((dg2.n0(M0) || !dg2.T(M0)) && N0 != null && N0.participants_count <= ep7.s1(i).q4.X0.f() && !(ug7Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = ug7Var.f1();
            tL_messages_getMessageReadParticipants.peer = ep7.s1(i).j1(ug7.B0(ug7Var.k));
            TLRPC.Peer peer = ug7Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new vk7(this, j, M0, (byte) 14), 64);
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
        js4 js4Var = this.a;
        if (js4Var.getVisibility() == 0) {
            this.h = true;
            js4Var.setVisibility(8);
            super.onMeasure(i, i2);
            js4Var.getLayoutParams().width = getMeasuredWidth();
            js4Var.setVisibility(0);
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

    public void setSeenCallback(lx2 lx2Var) {
        this.x = lx2Var;
    }
}
