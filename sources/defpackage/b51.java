package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class b51 extends p41 {
    public final yi9 a;
    public TextView b;
    public int c;

    public b51(Context context, z6c z6cVar) {
        super(context, z6cVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, eff.h(56.0f, 48.0f, 8388627));
        a51 a51Var = new a51(context, null, (byte) 0);
        a51Var.setDisablePaddingsOffset(true);
        this.b = a51Var;
        v28.i(a51Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        addView(this.b, eff.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        f8c.G(this.b, d7c.pj, z6cVar);
        setTextColor(getThemedColor(d7c.qj));
        setBackground(getThemedColor(d7c.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        yi9 yi9Var = this.a;
        yi9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            yi9Var.h(this.c, str);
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
        yi9 yi9Var = this.a;
        yi9Var.setAutoRepeat(true);
        yi9Var.g(36, 36, document);
        for (String str : strArr) {
            yi9Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(eff.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public b51(int i, int i2, z6c z6cVar, Context context) {
        this(context, z6cVar);
        setBackground(i);
        setTextColor(i2);
    }
}
