package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class l31 extends z21 {
    public final db9 a;
    public TextView b;
    public int c;

    public l31(Context context, rxb rxbVar) {
        super(context, rxbVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, x2f.h(56.0f, 48.0f, 8388627));
        k31 k31Var = new k31(context, null, (byte) 0);
        k31Var.setDisablePaddingsOffset(true);
        this.b = k31Var;
        ov7.i(k31Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
        addView(this.b, x2f.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        xyb.G(this.b, vxb.pj, rxbVar);
        setTextColor(getThemedColor(vxb.qj));
        setBackground(getThemedColor(vxb.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        db9 db9Var = this.a;
        db9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            db9Var.h(this.c, str);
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
        db9 db9Var = this.a;
        db9Var.setAutoRepeat(true);
        db9Var.g(36, 36, document);
        for (String str : strArr) {
            db9Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(x2f.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public l31(int i, int i2, rxb rxbVar, Context context) {
        this(context, rxbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
