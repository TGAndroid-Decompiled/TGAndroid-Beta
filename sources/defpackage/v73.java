package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class v73 extends vn6 {
    public final int e;
    public final job f;
    public final xnb[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public v73(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, job jobVar, xnb[] xnbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = jobVar;
        this.h = xnbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        asb.X(textView, brb.j5, null);
        um8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, dve.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        asb.X(textView2, brb.n5, null);
        um8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (nd6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        b01 b01Var = new b01(activity);
        this.c = b01Var;
        b01Var.setReportChanges(true);
        b01Var.setDelegate(new dj4(this, (byte) 15));
        b01Var.setImportantForAccessibility(2);
        addView(b01Var, dve.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(b01Var.getSeekBarAccessibilityDelegate());
    }
}
