package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import org.telegram.ui.PhotoViewer;
public final class dm3 implements ViewSwitcher.ViewFactory {
    public final byte a;
    public final Object b;

    public dm3(Object obj, byte b) {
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
                bwe.X(textView, ave.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setLineSpacing(pm.M(2.0f), 1.0f);
                return textView;
            case 1:
                TextView textView2 = new TextView((Context) obj);
                textView2.setPadding(pm.M(16.0f), pm.M(12.0f), pm.M(16.0f), pm.M(12.0f));
                textView2.setTextSize(1, 16.0f);
                bwe.X(textView2, ave.A6, null);
                bwe.D(textView2, ave.B6, null);
                textView2.setMaxLines(1);
                textView2.setSingleLine(true);
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                if (rf6.a0) {
                    i = 5;
                } else {
                    i = 3;
                }
                textView2.setGravity(i | 1);
                return textView2;
            case 2:
                TextView textView3 = new TextView((Context) obj);
                bwe.X(textView3, ave.x6, null);
                textView3.setGravity(1);
                textView3.setLineSpacing(pm.M(2.0f), 1.0f);
                textView3.setTextSize(1, 15.0f);
                return textView3;
            default:
                PhotoViewer photoViewer = (PhotoViewer) obj;
                Drawable[] drawableArr = PhotoViewer.m9;
                return new ci8(photoViewer.I, photoViewer.X1, photoViewer.U, new sf8(photoViewer, (byte) 1), new ml6(photoViewer, (byte) 1));
        }
    }
}
