package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class d21 extends r11 {
    public final m49 a;
    public TextView b;
    public int c;

    public d21(Context context, kqb kqbVar) {
        super(context, kqbVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, que.h(56.0f, 48.0f, 8388627));
        c21 c21Var = new c21(context, null, (byte) 0);
        c21Var.setDisablePaddingsOffset(true);
        this.b = c21Var;
        ep7.i(c21Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        addView(this.b, que.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        nrb.G(this.b, pqb.xj, kqbVar);
        setTextColor(getThemedColor(pqb.yj));
        setBackground(getThemedColor(pqb.wj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        m49 m49Var = this.a;
        m49Var.f(i, i2, i3, null);
        for (String str : strArr) {
            m49Var.h(this.c, str);
        }
    }

    @Override
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final void h(int i, String... strArr) {
        g(i, 32, 32, strArr);
    }

    public final void i(TLRPC.Document document, String... strArr) {
        m49 m49Var = this.a;
        m49Var.setAutoRepeat(true);
        m49Var.g(36, 36, document);
        for (String str : strArr) {
            m49Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(que.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public d21(int i, int i2, kqb kqbVar, Context context) {
        this(context, kqbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
