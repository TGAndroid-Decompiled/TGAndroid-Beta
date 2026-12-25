package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class rh5 extends FrameLayout implements w6c {
    public static final int h = 0;
    public final bo a;
    public final nk b;
    public final FrameLayout.LayoutParams c;
    public final z6c d;
    public int e;
    public boolean f;

    public rh5(int i, z6c z6cVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = z6cVar;
        f8c.h(d7c.Y6, z6cVar, this);
        bo boVar = new bo(getContext());
        this.a = boVar;
        boVar.setTextSize(1, 14.0f);
        boVar.setTypeface(cn.o());
        int i5 = d7c.Z6;
        f8c.X(boVar, i5, z6cVar);
        if (uo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        boVar.setGravity(i2 | 16);
        if (uo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(boVar, eff.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        nk nkVar = new nk(getContext(), true, true, true, (byte) 2);
        this.b = nkVar;
        nkVar.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        nkVar.b(0.9f, 420L, k93.h);
        nkVar.setTextSize(cn.M(14.0f));
        f8c.U(nkVar, i5, z6cVar);
        if (uo6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        nkVar.setGravity(i4);
        FrameLayout.LayoutParams d = eff.d(-2, -1.0f, (uo6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(nkVar, d);
        WeakHashMap weakHashMap = b3d.a;
        new p2d(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        nk nkVar = this.b;
        nkVar.c(charSequence, true, true);
        nkVar.setOnClickListener(onClickListener);
        nkVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        nk nkVar = this.b;
        nkVar.c(charSequence2, false, true);
        nkVar.setOnClickListener(onClickListener);
        nkVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(this.e), 1073741824));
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
        nk nkVar = this.b;
        nkVar.c(charSequence, true, true);
        nkVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = cn.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = cn.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        nk nkVar = this.b;
        nkVar.setVisibility(8);
        nkVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        bo boVar = this.a;
        z6c z6cVar = this.d;
        f8c.X(boVar, i, z6cVar);
        f8c.U(this.b, i, z6cVar);
    }

    @Override
    public final void updateColors() {
        int u0;
        boolean z = this.f;
        z6c z6cVar = this.d;
        if (z) {
            u0 = 0;
        } else {
            u0 = d7c.u0(d7c.Y6, z6cVar);
        }
        setBackgroundColor(u0);
        int i = d7c.Z6;
        this.a.setTextColor(d7c.u0(i, z6cVar));
        this.b.setTextColor(d7c.u0(i, z6cVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public rh5(Context context, z6c z6cVar) {
        this(16, z6cVar, context);
    }
}
