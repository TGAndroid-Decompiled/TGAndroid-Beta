package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class e6c extends LinearLayout implements fwb {
    public final iwb a;
    public final lf0 b;
    public final ic6 c;
    public final ic6 d;
    public int e;
    public int f;

    public e6c(Context context, iwb iwbVar) {
        super(context);
        this.e = 90;
        this.a = iwbVar;
        setOrientation(1);
        lf0 lf0Var = new lf0(context);
        this.b = lf0Var;
        lf0Var.getImageReceiver().N(1);
        lf0Var.getImageReceiver().M(1);
        lf0Var.setOnClickListener(new lra(this, (byte) 25));
        addView(lf0Var, k1f.t(90, 90, 17, 0, 9, 0, 9));
        ic6 ic6Var = new ic6(context, null);
        this.c = ic6Var;
        ic6Var.setTextSize(1, 20.0f);
        ic6Var.setGravity(17);
        ic6Var.setTypeface(bm.o());
        ic6Var.setTextAlignment(4);
        addView(ic6Var, k1f.t(-1, -2, 17, 48, 0, 48, 10));
        ic6 ic6Var2 = new ic6(context, null);
        this.d = ic6Var2;
        ic6Var2.setTextSize(1, 14.0f);
        ic6Var2.setGravity(17);
        ic6Var2.setTextAlignment(4);
        addView(ic6Var2, k1f.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        ic6 ic6Var = this.c;
        ic6Var.setText(charSequence);
        ic6Var.setVisibility(0);
        ic6 ic6Var2 = this.d;
        ic6Var2.setText(charSequence2);
        ic6Var2.setMaxWidth(yl5.a(charSequence2, ic6Var2.getPaint()));
        ic6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(nwb.G6));
        hashSet.add(Integer.valueOf(nwb.Xc));
        hashSet.add(Integer.valueOf(nwb.B6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            ia9 ia9Var = new ia9(i, bm.M(90.0f), bm.M(90.0f));
            lf0 lf0Var = this.b;
            lf0Var.setImageDrawable(ia9Var);
            lf0Var.getImageReceiver().M(2);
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
            lf0 lf0Var = this.b;
            lf0Var.c();
            this.f = i;
            lf0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        ic6 ic6Var = this.d;
        ic6Var.setText(charSequence);
        ic6Var.setMaxWidth(yl5.a(charSequence, ic6Var.getPaint()));
        ic6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = nwb.G6;
        iwb iwbVar = this.a;
        int w0 = nwb.w0(i2, iwbVar);
        ic6 ic6Var = this.c;
        ic6Var.setTextColor(w0);
        int i3 = nwb.Xc;
        ic6Var.setLinkTextColor(nwb.w0(i3, iwbVar));
        if (ic6Var.getVisibility() != 0) {
            i2 = nwb.B6;
        }
        int w02 = nwb.w0(i2, iwbVar);
        ic6 ic6Var2 = this.d;
        ic6Var2.setTextColor(w02);
        ic6Var2.setLinkTextColor(nwb.w0(i3, iwbVar));
        int i4 = this.e;
        if (ic6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(k1f.t(i4, i4, 17, 0, i, 0, 9));
    }
}
