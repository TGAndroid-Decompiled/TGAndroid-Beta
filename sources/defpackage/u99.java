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
public final class u99 extends FrameLayout {
    public final vn4 a;
    public final TextView b;
    public final hd0 c;
    public final ImageView d;
    public final bf0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final e97 s;
    public int w;
    public lv2 x;

    public u99(Context context, int i, e97 e97Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = e97Var;
        vn4 vn4Var = new vn4(context, null);
        this.a = vn4Var;
        vn4Var.e(lvb.G8, lvb.i6, -1);
        vn4Var.setViewType(13);
        vn4Var.setIsSingleCell(false);
        addView(vn4Var, j0f.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        jwb.X(textView, lvb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, j0f.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        hd0 hd0Var = new hd0(context, false);
        this.c = hd0Var;
        hd0Var.setStyle(11);
        hd0Var.setAvatarsTextSize(pl.M(22.0f));
        addView(hd0Var, j0f.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, j0f.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232331).mutate();
        jwb.x(this, mutate, lvb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        bf0 bf0Var = new bf0(context);
        this.e = bf0Var;
        addView(bf0Var, j0f.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        hd0Var.setAlpha(0.0f);
        setBackground(lvb.L0(false));
    }

    public final void a() {
        int i = this.f;
        kh7 s1 = kh7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        e97 e97Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(e97.B0(e97Var.k));
        tL_messages_getMessageReactionsList.id = e97Var.f1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new p55(this, (byte) 26), 64);
    }

    public List<t99> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        kh7 s1 = kh7.s1(i);
        e97 e97Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(e97Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(e97Var.x0());
        if (M0 != null && e97Var.P3() && e97Var.q4() && !e97Var.Z2() && !e97Var.o4() && !e97Var.n4() && !e97Var.k.media_unread && !e97Var.F4() && ConnectionsManager.getInstance(i).getCurrentTime() - e97Var.k.date < 604800 && ((ne2.n0(M0) || !ne2.T(M0)) && N0 != null && N0.participants_count <= kh7.s1(i).n4.Y0.f() && !(e97Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = e97Var.f1();
            tL_messages_getMessageReadParticipants.peer = kh7.s1(i).j1(e97.B0(e97Var.k));
            TLRPC.Peer peer = e97Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new gd7(this, j, M0, (byte) 14), 64);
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
        vn4 vn4Var = this.a;
        if (vn4Var.getVisibility() == 0) {
            this.h = true;
            vn4Var.setVisibility(8);
            super.onMeasure(i, i2);
            vn4Var.getLayoutParams().width = getMeasuredWidth();
            vn4Var.setVisibility(0);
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
