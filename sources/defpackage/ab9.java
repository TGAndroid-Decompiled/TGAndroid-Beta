package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ab9 extends FrameLayout {
    public final id0 a;
    public final TextView b;
    public va9 c;

    public ab9(int i, rtb rtbVar, Context context) {
        super(context);
        this.a = new id0(i, this, ol.M(24.0f), ol.M(10.0f), ol.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        uub.X(textView, wtb.E8, rtbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(ol.M(16.0f), 0, ol.M(68.0f), 0);
        addView(textView, sye.g());
    }

    public final pfc a(e eVar, long j, int i, byte[] bArr, int i2, pic picVar) {
        va9 va9Var = this.c;
        if (va9Var != null) {
            return va9Var;
        }
        za9 za9Var = new za9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new ta9(this, (byte) 0), picVar);
        ol.e3(new ta9(za9Var, (byte) 1), 1000L);
        va9 va9Var2 = new va9(eVar, new ua9(za9Var, (byte) 0), i2);
        this.c = va9Var2;
        va9Var2.g3.r = false;
        va9Var2.j(new ck1(this, za9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - ol.M(11.0f);
        id0 id0Var = this.a;
        id0Var.setBounds(width - ((int) id0Var.c.d.f.a), ol.M(12.0f), getWidth() - ol.M(11.0f), ol.M(24.0f) + ol.M(12.0f));
        id0Var.c(canvas);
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
