package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.a;
public final class qi extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public qi(Context context, nvb nvbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, n0f.o(-2, -2));
        qwb.X(textView, svb.z6, nvbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(ul.M(40.0f), 0, ul.M(40.0f), ul.M(128.0f));
        addView(textView, n0f.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = 3;
        switch (this.a) {
            case 0:
                pi piVar = (pi) this.d;
                ni niVar = (ni) this.c;
                this.b = true;
                Point point = ul.q;
                if (point.x <= point.y) {
                    i3 = 5;
                }
                niVar.setItemCount(i3);
                piVar.setItemCount(i3);
                niVar.getLayoutParams().height = ul.M(42.0f) * i3;
                piVar.getLayoutParams().height = ul.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (ul.Q1()) {
                    ((TextView) this.c).setPadding(ul.M(40.0f), 0, ul.M(40.0f), ul.M(128.0f));
                } else if (rotation != 3 && rotation != 1) {
                    ((TextView) this.c).setPadding(ul.M(40.0f), 0, ul.M(40.0f), ul.M(128.0f));
                } else {
                    ((TextView) this.c).setPadding(ul.M(40.0f), 0, ul.M(40.0f), 0);
                }
                this.b = false;
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void requestLayout() {
        switch (this.a) {
            case 0:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
            default:
                if (!this.b) {
                    super.requestLayout();
                    return;
                }
                return;
        }
    }

    public qi(Activity activity, ni niVar, pi piVar) {
        super(activity);
        this.c = niVar;
        this.d = piVar;
        this.b = false;
    }
}
