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
public final class r59 extends FrameLayout {
    public final xl4 a;
    public final TextView b;
    public final jd0 c;
    public final ImageView d;
    public final df0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final s67 s;
    public int w;
    public uu2 x;

    public r59(Context context, int i, s67 s67Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = s67Var;
        xl4 xl4Var = new xl4(context, null);
        this.a = xl4Var;
        xl4Var.e(brb.G8, brb.i6, -1);
        xl4Var.setViewType(13);
        xl4Var.setIsSingleCell(false);
        addView(xl4Var, dve.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        asb.X(textView, brb.E8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, dve.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        jd0 jd0Var = new jd0(context, false);
        this.c = jd0Var;
        jd0Var.setStyle(11);
        jd0Var.setAvatarsTextSize(hm.L(22.0f));
        addView(jd0Var, dve.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, dve.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232329).mutate();
        asb.x(this, mutate, brb.F8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        df0 df0Var = new df0(context);
        this.e = df0Var;
        addView(df0Var, dve.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        jd0Var.setAlpha(0.0f);
        setBackground(brb.L0(false));
    }

    public final void a() {
        int i = this.f;
        ye7 t1 = ye7.t1(i);
        TLRPC.TL_messages_getMessageReactionsList tL_messages_getMessageReactionsList = new TLRPC.TL_messages_getMessageReactionsList();
        s67 s67Var = this.s;
        tL_messages_getMessageReactionsList.peer = t1.k1(s67.B0(s67Var.k));
        tL_messages_getMessageReactionsList.id = s67Var.e1();
        tL_messages_getMessageReactionsList.limit = 3;
        tL_messages_getMessageReactionsList.reaction = null;
        tL_messages_getMessageReactionsList.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReactionsList, new o35(this, (byte) 24), 64);
    }

    public List<q59> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        ye7 t1 = ye7.t1(i);
        s67 s67Var = this.s;
        TLRPC.Chat N0 = t1.N0(Long.valueOf(s67Var.x0()));
        TLRPC.ChatFull O0 = t1.O0(s67Var.x0());
        if (N0 != null && s67Var.O3() && s67Var.p4() && !s67Var.Y2() && !s67Var.n4() && !s67Var.m4() && !s67Var.k.media_unread && !s67Var.E4() && ConnectionsManager.getInstance(i).getCurrentTime() - s67Var.k.date < 604800 && ((de2.n0(N0) || !de2.T(N0)) && O0 != null && O0.participants_count <= ye7.t1(i).m4.V0.f() && !(s67Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            TLRPC.TL_messages_getMessageReadParticipants tL_messages_getMessageReadParticipants = new TLRPC.TL_messages_getMessageReadParticipants();
            tL_messages_getMessageReadParticipants.msg_id = s67Var.e1();
            tL_messages_getMessageReadParticipants.peer = ye7.t1(i).k1(s67.B0(s67Var.k));
            TLRPC.Peer peer = s67Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tL_messages_getMessageReadParticipants, new ta7(this, j, N0, (byte) 14), 64);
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
        xl4 xl4Var = this.a;
        if (xl4Var.getVisibility() == 0) {
            this.h = true;
            xl4Var.setVisibility(8);
            super.onMeasure(i, i2);
            xl4Var.getLayoutParams().width = getMeasuredWidth();
            xl4Var.setVisibility(0);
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

    public void setSeenCallback(uu2 uu2Var) {
        this.x = uu2Var;
    }
}
