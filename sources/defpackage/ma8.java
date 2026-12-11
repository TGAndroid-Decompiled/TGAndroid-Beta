package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class ma8 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final lf0 d;

    public ma8(Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        int i5;
        float f3;
        float f4;
        int i6;
        float f5;
        float f6;
        lf0 lf0Var = new lf0(context);
        this.d = lf0Var;
        lf0Var.getImageReceiver().q0(am.M(8.0f));
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(lf0Var, b1f.d(100, 100.0f, i, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i7 = jwb.G6;
        hxb.X(textView, i7, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(am.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        boolean z = jh6.a0;
        if (z) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i8 = i3 | 48;
        if (z) {
            f = 10.0f;
        } else {
            f = 123.0f;
        }
        if (z) {
            f2 = 123.0f;
        } else {
            f2 = 10.0f;
        }
        addView(textView, b1f.d(-1, -2.0f, i8, f, 9.0f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        hxb.X(textView2, i7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        if (jh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView2.setGravity(i4 | 48);
        boolean z2 = jh6.a0;
        if (z2) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i9 = i5 | 48;
        if (z2) {
            f3 = 10.0f;
        } else {
            f3 = 123.0f;
        }
        if (z2) {
            f4 = 123.0f;
        } else {
            f4 = 10.0f;
        }
        addView(textView2, b1f.d(-1, -2.0f, i9, f3, 33.0f, f4, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        hxb.X(textView3, jwb.z6, null);
        zr8.w(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        if (jh6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        textView3.setGravity(i6 | 48);
        boolean z3 = jh6.a0;
        int i10 = (z3 ? 5 : 3) | 48;
        if (z3) {
            f5 = 10.0f;
        } else {
            f5 = 123.0f;
        }
        if (z3) {
            f6 = 123.0f;
        } else {
            f6 = 10.0f;
        }
        addView(textView3, b1f.d(-1, -2.0f, i10, f5, 90.0f, f6, 9.0f));
    }

    public final void a(String str, String str2, TLRPC.WebDocument webDocument, String str3, Object obj) {
        int min;
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        float f3;
        float f4;
        float f5;
        float f6;
        TextView textView = this.a;
        textView.setText(str);
        TextView textView2 = this.b;
        textView2.setText(str2);
        TextView textView3 = this.c;
        textView3.setText(str3);
        if (am.R1()) {
            min = am.R0();
        } else {
            Point point = am.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - am.M(2.0f));
        int i5 = (int) (640.0f / M);
        int i6 = (int) (360.0f / M);
        lf0 lf0Var = this.d;
        int i7 = 3;
        if (webDocument != null && webDocument.mime_type.startsWith("image/")) {
            boolean z = jh6.a0;
            if (z) {
                i3 = 5;
            } else {
                i3 = 3;
            }
            int i8 = i3 | 48;
            if (z) {
                f = 10.0f;
            } else {
                f = 123.0f;
            }
            if (z) {
                f2 = 123.0f;
            } else {
                f2 = 10.0f;
            }
            textView.setLayoutParams(b1f.d(-1, -2.0f, i8, f, 9.0f, f2, 0.0f));
            boolean z2 = jh6.a0;
            if (z2) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            int i9 = i4 | 48;
            if (z2) {
                f3 = 10.0f;
            } else {
                f3 = 123.0f;
            }
            if (z2) {
                f4 = 123.0f;
            } else {
                f4 = 10.0f;
            }
            textView2.setLayoutParams(b1f.d(-1, -2.0f, i9, f3, 33.0f, f4, 0.0f));
            boolean z3 = jh6.a0;
            if (z3) {
                i7 = 5;
            }
            int i10 = i7 | 48;
            if (z3) {
                f5 = 10.0f;
            } else {
                f5 = 123.0f;
            }
            if (z3) {
                f6 = 123.0f;
            } else {
                f6 = 10.0f;
            }
            textView3.setLayoutParams(b1f.d(-1, -2.0f, i10, f5, 90.0f, f6, 0.0f));
            lf0Var.setVisibility(0);
            Locale locale = Locale.US;
            lf0Var.getImageReceiver().Z(vs5.p(g6d.c(webDocument)), ah4.m(i5, i6, "_"), null, null, null, -1L, null, obj, 1);
            return;
        }
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setLayoutParams(b1f.d(-1, -2.0f, i | 48, 17.0f, 9.0f, 17.0f, 0.0f));
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView2.setLayoutParams(b1f.d(-1, -2.0f, i2 | 48, 17.0f, 33.0f, 17.0f, 0.0f));
        if (jh6.a0) {
            i7 = 5;
        }
        textView3.setLayoutParams(b1f.d(-1, -2.0f, i7 | 48, 17.0f, 90.0f, 17.0f, 9.0f));
        lf0Var.setVisibility(8);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(TLRPC.PaymentReceipt paymentReceipt, String str) {
        a(paymentReceipt.title, paymentReceipt.description, paymentReceipt.photo, str, paymentReceipt);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ma8 ma8Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(am.M(120.0f), 1073741824);
            ma8Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            ma8Var = this;
            i3 = i;
            ma8Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) ma8Var.c.getLayoutParams()).topMargin = am.M(3.0f) + textView.getMeasuredHeight() + am.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), 1073741824), i4);
    }
}
