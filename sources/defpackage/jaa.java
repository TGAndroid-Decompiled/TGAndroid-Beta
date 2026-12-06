package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class jaa {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public jba e;
    public final kaa f;

    public jaa(kaa kaaVar) {
        this.f = kaaVar;
        ImageReceiver imageReceiver = new ImageReceiver(kaaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(ul.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(ul.M(13.0f));
    }

    public final void a(int i) {
        kaa kaaVar = this.f;
        ArrayList arrayList = kaaVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (jba) arrayList.get(i);
            boolean z = kaaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            jba jbaVar = this.e;
            TL_stories.StoryItem storyItem = jbaVar.a;
            if (storyItem != null) {
                meb.x(imageReceiver, storyItem);
            } else {
                udb udbVar = jbaVar.b;
                n55[] n55VarArr = meb.a;
                if (udbVar.c.K) {
                    imageReceiver.Z(sr5.g(udbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(sr5.g(udbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            kaa.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        kaa kaaVar = this.f;
        int i = (int) (kaaVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = d8b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            kaa.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = d8b.c(spannableStringBuilder2, textPaint, (int) (kaaVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
