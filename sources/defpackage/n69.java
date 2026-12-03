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
public final class n69 extends LinearLayout implements ptb {
    public final byte a = 0;
    public final stb b;
    public final TextView c;
    public final View d;
    public final TextView e;

    public n69(Activity activity, int i, long j, String str, stb stbVar) {
        super(activity);
        String str2;
        setOrientation(1);
        this.b = stbVar;
        TextView textView = new TextView(activity);
        this.c = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setTextAlignment(4);
        textView.setLineSpacing(pl.M(1.66f), 1.0f);
        textView.setGravity(17);
        m69 m69Var = new m69(activity, (byte) 0);
        this.d = m69Var;
        m69Var.setTextAlignment(4);
        m69Var.setGravity(17);
        m69Var.setTextSize(1, 12.0f);
        m69Var.setLineSpacing(pl.M(2.0f), 1.0f);
        m69Var.setGravity(1);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        m69Var.setMaxWidth(pl.M(160.0f));
        int i2 = 22;
        if (i == 9) {
            imageView.setImageResource(2131231613);
            textView.setText(qf6.M0(2131742437, null));
            m69Var.setText(qf6.M0(2131742438, null));
            m69Var.setMaxWidth(Math.min(pl.M(160.0f), gk5.a(m69Var.getText(), m69Var.getPaint())));
        } else if ("hello".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231613);
            textView.setText(qf6.M0(2131752738, null));
            m69Var.setText(qf6.M0(2131752739, null));
            m69Var.setMaxWidth(Math.min(pl.M(160.0f), gk5.a(m69Var.getText(), m69Var.getPaint())));
        } else if ("away".equalsIgnoreCase(str)) {
            imageView.setImageResource(2131231610);
            textView.setText(qf6.M0(2131752806, null));
            m69Var.setText(qf6.M0(2131752807, null));
            m69Var.setMaxWidth(Math.min(pl.M(160.0f), gk5.a(m69Var.getText(), m69Var.getPaint())));
        } else {
            if (i == 5) {
                imageView.setImageResource(2131231621);
                k69 c = l69.f(ygc.t0).c(j);
                if (c == null) {
                    str2 = str;
                } else {
                    str2 = c.b;
                }
                textView.setText(qf6.M0(2131752640, null));
                m69Var.setMaxWidth(pl.M(208.0f));
                m69Var.setTextAlignment(2);
                m69Var.setGravity(3);
                m69Var.setText(pl.U2(qf6.a0(null, null, 2131752642, str2)));
                m69Var.setPadding(pl.M(28.0f), 0, 0, 0);
                m69 m69Var2 = new m69(activity, (byte) 0);
                this.e = m69Var2;
                m69Var2.setMaxWidth(pl.M(208.0f));
                m69Var2.setTextAlignment(2);
                m69Var2.setGravity(3);
                m69Var2.setTextSize(1, 13.0f);
                m69Var2.setText(pl.U2(qf6.M0(2131752641, null)));
                m69Var2.setPadding(pl.M(28.0f), 0, 0, 0);
            }
            i2 = 12;
        }
        int i3 = i2;
        addView(imageView, sye.t(78, 78, 49, 20, 17, 20, 9));
        addView(textView, sye.t(-2, -2, 49, 20, 0, 20, 6));
        addView(m69Var, sye.t(-2, -2, 49, i3, 0, i3, ((m69) this.e) == null ? 19 : 9));
        View view = (m69) this.e;
        if (view != null) {
            addView(view, sye.t(-2, -2, 49, 12, 0, 12, 19));
        }
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        switch (this.a) {
            case 0:
                return;
            default:
                hashSet.add(Integer.valueOf(wtb.G6));
                return;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        switch (this.a) {
            case 1:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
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
        stb stbVar = this.b;
        View view = this.d;
        switch (b) {
            case 0:
                m69 m69Var = (m69) view;
                if (textView2 != null && m69Var != null) {
                    int i = wtb.Zc;
                    textView2.setTextColor(wtb.v0(i, stbVar));
                    m69Var.setTextColor(wtb.v0(i, stbVar));
                    m69 m69Var2 = (m69) textView;
                    if (m69Var2 != null) {
                        m69Var2.setTextColor(wtb.v0(i, stbVar));
                        return;
                    }
                    return;
                }
                return;
            default:
                int i2 = wtb.G6;
                ((ImageView) view).setColorFilter(new PorterDuffColorFilter(wtb.v0(i2, stbVar), PorterDuff.Mode.SRC_IN));
                textView2.setTextColor(wtb.v0(i2, stbVar));
                textView.setTextColor(wtb.p1(0.75f, wtb.v0(i2, stbVar)));
                return;
        }
    }

    private final void a(HashSet hashSet) {
    }

    public n69(Context context, vk9 vk9Var, stb stbVar) {
        super(context);
        this.b = stbVar;
        setOrientation(0);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, sye.t(42, 42, 19, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 16.0f);
        textView2.setGravity(5);
        addView(textView, sye.t(-2, -2, 19, 8, 0, 0, 0));
        addView(new Space(context), sye.p(0, -2, 1.0f, 119));
        addView(textView2, sye.t(-2, -2, 21, 8, 0, 0, 0));
        imageView.setImageResource(vk9Var.a);
        textView.setText(vk9Var.b);
        textView2.setText((CharSequence) vk9Var.c.get(0));
        updateColors();
    }
}
