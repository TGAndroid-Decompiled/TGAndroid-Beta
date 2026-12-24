package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class d51 extends r41 {
    public final yj9 a;
    public TextView b;
    public int c;

    public d51(Context context, h8c h8cVar) {
        super(context, h8cVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, mgf.h(56.0f, 48.0f, 8388627));
        c51 c51Var = new c51(context, null, (byte) 0);
        c51Var.setDisablePaddingsOffset(true);
        this.b = c51Var;
        j38.i(c51Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, cn.M(8.0f), 0, cn.M(8.0f));
        addView(this.b, mgf.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        n9c.G(this.b, l8c.pj, h8cVar);
        setTextColor(getThemedColor(l8c.qj));
        setBackground(getThemedColor(l8c.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        yj9 yj9Var = this.a;
        yj9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            yj9Var.h(this.c, str);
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
        yj9 yj9Var = this.a;
        yj9Var.setAutoRepeat(true);
        yj9Var.g(36, 36, document);
        for (String str : strArr) {
            yj9Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(mgf.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public d51(int i, int i2, h8c h8cVar, Context context) {
        this(context, h8cVar);
        setBackground(i);
        setTextColor(i2);
    }
}
