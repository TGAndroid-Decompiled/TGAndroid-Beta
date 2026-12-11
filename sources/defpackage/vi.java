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
public final class vi extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public vi(Context context, ewb ewbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, b1f.o(-2, -2));
        hxb.X(textView, jwb.z6, ewbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(am.M(40.0f), 0, am.M(40.0f), am.M(128.0f));
        addView(textView, b1f.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = 3;
        switch (this.a) {
            case 0:
                ui uiVar = (ui) this.d;
                si siVar = (si) this.c;
                this.b = true;
                Point point = am.q;
                if (point.x <= point.y) {
                    i3 = 5;
                }
                siVar.setItemCount(i3);
                uiVar.setItemCount(i3);
                siVar.getLayoutParams().height = am.M(42.0f) * i3;
                uiVar.getLayoutParams().height = am.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (am.R1()) {
                    ((TextView) this.c).setPadding(am.M(40.0f), 0, am.M(40.0f), am.M(128.0f));
                } else if (rotation != 3 && rotation != 1) {
                    ((TextView) this.c).setPadding(am.M(40.0f), 0, am.M(40.0f), am.M(128.0f));
                } else {
                    ((TextView) this.c).setPadding(am.M(40.0f), 0, am.M(40.0f), 0);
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

    public vi(Activity activity, si siVar, ui uiVar) {
        super(activity);
        this.c = siVar;
        this.d = uiVar;
        this.b = false;
    }
}
