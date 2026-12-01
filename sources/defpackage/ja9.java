package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ja9 extends FrameLayout {
    public final vc0 a;
    public final TextView b;
    public ea9 c;

    public ja9(int i, atb atbVar, Context context) {
        super(context);
        this.a = new vc0(i, this, gl.M(24.0f), gl.M(10.0f), gl.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        cub.X(textView, etb.E8, atbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(gl.M(16.0f), 0, gl.M(68.0f), 0);
        addView(textView, vxe.g());
    }

    public final vec a(e eVar, long j, int i, byte[] bArr, int i2, vhc vhcVar) {
        ea9 ea9Var = this.c;
        if (ea9Var != null) {
            return ea9Var;
        }
        ia9 ia9Var = new ia9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new v89(this, (byte) 1), vhcVar);
        gl.e3(new v89(ia9Var, (byte) 2), 1000L);
        ea9 ea9Var2 = new ea9(eVar, new da9(ia9Var, (byte) 0), i2);
        this.c = ea9Var2;
        ea9Var2.g3.r = false;
        ea9Var2.j(new pj1(this, ia9Var, (byte) 10));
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
