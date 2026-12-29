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
public final class jd9 extends FrameLayout {
    public final lp4 a;
    public final TextView b;
    public final ie0 c;
    public final ImageView d;
    public final cg0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final dc7 s;
    public int w;
    public pv2 x;

    public jd9(Context context, int i, dc7 dc7Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = dc7Var;
        lp4 lp4Var = new lp4(context, null);
        this.a = lp4Var;
        lp4Var.e(yle.A8, yle.c6, -1);
        lp4Var.setViewType(13);
        lp4Var.setIsSingleCell(false);
        addView(lp4Var, euh.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        ane.X(textView, yle.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, euh.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        ie0 ie0Var = new ie0(context, false);
        this.c = ie0Var;
        ie0Var.setStyle(11);
        ie0Var.setAvatarsTextSize(nm.M(22.0f));
        addView(ie0Var, euh.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, euh.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232338).mutate();
        ane.x(this, mutate, yle.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        addView(cg0Var, euh.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        ie0Var.setAlpha(0.0f);
        setBackground(yle.L0(false));
    }

    public final void a() {
        int i = this.f;
        mk7 w1 = mk7.w1(i);
        ?? tLMethod = new TLMethod();
        dc7 dc7Var = this.s;
        tLMethod.peer = w1.n1(dc7.E0(dc7Var.k));
        tLMethod.id = dc7Var.j1();
        tLMethod.limit = 3;
        tLMethod.reaction = null;
        tLMethod.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new yj5(this, (byte) 22), 64);
    }

    public List<id9> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        mk7 w1 = mk7.w1(i);
        dc7 dc7Var = this.s;
        bxb O0 = w1.O0(Long.valueOf(dc7Var.y0()));
        dxb P0 = w1.P0(dc7Var.y0());
        if (O0 != null && dc7Var.c4() && dc7Var.D4() && !dc7Var.m3() && !dc7Var.B4() && !dc7Var.A4() && !dc7Var.k.media_unread && !dc7Var.T4() && ConnectionsManager.getInstance(i).getCurrentTime() - dc7Var.k.date < 604800 && ((qe2.n0(O0) || !qe2.T(O0)) && P0 != null && P0.participants_count <= mk7.w1(i).r4.f1.f() && !(dc7Var.k.action instanceof uec))) {
            ?? tLMethod = new TLMethod();
            tLMethod.msg_id = dc7Var.j1();
            tLMethod.peer = mk7.w1(i).n1(dc7.E0(dc7Var.k));
            ukc ukcVar = dc7Var.k.from_id;
            if (ukcVar != null) {
                j = ukcVar.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new eg7(this, j, O0, (byte) 14), 64);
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
        lp4 lp4Var = this.a;
        if (lp4Var.getVisibility() == 0) {
            this.h = true;
            lp4Var.setVisibility(8);
            super.onMeasure(i, i2);
            lp4Var.getLayoutParams().width = getMeasuredWidth();
            lp4Var.setVisibility(0);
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

    public void setSeenCallback(pv2 pv2Var) {
        this.x = pv2Var;
    }
}
