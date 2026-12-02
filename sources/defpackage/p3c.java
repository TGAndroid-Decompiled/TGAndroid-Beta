package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class p3c extends LinearLayout implements ptb {
    public final stb a;
    public final af0 b;
    public final na6 c;
    public final na6 d;
    public int e;
    public int f;

    public p3c(Context context, stb stbVar) {
        super(context);
        this.e = 90;
        this.a = stbVar;
        setOrientation(1);
        af0 af0Var = new af0(context);
        this.b = af0Var;
        af0Var.getImageReceiver().N(1);
        af0Var.getImageReceiver().M(1);
        af0Var.setOnClickListener(new gya(this, (byte) 21));
        addView(af0Var, tye.t(90, 90, 17, 0, 9, 0, 9));
        na6 na6Var = new na6(context, null);
        this.c = na6Var;
        na6Var.setTextSize(1, 20.0f);
        na6Var.setGravity(17);
        na6Var.setTypeface(ol.o());
        na6Var.setTextAlignment(4);
        addView(na6Var, tye.t(-1, -2, 17, 48, 0, 48, 10));
        na6 na6Var2 = new na6(context, null);
        this.d = na6Var2;
        na6Var2.setTextSize(1, 14.0f);
        na6Var2.setGravity(17);
        na6Var2.setTextAlignment(4);
        addView(na6Var2, tye.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        na6 na6Var = this.c;
        na6Var.setText(charSequence);
        na6Var.setVisibility(0);
        na6 na6Var2 = this.d;
        na6Var2.setText(charSequence2);
        na6Var2.setMaxWidth(fk5.a(charSequence2, na6Var2.getPaint()));
        na6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.G6));
        hashSet.add(Integer.valueOf(xtb.Xc));
        hashSet.add(Integer.valueOf(xtb.B6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            l79 l79Var = new l79(i, ol.M(90.0f), ol.M(90.0f));
            af0 af0Var = this.b;
            af0Var.setImageDrawable(l79Var);
            af0Var.getImageReceiver().M(2);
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
            af0 af0Var = this.b;
            af0Var.b();
            this.f = i;
            af0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        na6 na6Var = this.d;
        na6Var.setText(charSequence);
        na6Var.setMaxWidth(fk5.a(charSequence, na6Var.getPaint()));
        na6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = xtb.G6;
        stb stbVar = this.a;
        int v0 = xtb.v0(i2, stbVar);
        na6 na6Var = this.c;
        na6Var.setTextColor(v0);
        int i3 = xtb.Xc;
        na6Var.setLinkTextColor(xtb.v0(i3, stbVar));
        if (na6Var.getVisibility() != 0) {
            i2 = xtb.B6;
        }
        int v02 = xtb.v0(i2, stbVar);
        na6 na6Var2 = this.d;
        na6Var2.setTextColor(v02);
        na6Var2.setLinkTextColor(xtb.v0(i3, stbVar));
        int i4 = this.e;
        if (na6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(tye.t(i4, i4, 17, 0, i, 0, 9));
    }
}
