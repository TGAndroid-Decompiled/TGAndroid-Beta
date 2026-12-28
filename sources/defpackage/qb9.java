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
public final class qb9 extends FrameLayout {
    public final kp4 a;
    public final TextView b;
    public final ie0 c;
    public final ImageView d;
    public final cg0 e;
    public final int f;
    public boolean h;
    public final ArrayList n;
    public final ArrayList r;
    public final xa7 s;
    public int w;
    public ov2 x;

    public qb9(Context context, int i, xa7 xa7Var) {
        super(context);
        this.n = new ArrayList();
        this.r = new ArrayList();
        this.f = i;
        this.s = xa7Var;
        kp4 kp4Var = new kp4(context, null);
        this.a = kp4Var;
        kp4Var.e(aje.A8, aje.c6, -1);
        kp4Var.setViewType(13);
        kp4Var.setIsSingleCell(false);
        addView(kp4Var, nqh.c(-1.0f, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        cke.X(textView, aje.y8, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, nqh.i(-2.0f, -2.0f, 8388627, 40.0f, 0.0f, 62.0f, 0.0f));
        ie0 ie0Var = new ie0(context, false);
        this.c = ie0Var;
        ie0Var.setStyle(11);
        ie0Var.setAvatarsTextSize(nm.M(22.0f));
        addView(ie0Var, nqh.i(56.0f, -1.0f, 8388629, 0.0f, 0.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        addView(imageView, nqh.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        Drawable mutate = context.getDrawable(2131232338).mutate();
        cke.x(this, mutate, aje.z8, null, PorterDuff.Mode.MULTIPLY);
        imageView.setImageDrawable(mutate);
        imageView.setVisibility(8);
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        addView(cg0Var, nqh.i(24.0f, 24.0f, 8388627, 11.0f, 0.0f, 0.0f, 0.0f));
        textView.setAlpha(0.0f);
        ie0Var.setAlpha(0.0f);
        setBackground(aje.L0(false));
    }

    public final void a() {
        int i = this.f;
        gj7 w1 = gj7.w1(i);
        ?? tLMethod = new TLMethod();
        xa7 xa7Var = this.s;
        tLMethod.peer = w1.n1(xa7.E0(xa7Var.k));
        tLMethod.id = xa7Var.j1();
        tLMethod.limit = 3;
        tLMethod.reaction = null;
        tLMethod.offset = null;
        ConnectionsManager.getInstance(i).sendRequest(tLMethod, new wj5(this, (byte) 22), 64);
    }

    public List<pb9> getSeenUsers() {
        return this.n;
    }

    @Override
    public final void onAttachedToWindow() {
        long j;
        super.onAttachedToWindow();
        int i = this.f;
        gj7 w1 = gj7.w1(i);
        xa7 xa7Var = this.s;
        tub O0 = w1.O0(Long.valueOf(xa7Var.y0()));
        vub P0 = w1.P0(xa7Var.y0());
        if (O0 != null && xa7Var.b4() && xa7Var.C4() && !xa7Var.l3() && !xa7Var.A4() && !xa7Var.z4() && !xa7Var.k.media_unread && !xa7Var.S4() && ConnectionsManager.getInstance(i).getCurrentTime() - xa7Var.k.date < 604800 && ((pe2.n0(O0) || !pe2.T(O0)) && P0 != null && P0.participants_count <= gj7.w1(i).r4.d1.f() && !(xa7Var.k.action instanceof ccc))) {
            ?? tLMethod = new TLMethod();
            tLMethod.msg_id = xa7Var.j1();
            tLMethod.peer = gj7.w1(i).n1(xa7.E0(xa7Var.k));
            cic cicVar = xa7Var.k.from_id;
            if (cicVar != null) {
                j = cicVar.user_id;
            } else {
                j = 0;
            }
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new xe7(this, j, O0, (byte) 14), 64);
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
        kp4 kp4Var = this.a;
        if (kp4Var.getVisibility() == 0) {
            this.h = true;
            kp4Var.setVisibility(8);
            super.onMeasure(i, i2);
            kp4Var.getLayoutParams().width = getMeasuredWidth();
            kp4Var.setVisibility(0);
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

    public void setSeenCallback(ov2 ov2Var) {
        this.x = ov2Var;
    }
}
