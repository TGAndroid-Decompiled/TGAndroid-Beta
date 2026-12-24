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
public final class dy8 extends ay8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public dy8(String str) {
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
        int p1 = cn.p1(name, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            dg9.p(textPaint, cn.M(13.0f));
            textPaint.setColor(l8c.v0(null, l8c.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, cn.M(34.0f), TextUtils.TruncateAt.END), textPaint, cn.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static cy8 d(View view, String str, String str2, TLRPC.Document document, fi7 fi7Var) {
        cy8 cy8Var = new cy8();
        cy8Var.a.setColor(l8c.v0(null, l8c.A6, false));
        cy8Var.b.setColor(l8c.v0(null, l8c.s6, false));
        cy8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        cy8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(cn.M(21.0f));
        cy8Var.c.f(l8c.Te, l8c.Ue, l8c.fd, l8c.gd);
        if (fi7.V3(document)) {
            if (fi7.i3(document)) {
                TLRPC.PhotoSize y = ok4.y(document.thumbs, cn.M(22.0f), true, null, false);
                cy8Var.c.i(ok4.y(document.thumbs, cn.M(44.0f), true, y, true), y, document, fi7Var);
            } else {
                String u0 = fi7.u0(document, true);
                boolean isEmpty = TextUtils.isEmpty(u0);
                RadialProgress2 radialProgress22 = cy8Var.c;
                if (!isEmpty) {
                    radialProgress22.g(u0);
                } else {
                    radialProgress22.h(null, null, null);
                }
            }
            cy8Var.c.setIcon(0, false, false);
        } else {
            cy8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        cy8Var.e = str;
        cy8Var.f = str2;
        cy8Var.m = -1;
        cy8Var.g = null;
        cy8Var.h = null;
        cy8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new by8(cy8Var));
        return cy8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - cn.M(34.0f)) / 2.0f, cn.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public dy8(Uri uri) {
        this.b = null;
        this.c = uri;
        String w = MediaController.w(uri);
        this.d = w;
        String[] split = w.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int p1 = cn.p1(w, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            dg9.p(textPaint, cn.M(13.0f));
            textPaint.setColor(l8c.v0(null, l8c.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, cn.M(34.0f), TextUtils.TruncateAt.END), textPaint, cn.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
