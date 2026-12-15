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
public final class cl8 extends gm8 {
    public final Rect N;
    public final PhotoViewer O;

    public cl8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, c8 c8Var) {
        super(context);
        this.O = photoViewer;
        this.a = wkc.t0;
        this.w = new ArrayList();
        this.M = new dl8(this, (byte) 6);
        this.b = photoViewer2;
        this.r = c8Var;
        dy3 dy3Var = new dy3(this, context, context, (byte) 1);
        this.f = dy3Var;
        dy3Var.getSettings().setJavaScriptEnabled(true);
        dy3Var.getSettings().setDomStorageEnabled(true);
        dy3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        dy3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(dy3Var, true);
        dy3Var.setWebViewClient(new pv(this, (byte) 2));
        addView(dy3Var, x2f.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, x2f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        xyb.X(textView, vxb.s6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, x2f.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = vxb.h6;
        xyb.X(textView2, i, null);
        textView2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        int i2 = nxb.a;
        textView2.setBackground(nxb.d(0, nxb.b(vxb.v0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, x2f.t(-2, -2, 1, 0, 8, 0, 0));
        wb wbVar = new wb((byte) 28, context, this);
        this.h = wbVar;
        wbVar.setBackgroundColor(-16777216);
        wbVar.setVisibility(4);
        addView(wbVar, x2f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, x2f.e(-2, -2, 17));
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
