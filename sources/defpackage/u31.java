package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class u31 extends j31 {
    public final sa9 a;
    public TextView b;
    public int c;

    public u31(Context context, wie wieVar) {
        super(context, wieVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, nqh.h(56.0f, 48.0f, 8388627));
        ik ikVar = new ik(context, null, (byte) 2);
        ikVar.setDisablePaddingsOffset(true);
        this.b = ikVar;
        yv7.i(ikVar);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        addView(this.b, nqh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        cke.G(this.b, aje.pj, wieVar);
        setTextColor(getThemedColor(aje.qj));
        setBackground(getThemedColor(aje.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        sa9 sa9Var = this.a;
        sa9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            sa9Var.h(this.c, str);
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
        sa9 sa9Var = this.a;
        sa9Var.setAutoRepeat(true);
        sa9Var.g(36, 36, document);
        for (String str : strArr) {
            sa9Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(nqh.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public u31(int i, int i2, wie wieVar, Context context) {
        this(context, wieVar);
        setBackground(i);
        setTextColor(i2);
    }
}
