package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class h75 extends FrameLayout implements tqb {
    public static final int h = 0;
    public final gn a;
    public final sj b;
    public final FrameLayout.LayoutParams c;
    public final wqb d;
    public int e;
    public boolean f;

    public h75(int i, wqb wqbVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = wqbVar;
        asb.h(brb.e7, wqbVar, this);
        gn gnVar = new gn(getContext());
        this.a = gnVar;
        gnVar.setTextSize(1, 14.0f);
        gnVar.setTypeface(hm.o());
        int i5 = brb.f7;
        asb.X(gnVar, i5, wqbVar);
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        gnVar.setGravity(i2 | 16);
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(gnVar, dve.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        sj sjVar = new sj(getContext(), true, true, true, (byte) 2);
        this.b = sjVar;
        sjVar.setPadding(hm.L(2.0f), 0, hm.L(2.0f), 0);
        sjVar.b(0.9f, 420L, r53.h);
        sjVar.setTextSize(hm.L(14.0f));
        asb.U(sjVar, i5, wqbVar);
        if (nd6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        sjVar.setGravity(i4);
        FrameLayout.LayoutParams d = dve.d(-2, -1.0f, (nd6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(sjVar, d);
        WeakHashMap weakHashMap = lkc.a;
        new zjc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        sj sjVar = this.b;
        sjVar.c(charSequence, true, true);
        sjVar.setOnClickListener(onClickListener);
        sjVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        sj sjVar = this.b;
        sjVar.c(charSequence2, false, true);
        sjVar.setOnClickListener(onClickListener);
        sjVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(this.e), 1073741824));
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
        sj sjVar = this.b;
        sjVar.c(charSequence, true, true);
        sjVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int L = hm.L(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = L;
        layoutParams.rightMargin = hm.L(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        sj sjVar = this.b;
        sjVar.setVisibility(8);
        sjVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        gn gnVar = this.a;
        wqb wqbVar = this.d;
        asb.X(gnVar, i, wqbVar);
        asb.U(this.b, i, wqbVar);
    }

    @Override
    public final void updateColors() {
        int v0;
        boolean z = this.f;
        wqb wqbVar = this.d;
        if (z) {
            v0 = 0;
        } else {
            v0 = brb.v0(brb.e7, wqbVar);
        }
        setBackgroundColor(v0);
        int i = brb.f7;
        this.a.setTextColor(brb.v0(i, wqbVar));
        this.b.setTextColor(brb.v0(i, wqbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public h75(Context context, wqb wqbVar) {
        this(16, wqbVar, context);
    }
}
