package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.webkit.CookieManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.PhotoViewer;
public final class uh8 extends xi8 {
    public final Rect Q;
    public final PhotoViewer R;

    public uh8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, c8 c8Var) {
        super(context);
        this.R = photoViewer;
        this.a = zhf.w0;
        this.w = new ArrayList();
        this.P = new ke8(this, (byte) 15);
        this.b = photoViewer2;
        this.r = c8Var;
        lx3 lx3Var = new lx3(this, context, context, (byte) 1);
        this.f = lx3Var;
        lx3Var.getSettings().setJavaScriptEnabled(true);
        lx3Var.getSettings().setDomStorageEnabled(true);
        lx3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        lx3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(lx3Var, true);
        lx3Var.setWebViewClient(new aw(this, (byte) 2));
        addView(lx3Var, g2i.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, g2i.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        bwe.X(textView, ave.s6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, g2i.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = ave.h6;
        bwe.X(textView2, i, null);
        textView2.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        int i2 = sue.a;
        textView2.setBackground(sue.d(0, sue.b(ave.v0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, g2i.t(-2, -2, 1, 0, 8, 0, 0));
        ti8 ti8Var = new ti8((byte) 0, context, this);
        this.h = ti8Var;
        ti8Var.setBackgroundColor(-16777216);
        ti8Var.setVisibility(4);
        addView(ti8Var, g2i.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, g2i.e(-2, -2, 17));
        this.Q = new Rect();
    }

    public final void i(Canvas canvas, int i, int i2) {
        Bitmap m = this.R.E4.m();
        if (m != null) {
            float min = Math.min(i / m.getWidth(), i2 / m.getHeight());
            int width = (int) (m.getWidth() * min);
            int height = (int) (m.getHeight() * min);
            int i3 = (i2 - height) / 2;
            int i4 = (i - width) / 2;
            Rect rect = this.Q;
            rect.set(i4, i3, width + i4, height + i3);
            canvas.drawBitmap(m, (Rect) null, rect, (Paint) null);
        }
    }
}
