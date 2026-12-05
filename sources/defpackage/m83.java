package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class m83 extends gq6 {
    public final int e;
    public final tsb f;
    public final hsb[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public m83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, tsb tsbVar, hsb[] hsbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = tsbVar;
        this.h = hsbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        jwb.X(textView, lvb.j5, null);
        xq8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (ag6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, j0f.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        jwb.X(textView2, lvb.n5, null);
        xq8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (ag6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, j0f.d(-2, -1.0f, (ag6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        a01 a01Var = new a01(activity);
        this.c = a01Var;
        a01Var.setReportChanges(true);
        a01Var.setDelegate(new yi4(this, (byte) 17));
        a01Var.setImportantForAccessibility(2);
        addView(a01Var, j0f.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(a01Var.getSeekBarAccessibilityDelegate());
    }
}
