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
public final class im8 extends fm8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public im8(String str) {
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
        int n1 = pl.n1(name, false);
        if (n1 != 0) {
            this.h = a.b.getResources().getDrawable(n1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            ep9.o(textPaint, pl.M(13.0f));
            textPaint.setColor(wtb.w0(null, wtb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, pl.M(34.0f), TextUtils.TruncateAt.END), textPaint, pl.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static hm8 d(View view, String str, String str2, TLRPC.Document document, u87 u87Var) {
        hm8 hm8Var = new hm8();
        hm8Var.a.setColor(wtb.w0(null, wtb.G6, false));
        hm8Var.b.setColor(wtb.w0(null, wtb.y6, false));
        hm8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        hm8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(pl.M(21.0f));
        hm8Var.c.g(wtb.Ze, wtb.af, wtb.ld, wtb.md);
        if (u87.K3(document)) {
            if (u87.X2(document)) {
                TLRPC.PhotoSize x = qe4.x(document.thumbs, pl.M(22.0f), true, null, false);
                hm8Var.c.j(qe4.x(document.thumbs, pl.M(44.0f), true, x, true), x, document, u87Var);
            } else {
                String t0 = u87.t0(document, true);
                boolean isEmpty = TextUtils.isEmpty(t0);
                RadialProgress2 radialProgress22 = hm8Var.c;
                if (!isEmpty) {
                    radialProgress22.h(t0);
                } else {
                    radialProgress22.i(null, null, null);
                }
            }
            hm8Var.c.setIcon(0, false, false);
        } else {
            hm8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        hm8Var.e = str;
        hm8Var.f = str2;
        hm8Var.m = -1;
        hm8Var.g = null;
        hm8Var.h = null;
        hm8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new gm8(hm8Var));
        return hm8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - pl.M(34.0f)) / 2.0f, pl.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public im8(Uri uri) {
        this.b = null;
        this.c = uri;
        String y = MediaController.y(uri);
        this.d = y;
        String[] split = y.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int n1 = pl.n1(y, false);
        if (n1 != 0) {
            this.h = a.b.getResources().getDrawable(n1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            ep9.o(textPaint, pl.M(13.0f));
            textPaint.setColor(wtb.w0(null, wtb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, pl.M(34.0f), TextUtils.TruncateAt.END), textPaint, pl.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
