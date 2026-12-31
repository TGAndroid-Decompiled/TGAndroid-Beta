package defpackage;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class hw5 extends ClickableSpan {
    public final sy0[] a;
    public final csb b;

    public hw5(sy0[] sy0VarArr, csb csbVar) {
        this.a = sy0VarArr;
        this.b = csbVar;
    }

    @Override
    public final void onClick(View view) {
        this.a[0].dismiss();
        e T = LaunchActivity.T();
        if (T != null) {
            T.presentFragment(ProfileActivity.m3(this.b.user_id));
        }
    }

    @Override
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(false);
    }
}
