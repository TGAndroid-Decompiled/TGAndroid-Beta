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
public final class q59 extends LinearLayout implements ssb {
    public final byte a = 0;
    public final vsb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public q59(Activity activity, int i, long j, String str, vsb vsbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = vsbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(gl.M(1.66f), 1.0f);
        textView.setGravity(17);
        p59 p59Var = new p59(activity, (byte) 0);
        this.d = p59Var;
        p59Var.setTextAlignment(4);
        p59Var.setGravity(17);
        p59Var.setTextSize(1, 12.0f);
        p59Var.setLineSpacing(gl.M(2.0f), 1.0f);
        p59Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        p59Var.setMaxWidth(gl.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(ue6.M0(2131742446, null));
            p59Var.setText(ue6.M0(2131742447, null));
            p59Var.setMaxWidth(Math.min(gl.M(160.0f), kj5.a(p59Var.getText(), p59Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(ue6.M0(2131752738, null));
            p59Var.setText(ue6.M0(2131752739, null));
            p59Var.setMaxWidth(Math.min(gl.M(160.0f), kj5.a(p59Var.getText(), p59Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(ue6.M0(2131752806, null));
            p59Var.setText(ue6.M0(2131752807, null));
            p59Var.setMaxWidth(Math.min(gl.M(160.0f), kj5.a(p59Var.getText(), p59Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                n59 c = o59.f(yfc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(ue6.M0(2131752640, null));
                p59Var.setMaxWidth(gl.M(208.0f));
                p59Var.setTextAlignment(2);
                p59Var.setGravity(3);
                p59Var.setText(gl.T2(ue6.a0(null, null, 2131752642, str2)));
                p59Var.setPadding(gl.M(28.0f), 0, 0, 0);
                p59 p59Var2 = new p59(activity, (byte) 0);
                this.e = p59Var2;
                p59Var2.setMaxWidth(gl.M(208.0f));
                p59Var2.setTextAlignment(2);
                p59Var2.setGravity(3);
                p59Var2.setTextSize(1, 13.0f);
                p59Var2.setText(gl.T2(ue6.M0(2131752641, null)));
                p59Var2.setPadding(gl.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, rxe.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, rxe.t(-2, -2, 49, 20, 0, 20, 6));
        addView(p59Var, rxe.t(-2, -2, 49, i3, 0, i3, ((p59) this.e) == null ? 19 : 9));
        View view = (p59) this.e;
        if (view != null) {
            addView(view, rxe.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(zsb.G6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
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
        vsb vsbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                p59 p59Var = (p59) view;
                if (textView2 != null && p59Var != null) {
                    int i = zsb.Zc;
                    textView2.setTextColor(zsb.v0(i, vsbVar));
                    p59Var.setTextColor(zsb.v0(i, vsbVar));
                    p59 p59Var2 = (p59) textView;
                    if (p59Var2 != null) {
                        p59Var2.setTextColor(zsb.v0(i, vsbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = zsb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(zsb.v0(i2, vsbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(zsb.v0(i2, vsbVar));
                textView.setTextColor(zsb.p1(0.75f, zsb.v0(i2, vsbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public q59(Context context, bk9 bk9Var, vsb vsbVar) {
        super(context);
        this.b = vsbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, rxe.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, rxe.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), rxe.p(0, -2, 1.0f, 119));
        addView(textView2, rxe.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(bk9Var.a);
        textView.setText(bk9Var.b);
        textView2.setText((CharSequence) bk9Var.c.get(0));
        updateColors();
    }
}
