package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class qg9 extends FrameLayout {
    public final ud0 a;
    public final TextView b;
    public lg9 c;

    public qg9(int i, k0c k0cVar, Context context) {
        super(context);
        this.a = new ud0(i, this, bm.M(24.0f), bm.M(10.0f), bm.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        r1c.X(textView, p0c.y8, k0cVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(bm.M(16.0f), 0, bm.M(68.0f), 0);
        addView(textView, o6f.g());
    }

    public final pmc a(e eVar, long j, int i, byte[] bArr, int i2, cqc cqcVar) {
        lg9 lg9Var = this.c;
        if (lg9Var != null) {
            return lg9Var;
        }
        pg9 pg9Var = new pg9(eVar.getCurrentAccount(), eVar.getMessagesController().l1(j), i, bArr, new j69(this, (byte) 9), cqcVar);
        bm.h3(new j69(pg9Var, (byte) 10), 1000L);
        lg9 lg9Var2 = new lg9(eVar, new kg9(pg9Var, (byte) 0), i2);
        this.c = lg9Var2;
        lg9Var2.g3.r = false;
        lg9Var2.l(new lk1(this, pg9Var, (byte) 10));
        return this.c;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int width = getWidth() - bm.M(11.0f);
        ud0 ud0Var = this.a;
        ud0Var.setBounds(width - ((int) ud0Var.c.d.f.a), bm.M(12.0f), getWidth() - bm.M(11.0f), bm.M(24.0f) + bm.M(12.0f));
        ud0Var.c(canvas);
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
