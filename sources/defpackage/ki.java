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
public final class ki extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public ki(Context context, hvb hvbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, j0f.o(-2, -2));
        jwb.X(textView, lvb.z6, hvbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(pl.M(40.0f), 0, pl.M(40.0f), pl.M(128.0f));
        addView(textView, j0f.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = 3;
        switch (this.a) {
            case 0:
                ji jiVar = (ji) this.d;
                hi hiVar = (hi) this.c;
                this.b = true;
                Point point = pl.q;
                if (point.x <= point.y) {
                    i3 = 5;
                }
                hiVar.setItemCount(i3);
                jiVar.setItemCount(i3);
                hiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                jiVar.getLayoutParams().height = pl.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (pl.Q1()) {
                    ((TextView) this.c).setPadding(pl.M(40.0f), 0, pl.M(40.0f), pl.M(128.0f));
                } else if (rotation != 3 && rotation != 1) {
                    ((TextView) this.c).setPadding(pl.M(40.0f), 0, pl.M(40.0f), pl.M(128.0f));
                } else {
                    ((TextView) this.c).setPadding(pl.M(40.0f), 0, pl.M(40.0f), 0);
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

    public ki(Activity activity, hi hiVar, ji jiVar) {
        super(activity);
        this.c = hiVar;
        this.d = jiVar;
        this.b = false;
    }
}
