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
public final class qw8 extends nw8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public qw8(String str) {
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
        int o1 = cm.o1(name, false);
        if (o1 != 0) {
            this.h = a.b.getResources().getDrawable(o1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            le9.p(textPaint, cm.M(13.0f));
            textPaint.setColor(j6c.v0(null, j6c.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, cm.M(34.0f), TextUtils.TruncateAt.END), textPaint, cm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static pw8 d(View view, String str, String str2, TLRPC.Document document, ug7 ug7Var) {
        pw8 pw8Var = new pw8();
        pw8Var.a.setColor(j6c.v0(null, j6c.A6, false));
        pw8Var.b.setColor(j6c.v0(null, j6c.s6, false));
        pw8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        pw8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(cm.M(21.0f));
        pw8Var.c.f(j6c.Te, j6c.Ue, j6c.fd, j6c.gd);
        if (ug7.O3(document)) {
            if (ug7.b3(document)) {
                TLRPC.PhotoSize x = kj4.x(document.thumbs, cm.M(22.0f), true, null, false);
                pw8Var.c.i(kj4.x(document.thumbs, cm.M(44.0f), true, x, true), x, document, ug7Var);
            } else {
                String t0 = ug7.t0(document, true);
                boolean isEmpty = TextUtils.isEmpty(t0);
                RadialProgress2 radialProgress22 = pw8Var.c;
                if (!isEmpty) {
                    radialProgress22.g(t0);
                } else {
                    radialProgress22.h(null, null, null);
                }
            }
            pw8Var.c.setIcon(0, false, false);
        } else {
            pw8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        pw8Var.e = str;
        pw8Var.f = str2;
        pw8Var.m = -1;
        pw8Var.g = null;
        pw8Var.h = null;
        pw8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new ow8(pw8Var));
        return pw8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - cm.M(34.0f)) / 2.0f, cm.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public qw8(Uri uri) {
        this.b = null;
        this.c = uri;
        String w = MediaController.w(uri);
        this.d = w;
        String[] split = w.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int o1 = cm.o1(w, false);
        if (o1 != 0) {
            this.h = a.b.getResources().getDrawable(o1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            le9.p(textPaint, cm.M(13.0f));
            textPaint.setColor(j6c.v0(null, j6c.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, cm.M(34.0f), TextUtils.TruncateAt.END), textPaint, cm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
