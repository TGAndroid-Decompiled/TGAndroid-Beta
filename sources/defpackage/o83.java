package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class o83 extends yt6 {
    public final int e;
    public final fje f;
    public final tie[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public o83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, fje fjeVar, tie[] tieVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = fjeVar;
        this.h = tieVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        ane.X(textView, yle.d5, null);
        nu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, euh.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        ane.X(textView2, yle.h5, null);
        nu8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (fj6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, euh.d(-2, -1.0f, (fj6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        t01 t01Var = new t01(activity);
        this.c = t01Var;
        t01Var.setReportChanges(true);
        t01Var.setDelegate(new cf3(this, (byte) 20));
        t01Var.setImportantForAccessibility(2);
        addView(t01Var, euh.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(t01Var.getSeekBarAccessibilityDelegate());
    }
}
