package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class m65 extends FrameLayout implements hqb {
    public static final int h = 0;
    public final fm a;
    public final ri b;
    public final FrameLayout.LayoutParams c;
    public final kqb d;
    public int e;
    public boolean f;

    public m65(int i, kqb kqbVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = kqbVar;
        nrb.h(pqb.e7, kqbVar, this);
        fm fmVar = new fm(getContext());
        this.a = fmVar;
        fmVar.setTextSize(1, 14.0f);
        fmVar.setTypeface(gl.o());
        int i5 = pqb.f7;
        nrb.X(fmVar, i5, kqbVar);
        if (sc6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        fmVar.setGravity(i2 | 16);
        if (sc6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(fmVar, que.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        ri riVar = new ri(getContext(), true, true, true, (byte) 2);
        this.b = riVar;
        riVar.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        riVar.b(0.9f, 420L, t43.h);
        riVar.setTextSize(gl.M(14.0f));
        nrb.U(riVar, i5, kqbVar);
        if (sc6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        riVar.setGravity(i4);
        FrameLayout.LayoutParams d = que.d(-2, -1.0f, (sc6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(riVar, d);
        WeakHashMap weakHashMap = zjc.a;
        new njc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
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
        kqb kqbVar = this.d;
        nrb.X(fmVar, i, kqbVar);
        nrb.U(this.b, i, kqbVar);
    }

    @Override
    public final void updateColors() {
        int v0;
        boolean z = this.f;
        kqb kqbVar = this.d;
        if (z) {
            v0 = 0;
        } else {
            v0 = pqb.v0(pqb.e7, kqbVar);
        }
        setBackgroundColor(v0);
        int i = pqb.f7;
        this.a.setTextColor(pqb.v0(i, kqbVar));
        this.b.setTextColor(pqb.v0(i, kqbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public m65(Context context, kqb kqbVar) {
        this(16, kqbVar, context);
    }
}
