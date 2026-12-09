package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class eba {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public dca e;
    public final fba f;

    public eba(fba fbaVar) {
        this.f = fbaVar;
        ImageReceiver imageReceiver = new ImageReceiver(fbaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(bm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(bm.M(13.0f));
    }

    public final void a(int i) {
        fba fbaVar = this.f;
        ArrayList arrayList = fbaVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (dca) arrayList.get(i);
            boolean z = fbaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            dca dcaVar = this.e;
            TL_stories.StoryItem storyItem = dcaVar.a;
            if (storyItem != null) {
                hfb.x(imageReceiver, storyItem);
            } else {
                qeb qebVar = dcaVar.b;
                r65[] r65VarArr = hfb.a;
                if (qebVar.c.K) {
                    imageReceiver.Z(ws5.g(qebVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(ws5.g(qebVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            fba.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        fba fbaVar = this.f;
        int i = (int) (fbaVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = z8b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            fba.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = z8b.c(spannableStringBuilder2, textPaint, (int) (fbaVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
