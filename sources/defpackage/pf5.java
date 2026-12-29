package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pf5 extends dz0 {
    public final ajf k1;
    public final u8 l1;
    public final LinearLayout m1;
    public final TextView[] n1;
    public float o1;
    public int p1;
    public final tf5 q1;

    public pf5(tf5 tf5Var, Context context, bxb bxbVar, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.q1 = tf5Var;
        int i4 = yle.Og;
        int v0 = yle.v0(null, i4, false);
        ane.x(this.b, this.t0, i4, null, PorterDuff.Mode.MULTIPLY);
        ie ieVar = new ie((byte) 27, context, this);
        this.b = ieVar;
        ieVar.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.t0);
        ViewGroup viewGroup = this.b;
        int i5 = this.v0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (qe2.W(bxbVar)) {
            textView.setText(fj6.M0(2131742876, null));
        } else {
            textView.setText(fj6.M0(2131742658, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(nm.o());
        if (fj6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, euh.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(fj6.M0(2131742657, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, euh.d(-2, -2.0f, (fj6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.n1 = new TextView[3];
        ajf ajfVar = new ajf(context);
        this.k1 = ajfVar;
        ajfVar.setClipChildren(false);
        ajfVar.setOffscreenPageLimit(4);
        ajfVar.setClipToPadding(false);
        nm.B3(ajfVar, 2130706432);
        ajfVar.setAdapter(new ci5(this, (byte) 0));
        ajfVar.setPageMargin(0);
        this.b.addView(ajfVar, euh.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        ajfVar.b(new uw(this, (byte) 2));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        this.b.addView(view, euh.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, v0}));
        this.b.addView(view2, euh.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        u8 u8Var = new u8(this, getContext());
        this.l1 = u8Var;
        u8Var.setMinWidth(nm.M(64.0f));
        u8Var.setTag(-1);
        u8Var.setTextSize(1, 14.0f);
        int i6 = yle.Wg;
        ane.X(u8Var, i6, null);
        u8Var.setGravity(17);
        u8Var.setTypeface(nm.o());
        u8Var.setText(fj6.M0(2131742659, null));
        int M = nm.M(6.0f);
        int p = so2.p(yle.v0(null, i6, false), 76);
        u8Var.setForeground(yle.h0(M, M, M, M, 0, p, p));
        u8Var.setPadding(0, nm.M(12.0f), 0, nm.M(12.0f));
        u8Var.setOnClickListener(new t35(this, (byte) 6));
        this.b.addView(u8Var, euh.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.m1 = linearLayout;
        this.b.addView(linearLayout, euh.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.n1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.n1[i7].setTextSize(1, 12.0f);
            this.n1[i7].setTextColor(-1);
            this.n1[i7].setTypeface(nm.o());
            this.n1[i7].setPadding(nm.M(10.0f), 0, nm.M(10.0f), 0);
            this.n1[i7].setGravity(16);
            this.n1[i7].setSingleLine(true);
            this.m1.addView(this.n1[i7], euh.o(-2, -1));
            TextView[] textViewArr2 = this.n1;
            if (i7 == 0) {
                textViewArr2[i7].setText(fj6.M0(2131742662, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(fj6.M0(2131742660, null));
            } else {
                textViewArr2[i7].setText(fj6.M0(2131742661, null));
            }
            this.n1[i7].setOnClickListener(new v0(this, i7, (byte) 9));
            i7++;
        }
        if (z) {
            this.k1.setCurrentItem(1);
        }
    }

    public final void A0() {
        TextView textView;
        int i = this.p1;
        TextView[] textViewArr = this.n1;
        TextView textView2 = textViewArr[i];
        if (i < textViewArr.length - 1) {
            textView = textViewArr[i + 1];
        } else {
            textView = null;
        }
        this.b.getMeasuredWidth();
        float measuredWidth = (textView2.getMeasuredWidth() / 2) + textView2.getLeft();
        float measuredWidth2 = (this.b.getMeasuredWidth() / 2) - measuredWidth;
        if (textView != null) {
            measuredWidth2 -= (((textView.getMeasuredWidth() / 2) + textView.getLeft()) - measuredWidth) * this.o1;
        }
        for (int i2 = 0; i2 < textViewArr.length; i2++) {
            int i3 = this.p1;
            float f = 0.9f;
            float f2 = 0.7f;
            if (i2 >= i3 && i2 <= i3 + 1) {
                float f3 = this.o1;
                float f4 = 0.3f * f3;
                if (i2 == i3) {
                    f2 = 1.0f - f4;
                    f = 1.0f - (f3 * 0.1f);
                } else {
                    f2 = 0.7f + f4;
                    f = 0.9f + (f3 * 0.1f);
                }
            }
            textViewArr[i2].setAlpha(f2);
            textViewArr[i2].setScaleX(f);
            textViewArr[i2].setScaleY(f);
        }
        this.m1.setTranslationX(measuredWidth2);
        this.l1.invalidate();
    }

    public final void z0(int i) {
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i3 = yle.Yg;
        ze zeVar = alertDialog$Builder.a;
        zeVar.M = i3;
        og5 og5Var = this.q1.b;
        og5Var.p2 = false;
        zeVar.V = fj6.M0(2131742736, null);
        if (i == 0) {
            if (og5Var.S2.b.rtmp_stream) {
                i2 = 2131742739;
            } else {
                i2 = 2131742737;
            }
            zeVar.X = fj6.M0(i2, null);
        } else {
            int i4 = 2131742738;
            if (qe2.W(og5Var.R2)) {
                if (!og5Var.S2.b.rtmp_stream) {
                    i4 = 2131742867;
                }
                zeVar.X = fj6.M0(i4, null);
            } else {
                if (!og5Var.S2.b.rtmp_stream) {
                    i4 = 2131742735;
                }
                zeVar.X = fj6.M0(i4, null);
            }
        }
        zeVar.B0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(yle.S(getContext(), yle.v0(null, yle.Wh, false), yle.v0(null, yle.Xh, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = yle.Wg;
        ane.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(fj6.M0(2131742753, null));
        editTextBoldCursor.setImeOptions(6);
        ane.D(editTextBoldCursor, yle.Xg, null);
        ane.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(nm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, nm.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, euh.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new zi4(alertDialog$Builder, (byte) 2));
        zeVar.k(yle.v0(null, yle.Og, false));
        zeVar.setOnShowListener(new of5(this, zeVar, editTextBoldCursor, (byte) 1));
        zeVar.setOnDismissListener(new bj4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(fj6.M0(2131744335, null), new tg(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(fj6.M0(2131752532, null), new yi4(editTextBoldCursor, (byte) 2));
        zeVar.k(yle.v0(null, yle.dh, false));
        zeVar.show();
        zeVar.p(yle.v0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
