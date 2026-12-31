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
public final class b89 extends FrameLayout {
    public final zm4 a;
    public final TextView b;
    public final de0 c;
    public final ImageView d;
    public final wf0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final z77 s;
    public int w;
    public au2 x;

    public b89(Context context, int i, z77 z77Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = z77Var;
        zm4 zm4Var = new zm4(context, null);
        this.a = zm4Var;
        zm4Var.e(ave.A8, ave.c6, -1);
        zm4Var.setViewType(13);
        zm4Var.setIsSingleCell(false);
        addView(zm4Var, g2i.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        bwe.X(textView, ave.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, g2i.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        de0 de0Var = new de0(context, false);
        this.c = de0Var;
        de0Var.setStyle(11);
        de0Var.setAvatarsTextSize(pm.M(22.0f));
        addView(de0Var, g2i.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, g2i.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232338).mutate();
        bwe.x(this, mutate, ave.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        wf0 wf0Var = new wf0(context);
        this.e = wf0Var;
        addView(wf0Var, g2i.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        de0Var.setAlpha(0.0f);
        setBackground(ave.L0(false));
    }

    public final void a() {
        int i = this.f;
        gg7 w1 = gg7.w1(i);
        ?? tLMethod = new TLMethod();
        z77 z77Var = this.s;
        tLMethod.peer = w1.n1(z77.E0(z77Var.k));
        tLMethod.id = z77Var.j1();
        tLMethod.limit = 3;
        tLMethod.reaction = null;
        tLMethod.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new zg5(this, (byte) 22), 64);
    }

    public List<a89> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        gg7 w1 = gg7.w1(i);
        z77 z77Var = this.s;
        iqb O0 = w1.O0(Long.valueOf(z77Var.y0()));
        lqb P0 = w1.P0(z77Var.y0());
        if (O0 != null && z77Var.c4() && z77Var.D4() && !z77Var.m3() && !z77Var.B4() && !z77Var.A4() && !z77Var.k.media_unread && !z77Var.T4() && ConnectionsManager.getInstance(i).getCurrentTime() - z77Var.k.date < 604800 && ((gd2.n0(O0) || !gd2.T(O0)) && P0 != null && P0.participants_count <= gg7.w1(i).r4.f1.f() && !(z77Var.k.action instanceof cbc))) {
            ?? tLMethod = new TLMethod();
            tLMethod.msg_id = z77Var.j1();
            tLMethod.peer = gg7.w1(i).n1(z77.E0(z77Var.k));
            bnc bncVar = z77Var.k.from_id;
            if (bncVar != null) {
                j = bncVar.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new ec7(this, j, O0, (byte) 14), 64);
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
        zm4 zm4Var = this.a;
        if (zm4Var.getVisibility() == 0) {
            this.h = true;
            zm4Var.setVisibility(8);
            super.onMeasure(i, i2);
            zm4Var.getLayoutParams().width = getMeasuredWidth();
            zm4Var.setVisibility(0);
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

    public void setSeenCallback(au2 au2Var) {
        this.x = au2Var;
    }
}
