package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class qb3 extends iz6 {
    public final int e;
    public final m4c f;
    public final a4c[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public qb3(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, m4c m4cVar, a4c[] a4cVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = m4cVar;
        this.h = a4cVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        f8c.X(textView, d7c.d5, null);
        k09.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, eff.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        f8c.X(textView2, d7c.h5, null);
        k09.x(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (uo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, eff.d(-2, -1.0f, (uo6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        y11 y11Var = new y11(activity);
        this.c = y11Var;
        y11Var.setReportChanges(true);
        y11Var.setDelegate(new sp4(this, (byte) 18));
        y11Var.setImportantForAccessibility(2);
        addView(y11Var, eff.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(y11Var.getSeekBarAccessibilityDelegate());
    }
}
