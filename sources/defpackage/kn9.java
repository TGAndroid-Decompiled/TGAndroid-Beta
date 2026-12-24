package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class kn9 extends FrameLayout {
    public final ff0 a;
    public final TextView b;
    public fn9 c;

    public kn9(int i, h8c h8cVar, Context context) {
        super(context);
        this.a = new ff0(i, this, cn.M(24.0f), cn.M(10.0f), cn.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        n9c.X(textView, l8c.y8, h8cVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(cn.M(16.0f), 0, cn.M(68.0f), 0);
        addView(textView, mgf.g());
    }

    public final yuc a(e eVar, long j, int i, byte[] bArr, int i2, kyc kycVar) {
        fn9 fn9Var = this.c;
        if (fn9Var != null) {
            return fn9Var;
        }
        jn9 jn9Var = new jn9(eVar.getCurrentAccount(), eVar.getMessagesController().m1(j), i, bArr, new h99(this, (byte) 16), kycVar);
        cn.h3(new h99(jn9Var, (byte) 17), 1000L);
        fn9 fn9Var2 = new fn9(eVar, new en9(jn9Var, (byte) 0), i2);
        this.c = fn9Var2;
        fn9Var2.j3.r = false;
        fn9Var2.l(new im1(this, jn9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - cn.M(11.0f);
        ff0 ff0Var = this.a;
        ff0Var.setBounds(width - ((int) ff0Var.c.d.f.a), cn.M(12.0f), getWidth() - cn.M(11.0f), cn.M(24.0f) + cn.M(12.0f));
        ff0Var.c(canvas);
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
