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
public final class oj8 extends lj8 {
    public final String b;
    public final Uri c;
    public final String d;
    public final long e;
    public final String f;
    public final Drawable h;
    public final StaticLayout n;

    public oj8(String str) {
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
        int l1 = hm.l1(name, false);
        if (l1 != 0) {
            this.h = a.b.getResources().getDrawable(l1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            TextPaint textPaint = new TextPaint(1);
            mk9.p(textPaint, hm.L(13.0f));
            textPaint.setColor(brb.w0(null, brb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str2, textPaint, hm.L(34.0f), TextUtils.TruncateAt.END), textPaint, hm.L(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }

    public static nj8 d(View view, String str, String str2, TLRPC.Document document, s67 s67Var) {
        nj8 nj8Var = new nj8();
        nj8Var.a.setColor(brb.w0(null, brb.G6, false));
        nj8Var.b.setColor(brb.w0(null, brb.y6, false));
        nj8Var.d = true;
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        nj8Var.c = radialProgress2;
        radialProgress2.setCircleRadius(hm.L(21.0f));
        nj8Var.c.g(brb.Ze, brb.af, brb.ld, brb.md);
        if (s67.J3(document)) {
            if (s67.W2(document)) {
                TLRPC.PhotoSize w = ad4.w(document.thumbs, hm.L(22.0f), true, null, false);
                nj8Var.c.j(ad4.w(document.thumbs, hm.L(44.0f), true, w, true), w, document, s67Var);
            } else {
                String t0 = s67.t0(document, true);
                boolean isEmpty = TextUtils.isEmpty(t0);
                RadialProgress2 radialProgress22 = nj8Var.c;
                if (!isEmpty) {
                    radialProgress22.h(t0);
                } else {
                    radialProgress22.i(null, null, null);
                }
            }
            nj8Var.c.setIcon(0, false, false);
        } else {
            nj8Var.c.setIcon(5, false, false);
        }
        if (str == null) {
            str = "";
        }
        nj8Var.e = str;
        nj8Var.f = str2;
        nj8Var.m = -1;
        nj8Var.g = null;
        nj8Var.h = null;
        nj8Var.invalidateSelf();
        view.addOnAttachStateChangeListener(new mj8(nj8Var));
        return nj8Var;
    }

    @Override
    public final void c(Canvas canvas, int i, int i2) {
        Drawable drawable = this.h;
        if (drawable != null) {
            drawable.setBounds(0, 0, i, i2);
            drawable.draw(canvas);
            canvas.save();
            canvas.translate((i - hm.L(34.0f)) / 2.0f, hm.L(15.0f));
            this.n.draw(canvas);
            canvas.restore();
        }
    }

    public oj8(Uri uri) {
        this.b = null;
        this.c = uri;
        String y = MediaController.y(uri);
        this.d = y;
        String[] split = y.split("\\.");
        String str = split.length > 1 ? split[split.length - 1] : "?";
        this.f = str;
        this.e = 0L;
        int l1 = hm.l1(y, false);
        if (l1 != 0) {
            this.h = a.b.getResources().getDrawable(l1);
        } else {
            this.h = null;
        }
        if (!TextUtils.isEmpty(str)) {
            TextPaint textPaint = new TextPaint(1);
            mk9.p(textPaint, hm.L(13.0f));
            textPaint.setColor(brb.w0(null, brb.sj, false));
            this.n = new StaticLayout(TextUtils.ellipsize(str, textPaint, hm.L(34.0f), TextUtils.TruncateAt.END), textPaint, hm.L(34.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            return;
        }
        this.n = null;
    }
}
