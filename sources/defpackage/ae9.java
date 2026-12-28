package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ae9 extends FrameLayout {
    public final ke0 a;
    public final TextView b;
    public vd9 c;

    public ae9(int i, wie wieVar, Context context) {
        super(context);
        this.a = new ke0(i, this, nm.M(24.0f), nm.M(10.0f), nm.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        cke.X(textView, aje.y8, wieVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(nm.M(16.0f), 0, nm.M(68.0f), 0);
        addView(textView, nqh.g());
    }

    public final t4f a(e eVar, long j, int i, byte[] bArr, int i2, d8f d8fVar) {
        vd9 vd9Var = this.c;
        if (vd9Var != null) {
            return vd9Var;
        }
        zd9 zd9Var = new zd9(eVar.getCurrentAccount(), eVar.getMessagesController().n1(j), i, bArr, new qy8(this, (byte) 19), d8fVar);
        nm.i3(new qy8(zd9Var, (byte) 20), 1000L);
        vd9 vd9Var2 = new vd9(eVar, new ud9(zd9Var, (byte) 0), i2);
        this.c = vd9Var2;
        vd9Var2.j3.r = false;
        vd9Var2.l(new rk1(this, zd9Var, (byte) 11));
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
