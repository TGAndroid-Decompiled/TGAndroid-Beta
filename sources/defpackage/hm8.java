package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class hm8 extends em8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public hm8(String str) {
        long j;
        String str2;
        this.b = str;
        this.c = null;
        File file = new File(str);
        try {
            j = file.length();
        } catch (Throwable unused) {
            j = 0;
        }
        this.e = j;
        String name = file.getName();
        this.d = name;
        String[] split = name.split("\\.");
        if (split.length > 1) {
            str2 = split[split.length - 1];
        } else {
            str2 = "?";
        }
        this.f = str2;
        int m1 = ol.m1(name, false);
        if (m1 != 0) {
            this.h = a.b.getResources().getDrawable(m1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            cn9.p(textPaint, ol.M(13.0f));
            textPaint.setColor(wtb.w0(null, wtb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, ol.M(34.0f), TextUtils.TruncateAt.END), textPaint, ol.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static gm8 d(View view, String str, String str2, TLRPC.Document document, s87 s87Var) {
        gm8 gm8Var = new gm8();
        gm8Var.a.setColor(wtb.w0(null, wtb.G6, false));
        gm8Var.b.setColor(wtb.w0(null, wtb.y6, false));
        gm8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        gm8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(ol.M(21.0f));
        gm8Var.c.g(wtb.Ze, wtb.af, wtb.ld, wtb.md);
        if (s87.J3(document)) {
            if (s87.W2(document)) {
                TLRPC.PhotoSize x = pe4.x(document.thumbs, ol.M(22.0f), true, null, false);
                gm8Var.c.j(pe4.x(document.thumbs, ol.M(44.0f), true, x, true), x, document, s87Var);
            } else {
                String t0 = s87.t0(document, true);
                boolean isEmpty = TextUtils.isEmpty(t0);
                RadialProgress2 radialProgress22 = gm8Var.c;
                if (!isEmpty) {
                    radialProgress22.h(t0);
                } else {
                    radialProgress22.i(null, null, null);
                }
            }
            gm8Var.c.setIcon(0, false, false);
        } else {
            gm8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        gm8Var.e = str;
        gm8Var.f = str2;
        gm8Var.m = -1;
        gm8Var.g = null;
        gm8Var.h = null;
        gm8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new fm8(gm8Var));
        return gm8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - ol.M(34.0f)) / 2.0f, ol.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public hm8(Uri uri) {
        this.b = null;
        this.c = uri;
        String x = MediaController.x(uri);
        this.d = x;
        String[] split = x.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int m1 = ol.m1(x, false);
        if (m1 != 0) {
            this.h = a.b.getResources().getDrawable(m1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            cn9.p(textPaint, ol.M(13.0f));
            textPaint.setColor(wtb.w0(null, wtb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, ol.M(34.0f), TextUtils.TruncateAt.END), textPaint, ol.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
