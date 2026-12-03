package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class g95 extends FrameLayout implements otb {
    public static final int h = 0;
    public final nm a;
    public final zi b;
    public final FrameLayout.LayoutParams c;
    public final rtb d;
    public int e;
    public boolean f;

    public g95(int i, rtb rtbVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = rtbVar;
        uub.h(wtb.e7, rtbVar, this);
        nm nmVar = new nm(getContext());
        this.a = nmVar;
        nmVar.setTextSize(1, 14.0f);
        nmVar.setTypeface(ol.o());
        int i5 = wtb.f7;
        uub.X(nmVar, i5, rtbVar);
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        nmVar.setGravity(i2 | 16);
        if (of6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(nmVar, sye.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        zi ziVar = new zi(getContext(), true, true, true, (byte) 2);
        this.b = ziVar;
        ziVar.setPadding(ol.M(2.0f), 0, ol.M(2.0f), 0);
        ziVar.b(0.9f, 420L, j63.h);
        ziVar.setTextSize(ol.M(14.0f));
        uub.U(ziVar, i5, rtbVar);
        if (of6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        ziVar.setGravity(i4);
        FrameLayout.LayoutParams d = sye.d(-2, -1.0f, (of6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(ziVar, d);
        WeakHashMap weakHashMap = jnc.a;
        new xmc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        zi ziVar = this.b;
        ziVar.c(charSequence, true, true);
        ziVar.setOnClickListener(onClickListener);
        ziVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        zi ziVar = this.b;
        ziVar.c(charSequence2, false, true);
        ziVar.setOnClickListener(onClickListener);
        ziVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(this.e), 1073741824));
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
        zi ziVar = this.b;
        ziVar.c(charSequence, true, true);
        ziVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = ol.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = ol.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        zi ziVar = this.b;
        ziVar.setVisibility(8);
        ziVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        nm nmVar = this.a;
        rtb rtbVar = this.d;
        uub.X(nmVar, i, rtbVar);
        uub.U(this.b, i, rtbVar);
    }

    @Override
    public final void updateColors() {
        int v0;
        boolean z = this.f;
        rtb rtbVar = this.d;
        if (z) {
            v0 = 0;
        } else {
            v0 = wtb.v0(wtb.e7, rtbVar);
        }
        setBackgroundColor(v0);
        int i = wtb.f7;
        this.a.setTextColor(wtb.v0(i, rtbVar));
        this.b.setTextColor(wtb.v0(i, rtbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public g95(Context context, rtb rtbVar) {
        this(16, rtbVar, context);
    }
}
