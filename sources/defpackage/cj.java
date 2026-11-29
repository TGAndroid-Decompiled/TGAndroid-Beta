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
public final class cj extends LinearLayout {
    public final byte a = 0;
    public boolean b;
    public final View c;
    public final View d;

    public cj(Context context, wqb wqbVar) {
        super(context);
        TextView textView = new TextView(context);
        this.c = textView;
        View imageView = new ImageView(context);
        this.d = imageView;
        setOrientation(1);
        setGravity(17);
        addView(imageView, dve.o(-2, -2));
        asb.X(textView, brb.z6, wqbVar);
        textView.setGravity(17);
        textView.setTextSize(1, 17.0f);
        textView.setPadding(hm.L(40.0f), 0, hm.L(40.0f), hm.L(128.0f));
        addView(textView, dve.t(-2, -2, 17, 0, 24, 0, 0));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = 3;
        switch (this.a) {
            case 0:
                bj bjVar = (bj) this.d;
                zi ziVar = (zi) this.c;
                this.b = true;
                Point point = hm.q;
                if (point.x <= point.y) {
                    i3 = 5;
                }
                ziVar.setItemCount(i3);
                bjVar.setItemCount(i3);
                ziVar.getLayoutParams().height = hm.L(42.0f) * i3;
                bjVar.getLayoutParams().height = hm.L(42.0f) * i3;
                this.b = false;
                super.onMeasure(i, i2);
                return;
            default:
                int rotation = ((WindowManager) a.b.getSystemService("window")).getDefaultDisplay().getRotation();
                this.b = true;
                if (hm.O1()) {
                    ((TextView) this.c).setPadding(hm.L(40.0f), 0, hm.L(40.0f), hm.L(128.0f));
                } else if (rotation != 3 && rotation != 1) {
                    ((TextView) this.c).setPadding(hm.L(40.0f), 0, hm.L(40.0f), hm.L(128.0f));
                } else {
                    ((TextView) this.c).setPadding(hm.L(40.0f), 0, hm.L(40.0f), 0);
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

    public cj(Activity activity, zi ziVar, bj bjVar) {
        super(activity);
        this.c = ziVar;
        this.d = bjVar;
        this.b = false;
    }
}
