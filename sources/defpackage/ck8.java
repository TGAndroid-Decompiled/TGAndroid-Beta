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
public final class ck8 extends gl8 {
    public final Rect N;
    public final PhotoViewer O;

    public ck8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, c8 c8Var) {
        super(context);
        this.O = photoViewer;
        this.a = djc.t0;
        this.w = new ArrayList();
        this.M = new ok8(this, (byte) 4);
        this.b = photoViewer2;
        this.r = c8Var;
        px3 px3Var = new px3(this, context, context, (byte) 1);
        this.f = px3Var;
        px3Var.getSettings().setJavaScriptEnabled(true);
        px3Var.getSettings().setDomStorageEnabled(true);
        px3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        px3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(px3Var, true);
        px3Var.setWebViewClient(new ov(this, (byte) 2));
        addView(px3Var, b1f.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, b1f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        hxb.X(textView, jwb.y6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, b1f.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = jwb.n6;
        hxb.X(textView2, i, null);
        textView2.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(8.0f));
        int i2 = awb.a;
        textView2.setBackground(awb.d(0, awb.b(jwb.x0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, b1f.t(-2, -2, 1, 0, 8, 0, 0));
        vb vbVar = new vb((byte) 28, context, this);
        this.h = vbVar;
        vbVar.setBackgroundColor(-16777216);
        vbVar.setVisibility(4);
        addView(vbVar, b1f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, b1f.e(-2, -2, 17));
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
