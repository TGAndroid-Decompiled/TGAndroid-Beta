package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class r7c extends LinearLayout implements oxb {
    public final rxb a;
    public final mf0 b;
    public final dd6 c;
    public final dd6 d;
    public int e;
    public int f;

    public r7c(Context context, rxb rxbVar) {
        super(context);
        this.e = 90;
        this.a = rxbVar;
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.getImageReceiver().N(1);
        mf0Var.getImageReceiver().M(1);
        mf0Var.setOnClickListener(new jra(this, (byte) 25));
        addView(mf0Var, x2f.t(90, 90, 17, 0, 9, 0, 9));
        dd6 dd6Var = new dd6(context, null);
        this.c = dd6Var;
        dd6Var.setTextSize(1, 20.0f);
        dd6Var.setGravity(17);
        dd6Var.setTypeface(bm.o());
        dd6Var.setTextAlignment(4);
        addView(dd6Var, x2f.t(-1, -2, 17, 48, 0, 48, 10));
        dd6 dd6Var2 = new dd6(context, null);
        this.d = dd6Var2;
        dd6Var2.setTextSize(1, 14.0f);
        dd6Var2.setGravity(17);
        dd6Var2.setTextAlignment(4);
        addView(dd6Var2, x2f.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        dd6 dd6Var = this.c;
        dd6Var.setText(charSequence);
        dd6Var.setVisibility(0);
        dd6 dd6Var2 = this.d;
        dd6Var2.setText(charSequence2);
        dd6Var2.setMaxWidth(sm5.a(charSequence2, dd6Var2.getPaint()));
        dd6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.A6));
        hashSet.add(Integer.valueOf(vxb.Rc));
        hashSet.add(Integer.valueOf(vxb.v6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            ab9 ab9Var = new ab9(i, bm.M(90.0f), bm.M(90.0f));
            mf0 mf0Var = this.b;
            mf0Var.setImageDrawable(ab9Var);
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
        dd6 dd6Var = this.d;
        dd6Var.setText(charSequence);
        dd6Var.setMaxWidth(sm5.a(charSequence, dd6Var.getPaint()));
        dd6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = vxb.A6;
        rxb rxbVar = this.a;
        int u0 = vxb.u0(i2, rxbVar);
        dd6 dd6Var = this.c;
        dd6Var.setTextColor(u0);
        int i3 = vxb.Rc;
        dd6Var.setLinkTextColor(vxb.u0(i3, rxbVar));
        if (dd6Var.getVisibility() != 0) {
            i2 = vxb.v6;
        }
        int u02 = vxb.u0(i2, rxbVar);
        dd6 dd6Var2 = this.d;
        dd6Var2.setTextColor(u02);
        dd6Var2.setLinkTextColor(vxb.u0(i3, rxbVar));
        int i4 = this.e;
        if (dd6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(x2f.t(i4, i4, 17, 0, i, 0, 9));
    }
}
