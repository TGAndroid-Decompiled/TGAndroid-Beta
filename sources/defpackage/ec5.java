package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class ec5 extends FrameLayout implements h0c {
    public static final int h = 0;
    public final an a;
    public final mj b;
    public final FrameLayout.LayoutParams c;
    public final k0c d;
    public int e;
    public boolean f;

    public ec5(int i, k0c k0cVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = k0cVar;
        r1c.h(p0c.Y6, k0cVar, this);
        an anVar = new an(getContext());
        this.a = anVar;
        anVar.setTextSize(1, 14.0f);
        anVar.setTypeface(bm.o());
        int i5 = p0c.Z6;
        r1c.X(anVar, i5, k0cVar);
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        anVar.setGravity(i2 | 16);
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(anVar, o6f.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        mj mjVar = new mj(getContext(), true, true, true, (byte) 2);
        this.b = mjVar;
        mjVar.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        mjVar.b(0.9f, 420L, a73.h);
        mjVar.setTextSize(bm.M(14.0f));
        r1c.U(mjVar, i5, k0cVar);
        if (wi6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        mjVar.setGravity(i4);
        FrameLayout.LayoutParams d = o6f.d(-2, -1.0f, (wi6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(mjVar, d);
        WeakHashMap weakHashMap = cvc.a;
        new quc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        mj mjVar = this.b;
        mjVar.c(charSequence, true, true);
        mjVar.setOnClickListener(onClickListener);
        mjVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        mj mjVar = this.b;
        mjVar.c(charSequence2, false, true);
        mjVar.setOnClickListener(onClickListener);
        mjVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(this.e), 1073741824));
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
        mj mjVar = this.b;
        mjVar.c(charSequence, true, true);
        mjVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = bm.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = bm.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        mj mjVar = this.b;
        mjVar.setVisibility(8);
        mjVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        an anVar = this.a;
        k0c k0cVar = this.d;
        r1c.X(anVar, i, k0cVar);
        r1c.U(this.b, i, k0cVar);
    }

    @Override
    public final void updateColors() {
        int u0;
        boolean z = this.f;
        k0c k0cVar = this.d;
        if (z) {
            u0 = 0;
        } else {
            u0 = p0c.u0(p0c.Y6, k0cVar);
        }
        setBackgroundColor(u0);
        int i = p0c.Z6;
        this.a.setTextColor(p0c.u0(i, k0cVar));
        this.b.setTextColor(p0c.u0(i, k0cVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public ec5(Context context, k0c k0cVar) {
        this(16, k0cVar, context);
    }
}
