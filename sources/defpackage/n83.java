package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class n83 extends rs6 {
    public final int e;
    public final jge f;
    public final xfe[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public n83(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, jge jgeVar, xfe[] xfeVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = jgeVar;
        this.h = xfeVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        cke.X(textView, aje.d5, null);
        vs8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, nqh.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        cke.X(textView2, aje.h5, null);
        vs8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (ki6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, nqh.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        s01 s01Var = new s01(activity);
        this.c = s01Var;
        s01Var.setReportChanges(true);
        s01Var.setDelegate(new bf3(this, (byte) 20));
        s01Var.setImportantForAccessibility(2);
        addView(s01Var, nqh.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(s01Var.getSeekBarAccessibilityDelegate());
    }
}
