package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class mh5 extends FrameLayout implements hrd {
    public static final int h = 0;
    public final zn a;
    public final mk b;
    public final FrameLayout.LayoutParams c;
    public final krd d;
    public int e;
    public boolean f;

    public mh5(int i, krd krdVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = krdVar;
        qsd.h(ord.Y6, krdVar, this);
        zn znVar = new zn(getContext());
        this.a = znVar;
        znVar.setTextSize(1, 14.0f);
        znVar.setTypeface(an.o());
        int i5 = ord.Z6;
        qsd.X(znVar, i5, krdVar);
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        znVar.setGravity(i2 | 16);
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(znVar, tzg.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        mk mkVar = new mk(getContext(), true, true, true, (byte) 2);
        this.b = mkVar;
        mkVar.setPadding(an.M(2.0f), 0, an.M(2.0f), 0);
        mkVar.b(0.9f, 420L, d93.h);
        mkVar.setTextSize(an.M(14.0f));
        qsd.U(mkVar, i5, krdVar);
        if (qo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        mkVar.setGravity(i4);
        FrameLayout.LayoutParams d = tzg.d(-2, -1.0f, (qo6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(mkVar, d);
        WeakHashMap weakHashMap = sne.a;
        new gne(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        mk mkVar = this.b;
        mkVar.c(charSequence, true, true);
        mkVar.setOnClickListener(onClickListener);
        mkVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        mk mkVar = this.b;
        mkVar.c(charSequence2, false, true);
        mkVar.setOnClickListener(onClickListener);
        mkVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(this.e), 1073741824));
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
        mk mkVar = this.b;
        mkVar.c(charSequence, true, true);
        mkVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = an.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = an.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        mk mkVar = this.b;
        mkVar.setVisibility(8);
        mkVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        zn znVar = this.a;
        krd krdVar = this.d;
        qsd.X(znVar, i, krdVar);
        qsd.U(this.b, i, krdVar);
    }

    @Override
    public final void updateColors() {
        int u0;
        boolean z = this.f;
        krd krdVar = this.d;
        if (z) {
            u0 = 0;
        } else {
            u0 = ord.u0(ord.Y6, krdVar);
        }
        setBackgroundColor(u0);
        int i = ord.Z6;
        this.a.setTextColor(ord.u0(i, krdVar));
        this.b.setTextColor(ord.u0(i, krdVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public mh5(Context context, krd krdVar) {
        this(16, krdVar, context);
    }
}
