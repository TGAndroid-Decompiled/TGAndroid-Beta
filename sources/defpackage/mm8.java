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
public final class mm8 extends jm8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public mm8(String str) {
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
        int p1 = pm.p1(name, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            dd8.n(textPaint, pm.M(13.0f));
            textPaint.setColor(ave.v0(null, ave.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, pm.M(34.0f), TextUtils.TruncateAt.END), textPaint, pm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static lm8 d(View view, String str, String str2, TLRPC.Document document, z77 z77Var) {
        lm8 lm8Var = new lm8();
        lm8Var.a.setColor(ave.v0(null, ave.A6, false));
        lm8Var.b.setColor(ave.v0(null, ave.s6, false));
        lm8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        lm8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(pm.M(21.0f));
        lm8Var.c.f(ave.Te, ave.Ue, ave.fd, ave.gd);
        if (z77.X3(document)) {
            if (z77.k3(document)) {
                TLRPC.PhotoSize y = le4.y(document.thumbs, pm.M(22.0f), true, null, false);
                lm8Var.c.i(le4.y(document.thumbs, pm.M(44.0f), true, y, true), y, document, z77Var);
            } else {
                String u0 = z77.u0(document, true);
                boolean isEmpty = TextUtils.isEmpty(u0);
                RadialProgress2 radialProgress22 = lm8Var.c;
                if (!isEmpty) {
                    radialProgress22.g(u0);
                } else {
                    radialProgress22.h(null, null, null);
                }
            }
            lm8Var.c.setIcon(0, false, false);
        } else {
            lm8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        lm8Var.e = str;
        lm8Var.f = str2;
        lm8Var.m = -1;
        lm8Var.g = null;
        lm8Var.h = null;
        lm8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new km8(lm8Var));
        return lm8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - pm.M(34.0f)) / 2.0f, pm.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public mm8(Uri uri) {
        this.b = null;
        this.c = uri;
        String w = MediaController.w(uri);
        this.d = w;
        String[] split = w.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int p1 = pm.p1(w, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            dd8.n(textPaint, pm.M(13.0f));
            textPaint.setColor(ave.v0(null, ave.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, pm.M(34.0f), TextUtils.TruncateAt.END), textPaint, pm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
