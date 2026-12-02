package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class bb9 extends FrameLayout {
    public final id0 a;
    public final TextView b;
    public wa9 c;

    public bb9(int i, stb stbVar, Context context) {
        super(context);
        this.a = new id0(i, this, ol.M(24.0f), ol.M(10.0f), ol.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        vub.X(textView, xtb.E8, stbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(ol.M(16.0f), 0, ol.M(68.0f), 0);
        addView(textView, tye.g());
    }

    public final qfc a(e eVar, long j, int i, byte[] bArr, int i2, qic qicVar) {
        wa9 wa9Var = this.c;
        if (wa9Var != null) {
            return wa9Var;
        }
        ab9 ab9Var = new ab9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new ua9(this, (byte) 0), qicVar);
        ol.e3(new ua9(ab9Var, (byte) 1), 1000L);
        wa9 wa9Var2 = new wa9(eVar, new va9(ab9Var, (byte) 0), i2);
        this.c = wa9Var2;
        wa9Var2.g3.r = false;
        wa9Var2.j(new ck1(this, ab9Var, (byte) 10));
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
