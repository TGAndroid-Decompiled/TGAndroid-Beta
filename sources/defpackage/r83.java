package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class r83 extends mq6 {
    public final int e;
    public final atb f;
    public final osb[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public r83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, atb atbVar, osb[] osbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = atbVar;
        this.h = osbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        qwb.X(textView, svb.j5, null);
        er8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (fg6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (fg6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, n0f.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        qwb.X(textView2, svb.n5, null);
        er8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (fg6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, n0f.d(-2, -1.0f, (fg6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        f01 f01Var = new f01(activity);
        this.c = f01Var;
        f01Var.setReportChanges(true);
        f01Var.setDelegate(new kt4(this, (byte) 13));
        f01Var.setImportantForAccessibility(2);
        addView(f01Var, n0f.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(f01Var.getSeekBarAccessibilityDelegate());
    }
}
