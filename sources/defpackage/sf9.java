package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class sf9 extends FrameLayout {
    public final ke0 a;
    public final TextView b;
    public nf9 c;

    public sf9(int i, ule uleVar, Context context) {
        super(context);
        this.a = new ke0(i, this, nm.M(24.0f), nm.M(10.0f), nm.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        ane.X(textView, yle.y8, uleVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(nm.M(16.0f), 0, nm.M(68.0f), 0);
        addView(textView, euh.g());
    }

    public final l8f a(e eVar, long j, int i, byte[] bArr, int i2, ubf ubfVar) {
        nf9 nf9Var = this.c;
        if (nf9Var != null) {
            return nf9Var;
        }
        rf9 rf9Var = new rf9(eVar.getCurrentAccount(), eVar.getMessagesController().n1(j), i, bArr, new gz8(this, (byte) 21), ubfVar);
        nm.i3(new gz8(rf9Var, (byte) 22), 1000L);
        nf9 nf9Var2 = new nf9(eVar, new mf9(rf9Var, (byte) 0), i2);
        this.c = nf9Var2;
        nf9Var2.j3.r = false;
        nf9Var2.l(new sk1(this, rf9Var, (byte) 11));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - nm.M(11.0f);
        ke0 ke0Var = this.a;
        ke0Var.setBounds(width - ((int) ke0Var.c.d.f.a), nm.M(12.0f), getWidth() - nm.M(11.0f), nm.M(24.0f) + nm.M(12.0f));
        ke0Var.c(canvas);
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
