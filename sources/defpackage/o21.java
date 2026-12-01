package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class o21 extends c21 {
    public final w69 a;
    public TextView b;
    public int c;

    public o21(Context context, atb atbVar) {
        super(context, atbVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, vxe.h(56.0f, 48.0f, 8388627));
        n21 n21Var = new n21(context, null, (byte) 0);
        n21Var.setDisablePaddingsOffset(true);
        this.b = n21Var;
        or7.i(n21Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
        addView(this.b, vxe.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        cub.G(this.b, etb.xj, atbVar);
        setTextColor(getThemedColor(etb.yj));
        setBackground(getThemedColor(etb.wj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        w69 w69Var = this.a;
        w69Var.f(i, i2, i3, null);
        for (String str : strArr) {
            w69Var.h(this.c, str);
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
        w69 w69Var = this.a;
        w69Var.setAutoRepeat(true);
        w69Var.g(36, 36, document);
        for (String str : strArr) {
            w69Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(vxe.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public o21(int i, int i2, atb atbVar, Context context) {
        this(context, atbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
