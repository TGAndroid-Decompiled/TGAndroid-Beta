package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class bb9 extends FrameLayout {
    public final jd0 a;
    public final TextView b;
    public wa9 c;

    public bb9(int i, stb stbVar, Context context) {
        super(context);
        this.a = new jd0(i, this, pl.M(24.0f), pl.M(10.0f), pl.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        uub.X(textView, wtb.E8, stbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(pl.M(16.0f), 0, pl.M(68.0f), 0);
        addView(textView, sye.g());
    }

    public final qfc a(e eVar, long j, int i, byte[] bArr, int i2, qic qicVar) {
        wa9 wa9Var = this.c;
        if (wa9Var != null) {
            return wa9Var;
        }
        ab9 ab9Var = new ab9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new n99(this, (byte) 1), qicVar);
        pl.f3(new n99(ab9Var, (byte) 2), 1000L);
        wa9 wa9Var2 = new wa9(eVar, new va9(ab9Var, (byte) 0), i2);
        this.c = wa9Var2;
        wa9Var2.g3.r = false;
        wa9Var2.j(new dk1(this, ab9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - pl.M(11.0f);
        jd0 jd0Var = this.a;
        jd0Var.setBounds(width - ((int) jd0Var.c.d.f.a), pl.M(12.0f), getWidth() - pl.M(11.0f), pl.M(24.0f) + pl.M(12.0f));
        jd0Var.c(canvas);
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
