package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class r8a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public q9a e;
    public final s8a f;

    public r8a(s8a s8aVar) {
        this.f = s8aVar;
        ImageReceiver imageReceiver = new ImageReceiver(s8aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(ol.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(ol.M(13.0f));
    }

    public final void a(int i) {
        s8a s8aVar = this.f;
        ArrayList arrayList = s8aVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (q9a) arrayList.get(i);
            boolean z = s8aVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            q9a q9aVar = this.e;
            TL_stories.StoryItem storyItem = q9aVar.a;
            if (storyItem != null) {
                ncb.x(imageReceiver, storyItem);
            } else {
                wbb wbbVar = q9aVar.b;
                y45[] y45VarArr = ncb.a;
                if (wbbVar.c.K) {
                    imageReceiver.Z(dr5.g(wbbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(dr5.g(wbbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            s8a.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        s8a s8aVar = this.f;
        int i = (int) (s8aVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = g6b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            s8a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = g6b.c(spannableStringBuilder2, textPaint, (int) (s8aVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
