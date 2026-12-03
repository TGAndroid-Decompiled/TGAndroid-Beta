package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class p3c extends LinearLayout implements ptb {
    public final stb a;
    public final bf0 b;
    public final oa6 c;
    public final oa6 d;
    public int e;
    public int f;

    public p3c(Context context, stb stbVar) {
        super(context);
        this.e = 90;
        this.a = stbVar;
        setOrientation(1);
        bf0 bf0Var = new bf0(context);
        this.b = bf0Var;
        bf0Var.getImageReceiver().N(1);
        bf0Var.getImageReceiver().M(1);
        bf0Var.setOnClickListener(new gya(this, (byte) 21));
        addView(bf0Var, sye.t(90, 90, 17, 0, 9, 0, 9));
        oa6 oa6Var = new oa6(context, null);
        this.c = oa6Var;
        oa6Var.setTextSize(1, 20.0f);
        oa6Var.setGravity(17);
        oa6Var.setTypeface(pl.o());
        oa6Var.setTextAlignment(4);
        addView(oa6Var, sye.t(-1, -2, 17, 48, 0, 48, 10));
        oa6 oa6Var2 = new oa6(context, null);
        this.d = oa6Var2;
        oa6Var2.setTextSize(1, 14.0f);
        oa6Var2.setGravity(17);
        oa6Var2.setTextAlignment(4);
        addView(oa6Var2, sye.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        oa6 oa6Var = this.c;
        oa6Var.setText(charSequence);
        oa6Var.setVisibility(0);
        oa6 oa6Var2 = this.d;
        oa6Var2.setText(charSequence2);
        oa6Var2.setMaxWidth(gk5.a(charSequence2, oa6Var2.getPaint()));
        oa6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.G6));
        hashSet.add(Integer.valueOf(wtb.Xc));
        hashSet.add(Integer.valueOf(wtb.B6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            l79 l79Var = new l79(i, pl.M(90.0f), pl.M(90.0f));
            bf0 bf0Var = this.b;
            bf0Var.setImageDrawable(l79Var);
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
        oa6 oa6Var = this.d;
        oa6Var.setText(charSequence);
        oa6Var.setMaxWidth(gk5.a(charSequence, oa6Var.getPaint()));
        oa6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = wtb.G6;
        stb stbVar = this.a;
        int v0 = wtb.v0(i2, stbVar);
        oa6 oa6Var = this.c;
        oa6Var.setTextColor(v0);
        int i3 = wtb.Xc;
        oa6Var.setLinkTextColor(wtb.v0(i3, stbVar));
        if (oa6Var.getVisibility() != 0) {
            i2 = wtb.B6;
        }
        int v02 = wtb.v0(i2, stbVar);
        oa6 oa6Var2 = this.d;
        oa6Var2.setTextColor(v02);
        oa6Var2.setLinkTextColor(wtb.v0(i3, stbVar));
        int i4 = this.e;
        if (oa6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(sye.t(i4, i4, 17, 0, i, 0, 9));
    }
}
