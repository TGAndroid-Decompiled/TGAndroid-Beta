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
public final class dh9 extends LinearLayout implements c6c {
    public final byte a = 0;
    public final f6c b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public dh9(Activity activity, int i, long j, String str, f6c f6cVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = f6cVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(cm.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(cm.M(1.66f), 1.0f);
        textView.setGravity(17);
        ch9 ch9Var = new ch9(activity, (byte) 0);
        this.d = ch9Var;
        ch9Var.setTextAlignment(4);
        ch9Var.setGravity(17);
        ch9Var.setTextSize(1, 12.0f);
        ch9Var.setLineSpacing(cm.M(2.0f), 1.0f);
        ch9Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        ch9Var.setMaxWidth(cm.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231615);
            textView.setText(on6.M0(2131742315, null));
            ch9Var.setText(on6.M0(2131742316, null));
            ch9Var.setMaxWidth(Math.min(cm.M(160.0f), pr5.a(ch9Var.getText(), ch9Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231615);
            textView.setText(on6.M0(2131752740, null));
            ch9Var.setText(on6.M0(2131752741, null));
            ch9Var.setMaxWidth(Math.min(cm.M(160.0f), pr5.a(ch9Var.getText(), ch9Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231612);
            textView.setText(on6.M0(2131752808, null));
            ch9Var.setText(on6.M0(2131752809, null));
            ch9Var.setMaxWidth(Math.min(cm.M(160.0f), pr5.a(ch9Var.getText(), ch9Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231623);
                ah9 c = bh9.f(ztc.w0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(on6.M0(2131752642, null));
                ch9Var.setMaxWidth(cm.M(208.0f));
                ch9Var.setTextAlignment(2);
                ch9Var.setGravity(3);
                ch9Var.setText(cm.V2(on6.a0(null, null, 2131752644, str2)));
                ch9Var.setPadding(cm.M(28.0f), 0, 0, 0);
                ch9 ch9Var2 = new ch9(activity, (byte) 0);
                this.e = ch9Var2;
                ch9Var2.setMaxWidth(cm.M(208.0f));
                ch9Var2.setTextAlignment(2);
                ch9Var2.setGravity(3);
                ch9Var2.setTextSize(1, 13.0f);
                ch9Var2.setText(cm.V2(on6.M0(2131752643, null)));
                ch9Var2.setPadding(cm.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, zdf.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, zdf.t(-2, -2, 49, 20, 0, 20, 6));
        addView(ch9Var, zdf.t(-2, -2, 49, i3, 0, i3, ((ch9) this.e) == null ? 19 : 9));
        View view = (ch9) this.e;
        if (view != null) {
            addView(view, zdf.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(j6c.A6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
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
        f6c f6cVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                ch9 ch9Var = (ch9) view;
                if (textView2 != null && ch9Var != null) {
                    int i = j6c.Tc;
                    textView2.setTextColor(j6c.u0(i, f6cVar));
                    ch9Var.setTextColor(j6c.u0(i, f6cVar));
                    ch9 ch9Var2 = (ch9) textView;
                    if (ch9Var2 != null) {
                        ch9Var2.setTextColor(j6c.u0(i, f6cVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = j6c.A6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(j6c.u0(i2, f6cVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(j6c.u0(i2, f6cVar));
                textView.setTextColor(j6c.p1(0.75f, j6c.u0(i2, f6cVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public dh9(Context context, fv9 fv9Var, f6c f6cVar) {
        super(context);
        this.b = f6cVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, zdf.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, zdf.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), zdf.p(0, -2, 1.0f, 119));
        addView(textView2, zdf.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(fv9Var.a);
        textView.setText(fv9Var.b);
        textView2.setText((CharSequence) fv9Var.c.get(0));
        updateColors();
    }
}
