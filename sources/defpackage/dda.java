package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class dda {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public cea e;
    public final eda f;

    public dda(eda edaVar) {
        this.f = edaVar;
        ImageReceiver imageReceiver = new ImageReceiver(edaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.C1 = true;
        imageReceiver.o0(nm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(nm.M(13.0f));
    }

    public final void a(int i) {
        eda edaVar = this.f;
        ArrayList arrayList = edaVar.I;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (cea) arrayList.get(i);
            boolean z = edaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.H();
            }
            cea ceaVar = this.e;
            TL_stories.StoryItem storyItem = ceaVar.a;
            if (storyItem != null) {
                mgb.x(imageReceiver, storyItem);
            } else {
                wfb wfbVar = ceaVar.b;
                b95[] b95VarArr = mgb.a;
                if (wfbVar.c.K) {
                    imageReceiver.X(au5.g(wfbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.X(au5.g(wfbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            eda.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        eda edaVar = this.f;
        int i = (int) (edaVar.N + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = mab.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            eda.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = mab.c(spannableStringBuilder2, textPaint, (int) (edaVar.N + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
