package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class uve extends LinearLayout implements rle {
    public final ule a;
    public final cg0 b;
    public final od6 c;
    public final od6 d;
    public int e;
    public int f;

    public uve(Context context, ule uleVar) {
        super(context);
        this.e = 90;
        this.a = uleVar;
        setOrientation(1);
        cg0 cg0Var = new cg0(context);
        this.b = cg0Var;
        cg0Var.getImageReceiver().M(1);
        cg0Var.getImageReceiver().L(1);
        cg0Var.setOnClickListener(new tve(this, (byte) 0));
        addView(cg0Var, euh.t(90, 90, 17, 0, 9, 0, 9));
        od6 od6Var = new od6(context, null);
        this.c = od6Var;
        od6Var.setTextSize(1, 20.0f);
        od6Var.setGravity(17);
        od6Var.setTypeface(nm.o());
        od6Var.setTextAlignment(4);
        addView(od6Var, euh.t(-1, -2, 17, 48, 0, 48, 10));
        od6 od6Var2 = new od6(context, null);
        this.d = od6Var2;
        od6Var2.setTextSize(1, 14.0f);
        od6Var2.setGravity(17);
        od6Var2.setTextAlignment(4);
        addView(od6Var2, euh.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        od6 od6Var = this.c;
        od6Var.setText(charSequence);
        od6Var.setVisibility(0);
        od6 od6Var2 = this.d;
        od6Var2.setText(charSequence2);
        od6Var2.setMaxWidth(an5.a(charSequence2, od6Var2.getPaint()));
        od6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.Rc));
        hashSet.add(Integer.valueOf(yle.v6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            ic9 ic9Var = new ic9(i, nm.M(90.0f), nm.M(90.0f));
            cg0 cg0Var = this.b;
            cg0Var.setImageDrawable(ic9Var);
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
        od6 od6Var = this.d;
        od6Var.setText(charSequence);
        od6Var.setMaxWidth(an5.a(charSequence, od6Var.getPaint()));
        od6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = yle.A6;
        ule uleVar = this.a;
        int u0 = yle.u0(i2, uleVar);
        od6 od6Var = this.c;
        od6Var.setTextColor(u0);
        int i3 = yle.Rc;
        od6Var.setLinkTextColor(yle.u0(i3, uleVar));
        if (od6Var.getVisibility() != 0) {
            i2 = yle.v6;
        }
        int u02 = yle.u0(i2, uleVar);
        od6 od6Var2 = this.d;
        od6Var2.setTextColor(u02);
        od6Var2.setLinkTextColor(yle.u0(i3, uleVar));
        int i4 = this.e;
        if (od6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(euh.t(i4, i4, 17, 0, i, 0, 9));
    }
}
