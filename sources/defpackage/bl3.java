package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import org.telegram.ui.PhotoViewer;
public final class bl3 implements ViewSwitcher.ViewFactory {
    public final byte a;
    public final Object b;

    public bl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final View makeView() {
        int i;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                TextView textView = new TextView((Context) obj);
                vsb.X(textView, xrb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setLineSpacing(hl.M(2.0f), 1.0f);
                return textView;
            case 1:
                TextView textView2 = new TextView((Context) obj);
                textView2.setPadding(hl.M(16.0f), hl.M(12.0f), hl.M(16.0f), hl.M(12.0f));
                textView2.setTextSize(1, 16.0f);
                vsb.X(textView2, xrb.G6, null);
                vsb.D(textView2, xrb.H6, null);
                textView2.setMaxLines(1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                if (xd6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView2.setGravity(i | 1);
                return textView2;
            case 2:
                TextView textView3 = new TextView((Context) obj);
                vsb.X(textView3, xrb.D6, null);
                textView3.setGravity(1);
                textView3.setLineSpacing(hl.M(2.0f), 1.0f);
                textView3.setTextSize(1, 15.0f);
                return textView3;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.e9;
                return new dg8(photoViewer.F, photoViewer.U1, photoViewer.R, new nd8(photoViewer, (byte) 0), new sj6(photoViewer, (byte) 1));
        }
    }
}
