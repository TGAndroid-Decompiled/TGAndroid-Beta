package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class kb3 extends pz6 {
    public final int e;
    public final xod f;
    public final lod[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public kb3(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, xod xodVar, lod[] lodVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = xodVar;
        this.h = lodVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        qsd.X(textView, ord.d5, null);
        g19.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, tzg.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        qsd.X(textView2, ord.h5, null);
        g19.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (qo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, tzg.d(-2, -1.0f, (qo6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        u11 u11Var = new u11(activity);
        this.c = u11Var;
        u11Var.setReportChanges(true);
        u11Var.setDelegate(new zo4(this, (byte) 16));
        u11Var.setImportantForAccessibility(2);
        addView(u11Var, tzg.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(u11Var.getSeekBarAccessibilityDelegate());
    }
}
