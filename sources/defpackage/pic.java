package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import java.util.HashSet;
public final class pic extends LinearLayout implements e8c {
    public final h8c a;
    public final yg0 b;
    public final vj6 c;
    public final vj6 d;
    public int e;
    public int f;

    public pic(Context context, h8c h8cVar) {
        super(context);
        this.e = 90;
        this.a = h8cVar;
        setOrientation(1);
        yg0 yg0Var = new yg0(context);
        this.b = yg0Var;
        yg0Var.getImageReceiver().M(1);
        yg0Var.getImageReceiver().L(1);
        yg0Var.setOnClickListener(new rxa(this, (byte) 28));
        addView(yg0Var, mgf.t(90, 90, 17, 0, 9, 0, 9));
        vj6 vj6Var = new vj6(context, null);
        this.c = vj6Var;
        vj6Var.setTextSize(1, 20.0f);
        vj6Var.setGravity(17);
        vj6Var.setTypeface(cn.o());
        vj6Var.setTextAlignment(4);
        addView(vj6Var, mgf.t(-1, -2, 17, 48, 0, 48, 10));
        vj6 vj6Var2 = new vj6(context, null);
        this.d = vj6Var2;
        vj6Var2.setTextSize(1, 14.0f);
        vj6Var2.setGravity(17);
        vj6Var2.setTextAlignment(4);
        addView(vj6Var2, mgf.t(-1, -2, 17, 48, 0, 48, 17));
        updateColors();
    }

    public final void a(CharSequence charSequence, CharSequence charSequence2) {
        vj6 vj6Var = this.c;
        vj6Var.setText(charSequence);
        vj6Var.setVisibility(0);
        vj6 vj6Var2 = this.d;
        vj6Var2.setText(charSequence2);
        vj6Var2.setMaxWidth(ws5.a(charSequence2, vj6Var2.getPaint()));
        vj6Var2.requestLayout();
        updateColors();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
        hashSet.add(Integer.valueOf(l8c.Rc));
        hashSet.add(Integer.valueOf(l8c.v6));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), i2);
    }

    public void setEmoji(int i) {
        if (this.f != i) {
            this.f = i;
            vj9 vj9Var = new vj9(i, cn.M(90.0f), cn.M(90.0f));
            yg0 yg0Var = this.b;
            yg0Var.setImageDrawable(vj9Var);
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
        vj6 vj6Var = this.d;
        vj6Var.setText(charSequence);
        vj6Var.setMaxWidth(ws5.a(charSequence, vj6Var.getPaint()));
        vj6Var.requestLayout();
        updateColors();
    }

    @Override
    public final void updateColors() {
        int i;
        int i2 = l8c.A6;
        h8c h8cVar = this.a;
        int u0 = l8c.u0(i2, h8cVar);
        vj6 vj6Var = this.c;
        vj6Var.setTextColor(u0);
        int i3 = l8c.Rc;
        vj6Var.setLinkTextColor(l8c.u0(i3, h8cVar));
        if (vj6Var.getVisibility() != 0) {
            i2 = l8c.v6;
        }
        int u02 = l8c.u0(i2, h8cVar);
        vj6 vj6Var2 = this.d;
        vj6Var2.setTextColor(u02);
        vj6Var2.setLinkTextColor(l8c.u0(i3, h8cVar));
        int i4 = this.e;
        if (vj6Var.getVisibility() == 0) {
            i = 0;
        } else {
            i = 9;
        }
        this.b.setLayoutParams(mgf.t(i4, i4, 17, 0, i, 0, 9));
    }
}
