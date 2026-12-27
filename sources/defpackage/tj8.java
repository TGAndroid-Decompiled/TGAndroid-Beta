package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class tj8 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final vg0 d;

    public tj8(Context context) {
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
        vg0 vg0Var = new vg0(context);
        this.d = vg0Var;
        vg0Var.getImageReceiver().p0(an.M(8.0f));
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(vg0Var, tzg.d(100, 100.0f, i, 10.0f, 10.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        int i7 = ord.A6;
        qsd.X(textView, i7, null);
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setTypeface(an.o());
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        boolean z = qo6.a0;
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
        addView(textView, tzg.d(-1, -2.0f, i8, f, 9.0f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        qsd.X(textView2, i7, null);
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(3);
        textView2.setEllipsize(truncateAt);
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView2.setGravity(i4 | 48);
        boolean z2 = qo6.a0;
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
        addView(textView2, tzg.d(-1, -2.0f, i9, f3, 33.0f, f4, 0.0f));
        TextView textView3 = new TextView(context);
        this.c = textView3;
        qsd.X(textView3, ord.t6, null);
        g19.x(textView3, 1, 14.0f, 1, 1);
        textView3.setSingleLine(true);
        textView3.setEllipsize(truncateAt);
        if (qo6.a0) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        textView3.setGravity(i6 | 48);
        boolean z3 = qo6.a0;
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
        addView(textView3, tzg.d(-1, -2.0f, i10, f5, 90.0f, f6, 9.0f));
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
        if (an.S1()) {
            min = an.S0();
        } else {
            Point point = an.q;
            min = Math.min(point.x, point.y);
        }
        float M = 640.0f / (((int) (min * 0.7f)) - an.M(2.0f));
        int i5 = (int) (640.0f / M);
        int i6 = (int) (360.0f / M);
        vg0 vg0Var = this.d;
        int i7 = 3;
        if (webDocument != null && webDocument.mime_type.startsWith("image/")) {
            boolean z = qo6.a0;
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
            textView.setLayoutParams(tzg.d(-1, -2.0f, i8, f, 9.0f, f2, 0.0f));
            boolean z2 = qo6.a0;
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
            textView2.setLayoutParams(tzg.d(-1, -2.0f, i9, f3, 33.0f, f4, 0.0f));
            boolean z3 = qo6.a0;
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
            textView3.setLayoutParams(tzg.d(-1, -2.0f, i10, f5, 90.0f, f6, 0.0f));
            vg0Var.setVisibility(0);
            Locale locale = Locale.US;
            vg0Var.getImageReceiver().Y(oz5.p(r4f.c(webDocument)), kl4.o(i5, i6, "_"), null, null, null, -1L, null, obj, 1);
            return;
        }
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setLayoutParams(tzg.d(-1, -2.0f, i | 48, 17.0f, 9.0f, 17.0f, 0.0f));
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView2.setLayoutParams(tzg.d(-1, -2.0f, i2 | 48, 17.0f, 33.0f, 17.0f, 0.0f));
        if (qo6.a0) {
            i7 = 5;
        }
        textView3.setLayoutParams(tzg.d(-1, -2.0f, i7 | 48, 17.0f, 90.0f, 17.0f, 9.0f));
        vg0Var.setVisibility(8);
    }

    public final void b(TLRPC.TL_messageMediaInvoice tL_messageMediaInvoice, String str) {
        a(tL_messageMediaInvoice.title, tL_messageMediaInvoice.description, tL_messageMediaInvoice.webPhoto, str, tL_messageMediaInvoice);
    }

    public final void c(doc docVar, String str) {
        a(docVar.title, docVar.description, docVar.photo, str, docVar);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        tj8 tj8Var;
        int i3;
        int i4;
        if (this.d.getVisibility() != 8) {
            i4 = View.MeasureSpec.makeMeasureSpec(an.M(120.0f), 1073741824);
            tj8Var = this;
            i3 = i;
        } else {
            TextView textView = this.b;
            tj8Var = this;
            i3 = i;
            tj8Var.measureChildWithMargins(textView, i3, 0, i2, 0);
            ((FrameLayout.LayoutParams) tj8Var.c.getLayoutParams()).topMargin = an.M(3.0f) + textView.getMeasuredHeight() + an.M(33.0f);
            i4 = 0;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i3), 1073741824), i4);
    }
}
