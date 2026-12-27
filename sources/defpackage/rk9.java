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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
public final class rk9 extends FrameLayout {
    public final it4 a;
    public final TextView b;
    public final bf0 c;
    public final ImageView d;
    public final vg0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final vh7 s;
    public int w;
    public gy2 x;

    public rk9(Context context, int i, vh7 vh7Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = vh7Var;
        it4 it4Var = new it4(context, null);
        this.a = it4Var;
        it4Var.e(ord.A8, ord.c6, -1);
        it4Var.setViewType(13);
        it4Var.setIsSingleCell(false);
        addView(it4Var, tzg.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        qsd.X(textView, ord.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, tzg.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        bf0 bf0Var = new bf0(context, false);
        this.c = bf0Var;
        bf0Var.setStyle(11);
        bf0Var.setAvatarsTextSize(an.M(22.0f));
        addView(bf0Var, tzg.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, tzg.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232338).mutate();
        qsd.x(this, mutate, ord.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        addView(vg0Var, tzg.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        bf0Var.setAlpha(0.0f);
        setBackground(ord.L0(false));
    }

    public final void a() {
        int i = this.f;
        kq7 w1 = kq7.w1(i);
        ?? tLMethod = new TLMethod();
        vh7 vh7Var = this.s;
        tLMethod.peer = w1.n1(vh7.E0(vh7Var.k));
        tLMethod.id = vh7Var.i1();
        tLMethod.limit = 3;
        tLMethod.reaction = null;
        tLMethod.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new lk5(this, (byte) 23), 64);
    }

    public List<qk9> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        kq7 w1 = kq7.w1(i);
        vh7 vh7Var = this.s;
        TLRPC.Chat O0 = w1.O0(Long.valueOf(vh7Var.y0()));
        TLRPC.ChatFull P0 = w1.P0(vh7Var.y0());
        if (O0 != null && vh7Var.a4() && vh7Var.B4() && !vh7Var.k3() && !vh7Var.z4() && !vh7Var.y4() && !vh7Var.k.media_unread && !vh7Var.R4() && ConnectionsManager.getInstance(i).getCurrentTime() - vh7Var.k.date < 604800 && ((yg2.n0(O0) || !yg2.T(O0)) && P0 != null && P0.participants_count <= kq7.w1(i).r4.e1.f() && !(vh7Var.k.action instanceof TLRPC.TL_messageActionChatJoinedByRequest))) {
            ?? tLMethod = new TLMethod();
            tLMethod.msg_id = vh7Var.i1();
            tLMethod.peer = kq7.w1(i).n1(vh7.E0(vh7Var.k));
            TLRPC.Peer peer = vh7Var.k.from_id;
            if (peer != null) {
                j = peer.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zl7(this, j, O0, (byte) 14), 64);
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
        it4 it4Var = this.a;
        if (it4Var.getVisibility() == 0) {
            this.h = true;
            it4Var.setVisibility(8);
            super.onMeasure(i, i2);
            it4Var.getLayoutParams().width = getMeasuredWidth();
            it4Var.setVisibility(0);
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

    public void setSeenCallback(gy2 gy2Var) {
        this.x = gy2Var;
    }
}
