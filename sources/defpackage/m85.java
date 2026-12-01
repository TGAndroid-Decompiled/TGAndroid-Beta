package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class m85 extends FrameLayout implements ssb {
    public static final int h = 0;
    public final fm a;
    public final ri b;
    public final FrameLayout.LayoutParams c;
    public final vsb d;
    public int e;
    public boolean f;

    public m85(int i, vsb vsbVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = vsbVar;
        xtb.h(zsb.e7, vsbVar, this);
        fm fmVar = new fm(getContext());
        this.a = fmVar;
        fmVar.setTextSize(1, 14.0f);
        fmVar.setTypeface(gl.o());
        int i5 = zsb.f7;
        xtb.X(fmVar, i5, vsbVar);
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        fmVar.setGravity(i2 | 16);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(fmVar, rxe.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        ri riVar = new ri(getContext(), true, true, true, (byte) 2);
        this.b = riVar;
        riVar.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        riVar.b(0.9f, 420L, q53.h);
        riVar.setTextSize(gl.M(14.0f));
        xtb.U(riVar, i5, vsbVar);
        if (ue6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        riVar.setGravity(i4);
        FrameLayout.LayoutParams d = rxe.d(-2, -1.0f, (ue6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(riVar, d);
        WeakHashMap weakHashMap = imc.a;
        new wlc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        ri riVar = this.b;
        riVar.c(charSequence, true, true);
        riVar.setOnClickListener(onClickListener);
        riVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        ri riVar = this.b;
        riVar.c(charSequence2, false, true);
        riVar.setOnClickListener(onClickListener);
        riVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(this.e), 1073741824));
    }

    public void setLayerHeight(int i) {
        this.e = i;
        requestLayout();
    }

    public void setNoBackground(boolean z) {
        this.f = z;
        updateColors();
    }

    public void setRightText(CharSequence charSequence) {
        ri riVar = this.b;
        riVar.c(charSequence, true, true);
        riVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = gl.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = gl.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        ri riVar = this.b;
        riVar.setVisibility(8);
        riVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        fm fmVar = this.a;
        vsb vsbVar = this.d;
        xtb.X(fmVar, i, vsbVar);
        xtb.U(this.b, i, vsbVar);
    }

    @Override
    public final void updateColors() {
        int v0;
        boolean z = this.f;
        vsb vsbVar = this.d;
        if (z) {
            v0 = 0;
        } else {
            v0 = zsb.v0(zsb.e7, vsbVar);
        }
        setBackgroundColor(v0);
        int i = zsb.f7;
        this.a.setTextColor(zsb.v0(i, vsbVar));
        this.b.setTextColor(zsb.v0(i, vsbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public m85(Context context, vsb vsbVar) {
        this(16, vsbVar, context);
    }
}
