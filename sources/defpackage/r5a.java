package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class r5a {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public q6a e;
    public final s5a f;

    public r5a(s5a s5aVar) {
        this.f = s5aVar;
        ImageReceiver imageReceiver = new ImageReceiver(s5aVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(gl.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(gl.M(13.0f));
    }

    public final void a(int i) {
        s5a s5aVar = this.f;
        ArrayList arrayList = s5aVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (q6a) arrayList.get(i);
            boolean z = s5aVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            q6a q6aVar = this.e;
            TL_stories.StoryItem storyItem = q6aVar.a;
            if (storyItem != null) {
                i9b.x(imageReceiver, storyItem);
            } else {
                r8b r8bVar = q6aVar.b;
                l25[] l25VarArr = i9b.a;
                if (r8bVar.c.K) {
                    imageReceiver.Z(io5.g(r8bVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(io5.g(r8bVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            s5a.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        s5a s5aVar = this.f;
        int i = (int) (s5aVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = c3b.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            s5a.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = c3b.c(spannableStringBuilder2, textPaint, (int) (s5aVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
