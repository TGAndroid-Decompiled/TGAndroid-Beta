package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class d93 extends ut6 {
    public final int e;
    public final wxb f;
    public final kxb[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public d93(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, wxb wxbVar, kxb[] kxbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = wxbVar;
        this.h = kxbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        r1c.X(textView, p0c.d5, null);
        vu8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, o6f.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        r1c.X(textView2, p0c.h5, null);
        vu8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (wi6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, o6f.d(-2, -1.0f, (wi6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        h01 h01Var = new h01(activity);
        this.c = h01Var;
        h01Var.setReportChanges(true);
        h01Var.setDelegate(new pr4(this, (byte) 15));
        h01Var.setImportantForAccessibility(2);
        addView(h01Var, o6f.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(h01Var.getSeekBarAccessibilityDelegate());
    }
}
