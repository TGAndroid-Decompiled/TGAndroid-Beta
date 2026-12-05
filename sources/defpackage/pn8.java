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
public final class pn8 extends mn8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public pn8(String str) {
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
            io9.o(textPaint, pl.M(13.0f));
            textPaint.setColor(lvb.w0(null, lvb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, pl.M(34.0f), TextUtils.TruncateAt.END), textPaint, pl.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static on8 d(View view, String str, String str2, TLRPC.Document document, e97 e97Var) {
        on8 on8Var = new on8();
        on8Var.a.setColor(lvb.w0(null, lvb.G6, false));
        on8Var.b.setColor(lvb.w0(null, lvb.y6, false));
        on8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        on8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(pl.M(21.0f));
        on8Var.c.g(lvb.Ze, lvb.af, lvb.ld, lvb.md);
        if (e97.K3(document)) {
            if (e97.X2(document)) {
                TLRPC.PhotoSize x = ze4.x(document.thumbs, pl.M(22.0f), true, null, false);
                on8Var.c.j(ze4.x(document.thumbs, pl.M(44.0f), true, x, true), x, document, e97Var);
            } else {
                String t0 = e97.t0(document, true);
                boolean isEmpty = TextUtils.isEmpty(t0);
                RadialProgress2 radialProgress22 = on8Var.c;
                if (!isEmpty) {
                    radialProgress22.h(t0);
                } else {
                    radialProgress22.i(null, null, null);
                }
            }
            on8Var.c.setIcon(0, false, false);
        } else {
            on8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        on8Var.e = str;
        on8Var.f = str2;
        on8Var.m = -1;
        on8Var.g = null;
        on8Var.h = null;
        on8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new nn8(on8Var));
        return on8Var;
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

    public pn8(Uri uri) {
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
            io9.o(textPaint, pl.M(13.0f));
            textPaint.setColor(lvb.w0(null, lvb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, pl.M(34.0f), TextUtils.TruncateAt.END), textPaint, pl.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
