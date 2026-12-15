package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class a8c extends LinearLayout implements xxb {
    public final ayb a;
    public final mf0 b;
    public final gd6 c;
    public final gd6 d;
    public int e;
    public int f;

    public a8c(Context context, ayb aybVar) {
        super(context);
        this.e = 90;
        this.a = aybVar;
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.getImageReceiver().N(1);
        mf0Var.getImageReceiver().M(1);
        mf0Var.setOnClickListener(new nra(this, (byte) 25));
        addView(mf0Var, j3f.t(90, 90, 17, 0, 9, 0, 9));
        gd6 gd6Var = new gd6(context, null);
        this.c = gd6Var;
        gd6Var.setTextSize(1, 20.0f);
        gd6Var.setGravity(17);
        gd6Var.setTypeface(bm.o());
        gd6Var.setTextAlignment(4);
        addView(gd6Var, j3f.t(-1, -2, 17, 48, 0, 48, 10));
        gd6 gd6Var2 = new gd6(context, null);
        this.d = gd6Var2;
        gd6Var2.setTextSize(1, 14.0f);
        gd6Var2.setGravity(17);
        gd6Var2.setTextAlignment(4);
        addView(gd6Var2, j3f.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        gd6 gd6Var = this.c;
        gd6Var.setText(charSequence);
        gd6Var.setVisibility(0);
        gd6 gd6Var2 = this.d;
        gd6Var2.setText(charSequence2);
        gd6Var2.setMaxWidth(vm5.a(charSequence2, gd6Var2.getPaint()));
        gd6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eyb.A6));
        hashSet.add(Integer.valueOf(eyb.Rc));
        hashSet.add(Integer.valueOf(eyb.v6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            eb9 eb9Var = new eb9(i, bm.M(90.0f), bm.M(90.0f));
            mf0 mf0Var = this.b;
            mf0Var.setImageDrawable(eb9Var);
            mf0Var.getImageReceiver().M(2);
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
            mf0 mf0Var = this.b;
            mf0Var.c();
            this.f = i;
            mf0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        gd6 gd6Var = this.d;
        gd6Var.setText(charSequence);
        gd6Var.setMaxWidth(vm5.a(charSequence, gd6Var.getPaint()));
        gd6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = eyb.A6;
        ayb aybVar = this.a;
        int u0 = eyb.u0(i2, aybVar);
        gd6 gd6Var = this.c;
        gd6Var.setTextColor(u0);
        int i3 = eyb.Rc;
        gd6Var.setLinkTextColor(eyb.u0(i3, aybVar));
        if (gd6Var.getVisibility() != 0) {
            i2 = eyb.v6;
        }
        int u02 = eyb.u0(i2, aybVar);
        gd6 gd6Var2 = this.d;
        gd6Var2.setTextColor(u02);
        gd6Var2.setLinkTextColor(eyb.u0(i3, aybVar));
        int i4 = this.e;
        if (gd6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(j3f.t(i4, i4, 17, 0, i, 0, 9));
    }
}
