package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class cea {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public cfa e;
    public final dea f;

    public cea(dea deaVar) {
        this.f = deaVar;
        ImageReceiver imageReceiver = new ImageReceiver(deaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.z1 = true;
        imageReceiver.o0(bm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(bm.M(13.0f));
    }

    public final void a(int i) {
        dea deaVar = this.f;
        ArrayList arrayList = deaVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (cfa) arrayList.get(i);
            boolean z = deaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.H();
            }
            cfa cfaVar = this.e;
            TL_stories.StoryItem storyItem = cfaVar.a;
            if (storyItem != null) {
                oib.x(imageReceiver, storyItem);
            } else {
                xhb xhbVar = cfaVar.b;
                u75[] u75VarArr = oib.a;
                if (xhbVar.c.K) {
                    imageReceiver.X(gu5.g(xhbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.X(gu5.g(xhbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            dea.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        dea deaVar = this.f;
        int i = (int) (deaVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = gcb.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            dea.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = gcb.c(spannableStringBuilder2, textPaint, (int) (deaVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
