package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class q8a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public p9a e;
    public final r8a f;

    public q8a(r8a r8aVar) {
        this.f = r8aVar;
        ImageReceiver imageReceiver = new ImageReceiver(r8aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(ol.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(ol.M(13.0f));
    }

    public final void a(int i) {
        r8a r8aVar = this.f;
        ArrayList arrayList = r8aVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (p9a) arrayList.get(i);
            boolean z = r8aVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            p9a p9aVar = this.e;
            TL_stories.StoryItem storyItem = p9aVar.a;
            if (storyItem != null) {
                mcb.x(imageReceiver, storyItem);
            } else {
                vbb vbbVar = p9aVar.b;
                x45[] x45VarArr = mcb.a;
                if (vbbVar.c.K) {
                    imageReceiver.Z(cr5.g(vbbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(cr5.g(vbbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            r8a.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        r8a r8aVar = this.f;
        int i = (int) (r8aVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = f6b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            r8a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = f6b.c(spannableStringBuilder2, textPaint, (int) (r8aVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
