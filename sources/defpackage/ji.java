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
public final class ji extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public ji(Context context, stb stbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, tye.o(-2, -2));
        vub.X(textView, xtb.z6, stbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(ol.M(40.0f), 0, ol.M(40.0f), ol.M(128.0f));
        addView(textView, tye.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = 3;
        switch (this.a) {
            case 0:
                ii iiVar = (ii) this.d;
                gi giVar = (gi) this.c;
                this.b = true;
                Point point = ol.q;
                if (point.x <= point.y) {
                    i3 = 5;
                }
                giVar.setItemCount(i3);
                iiVar.setItemCount(i3);
                giVar.getLayoutParams().height = ol.M(42.0f) * i3;
                iiVar.getLayoutParams().height = ol.M(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (ol.P1()) {
                    ((TextView) this.c).setPadding(ol.M(40.0f), 0, ol.M(40.0f), ol.M(128.0f));
                } else if (rotation != 3 && rotation != 1) {
                    ((TextView) this.c).setPadding(ol.M(40.0f), 0, ol.M(40.0f), ol.M(128.0f));
                } else {
                    ((TextView) this.c).setPadding(ol.M(40.0f), 0, ol.M(40.0f), 0);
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

    public ji(Activity activity, gi giVar, ii iiVar) {
        super(activity);
        this.c = giVar;
        this.d = iiVar;
        this.b = false;
    }
}
