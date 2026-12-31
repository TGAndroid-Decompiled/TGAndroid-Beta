package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class qa5 extends FrameLayout implements tue {
    public static final int h = 0;
    public final on a;
    public final ek b;
    public final FrameLayout.LayoutParams c;
    public final wue d;
    public int e;
    public boolean f;

    public qa5(int i, wue wueVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = wueVar;
        bwe.h(ave.Y6, wueVar, this);
        on onVar = new on(getContext());
        this.a = onVar;
        onVar.setTextSize(1, 14.0f);
        onVar.setTypeface(pm.o());
        int i5 = ave.Z6;
        bwe.X(onVar, i5, wueVar);
        if (rf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        onVar.setGravity(i2 | 16);
        if (rf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(onVar, g2i.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        ek ekVar = new ek(getContext(), true, true, true, (byte) 2);
        this.b = ekVar;
        ekVar.setPadding(pm.M(2.0f), 0, pm.M(2.0f), 0);
        ekVar.b(0.9f, 420L, t43.h);
        ekVar.setTextSize(pm.M(14.0f));
        bwe.U(ekVar, i5, wueVar);
        if (rf6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        ekVar.setGravity(i4);
        FrameLayout.LayoutParams d = g2i.d(-2, -1.0f, (rf6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(ekVar, d);
        WeakHashMap weakHashMap = fqf.a;
        new tpf(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        ek ekVar = this.b;
        ekVar.c(charSequence, true, true);
        ekVar.setOnClickListener(onClickListener);
        ekVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        ek ekVar = this.b;
        ekVar.c(charSequence2, false, true);
        ekVar.setOnClickListener(onClickListener);
        ekVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(this.e), 1073741824));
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
        ek ekVar = this.b;
        ekVar.c(charSequence, true, true);
        ekVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = pm.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = pm.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        ek ekVar = this.b;
        ekVar.setVisibility(8);
        ekVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        on onVar = this.a;
        wue wueVar = this.d;
        bwe.X(onVar, i, wueVar);
        bwe.U(this.b, i, wueVar);
    }

    @Override
    public final void updateColors() {
        int u0;
        boolean z = this.f;
        wue wueVar = this.d;
        if (z) {
            u0 = 0;
        } else {
            u0 = ave.u0(ave.Y6, wueVar);
        }
        setBackgroundColor(u0);
        int i = ave.Z6;
        this.a.setTextColor(ave.u0(i, wueVar));
        this.b.setTextColor(ave.u0(i, wueVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public qa5(Context context, wue wueVar) {
        this(16, wueVar, context);
    }
}
