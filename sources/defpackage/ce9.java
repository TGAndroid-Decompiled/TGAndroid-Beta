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
import org.telegram.tlgen.TLMethod_messages_getMessageReactionsList;
import org.telegram.tlgen.TLMethod_messages_getMessageReadParticipants;
public final class ce9 extends FrameLayout {
    public final po4 a;
    public final TextView b;
    public final sd0 c;
    public final ImageView d;
    public final mf0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final fc7 s;
    public int w;
    public dw2 x;

    public ce9(Context context, int i, fc7 fc7Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = fc7Var;
        po4 po4Var = new po4(context, null);
        this.a = po4Var;
        po4Var.e(p0c.A8, p0c.c6, -1);
        po4Var.setViewType(13);
        po4Var.setIsSingleCell(false);
        addView(po4Var, n6f.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        r1c.X(textView, p0c.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, n6f.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.c = sd0Var;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, n6f.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, n6f.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232337).mutate();
        r1c.x(this, mutate, p0c.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        addView(mf0Var, n6f.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        sd0Var.setAlpha(0.0f);
        setBackground(p0c.L0(false));
    }

    public final void a() {
        int i = this.f;
        pk7 u1 = pk7.u1(i);
        TLMethod_messages_getMessageReactionsList tLMethod_messages_getMessageReactionsList = new TLMethod_messages_getMessageReactionsList();
        fc7 fc7Var = this.s;
        tLMethod_messages_getMessageReactionsList.peer = u1.l1(fc7.E0(fc7Var.k));
        tLMethod_messages_getMessageReactionsList.id = fc7Var.i1();
        tLMethod_messages_getMessageReactionsList.limit = 3;
        tLMethod_messages_getMessageReactionsList.reaction = null;
        tLMethod_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReactionsList, new ef5(this, (byte) 23), 64);
    }

    public List<be9> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        pk7 u1 = pk7.u1(i);
        fc7 fc7Var = this.s;
        TLRPC.Chat M0 = u1.M0(Long.valueOf(fc7Var.y0()));
        TLRPC.ChatFull N0 = u1.N0(fc7Var.y0());
        if (M0 != null && fc7Var.Y3() && fc7Var.z4() && !fc7Var.i3() && !fc7Var.x4() && !fc7Var.w4() && !fc7Var.k.media_unread && !fc7Var.P4() && ConnectionsManager.getInstance(i).getCurrentTime() - fc7Var.k.date < 604800 && ((bf2.n0(M0) || !bf2.T(M0)) && N0 != null && N0.participants_count <= pk7.u1(i).n4.c1.f() && !(fc7Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLMethod_messages_getMessageReadParticipants tLMethod_messages_getMessageReadParticipants = new TLMethod_messages_getMessageReadParticipants();
            tLMethod_messages_getMessageReadParticipants.msg_id = fc7Var.i1();
            tLMethod_messages_getMessageReadParticipants.peer = pk7.u1(i).l1(fc7.E0(fc7Var.k));
            TLRPC.Peer peer = fc7Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_messages_getMessageReadParticipants, new ig7(this, j, M0, (byte) 14), 64);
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
        po4 po4Var = this.a;
        if (po4Var.getVisibility() == 0) {
            this.h = true;
            po4Var.setVisibility(8);
            super.onMeasure(i, i2);
            po4Var.getLayoutParams().width = getMeasuredWidth();
            po4Var.setVisibility(0);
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

    public void setSeenCallback(dw2 dw2Var) {
        this.x = dw2Var;
    }
}
