package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class c8c extends LinearLayout implements zxb {
    public final cyb a;
    public final mf0 b;
    public final id6 c;
    public final id6 d;
    public int e;
    public int f;

    public c8c(Context context, cyb cybVar) {
        super(context);
        this.e = 90;
        this.a = cybVar;
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.getImageReceiver().N(1);
        mf0Var.getImageReceiver().M(1);
        mf0Var.setOnClickListener(new pra(this, (byte) 25));
        addView(mf0Var, l3f.t(90, 90, 17, 0, 9, 0, 9));
        id6 id6Var = new id6(context, null);
        this.c = id6Var;
        id6Var.setTextSize(1, 20.0f);
        id6Var.setGravity(17);
        id6Var.setTypeface(bm.o());
        id6Var.setTextAlignment(4);
        addView(id6Var, l3f.t(-1, -2, 17, 48, 0, 48, 10));
        id6 id6Var2 = new id6(context, null);
        this.d = id6Var2;
        id6Var2.setTextSize(1, 14.0f);
        id6Var2.setGravity(17);
        id6Var2.setTextAlignment(4);
        addView(id6Var2, l3f.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        id6 id6Var = this.c;
        id6Var.setText(charSequence);
        id6Var.setVisibility(0);
        id6 id6Var2 = this.d;
        id6Var2.setText(charSequence2);
        id6Var2.setMaxWidth(xm5.a(charSequence2, id6Var2.getPaint()));
        id6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(gyb.A6));
        hashSet.add(Integer.valueOf(gyb.Rc));
        hashSet.add(Integer.valueOf(gyb.v6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            gb9 gb9Var = new gb9(i, bm.M(90.0f), bm.M(90.0f));
            mf0 mf0Var = this.b;
            mf0Var.setImageDrawable(gb9Var);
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
        id6 id6Var = this.d;
        id6Var.setText(charSequence);
        id6Var.setMaxWidth(xm5.a(charSequence, id6Var.getPaint()));
        id6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = gyb.A6;
        cyb cybVar = this.a;
        int u0 = gyb.u0(i2, cybVar);
        id6 id6Var = this.c;
        id6Var.setTextColor(u0);
        int i3 = gyb.Rc;
        id6Var.setLinkTextColor(gyb.u0(i3, cybVar));
        if (id6Var.getVisibility() != 0) {
            i2 = gyb.v6;
        }
        int u02 = gyb.u0(i2, cybVar);
        id6 id6Var2 = this.d;
        id6Var2.setTextColor(u02);
        id6Var2.setLinkTextColor(gyb.u0(i3, cybVar));
        int i4 = this.e;
        if (id6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(l3f.t(i4, i4, 17, 0, i, 0, 9));
    }
}
