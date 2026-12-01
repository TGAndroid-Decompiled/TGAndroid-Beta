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
public final class v59 extends LinearLayout implements xsb {
    public final byte a = 0;
    public final atb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public v59(Activity activity, int i, long j, String str, atb atbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = atbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(gl.M(1.66f), 1.0f);
        textView.setGravity(17);
        u59 u59Var = new u59(activity, (byte) 0);
        this.d = u59Var;
        u59Var.setTextAlignment(4);
        u59Var.setGravity(17);
        u59Var.setTextSize(1, 12.0f);
        u59Var.setLineSpacing(gl.M(2.0f), 1.0f);
        u59Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        u59Var.setMaxWidth(gl.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(ue6.M0(2131742444, null));
            u59Var.setText(ue6.M0(2131742445, null));
            u59Var.setMaxWidth(Math.min(gl.M(160.0f), kj5.a(u59Var.getText(), u59Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(ue6.M0(2131752738, null));
            u59Var.setText(ue6.M0(2131752739, null));
            u59Var.setMaxWidth(Math.min(gl.M(160.0f), kj5.a(u59Var.getText(), u59Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(ue6.M0(2131752806, null));
            u59Var.setText(ue6.M0(2131752807, null));
            u59Var.setMaxWidth(Math.min(gl.M(160.0f), kj5.a(u59Var.getText(), u59Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                s59 c = t59.f(dgc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(ue6.M0(2131752640, null));
                u59Var.setMaxWidth(gl.M(208.0f));
                u59Var.setTextAlignment(2);
                u59Var.setGravity(3);
                u59Var.setText(gl.T2(ue6.a0(null, null, 2131752642, str2)));
                u59Var.setPadding(gl.M(28.0f), 0, 0, 0);
                u59 u59Var2 = new u59(activity, (byte) 0);
                this.e = u59Var2;
                u59Var2.setMaxWidth(gl.M(208.0f));
                u59Var2.setTextAlignment(2);
                u59Var2.setGravity(3);
                u59Var2.setTextSize(1, 13.0f);
                u59Var2.setText(gl.T2(ue6.M0(2131752641, null)));
                u59Var2.setPadding(gl.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, vxe.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, vxe.t(-2, -2, 49, 20, 0, 20, 6));
        addView(u59Var, vxe.t(-2, -2, 49, i3, 0, i3, ((u59) this.e) == null ? 19 : 9));
        View view = (u59) this.e;
        if (view != null) {
            addView(view, vxe.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(etb.G6));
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
        atb atbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                u59 u59Var = (u59) view;
                if (textView2 != null && u59Var != null) {
                    int i = etb.Zc;
                    textView2.setTextColor(etb.v0(i, atbVar));
                    u59Var.setTextColor(etb.v0(i, atbVar));
                    u59 u59Var2 = (u59) textView;
                    if (u59Var2 != null) {
                        u59Var2.setTextColor(etb.v0(i, atbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = etb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(etb.v0(i2, atbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(etb.v0(i2, atbVar));
                textView.setTextColor(etb.p1(0.75f, etb.v0(i2, atbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public v59(Context context, fk9 fk9Var, atb atbVar) {
        super(context);
        this.b = atbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, vxe.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, vxe.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), vxe.p(0, -2, 1.0f, 119));
        addView(textView2, vxe.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(fk9Var.a);
        textView.setText(fk9Var.b);
        textView2.setText((CharSequence) fk9Var.c.get(0));
        updateColors();
    }
}
