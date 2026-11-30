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
public final class nk8 extends kk8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public nk8(String str) {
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
        int m1 = hl.m1(name, false);
        if (m1 != 0) {
            this.h = a.b.getResources().getDrawable(m1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            jl9.o(textPaint, hl.M(13.0f));
            textPaint.setColor(xrb.w0(null, xrb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, hl.M(34.0f), TextUtils.TruncateAt.END), textPaint, hl.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static mk8 d(View view, String str, String str2, TLRPC.Document document, a77 a77Var) {
        mk8 mk8Var = new mk8();
        mk8Var.a.setColor(xrb.w0(null, xrb.G6, false));
        mk8Var.b.setColor(xrb.w0(null, xrb.y6, false));
        mk8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        mk8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(hl.M(21.0f));
        mk8Var.c.g(xrb.Ze, xrb.af, xrb.ld, xrb.md);
        if (a77.J3(document)) {
            if (a77.W2(document)) {
                TLRPC.PhotoSize x = zc4.x(document.thumbs, hl.M(22.0f), true, null, false);
                mk8Var.c.j(zc4.x(document.thumbs, hl.M(44.0f), true, x, true), x, document, a77Var);
            } else {
                String t0 = a77.t0(document, true);
                boolean isEmpty = TextUtils.isEmpty(t0);
                RadialProgress2 radialProgress22 = mk8Var.c;
                if (!isEmpty) {
                    radialProgress22.h(t0);
                } else {
                    radialProgress22.i(null, null, null);
                }
            }
            mk8Var.c.setIcon(0, false, false);
        } else {
            mk8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        mk8Var.e = str;
        mk8Var.f = str2;
        mk8Var.m = -1;
        mk8Var.g = null;
        mk8Var.h = null;
        mk8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new lk8(mk8Var));
        return mk8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - hl.M(34.0f)) / 2.0f, hl.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public nk8(Uri uri) {
        this.b = null;
        this.c = uri;
        String y = MediaController.y(uri);
        this.d = y;
        String[] split = y.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int m1 = hl.m1(y, false);
        if (m1 != 0) {
            this.h = a.b.getResources().getDrawable(m1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            jl9.o(textPaint, hl.M(13.0f));
            textPaint.setColor(xrb.w0(null, xrb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, hl.M(34.0f), TextUtils.TruncateAt.END), textPaint, hl.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
