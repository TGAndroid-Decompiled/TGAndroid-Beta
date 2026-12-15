package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class bca {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public ada e;
    public final cca f;

    public bca(cca ccaVar) {
        this.f = ccaVar;
        ImageReceiver imageReceiver = new ImageReceiver(ccaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(bm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(bm.M(13.0f));
    }

    public final void a(int i) {
        cca ccaVar = this.f;
        ArrayList arrayList = ccaVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (ada) arrayList.get(i);
            boolean z = ccaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            ada adaVar = this.e;
            TL_stories.StoryItem storyItem = adaVar.a;
            if (storyItem != null) {
                ogb.x(imageReceiver, storyItem);
            } else {
                xfb xfbVar = adaVar.b;
                h75[] h75VarArr = ogb.a;
                if (xfbVar.c.K) {
                    imageReceiver.Z(qt5.g(xfbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(qt5.g(xfbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            cca.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        cca ccaVar = this.f;
        int i = (int) (ccaVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = hab.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            cca.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = hab.c(spannableStringBuilder2, textPaint, (int) (ccaVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
