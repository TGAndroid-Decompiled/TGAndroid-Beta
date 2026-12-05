package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ic9 extends FrameLayout {
    public final jd0 a;
    public final TextView b;
    public dc9 c;

    public ic9(int i, hvb hvbVar, Context context) {
        super(context);
        this.a = new jd0(i, this, pl.M(24.0f), pl.M(10.0f), pl.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        jwb.X(textView, lvb.E8, hvbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(pl.M(16.0f), 0, pl.M(68.0f), 0);
        addView(textView, j0f.g());
    }

    public final fhc a(e eVar, long j, int i, byte[] bArr, int i2, fkc fkcVar) {
        dc9 dc9Var = this.c;
        if (dc9Var != null) {
            return dc9Var;
        }
        hc9 hc9Var = new hc9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new l79(this, (byte) 5), fkcVar);
        pl.f3(new l79(hc9Var, (byte) 6), 1000L);
        dc9 dc9Var2 = new dc9(eVar, new cc9(hc9Var, (byte) 0), i2);
        this.c = dc9Var2;
        dc9Var2.g3.r = false;
        dc9Var2.j(new ck1(this, hc9Var, (byte) 10));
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
