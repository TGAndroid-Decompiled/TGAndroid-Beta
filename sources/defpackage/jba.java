package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class jba {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public ica e;
    public final kba f;

    public jba(kba kbaVar) {
        this.f = kbaVar;
        ImageReceiver imageReceiver = new ImageReceiver(kbaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.C1 = true;
        imageReceiver.o0(nm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(nm.M(13.0f));
    }

    public final void a(int i) {
        kba kbaVar = this.f;
        ArrayList arrayList = kbaVar.I;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (ica) arrayList.get(i);
            boolean z = kbaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.H();
            }
            ica icaVar = this.e;
            TL_stories.StoryItem storyItem = icaVar.a;
            if (storyItem != null) {
                teb.x(imageReceiver, storyItem);
            } else {
                ceb cebVar = icaVar.b;
                a95[] a95VarArr = teb.a;
                if (cebVar.c.K) {
                    imageReceiver.X(yt5.g(cebVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.X(yt5.g(cebVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            kba.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        kba kbaVar = this.f;
        int i = (int) (kbaVar.N + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = t8b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            kba.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = t8b.c(spannableStringBuilder2, textPaint, (int) (kbaVar.N + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
