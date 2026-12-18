package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ql9 extends FrameLayout {
    public final fe0 a;
    public final TextView b;
    public ll9 c;

    public ql9(int i, f6c f6cVar, Context context) {
        super(context);
        this.a = new fe0(i, this, cm.M(24.0f), cm.M(10.0f), cm.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        m7c.X(textView, j6c.y8, f6cVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(cm.M(16.0f), 0, cm.M(68.0f), 0);
        addView(textView, zdf.g());
    }

    public final qsc a(e eVar, long j, int i, byte[] bArr, int i2, yvc yvcVar) {
        ll9 ll9Var = this.c;
        if (ll9Var != null) {
            return ll9Var;
        }
        pl9 pl9Var = new pl9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new bb9(this, (byte) 11), yvcVar);
        cm.g3(new bb9(pl9Var, (byte) 12), 1000L);
        ll9 ll9Var2 = new ll9(eVar, new kl9(pl9Var, (byte) 0), i2);
        this.c = ll9Var2;
        ll9Var2.k3.r = false;
        ll9Var2.l(new kl1(this, pl9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - cm.M(11.0f);
        fe0 fe0Var = this.a;
        fe0Var.setBounds(width - ((int) fe0Var.c.d.f.a), cm.M(12.0f), getWidth() - cm.M(11.0f), cm.M(24.0f) + cm.M(12.0f));
        fe0Var.c(canvas);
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
