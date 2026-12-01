package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ia9 extends FrameLayout {
    public final vc0 a;
    public final TextView b;
    public da9 c;

    public ia9(int i, ysb ysbVar, Context context) {
        super(context);
        this.a = new vc0(i, this, gl.M(24.0f), gl.M(10.0f), gl.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        aub.X(textView, ctb.E8, ysbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(gl.M(16.0f), 0, gl.M(68.0f), 0);
        addView(textView, uxe.g());
    }

    public final tec a(e eVar, long j, int i, byte[] bArr, int i2, shc shcVar) {
        da9 da9Var = this.c;
        if (da9Var != null) {
            return da9Var;
        }
        ha9 ha9Var = new ha9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new dl8(this, (byte) 29), shcVar);
        gl.e3(new ba9(ha9Var, (byte) 0), 1000L);
        da9 da9Var2 = new da9(eVar, new ca9(ha9Var, (byte) 0), i2);
        this.c = da9Var2;
        da9Var2.g3.r = false;
        da9Var2.j(new pj1(this, ha9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - gl.M(11.0f);
        vc0 vc0Var = this.a;
        vc0Var.setBounds(width - ((int) vc0Var.c.d.f.a), gl.M(12.0f), getWidth() - gl.M(11.0f), gl.M(24.0f) + gl.M(12.0f));
        vc0Var.c(canvas);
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
