package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class fhc extends LinearLayout implements w6c {
    public final z6c a;
    public final yg0 b;
    public final tj6 c;
    public final tj6 d;
    public int e;
    public int f;

    public fhc(Context context, z6c z6cVar) {
        super(context);
        this.e = 90;
        this.a = z6cVar;
        setOrientation(1);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.getImageReceiver().M(1);
        yg0Var.getImageReceiver().L(1);
        yg0Var.setOnClickListener(new usa(this, (byte) 29));
        addView(yg0Var, eff.t(90, 90, 17, 0, 9, 0, 9));
        tj6 tj6Var = new tj6(context, null);
        this.c = tj6Var;
        tj6Var.setTextSize(1, 20.0f);
        tj6Var.setGravity(17);
        tj6Var.setTypeface(cn.o());
        tj6Var.setTextAlignment(4);
        addView(tj6Var, eff.t(-1, -2, 17, 48, 0, 48, 10));
        tj6 tj6Var2 = new tj6(context, null);
        this.d = tj6Var2;
        tj6Var2.setTextSize(1, 14.0f);
        tj6Var2.setGravity(17);
        tj6Var2.setTextAlignment(4);
        addView(tj6Var2, eff.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        tj6 tj6Var = this.c;
        tj6Var.setText(charSequence);
        tj6Var.setVisibility(0);
        tj6 tj6Var2 = this.d;
        tj6Var2.setText(charSequence2);
        tj6Var2.setMaxWidth(ss5.a(charSequence2, tj6Var2.getPaint()));
        tj6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.Rc));
        hashSet.add(Integer.valueOf(d7c.v6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            vi9 vi9Var = new vi9(i, cn.M(90.0f), cn.M(90.0f));
            yg0 yg0Var = this.b;
            yg0Var.setImageDrawable(vi9Var);
            yg0Var.getImageReceiver().L(2);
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
            yg0 yg0Var = this.b;
            yg0Var.c();
            this.f = i;
            yg0Var.setImageResource(i);
        }
    }

    public void setText(CharSequence charSequence) {
        this.c.setVisibility(8);
        tj6 tj6Var = this.d;
        tj6Var.setText(charSequence);
        tj6Var.setMaxWidth(ss5.a(charSequence, tj6Var.getPaint()));
        tj6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = d7c.A6;
        z6c z6cVar = this.a;
        int u0 = d7c.u0(i2, z6cVar);
        tj6 tj6Var = this.c;
        tj6Var.setTextColor(u0);
        int i3 = d7c.Rc;
        tj6Var.setLinkTextColor(d7c.u0(i3, z6cVar));
        if (tj6Var.getVisibility() != 0) {
            i2 = d7c.v6;
        }
        int u02 = d7c.u0(i2, z6cVar);
        tj6 tj6Var2 = this.d;
        tj6Var2.setTextColor(u02);
        tj6Var2.setLinkTextColor(d7c.u0(i3, z6cVar));
        int i4 = this.e;
        if (tj6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(eff.t(i4, i4, 17, 0, i, 0, 9));
    }
}
