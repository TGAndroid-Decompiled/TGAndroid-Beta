package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class i31 extends w21 {
    public final fd9 a;
    public TextView b;
    public int c;

    public i31(Context context, k0c k0cVar) {
        super(context, k0cVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, n6f.h(56.0f, 48.0f, 8388627));
        h31 h31Var = new h31(context, null, (byte) 0);
        h31Var.setDisablePaddingsOffset(true);
        this.b = h31Var;
        xw7.i(h31Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        addView(this.b, n6f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        r1c.G(this.b, p0c.pj, k0cVar);
        setTextColor(getThemedColor(p0c.qj));
        setBackground(getThemedColor(p0c.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        fd9 fd9Var = this.a;
        fd9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            fd9Var.h(this.c, str);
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
        fd9 fd9Var = this.a;
        fd9Var.setAutoRepeat(true);
        fd9Var.g(36, 36, document);
        for (String str : strArr) {
            fd9Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(n6f.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public i31(int i, int i2, k0c k0cVar, Context context) {
        this(context, k0cVar);
        setBackground(i);
        setTextColor(i2);
    }
}
