package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class rac extends LinearLayout implements h0c {
    public final k0c a;
    public final mf0 b;
    public final ud6 c;
    public final ud6 d;
    public int e;
    public int f;

    public rac(Context context, k0c k0cVar) {
        super(context);
        this.e = 90;
        this.a = k0cVar;
        setOrientation(1);
        mf0 mf0Var = new mf0(context);
        this.b = mf0Var;
        mf0Var.getImageReceiver().M(1);
        mf0Var.getImageReceiver().L(1);
        mf0Var.setOnClickListener(new wsa(this, (byte) 27));
        addView(mf0Var, o6f.t(90, 90, 17, 0, 9, 0, 9));
        ud6 ud6Var = new ud6(context, null);
        this.c = ud6Var;
        ud6Var.setTextSize(1, 20.0f);
        ud6Var.setGravity(17);
        ud6Var.setTypeface(bm.o());
        ud6Var.setTextAlignment(4);
        addView(ud6Var, o6f.t(-1, -2, 17, 48, 0, 48, 10));
        ud6 ud6Var2 = new ud6(context, null);
        this.d = ud6Var2;
        ud6Var2.setTextSize(1, 14.0f);
        ud6Var2.setGravity(17);
        ud6Var2.setTextAlignment(4);
        addView(ud6Var2, o6f.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        ud6 ud6Var = this.c;
        ud6Var.setText(charSequence);
        ud6Var.setVisibility(0);
        ud6 ud6Var2 = this.d;
        ud6Var2.setText(charSequence2);
        ud6Var2.setMaxWidth(in5.a(charSequence2, ud6Var2.getPaint()));
        ud6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.A6));
        hashSet.add(Integer.valueOf(p0c.Rc));
        hashSet.add(Integer.valueOf(p0c.v6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            cd9 cd9Var = new cd9(i, bm.M(90.0f), bm.M(90.0f));
            mf0 mf0Var = this.b;
            mf0Var.setImageDrawable(cd9Var);
            mf0Var.getImageReceiver().L(2);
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
        ud6 ud6Var = this.d;
        ud6Var.setText(charSequence);
        ud6Var.setMaxWidth(in5.a(charSequence, ud6Var.getPaint()));
        ud6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = p0c.A6;
        k0c k0cVar = this.a;
        int u0 = p0c.u0(i2, k0cVar);
        ud6 ud6Var = this.c;
        ud6Var.setTextColor(u0);
        int i3 = p0c.Rc;
        ud6Var.setLinkTextColor(p0c.u0(i3, k0cVar));
        if (ud6Var.getVisibility() != 0) {
            i2 = p0c.v6;
        }
        int u02 = p0c.u0(i2, k0cVar);
        ud6 ud6Var2 = this.d;
        ud6Var2.setTextColor(u02);
        ud6Var2.setLinkTextColor(p0c.u0(i3, k0cVar));
        int i4 = this.e;
        if (ud6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(o6f.t(i4, i4, 17, 0, i, 0, 9));
    }
}
