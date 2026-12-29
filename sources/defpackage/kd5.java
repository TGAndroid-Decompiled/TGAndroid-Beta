package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class kd5 extends FrameLayout implements rle {
    public static final int h = 0;
    public final mn a;
    public final ck b;
    public final FrameLayout.LayoutParams c;
    public final ule d;
    public int e;
    public boolean f;

    public kd5(int i, ule uleVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = uleVar;
        ane.h(yle.Y6, uleVar, this);
        mn mnVar = new mn(getContext());
        this.a = mnVar;
        mnVar.setTextSize(1, 14.0f);
        mnVar.setTypeface(nm.o());
        int i5 = yle.Z6;
        ane.X(mnVar, i5, uleVar);
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        mnVar.setGravity(i2 | 16);
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(mnVar, euh.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        ck ckVar = new ck(getContext(), true, true, true, (byte) 2);
        this.b = ckVar;
        ckVar.setPadding(nm.M(2.0f), 0, nm.M(2.0f), 0);
        ckVar.b(0.9f, 420L, i63.h);
        ckVar.setTextSize(nm.M(14.0f));
        ane.U(ckVar, i5, uleVar);
        if (fj6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        ckVar.setGravity(i4);
        FrameLayout.LayoutParams d = euh.d(-2, -1.0f, (fj6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(ckVar, d);
        WeakHashMap weakHashMap = cif.a;
        new qhf(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        ck ckVar = this.b;
        ckVar.c(charSequence, true, true);
        ckVar.setOnClickListener(onClickListener);
        ckVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        ck ckVar = this.b;
        ckVar.c(charSequence2, false, true);
        ckVar.setOnClickListener(onClickListener);
        ckVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(this.e), 1073741824));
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
        ck ckVar = this.b;
        ckVar.c(charSequence, true, true);
        ckVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = nm.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = nm.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        ck ckVar = this.b;
        ckVar.setVisibility(8);
        ckVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        mn mnVar = this.a;
        ule uleVar = this.d;
        ane.X(mnVar, i, uleVar);
        ane.U(this.b, i, uleVar);
    }

    @Override
    public final void updateColors() {
        int u0;
        boolean z = this.f;
        ule uleVar = this.d;
        if (z) {
            u0 = 0;
        } else {
            u0 = yle.u0(yle.Y6, uleVar);
        }
        setBackgroundColor(u0);
        int i = yle.Z6;
        this.a.setTextColor(yle.u0(i, uleVar));
        this.b.setTextColor(yle.u0(i, uleVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public kd5(Context context, ule uleVar) {
        this(16, uleVar, context);
    }
}
