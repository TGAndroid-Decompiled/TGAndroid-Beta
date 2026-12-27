package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class lla {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public kma e;
    public final mla f;

    public lla(mla mlaVar) {
        this.f = mlaVar;
        ImageReceiver imageReceiver = new ImageReceiver(mlaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.C1 = true;
        imageReceiver.p0(an.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(an.M(13.0f));
    }

    public final void a(int i) {
        mla mlaVar = this.f;
        ArrayList arrayList = mlaVar.I;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (kma) arrayList.get(i);
            boolean z = mlaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.H();
            }
            kma kmaVar = this.e;
            TL_stories.StoryItem storyItem = kmaVar.a;
            if (storyItem != null) {
                dqb.x(imageReceiver, storyItem);
            } else {
                mpb mpbVar = kmaVar.b;
                dd5[] dd5VarArr = dqb.a;
                if (mpbVar.c.K) {
                    imageReceiver.Y(oz5.g(mpbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Y(oz5.g(mpbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            mla.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        mla mlaVar = this.f;
        int i = (int) (mlaVar.N + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = xjb.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            mla.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = xjb.c(spannableStringBuilder2, textPaint, (int) (mlaVar.N + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
