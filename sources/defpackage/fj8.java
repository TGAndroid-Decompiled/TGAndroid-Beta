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
public final class fj8 extends jk8 {
    public final Rect N;
    public final PhotoViewer O;

    public fj8(PhotoViewer photoViewer, PhotoViewer photoViewer2, Context context, c8 c8Var) {
        super(context);
        this.O = photoViewer;
        this.a = uic.t0;
        this.w = new ArrayList();
        this.M = new dk8(this, (byte) 2);
        this.b = photoViewer2;
        this.r = c8Var;
        nx3 nx3Var = new nx3(this, context, context, (byte) 1);
        this.f = nx3Var;
        nx3Var.getSettings().setJavaScriptEnabled(true);
        nx3Var.getSettings().setDomStorageEnabled(true);
        nx3Var.getSettings().setMediaPlaybackRequiresUserGesture(false);
        nx3Var.getSettings().setMixedContentMode(0);
        CookieManager.getInstance().setAcceptThirdPartyCookies(nx3Var, true);
        nx3Var.setWebViewClient(new kv(this, (byte) 2));
        addView(nx3Var, n0f.e(-1, -1, 51));
        LinearLayout linearLayout = new LinearLayout(context);
        this.c = linearLayout;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setVisibility(8);
        addView(linearLayout, n0f.e(-2, -2, 17));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 16.0f);
        qwb.X(textView, svb.y6, null);
        textView.setGravity(17);
        linearLayout.addView(textView, n0f.r(-2, -2, 1));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        int i = svb.n6;
        qwb.X(textView2, i, null);
        textView2.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(12.0f), ul.M(8.0f));
        int i2 = jvb.a;
        textView2.setBackground(jvb.d(0, jvb.b(svb.x0(null, i, false)), 12.0f));
        textView2.setVisibility(8);
        linearLayout.addView(textView2, n0f.t(-2, -2, 1, 0, 8, 0, 0));
        vb vbVar = new vb((byte) 28, context, this);
        this.h = vbVar;
        vbVar.setBackgroundColor(-16777216);
        vbVar.setVisibility(4);
        addView(vbVar, n0f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.n = radialProgressView;
        radialProgressView.setVisibility(4);
        addView(radialProgressView, n0f.e(-2, -2, 17));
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
