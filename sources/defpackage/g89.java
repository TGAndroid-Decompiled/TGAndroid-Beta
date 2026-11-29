package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class g89 extends FrameLayout {
    public final ld0 a;
    public final TextView b;
    public b89 c;

    public g89(int i, wqb wqbVar, Context context) {
        super(context);
        this.a = new ld0(i, this, hm.L(24.0f), hm.L(10.0f), hm.N(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        asb.X(textView, brb.E8, wqbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(hm.L(16.0f), 0, hm.L(68.0f), 0);
        addView(textView, dve.g());
    }

    public final scc a(e eVar, long j, int i, byte[] bArr, int i2, rfc rfcVar) {
        b89 b89Var = this.c;
        if (b89Var != null) {
            return b89Var;
        }
        f89 f89Var = new f89(eVar.getCurrentAccount(), eVar.getMessagesController().k1(j), i, bArr, new aj8(this, (byte) 28), rfcVar);
        hm.d3(new aj8(f89Var, (byte) 29), 1000L);
        b89 b89Var2 = new b89(eVar, new a89(f89Var, (byte) 0), i2);
        this.c = b89Var2;
        b89Var2.g3.r = false;
        b89Var2.j(new ck1(this, f89Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - hm.L(11.0f);
        ld0 ld0Var = this.a;
        ld0Var.setBounds(width - ((int) ld0Var.c.d.f.a), hm.L(12.0f), getWidth() - hm.L(11.0f), hm.L(24.0f) + hm.L(12.0f));
        ld0Var.c(canvas);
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
