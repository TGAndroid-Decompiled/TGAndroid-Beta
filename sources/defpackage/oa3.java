package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class oa3 extends my6 {
    public final int e;
    public final r3c f;
    public final f3c[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public oa3(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, r3c r3cVar, f3c[] f3cVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = r3cVar;
        this.h = f3cVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        m7c.X(textView, j6c.d5, null);
        wz8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, zdf.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        m7c.X(textView2, j6c.h5, null);
        wz8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (on6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, zdf.d(-2, -1.0f, (on6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        a11 a11Var = new a11(activity);
        this.c = a11Var;
        a11Var.setReportChanges(true);
        a11Var.setDelegate(new br4(this, (byte) 15));
        a11Var.setImportantForAccessibility(2);
        addView(a11Var, zdf.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(a11Var.getSeekBarAccessibilityDelegate());
    }
}
