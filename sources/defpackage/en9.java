package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class en9 extends FrameLayout {
    public final df0 a;
    public final TextView b;
    public zm9 c;

    public en9(int i, krd krdVar, Context context) {
        super(context);
        this.a = new df0(i, this, an.M(24.0f), an.M(10.0f), an.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        qsd.X(textView, ord.y8, krdVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(an.M(16.0f), 0, an.M(68.0f), 0);
        addView(textView, tzg.g());
    }

    public final cee a(e eVar, long j, int i, byte[] bArr, int i2, qhe qheVar) {
        zm9 zm9Var = this.c;
        if (zm9Var != null) {
            return zm9Var;
        }
        dn9 dn9Var = new dn9(eVar.getCurrentAccount(), eVar.getMessagesController().n1(j), i, bArr, new d99(this, (byte) 16), qheVar);
        an.i3(new d99(dn9Var, (byte) 17), 1000L);
        zm9 zm9Var2 = new zm9(eVar, new ym9(dn9Var, (byte) 0), i2);
        this.c = zm9Var2;
        zm9Var2.j3.r = false;
        zm9Var2.l(new cm1(this, dn9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - an.M(11.0f);
        df0 df0Var = this.a;
        df0Var.setBounds(width - ((int) df0Var.c.d.f.a), an.M(12.0f), getWidth() - an.M(11.0f), an.M(24.0f) + an.M(12.0f));
        df0Var.c(canvas);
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
