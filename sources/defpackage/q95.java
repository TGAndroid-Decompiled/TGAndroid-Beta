package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class q95 extends FrameLayout implements evb {
    public static final int h = 0;
    public final om a;
    public final aj b;
    public final FrameLayout.LayoutParams c;
    public final hvb d;
    public int e;
    public boolean f;

    public q95(int i, hvb hvbVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = hvbVar;
        jwb.h(lvb.e7, hvbVar, this);
        om omVar = new om(getContext());
        this.a = omVar;
        omVar.setTextSize(1, 14.0f);
        omVar.setTypeface(pl.o());
        int i5 = lvb.f7;
        jwb.X(omVar, i5, hvbVar);
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        omVar.setGravity(i2 | 16);
        if (ag6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(omVar, j0f.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        aj ajVar = new aj(getContext(), true, true, true, (byte) 2);
        this.b = ajVar;
        ajVar.setPadding(pl.M(2.0f), 0, pl.M(2.0f), 0);
        ajVar.b(0.9f, 420L, j63.h);
        ajVar.setTextSize(pl.M(14.0f));
        jwb.U(ajVar, i5, hvbVar);
        if (ag6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        ajVar.setGravity(i4);
        FrameLayout.LayoutParams d = j0f.d(-2, -1.0f, (ag6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(ajVar, d);
        WeakHashMap weakHashMap = zoc.a;
        new noc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        aj ajVar = this.b;
        ajVar.c(charSequence, true, true);
        ajVar.setOnClickListener(onClickListener);
        ajVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        aj ajVar = this.b;
        ajVar.c(charSequence2, false, true);
        ajVar.setOnClickListener(onClickListener);
        ajVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(this.e), 1073741824));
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
        aj ajVar = this.b;
        ajVar.c(charSequence, true, true);
        ajVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = pl.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = pl.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        aj ajVar = this.b;
        ajVar.setVisibility(8);
        ajVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        om omVar = this.a;
        hvb hvbVar = this.d;
        jwb.X(omVar, i, hvbVar);
        jwb.U(this.b, i, hvbVar);
    }

    @Override
    public final void updateColors() {
        int v0;
        boolean z = this.f;
        hvb hvbVar = this.d;
        if (z) {
            v0 = 0;
        } else {
            v0 = lvb.v0(lvb.e7, hvbVar);
        }
        setBackgroundColor(v0);
        int i = lvb.f7;
        this.a.setTextColor(lvb.v0(i, hvbVar));
        this.b.setTextColor(lvb.v0(i, hvbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public q95(Context context, hvb hvbVar) {
        this(16, hvbVar, context);
    }
}
