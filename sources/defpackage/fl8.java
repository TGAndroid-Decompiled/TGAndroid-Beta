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
public final class fl8 extends jm8 {
    public final Rect N;
    public final PhotoViewer O;

    public fl8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, c8 c8Var) {
        super(context);
        this.O = photoViewer;
        this.a = dlc.t0;
        this.w = new ArrayList();
        this.M = new gl8(this, (byte) 6);
        this.b = photoViewer2;
        this.r = c8Var;
        fy3 fy3Var = new fy3(this, context, context, (byte) 1);
        this.f = fy3Var;
        fy3Var.getSettings().setJavaScriptEnabled(true);
        fy3Var.getSettings().setDomStorageEnabled(true);
        fy3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        fy3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(fy3Var, true);
        fy3Var.setWebViewClient(new pv(this, (byte) 2));
        addView(fy3Var, h3f.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, h3f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        ezb.X(textView, cyb.s6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, h3f.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = cyb.h6;
        ezb.X(textView2, i, null);
        textView2.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
        int i2 = uxb.a;
        textView2.setBackground(uxb.d(0, uxb.b(cyb.v0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, h3f.t(-2, -2, 1, 0, 8, 0, 0));
        wb wbVar = new wb((byte) 28, context, this);
        this.h = wbVar;
        wbVar.setBackgroundColor(-16777216);
        wbVar.setVisibility(4);
        addView(wbVar, h3f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, h3f.e(-2, -2, 17));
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
