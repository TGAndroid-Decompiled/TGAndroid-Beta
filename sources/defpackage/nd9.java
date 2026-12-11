package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class nd9 extends FrameLayout {
    public final td0 a;
    public final TextView b;
    public id9 c;

    public nd9(int i, ewb ewbVar, Context context) {
        super(context);
        this.a = new td0(i, this, am.M(24.0f), am.M(10.0f), am.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        hxb.X(textView, jwb.E8, ewbVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(am.M(16.0f), 0, am.M(68.0f), 0);
        addView(textView, b1f.g());
    }

    public final whc a(e eVar, long j, int i, byte[] bArr, int i2, xkc xkcVar) {
        id9 id9Var = this.c;
        if (id9Var != null) {
            return id9Var;
        }
        md9 md9Var = new md9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new b59(this, (byte) 8), xkcVar);
        am.g3(new b59(md9Var, (byte) 9), 1000L);
        id9 id9Var2 = new id9(eVar, new hd9(md9Var, (byte) 0), i2);
        this.c = id9Var2;
        id9Var2.h3.r = false;
        id9Var2.j(new lk1(this, md9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - am.M(11.0f);
        td0 td0Var = this.a;
        td0Var.setBounds(width - ((int) td0Var.c.d.f.a), am.M(12.0f), getWidth() - am.M(11.0f), am.M(24.0f) + am.M(12.0f));
        td0Var.c(canvas);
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
