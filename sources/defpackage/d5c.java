package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class d5c extends LinearLayout implements evb {
    public final hvb a;
    public final bf0 b;
    public final ya6 c;
    public final ya6 d;
    public int e;
    public int f;

    public d5c(Context context, hvb hvbVar) {
        super(context);
        this.e = 90;
        this.a = hvbVar;
        setOrientation(1);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.getImageReceiver().N(1);
        bf0Var.getImageReceiver().M(1);
        bf0Var.setOnClickListener(new dya(this, (byte) 22));
        addView(bf0Var, j0f.t(90, 90, 17, 0, 9, 0, 9));
        ya6 ya6Var = new ya6(context, null);
        this.c = ya6Var;
        ya6Var.setTextSize(1, 20.0f);
        ya6Var.setGravity(17);
        ya6Var.setTypeface(pl.o());
        ya6Var.setTextAlignment(4);
        addView(ya6Var, j0f.t(-1, -2, 17, 48, 0, 48, 10));
        ya6 ya6Var2 = new ya6(context, null);
        this.d = ya6Var2;
        ya6Var2.setTextSize(1, 14.0f);
        ya6Var2.setGravity(17);
        ya6Var2.setTextAlignment(4);
        addView(ya6Var2, j0f.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        ya6 ya6Var = this.c;
        ya6Var.setText(charSequence);
        ya6Var.setVisibility(0);
        ya6 ya6Var2 = this.d;
        ya6Var2.setText(charSequence2);
        ya6Var2.setMaxWidth(ok5.a(charSequence2, ya6Var2.getPaint()));
        ya6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.G6));
        hashSet.add(Integer.valueOf(lvb.Xc));
        hashSet.add(Integer.valueOf(lvb.B6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            u89 u89Var = new u89(i, pl.M(90.0f), pl.M(90.0f));
            bf0 bf0Var = this.b;
            bf0Var.setImageDrawable(u89Var);
            bf0Var.getImageReceiver().M(2);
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
            bf0 bf0Var = this.b;
            bf0Var.b();
            this.f = i;
            bf0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        ya6 ya6Var = this.d;
        ya6Var.setText(charSequence);
        ya6Var.setMaxWidth(ok5.a(charSequence, ya6Var.getPaint()));
        ya6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = lvb.G6;
        hvb hvbVar = this.a;
        int v0 = lvb.v0(i2, hvbVar);
        ya6 ya6Var = this.c;
        ya6Var.setTextColor(v0);
        int i3 = lvb.Xc;
        ya6Var.setLinkTextColor(lvb.v0(i3, hvbVar));
        if (ya6Var.getVisibility() != 0) {
            i2 = lvb.B6;
        }
        int v02 = lvb.v0(i2, hvbVar);
        ya6 ya6Var2 = this.d;
        ya6Var2.setTextColor(v02);
        ya6Var2.setLinkTextColor(lvb.v0(i3, hvbVar));
        int i4 = this.e;
        if (ya6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(j0f.t(i4, i4, 17, 0, i, 0, 9));
    }
}
