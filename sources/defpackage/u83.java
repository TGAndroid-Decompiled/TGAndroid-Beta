package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class u83 extends sr6 {
    public final int e;
    public final rtb f;
    public final ftb[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public u83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, rtb rtbVar, ftb[] ftbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = rtbVar;
        this.h = ftbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        hxb.X(textView, jwb.j5, null);
        zr8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, b1f.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        hxb.X(textView2, jwb.n5, null);
        zr8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (jh6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, b1f.d(-2, -1.0f, (jh6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        k01 k01Var = new k01(activity);
        this.c = k01Var;
        k01Var.setReportChanges(true);
        k01Var.setDelegate(new dd3(this, (byte) 21));
        k01Var.setImportantForAccessibility(2);
        addView(k01Var, b1f.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(k01Var.getSeekBarAccessibilityDelegate());
    }
}
