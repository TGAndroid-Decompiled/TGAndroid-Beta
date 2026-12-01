package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class c8a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public b9a e;
    public final d8a f;

    public c8a(d8a d8aVar) {
        this.f = d8aVar;
        ImageReceiver imageReceiver = new ImageReceiver(d8aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(gl.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(gl.M(13.0f));
    }

    public final void a(int i) {
        d8a d8aVar = this.f;
        ArrayList arrayList = d8aVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (b9a) arrayList.get(i);
            boolean z = d8aVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            b9a b9aVar = this.e;
            TL_stories.StoryItem storyItem = b9aVar.a;
            if (storyItem != null) {
                vbb.x(imageReceiver, storyItem);
            } else {
                dbb dbbVar = b9aVar.b;
                d45[] d45VarArr = vbb.a;
                if (dbbVar.c.K) {
                    imageReceiver.Z(iq5.g(dbbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(iq5.g(dbbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            d8a.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        d8a d8aVar = this.f;
        int i = (int) (d8aVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = n5b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            d8a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = n5b.c(spannableStringBuilder2, textPaint, (int) (d8aVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
