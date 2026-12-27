package defpackage;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.Components.FragmentContextView;
public final class ky4 extends s40 {
    public final byte H;
    public final Context I;
    public final FragmentContextView J;

    public ky4(FragmentContextView fragmentContextView, Context context, Context context2, byte b) {
        super(context);
        this.H = b;
        this.J = fragmentContextView;
        this.I = context2;
    }

    @Override
    public final TextView a() {
        byte b = this.H;
        FragmentContextView fragmentContextView = this.J;
        Context context = this.I;
        switch (b) {
            case 0:
                TextView textView = new TextView(context);
                textView.setMaxLines(1);
                textView.setLines(1);
                textView.setSingleLine(true);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setTextSize(1, 15.0f);
                textView.setGravity(19);
                krd krdVar = fragmentContextView.t0;
                int i = fragmentContextView.a0;
                if (i != 0 && i != 2) {
                    if (i == 4) {
                        textView.setGravity(51);
                        qsd.X(textView, ord.n7, krdVar);
                        textView.setTypeface(an.o());
                        textView.setTextSize(1, 15.0f);
                    } else if (i == 1 || i == 3) {
                        textView.setGravity(19);
                        qsd.X(textView, ord.u7, krdVar);
                        textView.setTypeface(an.o());
                        textView.setTextSize(1, 14.0f);
                    }
                } else {
                    textView.setGravity(19);
                    textView.setTypeface(Typeface.DEFAULT);
                    textView.setTextSize(1, 15.0f);
                }
                return textView;
            default:
                TextView textView2 = new TextView(context);
                textView2.setMaxLines(1);
                textView2.setLines(1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setGravity(3);
                textView2.setTextSize(1, 13.0f);
                qsd.X(textView2, ord.r7, fragmentContextView.t0);
                return textView2;
        }
    }
}
