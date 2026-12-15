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
public final class gc9 extends FrameLayout {
    public final ro4 a;
    public final TextView b;
    public final sd0 c;
    public final ImageView d;
    public final mf0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final db7 s;
    public int w;
    public fw2 x;

    public gc9(Context context, int i, db7 db7Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = db7Var;
        ro4 ro4Var = new ro4(context, null);
        this.a = ro4Var;
        ro4Var.e(gyb.A8, gyb.c6, -1);
        ro4Var.setViewType(13);
        ro4Var.setIsSingleCell(false);
        addView(ro4Var, l3f.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        izb.X(textView, gyb.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, l3f.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        sd0 sd0Var = new sd0(context, false);
        this.c = sd0Var;
        sd0Var.setStyle(11);
        sd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(sd0Var, l3f.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, l3f.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232333).mutate();
        izb.x(this, mutate, gyb.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        addView(mf0Var, l3f.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        sd0Var.setAlpha(0.0f);
        setBackground(gyb.K0(false));
    }

    public final void a() {
        int i = this.f;
        oj7 s1 = oj7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        db7 db7Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(db7.B0(db7Var.k));
        tL_messages_getMessageReactionsList.id = db7Var.f1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new u75(this, (byte) 25), 64);
    }

    public List<fc9> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        oj7 s1 = oj7.s1(i);
        db7 db7Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(db7Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(db7Var.x0());
        if (M0 != null && db7Var.Q3() && db7Var.r4() && !db7Var.a3() && !db7Var.p4() && !db7Var.o4() && !db7Var.k.media_unread && !db7Var.H4() && ConnectionsManager.getInstance(i).getCurrentTime() - db7Var.k.date < 604800 && ((bf2.n0(M0) || !bf2.T(M0)) && N0 != null && N0.participants_count <= oj7.s1(i).n4.W0.f() && !(db7Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = db7Var.f1();
            tL_messages_getMessageReadParticipants.peer = oj7.s1(i).j1(db7.B0(db7Var.k));
            TLRPC.Peer peer = db7Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new gf7(this, j, M0, (byte) 14), 64);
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
        ro4 ro4Var = this.a;
        if (ro4Var.getVisibility() == 0) {
            this.h = true;
            ro4Var.setVisibility(8);
            super.onMeasure(i, i2);
            ro4Var.getLayoutParams().width = getMeasuredWidth();
            ro4Var.setVisibility(0);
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

    public void setSeenCallback(fw2 fw2Var) {
        this.x = fw2Var;
    }
}
