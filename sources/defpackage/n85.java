package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
public final class n85 extends FrameLayout implements vsb {
    public static final int h = 0;
    public final fm a;
    public final ri b;
    public final FrameLayout.LayoutParams c;
    public final ysb d;
    public int e;
    public boolean f;

    public n85(int i, ysb ysbVar, Context context) {
        super(context);
        int i2;
        int i3;
        int i4;
        this.e = 32;
        this.d = ysbVar;
        aub.h(ctb.e7, ysbVar, this);
        fm fmVar = new fm(getContext());
        this.a = fmVar;
        fmVar.setTextSize(1, 14.0f);
        fmVar.setTypeface(gl.o());
        int i5 = ctb.f7;
        aub.X(fmVar, i5, ysbVar);
        if (ve6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        fmVar.setGravity(i2 | 16);
        if (ve6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        float f = i;
        addView(fmVar, uxe.d(-1, -1.0f, i6, f, 0.0f, f, 0.0f));
        ri riVar = new ri(getContext(), true, true, true, (byte) 2);
        this.b = riVar;
        riVar.setPadding(gl.M(2.0f), 0, gl.M(2.0f), 0);
        riVar.b(0.9f, 420L, q53.h);
        riVar.setTextSize(gl.M(14.0f));
        aub.U(riVar, i5, ysbVar);
        if (ve6.a0) {
            i4 = 3;
        } else {
            i4 = 5;
        }
        riVar.setGravity(i4);
        FrameLayout.LayoutParams d = uxe.d(-2, -1.0f, (ve6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(riVar, d);
        WeakHashMap weakHashMap = lmc.a;
        new zlc(2131296686, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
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
        ysb ysbVar = this.d;
        aub.X(fmVar, i, ysbVar);
        aub.U(this.b, i, ysbVar);
    }

    @Override
    public final void updateColors() {
        int v0;
        boolean z = this.f;
        ysb ysbVar = this.d;
        if (z) {
            v0 = 0;
        } else {
            v0 = ctb.v0(ctb.e7, ysbVar);
        }
        setBackgroundColor(v0);
        int i = ctb.f7;
        this.a.setTextColor(ctb.v0(i, ysbVar));
        this.b.setTextColor(ctb.v0(i, ysbVar));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public n85(Context context, ysb ysbVar) {
        this(16, ysbVar, context);
    }
}
