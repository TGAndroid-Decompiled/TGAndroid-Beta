package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class pe9 extends FrameLayout {
    public final ud0 a;
    public final TextView b;
    public ke9 c;

    public pe9(int i, rxb rxbVar, Context context) {
        super(context);
        this.a = new ud0(i, this, bm.M(24.0f), bm.M(10.0f), bm.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        xyb.X(textView, vxb.y8, rxbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(bm.M(16.0f), 0, bm.M(68.0f), 0);
        addView(textView, x2f.g());
    }

    public final pjc a(e eVar, long j, int i, byte[] bArr, int i2, qmc qmcVar) {
        ke9 ke9Var = this.c;
        if (ke9Var != null) {
            return ke9Var;
        }
        oe9 oe9Var = new oe9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new f49(this, (byte) 10), qmcVar);
        bm.g3(new f49(oe9Var, (byte) 11), 1000L);
        ke9 ke9Var2 = new ke9(eVar, new je9(oe9Var, (byte) 0), i2);
        this.c = ke9Var2;
        ke9Var2.h3.r = false;
        ke9Var2.k(new ok1(this, oe9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - bm.M(11.0f);
        ud0 ud0Var = this.a;
        ud0Var.setBounds(width - ((int) ud0Var.c.d.f.a), bm.M(12.0f), getWidth() - bm.M(11.0f), bm.M(24.0f) + bm.M(12.0f));
        ud0Var.c(canvas);
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.b();
    }

    public void setText(String str) {
        this.b.setText(str);
    }
}
