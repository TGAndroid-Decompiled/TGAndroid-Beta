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
public final class op8 extends lp8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public op8(String str) {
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
        int p1 = nm.p1(name, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            g59.o(textPaint, nm.M(13.0f));
            textPaint.setColor(aje.v0(null, aje.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, nm.M(34.0f), TextUtils.TruncateAt.END), textPaint, nm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static np8 d(View view, String str, String str2, TLRPC.Document document, xa7 xa7Var) {
        np8 np8Var = new np8();
        np8Var.a.setColor(aje.v0(null, aje.A6, false));
        np8Var.b.setColor(aje.v0(null, aje.s6, false));
        np8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        np8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(nm.M(21.0f));
        np8Var.c.f(aje.Te, aje.Ue, aje.fd, aje.gd);
        if (xa7.W3(document)) {
            if (xa7.j3(document)) {
                TLRPC.PhotoSize y = og4.y(document.thumbs, nm.M(22.0f), true, null, false);
                np8Var.c.i(og4.y(document.thumbs, nm.M(44.0f), true, y, true), y, document, xa7Var);
            } else {
                String u0 = xa7.u0(document, true);
                boolean isEmpty = TextUtils.isEmpty(u0);
                RadialProgress2 radialProgress22 = np8Var.c;
                if (!isEmpty) {
                    radialProgress22.g(u0);
                } else {
                    radialProgress22.h(null, null, null);
                }
            }
            np8Var.c.setIcon(0, false, false);
        } else {
            np8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        np8Var.e = str;
        np8Var.f = str2;
        np8Var.m = -1;
        np8Var.g = null;
        np8Var.h = null;
        np8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new mp8(np8Var));
        return np8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - nm.M(34.0f)) / 2.0f, nm.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public op8(Uri uri) {
        this.b = null;
        this.c = uri;
        String w = MediaController.w(uri);
        this.d = w;
        String[] split = w.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int p1 = nm.p1(w, false);
        if (p1 != 0) {
            this.h = a.b.getResources().getDrawable(p1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            g59.o(textPaint, nm.M(13.0f));
            textPaint.setColor(aje.v0(null, aje.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, nm.M(34.0f), TextUtils.TruncateAt.END), textPaint, nm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
