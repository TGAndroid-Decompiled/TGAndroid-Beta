package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class l31 extends z21 {
    public final ca9 a;
    public TextView b;
    public int c;

    public l31(Context context, ewb ewbVar) {
        super(context, ewbVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, b1f.h(56.0f, 48.0f, 8388627));
        k31 k31Var = new k31(context, null, (byte) 0);
        k31Var.setDisablePaddingsOffset(true);
        this.b = k31Var;
        ru7.i(k31Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
        addView(this.b, b1f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        hxb.G(this.b, jwb.vj, ewbVar);
        setTextColor(getThemedColor(jwb.wj));
        setBackground(getThemedColor(jwb.uj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        ca9 ca9Var = this.a;
        ca9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            ca9Var.h(this.c, str);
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
        ca9 ca9Var = this.a;
        ca9Var.setAutoRepeat(true);
        ca9Var.g(36, 36, document);
        for (String str : strArr) {
            ca9Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(b1f.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public l31(int i, int i2, ewb ewbVar, Context context) {
        this(context, ewbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
