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
public final class dp8 extends ap8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public dp8(String str) {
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
            op9.p(textPaint, bm.M(13.0f));
            textPaint.setColor(nwb.x0(null, nwb.qj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, bm.M(34.0f), TextUtils.TruncateAt.END), textPaint, bm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static cp8 d(View view, String str, String str2, TLRPC.Document document, pa7 pa7Var) {
        cp8 cp8Var = new cp8();
        cp8Var.a.setColor(nwb.x0(null, nwb.G6, false));
        cp8Var.b.setColor(nwb.x0(null, nwb.y6, false));
        cp8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        cp8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(21.0f));
        cp8Var.c.g(nwb.Ze, nwb.af, nwb.ld, nwb.md);
        if (pa7.K3(document)) {
            if (pa7.X2(document)) {
                TLRPC.PhotoSize x = hf4.x(document.thumbs, bm.M(22.0f), true, null, false);
                cp8Var.c.j(hf4.x(document.thumbs, bm.M(44.0f), true, x, true), x, document, pa7Var);
            } else {
                String t0 = pa7.t0(document, true);
                boolean isEmpty = TextUtils.isEmpty(t0);
                RadialProgress2 radialProgress22 = cp8Var.c;
                if (!isEmpty) {
                    radialProgress22.h(t0);
                } else {
                    radialProgress22.i(null, null, null);
                }
            }
            cp8Var.c.setIcon(0, false, false);
        } else {
            cp8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        cp8Var.e = str;
        cp8Var.f = str2;
        cp8Var.m = -1;
        cp8Var.g = null;
        cp8Var.h = null;
        cp8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new bp8(cp8Var));
        return cp8Var;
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

    public dp8(Uri uri) {
        this.b = null;
        this.c = uri;
        String y = MediaController.y(uri);
        this.d = y;
        String[] split = y.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int o1 = bm.o1(y, false);
        if (o1 != 0) {
            this.h = a.b.getResources().getDrawable(o1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            op9.p(textPaint, bm.M(13.0f));
            textPaint.setColor(nwb.x0(null, nwb.qj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, bm.M(34.0f), TextUtils.TruncateAt.END), textPaint, bm.M(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
