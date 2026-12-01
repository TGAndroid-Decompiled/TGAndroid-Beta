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
public final class ol8 extends ll8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public ol8(String str) {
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
        int m1 = gl.m1(name, false);
        if (m1 != 0) {
            this.h = a.b.getResources().getDrawable(m1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            jm9.o(textPaint, gl.M(13.0f));
            textPaint.setColor(zsb.w0(null, zsb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, gl.M(34.0f), TextUtils.TruncateAt.END), textPaint, gl.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static nl8 d(View view, String str, String str2, TLRPC.Document document, z77 z77Var) {
        nl8 nl8Var = new nl8();
        nl8Var.a.setColor(zsb.w0(null, zsb.G6, false));
        nl8Var.b.setColor(zsb.w0(null, zsb.y6, false));
        nl8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        nl8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(gl.M(21.0f));
        nl8Var.c.g(zsb.Ze, zsb.af, zsb.ld, zsb.md);
        if (z77.J3(document)) {
            if (z77.W2(document)) {
                TLRPC.PhotoSize x = ud4.x(document.thumbs, gl.M(22.0f), true, null, false);
                nl8Var.c.j(ud4.x(document.thumbs, gl.M(44.0f), true, x, true), x, document, z77Var);
            } else {
                String t0 = z77.t0(document, true);
                boolean isEmpty = TextUtils.isEmpty(t0);
                RadialProgress2 radialProgress22 = nl8Var.c;
                if (!isEmpty) {
                    radialProgress22.h(t0);
                } else {
                    radialProgress22.i(null, null, null);
                }
            }
            nl8Var.c.setIcon(0, false, false);
        } else {
            nl8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        nl8Var.e = str;
        nl8Var.f = str2;
        nl8Var.m = -1;
        nl8Var.g = null;
        nl8Var.h = null;
        nl8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new ml8(nl8Var));
        return nl8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - gl.M(34.0f)) / 2.0f, gl.M(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public ol8(Uri uri) {
        this.b = null;
        this.c = uri;
        String y = MediaController.y(uri);
        this.d = y;
        String[] split = y.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int m1 = gl.m1(y, false);
        if (m1 != 0) {
            this.h = a.b.getResources().getDrawable(m1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            jm9.o(textPaint, gl.M(13.0f));
            textPaint.setColor(zsb.w0(null, zsb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, gl.M(34.0f), TextUtils.TruncateAt.END), textPaint, gl.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
