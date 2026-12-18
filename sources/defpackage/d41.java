package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class d41 extends r31 {
    public final ei9 a;
    public TextView b;
    public int c;

    public d41(Context context, f6c f6cVar) {
        super(context, f6cVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, zdf.h(56.0f, 48.0f, 8388627));
        c41 c41Var = new c41(context, null, (byte) 0);
        c41Var.setDisablePaddingsOffset(true);
        this.b = c41Var;
        v18.i(c41Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
        addView(this.b, zdf.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        m7c.G(this.b, j6c.pj, f6cVar);
        setTextColor(getThemedColor(j6c.qj));
        setBackground(getThemedColor(j6c.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        ei9 ei9Var = this.a;
        ei9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            ei9Var.h(this.c, str);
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
        ei9 ei9Var = this.a;
        ei9Var.setAutoRepeat(true);
        ei9Var.g(36, 36, document);
        for (String str : strArr) {
            ei9Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(zdf.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public d41(int i, int i2, f6c f6cVar, Context context) {
        this(context, f6cVar);
        setBackground(i);
        setTextColor(i2);
    }
}
