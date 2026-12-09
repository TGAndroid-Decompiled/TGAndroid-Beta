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
public final class ib9 extends FrameLayout {
    public final bo4 a;
    public final TextView b;
    public final rd0 c;
    public final ImageView d;
    public final lf0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final pa7 s;
    public int w;
    public vv2 x;

    public ib9(Context context, int i, pa7 pa7Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = pa7Var;
        bo4 bo4Var = new bo4(context, null);
        this.a = bo4Var;
        bo4Var.e(nwb.G8, nwb.i6, -1);
        bo4Var.setViewType(13);
        bo4Var.setIsSingleCell(false);
        addView(bo4Var, k1f.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        lxb.X(textView, nwb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, k1f.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        rd0 rd0Var = new rd0(context, false);
        this.c = rd0Var;
        rd0Var.setStyle(11);
        rd0Var.setAvatarsTextSize(bm.M(22.0f));
        addView(rd0Var, k1f.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, k1f.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232333).mutate();
        lxb.x(this, mutate, nwb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        addView(lf0Var, k1f.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        rd0Var.setAlpha(0.0f);
        setBackground(nwb.M0(false));
    }

    public final void a() {
        int i = this.f;
        xi7 s1 = xi7.s1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        pa7 pa7Var = this.s;
        tL_messages_getMessageReactionsList.peer = s1.j1(pa7.B0(pa7Var.k));
        tL_messages_getMessageReactionsList.id = pa7Var.f1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new z65(this, (byte) 25), 64);
    }

    public List<hb9> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        xi7 s1 = xi7.s1(i);
        pa7 pa7Var = this.s;
        TLRPC.Chat M0 = s1.M0(Long.valueOf(pa7Var.x0()));
        TLRPC.ChatFull N0 = s1.N0(pa7Var.x0());
        if (M0 != null && pa7Var.P3() && pa7Var.q4() && !pa7Var.Z2() && !pa7Var.o4() && !pa7Var.n4() && !pa7Var.k.media_unread && !pa7Var.F4() && ConnectionsManager.getInstance(i).getCurrentTime() - pa7Var.k.date < 604800 && ((we2.n0(M0) || !we2.T(M0)) && N0 != null && N0.participants_count <= xi7.s1(i).n4.Y0.f() && !(pa7Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = pa7Var.f1();
            tL_messages_getMessageReadParticipants.peer = xi7.s1(i).j1(pa7.B0(pa7Var.k));
            TLRPC.Peer peer = pa7Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new pe7(this, j, M0, (byte) 14), 64);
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
        bo4 bo4Var = this.a;
        if (bo4Var.getVisibility() == 0) {
            this.h = true;
            bo4Var.setVisibility(8);
            super.onMeasure(i, i2);
            bo4Var.getLayoutParams().width = getMeasuredWidth();
            bo4Var.setVisibility(0);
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

    public void setSeenCallback(vv2 vv2Var) {
        this.x = vv2Var;
    }
}
