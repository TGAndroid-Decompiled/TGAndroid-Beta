package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class rc9 extends FrameLayout {
    public final od0 a;
    public final TextView b;
    public mc9 c;

    public rc9(int i, nvb nvbVar, Context context) {
        super(context);
        this.a = new od0(i, this, ul.M(24.0f), ul.M(10.0f), ul.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        qwb.X(textView, svb.E8, nvbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(ul.M(16.0f), 0, ul.M(68.0f), 0);
        addView(textView, n0f.g());
    }

    public final mhc a(e eVar, long j, int i, byte[] bArr, int i2, mkc mkcVar) {
        mc9 mc9Var = this.c;
        if (mc9Var != null) {
            return mc9Var;
        }
        qc9 qc9Var = new qc9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new u79(this, (byte) 5), mkcVar);
        ul.f3(new u79(qc9Var, (byte) 6), 1000L);
        mc9 mc9Var2 = new mc9(eVar, new lc9(qc9Var, (byte) 0), i2);
        this.c = mc9Var2;
        mc9Var2.h3.r = false;
        mc9Var2.j(new ik1(this, qc9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - ul.M(11.0f);
        od0 od0Var = this.a;
        od0Var.setBounds(width - ((int) od0Var.c.d.f.a), ul.M(12.0f), getWidth() - ul.M(11.0f), ul.M(24.0f) + ul.M(12.0f));
        od0Var.c(canvas);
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
