package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class ska {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public sla e;
    public final tka f;

    public ska(tka tkaVar) {
        this.f = tkaVar;
        ImageReceiver imageReceiver = new ImageReceiver(tkaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.C1 = true;
        imageReceiver.p0(cn.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(cn.M(13.0f));
    }

    public final void a(int i) {
        tka tkaVar = this.f;
        ArrayList arrayList = tkaVar.I;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (sla) arrayList.get(i);
            boolean z = tkaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.H();
            }
            sla slaVar = this.e;
            TL_stories.StoryItem storyItem = slaVar.a;
            if (storyItem != null) {
                lpb.x(imageReceiver, storyItem);
            } else {
                tob tobVar = slaVar.b;
                gd5[] gd5VarArr = lpb.a;
                if (tobVar.c.K) {
                    imageReceiver.Y(tz5.g(tobVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Y(tz5.g(tobVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            tka.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        tka tkaVar = this.f;
        int i = (int) (tkaVar.N + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = fjb.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            tka.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = fjb.c(spannableStringBuilder2, textPaint, (int) (tkaVar.N + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
