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
public final class l39 extends LinearLayout implements hqb {
    public final byte a = 0;
    public final kqb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public l39(Activity activity, int i, long j, String str, kqb kqbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = kqbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(gl.M(1.66f), 1.0f);
        textView.setGravity(17);
        k39 k39Var = new k39(activity, (byte) 0);
        this.d = k39Var;
        k39Var.setTextAlignment(4);
        k39Var.setGravity(17);
        k39Var.setTextSize(1, 12.0f);
        k39Var.setLineSpacing(gl.M(2.0f), 1.0f);
        k39Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        k39Var.setMaxWidth(gl.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(sc6.M0(2131742519, null));
            k39Var.setText(sc6.M0(2131742520, null));
            k39Var.setMaxWidth(Math.min(gl.M(160.0f), jh5.a(k39Var.getText(), k39Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(sc6.M0(2131752738, null));
            k39Var.setText(sc6.M0(2131752739, null));
            k39Var.setMaxWidth(Math.min(gl.M(160.0f), jh5.a(k39Var.getText(), k39Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(sc6.M0(2131752806, null));
            k39Var.setText(sc6.M0(2131752807, null));
            k39Var.setMaxWidth(Math.min(gl.M(160.0f), jh5.a(k39Var.getText(), k39Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                i39 c = j39.f(pdc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(sc6.M0(2131752640, null));
                k39Var.setMaxWidth(gl.M(208.0f));
                k39Var.setTextAlignment(2);
                k39Var.setGravity(3);
                k39Var.setText(gl.T2(sc6.a0(null, null, 2131752642, str2)));
                k39Var.setPadding(gl.M(28.0f), 0, 0, 0);
                k39 k39Var2 = new k39(activity, (byte) 0);
                this.e = k39Var2;
                k39Var2.setMaxWidth(gl.M(208.0f));
                k39Var2.setTextAlignment(2);
                k39Var2.setGravity(3);
                k39Var2.setTextSize(1, 13.0f);
                k39Var2.setText(gl.T2(sc6.M0(2131752641, null)));
                k39Var2.setPadding(gl.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, que.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, que.t(-2, -2, 49, 20, 0, 20, 6));
        addView(k39Var, que.t(-2, -2, 49, i3, 0, i3, ((k39) this.e) == null ? 19 : 9));
        View view = (k39) this.e;
        if (view != null) {
            addView(view, que.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(pqb.G6));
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
        kqb kqbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                k39 k39Var = (k39) view;
                if (textView2 != null && k39Var != null) {
                    int i = pqb.Zc;
                    textView2.setTextColor(pqb.v0(i, kqbVar));
                    k39Var.setTextColor(pqb.v0(i, kqbVar));
                    k39 k39Var2 = (k39) textView;
                    if (k39Var2 != null) {
                        k39Var2.setTextColor(pqb.v0(i, kqbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = pqb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(pqb.v0(i2, kqbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(pqb.v0(i2, kqbVar));
                textView.setTextColor(pqb.p1(0.75f, pqb.v0(i2, kqbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public l39(Context context, uh9 uh9Var, kqb kqbVar) {
        super(context);
        this.b = kqbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, que.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, que.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), que.p(0, -2, 1.0f, 119));
        addView(textView2, que.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(uh9Var.a);
        textView.setText(uh9Var.b);
        textView2.setText((CharSequence) uh9Var.c.get(0));
        updateColors();
    }
}
