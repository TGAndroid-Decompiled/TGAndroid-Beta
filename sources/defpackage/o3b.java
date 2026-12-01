package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o3b extends ClickableSpan {
    public final yx0[] a;
    public final long b;

    public o3b(yx0[] yx0VarArr, long j) {
        this.a = yx0VarArr;
        this.b = j;
    }

    @Override
    public final void onClick(View view) {
        this.a[0].dismiss();
        e S = LaunchActivity.S();
        if (S != null) {
            S.presentFragment(ov1.fa(this.b));
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
