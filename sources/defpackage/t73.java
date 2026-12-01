package defpackage;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.ui.DataAutoDownloadActivity;
public final class t73 extends bp6 {
    public final int e;
    public final iqb f;
    public final wpb[] h;
    public final AnimatorSet[] n;
    public final DataAutoDownloadActivity r;

    public t73(DataAutoDownloadActivity dataAutoDownloadActivity, Activity activity, int i, iqb iqbVar, wpb[] wpbVarArr, AnimatorSet[] animatorSetArr) {
        super(activity);
        int i2;
        int i3;
        int i4;
        this.r = dataAutoDownloadActivity;
        this.e = i;
        this.f = iqbVar;
        this.h = wpbVarArr;
        this.n = animatorSetArr;
        setWillNotDraw(false);
        TextView textView = new TextView(activity);
        this.a = textView;
        xtb.X(textView, zsb.j5, null);
        vo8.w(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 48);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setImportantForAccessibility(2);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        addView(textView, rxe.d(-1, -1.0f, i3 | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        TextView textView2 = new TextView(activity);
        this.b = textView2;
        xtb.X(textView2, zsb.n5, null);
        vo8.w(textView2, 1, 16.0f, 1, 1);
        textView2.setSingleLine(true);
        if (ue6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        textView2.setGravity(i4 | 48);
        textView2.setImportantForAccessibility(2);
        addView(textView2, rxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 48, 21.0f, 13.0f, 21.0f, 0.0f));
        nz0 nz0Var = new nz0(activity);
        this.c = nz0Var;
        nz0Var.setReportChanges(true);
        nz0Var.setDelegate(new th4(this, (byte) 17));
        nz0Var.setImportantForAccessibility(2);
        addView(nz0Var, rxe.d(-1, 38.0f, 51, 6.0f, 36.0f, 6.0f, 0.0f));
        setImportantForAccessibility(1);
        setAccessibilityDelegate(nz0Var.getSeekBarAccessibilityDelegate());
    }
}
