package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class fca {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public eda e;
    public final gca f;

    public fca(gca gcaVar) {
        this.f = gcaVar;
        ImageReceiver imageReceiver = new ImageReceiver(gcaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(bm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(bm.M(13.0f));
    }

    public final void a(int i) {
        gca gcaVar = this.f;
        ArrayList arrayList = gcaVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (eda) arrayList.get(i);
            boolean z = gcaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            eda edaVar = this.e;
            TL_stories.StoryItem storyItem = edaVar.a;
            if (storyItem != null) {
                sgb.x(imageReceiver, storyItem);
            } else {
                bgb bgbVar = edaVar.b;
                k75[] k75VarArr = sgb.a;
                if (bgbVar.c.K) {
                    imageReceiver.Z(tt5.g(bgbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(tt5.g(bgbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            gca.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        gca gcaVar = this.f;
        int i = (int) (gcaVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = lab.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            gca.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = lab.c(spannableStringBuilder2, textPaint, (int) (gcaVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
