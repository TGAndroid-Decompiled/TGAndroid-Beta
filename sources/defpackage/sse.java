package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class sse extends LinearLayout implements tie {
    public final wie a;
    public final cg0 b;
    public final kd6 c;
    public final kd6 d;
    public int e;
    public int f;

    public sse(Context context, wie wieVar) {
        super(context);
        this.e = 90;
        this.a = wieVar;
        setOrientation(1);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.getImageReceiver().M(1);
        cg0Var.getImageReceiver().L(1);
        cg0Var.setOnClickListener(new dja(this, (byte) 29));
        addView(cg0Var, nqh.t(90, 90, 17, 0, 9, 0, 9));
        kd6 kd6Var = new kd6(context, null);
        this.c = kd6Var;
        kd6Var.setTextSize(1, 20.0f);
        kd6Var.setGravity(17);
        kd6Var.setTypeface(nm.o());
        kd6Var.setTextAlignment(4);
        addView(kd6Var, nqh.t(-1, -2, 17, 48, 0, 48, 10));
        kd6 kd6Var2 = new kd6(context, null);
        this.d = kd6Var2;
        kd6Var2.setTextSize(1, 14.0f);
        kd6Var2.setGravity(17);
        kd6Var2.setTextAlignment(4);
        addView(kd6Var2, nqh.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        kd6 kd6Var = this.c;
        kd6Var.setText(charSequence);
        kd6Var.setVisibility(0);
        kd6 kd6Var2 = this.d;
        kd6Var2.setText(charSequence2);
        kd6Var2.setMaxWidth(ym5.a(charSequence2, kd6Var2.getPaint()));
        kd6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.Rc));
        hashSet.add(Integer.valueOf(aje.v6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            pa9 pa9Var = new pa9(i, nm.M(90.0f), nm.M(90.0f));
            cg0 cg0Var = this.b;
            cg0Var.setImageDrawable(pa9Var);
            cg0Var.getImageReceiver().L(2);
        }
    }

    public void setEmojiSize(int i) {
        if (this.e != i) {
            this.e = i;
            updateColors();
        }
    }

    public void setEmojiStatic(int i) {
        if (this.f != i) {
            cg0 cg0Var = this.b;
            cg0Var.c();
            this.f = i;
            cg0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        kd6 kd6Var = this.d;
        kd6Var.setText(charSequence);
        kd6Var.setMaxWidth(ym5.a(charSequence, kd6Var.getPaint()));
        kd6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = aje.A6;
        wie wieVar = this.a;
        int u0 = aje.u0(i2, wieVar);
        kd6 kd6Var = this.c;
        kd6Var.setTextColor(u0);
        int i3 = aje.Rc;
        kd6Var.setLinkTextColor(aje.u0(i3, wieVar));
        if (kd6Var.getVisibility() != 0) {
            i2 = aje.v6;
        }
        int u02 = aje.u0(i2, wieVar);
        kd6 kd6Var2 = this.d;
        kd6Var2.setTextColor(u02);
        kd6Var2.setLinkTextColor(aje.u0(i3, wieVar));
        int i4 = this.e;
        if (kd6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(nqh.t(i4, i4, 17, 0, i, 0, 9));
    }
}
