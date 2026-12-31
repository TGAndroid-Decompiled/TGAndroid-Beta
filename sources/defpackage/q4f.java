package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class q4f extends LinearLayout implements tue {
    public final wue a;
    public final wf0 b;
    public final aa6 c;
    public final aa6 d;
    public int e;
    public int f;

    public q4f(Context context, wue wueVar) {
        super(context);
        this.e = 90;
        this.a = wueVar;
        setOrientation(1);
        wf0 wf0Var = new wf0(context);
        this.b = wf0Var;
        wf0Var.getImageReceiver().M(1);
        wf0Var.getImageReceiver().L(1);
        wf0Var.setOnClickListener(new p4f(this, (byte) 0));
        addView(wf0Var, g2i.t(90, 90, 17, 0, 9, 0, 9));
        aa6 aa6Var = new aa6(context, null);
        this.c = aa6Var;
        aa6Var.setTextSize(1, 20.0f);
        aa6Var.setGravity(17);
        aa6Var.setTypeface(pm.o());
        aa6Var.setTextAlignment(4);
        addView(aa6Var, g2i.t(-1, -2, 17, 48, 0, 48, 10));
        aa6 aa6Var2 = new aa6(context, null);
        this.d = aa6Var2;
        aa6Var2.setTextSize(1, 14.0f);
        aa6Var2.setGravity(17);
        aa6Var2.setTextAlignment(4);
        addView(aa6Var2, g2i.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        aa6 aa6Var = this.c;
        aa6Var.setText(charSequence);
        aa6Var.setVisibility(0);
        aa6 aa6Var2 = this.d;
        aa6Var2.setText(charSequence2);
        aa6Var2.setMaxWidth(wj5.a(charSequence2, aa6Var2.getPaint()));
        aa6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.Rc));
        hashSet.add(Integer.valueOf(ave.v6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            a79 a79Var = new a79(i, pm.M(90.0f), pm.M(90.0f));
            wf0 wf0Var = this.b;
            wf0Var.setImageDrawable(a79Var);
            wf0Var.getImageReceiver().L(2);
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
            wf0 wf0Var = this.b;
            wf0Var.c();
            this.f = i;
            wf0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        aa6 aa6Var = this.d;
        aa6Var.setText(charSequence);
        aa6Var.setMaxWidth(wj5.a(charSequence, aa6Var.getPaint()));
        aa6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = ave.A6;
        wue wueVar = this.a;
        int u0 = ave.u0(i2, wueVar);
        aa6 aa6Var = this.c;
        aa6Var.setTextColor(u0);
        int i3 = ave.Rc;
        aa6Var.setLinkTextColor(ave.u0(i3, wueVar));
        if (aa6Var.getVisibility() != 0) {
            i2 = ave.v6;
        }
        int u02 = ave.u0(i2, wueVar);
        aa6 aa6Var2 = this.d;
        aa6Var2.setTextColor(u02);
        aa6Var2.setLinkTextColor(ave.u0(i3, wueVar));
        int i4 = this.e;
        if (aa6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(g2i.t(i4, i4, 17, 0, i, 0, 9));
    }
}
