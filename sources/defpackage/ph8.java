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
public final class ph8 extends si8 {
    public final Rect N;
    public final PhotoViewer O;

    public ph8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, a8 a8Var) {
        super(context);
        this.O = photoViewer;
        this.a = xgc.t0;
        this.w = new ArrayList();
        this.M = new u58(this, (byte) 27);
        this.b = photoViewer2;
        this.r = a8Var;
        hx3 hx3Var = new hx3(this, context, context, (byte) 1);
        this.f = hx3Var;
        hx3Var.getSettings().setJavaScriptEnabled(true);
        hx3Var.getSettings().setDomStorageEnabled(true);
        hx3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        hx3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(hx3Var, true);
        hx3Var.setWebViewClient(new ev(this, (byte) 2));
        addView(hx3Var, sye.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, sye.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.y6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, sye.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = wtb.n6;
        uub.X(textView2, i, null);
        textView2.setPadding(ol.M(12.0f), ol.M(8.0f), ol.M(12.0f), ol.M(8.0f));
        int i2 = ntb.a;
        textView2.setBackground(ntb.d(0, ntb.b(wtb.w0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, sye.t(-2, -2, 1, 0, 8, 0, 0));
        tb tbVar = new tb((byte) 28, context, this);
        this.h = tbVar;
        tbVar.setBackgroundColor(-16777216);
        tbVar.setVisibility(4);
        addView(tbVar, sye.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, sye.e(-2, -2, 17));
        this.N = new Rect();
    }

    public final void j(Canvas canvas, int i, int i2) {
        Bitmap n = this.O.B4.n();
        if (n != null) {
            float min = Math.min(i / n.getWidth(), i2 / n.getHeight());
            int width = (int) (n.getWidth() * min);
            int height = (int) (n.getHeight() * min);
            int i3 = (i2 - height) / 2;
            int i4 = (i - width) / 2;
            Rect rect = this.N;
            rect.set(i4, i3, width + i4, height + i3);
            canvas.drawBitmap(n, (Rect) null, rect, (Paint) null);
        }
    }
}
