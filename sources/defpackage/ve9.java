package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.e;
public final class ve9 extends FrameLayout {
    public final ud0 a;
    public final TextView b;
    public qe9 c;

    public ve9(int i, cyb cybVar, Context context) {
        super(context);
        this.a = new ud0(i, this, bm.M(24.0f), bm.M(10.0f), bm.O(1.0f));
        TextView textView = new TextView(context);
        this.b = textView;
        izb.X(textView, gyb.y8, cybVar);
        textView.setLines(1);
        textView.setSingleLine(true);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextSize(1, 16.0f);
        setPadding(bm.M(16.0f), 0, bm.M(68.0f), 0);
        addView(textView, l3f.g());
    }

    public final akc a(e eVar, long j, int i, byte[] bArr, int i2, cnc cncVar) {
        qe9 qe9Var = this.c;
        if (qe9Var != null) {
            return qe9Var;
        }
        ue9 ue9Var = new ue9(eVar.getCurrentAccount(), eVar.getMessagesController().j1(j), i, bArr, new j49(this, (byte) 11), cncVar);
        bm.g3(new j49(ue9Var, (byte) 12), 1000L);
        qe9 qe9Var2 = new qe9(eVar, new pe9(ue9Var, (byte) 0), i2);
        this.c = qe9Var2;
        qe9Var2.h3.r = false;
        qe9Var2.k(new ok1(this, ue9Var, (byte) 10));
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
