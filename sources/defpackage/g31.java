package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class g31 extends u21 {
    public final g99 a;
    public TextView b;
    public int c;

    public g31(Context context, nvb nvbVar) {
        super(context, nvbVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, n0f.h(56.0f, 48.0f, 8388627));
        f31 f31Var = new f31(context, null, (byte) 0);
        f31Var.setDisablePaddingsOffset(true);
        this.b = f31Var;
        yt7.i(f31Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, ul.M(8.0f), 0, ul.M(8.0f));
        addView(this.b, n0f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        qwb.G(this.b, svb.vj, nvbVar);
        setTextColor(getThemedColor(svb.wj));
        setBackground(getThemedColor(svb.uj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        g99 g99Var = this.a;
        g99Var.f(i, i2, i3, null);
        for (String str : strArr) {
            g99Var.h(this.c, str);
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
        g99 g99Var = this.a;
        g99Var.setAutoRepeat(true);
        g99Var.g(36, 36, document);
        for (String str : strArr) {
            g99Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(n0f.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public g31(int i, int i2, nvb nvbVar, Context context) {
        this(context, nvbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
