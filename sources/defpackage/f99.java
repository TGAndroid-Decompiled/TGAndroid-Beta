package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class f99 extends FrameLayout {
    public final lc0 a;
    public final TextView b;
    public a99 c;

    public f99(int i, trb trbVar, Context context) {
        super(context);
        this.a = new lc0(i, this, hl.M(24.0f), hl.M(10.0f), hl.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        vsb.X(textView, xrb.E8, trbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(hl.M(16.0f), 0, hl.M(68.0f), 0);
        addView(textView, rwe.g());
    }

    public final odc a(e eVar, long j, int i, byte[] bArr, int i2, ngc ngcVar) {
        a99 a99Var = this.c;
        if (a99Var != null) {
            return a99Var;
        }
        e99 e99Var = new e99(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new hk8(this, (byte) 27), ngcVar);
        hl.e3(new hk8(e99Var, (byte) 28), 1000L);
        a99 a99Var2 = new a99(eVar, new z89(e99Var, (byte) 0), i2);
        this.c = a99Var2;
        a99Var2.g3.r = false;
        a99Var2.j(new dj1(this, e99Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - hl.M(11.0f);
        lc0 lc0Var = this.a;
        lc0Var.setBounds(width - ((int) lc0Var.c.d.f.a), hl.M(12.0f), getWidth() - hl.M(11.0f), hl.M(24.0f) + hl.M(12.0f));
        lc0Var.c(canvas);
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
