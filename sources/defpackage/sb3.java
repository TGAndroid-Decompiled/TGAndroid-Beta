package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class sb3 extends xz6 {
    public final int e;
    public final s5c f;
    public final g5c[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public sb3(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, s5c s5cVar, g5c[] g5cVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = s5cVar;
        this.h = g5cVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        n9c.X(textView, l8c.d5, null);
        j19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (xo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (xo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, mgf.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        n9c.X(textView2, l8c.h5, null);
        j19.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (xo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, mgf.d(-2, -1.0f, (xo6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        a21 a21Var = new a21(activity);
        this.c = a21Var;
        a21Var.setReportChanges(true);
        a21Var.setDelegate(new up4(this, (byte) 18));
        a21Var.setImportantForAccessibility(2);
        addView(a21Var, mgf.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(a21Var.getSeekBarAccessibilityDelegate());
    }
}
