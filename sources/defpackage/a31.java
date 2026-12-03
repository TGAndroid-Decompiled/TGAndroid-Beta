package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class a31 extends o21 {
    public final n79 a;
    public TextView b;
    public int c;

    public a31(Context context, rtb rtbVar) {
        super(context, rtbVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, sye.h(56.0f, 48.0f, 8388627));
        z21 z21Var = new z21(context, null, (byte) 0);
        z21Var.setDisablePaddingsOffset(true);
        this.b = z21Var;
        ds7.i(z21Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, ol.M(8.0f), 0, ol.M(8.0f));
        addView(this.b, sye.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        uub.G(this.b, wtb.xj, rtbVar);
        setTextColor(getThemedColor(wtb.yj));
        setBackground(getThemedColor(wtb.wj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        n79 n79Var = this.a;
        n79Var.f(i, i2, i3, null);
        for (String str : strArr) {
            n79Var.h(this.c, str);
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
        n79 n79Var = this.a;
        n79Var.setAutoRepeat(true);
        n79Var.g(36, 36, document);
        for (String str : strArr) {
            n79Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(sye.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public a31(int i, int i2, rtb rtbVar, Context context) {
        this(context, rtbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
