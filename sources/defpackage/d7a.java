package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
public final class d7a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public a8a e;
    public final e7a f;

    public d7a(e7a e7aVar) {
        this.f = e7aVar;
        ImageReceiver imageReceiver = new ImageReceiver(e7aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.C1 = true;
        imageReceiver.o0(pm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(pm.M(13.0f));
    }

    public final void a(int i) {
        e7a e7aVar = this.f;
        ArrayList arrayList = e7aVar.I;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (a8a) arrayList.get(i);
            boolean z = e7aVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.H();
            }
            a8a a8aVar = this.e;
            e0d e0dVar = a8aVar.a;
            if (e0dVar != null) {
                h9b.x(imageReceiver, e0dVar);
            } else {
                s8b s8bVar = a8aVar.b;
                g65[] g65VarArr = h9b.a;
                if (s8bVar.c.K) {
                    imageReceiver.X(tq5.g(s8bVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.X(tq5.g(s8bVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        e0d e0dVar = this.e.a;
        if (e0dVar != null) {
            e7a.a(spannableStringBuilder, e0dVar.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        e7a e7aVar = this.f;
        int i = (int) (e7aVar.N + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = o3b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            e7a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = o3b.c(spannableStringBuilder2, textPaint, (int) (e7aVar.N + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
