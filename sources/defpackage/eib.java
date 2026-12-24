package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class eib extends ClickableSpan {
    public final i01[] a;
    public final long b;

    public eib(i01[] i01VarArr, long j) {
        this.a = i01VarArr;
        this.b = j;
    }

    @Override
    public final void onClick(View view) {
        this.a[0].dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(yx1.na(this.b));
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
