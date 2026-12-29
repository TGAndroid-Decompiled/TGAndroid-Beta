package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public class v31 extends k31 {
    public final lc9 a;
    public TextView b;
    public int c;

    public v31(Context context, ule uleVar) {
        super(context, uleVar);
        ?? imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView((View) imageView, euh.h(56.0f, 48.0f, 8388627));
        ik ikVar = new ik(context, null, (byte) 2);
        ikVar.setDisablePaddingsOffset(true);
        this.b = ikVar;
        ex7.i(ikVar);
        this.b.setSingleLine();
        this.b.setTypeface(Typeface.SANS_SERIF);
        this.b.setTextSize(1, 15.0f);
        this.b.setEllipsize(TextUtils.TruncateAt.END);
        this.b.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
        addView(this.b, euh.i(-2.0f, -2.0f, 8388627, 56.0f, 0.0f, 16.0f, 0.0f));
        ane.G(this.b, yle.pj, uleVar);
        setTextColor(getThemedColor(yle.qj));
        setBackground(getThemedColor(yle.oj));
    }

    public final void g(int i, int i2, int i3, String... strArr) {
        lc9 lc9Var = this.a;
        lc9Var.f(i, i2, i3, null);
        for (String str : strArr) {
            lc9Var.h(this.c, str);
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
        lc9 lc9Var = this.a;
        lc9Var.setAutoRepeat(true);
        lc9Var.g(36, 36, document);
        for (String str : strArr) {
            lc9Var.h(this.c, str);
        }
    }

    @Override
    public final void onShow() {
        super.onShow();
        this.a.d();
    }

    public void setIconPaddingBottom(int i) {
        this.a.setLayoutParams(euh.i(56.0f, 48 - i, 8388627, 0.0f, 0.0f, 0.0f, i));
    }

    public void setTextColor(int i) {
        this.c = i;
        this.b.setTextColor(i);
    }

    public v31(int i, int i2, ule uleVar, Context context) {
        this(context, uleVar);
        setBackground(i);
        setTextColor(i2);
    }
}
