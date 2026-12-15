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
public final class tp8 extends qp8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public tp8(String str) {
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
        int o1 = bm.o1(name, false);
        if (o1 != 0) {
            this.h = a.b.getResources().getDrawable(o1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            ms9.o(textPaint, bm.M(13.0f));
            textPaint.setColor(vxb.v0(null, vxb.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, bm.M(34.0f), TextUtils.TruncateAt.END), textPaint, bm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static sp8 d(View view, String str, String str2, TLRPC.Document document, xa7 xa7Var) {
        sp8 sp8Var = new sp8();
        sp8Var.a.setColor(vxb.v0(null, vxb.A6, false));
        sp8Var.b.setColor(vxb.v0(null, vxb.s6, false));
        sp8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        sp8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(21.0f));
        sp8Var.c.f(vxb.Te, vxb.Ue, vxb.fd, vxb.gd);
        if (xa7.L3(document)) {
            if (xa7.Y2(document)) {
                TLRPC.PhotoSize x = uf4.x(document.thumbs, bm.M(22.0f), true, null, false);
                sp8Var.c.i(uf4.x(document.thumbs, bm.M(44.0f), true, x, true), x, document, xa7Var);
            } else {
                String t0 = xa7.t0(document, true);
                boolean isEmpty = TextUtils.isEmpty(t0);
                RadialProgress2 radialProgress22 = sp8Var.c;
                if (!isEmpty) {
                    radialProgress22.g(t0);
                } else {
                    radialProgress22.h(null, null, null);
                }
            }
            sp8Var.c.setIcon(0, false, false);
        } else {
            sp8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        sp8Var.e = str;
        sp8Var.f = str2;
        sp8Var.m = -1;
        sp8Var.g = null;
        sp8Var.h = null;
        sp8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new rp8(sp8Var));
        return sp8Var;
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

    public tp8(Uri uri) {
        this.b = null;
        this.c = uri;
        String x = MediaController.x(uri);
        this.d = x;
        String[] split = x.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int o1 = bm.o1(x, false);
        if (o1 != 0) {
            this.h = a.b.getResources().getDrawable(o1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            ms9.o(textPaint, bm.M(13.0f));
            textPaint.setColor(vxb.v0(null, vxb.kj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, bm.M(34.0f), TextUtils.TruncateAt.END), textPaint, bm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
