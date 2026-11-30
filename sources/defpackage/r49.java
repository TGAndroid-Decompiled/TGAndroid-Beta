package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
public final class r49 extends LinearLayout implements qrb {
    public final byte a = 0;
    public final trb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public r49(Activity activity, int i, long j, String str, trb trbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = trbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(hl.M(1.66f), 1.0f);
        textView.setGravity(17);
        q49 q49Var = new q49(activity, (byte) 0);
        this.d = q49Var;
        q49Var.setTextAlignment(4);
        q49Var.setGravity(17);
        q49Var.setTextSize(1, 12.0f);
        q49Var.setLineSpacing(hl.M(2.0f), 1.0f);
        q49Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        q49Var.setMaxWidth(hl.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(xd6.M0(2131742446, null));
            q49Var.setText(xd6.M0(2131742447, null));
            q49Var.setMaxWidth(Math.min(hl.M(160.0f), ni5.a(q49Var.getText(), q49Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(xd6.M0(2131752738, null));
            q49Var.setText(xd6.M0(2131752739, null));
            q49Var.setMaxWidth(Math.min(hl.M(160.0f), ni5.a(q49Var.getText(), q49Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(xd6.M0(2131752806, null));
            q49Var.setText(xd6.M0(2131752807, null));
            q49Var.setMaxWidth(Math.min(hl.M(160.0f), ni5.a(q49Var.getText(), q49Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                o49 c = p49.f(wec.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(xd6.M0(2131752640, null));
                q49Var.setMaxWidth(hl.M(208.0f));
                q49Var.setTextAlignment(2);
                q49Var.setGravity(3);
                q49Var.setText(hl.T2(xd6.a0(null, null, 2131752642, str2)));
                q49Var.setPadding(hl.M(28.0f), 0, 0, 0);
                q49 q49Var2 = new q49(activity, (byte) 0);
                this.e = q49Var2;
                q49Var2.setMaxWidth(hl.M(208.0f));
                q49Var2.setTextAlignment(2);
                q49Var2.setGravity(3);
                q49Var2.setTextSize(1, 13.0f);
                q49Var2.setText(hl.T2(xd6.M0(2131752641, null)));
                q49Var2.setPadding(hl.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, rwe.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, rwe.t(-2, -2, 49, 20, 0, 20, 6));
        addView(q49Var, rwe.t(-2, -2, 49, i3, 0, i3, ((q49) this.e) == null ? 19 : 9));
        View view = (q49) this.e;
        if (view != null) {
            addView(view, rwe.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(xrb.G6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824));
                return;
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    @Override
    public final void updateColors() {
        byte b = this.a;
        TextView textView = this.e;
        TextView textView2 = this.c;
        trb trbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                q49 q49Var = (q49) view;
                if (textView2 != null && q49Var != null) {
                    int i = xrb.Zc;
                    textView2.setTextColor(xrb.v0(i, trbVar));
                    q49Var.setTextColor(xrb.v0(i, trbVar));
                    q49 q49Var2 = (q49) textView;
                    if (q49Var2 != null) {
                        q49Var2.setTextColor(xrb.v0(i, trbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = xrb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(xrb.v0(i2, trbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(xrb.v0(i2, trbVar));
                textView.setTextColor(xrb.p1(0.75f, xrb.v0(i2, trbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public r49(Context context, bj9 bj9Var, trb trbVar) {
        super(context);
        this.b = trbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, rwe.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, rwe.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), rwe.p(0, -2, 1.0f, 119));
        addView(textView2, rwe.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(bj9Var.a);
        textView.setText(bj9Var.b);
        textView2.setText((CharSequence) bj9Var.c.get(0));
        updateColors();
    }
}
