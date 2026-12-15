package defpackage;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class hca {
    public final ImageReceiver a;
    public int b;
    public StaticLayout c;
    public final TextPaint d;
    public gda e;
    public final ica f;

    public hca(ica icaVar) {
        this.f = icaVar;
        ImageReceiver imageReceiver = new ImageReceiver(icaVar);
        this.a = imageReceiver;
        TextPaint textPaint = new TextPaint(1);
        this.d = textPaint;
        imageReceiver.A1 = true;
        imageReceiver.q0(bm.M(6.0f));
        textPaint.setColor(-1);
        textPaint.setTextSize(bm.M(13.0f));
    }

    public final void a(int i) {
        ica icaVar = this.f;
        ArrayList arrayList = icaVar.F;
        if (i >= 0 && i < arrayList.size()) {
            this.e = (gda) arrayList.get(i);
            boolean z = icaVar.w;
            ImageReceiver imageReceiver = this.a;
            if (z) {
                imageReceiver.I();
            }
            gda gdaVar = this.e;
            TL_stories.StoryItem storyItem = gdaVar.a;
            if (storyItem != null) {
                ugb.x(imageReceiver, storyItem);
            } else {
                dgb dgbVar = gdaVar.b;
                m75[] m75VarArr = ugb.a;
                if (dgbVar.c.K) {
                    imageReceiver.Z(vt5.g(dgbVar.f), "320_180", null, null, null, 0L, null, null, 0);
                } else {
                    imageReceiver.Z(vt5.g(dgbVar.e), "320_180", null, null, null, 0L, null, null, 0);
                }
            }
            b();
        }
    }

    public final void b() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        TL_stories.StoryItem storyItem = this.e.a;
        if (storyItem != null) {
            ica.a(spannableStringBuilder, storyItem.views, false);
        }
        if (spannableStringBuilder.length() == 0) {
            this.c = null;
            return;
        }
        ica icaVar = this.f;
        int i = (int) (icaVar.K + 1.0f);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextPaint textPaint = this.d;
        StaticLayout c = nab.c(spannableStringBuilder, textPaint, i, alignment, 0.0f, null, Integer.MAX_VALUE, 1, true);
        this.c = c;
        if (c.getLineCount() > 1) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("");
            ica.a(spannableStringBuilder2, this.e.a.views, true);
            this.c = nab.c(spannableStringBuilder2, textPaint, (int) (icaVar.K + 1.0f), alignment, 0.0f, null, Integer.MAX_VALUE, 2, true);
        }
    }
}
