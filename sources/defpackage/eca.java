package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class eca {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public dda e;
    public final fca f;

    public eca(fca fcaVar) {
        this.f = fcaVar;
        ImageReceiver imageReceiver = new ImageReceiver(fcaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(bm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(bm.M(13.0f));
    }

    public final void a(int i) {
        fca fcaVar = this.f;
        ArrayList arrayList = fcaVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (dda) arrayList.get(i);
            boolean z = fcaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            dda ddaVar = this.e;
            TL_stories.StoryItem storyItem = ddaVar.a;
            if (storyItem != null) {
                rgb.x(imageReceiver, storyItem);
            } else {
                agb agbVar = ddaVar.b;
                j75[] j75VarArr = rgb.a;
                if (agbVar.c.K) {
                    imageReceiver.Z(st5.g(agbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(st5.g(agbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            fca.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        fca fcaVar = this.f;
        int i = (int) (fcaVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = kab.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            fca.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = kab.c(spannableStringBuilder2, textPaint, (int) (fcaVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
