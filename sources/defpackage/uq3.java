package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import org.telegram.ui.PhotoViewer;
public final class uq3 implements ViewSwitcher.ViewFactory {
    public final byte a;
    public final Object b;

    public uq3(Object obj, byte b) {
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
                qsd.X(textView, ord.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setLineSpacing(an.M(2.0f), 1.0f);
                return textView;
            case 1:
                TextView textView2 = new TextView((Context) obj);
                textView2.setPadding(an.M(16.0f), an.M(12.0f), an.M(16.0f), an.M(12.0f));
                textView2.setTextSize(1, 16.0f);
                qsd.X(textView2, ord.A6, null);
                qsd.D(textView2, ord.B6, null);
                textView2.setMaxLines(1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                if (qo6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView2.setGravity(i | 1);
                return textView2;
            case 2:
                TextView textView3 = new TextView((Context) obj);
                qsd.X(textView3, ord.x6, null);
                textView3.setGravity(1);
                textView3.setLineSpacing(an.M(2.0f), 1.0f);
                textView3.setTextSize(1, 15.0f);
                return textView3;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.i9;
                return new pt8(photoViewer.I, photoViewer.X1, photoViewer.U, new yq8(photoViewer, (byte) 0), new qu6(photoViewer, (byte) 1));
        }
    }
}
