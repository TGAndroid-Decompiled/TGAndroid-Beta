package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class d21 extends r11 {
    public final s59 a;
    public TextView b;
    public int c;

    public d21(Context context, trb trbVar) {
        super(context, trbVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, rwe.h(56.0f, 48.0f, 8388627));
        c21 c21Var = new c21(context, null, (byte) 0);
        c21Var.setDisablePaddingsOffset(true);
        this.b = c21Var;
        lq7.i(c21Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, hl.M(8.0f), 0, hl.M(8.0f));
        addView(this.b, rwe.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        vsb.G(this.b, xrb.xj, trbVar);
        setTextColor(getThemedColor(xrb.yj));
        setBackground(getThemedColor(xrb.wj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        s59 s59Var = this.a;
        s59Var.f(i, i2, i3, null);
        for (String str : strArr) {
            s59Var.h(this.c, str);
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
        s59 s59Var = this.a;
        s59Var.setAutoRepeat(true);
        s59Var.g(36, 36, document);
        for (String str : strArr) {
            s59Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(rwe.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public d21(int i, int i2, trb trbVar, Context context) {
        this(context, trbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
