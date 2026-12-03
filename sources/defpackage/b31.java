package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class b31 extends p21 {
    public final o79 a;
    public TextView b;
    public int c;

    public b31(Context context, stb stbVar) {
        super(context, stbVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, sye.h(56.0f, 48.0f, 8388627));
        a31 a31Var = new a31(context, null, (byte) 0);
        a31Var.setDisablePaddingsOffset(true);
        this.b = a31Var;
        es7.i(a31Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
        addView(this.b, sye.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        uub.G(this.b, wtb.xj, stbVar);
        setTextColor(getThemedColor(wtb.yj));
        setBackground(getThemedColor(wtb.wj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        o79 o79Var = this.a;
        o79Var.f(i, i2, i3, null);
        for (String str : strArr) {
            o79Var.h(this.c, str);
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
        o79 o79Var = this.a;
        o79Var.setAutoRepeat(true);
        o79Var.g(36, 36, document);
        for (String str : strArr) {
            o79Var.h(this.c, str);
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

    public b31(int i, int i2, stb stbVar, Context context) {
        this(context, stbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
