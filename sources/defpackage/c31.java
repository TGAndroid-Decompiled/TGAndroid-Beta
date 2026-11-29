package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class c31 extends q21 {
    public final t49 a;
    public TextView b;
    public int c;

    public c31(Context context, wqb wqbVar) {
        super(context, wqbVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, dve.h(56.0f, 48.0f, 8388627));
        b31 b31Var = new b31(context, null, (byte) 0);
        b31Var.setDisablePaddingsOffset(true);
        this.b = b31Var;
        op7.i(b31Var);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, hm.L(8.0f), 0, hm.L(8.0f));
        addView(this.b, dve.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        asb.G(this.b, brb.xj, wqbVar);
        setTextColor(getThemedColor(brb.yj));
        setBackground(getThemedColor(brb.wj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        t49 t49Var = this.a;
        t49Var.f(i, i2, i3, null);
        for (String str : strArr) {
            t49Var.h(this.c, str);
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
        t49 t49Var = this.a;
        t49Var.setAutoRepeat(true);
        t49Var.g(36, 36, document);
        for (String str : strArr) {
            t49Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(dve.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public c31(int i, int i2, wqb wqbVar, Context context) {
        this(context, wqbVar);
        setBackground(i);
        setTextColor(i2);
    }
}
