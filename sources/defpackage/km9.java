package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class km9 extends FrameLayout {
    public final ff0 a;
    public final TextView b;
    public fm9 c;

    public km9(int i, z6c z6cVar, Context context) {
        super(context);
        this.a = new ff0(i, this, cn.M(24.0f), cn.M(10.0f), cn.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        f8c.X(textView, d7c.y8, z6cVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(cn.M(16.0f), 0, cn.M(68.0f), 0);
        addView(textView, eff.g());
    }

    public final ptc a(e eVar, long j, int i, byte[] bArr, int i2, cxc cxcVar) {
        fm9 fm9Var = this.c;
        if (fm9Var != null) {
            return fm9Var;
        }
        jm9 jm9Var = new jm9(eVar.getCurrentAccount(), eVar.getMessagesController().n1(j), i, bArr, new s69(this, (byte) 18), cxcVar);
        cn.h3(new s69(jm9Var, (byte) 19), 1000L);
        fm9 fm9Var2 = new fm9(eVar, new em9(jm9Var, (byte) 0), i2);
        this.c = fm9Var2;
        fm9Var2.j3.r = false;
        fm9Var2.l(new gm1(this, jm9Var, (byte) 10));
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
