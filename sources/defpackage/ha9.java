package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ha9 extends FrameLayout {
    public final fe0 a;
    public final TextView b;
    public ca9 c;

    public ha9(int i, wue wueVar, Context context) {
        super(context);
        this.a = new fe0(i, this, pm.M(24.0f), pm.M(10.0f), pm.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        bwe.X(textView, ave.y8, wueVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(pm.M(16.0f), 0, pm.M(68.0f), 0);
        addView(textView, g2i.g());
    }

    public final pgf a(e eVar, long j, int i, byte[] bArr, int i2, yjf yjfVar) {
        ca9 ca9Var = this.c;
        if (ca9Var != null) {
            return ca9Var;
        }
        ga9 ga9Var = new ga9(eVar.getCurrentAccount(), eVar.getMessagesController().n1(j), i, bArr, new nv8(this, (byte) 18), yjfVar);
        pm.i3(new nv8(ga9Var, (byte) 19), 1000L);
        ca9 ca9Var2 = new ca9(eVar, new ba9(ga9Var, (byte) 0), i2);
        this.c = ca9Var2;
        ca9Var2.j3.r = false;
        ca9Var2.l(new ak1(this, ga9Var, (byte) 12));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - pm.M(11.0f);
        fe0 fe0Var = this.a;
        fe0Var.setBounds(width - ((int) fe0Var.c.d.f.a), pm.M(12.0f), getWidth() - pm.M(11.0f), pm.M(24.0f) + pm.M(12.0f));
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
