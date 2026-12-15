package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class i93 extends rs6 {
    public final int e;
    public final qvb f;
    public final evb[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public i93(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, qvb qvbVar, evb[] evbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = qvbVar;
        this.h = evbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        izb.X(textView, gyb.d5, null);
        ft8.x(textView, 1, 16.0f, 1, 1);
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
        addView(textView, l3f.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        izb.X(textView2, gyb.h5, null);
        ft8.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (ki6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, l3f.d(-2, -1.0f, (ki6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        k01 k01Var = new k01(activity);
        this.c = k01Var;
        k01Var.setReportChanges(true);
        k01Var.setDelegate(new xl4(this, (byte) 17));
        k01Var.setImportantForAccessibility(2);
        addView(k01Var, l3f.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(k01Var.getSeekBarAccessibilityDelegate());
    }
}
