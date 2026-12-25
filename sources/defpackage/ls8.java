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
public final class ls8 extends ot8 {
    public final Rect Q;
    public final PhotoViewer R;

    public ls8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, c8 c8Var) {
        super(context);
        this.R = photoViewer;
        this.a = yuc.w0;
        this.w = new ArrayList();
        this.P = new uo8(this, (byte) 16);
        this.b = photoViewer2;
        this.r = c8Var;
        h24 h24Var = new h24(this, context, context, (byte) 1);
        this.f = h24Var;
        h24Var.getSettings().setJavaScriptEnabled(true);
        h24Var.getSettings().setDomStorageEnabled(true);
        h24Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        h24Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(h24Var, true);
        h24Var.setWebViewClient(new rw(this, (byte) 2));
        addView(h24Var, eff.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, eff.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        f8c.X(textView, d7c.s6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, eff.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = d7c.h6;
        f8c.X(textView2, i, null);
        textView2.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
        int i2 = v6c.a;
        textView2.setBackground(v6c.d(0, v6c.b(d7c.v0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, eff.t(-2, -2, 1, 0, 8, 0, 0));
        wb wbVar = new wb((byte) 28, context, this);
        this.h = wbVar;
        wbVar.setBackgroundColor(-16777216);
        wbVar.setVisibility(4);
        addView(wbVar, eff.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, eff.e(-2, -2, 17));
        this.Q = new Rect();
    }

    public final void j(Canvas canvas, int i, int i2) {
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
