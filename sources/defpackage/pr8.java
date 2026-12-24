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
public final class pr8 extends mr8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public pr8(String str) {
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
        int p1 = bm.p1(name, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            nu9.p(textPaint, bm.M(13.0f));
            textPaint.setColor(p0c.v0(null, p0c.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, bm.M(34.0f), TextUtils.TruncateAt.END), textPaint, bm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static or8 d(View view, String str, String str2, TLRPC.Document document, fc7 fc7Var) {
        or8 or8Var = new or8();
        or8Var.a.setColor(p0c.v0(null, p0c.A6, false));
        or8Var.b.setColor(p0c.v0(null, p0c.s6, false));
        or8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        or8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(21.0f));
        or8Var.c.f(p0c.Te, p0c.Ue, p0c.fd, p0c.gd);
        if (fc7.T3(document)) {
            if (fc7.g3(document)) {
                TLRPC.PhotoSize y = uf4.y(document.thumbs, bm.M(22.0f), true, null, false);
                or8Var.c.i(uf4.y(document.thumbs, bm.M(44.0f), true, y, true), y, document, fc7Var);
            } else {
                String u0 = fc7.u0(document, true);
                boolean isEmpty = TextUtils.isEmpty(u0);
                RadialProgress2 radialProgress22 = or8Var.c;
                if (!isEmpty) {
                    radialProgress22.g(u0);
                } else {
                    radialProgress22.h(null, null, null);
                }
            }
            or8Var.c.setIcon(0, false, false);
        } else {
            or8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        or8Var.e = str;
        or8Var.f = str2;
        or8Var.m = -1;
        or8Var.g = null;
        or8Var.h = null;
        or8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new nr8(or8Var));
        return or8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - bm.M(34.0f)) / 2.0f, bm.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public pr8(Uri uri) {
        this.b = null;
        this.c = uri;
        String x = MediaController.x(uri);
        this.d = x;
        String[] split = x.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int p1 = bm.p1(x, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            nu9.p(textPaint, bm.M(13.0f));
            textPaint.setColor(p0c.v0(null, p0c.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, bm.M(34.0f), TextUtils.TruncateAt.END), textPaint, bm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
